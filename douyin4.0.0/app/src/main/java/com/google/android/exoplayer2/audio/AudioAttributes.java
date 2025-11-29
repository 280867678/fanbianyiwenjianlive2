package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.audio.a */
/* loaded from: classes.dex */
public final class AudioAttributes {

    /* renamed from: a */
    public static final AudioAttributes f15428a = new C2452a().m26150a();

    /* renamed from: b */
    public final int f15429b;

    /* renamed from: c */
    public final int f15430c;

    /* renamed from: d */
    public final int f15431d;

    /* renamed from: e */
    private android.media.AudioAttributes f15432e;

    /* compiled from: AudioAttributes.java */
    /* renamed from: com.google.android.exoplayer2.audio.a$a */
    /* loaded from: classes.dex */
    public static final class C2452a {

        /* renamed from: a */
        private int f15433a = 0;

        /* renamed from: b */
        private int f15434b = 0;

        /* renamed from: c */
        private int f15435c = 1;

        /* renamed from: a */
        public C2452a m26149a(int i) {
            this.f15433a = i;
            return this;
        }

        /* renamed from: b */
        public C2452a m26148b(int i) {
            this.f15434b = i;
            return this;
        }

        /* renamed from: c */
        public C2452a m26147c(int i) {
            this.f15435c = i;
            return this;
        }

        /* renamed from: a */
        public AudioAttributes m26150a() {
            return new AudioAttributes(this.f15433a, this.f15434b, this.f15435c);
        }
    }

    private AudioAttributes(int i, int i2, int i3) {
        this.f15429b = i;
        this.f15430c = i2;
        this.f15431d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    /* renamed from: a */
    public android.media.AudioAttributes m26151a() {
        if (this.f15432e == null) {
            this.f15432e = new AudioAttributes.Builder().setContentType(this.f15429b).setFlags(this.f15430c).setUsage(this.f15431d).build();
        }
        return this.f15432e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioAttributes aVar = (AudioAttributes) obj;
        return this.f15429b == aVar.f15429b && this.f15430c == aVar.f15430c && this.f15431d == aVar.f15431d;
    }

    public int hashCode() {
        return ((((527 + this.f15429b) * 31) + this.f15430c) * 31) + this.f15431d;
    }
}
