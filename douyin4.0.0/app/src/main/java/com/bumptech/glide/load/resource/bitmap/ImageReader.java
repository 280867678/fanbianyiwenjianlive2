package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.engine.p146a.ArrayPool;
import com.bumptech.glide.load.p142a.InputStreamRewinder;
import com.bumptech.glide.load.p142a.ParcelFileDescriptorRewinder;
import com.bumptech.glide.util.C2280k;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* renamed from: com.bumptech.glide.load.resource.bitmap.v */
/* loaded from: classes.dex */
interface ImageReader {
    @Nullable
    /* renamed from: a */
    Bitmap mo27759a(BitmapFactory.Options options) throws IOException;

    /* renamed from: a */
    ImageHeaderParser.ImageType mo27760a() throws IOException;

    /* renamed from: b */
    int mo27758b() throws IOException;

    /* renamed from: c */
    void mo27757c();

    /* compiled from: ImageReader.java */
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$a */
    /* loaded from: classes.dex */
    public static final class C2230a implements ImageReader {

        /* renamed from: a */
        private final InputStreamRewinder f13985a;

        /* renamed from: b */
        private final ArrayPool f13986b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f13987c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2230a(InputStream inputStream, List<ImageHeaderParser> list, ArrayPool bVar) {
            this.f13986b = (ArrayPool) C2280k.m27322a(bVar);
            this.f13987c = (List) C2280k.m27322a(list);
            this.f13985a = new InputStreamRewinder(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo27759a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f13985a.mo27918a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo27760a() throws IOException {
            return ImageHeaderParserUtils.m28404a(this.f13987c, this.f13985a.mo27918a(), this.f13986b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo27758b() throws IOException {
            return ImageHeaderParserUtils.m28401b(this.f13987c, this.f13985a.mo27918a(), this.f13986b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public void mo27757c() {
            this.f13985a.m28423d();
        }
    }

    /* compiled from: ImageReader.java */
    @RequiresApi(21)
    /* renamed from: com.bumptech.glide.load.resource.bitmap.v$b */
    /* loaded from: classes.dex */
    public static final class C2231b implements ImageReader {

        /* renamed from: a */
        private final ArrayPool f13988a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f13989b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f13990c;

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public void mo27757c() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C2231b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ArrayPool bVar) {
            this.f13988a = (ArrayPool) C2280k.m27322a(bVar);
            this.f13989b = (List) C2280k.m27322a(list);
            this.f13990c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo27759a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f13990c.mo27918a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public ImageHeaderParser.ImageType mo27760a() throws IOException {
            return ImageHeaderParserUtils.m28407a(this.f13989b, this.f13990c, this.f13988a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo27758b() throws IOException {
            return ImageHeaderParserUtils.m28402b(this.f13989b, this.f13990c, this.f13988a);
        }
    }
}
