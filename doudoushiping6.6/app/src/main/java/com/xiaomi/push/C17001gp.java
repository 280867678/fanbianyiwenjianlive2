package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C17067ix;
import com.xiaomi.push.C17079jh;

/* renamed from: com.xiaomi.push.gp */
/* loaded from: classes3.dex */
public class C17001gp {
    /* renamed from: a */
    public static short m20342a(Context context, C17045ib ibVar) {
        int i = 0;
        int a = C16978g.m20455a(context, ibVar.f54079b, false).m20444a() + 0 + (C17087l.m19614b(context) ? 4 : 0);
        if (C17087l.m19615a(context)) {
            i = 8;
        }
        return (short) (a + i);
    }

    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> void m20340a(T t, byte[] bArr) {
        if (bArr != null) {
            new C17006gt(new C17079jh.C17080a(true, true, bArr.length)).m20320a(t, bArr);
            return;
        }
        throw new C17065iv("the message byte is empty.");
    }

    /* renamed from: a */
    public static <T extends AbstractC17060iq<T, ?>> byte[] m20341a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new C17007gu(new C17067ix.C17068a()).m20319a(t);
        } catch (C17065iv e) {
            AbstractC16662c.m22021a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }
}
