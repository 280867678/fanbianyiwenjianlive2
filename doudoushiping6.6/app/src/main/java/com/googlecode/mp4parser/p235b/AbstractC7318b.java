package com.googlecode.mp4parser.p235b;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p137d.p142b.p143a.C4342a;
import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.b */
/* loaded from: classes4.dex */
public abstract class AbstractC7318b extends AbstractC7434c {

    /* renamed from: a */
    protected int f24396a = -1;

    /* renamed from: b */
    protected int f24397b = -1;

    /* renamed from: c */
    protected byte[] f24398c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};

    /* renamed from: d */
    List<C4342a> f24399d = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC7318b(String str) {
        super(str);
    }

    /* renamed from: c */
    public int m45707c() {
        return (mo44137f() > 4294967296L ? 16 : 8) + (mo45285k() ? this.f24398c.length + 4 : 0) + 4;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if ((mo45084o_() & 1) > 0) {
            this.f24396a = C3928g.m57279c(byteBuffer);
            this.f24397b = C3928g.m57276f(byteBuffer);
            this.f24398c = new byte[16];
            byteBuffer.get(this.f24398c);
        }
        long b = C3928g.m57280b(byteBuffer);
        ByteBuffer duplicate = byteBuffer.duplicate();
        ByteBuffer duplicate2 = byteBuffer.duplicate();
        this.f24399d = m45710a(duplicate, b, 8);
        if (this.f24399d == null) {
            this.f24399d = m45710a(duplicate2, b, 16);
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - duplicate2.remaining());
        } else {
            byteBuffer.position((byteBuffer.position() + byteBuffer.remaining()) - duplicate.remaining());
        }
        if (this.f24399d == null) {
            throw new RuntimeException("Cannot parse SampleEncryptionBox");
        }
    }

    /* renamed from: a */
    private List<C4342a> m45710a(ByteBuffer byteBuffer, long j, int i) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            j--;
            if (j <= 0) {
                return arrayList;
            }
            try {
                C4342a aVar = new C4342a();
                aVar.f12744a = new byte[i];
                byteBuffer.get(aVar.f12744a);
                if ((mo45084o_() & 2) > 0) {
                    aVar.f12745b = new C4342a.AbstractC4353j[C3928g.m57278d(byteBuffer)];
                    for (int i2 = 0; i2 < aVar.f12745b.length; i2++) {
                        aVar.f12745b[i2] = aVar.m56032a(C3928g.m57278d(byteBuffer), C3928g.m57280b(byteBuffer));
                    }
                }
                arrayList.add(aVar);
            } catch (BufferUnderflowException unused) {
                return null;
            }
        }
    }

    /* renamed from: i */
    public List<C4342a> m45706i() {
        return this.f24399d;
    }

    /* renamed from: a */
    public void m45709a(List<C4342a> list) {
        this.f24399d = list;
    }

    @AbstractC7232a
    /* renamed from: j */
    public boolean m45705j() {
        return (mo45084o_() & 2) > 0;
    }

    @AbstractC7232a
    /* renamed from: a */
    public void m45708a(boolean z) {
        if (z) {
            mo45088b(mo45084o_() | 2);
        } else {
            mo45088b(mo45084o_() & 16777213);
        }
    }

    @AbstractC7232a
    /* renamed from: k */
    protected boolean mo45285k() {
        return (mo45084o_() & 1) > 0;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C4342a.AbstractC4353j[] jVarArr;
        m45237g(byteBuffer);
        if (mo45285k()) {
            C3930i.m57265a(byteBuffer, this.f24396a);
            C3930i.m57254d(byteBuffer, this.f24397b);
            byteBuffer.put(this.f24398c);
        }
        C3930i.m57260b(byteBuffer, this.f24399d.size());
        for (C4342a aVar : this.f24399d) {
            if (aVar.m56033a() > 0) {
                if (aVar.f12744a.length == 8 || aVar.f12744a.length == 16) {
                    byteBuffer.put(aVar.f12744a);
                    if (m45705j()) {
                        C3930i.m57261b(byteBuffer, aVar.f12745b.length);
                        for (C4342a.AbstractC4353j jVar : aVar.f12745b) {
                            C3930i.m57261b(byteBuffer, jVar.mo56031a());
                            C3930i.m57260b(byteBuffer, jVar.mo56030b());
                        }
                    }
                } else {
                    throw new RuntimeException("IV must be either 8 or 16 bytes");
                }
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long length = (mo45285k() ? 8 + this.f24398c.length : 4L) + 4;
        for (C4342a aVar : this.f24399d) {
            length += aVar.m56033a();
        }
        return length;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        super.mo44141a(writableByteChannel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC7318b bVar = (AbstractC7318b) obj;
        if (this.f24396a != bVar.f24396a || this.f24397b != bVar.f24397b) {
            return false;
        }
        List<C4342a> list = this.f24399d;
        if (list == null ? bVar.f24399d == null : list.equals(bVar.f24399d)) {
            return Arrays.equals(this.f24398c, bVar.f24398c);
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.f24396a * 31) + this.f24397b) * 31;
        byte[] bArr = this.f24398c;
        int i2 = 0;
        int hashCode = (i + (bArr != null ? Arrays.hashCode(bArr) : 0)) * 31;
        List<C4342a> list = this.f24399d;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode + i2;
    }

    /* renamed from: l */
    public List<Short> m45704l() {
        ArrayList arrayList = new ArrayList(this.f24399d.size());
        for (C4342a aVar : this.f24399d) {
            short length = (short) aVar.f12744a.length;
            if (m45705j()) {
                length = (short) (((short) (length + 2)) + (aVar.f12745b.length * 6));
            }
            arrayList.add(Short.valueOf(length));
        }
        return arrayList;
    }
}
