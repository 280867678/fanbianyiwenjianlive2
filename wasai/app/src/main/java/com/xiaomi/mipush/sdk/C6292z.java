package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.AbstractC6582iq;
import com.xiaomi.push.C6344bj;
import com.xiaomi.push.C6537h;
import com.xiaomi.push.C6559hu;
import com.xiaomi.push.C6560hv;
import com.xiaomi.push.C6561hw;
import com.xiaomi.push.C6566ia;
import com.xiaomi.push.C6567ib;
import com.xiaomi.push.C6570ie;
import com.xiaomi.push.C6572ig;
import com.xiaomi.push.C6573ih;
import com.xiaomi.push.C6574ii;
import com.xiaomi.push.C6576ik;
import com.xiaomi.push.C6578im;
import com.xiaomi.push.C6580io;
import com.xiaomi.push.C6581ip;
import com.xiaomi.push.EnumC6544hf;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.mipush.sdk.z */
/* loaded from: classes2.dex */
public class C6292z {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> C6567ib m2714a(Context context, T t, EnumC6544hf hfVar) {
        return m2713a(context, t, hfVar, !hfVar.equals(EnumC6544hf.Registration), context.getPackageName(), C6232ao.m2965a(context).m2956c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> C6567ib m2713a(Context context, T t, EnumC6544hf hfVar, boolean z, String str, String str2) {
        return m2712a(context, t, hfVar, z, str, str2, true);
    }

    /* renamed from: a */
    protected static <T extends AbstractC6582iq<T, ?>> C6567ib m2712a(Context context, T t, EnumC6544hf hfVar, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] a = C6581ip.m1017a(t);
        if (a == null) {
            str3 = "invoke convertThriftObjectToBytes method, return null.";
        } else {
            C6567ib ibVar = new C6567ib();
            if (z) {
                String f = C6232ao.m2965a(context).m2953f();
                if (TextUtils.isEmpty(f)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        a = C6537h.m1666b(C6344bj.m2533a(f), a);
                    } catch (Exception unused) {
                        AbstractC6188c.m3163d("encryption error. ");
                    }
                }
            }
            C6559hu huVar = new C6559hu();
            huVar.f25230a = 5L;
            huVar.f25231a = "fakeid";
            ibVar.m1304a(huVar);
            ibVar.m1300a(ByteBuffer.wrap(a));
            ibVar.m1306a(hfVar);
            ibVar.m1294b(z2);
            ibVar.m1295b(str);
            ibVar.m1299a(z);
            ibVar.m1301a(str2);
            return ibVar;
        }
        AbstractC6188c.m3173a(str3);
        return null;
    }

    /* renamed from: a */
    public static AbstractC6582iq m2715a(Context context, C6567ib ibVar) {
        byte[] bArr;
        if (ibVar.m1296b()) {
            try {
                bArr = C6537h.m1667a(C6344bj.m2533a(C6232ao.m2965a(context).m2953f()), ibVar.m1307a());
            } catch (Exception e) {
                throw new C6253bg("the aes decrypt failed.", e);
            }
        } else {
            bArr = ibVar.m1307a();
        }
        AbstractC6582iq a = m2711a(ibVar.m1312a(), ibVar.f25380b);
        if (a != null) {
            C6581ip.m1016a(a, bArr);
        }
        return a;
    }

    /* renamed from: a */
    private static AbstractC6582iq m2711a(EnumC6544hf hfVar, boolean z) {
        switch (C6217aa.f23809a[hfVar.ordinal()]) {
            case 1:
                return new C6572ig();
            case 2:
                return new C6578im();
            case 3:
                return new C6576ik();
            case 4:
                return new C6580io();
            case 5:
                return new C6574ii();
            case 6:
                return new C6560hv();
            case 7:
                return new C6566ia();
            case 8:
                return new C6573ih();
            case 9:
                if (z) {
                    return new C6570ie();
                }
                C6561hw hwVar = new C6561hw();
                hwVar.m1422a(true);
                return hwVar;
            case 10:
                return new C6566ia();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static <T extends AbstractC6582iq<T, ?>> C6567ib m2710b(Context context, T t, EnumC6544hf hfVar, boolean z, String str, String str2) {
        return m2712a(context, t, hfVar, z, str, str2, false);
    }
}
