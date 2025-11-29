package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6473fe;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.fb */
/* loaded from: classes2.dex */
public class C6470fb {

    /* renamed from: a */
    private static final boolean f24579a = Log.isLoggable("BCompressed", 3);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m1916a(C6469fa faVar, byte[] bArr) {
        try {
            byte[] a = C6473fe.C6474a.m1898a(bArr);
            if (f24579a) {
                AbstractC6188c.m3172a("BCompressed", "decompress " + bArr.length + " to " + a.length + " for " + faVar);
                if (faVar.f24574a == 1) {
                    AbstractC6188c.m3172a("BCompressed", "decompress not support upStream");
                }
            }
            return a;
        } catch (Exception e) {
            AbstractC6188c.m3172a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}
