package com;

import android.graphics.Bitmap;
import arm.f9;
import arm.l7;
import arm.qd;
import java.io.ByteArrayOutputStream;

/* compiled from: ۖۖۖۢۢۢۖۖۢۖۢۖۢۢۖۢۢۖۖۢۖۢۖۖۖۢۢۖۖۖ */
/* renamed from: com.jD */
/* loaded from: classes6.dex */
public class C7711jD implements qd<Bitmap, byte[]> {

    /* renamed from: a */
    public final Bitmap.CompressFormat f25655a = Bitmap.CompressFormat.JPEG;

    /* renamed from: b */
    public final int f25656b = 100;

    /* renamed from: a */
    public f9<byte[]> m44021a(f9<Bitmap> f9Var, l7 l7Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ((Bitmap) f9Var.mo67801d()).compress(this.f25655a, this.f25656b, byteArrayOutputStream);
        f9Var.mo67800e();
        return new C11210pG(byteArrayOutputStream.toByteArray());
    }
}
