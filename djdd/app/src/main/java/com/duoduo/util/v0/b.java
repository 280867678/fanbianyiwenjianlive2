package com.duoduo.util.v0;

import android.os.Process;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* compiled from: Logger.java */
/* loaded from: classes.dex */
public class b {
    public static final int ASSERT = 7;
    public static final int DEBUG = 3;
    public static final int ERROR = 6;
    public static final int INFO = 4;
    public static final int VERBOSE = 2;
    public static final int WARN = 5;

    /* renamed from: e  reason: collision with root package name */
    private static Map<String, b> f5023e;

    /* renamed from: a  reason: collision with root package name */
    private int f5024a;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f5025b = false;

    /* renamed from: c  reason: collision with root package name */
    private final Object f5026c = new Object();

    /* renamed from: d  reason: collision with root package name */
    private String f5027d;

    private b(String str, int i2) {
        this.f5024a = 4;
        this.f5027d = null;
        this.f5027d = str;
        this.f5024a = i2;
    }

    public static b a(String str) {
        return a(str, 2);
    }

    /* renamed from: ًًًٌٍََُُِِِِّْْْْْْٜٜٜٜٕٜٖٖٜٟٚٛ٘ٝٛٗٙٞٞ٘  reason: not valid java name and contains not printable characters */
    private static int m4119(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1722182979);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍَُُِِِِّّٜٟٜٟٜٜٕٜٕٞٚٙٞٚٞ٘٘ٓٙٓٛٗ٘  reason: not valid java name and contains not printable characters */
    private static String m4120(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25023));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12897));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 55904));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
        this.f5025b = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        this.f5025b = true;
    }

    public int d(String str, String str2) {
        if (str2 == null || str == null) {
            return -1;
        }
        return this.f5025b ? Log.v(str, str2) : a(2, str, str2);
    }

    public int e(String str, String str2) {
        if (str2 == null || str == null) {
            return -1;
        }
        return this.f5025b ? Log.w(str, str2) : a(5, str, str2);
    }

    public static synchronized b a(String str, int i2) {
        b bVar;
        synchronized (b.class) {
            if (str != null) {
                if (str.length() != 0 && i2 >= 2 && i2 <= 7) {
                    bVar = null;
                    if (f5023e == null) {
                        f5023e = new HashMap();
                    } else {
                        bVar = f5023e.get(str);
                    }
                    if (bVar == null) {
                        bVar = new b(str, i2);
                        f5023e.put(str, bVar);
                    }
                }
            }
            throw new IllegalArgumentException(m4120("懖㈏\uda16ﾞ懓㈈\uda04\uffdf懏㈀\uda12ﾞ懒㈄\uda14ﾚ懍㉁\uda06ﾖ懓㈄\uda2eﾞ懒㈄\uda40ﾐ懍㉁\uda0cﾚ應㈄\uda0c").intern());
        }
        return bVar;
    }

    public int b(String str, String str2) {
        if (str2 == null || str == null) {
            return -1;
        }
        return this.f5025b ? Log.e(str, str2) : a(6, str, str2);
    }

    public int c(String str, String str2) {
        if (str2 == null || str == null) {
            return -1;
        }
        return this.f5025b ? Log.i(str, str2) : a(4, str, str2);
    }

    public int d(String str, Throwable th) {
        return d(str, a(th));
    }

    public int e(String str, Throwable th) {
        return e(str, a(th));
    }

    public int b(String str, Throwable th) {
        return b(str, a(th));
    }

    public int c(String str, Throwable th) {
        return c(str, a(th));
    }

    public boolean a() {
        return this.f5025b;
    }

    public void a(int i2) {
        this.f5024a = i2;
    }

    public int a(String str, String str2) {
        if (str2 == null || str == null) {
            return -1;
        }
        return this.f5025b ? Log.d(str, str2) : a(3, str, str2);
    }

    public int a(String str, Throwable th) {
        return a(str, a(th));
    }

    public String a(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private int a(int i2, String str, String str2) {
        Throwable th;
        IOException e2;
        FileWriter fileWriter;
        if (i2 < this.f5024a) {
            return 0;
        }
        String[] strArr = {"", "", m4120("懩").intern(), m4120("懻").intern(), m4120("懶").intern(), m4120("懨").intern(), m4120("懺").intern(), m4120("懾").intern()};
        String format = new SimpleDateFormat(m4120("懤㈬\uda2dￒ懛㈅\uda40ﾗ懗㉛\uda0dﾒ憅㈒\uda13\uffd1懬㈲\uda33ﾢ").intern()).format(new Date());
        StringBuilder sb = new StringBuilder();
        sb.append(format);
        sb.append(m4120("憶").intern());
        sb.append(strArr[i2]);
        sb.append(m4120("憐").intern());
        sb.append(str);
        int myPid = Process.myPid();
        sb.append(m4120("憗").intern());
        sb.append(myPid);
        sb.append(m4120("憖㉛").intern());
        sb.append(str2);
        sb.append(m4120("憵").intern());
        FileWriter fileWriter2 = null;
        synchronized (this.f5026c) {
            try {
                try {
                    try {
                        File file = new File(this.f5027d);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        fileWriter = new FileWriter(file, true);
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (IOException unused) {
                }
            } catch (FileNotFoundException unused2) {
            } catch (IOException e3) {
                e2 = e3;
            }
            try {
                fileWriter.write(sb.toString());
                fileWriter.close();
            } catch (FileNotFoundException unused3) {
                fileWriter2 = fileWriter;
                if (fileWriter2 != null) {
                    try {
                        fileWriter2.close();
                    } catch (IOException unused4) {
                    }
                }
                return -1;
            } catch (IOException e4) {
                e2 = e4;
                fileWriter2 = fileWriter;
                e2.printStackTrace();
                if (fileWriter2 != null) {
                    fileWriter2.close();
                }
                return 0;
            } catch (Throwable th3) {
                th = th3;
                fileWriter2 = fileWriter;
                if (fileWriter2 != null) {
                    try {
                        fileWriter2.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
            return 0;
        }
    }
}
