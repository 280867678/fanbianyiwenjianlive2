package com.tencent.beacon.a.e;

import com.flurry.android.Constants;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.beacon.a.b.d;
import com.tencent.beacon.a.c.c;
import com.tencent.beacon.a.c.e;
import com.tencent.beacon.base.net.c.a;
import com.tencent.qcloud.core.util.IOUtils;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: CoreUtils.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    public static final Random f5978a = new Random();

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicInteger f5979b = new AtomicInteger(0);

    public static byte[] a(Object obj) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        if (!(obj instanceof Serializable)) {
            c.b("not serial obj ", new Object[0]);
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                objectOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                a(objectOutputStream);
                a(byteArrayOutputStream);
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                try {
                    c.a(th);
                    c.b(th.getMessage(), new Object[0]);
                    a(objectOutputStream);
                    a(byteArrayOutputStream);
                    return null;
                } catch (Throwable th3) {
                    a(objectOutputStream);
                    a(byteArrayOutputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            objectOutputStream = null;
        }
    }

    public static long b() {
        return new Date().getTime() + c.d().j();
    }

    public static String c() {
        try {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        } catch (Throwable th) {
            c.a(th);
            return "";
        }
    }

    public static Date d(String str) {
        if (str != null && str.trim().length() > 0) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(str);
            } catch (ParseException e2) {
                c.a(e2);
            }
        }
        return null;
    }

    public static String e(String str) {
        Throwable th;
        String str2 = "";
        FileInputStream fileInputStream = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[fileInputStream.available()];
            if (fileInputStream.read(bArr) > 0) {
                str2 = new String(bArr, "UTF-8");
            }
            a(fileInputStream);
        } catch (Exception unused2) {
            fileInputStream = fileInputStream;
            c.b("Read file %s failed.", str);
            a(fileInputStream);
            return str2;
        } catch (Throwable th3) {
            th = th3;
            a(fileInputStream);
            throw th;
        }
        return str2;
    }

    public static byte[] b(byte[] bArr, int i2, String str) {
        if (bArr == null || bArr.length <= 0 || i2 == -1) {
            return bArr;
        }
        try {
            return com.tencent.beacon.base.net.c.c.a(i2, str, bArr);
        } catch (Throwable th) {
            c.e("data length: " + bArr.length + ",type:" + i2 + ",key: " + str + ",error: " + th.getMessage(), new Object[0]);
            d b2 = d.b();
            StringBuilder sb = new StringBuilder();
            sb.append("data length: ");
            sb.append(bArr.length);
            sb.append(",type:");
            sb.append(i2);
            sb.append(",key: ");
            sb.append(str);
            b2.a("508", sb.toString(), th);
            return null;
        }
    }

    public static String c(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes(Charset.forName("UTF-8")));
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                int i2 = b2 & Constants.UNKNOWN;
                if (i2 < 16) {
                    sb.append(0);
                }
                sb.append(Integer.toHexString(i2));
            }
            return sb.toString();
        } catch (Exception e2) {
            c.a(e2);
            return str;
        }
    }

    public static byte[] b(byte[] bArr, int i2) {
        if (bArr == null || i2 == -1) {
            return bArr;
        }
        c.a("zp: %s len: %s", Integer.valueOf(i2), Integer.valueOf(bArr.length));
        try {
            return a.a(i2, bArr);
        } catch (Throwable th) {
            d b2 = d.b();
            b2.a("509", "zipData length: " + bArr.length + ",type:" + i2, th);
            c.a(th);
            c.b("err zp : %s", th.toString());
            return null;
        }
    }

    public static byte[] b(byte[] bArr, int i2, int i3, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return a(b(bArr, i2), i3, str);
        } catch (Throwable th) {
            c.a(th);
            return null;
        }
    }

    public static String b(String str) {
        String c2 = c(str);
        if (c2 == null) {
            return c2;
        }
        try {
            return c2.substring(8, 24);
        } catch (Exception e2) {
            c.a(e2);
            return c2;
        }
    }

    public static Object a(byte[] bArr) {
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr == null) {
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        try {
            objectInputStream = new ObjectInputStream(byteArrayInputStream);
            try {
                Object readObject = objectInputStream.readObject();
                a(objectInputStream);
                a(byteArrayInputStream);
                return readObject;
            } catch (Throwable th2) {
                th = th2;
                try {
                    c.a(th);
                    c.b(th.getMessage(), new Object[0]);
                    a(objectInputStream);
                    a(byteArrayInputStream);
                    return null;
                } catch (Throwable th3) {
                    a(objectInputStream);
                    a(byteArrayInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
    }

    public static byte[] a(byte[] bArr, int i2, String str) {
        if (bArr == null || i2 == -1) {
            return bArr;
        }
        c.a("CoreUtils", "encry data length:%d type: %d", Integer.valueOf(bArr.length), Integer.valueOf(i2));
        try {
            return com.tencent.beacon.base.net.c.c.b(i2, str, bArr);
        } catch (Throwable th) {
            c.a(th);
            d b2 = d.b();
            b2.a("507", "data length: " + bArr.length + ",type:" + i2 + ",key: " + str, th);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, int i2) {
        if (bArr == null || i2 == -1) {
            return bArr;
        }
        c.a("unzp: %s len: %s", Integer.valueOf(i2), Integer.valueOf(bArr.length));
        try {
            return a.b(i2, bArr);
        } catch (Throwable th) {
            d b2 = d.b();
            b2.a("509", "unzipData length: " + bArr.length + ",type:" + i2, th);
            c.a(th);
            StringBuilder sb = new StringBuilder();
            sb.append("err unzp}");
            sb.append(th.toString());
            c.b(sb.toString(), new Object[0]);
            return null;
        }
    }

    public static byte[] a(byte[] bArr, int i2, int i3, String str) {
        try {
            return a(b(bArr, i3, str), i2);
        } catch (Exception e2) {
            c.a(e2);
            return null;
        }
    }

    public static ArrayList<String> a(String[] strArr) {
        Throwable th;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            Process exec = Runtime.getRuntime().exec(strArr);
            bufferedReader2 = new BufferedReader(new InputStreamReader(exec.getInputStream(), Charset.forName("UTF-8")));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    }
                    arrayList.add(readLine);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            }
            bufferedReader = new BufferedReader(new InputStreamReader(exec.getErrorStream(), Charset.forName("UTF-8")));
            while (true) {
                try {
                    String readLine2 = bufferedReader.readLine();
                    if (readLine2 != null) {
                        arrayList.add(readLine2);
                    } else {
                        a(bufferedReader2);
                        a(bufferedReader);
                        return arrayList;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        c.a(th);
                        a(bufferedReader2);
                        a(bufferedReader);
                        return null;
                    } catch (Throwable th4) {
                        a(bufferedReader2);
                        a(bufferedReader);
                        throw th4;
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            bufferedReader2 = null;
            bufferedReader = null;
        }
    }

    public static String a() {
        String d2 = e.k().d();
        c d3 = c.d();
        String f2 = d3 != null ? d3.f() : "";
        return b(f2 + "_" + d2 + "_" + new Date().getTime() + "_" + (f5978a.nextInt(2147473647) + 1000));
    }

    public static HashSet<String> a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        HashSet<String> hashSet = new HashSet<>(arrayList.size());
        hashSet.addAll(arrayList);
        return hashSet;
    }

    public static int a(String str, int i2, int i3, int i4) {
        int i5;
        if (str != null) {
            try {
                try {
                    i5 = Integer.parseInt(str);
                } catch (Exception e2) {
                    c.a(e2);
                    i5 = i2;
                }
                if (i5 >= i3 && i5 <= i4) {
                    return i5;
                }
            } catch (Throwable th) {
                c.a(th);
            }
        }
        return i2;
    }

    public static long a(String str, long j, long j2, long j3) {
        long j4;
        if (str == null) {
            return j;
        }
        try {
            try {
                j4 = Long.parseLong(str);
            } catch (Exception e2) {
                c.a(e2);
                j4 = j;
            }
            return (j4 < j2 || j4 > j3) ? j : j4;
        } catch (Throwable th) {
            c.a(th);
            return j;
        }
    }

    public static boolean a(String str, boolean z) {
        if (str == null) {
            return z;
        }
        try {
            if (str.toLowerCase().equals("y")) {
                return true;
            }
            if (str.toLowerCase().equals("n")) {
                return false;
            }
            return z;
        } catch (Throwable th) {
            c.a(th);
            return z;
        }
    }

    public static boolean a(String str) {
        return str.startsWith("rqd_");
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String replace = (th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + stringWriter.getBuffer().toString()).replace("\t", ConstantUtils.PLACEHOLDER_STR_ONE).replace(IOUtils.LINE_SEPARATOR_UNIX, ConstantUtils.PLACEHOLDER_STR_ONE).replace("$", "-");
        return replace.length() > 10240 ? replace.substring(0, 10240) : replace;
    }

    public static void a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Exception unused) {
                }
            }
        }
    }
}
