package com.bumptech.glide.load.p279p;

import android.util.Base64;
import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.e */
/* loaded from: classes.dex */
public final class C3662e<Model, Data> implements AbstractC3689n<Model, Data> {

    /* renamed from: a */
    private final AbstractC3663a<Data> f14421a;

    /* renamed from: com.bumptech.glide.load.p.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3663a<Data> {
        /* renamed from: a */
        Class<Data> mo13270a();

        /* renamed from: b */
        void mo13271b(Data data);

        /* renamed from: c */
        Data mo13272c(String str);
    }

    /* renamed from: com.bumptech.glide.load.p.e$b */
    /* loaded from: classes.dex */
    private static final class C3664b<Data> implements AbstractC3485d<Data> {

        /* renamed from: a */
        private final String f14422a;

        /* renamed from: b */
        private final AbstractC3663a<Data> f14423b;

        /* renamed from: c */
        private Data f14424c;

        C3664b(String str, AbstractC3663a<Data> abstractC3663a) {
            this.f14422a = str;
            this.f14423b = abstractC3663a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<Data> mo12949a() {
            return this.f14423b.mo13270a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
            try {
                this.f14423b.mo13271b(this.f14424c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super Data> abstractC3486a) {
            try {
                Data mo13272c = this.f14423b.mo13272c(this.f14422a);
                this.f14424c = mo13272c;
                abstractC3486a.mo12966d(mo13272c);
            } catch (IllegalArgumentException e) {
                abstractC3486a.mo12965c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.e$c */
    /* loaded from: classes.dex */
    public static final class C3665c<Model> implements AbstractC3691o<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC3663a<InputStream> f14425a = new C3666a();

        /* renamed from: com.bumptech.glide.load.p.e$c$a */
        /* loaded from: classes.dex */
        class C3666a implements AbstractC3663a<InputStream> {
            C3666a() {
            }

            @Override // com.bumptech.glide.load.p279p.C3662e.AbstractC3663a
            /* renamed from: a */
            public Class<InputStream> mo13270a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p279p.C3662e.AbstractC3663a
            /* renamed from: d */
            public void mo13271b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p279p.C3662e.AbstractC3663a
            /* renamed from: e */
            public InputStream mo13272c(String str) {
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

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<Model, InputStream> mo13260b(C3697r c3697r) {
            return new C3662e(this.f14425a);
        }
    }

    public C3662e(AbstractC3663a<Data> abstractC3663a) {
        this.f14421a = abstractC3663a;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: a */
    public boolean mo13255a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: b */
    public AbstractC3689n.C3690a<Data> mo13256b(Model model, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(model), new C3664b(model.toString(), this.f14421a));
    }
}
