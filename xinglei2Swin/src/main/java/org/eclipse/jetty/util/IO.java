package org.eclipse.jetty.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import org.eclipse.jetty.http.HttpTokens;
import org.eclipse.jetty.util.log.Log;
import org.eclipse.jetty.util.log.Logger;
import org.eclipse.jetty.util.thread.QueuedThreadPool;

public class IO {
    public static final String CRLF = "\r\n";
    public static final byte[] CRLF_BYTES = new byte[]{HttpTokens.CARRIAGE_RETURN, (byte) 10};
    private static final Logger LOG = Log.getLogger(IO.class);
    private static ClosedIS __closedStream = new ClosedIS();
    private static PrintWriter __nullPrintWriter = new PrintWriter(__nullWriter);
    private static NullOS __nullStream = new NullOS();
    private static NullWrite __nullWriter = new NullWrite();
    public static int bufferSize = 65536;

    private static class ClosedIS extends InputStream {
        public int read() throws IOException {
            return -1;
        }

        private ClosedIS() {
        }
    }

    static class Job implements Runnable {
        InputStream in;
        OutputStream out;
        Reader read;
        Writer write;

        Job(InputStream inputStream, OutputStream outputStream) {
            this.in = inputStream;
            this.out = outputStream;
            this.read = null;
            this.write = null;
        }

        Job(Reader reader, Writer writer) {
            this.in = null;
            this.out = null;
            this.read = reader;
            this.write = writer;
        }

        public void run() {
            try {
                if (this.in != null) {
                    IO.copy(this.in, this.out, -1);
                } else {
                    IO.copy(this.read, this.write, -1);
                }
            } catch (Throwable e) {
                IO.LOG.ignore(e);
                try {
                    if (this.out != null) {
                        this.out.close();
                    }
                    if (this.write != null) {
                        this.write.close();
                    }
                } catch (Throwable e2) {
                    IO.LOG.ignore(e2);
                }
            }
        }
    }

    private static class NullOS extends OutputStream {
        public void close() {
        }

        public void flush() {
        }

        public void write(int i) {
        }

        public void write(byte[] bArr) {
        }

        public void write(byte[] bArr, int i, int i2) {
        }

        private NullOS() {
        }
    }

    private static class NullWrite extends Writer {
        public void close() {
        }

        public void flush() {
        }

        public void write(int i) {
        }

        public void write(String str) {
        }

        public void write(String str, int i, int i2) {
        }

        public void write(char[] cArr) {
        }

        public void write(char[] cArr, int i, int i2) {
        }

        private NullWrite() {
        }
    }

    private static class Singleton {
        static final QueuedThreadPool __pool = new QueuedThreadPool();

        private Singleton() {
        }

        static {
            try {
                __pool.start();
            } catch (Throwable e) {
                IO.LOG.warn(e);
                System.exit(1);
            }
        }
    }

    public static void copyThread(InputStream inputStream, OutputStream outputStream) {
        try {
            Object job = new Job(inputStream, outputStream);
            if (Singleton.__pool.dispatch(job) == null) {
                job.run();
            }
        } catch (InputStream inputStream2) {
            LOG.warn(inputStream2);
        }
    }

