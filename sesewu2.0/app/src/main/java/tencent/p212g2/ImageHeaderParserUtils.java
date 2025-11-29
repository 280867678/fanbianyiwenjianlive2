package tencent.p212g2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;

/* renamed from: tencent.g2.f */
/* loaded from: classes.dex */
public class ImageHeaderParserUtils implements AbstractC2093l {

    /* renamed from: a */
    public final /* synthetic */ InputStream f9593a;

    public ImageHeaderParserUtils(InputStream inputStream) {
        this.f9593a = inputStream;
    }

    @Override // tencent.p212g2.AbstractC2093l
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo8494a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.mo4747c(this.f9593a);
        } finally {
            this.f9593a.reset();
        }
    }
}
