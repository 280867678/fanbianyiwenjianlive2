package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6590ix;
import com.xiaomi.push.C6605jh;

/* renamed from: com.xiaomi.push.ip */
/* loaded from: classes2.dex */
public class C6581ip {
    /* renamed from: a */
    public static short m1018a(Context context, C6567ib ibVar) {
        int i = 0;
        int a = C6501g.m1803a(context, ibVar.f25379b, false).m1797a() + 0 + (C6301ah.m2688b(context) ? 4 : 0);
        if (C6301ah.m2689a(context)) {
            i = 8;
        }
        return (short) (a + i);
    }

    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> void m1016a(T t, byte[] bArr) {
        if (bArr != null) {
            new C6587iu(new C6605jh.C6606a(true, true, bArr.length)).m994a(t, bArr);
            return;
        }
        throw new C6588iv("the message byte is empty.");
    }

    /* renamed from: a */
    public static <T extends AbstractC6582iq<T, ?>> byte[] m1017a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new C6589iw(new C6590ix.C6591a()).m993a(t);
        } catch (C6588iv e) {
            AbstractC6188c.m3171a("convertThriftObjectToBytes catch TException.", e);
            return null;
        }
    }
}
