package c.f.a.i;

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

/* compiled from: IOUtils.java */
/* loaded from: classes2.dex */
public class c {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                d.a(e);
            }
        }
    }

    public static InputStream b(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        return new ByteArrayInputStream(charSequence.toString().getBytes(str));
    }

    public static InputStream c(CharSequence charSequence) {
        return new ByteArrayInputStream(charSequence.toString().getBytes());
    }

    public static char[] d(InputStream inputStream) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        a(inputStream, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    public static String e(InputStream inputStream) throws IOException {
        return new String(c(inputStream));
    }

    public static boolean f(String str) {
        return g(str) && d(str);
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return e(new File(str));
    }

    public static long h(String str) {
        try {
            StatFs statFs = new StatFs(str);
            return Build.VERSION.SDK_INT >= 18 ? a(statFs, "getBlockSizeLong", "getAvailableBlocksLong") : a(statFs, "getBlockSize", "getAvailableBlocks");
        } catch (Exception e) {
            d.a(e);
            return 0L;
        }
    }

    public static String c(InputStream inputStream, String str) throws IOException {
        return new String(c(inputStream), str);
    }

    public static String e(Reader reader) throws IOException {
        return new String(c(reader));
    }

    public static void a(Flushable flushable) {
        if (flushable != null) {
            try {
                flushable.flush();
            } catch (Exception e) {
                d.a(e);
            }
        }
    }

    public static BufferedInputStream b(InputStream inputStream) {
        return inputStream instanceof BufferedInputStream ? (BufferedInputStream) inputStream : new BufferedInputStream(inputStream);
    }

    public static byte[] c(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(inputStream, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean e(String str) {
        if (!TextUtils.isEmpty(str)) {
            return c(new File(str));
        }
        return false;
    }

    public static BufferedReader b(Reader reader) {
        return reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
    }

    public static char[] d(Reader reader) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        a(reader, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    public static BufferedOutputStream a(OutputStream outputStream) {
        return outputStream instanceof BufferedOutputStream ? (BufferedOutputStream) outputStream : new BufferedOutputStream(outputStream);
    }

    public static String b(Reader reader, String str) throws IOException {
        return new String(c(reader), str);
    }

    public static BufferedWriter a(Writer writer) {
        return writer instanceof BufferedWriter ? (BufferedWriter) writer : new BufferedWriter(writer);
    }

    public static String b(byte[] bArr) {
        return new String(bArr);
    }

    public static boolean e(File file) {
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
                    e(file2);
                }
            }
            file.delete();
            return true;
        }
    }

    public static String a(byte[] bArr, String str) {
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException unused) {
            return new String(bArr);
        }
    }

    public static char[] b(CharSequence charSequence) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        a(charSequence, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    public static byte[] c(Reader reader) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(reader, byteArrayOutputStream);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean d(String str) {
        if (!TextUtils.isEmpty(str)) {
            return b(new File(str));
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0034: MOVE  (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:20:0x0034 */
    public static byte[] a(Object obj) {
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
                a((Closeable) objectOutputStream);
                a((Closeable) byteArrayOutputStream);
                return byteArray;
            } catch (IOException e3) {
                e = e3;
                d.a(e);
                a((Closeable) objectOutputStream);
                a((Closeable) byteArrayOutputStream);
                return null;
            }
        } catch (IOException e4) {
            e = e4;
            objectOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            a(closeable);
            a((Closeable) byteArrayOutputStream);
            throw th;
        }
    }

    public static char[] b(InputStream inputStream, String str) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        a(inputStream, charArrayWriter, str);
        return charArrayWriter.toCharArray();
    }

    public static boolean d(File file) {
        return e(file) && b(file);
    }

    public static boolean c(String str) {
        if (!TextUtils.isEmpty(str)) {
            return a(new File(str));
        }
        return false;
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(java.io.Reader r3, java.io.Reader r4) throws java.io.IOException {
        /*
            java.io.BufferedReader r3 = b(r3)
            java.io.BufferedReader r4 = b(r4)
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
        throw new UnsupportedOperationException("Method not decompiled: c.f.a.i.c.b(java.io.Reader, java.io.Reader):boolean");
    }

    public static boolean c(File file) {
        if (file.exists()) {
            e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    public static boolean b(String str) {
        return new File(str).canWrite();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object a(byte[] r4) {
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
            a(r4)
            a(r1)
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
            c.f.a.i.d.a(r2)     // Catch: all -> 0x0030
            a(r4)
            a(r1)
            return r0
        L_0x0030:
            r0 = move-exception
            r3 = r0
            r0 = r4
            r4 = r3
        L_0x0034:
            a(r0)
            a(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: c.f.a.i.c.a(byte[]):java.lang.Object");
    }

    public static boolean b(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                return true;
            }
            file.delete();
        }
        return file.mkdirs();
    }

    public static byte[] a(CharSequence charSequence) {
        return charSequence == null ? new byte[0] : charSequence.toString().getBytes();
    }

    public static byte[] a(CharSequence charSequence, String str) throws UnsupportedEncodingException {
        return charSequence == null ? new byte[0] : charSequence.toString().getBytes(str);
    }

    public static byte[] a(Reader reader, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        a(reader, byteArrayOutputStream, str);
        byteArrayOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static List<String> a(InputStream inputStream, String str) throws IOException {
        return a((Reader) new InputStreamReader(inputStream, str));
    }

    public static List<String> a(InputStream inputStream) throws IOException {
        return a((Reader) new InputStreamReader(inputStream));
    }

    public static List<String> a(Reader reader) throws IOException {
        BufferedReader b2 = b(reader);
        ArrayList arrayList = new ArrayList();
        for (String readLine = b2.readLine(); readLine != null; readLine = b2.readLine()) {
            arrayList.add(readLine);
        }
        return arrayList;
    }

    public static void a(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    public static void a(byte[] bArr, Writer writer) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr));
        }
    }

    public static void a(byte[] bArr, Writer writer, String str) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr, str));
        }
    }

    public static void a(char[] cArr, Writer writer) throws IOException {
        if (cArr != null) {
            writer.write(cArr);
        }
    }

    public static void a(char[] cArr, OutputStream outputStream) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes());
        }
    }

    public static void a(char[] cArr, OutputStream outputStream, String str) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes(str));
        }
    }

    public static void a(CharSequence charSequence, Writer writer) throws IOException {
        if (charSequence != null) {
            writer.write(charSequence.toString());
        }
    }

    public static void a(CharSequence charSequence, OutputStream outputStream) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes());
        }
    }

    public static void a(CharSequence charSequence, OutputStream outputStream, String str) throws IOException {
        if (charSequence != null) {
            outputStream.write(charSequence.toString().getBytes(str));
        }
    }

    public static void a(InputStream inputStream, OutputStream outputStream) throws IOException {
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

    public static void a(Reader reader, OutputStream outputStream) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
        a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    public static void a(InputStream inputStream, Writer writer) throws IOException {
        a(new InputStreamReader(inputStream), writer);
    }

    public static void a(Reader reader, OutputStream outputStream, String str) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str);
        a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    public static void a(InputStream inputStream, OutputStream outputStream, String str) throws IOException {
        a(new InputStreamReader(inputStream, str), outputStream);
    }

    public static void a(InputStream inputStream, Writer writer, String str) throws IOException {
        a(new InputStreamReader(inputStream, str), writer);
    }

    public static void a(Reader reader, Writer writer) throws IOException {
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

    public static boolean a(InputStream inputStream, InputStream inputStream2) throws IOException {
        BufferedInputStream b2 = b(inputStream);
        BufferedInputStream b3 = b(inputStream2);
        for (int read = b2.read(); -1 != read; read = b2.read()) {
            if (read != b3.read()) {
                return false;
            }
        }
        return b3.read() == -1;
    }

    public static boolean a(Reader reader, Reader reader2) throws IOException {
        BufferedReader b2 = b(reader);
        BufferedReader b3 = b(reader2);
        for (int read = b2.read(); -1 != read; read = b2.read()) {
            if (read != b3.read()) {
                return false;
            }
        }
        return b3.read() == -1;
    }

    private static long a(StatFs statFs, String str, String str2) {
        try {
            Method method = statFs.getClass().getMethod(str, new Class[0]);
            method.setAccessible(true);
            Method method2 = statFs.getClass().getMethod(str2, new Class[0]);
            method2.setAccessible(true);
            return ((Long) method.invoke(statFs, new Object[0])).longValue() * ((Long) method2.invoke(statFs, new Object[0])).longValue();
        } catch (Throwable th) {
            d.a(th);
            return 0L;
        }
    }

    public static boolean a(String str) {
        return new File(str).canRead();
    }

    public static boolean a(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                return true;
            }
            e(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }
}
