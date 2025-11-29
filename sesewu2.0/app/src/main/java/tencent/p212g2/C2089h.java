package tencent.p212g2;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import tencent.p336k2.ArrayPool;
import tencent.p522q2.RecyclableBufferedInputStream;

/* compiled from: ImageHeaderParserUtils.java */
/* renamed from: tencent.g2.h */
/* loaded from: classes.dex */
public class C2089h implements AbstractC2093l {

    /* renamed from: a */
    public final /* synthetic */ ParcelFileDescriptorRewinder f9595a;

    /* renamed from: b */
    public final /* synthetic */ ArrayPool f9596b;

    public C2089h(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool bVar) {
        this.f9595a = parcelFileDescriptorRewinder;
        this.f9596b = bVar;
    }

    @Override // tencent.p212g2.AbstractC2093l
    /* renamed from: a */
    public ImageHeaderParser.ImageType mo8494a(ImageHeaderParser imageHeaderParser) {
        Throwable th;
        RecyclableBufferedInputStream xVar = null;
        try {
            RecyclableBufferedInputStream xVar2 = new RecyclableBufferedInputStream(new FileInputStream(this.f9595a.mo4444a().getFileDescriptor()), this.f9596b);
            try {
                ImageHeaderParser.ImageType c = imageHeaderParser.mo4747c(xVar2);
                try {
                    xVar2.close();
                } catch (IOException unused) {
                }
                this.f9595a.mo4444a();
                return c;
            } catch (Throwable th2) {
                th = th2;
                xVar = xVar2;
                if (xVar != null) {
                    try {
                        xVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f9595a.mo4444a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