    public static void copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        copy(inputStream, outputStream, -1);
    }

    public static void copyThread(Reader reader, Writer writer) {
        try {
            Object job = new Job(reader, writer);
            if (Singleton.__pool.dispatch(job) == null) {
                job.run();
            }
        } catch (Reader reader2) {
            LOG.warn(reader2);
        }
    }

    public static void copy(Reader reader, Writer writer) throws IOException {
        copy(reader, writer, -1);
    }

    public static void copy(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[bufferSize];
        if (j >= 0) {
            while (j > 0) {
                int i = bufferSize;
                if (j < ((long) i)) {
                    i = (int) j;
                }
                i = inputStream.read(bArr, 0, i);
                if (i != -1) {
                    j -= (long) i;
                    outputStream.write(bArr, 0, i);
                } else {
                    return;
                }
            }
            return;
        }
        while (true) {
            j = inputStream.read(bArr, 0, bufferSize);
            if (j >= null) {
                outputStream.write(bArr, 0, j);
            } else {
                return;
            }
        }
    }

    public static void copy(Reader reader, Writer writer, long j) throws IOException {
        char[] cArr = new char[bufferSize];
        if (j >= 0) {
            while (j > 0) {
                int i = bufferSize;
                if (j < ((long) i)) {
                    i = reader.read(cArr, 0, (int) j);
                } else {
                    i = reader.read(cArr, 0, i);
                }
                if (i != -1) {
                    j -= (long) i;
                    writer.write(cArr, 0, i);
                } else {
                    return;
                }
            }
        } else if ((writer instanceof PrintWriter) != null) {
            PrintWriter printWriter = (PrintWriter) writer;
            while (!printWriter.checkError()) {
                int read = reader.read(cArr, 0, bufferSize);
                if (read != -1) {
                    writer.write(cArr, 0, read);
                } else {
                    return;
                }
            }
        } else {
            while (true) {
                j = reader.read(cArr, 0, bufferSize);
                if (j != -1) {
                    writer.write(cArr, 0, j);
                } else {
                    return;
                }
            }
        }
    }

    public static void copy(File file, File file2) throws IOException {
        if (file.isDirectory()) {
            copyDir(file, file2);
        } else {
            copyFile(file, file2);
        }
    }

    public static void copyDir(File file, File file2) throws IOException {
        if (!file2.exists()) {
            file2.mkdirs();
        } else if (!file2.isDirectory()) {
            throw new IllegalArgumentException(file2.toString());
        }
        file = file.listFiles();
        if (file != null) {
            for (int i = 0; i < file.length; i++) {
                String name = file[i].getName();
                if (!".".equals(name)) {
                    if (!"..".equals(name)) {
                        copy(file[i], new File(file2, name));
                    }
                }
            }
        }
    }

    public static void copyFile(File file, File file2) throws IOException {
        InputStream fileInputStream = new FileInputStream(file);
        OutputStream fileOutputStream = new FileOutputStream(file2);
        copy(fileInputStream, fileOutputStream);
        fileInputStream.close();
        fileOutputStream.close();
    }

    public static String toString(InputStream inputStream) throws IOException {
        return toString(inputStream, null);
    }

    public static String toString(InputStream inputStream, String str) throws IOException {
        Writer stringWriter = new StringWriter();
        copy(str == null ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, str), stringWriter);
        return stringWriter.toString();
    }

    public static String toString(Reader reader) throws IOException {
        Writer stringWriter = new StringWriter();
        copy(reader, stringWriter);
        return stringWriter.toString();
    }

    public static boolean delete(File file) {
        int i = 0;
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            while (listFiles != null && i < listFiles.length) {
                delete(listFiles[i]);
                i++;
            }
        }
        return file.delete();
    }

    public static void close(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (InputStream inputStream2) {
                LOG.ignore(inputStream2);
            }
        }
    }

    public static void close(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (Reader reader2) {
                LOG.ignore(reader2);
            }
        }
    }

    public static void close(Writer writer) {
        if (writer != null) {
            try {
                writer.close();
            } catch (Writer writer2) {
                LOG.ignore(writer2);
            }
        }
    }

    public static byte[] readBytes(InputStream inputStream) throws IOException {
        OutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static void close(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (OutputStream outputStream2) {
                LOG.ignore(outputStream2);
            }
        }
    }

    public static OutputStream getNullStream() {
        return __nullStream;
    }

    public static InputStream getClosedStream() {
        return __closedStream;
    }

    public static Writer getNullWriter() {
        return __nullWriter;
    }

    public static PrintWriter getNullPrintWriter() {
        return __nullPrintWriter;
    }
}
