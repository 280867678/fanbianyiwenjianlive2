package com.wasai.apk.p428c;

import android.content.res.Resources;
import android.graphics.Bitmap;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p253a.AbstractC2866e;
import com.bumptech.glide.load.p252d.p253a.TransformationUtils;
import com.bumptech.glide.p241g.C2726k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.wasai.apk.c.b */
/* loaded from: classes2.dex */
public class GlideRoundTransform extends AbstractC2866e {

    /* renamed from: b */
    private static final byte[] f22060b = "com.wasai.apk.glide.GlideRoundTransform".getBytes(f14341a);

    /* renamed from: c */
    private int f22061c;

    public GlideRoundTransform(int i) {
        this.f22061c = (int) (Resources.getSystem().getDisplayMetrics().density * i);
    }

    @Override // com.bumptech.glide.load.p252d.p253a.AbstractC2866e
    /* renamed from: a */
    protected Bitmap mo4469a(BitmapPool eVar, Bitmap bitmap, int i, int i2) {
        int i3 = this.f22061c;
        return i3 == 0 ? bitmap : TransformationUtils.m10607b(eVar, bitmap, i3);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object obj) {
        return (obj instanceof GlideRoundTransform) && this.f22061c == ((GlideRoundTransform) obj).f22061c;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return C2726k.m11193b("com.wasai.apk.glide.GlideRoundTransform".hashCode(), C2726k.m11194b(this.f22061c));
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(f22060b);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f22061c).array());
    }
}
