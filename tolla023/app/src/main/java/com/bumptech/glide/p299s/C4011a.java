package com.bumptech.glide.p299s;

import android.content.Context;
import com.bumptech.glide.load.AbstractC3610g;
import com.bumptech.glide.p300t.C4030k;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* renamed from: com.bumptech.glide.s.a */
/* loaded from: classes.dex */
public final class C4011a implements AbstractC3610g {

    /* renamed from: b */
    private final int f15118b;

    /* renamed from: c */
    private final AbstractC3610g f15119c;

    private C4011a(int i, AbstractC3610g abstractC3610g) {
        this.f15118b = i;
        this.f15119c = abstractC3610g;
    }

    /* renamed from: b */
    public static AbstractC3610g m13912b(Context context) {
        return new C4011a(context.getResources().getConfiguration().uiMode & 48, C4012b.m13909c(context));
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public boolean equals(Object obj) {
        if (obj instanceof C4011a) {
            C4011a c4011a = (C4011a) obj;
            return this.f15118b == c4011a.f15118b && this.f15119c.equals(c4011a.f15119c);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public int hashCode() {
        return C4030k.m13856o(this.f15119c, this.f15118b);
    }

    @Override // com.bumptech.glide.load.AbstractC3610g
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        this.f15119c.updateDiskCacheKey(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f15118b).array());
    }
}
