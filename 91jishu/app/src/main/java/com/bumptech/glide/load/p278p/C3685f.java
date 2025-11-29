package com.bumptech.glide.load.p278p;

import com.bumptech.glide.EnumC3448h;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.EnumC3495a;
import com.bumptech.glide.load.data.AbstractC3503d;
import com.bumptech.glide.load.p278p.AbstractC3707n;
import com.bumptech.glide.p294s.C3941d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.b */
/* loaded from: classes.dex */
public class C3669b<Data> implements AbstractC3707n<byte[], Data> {

    /* renamed from: a */
    private final AbstractC3672b<Data> f14421a;

    /* renamed from: com.bumptech.glide.load.p.b$a */
    /* loaded from: classes.dex */
    public static class C3670a implements AbstractC3709o<byte[], ByteBuffer> {

        /* renamed from: com.bumptech.glide.load.p.b$a$a */
        /* loaded from: classes.dex */
        class C3671a implements AbstractC3672b<ByteBuffer> {
            C3671a() {
            }

            @Override // com.bumptech.glide.load.p278p.C3669b.AbstractC3672b
            /* renamed from: a */
            public Class<ByteBuffer> mo13636a() {
                return ByteBuffer.class;
            }

            @Override // com.bumptech.glide.load.p278p.C3669b.AbstractC3672b
            /* renamed from: c */
            public ByteBuffer mo13635b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<byte[], ByteBuffer> mo7540b(C3715r c3715r) {
            return new C3669b(new C3671a());
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3672b<Data> {
        /* renamed from: a */
        Class<Data> mo13636a();

        /* renamed from: b */
        Data mo13635b(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.b$c */
    /* loaded from: classes.dex */
    public static class C3673c<Data> implements AbstractC3503d<Data> {

        /* renamed from: a */
        private final byte[] f14423a;

        /* renamed from: b */
        private final AbstractC3672b<Data> f14424b;

        C3673c(byte[] bArr, AbstractC3672b<Data> abstractC3672b) {
            this.f14423a = bArr;
            this.f14424b = abstractC3672b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: a */
        public Class<Data> mo7547a() {
            return this.f14424b.mo13636a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: b */
        public void mo7546b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        /* renamed from: e */
        public void mo7545e(EnumC3448h enumC3448h, AbstractC3503d.AbstractC3504a<? super Data> abstractC3504a) {
            abstractC3504a.mo13591d((Data) this.f14424b.mo13635b(this.f14423a));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3503d
        public EnumC3495a getDataSource() {
            return EnumC3495a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$d */
    /* loaded from: classes.dex */
    public static class C3674d implements AbstractC3709o<byte[], InputStream> {

        /* renamed from: com.bumptech.glide.load.p.b$d$a */
        /* loaded from: classes.dex */
        class C3675a implements AbstractC3672b<InputStream> {
            C3675a() {
            }

            @Override // com.bumptech.glide.load.p278p.C3669b.AbstractC3672b
            /* renamed from: a */
            public Class<InputStream> mo13636a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p278p.C3669b.AbstractC3672b
            /* renamed from: c */
            public InputStream mo13635b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p278p.AbstractC3709o
        /* renamed from: b */
        public AbstractC3707n<byte[], InputStream> mo7540b(C3715r c3715r) {
            return new C3669b(new C3675a());
        }
    }

    public C3669b(AbstractC3672b<Data> abstractC3672b) {
        this.f14421a = abstractC3672b;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(byte[] bArr, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(bArr), new C3673c(bArr, this.f14421a));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(byte[] bArr) {
        return true;
    }
}o13619c(File file);
    }

    /* renamed from: com.bumptech.glide.load.p.f$e */
    /* loaded from: classes.dex */
    public static class C3691e extends C3686a<InputStream> {

        /* renamed from: com.bumptech.glide.load.p.f$e$a */
        /* loaded from: classes.dex */
        class C3692a implements AbstractC3690d<InputStream> {
            C3692a() {
            }

            @Override // com.bumptech.glide.load.p278p.C3685f.AbstractC3690d
            /* renamed from: a */
            public Class<InputStream> mo13621a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p278p.C3685f.AbstractC3690d
            /* renamed from: d */
            public void mo13620b(InputStream inputStream) {
                inputStream.close();
            }

            @Override // com.bumptech.glide.load.p278p.C3685f.AbstractC3690d
            /* renamed from: e */
            public InputStream mo13619c(File file) {
                return new FileInputStream(file);
            }
        }

        public C3691e() {
            super(new C3692a());
        }
    }

    public C3685f(AbstractC3690d<Data> abstractC3690d) {
        this.f14433a = abstractC3690d;
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: c */
    public AbstractC3707n.C3708a<Data> mo7543b(File file, int i, int i2, C3542j c3542j) {
        return new AbstractC3707n.C3708a<>(new C3941d(file), new C3689c(file, this.f14433a));
    }

    @Override // com.bumptech.glide.load.p278p.AbstractC3707n
    /* renamed from: d */
    public boolean mo7544a(File file) {
        return true;
    }
}
