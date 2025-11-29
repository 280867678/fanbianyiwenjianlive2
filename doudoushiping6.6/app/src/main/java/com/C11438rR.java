package com;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import arm.n7;
import java.nio.ByteBuffer;

/* compiled from: ۢۖۢۢۢۖۢۢۢۖۖۖۢۖۢۖۢۖۢۖۖۖۢۖۢۖۢۖۢۖ */
/* renamed from: com.rR */
/* loaded from: classes6.dex */
public final class C11438rR implements n7<ByteBuffer, Bitmap> {

    /* renamed from: a */
    public final C8575oI f39162a = new C8575oI();

    /* renamed from: a */
    public AbstractC2394aN m33559a(Object obj, int i, int i2, C7637iC iCVar) {
        return this.f39162a.m43637a(ImageDecoder.createSource((ByteBuffer) obj), i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m33558a(Object obj, C7637iC iCVar) {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        return true;
    }
}
