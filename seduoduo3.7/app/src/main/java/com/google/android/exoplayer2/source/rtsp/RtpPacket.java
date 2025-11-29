package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class RtpPacket {

    /* renamed from: a */
    public static final byte[] f17685a = new byte[0];

    /* renamed from: b */
    public final byte f17686b;

    /* renamed from: c */
    public final boolean f17687c;

    /* renamed from: d */
    public final boolean f17688d;

    /* renamed from: e */
    public final byte f17689e;

    /* renamed from: f */
    public final boolean f17690f;

    /* renamed from: g */
    public final byte f17691g;

    /* renamed from: h */
    public final int f17692h;

    /* renamed from: i */
    public final long f17693i;

    /* renamed from: j */
    public final int f17694j;

    /* renamed from: k */
    public final byte[] f17695k;

    /* renamed from: l */
    public final byte[] f17696l;

    /* loaded from: classes.dex */
    public static final class Builder {

        /* renamed from: a */
        public boolean f17697a;

        /* renamed from: b */
        public boolean f17698b;

        /* renamed from: c */
        public byte f17699c;

        /* renamed from: d */
        public int f17700d;

        /* renamed from: e */
        public long f17701e;

        /* renamed from: f */
        public int f17702f;

        /* renamed from: g */
        public byte[] f17703g = RtpPacket.f17685a;

        /* renamed from: h */
        public byte[] f17704h = RtpPacket.f17685a;

        /* renamed from: a */
        public Builder m27304a(boolean z) {
            this.f17698b = z;
            return this;
        }

        /* renamed from: b */
        public Builder m27300b(boolean z) {
            this.f17697a = z;
            return this;
        }

        /* renamed from: a */
        public Builder m27308a(byte b) {
            this.f17699c = b;
            return this;
        }

        /* renamed from: b */
        public Builder m27302b(int i) {
            this.f17702f = i;
            return this;
        }

        /* renamed from: a */
        public Builder m27307a(int i) {
            Assertions.m25714a(i >= 0 && i <= 65535);
            this.f17700d = i & 65535;
            return this;
        }

        /* renamed from: b */
        public Builder m27299b(byte[] bArr) {
            Assertions.m25717a(bArr);
            this.f17704h = bArr;
            return this;
        }

        /* renamed from: a */
        public Builder m27306a(long j) {
            this.f17701e = j;
            return this;
        }

        /* renamed from: a */
        public Builder m27303a(byte[] bArr) {
            Assertions.m25717a(bArr);
            this.f17703g = bArr;
            return this;
        }

        /* renamed from: a */
        public RtpPacket m27309a() {
            return new RtpPacket(this);
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPacket.class != obj.getClass()) {
            return false;
        }
        RtpPacket rtpPacket = (RtpPacket) obj;
        return this.f17691g == rtpPacket.f17691g && this.f17692h == rtpPacket.f17692h && this.f17690f == rtpPacket.f17690f && this.f17693i == rtpPacket.f17693i && this.f17694j == rtpPacket.f17694j;
    }

    public int hashCode() {
        long j = this.f17693i;
        return ((((((((527 + this.f17691g) * 31) + this.f17692h) * 31) + (this.f17690f ? 1 : 0)) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f17694j;
    }

    public String toString() {
        return Util.m25329a("RtpPacket(payloadType=%d, seq=%d, timestamp=%d, ssrc=%x, marker=%b)", Byte.valueOf(this.f17691g), Integer.valueOf(this.f17692h), Long.valueOf(this.f17693i), Integer.valueOf(this.f17694j), Boolean.valueOf(this.f17690f));
    }

    public RtpPacket(Builder builder) {
        this.f17686b = (byte) 2;
        this.f17687c = builder.f17697a;
        this.f17688d = false;
        this.f17690f = builder.f17698b;
        this.f17691g = builder.f17699c;
        this.f17692h = builder.f17700d;
        this.f17693i = builder.f17701e;
        this.f17694j = builder.f17702f;
        this.f17695k = builder.f17703g;
        this.f17689e = (byte) (this.f17695k.length / 4);
        this.f17696l = builder.f17704h;
    }

    @Nullable
    /* renamed from: a */
    public static RtpPacket m27310a(ParsableByteArray parsableByteArray) {
        byte[] bArr;
        if (parsableByteArray.m25516a() < 12) {
            return null;
        }
        int w = parsableByteArray.m25481w();
        byte b = (byte) (w >> 6);
        boolean z = true;
        boolean z2 = ((w >> 5) & 1) == 1;
        byte b2 = (byte) (w & 15);
        if (b != 2) {
            return null;
        }
        int w2 = parsableByteArray.m25481w();
        if (((w2 >> 7) & 1) != 1) {
            z = false;
        }
        byte b3 = (byte) (w2 & 127);
        int C = parsableByteArray.m25518C();
        long y = parsableByteArray.m25479y();
        int j = parsableByteArray.m25494j();
        if (b2 > 0) {
            bArr = new byte[b2 * 4];
            for (int i = 0; i < b2; i++) {
                parsableByteArray.m25509a(bArr, i * 4, 4);
            }
        } else {
            bArr = f17685a;
        }
        byte[] bArr2 = new byte[parsableByteArray.m25516a()];
        parsableByteArray.m25509a(bArr2, 0, parsableByteArray.m25516a());
        return new Builder().m27300b(z2).m27304a(z).m27308a(b3).m27307a(C).m27306a(y).m27302b(j).m27303a(bArr).m27299b(bArr2).m27309a();
    }
}
