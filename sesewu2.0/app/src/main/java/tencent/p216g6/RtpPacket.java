package tencent.p216g6;

import tencent.p774y6.C6958m0;

/* renamed from: tencent.g6.m */
/* loaded from: classes.dex */
public final class RtpPacket {

    /* renamed from: h */
    public static final byte[] f9741h = new byte[0];

    /* renamed from: a */
    public final boolean f9742a;

    /* renamed from: b */
    public final byte f9743b;

    /* renamed from: c */
    public final int f9744c;

    /* renamed from: d */
    public final long f9745d;

    /* renamed from: e */
    public final int f9746e;

    /* renamed from: f */
    public final byte[] f9747f;

    /* renamed from: g */
    public final byte[] f9748g;

    /* compiled from: RtpPacket.java */
    /* renamed from: tencent.g6.m$b */
    /* loaded from: classes.dex */
    public static final class C2115b {

        /* renamed from: a */
        public boolean f9749a;

        /* renamed from: b */
        public boolean f9750b;

        /* renamed from: c */
        public byte f9751c;

        /* renamed from: d */
        public int f9752d;

        /* renamed from: e */
        public long f9753e;

        /* renamed from: f */
        public int f9754f;

        /* renamed from: g */
        public byte[] f9755g;

        /* renamed from: h */
        public byte[] f9756h;

        public C2115b() {
            byte[] bArr = RtpPacket.f9741h;
            this.f9755g = bArr;
            this.f9756h = bArr;
        }
    }

    public RtpPacket(C2115b bVar, C2114a aVar) {
        this.f9742a = bVar.f9750b;
        this.f9743b = bVar.f9751c;
        this.f9744c = bVar.f9752d;
        this.f9745d = bVar.f9753e;
        this.f9746e = bVar.f9754f;
        byte[] bArr = bVar.f9755g;
        this.f9747f = bArr;
        int length = bArr.length / 4;
        this.f9748g = bVar.f9756h;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPacket.class != obj.getClass()) {
            return false;
        }
        RtpPacket mVar = (RtpPacket) obj;
        return this.f9743b == mVar.f9743b && this.f9744c == mVar.f9744c && this.f9742a == mVar.f9742a && this.f9745d == mVar.f9745d && this.f9746e == mVar.f9746e;
    }

    public int hashCode() {
        long j = this.f9745d;
        return ((((((((527 + this.f9743b) * 31) + this.f9744c) * 31) + (this.f9742a ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f9746e;
    }

    public String toString() {
        return C6958m0.m615n("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.f9743b), Integer.valueOf(this.f9744c), Long.valueOf(this.f9745d), Integer.valueOf(this.f9746e), Boolean.valueOf(this.f9742a));
    }
}
