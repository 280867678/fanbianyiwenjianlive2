package com.bumptech.glide.load.p283p;

import com.bumptech.glide.EnumC3521h;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.EnumC3568a;
import com.bumptech.glide.load.data.AbstractC3576d;
import com.bumptech.glide.load.p283p.AbstractC3780n;
import com.bumptech.glide.p299s.C4014d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.b */
/* loaded from: classes.dex */
public class C3742b<Data> implements AbstractC3780n<byte[], Data> {

    /* renamed from: a */
    private final AbstractC3745b<Data> f14594a;

    /* renamed from: com.bumptech.glide.load.p.b$a */
    /* loaded from: classes.dex */
    public static class C3743a implements AbstractC3782o<byte[], ByteBuffer> {

        /* renamed from: com.bumptech.glide.load.p.b$a$a */
        /* loaded from: classes.dex */
        class C3744a implements AbstractC3745b<ByteBuffer> {
            C3744a() {
            }

            @Override // com.bumptech.glide.load.p283p.C3742b.AbstractC3745b
            /* renamed from: a */
            public Class<ByteBuffer> mo14547a() {
                return ByteBuffer.class;
            }

            @Override // com.bumptech.glide.load.p283p.C3742b.AbstractC3745b
            /* renamed from: c */
            public ByteBuffer mo14546b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<byte[], ByteBuffer> mo8349b(C3788r c3788r) {
            return new C3742b(new C3744a());
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3745b<Data> {
        /* renamed from: a */
        Class<Data> mo14547a();

        /* renamed from: b */
        Data mo14546b(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.b$c */
    /* loaded from: classes.dex */
    public static class C3746c<Data> implements AbstractC3576d<Data> {

        /* renamed from: a */
        private final byte[] f14596a;

        /* renamed from: b */
        private final AbstractC3745b<Data> f14597b;

        C3746c(byte[] bArr, AbstractC3745b<Data> abstractC3745b) {
            this.f14596a = bArr;
            this.f14597b = abstractC3745b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: a */
        public Class<Data> mo8356a() {
            return this.f14597b.mo14547a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: b */
        public void mo8355b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        /* renamed from: e */
        public void mo8354e(EnumC3521h enumC3521h, AbstractC3576d.AbstractC3577a<? super Data> abstractC3577a) {
            abstractC3577a.mo14502d((Data) this.f14597b.mo14546b(this.f14596a));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3576d
        public EnumC3568a getDataSource() {
            return EnumC3568a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$d */
    /* loaded from: classes.dex */
    public static class C3747d implements AbstractC3782o<byte[], InputStream> {

        /* renamed from: com.bumptech.glide.load.p.b$d$a */
        /* loaded from: classes.dex */
        class C3748a implements AbstractC3745b<InputStream> {
            C3748a() {
            }

            @Override // com.bumptech.glide.load.p283p.C3742b.AbstractC3745b
            /* renamed from: a */
            public Class<InputStream> mo14547a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p283p.C3742b.AbstractC3745b
            /* renamed from: c */
            public InputStream mo14546b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p283p.AbstractC3782o
        /* renamed from: b */
        public AbstractC3780n<byte[], InputStream> mo8349b(C3788r c3788r) {
            return new C3742b(new C3748a());
        }
    }

    public C3742b(AbstractC3745b<Data> abstractC3745b) {
        this.f14594a = abstractC3745b;
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: c */
    public AbstractC3780n.C3781a<Data> mo8352b(byte[] bArr, int i, int i2, C3615j c3615j) {
        return new AbstractC3780n.C3781a<>(new C4014d(bArr), new C3746c(bArr, this.f14594a));
    }

    @Override // com.bumptech.glide.load.p283p.AbstractC3780n
    /* renamed from: d */
    public boolean mo8353a(byte[] bArr) {
        return true;
    }
}
