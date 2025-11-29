package tencent.p212g2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.nio.ByteBuffer;

/* compiled from: ImageHeaderParserUtils.java */
/* renamed from: tencent.g2.g */
/* loaded from: classes.dex */
public class C2088g implements AbstractC2093l {

    /* renamed from: a */
    public final /* synthetic */ ByteBuffer f9594a;

    public C2088g(ByteBuffer byteBuffer) {
        this.f9594a = byteBuffer;
    }

    @Override // tencent.p212g2.AbstractC2093l
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo8494a(ImageHeaderParser imageHeaderParser) {
        return imageHeaderParser.mo4749a(this.f9594a);
    }
}
