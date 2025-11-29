package com.bumptech.glide.load.p279p;

import com.bumptech.glide.EnumC3430h;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.EnumC3477a;
import com.bumptech.glide.load.data.AbstractC3485d;
import com.bumptech.glide.load.p279p.AbstractC3689n;
import com.bumptech.glide.p295s.C3923d;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* renamed from: com.bumptech.glide.load.p.b */
/* loaded from: classes.dex */
public class C3651b<Data> implements AbstractC3689n<byte[], Data> {

    /* renamed from: a */
    private final AbstractC3654b<Data> f14415a;

    /* renamed from: com.bumptech.glide.load.p.b$a */
    /* loaded from: classes.dex */
    public static class C3652a implements AbstractC3691o<byte[], ByteBuffer> {

        /* renamed from: com.bumptech.glide.load.p.b$a$a */
        /* loaded from: classes.dex */
        class C3653a implements AbstractC3654b<ByteBuffer> {
            C3653a() {
            }

            @Override // com.bumptech.glide.load.p279p.C3651b.AbstractC3654b
            /* renamed from: a */
            public Class<ByteBuffer> mo13263a() {
                return ByteBuffer.class;
            }

            @Override // com.bumptech.glide.load.p279p.C3651b.AbstractC3654b
            /* renamed from: c */
            public ByteBuffer mo13264b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<byte[], ByteBuffer> mo13260b(C3697r c3697r) {
            return new C3651b(new C3653a());
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3654b<Data> {
        /* renamed from: a */
        Class<Data> mo13263a();

        /* renamed from: b */
        Data mo13264b(byte[] bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.bumptech.glide.load.p.b$c */
    /* loaded from: classes.dex */
    public static class C3655c<Data> implements AbstractC3485d<Data> {

        /* renamed from: a */
        private final byte[] f14417a;

        /* renamed from: b */
        private final AbstractC3654b<Data> f14418b;

        C3655c(byte[] bArr, AbstractC3654b<Data> abstractC3654b) {
            this.f14417a = bArr;
            this.f14418b = abstractC3654b;
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: a */
        public Class<Data> mo12949a() {
            return this.f14418b.mo13263a();
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: b */
        public void mo12954b() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        /* renamed from: e */
        public void mo12958e(EnumC3430h enumC3430h, AbstractC3485d.AbstractC3486a<? super Data> abstractC3486a) {
            abstractC3486a.mo12966d((Data) this.f14418b.mo13264b(this.f14417a));
        }

        @Override // com.bumptech.glide.load.data.AbstractC3485d
        public EnumC3477a getDataSource() {
            return EnumC3477a.LOCAL;
        }
    }

    /* renamed from: com.bumptech.glide.load.p.b$d */
    /* loaded from: classes.dex */
    public static class C3656d implements AbstractC3691o<byte[], InputStream> {

        /* renamed from: com.bumptech.glide.load.p.b$d$a */
        /* loaded from: classes.dex */
        class C3657a implements AbstractC3654b<InputStream> {
            C3657a() {
            }

            @Override // com.bumptech.glide.load.p279p.C3651b.AbstractC3654b
            /* renamed from: a */
            public Class<InputStream> mo13263a() {
                return InputStream.class;
            }

            @Override // com.bumptech.glide.load.p279p.C3651b.AbstractC3654b
            /* renamed from: c */
            public InputStream mo13264b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // com.bumptech.glide.load.p279p.AbstractC3691o
        /* renamed from: b */
        public AbstractC3689n<byte[], InputStream> mo13260b(C3697r c3697r) {
            return new C3651b(new C3657a());
        }
    }

    public C3651b(AbstractC3654b<Data> abstractC3654b) {
        this.f14415a = abstractC3654b;
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: c */
    public AbstractC3689n.C3690a<Data> mo13256b(byte[] bArr, int i, int i2, C3524j c3524j) {
        return new AbstractC3689n.C3690a<>(new C3923d(bArr), new C3655c(bArr, this.f14415a));
    }

    @Override // com.bumptech.glide.load.p279p.AbstractC3689n
    /* renamed from: d */
    public boolean mo13255a(byte[] bArr) {
        return true;
    }
}
