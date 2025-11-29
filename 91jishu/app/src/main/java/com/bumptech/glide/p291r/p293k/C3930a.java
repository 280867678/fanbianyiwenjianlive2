package com.bumptech.glide.p291r.p293k;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.EnumC3495a;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.bumptech.glide.r.k.a */
/* loaded from: classes.dex */
public class C3930a implements AbstractC3937e<Drawable> {

    /* renamed from: a */
    private final int f14936a;

    /* renamed from: b */
    private final boolean f14937b;

    /* renamed from: c */
    private C3932b f14938c;

    /* renamed from: com.bumptech.glide.r.k.a$a */
    /* loaded from: classes.dex */
    public static class C3931a {

        /* renamed from: a */
        private final int f14939a;

        /* renamed from: b */
        private boolean f14940b;

        public C3931a() {
            this(IjkMediaCodecInfo.RANK_SECURE);
        }

        public C3931a(int i) {
            this.f14939a = i;
        }

        /* renamed from: a */
        public C3930a m13009a() {
            return new C3930a(this.f14939a, this.f14940b);
        }
    }

    protected C3930a(int i, boolean z) {
        this.f14936a = i;
        this.f14937b = z;
    }

    /* renamed from: b */
    private AbstractC3935d<Drawable> m13010b() {
        if (this.f14938c == null) {
            this.f14938c = new C3932b(this.f14936a, this.f14937b);
        }
        return this.f14938c;
    }

    @Override // com.bumptech.glide.p291r.p293k.AbstractC3937e
    /* renamed from: a */
    public AbstractC3935d<Drawable> mo13002a(EnumC3495a enumC3495a, boolean z) {
        return enumC3495a == EnumC3495a.MEMORY_CACHE ? C3933c.m13007b() : m13010b();
    }
}
