package org.seamless.util.p595a;

import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;

/* renamed from: org.seamless.util.a.c */
/* loaded from: classes.dex */
public class C21464c {

    /* renamed from: a */
    public static final String f66335a;

    /* renamed from: b */
    private static final int f66336b = 4096;

    /* renamed from: org.seamless.util.a.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC21465a {
        /* renamed from: a */
        void m1334a(File file);
    }

    /* renamed from: a */
    public static String m1361a(String str, String str2) {
        if (str == null || str.length() <= 0) {
            return "";
        }
        if (str.startsWith("/")) {
            if (str.startsWith(str2)) {
                str = str.substring(str2.length());
            } else {
                str = str2 + str;
            }
        } else if (str.endsWith("/")) {
            str = str.substring(0, str.length() - 1);
        }
        return str.startsWith("/") ? str.substring(1) : str;
    }

    /* renamed from: a */
    public static void m1387a(File file, String str, String str2) {
        File[] listFiles;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                m1387a(file2, str, str2);
                file2.renameTo(new File(file, file2.getName().replace(str, str2)));
            } else {
                file2.renameTo(new File(file, file2.getName().replace(str, str2)));
            }
        }
    }

    /* renamed from: a */
    public static void m1386a(File file, AbstractC21465a aVar) {
        aVar.m1334a(file);
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                m1386a(file2, aVar);
            }
        }
    }

    /* renamed from: a */
    public static boolean m1390a(File file) {
        File[] listFiles;
        if (file.exists() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    m1390a(file2);
                } else {
                    file2.delete();
                }
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    public static void m1389a(File file, File file2) throws IOException {
        FileChannel fileChannel;
        Throwable th;
        if (!file2.exists()) {
            file2.createNewFile();
        }
        FileChannel fileChannel2 = null;
        try {
            FileChannel channel = new FileInputStream(file).getChannel();
            try {
                fileChannel = new FileOutputStream(file2).getChannel();
                try {
                    fileChannel.transferFrom(channel, 0L, channel.size());
                    if (channel != null) {
                        channel.close();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileChannel2 = channel;
                    if (fileChannel2 != null) {
                        fileChannel2.close();
                    }
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                fileChannel2 = channel;
                fileChannel = null;
            }
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
        }
    }

    /* renamed from: a */
    public static byte[] m1381a(InputStream inputStream) throws IOException {
        return m1338d(inputStream);
    }

    /* renamed from: b */
    public static byte[] m1349b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return m1381a(fileInputStream);
        } finally {
            fileInputStream.close();
        }
    }

    /* renamed from: a */
    public static void m1373a(OutputStream outputStream, byte[] bArr) throws IOException {
        m1356a(bArr, outputStream);
    }

    /* renamed from: a */
    public static void m1382a(File file, byte[] bArr) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("File should not be null.");
        } else if (!file.exists()) {
            throw new FileNotFoundException("File does not exist: " + file);
        } else if (!file.isFile()) {
            throw new IllegalArgumentException("Should not be a directory: " + file);
        } else if (file.canWrite()) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                m1373a(fileOutputStream, bArr);
                fileOutputStream.flush();
            } finally {
                fileOutputStream.close();
            }
        } else {
            throw new IllegalArgumentException("File cannot be written: " + file);
        }
    }

    /* renamed from: a */
    public static void m1374a(OutputStream outputStream, String str) throws IOException {
        m1363a(str, outputStream, "UTF-8");
    }

    /* renamed from: a */
    public static void m1388a(File file, String str) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("File should not be null.");
        } else if (!file.exists()) {
            throw new FileNotFoundException("File does not exist: " + file);
        } else if (!file.isFile()) {
            throw new IllegalArgumentException("Should not be a directory: " + file);
        } else if (file.canWrite()) {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                m1374a(fileOutputStream, str);
                fileOutputStream.flush();
            } finally {
                fileOutputStream.close();
            }
        } else {
            throw new IllegalArgumentException("File cannot be written: " + file);
        }
    }

    /* renamed from: b */
    public static String m1348b(InputStream inputStream) throws IOException {
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                }
                sb.append(readLine);
                sb.append(System.getProperty("line.separator"));
            }
            return sb.length() > 0 ? sb.toString() : "";
        }
        throw new IllegalArgumentException("Inputstream was null");
    }

    /* renamed from: c */
    public static String m1341c(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            return m1348b(fileInputStream);
        } finally {
            fileInputStream.close();
        }
    }

    /* renamed from: a */
    public static String[] m1385a(File file, boolean z) throws IOException {
        return m1384a(file, z, (Character) null);
    }

    /* renamed from: a */
    public static String[] m1384a(File file, boolean z, Character ch) throws IOException {
        return m1383a(file, z, ch, false);
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: a */
    public static String[] m1383a(File file, boolean z, Character ch, boolean z2) throws IOException {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    if (ch != null) {
                        if (readLine.matches("^\\s*" + ch + ".*")) {
                        }
                    }
                    if (z) {
                        readLine = readLine.trim();
                    }
                    if (!z2 || readLine.length() != 0) {
                        arrayList.add(readLine);
                    }
                } else {
                    bufferedReader.close();
                    return (String[]) arrayList.toArray(new String[arrayList.size()]);
                }
            } catch (Throwable th) {
                bufferedReader.close();
                throw th;
            }
        }
    }

    static {
        StringWriter stringWriter = new StringWriter(4);
        new PrintWriter(stringWriter).println();
        f66335a = stringWriter.toString();
    }

    /* renamed from: a */
    public static void m1372a(Reader reader) {
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1366a(Writer writer) {
        if (writer != null) {
            try {
                writer.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: c */
    public static void m1340c(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m1375a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: d */
    public static byte[] m1338d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m1379a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: b */
    public static byte[] m1345b(Reader reader) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m1371a(reader, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static byte[] m1367a(Reader reader, String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m1370a(reader, byteArrayOutputStream, str);
        return byteArrayOutputStream.toByteArray();
    }

    /* renamed from: a */
    public static byte[] m1365a(String str) throws IOException {
        return str.getBytes();
    }

    /* renamed from: e */
    public static char[] m1336e(InputStream inputStream) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m1378a(inputStream, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: a */
    public static char[] m1376a(InputStream inputStream, String str) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m1377a(inputStream, charArrayWriter, str);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: c */
    public static char[] m1339c(Reader reader) throws IOException {
        CharArrayWriter charArrayWriter = new CharArrayWriter();
        m1368a(reader, charArrayWriter);
        return charArrayWriter.toCharArray();
    }

    /* renamed from: f */
    public static String m1335f(InputStream inputStream) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m1378a(inputStream, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: b */
    public static String m1346b(InputStream inputStream, String str) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m1377a(inputStream, stringWriter, str);
        return stringWriter.toString();
    }

    /* renamed from: d */
    public static String m1337d(Reader reader) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m1368a(reader, stringWriter);
        return stringWriter.toString();
    }

    /* renamed from: a */
    public static String m1357a(byte[] bArr) throws IOException {
        return new String(bArr);
    }

    /* renamed from: a */
    public static String m1353a(byte[] bArr, String str) throws IOException {
        if (str == null) {
            return new String(bArr);
        }
        return new String(bArr, str);
    }

    /* renamed from: b */
    public static InputStream m1343b(String str) {
        return new ByteArrayInputStream(str.getBytes());
    }

    /* renamed from: b */
    public static InputStream m1342b(String str, String str2) throws IOException {
        return new ByteArrayInputStream(str2 != null ? str.getBytes(str2) : str.getBytes());
    }

    /* renamed from: a */
    public static void m1356a(byte[] bArr, OutputStream outputStream) throws IOException {
        if (bArr != null) {
            outputStream.write(bArr);
        }
    }

    /* renamed from: a */
    public static void m1355a(byte[] bArr, Writer writer) throws IOException {
        if (bArr != null) {
            writer.write(new String(bArr));
        }
    }

    /* renamed from: a */
    public static void m1354a(byte[] bArr, Writer writer, String str) throws IOException {
        if (bArr == null) {
            return;
        }
        if (str == null) {
            m1355a(bArr, writer);
        } else {
            writer.write(new String(bArr, str));
        }
    }

    /* renamed from: a */
    public static void m1350a(char[] cArr, Writer writer) throws IOException {
        if (cArr != null) {
            writer.write(cArr);
        }
    }

    /* renamed from: a */
    public static void m1352a(char[] cArr, OutputStream outputStream) throws IOException {
        if (cArr != null) {
            outputStream.write(new String(cArr).getBytes());
        }
    }

    /* renamed from: a */
    public static void m1351a(char[] cArr, OutputStream outputStream, String str) throws IOException {
        if (cArr == null) {
            return;
        }
        if (str == null) {
            m1352a(cArr, outputStream);
        } else {
            outputStream.write(new String(cArr).getBytes(str));
        }
    }

    /* renamed from: a */
    public static void m1362a(String str, Writer writer) throws IOException {
        if (str != null) {
            writer.write(str);
        }
    }

    /* renamed from: a */
    public static void m1364a(String str, OutputStream outputStream) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes());
        }
    }

    /* renamed from: a */
    public static void m1363a(String str, OutputStream outputStream, String str2) throws IOException {
        if (str == null) {
            return;
        }
        if (str2 == null) {
            m1364a(str, outputStream);
        } else {
            outputStream.write(str.getBytes(str2));
        }
    }

    /* renamed from: a */
    public static void m1358a(StringBuffer stringBuffer, Writer writer) throws IOException {
        if (stringBuffer != null) {
            writer.write(stringBuffer.toString());
        }
    }

    /* renamed from: a */
    public static void m1360a(StringBuffer stringBuffer, OutputStream outputStream) throws IOException {
        if (stringBuffer != null) {
            outputStream.write(stringBuffer.toString().getBytes());
        }
    }

    /* renamed from: a */
    public static void m1359a(StringBuffer stringBuffer, OutputStream outputStream, String str) throws IOException {
        if (stringBuffer == null) {
            return;
        }
        if (str == null) {
            m1360a(stringBuffer, outputStream);
        } else {
            outputStream.write(stringBuffer.toString().getBytes(str));
        }
    }

    /* renamed from: a */
    public static int m1379a(InputStream inputStream, OutputStream outputStream) throws IOException {
        long b = m1347b(inputStream, outputStream);
        if (b > 2147483647L) {
            return -1;
        }
        return (int) b;
    }

    /* renamed from: b */
    public static long m1347b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j = 0;
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 == read) {
                return j;
            }
            outputStream.write(bArr, 0, read);
            j += read;
        }
    }

    /* renamed from: a */
    public static void m1378a(InputStream inputStream, Writer writer) throws IOException {
        m1368a(new InputStreamReader(inputStream), writer);
    }

    /* renamed from: a */
    public static void m1377a(InputStream inputStream, Writer writer, String str) throws IOException {
        if (str == null) {
            m1378a(inputStream, writer);
        } else {
            m1368a(new InputStreamReader(inputStream, str), writer);
        }
    }

    /* renamed from: a */
    public static int m1368a(Reader reader, Writer writer) throws IOException {
        long b = m1344b(reader, writer);
        if (b > 2147483647L) {
            return -1;
        }
        return (int) b;
    }

    /* renamed from: b */
    public static long m1344b(Reader reader, Writer writer) throws IOException {
        char[] cArr = new char[4096];
        long j = 0;
        while (true) {
            int read = reader.read(cArr);
            if (-1 == read) {
                return j;
            }
            writer.write(cArr, 0, read);
            j += read;
        }
    }

    /* renamed from: a */
    public static void m1371a(Reader reader, OutputStream outputStream) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
        m1368a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static void m1370a(Reader reader, OutputStream outputStream, String str) throws IOException {
        if (str == null) {
            m1371a(reader, outputStream);
            return;
        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, str);
        m1368a(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* renamed from: a */
    public static boolean m1380a(InputStream inputStream, InputStream inputStream2) throws IOException {
        if (!(inputStream instanceof BufferedInputStream)) {
            inputStream = new BufferedInputStream(inputStream);
        }
        if (!(inputStream2 instanceof BufferedInputStream)) {
            inputStream2 = new BufferedInputStream(inputStream2);
        }
        for (int read = inputStream.read(); -1 != read; read = inputStream.read()) {
            if (read != inputStream2.read()) {
                return false;
            }
        }
        return inputStream2.read() == -1;
    }

    /* renamed from: a */
    public static boolean m1369a(Reader reader, Reader reader2) throws IOException {
        if (!(reader instanceof BufferedReader)) {
            reader = new BufferedReader(reader);
        }
        if (!(reader2 instanceof BufferedReader)) {
            reader2 = new BufferedReader(reader2);
        }
        for (int read = reader.read(); -1 != read; read = reader.read()) {
            if (read != reader2.read()) {
                return false;
            }
        }
        return reader2.read() == -1;
    }
}
