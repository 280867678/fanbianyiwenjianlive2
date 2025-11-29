package com.bumptech.glide.p296r.p298k;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.EnumC3568a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.bumptech.glide.r.k.a */
/* loaded from: classes.dex */
public class C4003a implements AbstractC4010e<Drawable> {

    /* renamed from: a */
    private final int f15109a;

    /* renamed from: b */
    private final boolean f15110b;

    /* renamed from: c */
    private C4005b f15111c;

    /* renamed from: com.bumptech.glide.r.k.a$a */
    /* loaded from: classes.dex */
    public static class C4004a {

        /* renamed from: a */
        private final int f15112a;

        /* renamed from: b */
        private boolean f15113b;

        public C4004a() {
            this(IjkMediaCodecInfo.RANK_SECURE);
        }

        public C4004a(int i) {
            this.f15112a = i;
        }

        /* renamed from: a */
        public C4003a m13920a() {
            return new C4003a(this.f15112a, this.f15113b);
        }
    }

    protected C4003a(int i, boolean z) {
        this.f15109a = i;
        this.f15110b = z;
    }

    /* renamed from: b */
    private AbstractC4008d<Drawable> m13921b() {
        if (this.f15111c == null) {
            this.f15111c = new C4005b(this.f15109a, this.f15110b);
        }
        return this.f15111c;
    }

    @Override // com.bumptech.glide.p296r.p298k.AbstractC4010e
    /* renamed from: a */
    public AbstractC4008d<Drawable> mo13913a(EnumC3568a enumC3568a, boolean z) {
        return enumC3568a == EnumC3568a.MEMORY_CACHE ? C4006c.m13918b() : m13921b();
    }
}
