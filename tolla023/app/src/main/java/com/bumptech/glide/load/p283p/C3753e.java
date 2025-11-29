package com.bumptech.glide.load.p283p;

import android.util.Base64;
import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.e */
/* loaded from: classes.dex */
public final class C3753e<Model, Data> implements AbstractC3780n<Model, Data> {

    /* renamed from: a */
    private final AbstractC3754a<Data> f14600a;

    /* renamed from: com.bumptech.glide.load.p.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3754a<Data> {
        /* renamed from: a */
        Class<Data> mo14541a();

        /* renamed from: b */
        void mo14540b(Data data);

        /* renamed from: c */
        Data mo14539c(String str);
    }

    /* renamed from: com.bumptech.glide.load.p.e$b */
    /* loaded from: classes.dex */
    private static final class C3755b<Data> implements AbstractC3576d<Data> {

        /* renamed from: a */
        private final String f14601a;

        /* renamed from: b */
        private final AbstractC3754a<Data> f14602b;

        /* renamed from: c */
        private Data f14603c;

        C3755b(String str, AbstractC3754a<Data> abstractC3754a) {
            this.f14601a = str;
            this.f14602b = abstractC3754a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<Data> mo8356a() {
            return this.f14602b.mo14541a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
            try {
                this.f14602b.mo14540b(this.f14603c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super Data> abstractC3577a) {
            try {
                Data mo14539c = this.f14602b.mo14539c(this.f14601a);
                this.f14603c = mo14539c;
                abstractC3577a.mo14502d(mo14539c);
            } catch (IllegalArgumentException e) {
                abstractC3577a.mo14503c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.e$c */
    /* loaded from: classes.dex */
    public static final class C3756c<Model> implements AbstractC3782o<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC3754a<InputStream> f14604a = new C3757a();

        /* renamed from: com.bumptech.glide.load.p.e$c$a */
        /* loaded from: classes.dex */
        class C3757a implements AbstractC3754a<InputStream> {
            C3757a() {
            }

            @Override // com.bumptech.glide.load.p283p.C3753e.AbstractC3754a
            /* renamed from: a */
            public Class<InputStream> mo14541a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p283p.C3753e.AbstractC3754a
            /* renamed from: d */
            public void mo14540b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p283p.C3753e.AbstractC3754a
            /* renamed from: e */
            public InputStream mo14539c(String str) {
                if (str.startsWith("data:image")) {
                    int indexOf = str.indexOf(44);
                    if (indexOf == -1) {
                        throw new IllegalArgumentException("Missing comma in data URL.");
                    }
                    if (!str.substring(0, indexOf).endsWith(";base64")) {
                        throw new IllegalArgumentException("Not a base64 image data URL.");
                    }
                    return new ByteArrayInputStream(Base64.decode(str.substring(indexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a valid image data URL.");
            }
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<Model, InputStream> mo8349b(C3788r c3788r) {
            return new C3753e(this.f14604a);
        }
    }

    public C3753e(AbstractC3754a<Data> abstractC3754a) {
        this.f14600a = abstractC3754a;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: a */
    public boolean mo8353a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: b */
    public AbstractC3780n.C3781a<Data> mo8352b(Model model, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(model), new C3755b(model.toString(), this.f14600a));
    }
}
