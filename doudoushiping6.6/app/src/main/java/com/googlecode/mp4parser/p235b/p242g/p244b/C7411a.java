package com.googlecode.mp4parser.p235b.p242g.p244b;

import com.googlecode.mp4parser.p254f.C7481o;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.UUID;

/* renamed from: com.googlecode.mp4parser.b.g.b.a */
/* loaded from: classes4.dex */
public class C7411a extends AbstractC7412b {

    /* renamed from: a */
    public static final String f24710a = "seig";

    /* renamed from: b */
    private boolean f24711b;

    /* renamed from: c */
    private byte f24712c;

    /* renamed from: d */
    private UUID f24713d;

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public String mo45296a() {
        return f24710a;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: a */
    public void mo45295a(ByteBuffer byteBuffer) {
        boolean z = true;
        if (C3928g.m57279c(byteBuffer) != 1) {
            z = false;
        }
        this.f24711b = z;
        this.f24712c = (byte) C3928g.m57276f(byteBuffer);
        byte[] bArr = new byte[16];
        byteBuffer.get(bArr);
        this.f24713d = C7481o.m45091a(bArr);
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p244b.AbstractC7412b
    /* renamed from: b */
    public ByteBuffer mo45292b() {
        ByteBuffer allocate = ByteBuffer.allocate(20);
        C3930i.m57265a(allocate, this.f24711b ? 1 : 0);
        if (this.f24711b) {
            C3930i.m57254d(allocate, (int) this.f24712c);
            allocate.put(C7481o.m45092a(this.f24713d));
        } else {
            allocate.put(new byte[17]);
        }
        allocate.rewind();
        return allocate;
    }

    /* renamed from: c */
    public boolean m45337c() {
        return this.f24711b;
    }

    /* renamed from: a */
    public void m45338a(boolean z) {
        this.f24711b = z;
    }

    /* renamed from: d */
    public byte m45336d() {
        return this.f24712c;
    }

    /* renamed from: a */
    public void m45340a(int i) {
        this.f24712c = (byte) i;
    }

    /* renamed from: e */
    public UUID m45335e() {
        return this.f24713d;
    }

    /* renamed from: a */
    public void m45339a(UUID uuid) {
        this.f24713d = uuid;
    }

    public String toString() {
        return "CencSampleEncryptionInformationGroupEntry{isEncrypted=" + this.f24711b + ", ivSize=" + ((int) this.f24712c) + ", kid=" + this.f24713d + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7411a aVar = (C7411a) obj;
        if (this.f24711b != aVar.f24711b || this.f24712c != aVar.f24712c) {
            return false;
        }
        UUID uuid = this.f24713d;
        return uuid == null ? aVar.f24713d == null : uuid.equals(aVar.f24713d);
    }

    public int hashCode() {
        int i = (((this.f24711b ? 7 : 19) * 31) + this.f24712c) * 31;
        UUID uuid = this.f24713d;
        return i + (uuid != null ? uuid.hashCode() : 0);
    }
}
