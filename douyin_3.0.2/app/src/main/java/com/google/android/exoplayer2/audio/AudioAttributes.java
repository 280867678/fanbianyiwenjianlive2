package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import androidx.annotation.Nullable;

/* renamed from: com.google.android.exoplayer2.audio.a */
/* loaded from: classes.dex */
public final class AudioAttributes {

    /* renamed from: a */
    public static final AudioAttributes f13402a = new C2090a().m23565a();

    /* renamed from: b */
    public final int f13403b;

    /* renamed from: c */
    public final int f13404c;

    /* renamed from: d */
    public final int f13405d;

    /* renamed from: e */
    private android.media.AudioAttributes f13406e;

    /* compiled from: AudioAttributes.java */
    /* renamed from: com.google.android.exoplayer2.audio.a$a */
    /* loaded from: classes.dex */
    public static final class C2090a {

        /* renamed from: a */
        private int f13407a = 0;

        /* renamed from: b */
        private int f13408b = 0;

        /* renamed from: c */
        private int f13409c = 1;

        /* renamed from: a */
        public C2090a m23564a(int i) {
            this.f13407a = i;
            return this;
        }

        /* renamed from: b */
        public C2090a m23563b(int i) {
            this.f13408b = i;
            return this;
        }

        /* renamed from: c */
        public C2090a m23562c(int i) {
            this.f13409c = i;
            return this;
        }

        /* renamed from: a */
        public AudioAttributes m23565a() {
            return new AudioAttributes(this.f13407a, this.f13408b, this.f13409c);
        }
    }

    private AudioAttributes(int i, int i2, int i3) {
        this.f13403b = i;
        this.f13404c = i2;
        this.f13405d = i3;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    /* renamed from: a */
    public android.media.AudioAttributes m23566a() {
        if (this.f13406e == null) {
            this.f13406e = new AudioAttributes.Builder().setContentType(this.f13403b).setFlags(this.f13404c).setUsage(this.f13405d).build();
        }
        return this.f13406e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AudioAttributes aVar = (AudioAttributes) obj;
        return this.f13403b == aVar.f13403b && this.f13404c == aVar.f13404c && this.f13405d == aVar.f13405d;
    }

    public int hashCode() {
        return ((((527 + this.f13403b) * 31) + this.f13404c) * 31) + this.f13405d;
    }
}
