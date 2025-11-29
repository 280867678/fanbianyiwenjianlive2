package com;

import android.content.res.AssetManager;
import android.os.ParcelFileDescriptor;
import arm.r7;

/* compiled from: ۖۢۢۖۢۖۢۖۖۖۢۖۖۖۖۖۖۢۢۖۢۖۖۖۢۢۖۢۢۢ */
/* renamed from: com.rJ */
/* loaded from: classes6.dex */
public class C11430rJ extends r7<ParcelFileDescriptor> {
    public C11430rJ(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    /* renamed from: a */
    public Class<ParcelFileDescriptor> m33576a() {
        return ParcelFileDescriptor.class;
    }

    /* renamed from: a */
    public void m33574a(Object obj) {
        ((ParcelFileDescriptor) obj).close();
    }

    /* renamed from: a */
    public Object m33575a(AssetManager assetManager, String str) {
        return assetManager.openFd(str).getParcelFileDescriptor();
    }
}
