package tencent.p741x4;

import android.media.AudioAttributes;
import tencent.p774y6.C6958m0;

/* renamed from: tencent.x4.o */
/* loaded from: classes.dex */
public final class AudioAttributes {

    /* renamed from: f */
    public static final AudioAttributes f25038f = new AudioAttributes(0, 0, 1, 1, null);

    /* renamed from: a */
    public final int f25039a;

    /* renamed from: b */
    public final int f25040b;

    /* renamed from: c */
    public final int f25041c;

    /* renamed from: d */
    public final int f25042d;

    /* renamed from: e */
    public android.media.AudioAttributes f25043e;

    public AudioAttributes(int i, int i2, int i3, int i4, C6703a aVar) {
        this.f25039a = i;
        this.f25040b = i2;
        this.f25041c = i3;
        this.f25042d = i4;
    }

    /* renamed from: a */
    public android.media.AudioAttributes m1428a() {
        if (this.f25043e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f25039a).setFlags(this.f25040b).setUsage(this.f25041c);
            if (C6958m0.f26345a >= 29) {
                usage.setAllowedCapturePolicy(this.f25042d);
            }
            this.f25043e = usage.build();
        }
        return this.f25043e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AudioAttributes.class != obj.getClass()) {
            return false;
        }
        AudioAttributes oVar = (AudioAttributes) obj;
        return this.f25039a == oVar.f25039a && this.f25040b == oVar.f25040b && this.f25041c == oVar.f25041c && this.f25042d == oVar.f25042d;
    }

    public int hashCode() {
        return ((((((527 + this.f25039a) * 31) + this.f25040b) * 31) + this.f25041c) * 31) + this.f25042d;
    }
}
