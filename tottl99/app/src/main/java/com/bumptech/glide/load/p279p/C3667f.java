package com.bumptech.glide.load.p279p;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.f */
/* loaded from: classes.dex */
public class C3667f<Data> implements AbstractC3689n<File, Data> {

    /* renamed from: a */
    private final AbstractC3672d<Data> f14427a;

    /* renamed from: com.bumptech.glide.load.p.f$a */
    /* loaded from: classes.dex */
    public static class C3668a<Data> implements AbstractC3691o<File, Data> {

        /* renamed from: a */
        private final AbstractC3672d<Data> f14428a;

        public C3668a(AbstractC3672d<Data> abstractC3672d) {
            this.f14428a = abstractC3672d;
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public final AbstractC3689n<File, Data> mo13260b(C3697r c3697r) {
            return new C3667f(this.f14428a);
        }
    }

    /* renamed from: com.bumptech.glide.load.p.f$b */
    /* loaded from: classes.dex */
    public static class C3669b extends C3668a<ParcelFileDescriptor> {

        /* renamed from: com.bumptech.glide.load.p.f$b$a */
        /* loaded from: classes.dex */
        class C3670a implements AbstractC3672d<ParcelFileDescriptor> {
            C3670a() {
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: a */
            public Class<ParcelFileDescriptor> mo13277a() {
                return ParcelFileDescriptor.class;
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: d */
            public void mo13278b(ParcelFileDescriptor parcelFileDescriptor) {
                parcelFileDescriptor.close();
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: e */
            public ParcelFileDescriptor mo13279c(File file) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public C3669b() {
            super(new C3670a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.f$c */
    /* loaded from: classes.dex */
    public static final class C3671c<Data> implements AbstractC3485d<Data> {

        /* renamed from: a */
        private final File f14429a;

        /* renamed from: b */
        private final AbstractC3672d<Data> f14430b;

        /* renamed from: c */
        private Data f14431c;

        C3671c(File file, AbstractC3672d<Data> abstractC3672d) {
            this.f14429a = file;
            this.f14430b = abstractC3672d;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<Data> mo12949a() {
            return this.f14430b.mo13277a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
            Data data = this.f14431c;
            if (data != null) {
                try {
                    this.f14430b.mo13278b(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super Data> abstractC3486a) {
            try {
                Data mo13279c = this.f14430b.mo13279c(this.f14429a);
                this.f14431c = mo13279c;
                abstractC3486a.mo12966d(mo13279c);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                abstractC3486a.mo12965c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC3672d<Data> {
        /* renamed from: a */
        Class<Data> mo13277a();

        /* renamed from: b */
        void mo13278b(Data data);

        /* renamed from: c */
        Data mo13279c(File file);
    }

    /* renamed from: com.bumptech.glide.load.p.f$e */
    /* loaded from: classes.dex */
    public static class C3673e extends C3668a<InputStream> {

        /* renamed from: com.bumptech.glide.load.p.f$e$a */
        /* loaded from: classes.dex */
        class C3674a implements AbstractC3672d<InputStream> {
            C3674a() {
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: a */
            public Class<InputStream> mo13277a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: d */
            public void mo13278b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p279p.C3667f.AbstractC3672d
            /* renamed from: e */
            public InputStream mo13279c(File file) {
                return new FileInputStream(file);
            }
        }

        public C3673e() {
            super(new C3674a());
        }
    }

    public C3667f(AbstractC3672d<Data> abstractC3672d) {
        this.f14427a = abstractC3672d;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(File file, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(file), new C3671c(file, this.f14427a));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(File file) {
        return true;
    }
}
