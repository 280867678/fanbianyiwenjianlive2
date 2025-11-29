package com.bumptech.glide.p294s;

import android.content.Context;
import com.bumptech.glide.load.AbstractC3537g;
import com.bumptech.glide.p295t.C3957k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.a */
/* loaded from: classes.dex */
public final class C3938a implements AbstractC3537g {

    /* renamed from: b */
    private final int f14945b;

    /* renamed from: c */
    private final AbstractC3537g f14946c;

    private C3938a(int i, AbstractC3537g abstractC3537g) {
        this.f14945b = i;
        this.f14946c = abstractC3537g;
    }

    /* renamed from: b */
    public static AbstractC3537g m13001b(Context context) {
        return new C3938a(context.getResources().getConfiguration().uiMode & 48, C3939b.m12998c(context));
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public boolean equals(Object obj) {
        if (obj instanceof C3938a) {
            C3938a c3938a = (C3938a) obj;
            return this.f14945b == c3938a.f14945b && this.f14946c.equals(c3938a.f14946c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public int hashCode() {
        return C3957k.m12945o(this.f14946c, this.f14945b);
    }

    @Override // com.bumptech.glide.load.AbstractC3537g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14946c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14945b).array());
    }
}
