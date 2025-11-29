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
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;
import org.eclipse.jetty.util.p579h.ExecutorC20939b;

/* renamed from: org.eclipse.jetty.util.k */
/* loaded from: classes.dex */
public class C20950k {

    /* renamed from: a */
    public static final String f65289a = "\r\n";

    /* renamed from: d */
    private static final AbstractC20904e f65292d = C20902d.m3444a(C20950k.class);

    /* renamed from: b */
    public static final byte[] f65290b = {13, 10};

    /* renamed from: c */
    public static int f65291c = 65536;

    /* renamed from: e */
    private static C20954c f65293e = new C20954c();

    /* renamed from: f */
    private static C20952a f65294f = new C20952a();

    /* renamed from: g */
    private static C20955d f65295g = new C20955d();

    /* renamed from: h */
    private static PrintWriter f65296h = new PrintWriter(f65295g);

    /* renamed from: org.eclipse.jetty.util.k$e */
    /* loaded from: classes.dex */
    private static class C20956e {

        /* renamed from: a */
        static final ExecutorC20939b f65301a = new ExecutorC20939b();

        private C20956e() {
        }

        static {
            try {
                f65301a.start();
            } catch (Exception e) {
                C20950k.f65292d.mo3407a(e);
                System.exit(1);
            }
        }
    }

    /* renamed from: org.eclipse.jetty.util.k$b */
    /* loaded from: classes.dex */
    static class RunnableC20953b implements Runnable {

        /* renamed from: a */
        InputStream f65297a;

        /* renamed from: b */
        OutputStream f65298b;

        /* renamed from: c */
        Reader f65299c;

        /* renamed from: d */
        Writer f65300d;

        RunnableC20953b(InputStream inputStream, OutputStream outputStream) {
            this.f65297a = inputStream;
            this.f65298b = outputStream;
            this.f65299c = null;
            this.f65300d = null;
        }

