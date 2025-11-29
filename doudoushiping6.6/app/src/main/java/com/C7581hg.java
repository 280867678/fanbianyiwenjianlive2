package com;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import arm.n7;
import java.io.InputStream;

/* compiled from: ۖۢۢۢۢۖۖۢۢۢۖۢۢۖۢۖۖۖۖۖۢۢۖۢۖۢۖۢۖۖ */
/* renamed from: com.hg */
/* loaded from: classes6.dex */
public final class C7581hg implements n7<InputStream, Bitmap> {

    /* renamed from: a */
    public final C8575oI f25328a = new C8575oI();

    /* renamed from: a */
    public AbstractC2394aN m44538a(Object obj, int i, int i2, C7637iC iCVar) {
        return this.f25328a.m43637a(ImageDecoder.createSource(C8511my.m42209a((InputStream) obj)), i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m44537a(Object obj, C7637iC iCVar) {
        InputStream inputStream = (InputStream) obj;
        return true;
    }
}
