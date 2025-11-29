package tencent.p212g2;

import com.bumptech.glide.load.ImageHeaderParser;
import java.io.InputStream;
import tencent.p336k2.ArrayPool;

/* compiled from: ImageHeaderParserUtils.java */
/* renamed from: tencent.g2.i */
/* loaded from: classes.dex */
public class C2090i implements AbstractC2092k {

    /* renamed from: a */
    public final /* synthetic */ InputStream f9597a;

    /* renamed from: b */
    public final /* synthetic */ ArrayPool f9598b;

    public C2090i(InputStream inputStream, ArrayPool bVar) {
        this.f9597a = inputStream;
        this.f9598b = bVar;
    }

    @Override // tencent.p212g2.AbstractC2092k
    /* renamed from: a */
    public int mo8495a(ImageHeaderParser imageHeaderParser) {
        try {
            return imageHeaderParser.mo4748b(this.f9597a, this.f9598b);
        } finally {
            this.f9597a.reset();
        }
    }
}
