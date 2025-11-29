package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.j.k;
import com.bumptech.glide.load.j.m;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/* compiled from: ImageReader.java */
/* loaded from: classes.dex */
interface v {

    /* compiled from: ImageReader.java */
    /* loaded from: classes.dex */
    public static final class a implements v {

        /* renamed from: a  reason: collision with root package name */
        private final k f4134a;

        /* renamed from: b  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.z.b f4135b;

        /* renamed from: c  reason: collision with root package name */
        private final List<ImageHeaderParser> f4136c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(InputStream inputStream, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.b bVar) {
            this.f4135b = (com.bumptech.glide.load.engine.z.b) com.bumptech.glide.util.k.a(bVar);
            this.f4136c = (List) com.bumptech.glide.util.k.a(list);
            this.f4134a = new k(inputStream, bVar);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeStream(this.f4134a.a(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public void b() {
            this.f4134a.c();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public ImageHeaderParser.ImageType c() throws IOException {
            return com.bumptech.glide.load.b.b(this.f4136c, this.f4134a.a(), this.f4135b);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public int a() throws IOException {
            return com.bumptech.glide.load.b.a(this.f4136c, this.f4134a.a(), this.f4135b);
        }
    }

    int a() throws IOException;

    @Nullable
    Bitmap a(BitmapFactory.Options options) throws IOException;

    void b();

    ImageHeaderParser.ImageType c() throws IOException;

    /* compiled from: ImageReader.java */
    @RequiresApi(21)
    /* loaded from: classes.dex */
    public static final class b implements v {

        /* renamed from: a  reason: collision with root package name */
        private final com.bumptech.glide.load.engine.z.b f4137a;

        /* renamed from: b  reason: collision with root package name */
        private final List<ImageHeaderParser> f4138b;

        /* renamed from: c  reason: collision with root package name */
        private final m f4139c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, com.bumptech.glide.load.engine.z.b bVar) {
            this.f4137a = (com.bumptech.glide.load.engine.z.b) com.bumptech.glide.util.k.a(bVar);
            this.f4138b = (List) com.bumptech.glide.util.k.a(list);
            this.f4139c = new m(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        @Nullable
        public Bitmap a(BitmapFactory.Options options) throws IOException {
            return BitmapFactory.decodeFileDescriptor(this.f4139c.a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public void b() {
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public ImageHeaderParser.ImageType c() throws IOException {
            return com.bumptech.glide.load.b.b(this.f4138b, this.f4139c, this.f4137a);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.v
        public int a() throws IOException {
            return com.bumptech.glide.load.b.a(this.f4138b, this.f4139c, this.f4137a);
        }
    }
}
