package com.bumptech.glide.p295s;

import android.content.Context;
import com.bumptech.glide.load.AbstractC3519g;
import com.bumptech.glide.p296t.C3939k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.a */
/* loaded from: classes.dex */
public final class C3920a implements AbstractC3519g {

    /* renamed from: b */
    private final int f14939b;

    /* renamed from: c */
    private final AbstractC3519g f14940c;

    private C3920a(int i, AbstractC3519g abstractC3519g) {
        this.f14939b = i;
        this.f14940c = abstractC3519g;
    }

    /* renamed from: b */
    public static AbstractC3519g m17399b(Context context) {
        return new C3920a(context.getResources().getConfiguration().uiMode & 48, C3921b.m17402c(context));
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public boolean equals(Object obj) {
        if (obj instanceof C3920a) {
            C3920a c3920a = (C3920a) obj;
            return this.f14939b == c3920a.f14939b && this.f14940c.equals(c3920a.f14940c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public int hashCode() {
        return C3939k.m17455o(this.f14940c, this.f14939b);
    }

    @Override // com.bumptech.glide.load.AbstractC3519g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f14940c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f14939b).array());
    }
}
