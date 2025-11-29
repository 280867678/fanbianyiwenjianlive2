package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.c.h8;
import d.l.c.s8;

/* loaded from: classes.dex */
public class z7 {
    public static short a(Context context, l7 l7Var) {
        int i2 = 0;
        int a2 = g5.m5706a(context, l7Var.f10577f).a() + 0 + (i.b(context) ? 4 : 0);
        if (i.a(context)) {
            i2 = 8;
        }
        return (short) (a2 + i2);
    }

    public static <T extends a8<T, ?>> void a(T t, byte[] bArr) {
        if (bArr != null) {
            new e8(new s8.a(true, true, bArr.length)).a(t, bArr);
            return;
        }
        throw new f8("the message byte is empty.");
    }

    public static <T extends a8<T, ?>> byte[] a(T t) {
        if (t == null) {
            return null;
        }
        try {
            return new g8(new h8.a()).a(t);
        } catch (f8 e2) {
            c.a("convertThriftObjectToBytes catch TException.", e2);
            return null;
        }
    }
}
