package tencent.p212g2;

import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.FileInputStream;
import java.io.IOException;
import tencent.p336k2.ArrayPool;
import tencent.p522q2.RecyclableBufferedInputStream;

/* compiled from: ImageHeaderParserUtils.java */
/* renamed from: tencent.g2.j */
/* loaded from: classes.dex */
public class C2091j implements AbstractC2092k {

    /* renamed from: a */
    public final /* synthetic */ ParcelFileDescriptorRewinder f9599a;

    /* renamed from: b */
    public final /* synthetic */ ArrayPool f9600b;

    public C2091j(ParcelFileDescriptorRewinder parcelFileDescriptorRewinder, ArrayPool bVar) {
        this.f9599a = parcelFileDescriptorRewinder;
        this.f9600b = bVar;
    }

    @Override // tencent.p212g2.AbstractC2092k
    /* renamed from: a */
    public int mo8495a(ImageHeaderParser imageHeaderParser) {
        Throwable th;
        RecyclableBufferedInputStream xVar = null;
        try {
            RecyclableBufferedInputStream xVar2 = new RecyclableBufferedInputStream(new FileInputStream(this.f9599a.mo4444a().getFileDescriptor()), this.f9600b);
            try {
                int b = imageHeaderParser.mo4748b(xVar2, this.f9600b);
                try {
                    xVar2.close();
                } catch (IOException unused) {
                }
                this.f9599a.mo4444a();
                return b;
            } catch (Throwable th2) {
                th = th2;
                xVar = xVar2;
                if (xVar != null) {
                    try {
                        xVar.close();
                    } catch (IOException unused2) {
                    }
                }
                this.f9599a.mo4444a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
