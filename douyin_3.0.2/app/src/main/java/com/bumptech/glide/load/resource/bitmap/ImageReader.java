package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.p139a.ArrayPool;
import com.bumptech.glide.load.p135a.InputStreamRewinder;
import com.bumptech.glide.load.p135a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.util.C1995k;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: classes.dex */
interface ImageReader {
    @Nullable
    /* renamed from: a */
    Bitmap mo24626a(BitmapFactory.Options options) throws IOException;

    /* renamed from: a */
    ImageHeaderParser.ImageType mo24627a() throws IOException;

    /* renamed from: b */
    int mo24625b() throws IOException;

    /* renamed from: c */
    void mo24624c();

    /* compiled from: ImageReader.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$a */
    /* loaded from: classes.dex */
    public static final class C1945a implements ImageReader {

        /* renamed from: a */
        private final InputStreamRewinder f12241a;

        /* renamed from: b */
        private final ArrayPool f12242b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f12243c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1945a(InputStream inputStream, List<ImageHeaderParser> list, ArrayPool bVar) {
            this.f12242b = (ArrayPool) C1995k.m24189a(bVar);
            this.f12243c = (List) C1995k.m24189a(list);
            this.f12241a = new InputStreamRewinder(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo24626a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f12241a.mo24785a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo24627a() throws IOException {
            return ImageHeaderParserUtils.m25271a(this.f12243c, this.f12241a.mo24785a(), this.f12242b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo24625b() throws IOException {
            return ImageHeaderParserUtils.m25268b(this.f12243c, this.f12241a.mo24785a(), this.f12242b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public void mo24624c() {
            this.f12241a.m25290d();
        }
    }

    /* compiled from: ImageReader.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$b */
    /* loaded from: classes.dex */
    public static final class C1946b implements ImageReader {

        /* renamed from: a */
        private final ArrayPool f12244a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f12245b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f12246c;

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public void mo24624c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C1946b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ArrayPool bVar) {
            this.f12244a = (ArrayPool) C1995k.m24189a(bVar);
            this.f12245b = (List) C1995k.m24189a(list);
            this.f12246c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo24626a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f12246c.mo24785a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo24627a() throws IOException {
            return ImageHeaderParserUtils.m25274a(this.f12245b, this.f12246c, this.f12244a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo24625b() throws IOException {
            return ImageHeaderParserUtils.m25269b(this.f12245b, this.f12246c, this.f12244a);
        }
    }
}
