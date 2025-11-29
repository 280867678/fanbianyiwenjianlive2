package com;

import android.content.res.AssetManager;
import arm.r7;
import java.io.InputStream;

/* compiled from: ۖۢۢۢۢۖۖۖۖۖۢۖۢۖۖۢۖۢۢۖۖۖۢۢۢۖۖۢۖۢ */
/* renamed from: com.cD */
/* loaded from: classes6.dex */
public class C3937cD extends r7<InputStream> {
    public C3937cD(AssetManager assetManager, String str) {
        super(assetManager, str);
    }

    /* renamed from: a */
    public Class<InputStream> m57227a() {
        return InputStream.class;
    }

    /* renamed from: a */
    public void m57225a(Object obj) {
        ((InputStream) obj).close();
    }

    /* renamed from: a */
    public Object m57226a(AssetManager assetManager, String str) {
        return assetManager.open(str);
    }
}
