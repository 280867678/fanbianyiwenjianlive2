package com.lzy.okgo.p262f;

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
    public static void m10198a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                OkLogger.m10135a(e);
            }
        }
    }

    /* renamed from: a */
    public static void m10196a(Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (Exception e) {
                OkLogger.m10135a(e);
            }
        }
    }

    /* renamed from: a */
    public static InputStream m10180a(CharSequence charSequence) {
        return new ByteArrayInputStream(charSequence.toString().getBytes());
    }

    /* renamed from: a */
    public static InputStream m10176a(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        return new ByteArrayInputStream(charSequence.toString().getBytes(str));
    }

    /* renamed from: a */
    public static BufferedInputStream m10195a(InputStream inputStream) {
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream);
    }

    /* renamed from: a */
    public static BufferedOutputStream m10188a(OutputStream outputStream) {
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream);
    }

    /* renamed from: a */
    public static BufferedReader m10187a(Reader reader) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
    }

    /* renamed from: a */
    public static BufferedWriter m10181a(Writer writer) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer);
    }

    /* renamed from: b */
    public static String m10164b(InputStream inputStream) throws IOException {
        return new String(m10154c(inputStream));
    }

    /* renamed from: a */
    public static String m10189a(InputStream inputStream, String str) throws IOException {
        return new String(m10154c(inputStream), str);
    }

    /* renamed from: b */
    public static String m10162b(Reader reader) throws IOException {
        return new String(m10152c(reader));
    }

    /* renamed from: a */
    public static String m10182a(Reader reader, String str) throws IOException {
        return new String(m10152c(reader), str);
    }

    /* renamed from: a */
    public static String m10173a(byte[] bArr) {
        return new String(bArr);
    }

    /* renamed from: a */
    public static String m10169a(byte[] bArr, String str) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0034: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0034 */
    /* renamed from: a */
    public static byte[] m10175a(Object obj) {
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
                m10198a((Closeable) objectOutputStream);
                m10198a((Closeable) byteArrayOutputStream);
                return byteArray;
            } catch (IOException e3) {
                e = e3;
                OkLogger.m10135a(e);
                m10198a((Closeable) objectOutputStream);
                m10198a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            m10198a(closeable);
            m10198a((Closeable) byteArrayOutputStream);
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
    public static java.lang.Object m10156b(byte[] r4) {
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
            m10198a(r4)
            m10198a(r1)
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
            com.lzy.okgo.p262f.OkLogger.m10135a(r2)     // Catch: all -> 0x0030
            m10198a(r4)
            m10198a(r1)
            return r0
        L_0x0030:
            r0 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L_0x0034:
            m10198a(r0)
            m10198a(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.p262f.IOUtils.m10156b(byte[]):java.lang.Object");
    }

    /* renamed from: b */
    public static byte[] m10159b(CharSequence charSequence) {
        if (charSequence == null) {
            return new byte[0];
        }
        return charSequence.toString().getBytes();
    }

    /* renamed from: b */
    public static byte[] m10158b(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        if (charSequence == null) {
            return new byte[0];
        }
        return charSequence.toString().getBytes(str);
    }

    /* renamed from: c */
    public static byte[] m10154c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m10193a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: c */
    public static byte[] m10152c(Reader reader) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m10186a(reader, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static byte[] m10160b(Reader reader, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m10185a(reader, byteArrayOutputStream, str);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: c */
    public static char[] m10151c(CharSequence charSequence) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m10177a(charSequence, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: d */
    public static char[] m10148d(InputStream inputStream) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m10191a(inputStream, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: b */
    public static char[] m10163b(InputStream inputStream, String str) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m10190a(inputStream, charArrayWriter, str);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: d */
    public static char[] m10147d(Reader reader) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m10183a(reader, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: c */
    public static List<String> m10153c(InputStream inputStream, String str) throws IOException {
        return m10143e(new InputStreamReader(inputStream, str));
    }

    /* renamed from: e */
    public static List<String> m10144e(InputStream inputStream) throws IOException {
        return m10143e(new InputStreamReader(inputStream));
    }

    /* renamed from: e */
    public static List<String> m10143e(Reader reader) throws IOException {
        BufferedReader a = m10187a(reader);
        ArrayList arrayList = new ArrayList();
        for (String readLine = a.readLine(); readLine != null; readLine = a.readLine()) {
            arrayList.add(readLine);
        }
        return arrayList;
    }

    /* renamed from: a */
    public static void m10172a(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    /* renamed from: a */
    public static void m10171a(byte[] bArr, Writer writer) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr));
        }
    }

    /* renamed from: a */
    public static void m10170a(byte[] bArr, Writer writer, String str) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr, str));
        }
    }

    /* renamed from: a */
    public static void m10166a(char[] cArr, Writer writer) throws IOException {
        if (cArr != null) {
            writer.write(cArr);
        }
    }

    /* renamed from: a */
    public static void m10168a(char[] cArr, OutputStream outputStream) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes());
        }
    }

    /* renamed from: a */
    public static void m10167a(char[] cArr, OutputStream outputStream, String str) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes(str));
        }
    }

    /* renamed from: a */
    public static void m10177a(CharSequence charSequence, Writer writer) throws IOException {
        if (charSequence != null) {
            writer.write(charSequence.toString());
        }
    }

    /* renamed from: a */
    public static void m10179a(CharSequence charSequence, OutputStream outputStream) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes());
        }
    }

    /* renamed from: a */
    public static void m10178a(CharSequence charSequence, OutputStream outputStream, String str) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes(str));
        }
    }

    /* renamed from: a */
    public static void m10193a(InputStream inputStream, OutputStream outputStream) throws IOException {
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
    public static void m10186a(Reader reader, OutputStream outputStream) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
        m10183a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static void m10191a(InputStream inputStream, Writer writer) throws IOException {
        m10183a(new InputStreamReader(inputStream), writer);
    }

    /* renamed from: a */
    public static void m10185a(Reader reader, OutputStream outputStream, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str);
        m10183a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static void m10192a(InputStream inputStream, OutputStream outputStream, String str) throws IOException {
        m10186a(new InputStreamReader(inputStream, str), outputStream);
    }

    /* renamed from: a */
    public static void m10190a(InputStream inputStream, Writer writer, String str) throws IOException {
        m10183a(new InputStreamReader(inputStream, str), writer);
    }

    /* renamed from: a */
    public static void m10183a(Reader reader, Writer writer) throws IOException {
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
    public static boolean m10194a(InputStream inputStream, InputStream inputStream2) throws IOException {
        BufferedInputStream a = m10195a(inputStream);
        BufferedInputStream a2 = m10195a(inputStream2);
        for (int read = a.read(); -1 != read; read = a.read()) {
            if (read != a2.read()) {
                return false;
            }
        }
        return a2.read() == -1;
    }

    /* renamed from: a */
    public static boolean m10184a(Reader reader, Reader reader2) throws IOException {
        BufferedReader a = m10187a(reader);
        BufferedReader a2 = m10187a(reader2);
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
    public static boolean m10161b(java.io.Reader r3, java.io.Reader r4) throws java.io.IOException {
        /*
            java.io.BufferedReader r3 = m10187a(r3)
            java.io.BufferedReader r4 = m10187a(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: com.lzy.okgo.p262f.IOUtils.m10161b(java.io.Reader, java.io.Reader):boolean");
    }

    /* renamed from: a */
    public static long m10174a(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return Build.VERSION.SDK_INT >= 18 ? m10199a(statFs, "getBlockSizeLong", "getAvailableBlocksLong") : m10199a(statFs, "getBlockSize", "getAvailableBlocks");
        } catch (Exception e) {
            OkLogger.m10135a(e);
            return 0L;
        }
    }

    /* renamed from: a */
    private static long m10199a(StatFs statFs, String str, String str2) {
        try {
            Method method = statFs.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            Method method2 = statFs.getClass().getMethod(str2, new Class[0]);
            method2.setAccessible(true);
            return ((Long) method.invoke(statFs, new Object[0])).longValue() * ((Long) method2.invoke(statFs, new Object[0])).longValue();
        } catch (Throwable th) {
            OkLogger.m10135a(th);
            return 0L;
        }
    }

    /* renamed from: b */
    public static boolean m10157b(String str) {
        return new File(str).canWrite();
    }

    /* renamed from: c */
    public static boolean m10150c(String str) {
        return new File(str).canRead();
    }

    /* renamed from: d */
    public static boolean m10146d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m10197a(new File(str));
        }
        return false;
    }

    /* renamed from: a */
    public static boolean m10197a(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            file.delete();
        }
        return file.mkdirs();
    }

    /* renamed from: e */
    public static boolean m10142e(String str) {
        return m10139h(str) && m10146d(str);
    }

    /* renamed from: b */
    public static boolean m10165b(File file) {
        return m10145e(file) && m10197a(file);
    }

    /* renamed from: f */
    public static boolean m10141f(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m10155c(new File(str));
        }
        return false;
    }

    /* renamed from: c */
    public static boolean m10155c(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                return true;
            }
            m10145e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: g */
    public static boolean m10140g(String str) {
        if (!TextUtils.isEmpty(str)) {
            return m10149d(new File(str));
        }
        return false;
    }

    /* renamed from: d */
    public static boolean m10149d(File file) {
        if (file.exists()) {
            m10145e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: h */
    public static boolean m10139h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return m10145e(new File(str));
    }

    /* renamed from: e */
    public static boolean m10145e(File file) {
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
                    m10145e(file2);
                }
            }
            file.delete();
            return true;
        }
    }
}
