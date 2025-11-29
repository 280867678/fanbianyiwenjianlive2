package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.AbstractC17060iq;
import com.xiaomi.push.C16797ap;
import com.xiaomi.push.C16993gi;
import com.xiaomi.push.C17001gp;
import com.xiaomi.push.C17037hu;
import com.xiaomi.push.C17038hv;
import com.xiaomi.push.C17039hw;
import com.xiaomi.push.C17044ia;
import com.xiaomi.push.C17045ib;
import com.xiaomi.push.C17048ie;
import com.xiaomi.push.C17050ig;
import com.xiaomi.push.C17051ih;
import com.xiaomi.push.C17052ii;
import com.xiaomi.push.C17054ik;
import com.xiaomi.push.C17056im;
import com.xiaomi.push.C17058io;
import com.xiaomi.push.EnumC17022hf;
import java.nio.ByteBuffer;

/* renamed from: com.xiaomi.mipush.sdk.ae */
/* loaded from: classes3.dex */
public class C16695ae {
    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> C17045ib m21870a(Context context, T t, EnumC17022hf hfVar) {
        return m21869a(context, t, hfVar, !hfVar.equals(EnumC17022hf.Registration), context.getPackageName(), C16712au.m21784a(context).m21774c());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> C17045ib m21869a(Context context, T t, EnumC17022hf hfVar, boolean z, String str, String str2) {
        return m21868a(context, t, hfVar, z, str, str2, true);
    }

    /* renamed from: a */
    protected static <T extends AbstractC17060iq<T, ?>> C17045ib m21868a(Context context, T t, EnumC17022hf hfVar, boolean z, String str, String str2, boolean z2) {
        String str3;
        byte[] a = C17001gp.m20341a(t);
        if (a == null) {
            str3 = "invoke convertThriftObjectToBytes method, return null.";
        } else {
            C17045ib ibVar = new C17045ib();
            if (z) {
                String f = C16712au.m21784a(context).m21769f();
                if (TextUtils.isEmpty(f)) {
                    str3 = "regSecret is empty, return null";
                } else {
                    try {
                        a = C16993gi.m20403b(C16797ap.m21361c(f), a);
                    } catch (Exception unused) {
                        AbstractC16662c.m22013d("encryption error. ");
                    }
                }
            }
            C17037hu huVar = new C17037hu();
            huVar.f53937a = 5L;
            huVar.f53938a = "fakeid";
            ibVar.m20008a(huVar);
            ibVar.m20004a(ByteBuffer.wrap(a));
            ibVar.m20010a(hfVar);
            ibVar.m19998b(z2);
            ibVar.m19999b(str);
            ibVar.m20003a(z);
            ibVar.m20005a(str2);
            return ibVar;
        }
        AbstractC16662c.m22023a(str3);
        return null;
    }

    /* renamed from: a */
    public static AbstractC17060iq m21871a(Context context, C17045ib ibVar) {
        byte[] bArr;
        if (ibVar.m20000b()) {
            try {
                bArr = C16993gi.m20404a(C16797ap.m21361c(C16712au.m21784a(context).m21769f()), ibVar.m20011a());
            } catch (Exception e) {
                throw new C16764t("the aes decrypt failed.", e);
            }
        } else {
            bArr = ibVar.m20011a();
        }
        AbstractC17060iq a = m21867a(ibVar.m20016a(), ibVar.f54080b);
        if (a != null) {
            C17001gp.m20340a(a, bArr);
        }
        return a;
    }

    /* renamed from: a */
    private static AbstractC17060iq m21867a(EnumC17022hf hfVar, boolean z) {
        switch (C16697ag.f52486a[hfVar.ordinal()]) {
            case 1:
                return new C17050ig();
            case 2:
                return new C17056im();
            case 3:
                return new C17054ik();
            case 4:
                return new C17058io();
            case 5:
                return new C17052ii();
            case 6:
                return new C17038hv();
            case 7:
                return new C17044ia();
            case 8:
                return new C17051ih();
            case 9:
                if (z) {
                    return new C17048ie();
                }
                C17039hw hwVar = new C17039hw();
                hwVar.m20088a(true);
                return hwVar;
            case 10:
                return new C17044ia();
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public static <T extends AbstractC17060iq<T, ?>> C17045ib m21866b(Context context, T t, EnumC17022hf hfVar, boolean z, String str, String str2) {
        return m21868a(context, t, hfVar, z, str, str2, false);
    }
}
