package com.tencent.beacon.p023a.p028e;

import com.flurry.android.Constants;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.litepal.crud.LitePalSupport;
import com.tencent.beacon.base.net.p033c.CompressUtil;
import com.tencent.beacon.base.net.p033c.EncryUtil;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p026c.DeviceInfo;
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

/* renamed from: com.tencent.beacon.a.e.b */
/* loaded from: classes2.dex */
public class CoreUtils {

    /* renamed from: a */
    public static final Random f9886a = new Random();

    /* renamed from: b */
    public static final AtomicInteger f9887b = new AtomicInteger(0);

    /* renamed from: a */
    public static byte[] m12934a(Object obj) {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        if (!(obj instanceof Serializable)) {
            ELog.m12904b("not serial obj ", new Object[0]);
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            try {
                objectOutputStream.writeObject(obj);
                objectOutputStream.flush();
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                m12923a(objectOutputStream);
                m12923a(byteArrayOutputStream);
                return byteArray;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ELog.m12908a(th);
                    ELog.m12904b(th.getMessage(), new Object[0]);
                    m12923a(objectOutputStream);
                    m12923a(byteArrayOutputStream);
                    return null;
                } catch (Throwable th3) {
                    m12923a(objectOutputStream);
                    m12923a(byteArrayOutputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            objectOutputStream = null;
        }
    }

    /* renamed from: b */
    public static long m12921b() {
        return new Date().getTime() + BeaconInfo.m13006d().m13000j();
    }

    /* renamed from: c */
    public static String m12916c() {
        try {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
        } catch (Throwable th) {
            ELog.m12908a(th);
            return "";
        }
    }

    /* renamed from: d */
    public static Date m12914d(String str) {
        if (str != null && str.trim().length() > 0) {
            try {
                return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).parse(str);
            } catch (ParseException e) {
                ELog.m12908a(e);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static String m12913e(String str) {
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
            m12923a(fileInputStream);
        } catch (Exception unused2) {
            fileInputStream = fileInputStream;
            ELog.m12904b("Read file %s failed.", str);
            m12923a(fileInputStream);
            return str2;
        } catch (Throwable th3) {
            th = th3;
            m12923a(fileInputStream);
            throw th;
        }
        return str2;
    }

    /* renamed from: b */
    public static byte[] m12917b(byte[] bArr, int i, String str) {
        if (bArr == null || bArr.length <= 0 || i == -1) {
            return bArr;
        }
        try {
            return EncryUtil.m12788a(i, str, bArr);
        } catch (Throwable th) {
            ELog.m12897e("data length: " + bArr.length + ",type:" + i + ",key: " + str + ",error: " + th.getMessage(), new Object[0]);
            AttaReport b = AttaReport.m13056b();
            StringBuilder sb = new StringBuilder();
            sb.append("data length: ");
            sb.append(bArr.length);
            sb.append(",type:");
            sb.append(i);
            sb.append(",key: ");
            sb.append(str);
            b.m13059a("508", sb.toString(), th);
            return null;
        }
    }

    /* renamed from: c */
    public static String m12915c(String str) {
        try {
            byte[] digest = MessageDigest.getInstance(LitePalSupport.MD5).digest(str.getBytes(Charset.forName("UTF-8")));
            StringBuilder sb = new StringBuilder();
            for (byte b : digest) {
                int i = b & Constants.UNKNOWN;
                if (i < 16) {
                    sb.append(0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (Exception e) {
            ELog.m12908a(e);
            return str;
        }
    }

    /* renamed from: b */
    public static byte[] m12919b(byte[] bArr, int i) {
        if (bArr == null || i == -1) {
            return bArr;
        }
        ELog.m12909a("zp: %s len: %s", Integer.valueOf(i), Integer.valueOf(bArr.length));
        try {
            return CompressUtil.m12802a(i, bArr);
        } catch (Throwable th) {
            AttaReport b = AttaReport.m13056b();
            b.m13059a("509", "zipData length: " + bArr.length + ",type:" + i, th);
            ELog.m12908a(th);
            ELog.m12904b("err zp : %s", th.toString());
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m12918b(byte[] bArr, int i, int i2, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return m12924a(m12919b(bArr, i), i2, str);
        } catch (Throwable th) {
            ELog.m12908a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static String m12920b(String str) {
        String c = m12915c(str);
        if (c == null) {
            return c;
        }
        try {
            return c.substring(8, 24);
        } catch (Exception e) {
            ELog.m12908a(e);
            return c;
        }
    }

    /* renamed from: a */
    public static Object m12927a(byte[] bArr) {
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
                m12923a(objectInputStream);
                m12923a(byteArrayInputStream);
                return readObject;
            } catch (Throwable th2) {
                th = th2;
                try {
                    ELog.m12908a(th);
                    ELog.m12904b(th.getMessage(), new Object[0]);
                    m12923a(objectInputStream);
                    m12923a(byteArrayInputStream);
                    return null;
                } catch (Throwable th3) {
                    m12923a(objectInputStream);
                    m12923a(byteArrayInputStream);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            objectInputStream = null;
        }
    }

    /* renamed from: a */
    public static byte[] m12924a(byte[] bArr, int i, String str) {
        if (bArr == null || i == -1) {
            return bArr;
        }
        ELog.m12910a("CoreUtils", "encry data length:%d type: %d", Integer.valueOf(bArr.length), Integer.valueOf(i));
        try {
            return EncryUtil.m12785b(i, str, bArr);
        } catch (Throwable th) {
            ELog.m12908a(th);
            AttaReport b = AttaReport.m13056b();
            b.m13059a("507", "data length: " + bArr.length + ",type:" + i + ",key: " + str, th);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m12926a(byte[] bArr, int i) {
        if (bArr == null || i == -1) {
            return bArr;
        }
        ELog.m12909a("unzp: %s len: %s", Integer.valueOf(i), Integer.valueOf(bArr.length));
        try {
            return CompressUtil.m12800b(i, bArr);
        } catch (Throwable th) {
            AttaReport b = AttaReport.m13056b();
            b.m13059a("509", "unzipData length: " + bArr.length + ",type:" + i, th);
            ELog.m12908a(th);
            StringBuilder sb = new StringBuilder();
            sb.append("err unzp}");
            sb.append(th.toString());
            ELog.m12904b(sb.toString(), new Object[0]);
            return null;
        }
    }

    /* renamed from: a */
    public static byte[] m12925a(byte[] bArr, int i, int i2, String str) {
        try {
            return m12926a(m12917b(bArr, i2, str), i);
        } catch (Exception e) {
            ELog.m12908a(e);
            return null;
        }
    }

    /* renamed from: a */
    public static ArrayList<String> m12922a(String[] strArr) {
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
                        m12923a(bufferedReader2);
                        m12923a(bufferedReader);
                        return arrayList;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    try {
                        ELog.m12908a(th);
                        m12923a(bufferedReader2);
                        m12923a(bufferedReader);
                        return null;
                    } catch (Throwable th4) {
                        m12923a(bufferedReader2);
                        m12923a(bufferedReader);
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

    /* renamed from: a */
    public static String m12935a() {
        String d = DeviceInfo.m12984k().m12991d();
        BeaconInfo d2 = BeaconInfo.m13006d();
        String f = d2 != null ? d2.m13004f() : "";
        return m12920b(f + "_" + d + "_" + new Date().getTime() + "_" + (f9886a.nextInt(2147473647) + 1000));
    }

    /* renamed from: a */
    public static HashSet<String> m12928a(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        HashSet<String> hashSet = new HashSet<>(arrayList.size());
        hashSet.addAll(arrayList);
        return hashSet;
    }

    /* renamed from: a */
    public static int m12932a(String str, int i, int i2, int i3) {
        int i4;
        if (str != null) {
            try {
                try {
                    i4 = Integer.parseInt(str);
                } catch (Exception e) {
                    ELog.m12908a(e);
                    i4 = i;
                }
                if (i4 >= i2 && i4 <= i3) {
                    return i4;
                }
            } catch (Throwable th) {
                ELog.m12908a(th);
            }
        }
        return i;
    }

    /* renamed from: a */
    public static long m12931a(String str, long j, long j2, long j3) {
        long j4;
        if (str == null) {
            return j;
        }
        try {
            try {
                j4 = Long.parseLong(str);
            } catch (Exception e) {
                ELog.m12908a(e);
                j4 = j;
            }
            return (j4 < j2 || j4 > j3) ? j : j4;
        } catch (Throwable th) {
            ELog.m12908a(th);
            return j;
        }
    }

    /* renamed from: a */
    public static boolean m12930a(String str, boolean z) {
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
            ELog.m12908a(th);
            return z;
        }
    }

    /* renamed from: a */
    public static boolean m12933a(String str) {
        return str.startsWith("rqd_");
    }

    /* renamed from: a */
    public static String m12929a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String replace = (th.getMessage() + IOUtils.LINE_SEPARATOR_UNIX + stringWriter.getBuffer().toString()).replace("\t", ConstantUtils.PLACEHOLDER_STR_ONE).replace(IOUtils.LINE_SEPARATOR_UNIX, ConstantUtils.PLACEHOLDER_STR_ONE).replace("$", "-");
        return replace.length() > 10240 ? replace.substring(0, 10240) : replace;
    }

    /* renamed from: a */
    public static void m12923a(Closeable... closeableArr) {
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
