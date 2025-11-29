package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3602f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3589k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3627b;
import com.bumptech.glide.p300t.C4029j;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.d.t */
/* loaded from: classes.dex */
public interface AbstractC3878t {

    /* renamed from: com.bumptech.glide.load.q.d.t$a */
    /* loaded from: classes.dex */
    public static final class C3879a implements AbstractC3878t {

        /* renamed from: a */
        private final C3589k f14785a;

        /* renamed from: b */
        private final AbstractC3627b f14786b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f14787c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3879a(InputStream inputStream, List<ImageHeaderParser> list, AbstractC3627b abstractC3627b) {
            this.f14786b = (AbstractC3627b) C4029j.m13872d(abstractC3627b);
            this.f14787c = (List) C4029j.m13872d(list);
            this.f14785a = new C3589k(inputStream, abstractC3627b);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: a */
        public int mo14353a() {
            return C3602f.m14852b(this.f14787c, this.f14785a.mo14333a(), this.f14786b);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: b */
        public Bitmap mo14352b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f14785a.mo14333a(), null, options);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: c */
        public void mo14351c() {
            this.f14785a.m14883c();
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14350d() {
            return C3602f.m14849e(this.f14787c, this.f14785a.mo14333a(), this.f14786b);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.t$b */
    /* loaded from: classes.dex */
    public static final class C3880b implements AbstractC3878t {

        /* renamed from: a */
        private final AbstractC3627b f14788a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f14789b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f14790c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3880b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, AbstractC3627b abstractC3627b) {
            this.f14788a = (AbstractC3627b) C4029j.m13872d(abstractC3627b);
            this.f14789b = (List) C4029j.m13872d(list);
            this.f14790c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: a */
        public int mo14353a() {
            return C3602f.m14853a(this.f14789b, this.f14790c, this.f14788a);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: b */
        public Bitmap mo14352b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f14790c.mo14333a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: c */
        public void mo14351c() {
        }

        @Override // com.bumptech.glide.load.p285q.p286d.AbstractC3878t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo14350d() {
            return C3602f.m14850d(this.f14789b, this.f14790c, this.f14788a);
        }
    }

    /* renamed from: a */
    int mo14353a();

    /* renamed from: b */
    Bitmap mo14352b(BitmapFactory.Options options);

    /* renamed from: c */
    void mo14351c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo14350d();
}
