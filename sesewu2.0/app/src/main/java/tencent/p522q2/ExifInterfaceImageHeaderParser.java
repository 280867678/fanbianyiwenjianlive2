package tencent.p522q2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import java.nio.ByteBuffer;
import tencent.p336k2.ArrayPool;
import tencent.p706w0.ExifInterface;

/* renamed from: tencent.q2.q */
/* loaded from: classes.dex */
public final class ExifInterfaceImageHeaderParser implements ImageHeaderParser {
    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo4749a(ByteBuffer byteBuffer) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: b */
    public int mo4748b(InputStream inputStream, ArrayPool bVar) {
        ExifInterface aVar = new ExifInterface(inputStream);
        ExifInterface.C6036c e = aVar.m1974e("Orientation");
        int i = 1;
        if (e != null) {
            try {
                i = e.m1945f(aVar.f23139g);
            } catch (NumberFormatException unused) {
            }
        }
        if (i == 0) {
            return -1;
        }
        return i;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    /* renamed from: c */
    public ImageHeaderParser.ImageType mo4747c(InputStream inputStream) {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
