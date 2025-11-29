package cn.jiguang.p135y;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p133w.C1271a;
import cn.jiguang.p134x.C1274c;
import java.util.ArrayList;

/* renamed from: cn.jiguang.y.d */
/* loaded from: classes.dex */
public class C1285d {
    /* renamed from: a */
    public static C1274c m18883a(Context context) {
        if (C1232d.m19121a(context, false, "need get getDefaultApiSimInfo")) {
            return null;
        }
        C1274c cVar = new C1274c();
        cVar.f6410b = "";
        if (C1199a.m19304a().m19303a(1025)) {
            cVar.f6410b = C1232d.m19101d(context, "");
        }
        cVar.f6411c = "";
        if (C1199a.m19304a().m19303a(1023)) {
            cVar.f6411c = m18875c(context, "");
        }
        cVar.f6409a = "";
        if (C1199a.m19304a().m19303a(1024)) {
            cVar.f6409a = C1232d.m19097e(context, "");
        }
        return cVar;
    }

    /* renamed from: a */
    public static String m18882a(Context context, String str) {
        return m18878b(context, str);
    }

    /* renamed from: a */
    private static String m18881a(Context context, String[] strArr) {
        String a;
        StringBuilder sb;
        String replace;
        String a2;
        StringBuilder sb2;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        int length = strArr.length;
        String a3 = m18882a(context, C1271a.m18943a(0, 0));
        if (TextUtils.isEmpty(a3)) {
            a3 = m18882a(context, C1271a.m18943a(0, 2));
        }
        if (length > 1) {
            a3 = a3 + "," + m18882a(context, C1271a.m18943a(0, 1));
        }
        if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
            a3 = m18882a(context, C1271a.m18943a(0, 3)) + "," + m18882a(context, C1271a.m18943a(0, 4));
            if ((a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) && ((a3 = m18882a(context, C1271a.m18943a(0, 6))) == null || TextUtils.isEmpty(a3.trim().replace(",", "")))) {
                String a4 = m18882a(context, C1271a.m18943a(0, 8));
                String a5 = m18882a(context, C1271a.m18943a(0, 9));
                String a6 = m18882a(context, C1271a.m18943a(0, 10));
                if (TextUtils.isEmpty(a5)) {
                    a3 = a4 + "," + m18882a(context, C1271a.m18943a(0, 10));
                } else if (!TextUtils.isEmpty(a6)) {
                    a3 = a5 + "," + a6;
                } else {
                    a3 = a4 + "," + a5;
                }
                if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                    a3 = m18882a(context, C1271a.m18943a(0, 36)) + "," + m18882a(context, C1271a.m18943a(0, 37));
                    if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                        a3 = m18882a(context, C1271a.m18943a(0, 21));
                        if (!TextUtils.isEmpty(a3)) {
                            String a7 = m18882a(context, C1271a.m18943a(0, 20));
                            if (TextUtils.isEmpty(a7)) {
                                a3 = m18882a(context, C1271a.m18943a(0, 22)) + "," + a3;
                            } else {
                                a3 = a7 + "," + a3;
                            }
                        }
                        if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                            a3 = m18882a(context, C1271a.m18943a(0, 11));
                            if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                String a8 = m18882a(context, C1271a.m18943a(0, 14));
                                if (TextUtils.isEmpty(a8)) {
                                    a8 = m18882a(context, C1271a.m18943a(0, 13));
                                }
                                a3 = a8 + "," + m18882a(context, C1271a.m18943a(0, 15));
                                if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                    a3 = m18882a(context, C1271a.m18943a(0, 17)) + "," + m18882a(context, C1271a.m18943a(0, 18));
                                    if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                        a3 = m18882a(context, C1271a.m18943a(0, 22));
                                        if (TextUtils.isEmpty(a3)) {
                                            a3 = m18882a(context, C1271a.m18943a(0, 23));
                                        }
                                        if (a3 == null || TextUtils.isEmpty(a3)) {
                                            a3 = m18882a(context, C1271a.m18943a(0, 26));
                                            if (a3 == null || TextUtils.isEmpty(a3.trim())) {
                                                a3 = m18882a(context, C1271a.m18943a(0, 27)) + "," + m18882a(context, C1271a.m18943a(0, 28));
                                                if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                    a3 = m18882a(context, C1271a.m18943a(0, 29)) + "," + m18882a(context, C1271a.m18943a(0, 30));
                                                    if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                        a3 = m18882a(context, C1271a.m18943a(0, 31)) + "," + m18882a(context, C1271a.m18943a(0, 32));
                                                        if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                            a3 = m18882a(context, C1271a.m18943a(0, 33)) + "," + m18882a(context, C1271a.m18943a(0, 34));
                                                            if ((a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) && ((a3 = m18882a(context, C1271a.m18943a(0, 35))) == null || TextUtils.isEmpty(a3.trim().replace(",", "")))) {
                                                                a3 = m18882a(context, C1271a.m18943a(0, 42)) + "," + m18882a(context, C1271a.m18943a(0, 43));
                                                                if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                    a3 = m18882a(context, C1271a.m18943a(0, 44)) + "," + m18882a(context, C1271a.m18943a(0, 45));
                                                                    if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                        String a9 = m18882a(context, C1271a.m18943a(0, 16));
                                                                        if (a9 == null || TextUtils.isEmpty(a9.trim())) {
                                                                            a3 = m18882a(context, C1271a.m18943a(0, 19));
                                                                            if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                                a3 = m18882a(context, C1271a.m18943a(0, 39)) + "," + m18882a(context, C1271a.m18943a(0, 40));
                                                                                if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                                    a3 = m18882a(context, C1271a.m18943a(0, 38));
                                                                                    if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                                        a3 = m18882a(context, C1271a.m18943a(0, 7));
                                                                                        if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                                            a3 = m18882a(context, C1271a.m18943a(0, 5));
                                                                                            if (a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) {
                                                                                                a = m18882a(context, C1271a.m18943a(0, 41));
                                                                                                if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                                                                                                    return a;
                                                                                                }
                                                                                            } else if (length > 1) {
                                                                                                sb = new StringBuilder();
                                                                                                sb.append(",");
                                                                                                sb.append(a3);
                                                                                                a3 = sb.toString();
                                                                                            }
                                                                                        }
                                                                                    } else if (length > 1) {
                                                                                        sb = new StringBuilder();
                                                                                        sb.append(a3);
                                                                                        sb.append(",");
                                                                                        a3 = sb.toString();
                                                                                    }
                                                                                } else if (length > 1) {
                                                                                    sb = new StringBuilder();
                                                                                    sb.append(a3);
                                                                                    sb.append(",");
                                                                                    a3 = sb.toString();
                                                                                }
                                                                            }
                                                                        } else {
                                                                            a = a9 + ",";
                                                                        }
                                                                        replace = a.replace("null", "");
                                                                        return replace.replace("N/A", "");
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            String a10 = m18882a(context, C1271a.m18943a(0, 24));
                                            a2 = m18882a(context, C1271a.m18943a(0, 25));
                                            if (TextUtils.isEmpty(a10) || TextUtils.isEmpty(a2)) {
                                                if (!TextUtils.isEmpty(a10)) {
                                                    sb = new StringBuilder();
                                                    sb.append(a3);
                                                    sb.append(",");
                                                    sb.append(a10);
                                                } else if (!TextUtils.isEmpty(a2)) {
                                                    sb2 = new StringBuilder();
                                                    sb2.append(a3);
                                                } else if (length > 1 && !a3.contains(",")) {
                                                    sb = new StringBuilder();
                                                    sb.append(a3);
                                                    sb.append(",");
                                                }
                                                a3 = sb.toString();
                                            } else {
                                                sb2 = new StringBuilder();
                                                sb2.append(a10);
                                            }
                                            sb2.append(",");
                                            sb2.append(a2);
                                            a3 = sb2.toString();
                                        }
                                    }
                                }
                            } else {
                                a2 = m18882a(context, C1271a.m18943a(0, 12));
                                if (!TextUtils.isEmpty(a2)) {
                                    sb2 = new StringBuilder();
                                    sb2.append(a3);
                                    sb2.append(",");
                                    sb2.append(a2);
                                    a3 = sb2.toString();
                                }
                            }
                        }
                    }
                }
            }
        }
        replace = a3.replace("null", "");
        return replace.replace("N/A", "");
    }

    /* renamed from: a */
    public static String m18880a(String str) {
        if (!TextUtils.isEmpty(str) && str.length() < 14) {
            return null;
        }
        return str;
    }

    /* renamed from: b */
    public static String m18878b(Context context, String str) {
        try {
            Class<?> loadClass = context.getClassLoader().loadClass("android.os.SystemProperties");
            return (String) loadClass.getMethod("get", String.class).invoke(loadClass, new String(str));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    private static String m18877b(Context context, String[] strArr) {
        StringBuilder sb;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        int length = strArr.length;
        String a = m18882a(context, C1271a.m18943a(3, 0));
        if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
            a = m18882a(context, C1271a.m18943a(3, 1)) + "," + m18882a(context, C1271a.m18943a(3, 2));
            if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                a = m18882a(context, C1271a.m18943a(3, 4)) + "," + m18882a(context, C1271a.m18943a(3, 5));
                if ((a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) && ((a = m18882a(context, C1271a.m18943a(3, 6))) == null || TextUtils.isEmpty(a.trim().replace(",", "")))) {
                    a = m18882a(context, C1271a.m18943a(3, 7)) + "," + m18882a(context, C1271a.m18943a(3, 8));
                    if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                        a = m18882a(context, C1271a.m18943a(3, 9)) + "," + m18882a(context, C1271a.m18943a(3, 10));
                        if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                            a = m18882a(context, C1271a.m18943a(3, 12)) + "," + m18882a(context, C1271a.m18943a(3, 12));
                            if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                                a = m18882a(context, C1271a.m18943a(3, 13)) + "," + m18882a(context, C1271a.m18943a(3, 14));
                                if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                                    String a2 = m18882a(context, C1271a.m18943a(3, 3));
                                    if (length == 1) {
                                        a = a2;
                                    } else {
                                        if ("ABSENT".equalsIgnoreCase(strArr[1]) && !"ABSENT".equalsIgnoreCase(strArr[0])) {
                                            sb = new StringBuilder();
                                            sb.append(a2);
                                            a2 = ",";
                                        } else if (!"ABSENT".equalsIgnoreCase(strArr[1])) {
                                            sb = new StringBuilder();
                                            sb.append(",");
                                        }
                                        sb.append(a2);
                                        a = sb.toString();
                                    }
                                    if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
                                        return a;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return a.replace("null", "").replace("N/A", "");
    }

    /* renamed from: b */
    public static ArrayList<C1274c> m18879b(Context context) {
        String a = m18882a(context, C1271a.m18943a(4, 1));
        String a2 = m18882a(context, C1271a.m18943a(4, 0));
        if (a != null && !TextUtils.isEmpty(a)) {
            a2 = a2 + "," + a;
        }
        String[] strArr = null;
        String str = null;
        String[] split = TextUtils.isEmpty(a2) ? null : a2.split(",");
        int length = split == null ? 1 : split.length;
        if (length == 0) {
            return null;
        }
        ArrayList<C1274c> arrayList = new ArrayList<>();
        String a3 = C1199a.m19304a().m19303a(1024) ? m18881a(context, split) : null;
        String b = C1199a.m19304a().m19303a(1023) ? m18877b(context, split) : null;
        String c = C1199a.m19304a().m19303a(1025) ? m18874c(context, split) : null;
        if (length == 1) {
            C1274c cVar = new C1274c();
            cVar.f6409a = m18880a(a3 == null ? null : a3.trim().replace(",", ""));
            if (!"ABSENT".equalsIgnoreCase(a2)) {
                cVar.f6411c = b == null ? null : b.trim().replace(",", "");
                if (c != null) {
                    str = c.trim().replace(",", "");
                }
                cVar.f6410b = str;
            }
            arrayList.add(cVar);
        } else {
            String[] split2 = a3 != null ? a3.split(",") : null;
            String[] split3 = c != null ? c.split(",") : null;
            if (b != null) {
                strArr = b.split(",");
            }
            for (int i = 0; i < 2; i++) {
                C1274c cVar2 = new C1274c();
                if (split2 != null && i < split2.length) {
                    cVar2.f6409a = m18880a(split2[i]);
                }
                if (!"ABSENT".equalsIgnoreCase(split[i])) {
                    if (split3 != null && i < split3.length) {
                        cVar2.f6410b = split3[i];
                    }
                    if (strArr != null && i < strArr.length) {
                        cVar2.f6411c = strArr[i];
                    }
                }
                arrayList.add(cVar2);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public static String m18876c(Context context) {
        if (context == null) {
            C0972a.m20675e("JIGUANG-JDeviceImeiHelper", "get MEId failed because context is null");
        }
        String a = m18882a(context, C1271a.m18943a(2, 0));
        if (!TextUtils.isEmpty(a)) {
            return a.toLowerCase();
        }
        String a2 = m18882a(context, C1271a.m18943a(2, 1));
        if (!TextUtils.isEmpty(a2)) {
            return a2.toLowerCase();
        }
        String a3 = m18882a(context, C1271a.m18943a(2, 2));
        if (!TextUtils.isEmpty(a3)) {
            return a3.toLowerCase();
        }
        String a4 = m18882a(context, C1271a.m18943a(2, 3));
        if (!TextUtils.isEmpty(a4)) {
            return a4.toLowerCase();
        }
        String a5 = m18882a(context, C1271a.m18943a(2, 4));
        if (!TextUtils.isEmpty(a5)) {
            return a5.toLowerCase();
        }
        String a6 = m18882a(context, C1271a.m18943a(2, 5));
        if (!TextUtils.isEmpty(a6)) {
            return a6.toLowerCase();
        }
        String a7 = m18882a(context, C1271a.m18943a(2, 6));
        if (!TextUtils.isEmpty(a7)) {
            return a7.toLowerCase();
        }
        String a8 = m18882a(context, C1271a.m18943a(2, 7));
        if (!TextUtils.isEmpty(a8)) {
            return a8.toUpperCase();
        }
        String a9 = m18882a(context, C1271a.m18943a(2, 8));
        if (!TextUtils.isEmpty(a9)) {
            return a9.toUpperCase();
        }
        String a10 = m18882a(context, C1271a.m18943a(2, 9));
        if (!TextUtils.isEmpty(a10)) {
            return a10.toUpperCase();
        }
        String a11 = m18882a(context, C1271a.m18943a(2, 10));
        if (!TextUtils.isEmpty(a11)) {
            return a11.toUpperCase();
        }
        String a12 = m18882a(context, C1271a.m18943a(2, 11));
        if (!TextUtils.isEmpty(a12)) {
            return a12.toUpperCase();
        }
        String a13 = m18882a(context, C1271a.m18943a(2, 12));
        if (!TextUtils.isEmpty(a13)) {
            return a13.toUpperCase();
        }
        String a14 = m18882a(context, C1271a.m18943a(2, 13));
        if (!TextUtils.isEmpty(a14)) {
            return a14.toUpperCase();
        }
        String a15 = m18882a(context, C1271a.m18943a(2, 14));
        return !TextUtils.isEmpty(a15) ? a15.toUpperCase() : a15;
    }

    /* renamed from: c */
    public static String m18875c(Context context, String str) {
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (C1232d.m19121a(context, false, "do not getIccid")) {
            return "";
        }
        if (C1232d.m19125a(context, "android.permission.READ_PHONE_STATE")) {
            str = ((TelephonyManager) context.getSystemService("phone")).getSimSerialNumber();
        } else {
            C0972a.m20675e("JIGUANG-JDeviceImeiHelper", "collect simSerialNumber failed because has no android.permission.READ_PHONE_STATE");
        }
        return str;
    }

    /* renamed from: c */
    private static String m18874c(Context context, String[] strArr) {
        String replace;
        StringBuilder sb;
        if (strArr == null || strArr.length == 0) {
            return null;
        }
        int length = strArr.length;
        String a = m18882a(context, C1271a.m18943a(1, 0));
        String a2 = m18882a(context, C1271a.m18943a(1, 1));
        if (!TextUtils.isEmpty(a2)) {
            a = a + "," + a2;
        }
        if (a == null || TextUtils.isEmpty(a.trim().replace(",", ""))) {
            String a3 = m18882a(context, C1271a.m18943a(1, 2));
            if ((a3 == null || TextUtils.isEmpty(a3.trim().replace(",", ""))) && ((a3 = m18882a(context, C1271a.m18943a(1, 3))) == null || TextUtils.isEmpty(a3.trim().replace(",", "")) || !a3.contains(","))) {
                String a4 = m18882a(context, C1271a.m18943a(1, 4));
                if (a4 == null || TextUtils.isEmpty(a4.trim().replace(",", "")) || !a4.contains(",")) {
                    return a4;
                }
                replace = a4.replace("null", "");
            } else {
                replace = a3.replace("null", "");
            }
        } else {
            if (length > 1 && !a.contains(",")) {
                if (!"ABSENT".equalsIgnoreCase(strArr[0])) {
                    sb = new StringBuilder();
                    sb.append(a);
                    sb.append(",");
                } else {
                    sb = new StringBuilder();
                    sb.append(",");
                    sb.append(a);
                }
                a = sb.toString();
            }
            replace = a.replace("null", "");
        }
        return replace.replace("N/A", "");
    }
}