        RunnableC20953b(Reader reader, Writer writer) {
            this.f65297a = null;
            this.f65298b = null;
            this.f65299c = reader;
            this.f65300d = writer;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (this.f65297a != null) {
                    C20950k.m3093a(this.f65297a, this.f65298b, -1L);
                } else {
                    C20950k.m3088a(this.f65299c, this.f65300d, -1L);
                }
            } catch (IOException e) {
                C20950k.f65292d.mo3390d(e);
                try {
                    if (this.f65298b != null) {
                        this.f65298b.close();
                    }
                    if (this.f65300d != null) {
                        this.f65300d.close();
                    }
                } catch (IOException e2) {
                    C20950k.f65292d.mo3390d(e2);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3094a(InputStream inputStream, OutputStream outputStream) {
        try {
            RunnableC20953b bVar = new RunnableC20953b(inputStream, outputStream);
            if (!C20956e.f65301a.dispatch(bVar)) {
                bVar.run();
            }
        } catch (Exception e) {
            f65292d.mo3407a(e);
        }
    }

    /* renamed from: b */
    public static void m3083b(InputStream inputStream, OutputStream outputStream) throws IOException {
        m3093a(inputStream, outputStream, -1L);
    }

    /* renamed from: a */
    public static void m3089a(Reader reader, Writer writer) {
        try {
            RunnableC20953b bVar = new RunnableC20953b(reader, writer);
            if (!C20956e.f65301a.dispatch(bVar)) {
                bVar.run();
            }
        } catch (Exception e) {
            f65292d.mo3407a(e);
        }
    }

    /* renamed from: b */
    public static void m3081b(Reader reader, Writer writer) throws IOException {
        m3088a(reader, writer, -1L);
    }

    /* renamed from: a */
    public static void m3093a(InputStream inputStream, OutputStream outputStream, long j) throws IOException {
        byte[] bArr = new byte[f65291c];
        if (j >= 0) {
            while (j > 0) {
                int i = f65291c;
                if (j < i) {
                    i = (int) j;
                }
                int read = inputStream.read(bArr, 0, i);
                if (read != -1) {
                    j -= read;
                    outputStream.write(bArr, 0, read);
                } else {
                    return;
                }
            }
            return;
        }
        while (true) {
            int read2 = inputStream.read(bArr, 0, f65291c);
            if (read2 >= 0) {
                outputStream.write(bArr, 0, read2);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m3088a(Reader reader, Writer writer, long j) throws IOException {
        int read;
        int i;
        char[] cArr = new char[f65291c];
        if (j >= 0) {
            while (j > 0) {
                int i2 = f65291c;
                if (j < i2) {
                    i = reader.read(cArr, 0, (int) j);
                } else {
                    i = reader.read(cArr, 0, i2);
                }
                if (i != -1) {
                    j -= i;
                    writer.write(cArr, 0, i);
                } else {
                    return;
                }
            }
        } else if (writer instanceof PrintWriter) {
            PrintWriter printWriter = (PrintWriter) writer;
            while (!printWriter.checkError() && (read = reader.read(cArr, 0, f65291c)) != -1) {
                writer.write(cArr, 0, read);
            }
        } else {
            while (true) {
                int read2 = reader.read(cArr, 0, f65291c);
                if (read2 != -1) {
                    writer.write(cArr, 0, read2);
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public static void m3096a(File file, File file2) throws IOException {
        if (file.isDirectory()) {
            m3085b(file, file2);
        } else {
            m3079c(file, file2);
        }
    }

    /* renamed from: b */
    public static void m3085b(File file, File file2) throws IOException {
        if (!file2.exists()) {
            file2.mkdirs();
        } else if (!file2.isDirectory()) {
            throw new IllegalArgumentException(file2.toString());
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (int i = 0; i < listFiles.length; i++) {
                String name = listFiles[i].getName();
                if (!".".equals(name) && !"..".equals(name)) {
                    m3096a(listFiles[i], new File(file2, name));
                }
            }
        }
    }

    /* renamed from: c */
    public static void m3079c(File file, File file2) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        m3083b(fileInputStream, fileOutputStream);
        fileInputStream.close();
        fileOutputStream.close();
    }

    /* renamed from: a */
    public static String m3095a(InputStream inputStream) throws IOException {
        return m3092a(inputStream, (String) null);
    }

    /* renamed from: a */
    public static String m3092a(InputStream inputStream, String str) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m3081b(str == null ? new InputStreamReader(inputStream) : new InputStreamReader(inputStream, str), stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static String m3090a(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m3081b(reader, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static boolean m3097a(File file) {
        if (!file.exists()) {
            return false;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            for (int i = 0; listFiles != null && i < listFiles.length; i++) {
                m3097a(listFiles[i]);
            }
        }
        return file.delete();
    }

    /* renamed from: b */
    public static void m3084b(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                f65292d.mo3390d(e);
            }
        }
    }

    /* renamed from: b */
    public static void m3082b(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e) {
                f65292d.mo3390d(e);
            }
        }
    }

    /* renamed from: a */
    public static void m3087a(Writer writer) {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException e) {
                f65292d.mo3390d(e);
            }
        }
    }

    /* renamed from: c */
    public static byte[] m3078c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m3083b(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static void m3091a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e) {
                f65292d.mo3390d(e);
            }
        }
    }

    /* renamed from: a */
    public static OutputStream m3098a() {
        return f65293e;
    }

    /* renamed from: b */
    public static InputStream m3086b() {
        return f65294f;
    }

    /* renamed from: org.eclipse.jetty.util.k$c */
    /* loaded from: classes.dex */
    private static class C20954c extends OutputStream {
        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.OutputStream
        public void write(int i) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
        }

        private C20954c() {
        }
    }

    /* renamed from: org.eclipse.jetty.util.k$a */
    /* loaded from: classes.dex */
    private static class C20952a extends InputStream {
        @Override // java.io.InputStream
        public int read() throws IOException {
            return -1;
        }

        private C20952a() {
        }
    }

    /* renamed from: c */
    public static Writer m3080c() {
        return f65295g;
    }

    /* renamed from: d */
    public static PrintWriter m3077d() {
        return f65296h;
    }

    /* renamed from: org.eclipse.jetty.util.k$d */
    /* loaded from: classes.dex */
    private static class C20955d extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }

        @Override // java.io.Writer
        public void write(int i) {
        }

        @Override // java.io.Writer
        public void write(String str) {
        }

        @Override // java.io.Writer
        public void write(String str, int i, int i2) {
        }

        @Override // java.io.Writer
        public void write(char[] cArr) {
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
        }

        private C20955d() {
        }
    }
}
