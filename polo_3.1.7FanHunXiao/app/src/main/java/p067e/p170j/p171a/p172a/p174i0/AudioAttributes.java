package p067e.p170j.p171a.p172a.p174i0;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.support.annotation.Nullable;

/* renamed from: e.j.a.a.i0.h */
/* loaded from: classes.dex */
public final class AudioAttributes {

    /* renamed from: e */
    public static final AudioAttributes f13475e = new C4369b().m8675a();

    /* renamed from: a */
    public final int f13476a;

    /* renamed from: b */
    public final int f13477b;

    /* renamed from: c */
    public final int f13478c;
    @Nullable

    /* renamed from: d */
    public android.media.AudioAttributes f13479d;

    /* compiled from: AudioAttributes.java */
    /* renamed from: e.j.a.a.i0.h$b */
    /* loaded from: classes.dex */
    public static final class C4369b {

        /* renamed from: a */
        public int f13480a = 0;

        /* renamed from: b */
        public int f13481b = 0;

        /* renamed from: c */
        public int f13482c = 1;

        /* renamed from: a */
        public AudioAttributes m8675a() {
            return new AudioAttributes(this.f13480a, this.f13481b, this.f13482c);
        }
    }

    @TargetApi(21)
    /* renamed from: a */
    public android.media.AudioAttributes m8676a() {
        if (this.f13479d == null) {
            this.f13479d = new AudioAttributes.Builder().setContentType(this.f13476a).setFlags(this.f13477b).setUsage(this.f13478c).build();
        }
        return this.f13479d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes hVar = (AudioAttributes) obj;
        return this.f13476a == hVar.f13476a && this.f13477b == hVar.f13477b && this.f13478c == hVar.f13478c;
    }

    public int hashCode() {
        return ((((527 + this.f13476a) * 31) + this.f13477b) * 31) + this.f13478c;
    }

    public AudioAttributes(int i, int i2, int i3) {
        this.f13476a = i;
        this.f13477b = i2;
        this.f13478c = i3;
    }
}
