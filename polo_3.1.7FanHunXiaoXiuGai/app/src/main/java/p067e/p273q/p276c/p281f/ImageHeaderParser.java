package p067e.p273q.p276c.p281f;

import com.lxj.xpopup.enums.ImageType;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: e.q.c.f.a */
/* loaded from: classes.dex */
public class ImageHeaderParser {

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: e.q.c.f.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC4755a {
        int getByte() throws IOException;

        int getUInt16() throws IOException;

        long skip(long j) throws IOException;
    }

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: e.q.c.f.a$b */
    /* loaded from: classes.dex */
    public static final class C4756b implements AbstractC4755a {

        /* renamed from: a */
        public final InputStream f17343a;

        public C4756b(InputStream inputStream) {
            this.f17343a = inputStream;
        }

        @Override // p067e.p273q.p276c.p281f.ImageHeaderParser.AbstractC4755a
        public int getByte() throws IOException {
            return this.f17343a.read();
        }

        @Override // p067e.p273q.p276c.p281f.ImageHeaderParser.AbstractC4755a
        public int getUInt16() throws IOException {
            return ((this.f17343a.read() << 8) & 65280) | (this.f17343a.read() & 255);
        }

        @Override // p067e.p273q.p276c.p281f.ImageHeaderParser.AbstractC4755a
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f17343a.skip(j2);
                if (skip <= 0) {
                    if (this.f17343a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    /* renamed from: a */
    public static ImageType m4789a(InputStream inputStream) throws IOException {
        C4756b bVar = new C4756b(inputStream);
        int uInt16 = bVar.getUInt16();
        if (uInt16 == 65496) {
            return ImageType.JPEG;
        }
        int uInt162 = ((uInt16 << 16) & (-65536)) | (bVar.getUInt16() & 65535);
        if (uInt162 == -1991225785) {
            bVar.skip(21L);
            return bVar.getByte() >= 3 ? ImageType.PNG_A : ImageType.PNG;
        } else if ((uInt162 >> 8) == 4671814) {
            return ImageType.GIF;
        } else {
            if (uInt162 != 1380533830) {
                return ImageType.UNKNOWN;
            }
            bVar.skip(4L);
            if ((((bVar.getUInt16() << 16) & (-65536)) | (bVar.getUInt16() & 65535)) != 1464156752) {
                return ImageType.UNKNOWN;
            }
            int uInt163 = ((bVar.getUInt16() << 16) & (-65536)) | (bVar.getUInt16() & 65535);
            if ((uInt163 & (-256)) != 1448097792) {
                return ImageType.UNKNOWN;
            }
            int i = uInt163 & 255;
            if (i == 88) {
                bVar.skip(4L);
                return (bVar.getByte() & 16) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else if (i == 76) {
                bVar.skip(4L);
                return (bVar.getByte() & 8) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else {
                inputStream.close();
                return ImageType.WEBP;
            }
        }
    }
}
