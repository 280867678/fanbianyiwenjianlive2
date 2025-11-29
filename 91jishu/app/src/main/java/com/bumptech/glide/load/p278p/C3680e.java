package com.bumptech.glide.load.p278p;

import android.util.Base64;
import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.load.p.e */
/* loaded from: classes.dex */
public final class C3680e<Model, Data> implements AbstractC3707n<Model, Data> {

    /* renamed from: a */
    private final AbstractC3681a<Data> f14427a;

    /* renamed from: com.bumptech.glide.load.p.e$a */
    /* loaded from: classes.dex */
    public interface AbstractC3681a<Data> {
        /* renamed from: a */
        Class<Data> mo13630a();

        /* renamed from: b */
        void mo13629b(Data data);

        /* renamed from: c */
        Data mo13628c(String str);
    }

    /* renamed from: com.bumptech.glide.load.p.e$b */
    /* loaded from: classes.dex */
    private static final class C3682b<Data> implements AbstractC3503d<Data> {

        /* renamed from: a */
        private final String f14428a;

        /* renamed from: b */
        private final AbstractC3681a<Data> f14429b;

        /* renamed from: c */
        private Data f14430c;

        C3682b(String str, AbstractC3681a<Data> abstractC3681a) {
            this.f14428a = str;
            this.f14429b = abstractC3681a;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<Data> mo7547a() {
            return this.f14429b.mo13630a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
            try {
                this.f14429b.mo13629b(this.f14430c);
            } catch (IOException unused) {
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, Data] */
        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super Data> abstractC3504a) {
            try {
                Data mo13628c = this.f14429b.mo13628c(this.f14428a);
                this.f14430c = mo13628c;
                abstractC3504a.mo13591d(mo13628c);
            } catch (IllegalArgumentException e) {
                abstractC3504a.mo13592c(e);
            }
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.e$c */
    /* loaded from: classes.dex */
    public static final class C3683c<Model> implements AbstractC3709o<Model, InputStream> {

        /* renamed from: a */
        private final AbstractC3681a<InputStream> f14431a = new C3684a();

        /* renamed from: com.bumptech.glide.load.p.e$c$a */
        /* loaded from: classes.dex */
        class C3684a implements AbstractC3681a<InputStream> {
            C3684a() {
            }

            @Override // com.bumptech.glide.load.p278p.C3680e.AbstractC3681a
            /* renamed from: a */
            public Class<InputStream> mo13630a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p278p.C3680e.AbstractC3681a
            /* renamed from: d */
            public void mo13629b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p278p.C3680e.AbstractC3681a
            /* renamed from: e */
            public InputStream mo13628c(String str) {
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

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<Model, InputStream> mo7540b(C3715r c3715r) {
            return new C3680e(this.f14431a);
        }
    }

    public C3680e(AbstractC3681a<Data> abstractC3681a) {
        this.f14427a = abstractC3681a;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: a */
    public boolean mo7544a(Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: b */
    public AbstractC3707n.C3708a<Data> mo7543b(Model model, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(model), new C3682b(model.toString(), this.f14427a));
    }
}
