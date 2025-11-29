package e.q.c.f;

import com.lxj.xpopup.enums.ImageType;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: ImageHeaderParser.java */
/* loaded from: classes.dex */
public class a {

    /* compiled from: ImageHeaderParser.java */
    /* renamed from: e.q.c.f.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0116a {
        int getByte() throws IOException;

        int getUInt16() throws IOException;

        long skip(long j) throws IOException;
    }

    /* compiled from: ImageHeaderParser.java */
    /* loaded from: classes.dex */
    public static final class b implements AbstractC0116a {

        /* renamed from: a  reason: collision with root package name */
        public final InputStream f11595a;

        public b(InputStream inputStream) {
            this.f11595a = inputStream;
        }

        @Override // e.q.c.f.a.AbstractC0116a
        public int getByte() throws IOException {
            return this.f11595a.read();
        }

        @Override // e.q.c.f.a.AbstractC0116a
        public int getUInt16() throws IOException {
            return ((this.f11595a.read() << 8) & 65280) | (this.f11595a.read() & 255);
        }

        @Override // e.q.c.f.a.AbstractC0116a
        public long skip(long j) throws IOException {
            if (j < 0) {
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                long skip = this.f11595a.skip(j2);
                if (skip <= 0) {
                    if (this.f11595a.read() == -1) {
                        break;
                    }
                    skip = 1;
                }
                j2 -= skip;
            }
            return j - j2;
        }
    }

    public static ImageType a(InputStream inputStream) throws IOException {
        b bVar = new b(inputStream);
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
            int i2 = uInt163 & 255;
            if (i2 == 88) {
                bVar.skip(4L);
                return (bVar.getByte() & 16) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else if (i2 == 76) {
                bVar.skip(4L);
                return (bVar.getByte() & 8) != 0 ? ImageType.WEBP_A : ImageType.WEBP;
            } else {
                inputStream.close();
                return ImageType.WEBP;
            }
        }
    }
}
