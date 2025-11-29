package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.b.c */
/* loaded from: classes4.dex */
public abstract class AbstractC7371c extends AbstractC7434c {

    /* renamed from: a */
    int f24483a;

    /* renamed from: b */
    int f24484b;

    /* renamed from: c */
    byte[] f24485c;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 24L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7371c(String str) {
        super(str);
    }

    /* renamed from: c */
    public int m45567c() {
        return this.f24483a;
    }

    /* renamed from: c */
    public void m45566c(int i) {
        this.f24483a = i;
    }

    /* renamed from: i */
    public int m45564i() {
        return this.f24484b;
    }

    /* renamed from: d */
    public void m45565d(int i) {
        this.f24484b = i;
    }

    /* renamed from: j */
    public UUID m45563j() {
        ByteBuffer wrap = ByteBuffer.wrap(this.f24485c);
        wrap.order(ByteOrder.BIG_ENDIAN);
        return new UUID(wrap.getLong(), wrap.getLong());
    }

    /* renamed from: a */
    public void m45568a(UUID uuid) {
        ByteBuffer wrap = ByteBuffer.wrap(new byte[16]);
        wrap.putLong(uuid.getMostSignificantBits());
        wrap.putLong(uuid.getLeastSignificantBits());
        this.f24485c = wrap.array();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24483a = C3928g.m57279c(byteBuffer);
        this.f24484b = C3928g.m57276f(byteBuffer);
        this.f24485c = new byte[16];
        byteBuffer.get(this.f24485c);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57265a(byteBuffer, this.f24483a);
        C3930i.m57254d(byteBuffer, this.f24484b);
        byteBuffer.put(this.f24485c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC7371c cVar = (AbstractC7371c) obj;
        return this.f24483a == cVar.f24483a && this.f24484b == cVar.f24484b && Arrays.equals(this.f24485c, cVar.f24485c);
    }

    public int hashCode() {
        int i = ((this.f24483a * 31) + this.f24484b) * 31;
        byte[] bArr = this.f24485c;
        return i + (bArr != null ? Arrays.hashCode(bArr) : 0);
    }
}
