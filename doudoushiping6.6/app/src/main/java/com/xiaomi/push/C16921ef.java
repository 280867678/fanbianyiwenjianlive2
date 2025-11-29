package com.xiaomi.push;

import android.util.Log;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16924ei;

/* renamed from: com.xiaomi.push.ef */
/* loaded from: classes5.dex */
class C16921ef {

    /* renamed from: a */
    private static final boolean f53149a = Log.isLoggable("BCompressed", 3);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static byte[] m20704a(C16920ee eeVar, byte[] bArr) {
        try {
            byte[] a = C16924ei.C16925a.m20686a(bArr);
            if (f53149a) {
                AbstractC16662c.m22022a("BCompressed", "decompress " + bArr.length + " to " + a.length + " for " + eeVar);
                if (eeVar.f53145b == 1) {
                    AbstractC16662c.m22022a("BCompressed", "decompress not support upStream");
                }
            }
            return a;
        } catch (Exception e) {
            AbstractC16662c.m22022a("BCompressed", "decompress error " + e);
            return bArr;
        }
    }
}
