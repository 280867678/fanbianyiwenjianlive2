package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.support.annotation.AbstractC0209ag;

/* renamed from: com.google.android.exoplayer2.audio.b */
/* loaded from: classes4.dex */
public final class C5974b {

    /* renamed from: a */
    public static final C5974b f17411a = new C5976a().m50931a();

    /* renamed from: b */
    public final int f17412b;

    /* renamed from: c */
    public final int f17413c;

    /* renamed from: d */
    public final int f17414d;

    /* renamed from: e */
    private AudioAttributes f17415e;

    /* renamed from: com.google.android.exoplayer2.audio.b$a */
    /* loaded from: classes4.dex */
    public static final class C5976a {

        /* renamed from: a */
        private int f17416a = 0;

        /* renamed from: b */
        private int f17417b = 0;

        /* renamed from: c */
        private int f17418c = 1;

        /* renamed from: a */
        public C5976a m50930a(int i) {
            this.f17416a = i;
            return this;
        }

        /* renamed from: b */
        public C5976a m50929b(int i) {
            this.f17417b = i;
            return this;
        }

        /* renamed from: c */
        public C5976a m50928c(int i) {
            this.f17418c = i;
            return this;
        }

        /* renamed from: a */
        public C5974b m50931a() {
            return new C5974b(this.f17416a, this.f17417b, this.f17418c);
        }
    }

    private C5974b(int i, int i2, int i3) {
        this.f17412b = i;
        this.f17413c = i2;
        this.f17414d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    /* renamed from: a */
    public AudioAttributes m50932a() {
        if (this.f17415e == null) {
            this.f17415e = new AudioAttributes.Builder().setContentType(this.f17412b).setFlags(this.f17413c).setUsage(this.f17414d).build();
        }
        return this.f17415e;
    }

    public boolean equals(@AbstractC0209ag Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C5974b bVar = (C5974b) obj;
        return this.f17412b == bVar.f17412b && this.f17413c == bVar.f17413c && this.f17414d == bVar.f17414d;
    }

    public int hashCode() {
        return ((((527 + this.f17412b) * 31) + this.f17413c) * 31) + this.f17414d;
    }
}
