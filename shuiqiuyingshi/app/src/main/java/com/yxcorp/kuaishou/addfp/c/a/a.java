package com.yxcorp.kuaishou.addfp.c.a;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Base64;
import com.kuaishou.weapon.p0.C0077;
import com.kuaishou.weapon.p0.C0224;
import com.yxcorp.kuaishou.addfp.KWEGIDDFP;
import com.yxcorp.kuaishou.addfp.android.a.d;
import com.yxcorp.kuaishou.addfp.android.b.e;
import com.yxcorp.kuaishou.addfp.android.b.g;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.ListIterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x015e, code lost:
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0160, code lost:
        r11 = r0;
        r10 = r1;
        r1 = r12;
        r12 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0139, code lost:
        if (r1 == null) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0152 A[Catch: IOException -> 0x014e, TryCatch #9 {IOException -> 0x014e, blocks: (B:38:0x014a, B:24:0x0152, B:26:0x0157), top: B:37:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0157 A[Catch: IOException -> 0x014e, TRY_LEAVE, TryCatch #9 {IOException -> 0x014e, blocks: (B:38:0x014a, B:24:0x0152, B:26:0x0157), top: B:37:0x014a }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x014a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x012d A[Catch: IOException -> 0x0129, TryCatch #11 {IOException -> 0x0129, blocks: (B:54:0x0125, B:45:0x012d, B:47:0x0132), top: B:53:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0132 A[Catch: IOException -> 0x0129, TRY_LEAVE, TryCatch #11 {IOException -> 0x0129, blocks: (B:54:0x0125, B:45:0x012d, B:47:0x0132), top: B:53:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0125 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017f A[Catch: IOException -> 0x017b, TryCatch #20 {IOException -> 0x017b, blocks: (B:71:0x0177, B:60:0x017f, B:62:0x0184), top: B:70:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0184 A[Catch: IOException -> 0x017b, TRY_LEAVE, TryCatch #20 {IOException -> 0x017b, blocks: (B:71:0x0177, B:60:0x017f, B:62:0x0184), top: B:70:0x0177 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static e a(String str, boolean z) {
        Throwable th;
        Process process;
        Exception exc;
        IOException iOException;
        DataOutputStream dataOutputStream;
        Throwable th2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        String str2;
        Exception exc2;
        Process process2;
        IOException iOException2;
        String str3;
        Process process3;
        Process process4;
        String str4;
        String str5;
        StringBuilder sb;
        StringBuilder sb2;
        Exception exc3;
        IOException iOException3;
        DataOutputStream dataOutputStream2;
        DataOutputStream dataOutputStream3;
        String[] strArr = {str};
        DataOutputStream dataOutputStream4 = null;
        int i = -1;
        try {
            try {
                process = Runtime.getRuntime().exec(z ? C0224.f720 : "sh");
            } catch (Throwable th3) {
                dataOutputStream = null;
                th2 = th3;
                process = strArr;
            }
            try {
                dataOutputStream = new DataOutputStream(process.getOutputStream());
                for (int i2 = 0; i2 <= 0; i2++) {
                    try {
                        String str6 = strArr[0];
                        if (str6 != null) {
                            dataOutputStream.write(str6.getBytes());
                            dataOutputStream.writeBytes("\n");
                            dataOutputStream.flush();
                        }
                    } catch (IOException e) {
                        bufferedReader = null;
                        bufferedReader2 = null;
                        process2 = process;
                        iOException2 = e;
                        dataOutputStream3 = null;
                        str2 = null;
                        dataOutputStream4 = dataOutputStream;
                        str3 = dataOutputStream3;
                        iOException2.printStackTrace();
                        if (dataOutputStream4 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                    } catch (Exception e2) {
                        bufferedReader = null;
                        bufferedReader2 = null;
                        process2 = process;
                        exc2 = e2;
                        dataOutputStream2 = null;
                        str2 = null;
                        dataOutputStream4 = dataOutputStream;
                        str3 = dataOutputStream2;
                        exc2.printStackTrace();
                        if (dataOutputStream4 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedReader = null;
                        bufferedReader2 = null;
                        process4 = process;
                        dataOutputStream4 = dataOutputStream;
                        process3 = process4;
                        if (dataOutputStream4 != null) {
                        }
                        if (bufferedReader != null) {
                        }
                        if (bufferedReader2 != null) {
                        }
                        if (process3 != null) {
                        }
                        throw th;
                    }
                }
                dataOutputStream.writeBytes("exit\n");
                dataOutputStream.flush();
                i = process.waitFor();
                sb = new StringBuilder();
                sb2 = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            } catch (IOException e3) {
                iOException = e3;
                str2 = null;
                bufferedReader = null;
                bufferedReader2 = null;
                iOException2 = iOException;
                process2 = process;
                str3 = bufferedReader2;
                iOException2.printStackTrace();
                if (dataOutputStream4 != null) {
                    try {
                        dataOutputStream4.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
            } catch (Exception e5) {
                exc = e5;
                str2 = null;
                bufferedReader = null;
                bufferedReader2 = null;
                exc2 = exc;
                process2 = process;
                str3 = bufferedReader2;
                exc2.printStackTrace();
                if (dataOutputStream4 != null) {
                    try {
                        dataOutputStream4.close();
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
            } catch (Throwable th5) {
                th = th5;
                bufferedReader = null;
                bufferedReader2 = null;
                process3 = process;
                if (dataOutputStream4 != null) {
                }
                if (bufferedReader != null) {
                }
                if (bufferedReader2 != null) {
                }
                if (process3 != null) {
                }
                throw th;
            }
            try {
                bufferedReader2 = new BufferedReader(new InputStreamReader(process.getErrorStream()));
                while (true) {
                    try {
                        try {
                            String readLine = bufferedReader.readLine();
                            if (readLine == null) {
                                break;
                            }
                            sb.append(readLine);
                            sb.append("|");
                        } catch (Throwable th6) {
                            th2 = th6;
                            th = th2;
                            process4 = process;
                            dataOutputStream4 = dataOutputStream;
                            process3 = process4;
                            if (dataOutputStream4 != null) {
                                try {
                                    dataOutputStream4.close();
                                } catch (IOException e7) {
                                    e7.printStackTrace();
                                    if (process3 != null) {
                                    }
                                    throw th;
                                }
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            if (process3 != null) {
                                process3.destroy();
                            }
                            throw th;
                        }
                    } catch (IOException e8) {
                        iOException3 = e8;
                        str2 = null;
                    } catch (Exception e9) {
                        exc3 = e9;
                        str2 = null;
                    }
                }
                str5 = sb.toString();
                try {
                    if (str5.length() > 0) {
                        str5 = str5.substring(0, str5.length() - 1);
                    }
                    while (true) {
                        String readLine2 = bufferedReader2.readLine();
                        if (readLine2 == null) {
                            break;
                        }
                        sb2.append(readLine2);
                        sb2.append("|");
                    }
                    str4 = sb2.toString();
                    if (str4.length() > 0) {
                        str4 = str4.substring(0, str4.length() - 1);
                    }
                    try {
                        dataOutputStream.close();
                        bufferedReader.close();
                        bufferedReader2.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                } catch (IOException e11) {
                    str2 = null;
                    dataOutputStream4 = str5;
                    iOException3 = e11;
                    iOException2 = iOException3;
                    process2 = process;
                    dataOutputStream3 = dataOutputStream4;
                    dataOutputStream4 = dataOutputStream;
                    str3 = dataOutputStream3;
                    iOException2.printStackTrace();
                    if (dataOutputStream4 != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                } catch (Exception e12) {
                    str2 = null;
                    dataOutputStream4 = str5;
                    exc3 = e12;
                    exc2 = exc3;
                    process2 = process;
                    dataOutputStream2 = dataOutputStream4;
                    dataOutputStream4 = dataOutputStream;
                    str3 = dataOutputStream2;
                    exc2.printStackTrace();
                    if (dataOutputStream4 != null) {
                    }
                    if (bufferedReader != null) {
                    }
                    if (bufferedReader2 != null) {
                    }
                }
            } catch (IOException e13) {
                str2 = null;
                bufferedReader2 = null;
                iOException2 = e13;
                process2 = process;
                dataOutputStream4 = dataOutputStream;
                str3 = bufferedReader2;
                iOException2.printStackTrace();
                if (dataOutputStream4 != null) {
                }
                if (bufferedReader != null) {
                }
                if (bufferedReader2 != null) {
                }
            } catch (Exception e14) {
                str2 = null;
                bufferedReader2 = null;
                exc2 = e14;
                process2 = process;
                dataOutputStream4 = dataOutputStream;
                str3 = bufferedReader2;
                exc2.printStackTrace();
                if (dataOutputStream4 != null) {
                }
                if (bufferedReader != null) {
                }
                if (bufferedReader2 != null) {
                }
            } catch (Throwable th7) {
                th = th7;
                bufferedReader2 = null;
                process4 = process;
                dataOutputStream4 = dataOutputStream;
                process3 = process4;
                if (dataOutputStream4 != null) {
                }
                if (bufferedReader != null) {
                }
                if (bufferedReader2 != null) {
                }
                if (process3 != null) {
                }
                throw th;
            }
        } catch (IOException e15) {
            iOException = e15;
            process = null;
        } catch (Exception e16) {
            exc = e16;
            process = null;
        } catch (Throwable th8) {
            th = th8;
            process = null;
        }
        process.destroy();
        str2 = str4;
        str3 = str5;
        return new e(i, str3, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008e A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a() {
        boolean z;
        boolean z2;
        boolean z3;
        String str = Build.MANUFACTURER;
        boolean z4 = false;
        if (!str.equalsIgnoreCase("XIAOMI")) {
            String str2 = Build.BRAND;
            if (!str2.equalsIgnoreCase("XIAOMI") && !str2.equalsIgnoreCase("REDMI") && !str2.equalsIgnoreCase("MEITU") && TextUtils.isEmpty(a("ro.miui.ui.version.name", ""))) {
                z = false;
                if (!z) {
                    if (!(str.equalsIgnoreCase("BLACKSHARK") || Build.BRAND.equalsIgnoreCase("BLACKSHARK"))) {
                        if (str.equalsIgnoreCase("SAMSUNG") || Build.BRAND.equalsIgnoreCase("SAMSUNG")) {
                            return "3";
                        }
                        if (!str.equalsIgnoreCase("VIVO")) {
                            String str3 = Build.BRAND;
                            if (!str3.equalsIgnoreCase("VIVO") && !str3.equalsIgnoreCase("IQOO") && TextUtils.isEmpty(a("ro.vivo.os.version", ""))) {
                                z2 = false;
                                if (!z2) {
                                    return "2";
                                }
                                if (str.equalsIgnoreCase("HUAWEI") || Build.BRAND.equalsIgnoreCase("HUAWEI")) {
                                    return "1";
                                }
                                if (!str.equalsIgnoreCase("OPPO")) {
                                    String str4 = Build.BRAND;
                                    if (!str4.equalsIgnoreCase("OPPO") && !str4.equalsIgnoreCase("REALME") && TextUtils.isEmpty(a("ro.build.version.opporom", ""))) {
                                        z3 = false;
                                        if (!z3) {
                                            if (str.equalsIgnoreCase("ONEPLUS") || Build.BRAND.equalsIgnoreCase("ONEPLUS")) {
                                                z4 = true;
                                            }
                                            if (!z4) {
                                                return Build.BRAND.equalsIgnoreCase("HONOR") ? "7" : "0";
                                            }
                                        }
                                        return "5";
                                    }
                                }
                                z3 = true;
                                if (!z3) {
                                }
                                return "5";
                            }
                        }
                        z2 = true;
                        if (!z2) {
                        }
                    }
                }
                return "4";
            }
        }
        z = true;
        if (!z) {
        }
        return "4";
    }

    public static String a(int i, String str) {
        String a2;
        Context paramContext = KWEGIDDFP.instance().getParamContext();
        if (paramContext == null) {
            return "";
        }
        String[] split = new String(Base64.decode("U3lzdGVtQFNlY3VyZUBHbG9iYWw=", 0)).split("@");
        StringBuilder sb = new StringBuilder();
        sb.append(split[0]);
        sb.append(split[1]);
        sb.append(split[2]);
        if (i == 0) {
            a2 = com.yxcorp.kuaishou.addfp.android.b.a.a(paramContext, split[0], str);
            if (TextUtils.isEmpty(a2)) {
                a2 = Settings.System.getString(paramContext.getContentResolver(), str);
            }
        } else if (i == 1) {
            a2 = com.yxcorp.kuaishou.addfp.android.b.a.a(paramContext, split[1], str);
            if (TextUtils.isEmpty(a2)) {
                a2 = Settings.Secure.getString(paramContext.getContentResolver(), str);
            }
        } else if (i == 2) {
            a2 = com.yxcorp.kuaishou.addfp.android.b.a.a(paramContext, split[2], str);
            if (TextUtils.isEmpty(a2)) {
                a2 = Settings.Global.getString(paramContext.getContentResolver(), str);
            }
        } else {
            a2 = "";
        }
        return a2 == null ? "" : a2;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab A[Catch: all -> 0x0099, TRY_LEAVE, TryCatch #2 {all -> 0x0099, blocks: (B:31:0x00a3, B:35:0x00ab), top: B:30:0x00a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[Catch: all -> 0x00c8, TRY_LEAVE, TryCatch #1 {all -> 0x00c8, blocks: (B:3:0x0004, B:6:0x0016, B:8:0x0020, B:11:0x0055, B:13:0x005b, B:18:0x0062, B:20:0x006c, B:23:0x007c, B:25:0x0082, B:26:0x0099, B:41:0x00bb, B:43:0x00c1, B:49:0x0072, B:55:0x0039, B:57:0x0043, B:59:0x0051), top: B:2:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(Context context) {
        String str;
        LinkedHashMap b2;
        int i;
        ListIterator listIterator;
        JSONObject jSONObject;
        Map.Entry entry;
        try {
            String a2 = a(context, "k_w_o_d_out_dtt");
            String str2 = "";
            if (TextUtils.isEmpty(a2)) {
                if (!g.a(context, new String[]{C0077.f45, "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                    str = "KWE_PN";
                    if (!TextUtils.isEmpty(a2) && TextUtils.isEmpty(str2)) {
                        return "KWE_N";
                    }
                    b2 = d.a(context).b(a2);
                    if (b2 != null || b2.size() == 0) {
                        b2 = d.a(context).b(str2);
                    }
                    if (b2 != null && b2.size() > 0) {
                        i = 0;
                        listIterator = new ArrayList(b2.entrySet()).listIterator(b2.size());
                        jSONObject = new JSONObject();
                        while (listIterator.hasPrevious() && i < 10) {
                            try {
                                entry = (Map.Entry) listIterator.previous();
                                if (entry != null) {
                                    jSONObject.put((String) entry.getKey(), entry.getValue());
                                }
                                i++;
                            } catch (Throwable unused) {
                            }
                        }
                        if (jSONObject.length() > 0) {
                            return jSONObject.toString();
                        }
                    }
                    return str;
                }
                str2 = d.a(context).a("Lm91a2R0ZnQ=");
                if (!TextUtils.isEmpty(str2)) {
                    try {
                        Settings.System.putString(context.getContentResolver(), "k_w_o_d_out_dtt", str2);
                    } catch (Throwable unused2) {
                    }
                }
            } else if (g.a(context, new String[]{C0077.f45, "android.permission.WRITE_EXTERNAL_STORAGE"})) {
                str2 = d.a(context).a("Lm91a2R0ZnQ=");
                if (TextUtils.isEmpty(str2)) {
                    d.a(context, a2);
                }
            }
            str = "KWE_N";
            if (!TextUtils.isEmpty(a2)) {
            }
            b2 = d.a(context).b(a2);
            if (b2 != null) {
            }
            b2 = d.a(context).b(str2);
            if (b2 != null) {
                i = 0;
                listIterator = new ArrayList(b2.entrySet()).listIterator(b2.size());
                jSONObject = new JSONObject();
                while (listIterator.hasPrevious()) {
                    entry = (Map.Entry) listIterator.previous();
                    if (entry != null) {
                    }
                    i++;
                }
                if (jSONObject.length() > 0) {
                }
            }
            return str;
        } catch (Throwable th) {
            th.printStackTrace();
            return "KWE_PE";
        }
    }

    public static String a(Context context, String str) {
        try {
            return Settings.System.getString(context.getContentResolver(), str);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    public static String a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }
}
