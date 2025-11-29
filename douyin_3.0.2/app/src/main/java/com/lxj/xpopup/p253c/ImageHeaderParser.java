package com.lxj.xpopup.p253c;

import androidx.core.p023d.p024a.SupportMenu;
import androidx.core.view.MotionEventCompat;
import com.lxj.xpopup.enums.ImageType;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.lxj.xpopup.c.a */
/* loaded from: classes2.dex */
public class ImageHeaderParser {

    /* renamed from: a */
    static final int f25610a = 65496;

    /* renamed from: b */
    private static final int f25611b = 4671814;

    /* renamed from: c */
    private static final int f25612c = -1991225785;

    /* renamed from: d */
    private static final int f25613d = 1380533830;

    /* renamed from: e */
    private static final int f25614e = 1464156752;

    /* renamed from: f */
    private static final int f25615f = 1448097792;

    /* renamed from: g */
    private static final int f25616g = -256;

    /* renamed from: h */
    private static final int f25617h = 255;

    /* renamed from: i */
    private static final int f25618i = 88;

    /* renamed from: j */
    private static final int f25619j = 76;

    /* renamed from: k */
    private static final int f25620k = 16;

    /* renamed from: l */
    private static final int f25621l = 8;

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.lxj.xpopup.c.a$a */
    /* loaded from: classes2.dex */
    private interface AbstractC4513a {
        /* renamed from: a */
        int mo10715a() throws IOException;

        /* renamed from: a */
        int mo10711a(byte[] bArr, int i) throws IOException;

        /* renamed from: a */
        long mo10713a(long j) throws IOException;

        /* renamed from: b */
        short mo10710b() throws IOException;

        /* renamed from: c */
        int mo10708c() throws IOException;
    }

    /* renamed from: a */
    static ImageType m10721a(InputStream inputStream) throws IOException {
        C4514b bVar = new C4514b(inputStream);
        int a = bVar.mo10715a();
        if (a == f25610a) {
            return ImageType.JPEG;
        }
        int a2 = ((a << 16) & SupportMenu.f3362f) | (bVar.mo10715a() & 65535);
        if (a2 == f25612c) {
            bVar.mo10713a(21L);
            return bVar.mo10708c() >= 3 ? ImageType.PNG_A : ImageType.PNG;
        } else if ((a2 >> 8) == f25611b) {
            return ImageType.GIF;
        } else {
            if (a2 != f25613d) {
                return ImageType.UNKNOWN;
            }
            bVar.mo10713a(4L);
            if ((((bVar.mo10715a() << 16) & SupportMenu.f3362f) | (bVar.mo10715a() & 65535)) != f25614e) {
                return ImageType.UNKNOWN;
            }
            int a3 = ((bVar.mo10715a() << 16) & SupportMenu.f3362f) | (bVar.mo10715a() & 65535);
            if ((a3 & (-256)) != f25615f) {
                return ImageType.UNKNOWN;
            }
            int i = a3 & 255;
            if (i == 88) {
                bVar.mo10713a(4L);
                return (bVar.mo10708c() & 16) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else if (i == 76) {
                bVar.mo10713a(4L);
                return (bVar.mo10708c() & 8) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else {
                inputStream.close();
                return ImageType.WEBP;
            }
        }
    }

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.lxj.xpopup.c.a$b */
    /* loaded from: classes2.dex */
    private static final class C4514b implements AbstractC4513a {

        /* renamed from: a */
        private final InputStream f25622a;

        C4514b(InputStream inputStream) {
            this.f25622a = inputStream;
        }

        @Override // com.lxj.xpopup.p253c.ImageHeaderParser.AbstractC4513a
        /* renamed from: a */
        public int mo10715a() throws IOException {
            return ((this.f25622a.read() << 8) & MotionEventCompat.f4142f) | (this.f25622a.read() & 255);
        }

        @Override // com.lxj.xpopup.p253c.ImageHeaderParser.AbstractC4513a
        /* renamed from: b */
        public short mo10710b() throws IOException {
            return (short) (this.f25622a.read() & 255);
        }

        @Override // com.lxj.xpopup.p253c.ImageHeaderParser.AbstractC4513a
        /* renamed from: a */
        public long mo10713a(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f25622a.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (this.f25622a.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }

        @Override // com.lxj.xpopup.p253c.ImageHeaderParser.AbstractC4513a
        /* renamed from: a */
        public int mo10711a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f25622a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }

        @Override // com.lxj.xpopup.p253c.ImageHeaderParser.AbstractC4513a
        /* renamed from: c */
        public int mo10708c() throws IOException {
            return this.f25622a.read();
        }
    }
}
