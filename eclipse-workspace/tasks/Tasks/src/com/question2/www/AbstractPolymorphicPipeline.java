package com.question2.www;

class BudgetExceededException extends RuntimeException {
	public BudgetExceededException(String message) {
		super(message);
	}
}

class Budget {
	private int remaining;

	public Budget(int limit) {
		this.remaining = limit;
	}

	public void consume() {
		remaining--;
		if (remaining < 0) {
			throw new BudgetExceededException("Processing budget exceeded.");
		}
	}
}

class Data {
	private int value;

	public Data(int value) {
		this.value = value;
	}

	public int getValue() {
		return value;
	}

	public Data next() {
		return new Data(value - 1);
	}

	public boolean isFinished() {
		return value <= 0;
	}
}

abstract class DataNode {
	private static final int MAX_BUDGET = 50;

	public final void execute(Data data) {
		Budget budget = new Budget(MAX_BUDGET);
		try {
			System.out.println("Starting processing with " + getClass().getSimpleName());
			process(data, budget);
			System.out.println("Processing completed successfully.");
		} catch (BudgetExceededException e) {
			System.out.println("Budget exceeded. Revoking privileges of " + getClass().getSimpleName());
			DataNode fallbackNode = fallback();
			System.out.println("Routing pipeline to " + fallbackNode.getClass().getSimpleName());
			fallbackNode.process(data, new Budget(MAX_BUDGET));
		}
	}

	protected abstract void process(Data data, Budget budget);

	protected abstract DataNode fallback();
}

class PrimaryNode extends DataNode {
	@Override
	protected void process(Data data, Budget budget) {
		recursiveProcess(data, budget);
	}

	private void recursiveProcess(Data data, Budget budget) {
		budget.consume();
		System.out.println("PrimaryNode processing value: " + data.getValue());
		if (data.isFinished()) {
			return;
		}
		recursiveProcess(data.next(), budget);
	}

	@Override
	protected DataNode fallback() {
		return new FallbackNode();
	}
}

class FallbackNode extends DataNode {
	@Override
	protected void process(Data data, Budget budget) {
		System.out.println("FallbackNode handling remaining pipeline from value: " + data.getValue());
		while (!data.isFinished()) {
			System.out.println("FallbackNode processing value: " + data.getValue());
			data = data.next();
		}
		System.out.println("Fallback processing completed.");
	}

	@Override
	protected DataNode fallback() {
		return this;
	}
}

public class AbstractPolymorphicPipeline {
	public static void main(String[] args) {
		Data data = new Data(100);
		DataNode primary = new PrimaryNode();
		primary.execute(data);
	}
}
