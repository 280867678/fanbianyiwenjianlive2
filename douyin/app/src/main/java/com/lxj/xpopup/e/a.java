package com.lxj.xpopup.e;

import androidx.core.view.p;
import com.lxj.xpopup.enums.ImageType;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ImageHeaderParser.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final int f8085a = 4671814;

    /* renamed from: b  reason: collision with root package name */
    private static final int f8086b = -1991225785;

    /* renamed from: c  reason: collision with root package name */
    static final int f8087c = 65496;

    /* renamed from: d  reason: collision with root package name */
    private static final int f8088d = 1380533830;
    private static final int e = 1464156752;
    private static final int f = 1448097792;
    private static final int g = -256;
    private static final int h = 255;
    private static final int i = 88;
    private static final int j = 76;
    private static final int k = 16;
    private static final int l = 8;

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: com.lxj.xpopup.e.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    private interface AbstractC0273a {
        int a() throws IOException;

        int a(byte[] bArr, int i) throws IOException;

        short b() throws IOException;

        int c() throws IOException;

        long skip(long j) throws IOException;
    }

    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes2.dex */
    private static final class b implements AbstractC0273a {

        /* renamed from: a  reason: collision with root package name */
        private final InputStream f8089a;

        b(InputStream inputStream) {
            this.f8089a = inputStream;
        }

        @Override // com.lxj.xpopup.e.a.AbstractC0273a
        public int a() throws IOException {
            return ((this.f8089a.read() << 8) & p.f) | (this.f8089a.read() & 255);
        }

        @Override // com.lxj.xpopup.e.a.AbstractC0273a
        public short b() throws IOException {
            return (short) (this.f8089a.read() & 255);
        }

        @Override // com.lxj.xpopup.e.a.AbstractC0273a
        public int c() throws IOException {
            return this.f8089a.read();
        }

        @Override // com.lxj.xpopup.e.a.AbstractC0273a
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f8089a.skip(j2);
                if (skip <= 0) {
                    if (this.f8089a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }

        @Override // com.lxj.xpopup.e.a.AbstractC0273a
        public int a(byte[] bArr, int i) throws IOException {
            int i2 = i;
            while (i2 > 0) {
                int read = this.f8089a.read(bArr, i - i2, i2);
                if (read == -1) {
                    break;
                }
                i2 -= read;
            }
            return i - i2;
        }
    }

    static ImageType a(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
        int a2 = bVar.a();
        if (a2 == f8087c) {
            return ImageType.JPEG;
        }
        int a3 = ((a2 << 16) & androidx.core.d.b.a.f878c) | (bVar.a() & 65535);
        if (a3 == f8086b) {
            bVar.skip(21L);
            return bVar.c() >= 3 ? ImageType.PNG_A : ImageType.PNG;
        } else if ((a3 >> 8) == f8085a) {
            return ImageType.GIF;
        } else {
            if (a3 != f8088d) {
                return ImageType.UNKNOWN;
            }
            bVar.skip(4L);
            if ((((bVar.a() << 16) & androidx.core.d.b.a.f878c) | (bVar.a() & 65535)) != e) {
                return ImageType.UNKNOWN;
            }
            int a4 = ((bVar.a() << 16) & androidx.core.d.b.a.f878c) | (bVar.a() & 65535);
            if ((a4 & (-256)) != f) {
                return ImageType.UNKNOWN;
            }
            int i2 = a4 & 255;
            if (i2 == 88) {
                bVar.skip(4L);
                return (bVar.c() & 16) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else if (i2 == 76) {
                bVar.skip(4L);
                return (bVar.c() & 8) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else {
                inputStream.close();
                return ImageType.WEBP;
            }
        }
    }
}
