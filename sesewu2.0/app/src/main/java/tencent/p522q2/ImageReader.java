package tencent.p522q2;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import tencent.p212g2.C2089h;
import tencent.p212g2.C2091j;
import tencent.p243h2.InputStreamRewinder;
import tencent.p336k2.ArrayPool;
import tencent.p676v1.C5708a;

/* renamed from: tencent.q2.t */
/* loaded from: classes.dex */
public interface ImageReader {

    /* compiled from: ImageReader.java */
    /* renamed from: tencent.q2.t$a */
    /* loaded from: classes.dex */
    public static final class C4451a implements ImageReader {

        /* renamed from: a */
        public final InputStreamRewinder f17631a;

        /* renamed from: b */
        public final ArrayPool f17632b;

        /* renamed from: c */
        public final List<ImageHeaderParser> f17633c;

        public C4451a(InputStream inputStream, List<ImageHeaderParser> list, ArrayPool bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f17632b = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f17633c = list;
            this.f17631a = new InputStreamRewinder(inputStream, bVar);
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: a */
        public Bitmap mo4744a(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f17631a.mo4444a(), null, options);
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: b */
        public void mo4743b() {
            RecyclableBufferedInputStream xVar = this.f17631a.f10071a;
            synchronized (xVar) {
                xVar.f17643c = xVar.f17641a.length;
            }
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: c */
        public int mo4742c() {
            return C5708a.m2911W(this.f17633c, this.f17631a.mo4444a(), this.f17632b);
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo4741d() {
            return C5708a.m2908Z(this.f17633c, this.f17631a.mo4444a(), this.f17632b);
        }
    }

    /* compiled from: ImageReader.java */
    /* renamed from: tencent.q2.t$b */
    /* loaded from: classes.dex */
    public static final class C4452b implements ImageReader {

        /* renamed from: a */
        public final ArrayPool f17634a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f17635b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f17636c;

        public C4452b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ArrayPool bVar) {
            Objects.requireNonNull(bVar, "Argument must not be null");
            this.f17634a = bVar;
            Objects.requireNonNull(list, "Argument must not be null");
            this.f17635b = list;
            this.f17636c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: a */
        public Bitmap mo4744a(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f17636c.mo4444a().getFileDescriptor(), null, options);
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: b */
        public void mo4743b() {
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: c */
        public int mo4742c() {
            return C5708a.m2910X(this.f17635b, new C2091j(this.f17636c, this.f17634a));
        }

        @Override // tencent.p522q2.ImageReader
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo4741d() {
            return C5708a.m2906a0(this.f17635b, new C2089h(this.f17636c, this.f17634a));
        }
    }

    /* renamed from: a */
    Bitmap mo4744a(BitmapFactory.Options options);

    /* renamed from: b */
    void mo4743b();

    /* renamed from: c */
    int mo4742c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo4741d();
}
