package e.j.a.a.i0;

import android.annotation.TargetApi;
import android.media.AudioAttributes;
import android.support.annotation.Nullable;

/* compiled from: AudioAttributes.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: e  reason: collision with root package name */
    public static final h f8968e = new b().a();

    /* renamed from: a  reason: collision with root package name */
    public final int f8969a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8970b;

    /* renamed from: c  reason: collision with root package name */
    public final int f8971c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    public AudioAttributes f8972d;

    /* compiled from: AudioAttributes.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public int f8973a = 0;

        /* renamed from: b  reason: collision with root package name */
        public int f8974b = 0;

        /* renamed from: c  reason: collision with root package name */
        public int f8975c = 1;

        public h a() {
            return new h(this.f8973a, this.f8974b, this.f8975c);
        }
    }

    @TargetApi(21)
    public AudioAttributes a() {
        if (this.f8972d == null) {
            this.f8972d = new AudioAttributes.Builder().setContentType(this.f8969a).setFlags(this.f8970b).setUsage(this.f8971c).build();
        }
        return this.f8972d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || h.class != obj.getClass()) {
            return false;
        }
        h hVar = (h) obj;
        return this.f8969a == hVar.f8969a && this.f8970b == hVar.f8970b && this.f8971c == hVar.f8971c;
    }

    public int hashCode() {
        return ((((527 + this.f8969a) * 31) + this.f8970b) * 31) + this.f8971c;
    }

    public h(int i2, int i3, int i4) {
        this.f8969a = i2;
        this.f8970b = i3;
        this.f8971c = i4;
    }
}
