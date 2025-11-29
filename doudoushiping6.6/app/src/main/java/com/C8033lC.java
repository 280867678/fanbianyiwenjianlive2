package com;

import android.os.ParcelFileDescriptor;
import arm.pa;
import com.umeng.socialize.net.dplus.C16398a;
import java.io.File;

/* compiled from: ۢۢۢۢۢۢۖۢۖۢۢۖۢۖۖۢۖۢۖۢۢۖۢۢۢۢۢۖۢۢ */
/* renamed from: com.lC */
/* loaded from: classes6.dex */
public class C8033lC implements pa.d<ParcelFileDescriptor> {
    /* renamed from: a */
    public Class<ParcelFileDescriptor> m43572a() {
        return ParcelFileDescriptor.class;
    }

    /* renamed from: a */
    public void m43570a(Object obj) {
        ((ParcelFileDescriptor) obj).close();
    }

    /* renamed from: a */
    public Object m43571a(File file) {
        return ParcelFileDescriptor.open(file, C16398a.f51297ad);
    }
}
