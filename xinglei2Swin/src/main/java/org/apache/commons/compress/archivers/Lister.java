package org.apache.commons.compress.archivers;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.PrintStream;

public final class Lister {
    private static final ArchiveStreamFactory factory = new ArchiveStreamFactory();

    public static void main(String[] strArr) throws Exception {
        if (strArr.length == 0) {
            usage();
            return;
        }
        StringBuilder stringBuilder;
        PrintStream printStream = System.out;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Analysing ");
        stringBuilder2.append(strArr[0]);
        printStream.println(stringBuilder2.toString());
        File file = new File(strArr[0]);
        if (!file.isFile()) {
            PrintStream printStream2 = System.err;
            stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" doesn't exist or is a directory");
            printStream2.println(stringBuilder.toString());
        }
        InputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
        if (strArr.length > 1) {
            strArr = factory.createArchiveInputStream(strArr[1], bufferedInputStream);
        } else {
            strArr = factory.createArchiveInputStream(bufferedInputStream);
        }
        printStream = System.out;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Created ");
        stringBuilder.append(strArr.toString());
        printStream.println(stringBuilder.toString());
        while (true) {
            ArchiveEntry nextEntry = strArr.getNextEntry();
            if (nextEntry != null) {
                System.out.println(nextEntry.getName());
            } else {
                strArr.close();
                bufferedInputStream.close();
                return;
            }
        }
    }

    private static void usage() {
        System.out.println("Parameters: archive-name [archive-type]");
    }
}
