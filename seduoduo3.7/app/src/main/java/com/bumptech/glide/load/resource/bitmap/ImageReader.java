package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ImageHeaderParserUtils;
import com.bumptech.glide.load.data.InputStreamRewinder;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* loaded from: classes.dex */
public interface ImageReader {

    /* loaded from: classes.dex */
    public static final class InputStreamImageReader implements ImageReader {

        /* renamed from: a */
        public final InputStreamRewinder f12005a;

        /* renamed from: b */
        public final ArrayPool f12006b;

        /* renamed from: c */
        public final List<ImageHeaderParser> f12007c;

        public InputStreamImageReader(InputStream inputStream, List<ImageHeaderParser> list, ArrayPool arrayPool) {
            Preconditions.m32081a(arrayPool);
            this.f12006b = arrayPool;
            Preconditions.m32081a(list);
            this.f12007c = list;
            this.f12005a = new InputStreamRewinder(inputStream, arrayPool);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo32510a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f12005a.mo32455a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo32509b() throws IOException {
            return ImageHeaderParserUtils.m33032a(this.f12007c, this.f12005a.mo32455a(), this.f12006b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public ImageHeaderParser.ImageType mo32508c() throws IOException {
            return ImageHeaderParserUtils.m33029b(this.f12007c, this.f12005a.mo32455a(), this.f12006b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public void mo32511a() {
            this.f12005a.m33000c();
        }
    }

    /* loaded from: classes.dex */
    public static final class ParcelFileDescriptorImageReader implements ImageReader {

        /* renamed from: a */
        public final ArrayPool f12008a;

        /* renamed from: b */
        public final List<ImageHeaderParser> f12009b;

        /* renamed from: c */
        public final ParcelFileDescriptorRewinder f12010c;

        public ParcelFileDescriptorImageReader(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, ArrayPool arrayPool) {
            Preconditions.m32081a(arrayPool);
            this.f12008a = arrayPool;
            Preconditions.m32081a(list);
            this.f12009b = list;
            this.f12010c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        @Nullable
        /* renamed from: a */
        public Bitmap mo32510a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f12010c.mo32455a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: a */
        public void mo32511a() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: b */
        public int mo32509b() throws IOException {
            return ImageHeaderParserUtils.m33033a(this.f12009b, this.f12010c, this.f12008a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.ImageReader
        /* renamed from: c */
        public ImageHeaderParser.ImageType mo32508c() throws IOException {
            return ImageHeaderParserUtils.m33030b(this.f12009b, this.f12010c, this.f12008a);
        }
    }

    @Nullable
    /* renamed from: a */
    Bitmap mo32510a(BitmapFactory.Options options) throws IOException;

    /* renamed from: a */
    void mo32511a();

    /* renamed from: b */
    int mo32509b() throws IOException;

    /* renamed from: c */
    ImageHeaderParser.ImageType mo32508c() throws IOException;
}
