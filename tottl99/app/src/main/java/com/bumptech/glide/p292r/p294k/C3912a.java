package com.bumptech.glide.p292r.p294k;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.EnumC3477a;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.bumptech.glide.r.k.a */
/* loaded from: classes.dex */
public class C3912a implements AbstractC3919e<Drawable> {

    /* renamed from: a */
    private final int f14930a;

    /* renamed from: b */
    private final boolean f14931b;

    /* renamed from: c */
    private C3914b f14932c;

    /* renamed from: com.bumptech.glide.r.k.a$a */
    /* loaded from: classes.dex */
    public static class C3913a {

        /* renamed from: a */
        private final int f14933a;

        /* renamed from: b */
        private boolean f14934b;

        public C3913a() {
            this(IjkMediaCodecInfo.RANK_SECURE);
        }

        public C3913a(int i) {
            this.f14933a = i;
        }

        /* renamed from: a */
        public C3912a mo13696a() {
            return new C3912a(this.f14933a, this.f14934b);
        }
    }

    protected C3912a(int i, boolean z) {
        this.f14930a = i;
        this.f14931b = z;
    }

    /* renamed from: b */
    private AbstractC3917d<Drawable> m17386b() {
        if (this.f14932c == null) {
            this.f14932c = new C3914b(this.f14930a, this.f14931b);
        }
        return this.f14932c;
    }

    @Override // com.bumptech.glide.p292r.p294k.AbstractC3919e
    /* renamed from: a */
    public AbstractC3917d<Drawable> mo13695a(EnumC3477a enumC3477a, boolean z) {
        return enumC3477a == EnumC3477a.MEMORY_CACHE ? C3915c.m17391b() : m17386b();
    }
}
