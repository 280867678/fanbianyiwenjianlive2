package com.google.android.exoplayer2.audio;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import androidx.annotation.Nullable;

/* compiled from: AudioAttributes.java */
/* loaded from: classes.dex */
public final class a {
    public static final a e = new b().a();

    /* renamed from: a  reason: collision with root package name */
    public final int f4472a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4473b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4474c;

    /* renamed from: d  reason: collision with root package name */
    private AudioAttributes f4475d;

    /* compiled from: AudioAttributes.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private int f4476a = 0;

        /* renamed from: b  reason: collision with root package name */
        private int f4477b = 0;

        /* renamed from: c  reason: collision with root package name */
        private int f4478c = 1;

        public b a(int i) {
            this.f4476a = i;
            return this;
        }

        public b b(int i) {
            this.f4477b = i;
            return this;
        }

        public b c(int i) {
            this.f4478c = i;
            return this;
        }

        public a a() {
            return new a(this.f4476a, this.f4477b, this.f4478c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @TargetApi(21)
    public AudioAttributes a() {
        if (this.f4475d == null) {
            this.f4475d = new AudioAttributes.Builder().setContentType(this.f4472a).setFlags(this.f4473b).setUsage(this.f4474c).build();
        }
        return this.f4475d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f4472a == aVar.f4472a && this.f4473b == aVar.f4473b && this.f4474c == aVar.f4474c;
    }

    public int hashCode() {
        return ((((527 + this.f4472a) * 31) + this.f4473b) * 31) + this.f4474c;
    }

    private a(int i, int i2, int i3) {
        this.f4472a = i;
        this.f4473b = i2;
        this.f4474c = i3;
    }
}
