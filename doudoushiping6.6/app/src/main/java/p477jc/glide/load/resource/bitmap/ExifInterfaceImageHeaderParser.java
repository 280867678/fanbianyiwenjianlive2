package p477jc.glide.load.resource.bitmap;

import android.media.ExifInterface;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0213ak;
import android.support.p014f.C0460a;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p477jc.glide.load.ImageHeaderParser;
import p477jc.glide.load.engine.bitmap_recycle.ArrayPool;
import p477jc.glide.util.ByteBufferUtil;

@AbstractC0213ak(m72229a = 27)
/* renamed from: jc.glide.load.resource.bitmap.ExifInterfaceImageHeaderParser */
/* loaded from: classes.dex */
public final class ExifInterfaceImageHeaderParser implements ImageHeaderParser {
    @Override // p477jc.glide.load.ImageHeaderParser
    @AbstractC0208af
    public ImageHeaderParser.ImageType getType(@AbstractC0208af InputStream inputStream) throws IOException {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // p477jc.glide.load.ImageHeaderParser
    @AbstractC0208af
    public ImageHeaderParser.ImageType getType(@AbstractC0208af ByteBuffer byteBuffer) throws IOException {
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    @Override // p477jc.glide.load.ImageHeaderParser
    public int getOrientation(@AbstractC0208af InputStream inputStream, @AbstractC0208af ArrayPool arrayPool) throws IOException {
        int attributeInt = new ExifInterface(inputStream).getAttributeInt(C0460a.f1921f, 1);
        if (attributeInt == 0) {
            return -1;
        }
        return attributeInt;
    }

    @Override // p477jc.glide.load.ImageHeaderParser
    public int getOrientation(@AbstractC0208af ByteBuffer byteBuffer, @AbstractC0208af ArrayPool arrayPool) throws IOException {
        return getOrientation(ByteBufferUtil.toStream(byteBuffer), arrayPool);
    }
}
