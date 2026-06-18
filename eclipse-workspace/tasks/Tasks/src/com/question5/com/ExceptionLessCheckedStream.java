package com.question5.com;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

public class ExceptionLessCheckedStream {
  
    @FunctionalInterface
    interface CheckedFunction<T, R> {
        R apply(T t) throws Exception;
    }

    public static <T, R> Function<T, R> wrap(
            CheckedFunction<T, R> function) {
        return value -> {

            try {
                return function.apply(value);
            } catch (Exception e) {

                return (R) ("RECOVERED : "+ e.getMessage());
            }
        };
    }
    public static String processFile(String filePath)
            throws IOException {

        if ("invalid.txt".equals(filePath)) {

            throw new IOException("Unable to process " + filePath);
        }

        return "Processed -> " + filePath;
    }

    public static void main(String[] args) {

        List<String> filePaths = Arrays.asList(
                "file1.txt",
                "file2.txt",
                "invalid.txt",
                "file3.txt",
                "file4.txt");

        filePaths.stream()

                .map(
                        wrap(
                                ExceptionLessCheckedStream::processFile
                        )
                )

                .forEach(System.out::println);
    }
}