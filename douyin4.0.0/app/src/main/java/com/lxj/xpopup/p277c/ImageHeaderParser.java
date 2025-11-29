package com.lxj.xpopup.p277c;

import androidx.core.p026d.p027a.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.lxj.xpopup.enums.ImageType;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.lxj.xpopup.c.a */
/* loaded from: classes2.dex */
public class ImageHeaderParser {

    /* renamed from: a */
    static final int f27794a = 65496;

    /* renamed from: b */
    private static final int f27795b = 4671814;

    /* renamed from: c */
    private static final int f27796c = -1991225785;

    /* renamed from: d */
    private static final int f27797d = 1380533830;

    /* renamed from: e */
    private static final int f27798e = 1464156752;

    /* renamed from: f */
    private static final int f27799f = 1448097792;

    /* renamed from: g */
    private static final int f27800g = -256;

    /* renamed from: h */
    private static final int f27801h = 255;

    /* renamed from: i */
    private static final int f27802i = 88;

    /* renamed from: j */
    private static final int f27803j = 76;

    /* renamed from: k */
    private static final int f27804k = 16;

    /* renamed from: l */
    private static final int f27805l = 8;

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.lxj.xpopup.c.a$a */
    /* loaded from: classes2.dex */
    private interface AbstractC4902a {
        /* renamed from: a */
        int mo13117a() throws IOException;

        /* renamed from: a */
        int mo13113a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo13115a(long j) throws IOException;

        /* renamed from: b */
        short mo13112b() throws IOException;

        /* renamed from: c */
        int mo13110c() throws IOException;
    }

    /* renamed from: a */
    static ImageType m13123a(InputStream inputStream) throws IOException {
        C4903b bVar = new C4903b(inputStream);
        int a = bVar.mo13117a();
        if (a == f27794a) {
            return ImageType.JPEG;
        }
        int a2 = ((a << 16) & SupportMenu.f4723f) | (bVar.mo13117a() & 65535);
        if (a2 == f27796c) {
            bVar.mo13115a(21L);
            return bVar.mo13110c() >= 3 ? ImageType.PNG_A : ImageType.PNG;
        } else if ((a2 >> 8) == f27795b) {
            return ImageType.GIF;
        } else {
            if (a2 != f27797d) {
                return ImageType.UNKNOWN;
            }
            bVar.mo13115a(4L);
            if ((((bVar.mo13117a() << 16) & SupportMenu.f4723f) | (bVar.mo13117a() & 65535)) != f27798e) {
                return ImageType.UNKNOWN;
            }
            int a3 = ((bVar.mo13117a() << 16) & SupportMenu.f4723f) | (bVar.mo13117a() & 65535);
            if ((a3 & (-256)) != f27799f) {
                return ImageType.UNKNOWN;
            }
            int i = a3 & 255;
            if (i == 88) {
                bVar.mo13115a(4L);
                return (bVar.mo13110c() & 16) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else if (i == 76) {
                bVar.mo13115a(4L);
                return (bVar.mo13110c() & 8) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else {
                inputStream.close();
                return ImageType.WEBP;
            }
        }
    }

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.lxj.xpopup.c.a$b */
    /* loaded from: classes2.dex */
    private static final class C4903b implements AbstractC4902a {

        /* renamed from: a */
        private final InputStream f27806a;

        C4903b(InputStream inputStream) {
            this.f27806a = inputStream;
        }

        @Override // com.lxj.xpopup.p277c.ImageHeaderParser.AbstractC4902a
        /* renamed from: a */
        public int mo13117a() throws IOException {
            return ((this.f27806a.read() << 8) & MotionEventCompat.f5570f) | (this.f27806a.read() & 255);
        }

        @Override // com.lxj.xpopup.p277c.ImageHeaderParser.AbstractC4902a
        /* renamed from: b */
        public short mo13112b() throws IOException {
            return (short) (this.f27806a.read() & 255);
        }

        @Override // com.lxj.xpopup.p277c.ImageHeaderParser.AbstractC4902a
        /* renamed from: a */
        public long mo13115a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f27806a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f27806a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }

        @Override // com.lxj.xpopup.p277c.ImageHeaderParser.AbstractC4902a
        /* renamed from: a */
        public int mo13113a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f27806a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.lxj.xpopup.p277c.ImageHeaderParser.AbstractC4902a
        /* renamed from: c */
        public int mo13110c() throws IOException {
            return this.f27806a.read();
        }
    }
}
