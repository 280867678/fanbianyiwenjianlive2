package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3529f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3516k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3554b;
import com.bumptech.glide.p295t.C3956j;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.d.t */
/* loaded from: classes.dex */
public interface AbstractC3805t {

    /* renamed from: com.bumptech.glide.load.q.d.t$a */
    /* loaded from: classes.dex */
    public static final class C3806a implements AbstractC3805t {

        /* renamed from: a */
        private final C3516k f14612a;

        /* renamed from: b */
        private final AbstractC3554b f14613b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f14614c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3806a(InputStream inputStream, List<ImageHeaderParser> list, AbstractC3554b abstractC3554b) {
            this.f14613b = (AbstractC3554b) C3956j.m12961d(abstractC3554b);
            this.f14614c = (List) C3956j.m12961d(list);
            this.f14612a = new C3516k(inputStream, abstractC3554b);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: a */
        public int mo13442a() {
            return C3529f.m13941b(this.f14614c, this.f14612a.mo13422a(), this.f14613b);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: b */
        public Bitmap mo13441b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f14612a.mo13422a(), null, options);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: c */
        public void mo13440c() {
            this.f14612a.m13972c();
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo13439d() {
            return C3529f.m13938e(this.f14614c, this.f14612a.mo13422a(), this.f14613b);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.t$b */
    /* loaded from: classes.dex */
    public static final class C3807b implements AbstractC3805t {

        /* renamed from: a */
        private final AbstractC3554b f14615a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f14616b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f14617c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3807b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, AbstractC3554b abstractC3554b) {
            this.f14615a = (AbstractC3554b) C3956j.m12961d(abstractC3554b);
            this.f14616b = (List) C3956j.m12961d(list);
            this.f14617c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: a */
        public int mo13442a() {
            return C3529f.m13942a(this.f14616b, this.f14617c, this.f14615a);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: b */
        public Bitmap mo13441b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f14617c.mo13422a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: c */
        public void mo13440c() {
        }

        @Override // com.bumptech.glide.load.p280q.p281d.AbstractC3805t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo13439d() {
            return C3529f.m13939d(this.f14616b, this.f14617c, this.f14615a);
        }
    }

    /* renamed from: a */
    int mo13442a();

    /* renamed from: b */
    Bitmap mo13441b(BitmapFactory.Options options);

    /* renamed from: c */
    void mo13440c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo13439d();
}
