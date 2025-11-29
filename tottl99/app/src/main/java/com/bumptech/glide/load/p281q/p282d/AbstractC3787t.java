package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.C3511f;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.data.C3498k;
import com.bumptech.glide.load.data.ParcelFileDescriptorRewinder;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import com.bumptech.glide.p296t.C3938j;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.bumptech.glide.load.q.d.t */
/* loaded from: classes.dex */
public interface AbstractC3787t {

    /* renamed from: com.bumptech.glide.load.q.d.t$a */
    /* loaded from: classes.dex */
    public static final class C3788a implements AbstractC3787t {

        /* renamed from: a */
        private final C3498k f14606a;

        /* renamed from: b */
        private final AbstractC3536b f14607b;

        /* renamed from: c */
        private final List<ImageHeaderParser> f14608c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3788a(InputStream inputStream, List<ImageHeaderParser> list, AbstractC3536b abstractC3536b) {
            this.f14607b = (AbstractC3536b) C3938j.m17439d(abstractC3536b);
            this.f14608c = (List) C3938j.m17439d(list);
            this.f14606a = new C3498k(inputStream, abstractC3536b);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: a */
        public int mo13394a() {
            return C3511f.m16008b(this.f14608c, this.f14606a.mo12942a(), this.f14607b);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: b */
        public Bitmap mo13395b(BitmapFactory.Options options) {
            return BitmapFactory.decodeStream(this.f14606a.mo12942a(), null, options);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: c */
        public void mo13396c() {
            this.f14606a.mo12980c();
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo13397d() {
            return C3511f.m16011e(this.f14608c, this.f14606a.mo12942a(), this.f14607b);
        }
    }

    /* renamed from: com.bumptech.glide.load.q.d.t$b */
    /* loaded from: classes.dex */
    public static final class C3789b implements AbstractC3787t {

        /* renamed from: a */
        private final AbstractC3536b f14609a;

        /* renamed from: b */
        private final List<ImageHeaderParser> f14610b;

        /* renamed from: c */
        private final ParcelFileDescriptorRewinder f14611c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C3789b(ParcelFileDescriptor parcelFileDescriptor, List<ImageHeaderParser> list, AbstractC3536b abstractC3536b) {
            this.f14609a = (AbstractC3536b) C3938j.m17439d(abstractC3536b);
            this.f14610b = (List) C3938j.m17439d(list);
            this.f14611c = new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: a */
        public int mo13394a() {
            return C3511f.m16007a(this.f14610b, this.f14611c, this.f14609a);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: b */
        public Bitmap mo13395b(BitmapFactory.Options options) {
            return BitmapFactory.decodeFileDescriptor(this.f14611c.mo12942a().getFileDescriptor(), null, options);
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: c */
        public void mo13396c() {
        }

        @Override // com.bumptech.glide.load.p281q.p282d.AbstractC3787t
        /* renamed from: d */
        public ImageHeaderParser.ImageType mo13397d() {
            return C3511f.m16010d(this.f14610b, this.f14611c, this.f14609a);
        }
    }

    /* renamed from: a */
    int mo13394a();

    /* renamed from: b */
    Bitmap mo13395b(BitmapFactory.Options options);

    /* renamed from: c */
    void mo13396c();

    /* renamed from: d */
    ImageHeaderParser.ImageType mo13397d();
}
