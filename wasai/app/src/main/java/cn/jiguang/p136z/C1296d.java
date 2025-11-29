package cn.jiguang.p136z;

import android.text.TextUtils;
import cn.jiguang.p068aa.C0912a;
import cn.jiguang.p125o.C1232d;

/* renamed from: cn.jiguang.z.d */
/* loaded from: classes.dex */
public class C1296d {

    /* renamed from: a */
    private static long f6454a = 1;

    /* renamed from: a */
    public static long m18805a() {
        f6454a++;
        if (f6454a >= 2147483647L) {
            f6454a = 1L;
        }
        return f6454a;
    }

    /* renamed from: a */
    public static byte[] m18804a(long j, String str) {
        C0912a aVar = new C0912a(20480);
        aVar.m20879a(0);
        aVar.m20878a(j);
        if (str != null && !TextUtils.isEmpty(str)) {
            aVar.m20876a(C1232d.m19092f(str));
        }
        return aVar.m20880a();
    }
}
