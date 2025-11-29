package com.bumptech.glide.load.p283p;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.f */
/* loaded from: classes.dex */
public class C3758f<Data> implements AbstractC3780n<File, Data> {

    /* renamed from: a */
    private final AbstractC3763d<Data> f14606a;

    /* renamed from: com.bumptech.glide.load.p.f$a */
    /* loaded from: classes.dex */
    public static class C3759a<Data> implements AbstractC3782o<File, Data> {

        /* renamed from: a */
        private final AbstractC3763d<Data> f14607a;

        public C3759a(AbstractC3763d<Data> abstractC3763d) {
            this.f14607a = abstractC3763d;
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public final AbstractC3780n<File, Data> mo8349b(C3788r c3788r) {
            return new C3758f(this.f14607a);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.f$b */
    /* loaded from: classes.dex */
    public static class C3760b extends C3759a<ParcelFileDescriptor> {

        /* renamed from: com.bumptech.glide.load.p.f$b$a */
        /* loaded from: classes.dex */
        class C3761a implements AbstractC3763d<ParcelFileDescriptor> {
            C3761a() {
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo14532a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: d */
            public void mo14531b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: e */
            public ParcelFileDescriptor mo14530c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public C3760b() {
            super(new C3761a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.f$c */
    /* loaded from: classes.dex */
    public static final class C3762c<Data> implements AbstractC3576d<Data> {

        /* renamed from: a */
        private final File f14608a;

        /* renamed from: b */
        private final AbstractC3763d<Data> f14609b;

        /* renamed from: c */
        private Data f14610c;

        C3762c(File file, AbstractC3763d<Data> abstractC3763d) {
            this.f14608a = file;
            this.f14609b = abstractC3763d;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<Data> mo8356a() {
            return this.f14609b.mo14532a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
            Data data = this.f14610c;
            if (data != null) {
                try {
                    this.f14609b.mo14531b(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super Data> abstractC3577a) {
            try {
                Data mo14530c = this.f14609b.mo14530c(this.f14608a);
                this.f14610c = mo14530c;
                abstractC3577a.mo14502d(mo14530c);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                abstractC3577a.mo14503c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC3763d<Data> {
        /* renamed from: a */
        Class<Data> mo14532a();

        /* renamed from: b */
        void mo14531b(Data data);

        /* renamed from: c */
        Data mo14530c(File file);
    }

    /* renamed from: com.bumptech.glide.load.p.f$e */
    /* loaded from: classes.dex */
    public static class C3764e extends C3759a<InputStream> {

        /* renamed from: com.bumptech.glide.load.p.f$e$a */
        /* loaded from: classes.dex */
        class C3765a implements AbstractC3763d<InputStream> {
            C3765a() {
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: a */
            public Class<InputStream> mo14532a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: d */
            public void mo14531b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p283p.C3758f.AbstractC3763d
            /* renamed from: e */
            public InputStream mo14530c(File file) {
                return new FileInputStream(file);
            }
        }

        public C3764e() {
            super(new C3765a());
        }
    }

    public C3758f(AbstractC3763d<Data> abstractC3763d) {
        this.f14606a = abstractC3763d;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(File file, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(file), new C3762c(file, this.f14606a));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(File file) {
        return true;
    }
}
