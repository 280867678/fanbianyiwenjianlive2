package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.push.cy */
/* loaded from: classes2.dex */
public class C6395cy {
    /* renamed from: a */
    public static int m2316a(Context context, int i) {
        int a = C6523gq.m1717a(context);
        if (-1 == a) {
            return -1;
        }
        return (i * (a == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    public static int m2315a(EnumC6544hf hfVar) {
        return C6450ek.m2053a(hfVar.m1643a());
    }

    /* renamed from: a */
    public static int m2314a(AbstractC6582iq iqVar, EnumC6544hf hfVar) {
        int a;
        switch (C6396cz.f24219a[hfVar.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
                return C6450ek.m2053a(hfVar.m1643a());
            case 11:
                a = C6450ek.m2053a(hfVar.m1643a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof C6561hw) {
                            String str = ((C6561hw) iqVar).f25297d;
                            if (!TextUtils.isEmpty(str) && C6450ek.m2041a(C6450ek.m2039a(str)) != -1) {
                                a = C6450ek.m2041a(C6450ek.m2039a(str));
                                break;
                            }
                        } else if (iqVar instanceof C6570ie) {
                            String str2 = ((C6570ie) iqVar).f25413d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (C6450ek.m2041a(C6450ek.m2039a(str2)) != -1) {
                                    a = C6450ek.m2041a(C6450ek.m2039a(str2));
                                }
                                if (EnumC6554hp.UploadTinyData.equals(C6450ek.m2039a(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        AbstractC6188c.m3163d("PERF_ERROR : parse Notification type error");
                        return a;
                    }
                }
                break;
            case 12:
                a = C6450ek.m2053a(hfVar.m1643a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof C6566ia) {
                            String b = ((C6566ia) iqVar).m1324b();
                            if (!TextUtils.isEmpty(b) && EnumC6463ev.m1982a(b) != -1) {
                                a = EnumC6463ev.m1982a(b);
                                break;
                            }
                        } else if (iqVar instanceof C6564hz) {
                            String a2 = ((C6564hz) iqVar).m1393a();
                            if (!TextUtils.isEmpty(a2) && EnumC6463ev.m1982a(a2) != -1) {
                                return EnumC6463ev.m1982a(a2);
                            }
                        }
                    } catch (Exception unused2) {
                        AbstractC6188c.m3163d("PERF_ERROR : parse Command type error");
                        break;
                    }
                }
                break;
            default:
                return -1;
        }
        return a;
    }

    /* renamed from: a */
    public static void m2313a(String str, Context context, int i, int i2) {
        if (i > 0 && i2 > 0) {
            int a = m2316a(context, i2);
            if (i != C6450ek.m2041a(EnumC6554hp.UploadTinyData)) {
                C6452el.m2038a(context.getApplicationContext()).m2036a(str, i, 1L, a);
            }
        }
    }

    /* renamed from: a */
    public static void m2312a(String str, Context context, C6567ib ibVar, int i) {
        EnumC6544hf a;
        if (context != null && ibVar != null && (a = ibVar.m1312a()) != null) {
            int a2 = m2315a(a);
            if (i <= 0) {
                byte[] a3 = C6581ip.m1017a(ibVar);
                i = a3 != null ? a3.length : 0;
            }
            m2313a(str, context, a2, i);
        }
    }

    /* renamed from: a */
    public static void m2311a(String str, Context context, AbstractC6582iq iqVar, EnumC6544hf hfVar, int i) {
        m2313a(str, context, m2314a(iqVar, hfVar), i);
    }

    /* renamed from: a */
    public static void m2310a(String str, Context context, byte[] bArr) {
        if (context != null && bArr != null && bArr.length > 0) {
            C6567ib ibVar = new C6567ib();
            try {
                C6581ip.m1016a(ibVar, bArr);
                m2312a(str, context, ibVar, bArr.length);
            } catch (C6588iv unused) {
                AbstractC6188c.m3173a("fail to convert bytes to container");
            }
        }
    }
}
