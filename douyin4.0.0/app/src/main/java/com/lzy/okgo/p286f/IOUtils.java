package com.lzy.okgo.p286f;

import android.os.Build;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.lzy.okgo.f.c */
/* loaded from: classes2.dex */
public class IOUtils {
    /* renamed from: a */
    public static void m12610a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                OkLogger.m12547a(e);
            }
        }
    }

    /* renamed from: a */
    public static void m12608a(Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (Exception e) {
                OkLogger.m12547a(e);
            }
        }
    }

    /* renamed from: a */
    public static InputStream m12592a(CharSequence charSequence) {
        return new ByteArrayInputStream(charSequence.toString().getBytes());
    }

    /* renamed from: a */
    public static InputStream m12588a(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        return new ByteArrayInputStream(charSequence.toString().getBytes(str));
    }

    /* renamed from: a */
    public static BufferedInputStream m12607a(InputStream inputStream) {
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream);
    }

    /* renamed from: a */
    public static BufferedOutputStream m12600a(OutputStream outputStream) {
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream);
    }

    /* renamed from: a */
    public static BufferedReader m12599a(Reader reader) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
    }

    /* renamed from: a */
    public static BufferedWriter m12593a(Writer writer) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer);
    }

    /* renamed from: b */
    public static String m12576b(InputStream inputStream) throws IOException {
        return new String(m12566c(inputStream));
    }

    /* renamed from: a */
    public static String m12601a(InputStream inputStream, String str) throws IOException {
        return new String(m12566c(inputStream), str);
    }

    /* renamed from: b */
    public static String m12574b(Reader reader) throws IOException {
        return new String(m12564c(reader));
    }

    /* renamed from: a */
    public static String m12594a(Reader reader, String str) throws IOException {
        return new String(m12564c(reader), str);
    }

    /* renamed from: a */
    public static String m12585a(byte[] bArr) {
        return new String(bArr);
    }

    /* renamed from: a */
    public static String m12581a(byte[] bArr, String str) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0034: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0034 */
    /* renamed from: a */
    public static byte[] m12587a(Object obj) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        ObjectOutputStream objectOutputStream;
        Closeable closeable = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e2) {
            e = e2;
            byteArrayOutputStream = null;
            objectOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                objectOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                m12610a((Closeable) objectOutputStream);
                m12610a((Closeable) byteArrayOutputStream);
                return byteArray;
            } catch (IOException e3) {
                e = e3;
                OkLogger.m12547a(e);
                m12610a((Closeable) objectOutputStream);
                m12610a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            m12610a(closeable);
            m12610a((Closeable) byteArrayOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object m12568b(byte[] r4) {
        /*
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            java.io.ByteArrayInputStream r1 = new java.io.ByteArrayInputStream     // Catch: all -> 0x0020, Exception -> 0x0023
            r1.<init>(r4)     // Catch: all -> 0x0020, Exception -> 0x0023
            java.io.ObjectInputStream r4 = new java.io.ObjectInputStream     // Catch: all -> 0x001b, Exception -> 0x001d
            r4.<init>(r1)     // Catch: all -> 0x001b, Exception -> 0x001d
            java.lang.Object r0 = r4.readObject()     // Catch: Exception -> 0x0019, all -> 0x0030
            m12610a(r4)
            m12610a(r1)
            return r0
        L_0x0019:
            r2 = move-exception
            goto L_0x0026
        L_0x001b:
            r4 = move-exception
            goto L_0x0034
        L_0x001d:
            r2 = move-exception
            r4 = r0
            goto L_0x0026
        L_0x0020:
            r4 = move-exception
            r1 = r0
            goto L_0x0034
        L_0x0023:
            r2 = move-exception
            r4 = r0
            r1 = r4
        L_0x0026:
            com.lzy.okgo.p286f.OkLogger.m12547a(r2)     // Catch: all -> 0x0030
            m12610a(r4)
            m12610a(r1)
            return r0
        L_0x0030:
            r0 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L_0x0034:
            m12610a(r0)
            m12610a(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.p286f.IOUtils.m12568b(byte[]):java.lang.Object");
    }

    /* renamed from: b */
    public static byte[] m12571b(CharSequence charSequence) {
        if (charSequence == null) {
            return new byte[0];
        }
        return charSequence.toString().getBytes();
    }

    /* renamed from: b */
    public static byte[] m12570b(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        if (charSequence == null) {
            return new byte[0];
        }
        return charSequence.toString().getBytes(str);
    }

    /* renamed from: c */
    public static byte[] m12566c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m12605a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: c */
    public static byte[] m12564c(Reader reader) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m12598a(reader, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static byte[] m12572b(Reader reader, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m12597a(reader, byteArrayOutputStream, str);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: c */
    public static char[] m12563c(CharSequence charSequence) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m12589a(charSequence, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: d */
    public static char[] m12560d(InputStream inputStream) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m12603a(inputStream, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: b */
    public static char[] m12575b(InputStream inputStream, String str) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m12602a(inputStream, charArrayWriter, str);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: d */
    public static char[] m12559d(Reader reader) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m12595a(reader, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: c */
    public static List<String> m12565c(InputStream inputStream, String str) throws IOException {
        return m12555e(new InputStreamReader(inputStream, str));
    }

    /* renamed from: e */
    public static List<String> m12556e(InputStream inputStream) throws IOException {
        return m12555e(new InputStreamReader(inputStream));
    }

    /* renamed from: e */
    public static List<String> m12555e(Reader reader) throws IOException {
        BufferedReader a = m12599a(reader);
        ArrayList arrayList = new ArrayList();
        for (String readLine = a.readLine(); readLine != null; readLine = a.readLine()) {
            arrayList.add(readLine);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m12584a(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    /* renamed from: a */
    public static void m12583a(byte[] bArr, Writer writer) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr));
        }
    }

    /* renamed from: a */
    public static void m12582a(byte[] bArr, Writer writer, String str) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr, str));
        }
    }

    /* renamed from: a */
    public static void m12578a(char[] cArr, Writer writer) throws IOException {
        if (cArr != null) {
            writer.write(cArr);
        }
    }

    /* renamed from: a */
    public static void m12580a(char[] cArr, OutputStream outputStream) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes());
        }
    }

    /* renamed from: a */
    public static void m12579a(char[] cArr, OutputStream outputStream, String str) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes(str));
        }
    }

    /* renamed from: a */
    public static void m12589a(CharSequence charSequence, Writer writer) throws IOException {
        if (charSequence != null) {
            writer.write(charSequence.toString());
        }
    }

    /* renamed from: a */
    public static void m12591a(CharSequence charSequence, OutputStream outputStream) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes());
        }
    }

    /* renamed from: a */
    public static void m12590a(CharSequence charSequence, OutputStream outputStream, String str) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes(str));
        }
    }

    /* renamed from: a */
    public static void m12605a(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static void m12598a(Reader reader, OutputStream outputStream) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
        m12595a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static void m12603a(InputStream inputStream, Writer writer) throws IOException {
        m12595a(new InputStreamReader(inputStream), writer);
    }

    /* renamed from: a */
    public static void m12597a(Reader reader, OutputStream outputStream, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str);
        m12595a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static void m12604a(InputStream inputStream, OutputStream outputStream, String str) throws IOException {
        m12598a(new InputStreamReader(inputStream, str), outputStream);
    }

    /* renamed from: a */
    public static void m12602a(InputStream inputStream, Writer writer, String str) throws IOException {
        m12595a(new InputStreamReader(inputStream, str), writer);
    }

    /* renamed from: a */
    public static void m12595a(Reader reader, Writer writer) throws IOException {
        char[] cArr = new char[4096];
        while (true) {
            int read = reader.read(cArr);
            if (-1 != read) {
                writer.write(cArr, 0, read);
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public static boolean m12606a(InputStream inputStream, InputStream inputStream2) throws IOException {
        BufferedInputStream a = m12607a(inputStream);
        BufferedInputStream a2 = m12607a(inputStream2);
        for (int read = a.read(); -1 != read; read = a.read()) {
            if (read != a2.read()) {
                return false;
            }
        }
        return a2.read() == -1;
    }

    /* renamed from: a */
    public static boolean m12596a(Reader reader, Reader reader2) throws IOException {
        BufferedReader a = m12599a(reader);
        BufferedReader a2 = m12599a(reader2);
        for (int read = a.read(); -1 != read; read = a.read()) {
            if (read != a2.read()) {
                return false;
            }
        }
        return a2.read() == -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002b, code lost:
        if (r0.equals(r1) == false) goto L_0x002f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x002d, code lost:
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0025, code lost:
        if (r1 == null) goto L_0x002d;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean m12573b(java.io.Reader r3, java.io.Reader r4) throws java.io.IOException {
        /*
            java.io.BufferedReader r3 = m12599a(r3)
            java.io.BufferedReader r4 = m12599a(r4)
            java.lang.String r0 = r3.readLine()
            java.lang.String r1 = r4.readLine()
        L_0x0010:
            if (r0 == 0) goto L_0x0023
            if (r1 == 0) goto L_0x0023
            boolean r2 = r0.equals(r1)
            if (r2 == 0) goto L_0x0023
            java.lang.String r0 = r3.readLine()
            java.lang.String r1 = r4.readLine()
            goto L_0x0010
        L_0x0023:
            if (r0 == 0) goto L_0x002f
            if (r1 == 0) goto L_0x002d
            boolean r3 = r0.equals(r1)
            if (r3 == 0) goto L_0x002f
        L_0x002d:
            r3 = 1
            goto L_0x0030
        L_0x002f:
            r3 = 0
        L_0x0030:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.p286f.IOUtils.m12573b(java.io.Reader, java.io.Reader):boolean");
    }

    /* renamed from: a */
    public static long m12586a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return Build.VERSION.SDK_INT >= 18 ? m12611a(statFs, "getBlockSizeLong", "getAvailableBlocksLong") : m12611a(statFs, "getBlockSize", "getAvailableBlocks");
        } catch (Exception e) {
            OkLogger.m12547a(e);
            return 0L;
        }
    }

    /* renamed from: a */
    private static long m12611a(StatFs statFs, String str, String str2) {
        try {
            Method method = statFs.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            Method method2 = statFs.getClass().getMethod(str2, new Class[0]);
            method2.setAccessible(true);
            return ((Long) method.invoke(statFs, new Object[0])).longValue() * ((Long) method2.invoke(statFs, new Object[0])).longValue();
        } catch (Throwable th) {
            OkLogger.m12547a(th);
            return 0L;
        }
    }

    /* renamed from: b */
    public static boolean m12569b(String str) {
        return new File(str).canWrite();
    }

    /* renamed from: c */
    public static boolean m12562c(String str) {
        return new File(str).canRead();
    }

    /* renamed from: d */
    public static boolean m12558d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m12609a(new File(str));
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m12609a(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            file.delete();
        }
        return file.mkdirs();
    }

    /* renamed from: e */
    public static boolean m12554e(String str) {
        return m12551h(str) && m12558d(str);
    }

    /* renamed from: b */
    public static boolean m12577b(File file) {
        return m12557e(file) && m12609a(file);
    }

    /* renamed from: f */
    public static boolean m12553f(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m12567c(new File(str));
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m12567c(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                return true;
            }
            m12557e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m12552g(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m12561d(new File(str));
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m12561d(File file) {
        if (file.exists()) {
            m12557e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m12551h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m12557e(new File(str));
    }

    /* renamed from: e */
    public static boolean m12557e(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            file.delete();
            return true;
        } else if (!file.isDirectory()) {
            return true;
        } else {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                for (File file2 : listFiles) {
                    m12557e(file2);
                }
            }
            file.delete();
            return true;
        }
    }
}
