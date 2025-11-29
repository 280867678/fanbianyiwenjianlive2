package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.push.ce */
/* loaded from: classes3.dex */
public class C16849ce {
    /* renamed from: a */
    public static int m21143a(Context context, int i) {
        int b = C16974fx.m20470b(context);
        if (-1 == b) {
            return -1;
        }
        return (i * (b == 0 ? 13 : 11)) / 10;
    }

    /* renamed from: a */
    public static int m21142a(EnumC17022hf hfVar) {
        return C16903dq.m20803b(hfVar.m20309a());
    }

    /* renamed from: a */
    public static int m21141a(AbstractC17060iq iqVar, EnumC17022hf hfVar) {
        int b;
        switch (C16850cf.f52880a[hfVar.ordinal()]) {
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
                return C16903dq.m20803b(hfVar.m20309a());
            case 11:
                b = C16903dq.m20803b(hfVar.m20309a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof C17039hw) {
                            String str = ((C17039hw) iqVar).f54004d;
                            if (!TextUtils.isEmpty(str) && C16903dq.m20805a(C16903dq.m20801b(str)) != -1) {
                                b = C16903dq.m20805a(C16903dq.m20801b(str));
                                break;
                            }
                        } else if (iqVar instanceof C17048ie) {
                            String str2 = ((C17048ie) iqVar).f54113d;
                            if (!TextUtils.isEmpty(str2)) {
                                if (C16903dq.m20805a(C16903dq.m20801b(str2)) != -1) {
                                    b = C16903dq.m20805a(C16903dq.m20801b(str2));
                                }
                                if (EnumC17032hp.UploadTinyData.equals(C16903dq.m20801b(str2))) {
                                    return -1;
                                }
                            }
                        }
                    } catch (Exception unused) {
                        AbstractC16662c.m22013d("PERF_ERROR : parse Notification type error");
                        return b;
                    }
                }
                break;
            case 12:
                b = C16903dq.m20803b(hfVar.m20309a());
                if (iqVar != null) {
                    try {
                        if (iqVar instanceof C17044ia) {
                            String b2 = ((C17044ia) iqVar).m20028b();
                            if (!TextUtils.isEmpty(b2) && EnumC16943ev.m20631a(b2) != -1) {
                                b = EnumC16943ev.m20631a(b2);
                                break;
                            }
                        } else if (iqVar instanceof C17042hz) {
                            String a = ((C17042hz) iqVar).m20059a();
                            if (!TextUtils.isEmpty(a) && EnumC16943ev.m20631a(a) != -1) {
                                return EnumC16943ev.m20631a(a);
                            }
                        }
                    } catch (Exception unused2) {
                        AbstractC16662c.m22013d("PERF_ERROR : parse Command type error");
                        break;
                    }
                }
                break;
            default:
                return -1;
        }
        return b;
    }

    /* renamed from: a */
    public static void m21140a(String str, Context context, int i, int i2) {
        if (i > 0 && i2 > 0) {
            int a = m21143a(context, i2);
            if (i != C16903dq.m20805a(EnumC17032hp.UploadTinyData)) {
                C16905dr.m20798a(context.getApplicationContext()).m20796a(str, i, 1L, a);
            }
        }
    }

    /* renamed from: a */
    public static void m21139a(String str, Context context, C17045ib ibVar, int i) {
        EnumC17022hf a;
        if (context != null && ibVar != null && (a = ibVar.m20016a()) != null) {
            int a2 = m21142a(a);
            if (i <= 0) {
                byte[] a3 = C17001gp.m20341a(ibVar);
                i = a3 != null ? a3.length : 0;
            }
            m21140a(str, context, a2, i);
        }
    }

    /* renamed from: a */
    public static void m21138a(String str, Context context, AbstractC17060iq iqVar, EnumC17022hf hfVar, int i) {
        m21140a(str, context, m21141a(iqVar, hfVar), i);
    }

    /* renamed from: a */
    public static void m21137a(String str, Context context, byte[] bArr) {
        if (context != null && bArr != null && bArr.length > 0) {
            C17045ib ibVar = new C17045ib();
            try {
                C17001gp.m20340a(ibVar, bArr);
                m21139a(str, context, ibVar, bArr.length);
            } catch (C17065iv unused) {
                AbstractC16662c.m22023a("fail to convert bytes to container");
            }
        }
    }
}
