package com.googlecode.mp4parser.p235b.p237b;

import com.googlecode.mp4parser.AbstractC7461e;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.b.at */
/* loaded from: classes4.dex */
public class C7339at extends AbstractC3883a {

    /* renamed from: b */
    public static final String f24428b = "text";

    /* renamed from: A */
    int f24429A;

    /* renamed from: c */
    int f24430c;

    /* renamed from: d */
    int f24431d;

    /* renamed from: e */
    int f24432e;

    /* renamed from: f */
    int f24433f;

    /* renamed from: g */
    int f24434g;

    /* renamed from: h */
    long f24435h;

    /* renamed from: i */
    long f24436i;

    /* renamed from: j */
    short f24437j;

    /* renamed from: k */
    short f24438k;

    /* renamed from: l */
    byte f24439l;

    /* renamed from: m */
    short f24440m;

    /* renamed from: n */
    int f24441n = 65535;

    /* renamed from: x */
    int f24442x = 65535;

    /* renamed from: y */
    int f24443y = 65535;

    /* renamed from: z */
    String f24444z = "";

    public C7339at() {
        super("text");
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(C7466c.m45137a(j));
        eVar.mo45078a(allocate);
        allocate.position(6);
        this.f24429A = C3928g.m57278d(allocate);
        this.f24430c = allocate.getInt();
        this.f24431d = allocate.getInt();
        this.f24432e = C3928g.m57278d(allocate);
        this.f24433f = C3928g.m57278d(allocate);
        this.f24434g = C3928g.m57278d(allocate);
        this.f24435h = C3928g.m57274h(allocate);
        this.f24436i = C3928g.m57274h(allocate);
        this.f24437j = allocate.getShort();
        this.f24438k = allocate.getShort();
        this.f24439l = allocate.get();
        this.f24440m = allocate.getShort();
        this.f24441n = C3928g.m57278d(allocate);
        this.f24442x = C3928g.m57278d(allocate);
        this.f24443y = C3928g.m57278d(allocate);
        if (allocate.remaining() > 0) {
            byte[] bArr = new byte[C3928g.m57276f(allocate)];
            allocate.get(bArr);
            this.f24444z = new String(bArr);
            return;
        }
        this.f24444z = null;
    }

    @Override // com.googlecode.mp4parser.C7441d, com.p117c.p118a.p119a.AbstractC3905j
    /* renamed from: a */
    public void mo45222a(List<AbstractC3879d> list) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    @Override // com.googlecode.mp4parser.C7441d
    /* renamed from: a */
    public void mo45225a(AbstractC3879d dVar) {
        throw new RuntimeException("QuicktimeTextSampleEntries may not have child boxes");
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        String str = this.f24444z;
        ByteBuffer allocate = ByteBuffer.allocate((str != null ? str.length() : 0) + 52);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f24429A);
        allocate.putInt(this.f24430c);
        allocate.putInt(this.f24431d);
        C3930i.m57261b(allocate, this.f24432e);
        C3930i.m57261b(allocate, this.f24433f);
        C3930i.m57261b(allocate, this.f24434g);
        C3930i.m57264a(allocate, this.f24435h);
        C3930i.m57264a(allocate, this.f24436i);
        allocate.putShort(this.f24437j);
        allocate.putShort(this.f24438k);
        allocate.put(this.f24439l);
        allocate.putShort(this.f24440m);
        C3930i.m57261b(allocate, this.f24441n);
        C3930i.m57261b(allocate, this.f24442x);
        C3930i.m57261b(allocate, this.f24443y);
        String str2 = this.f24444z;
        if (str2 != null) {
            C3930i.m57254d(allocate, str2.length());
            allocate.put(this.f24444z.getBytes());
        }
        writableByteChannel.write((ByteBuffer) allocate.rewind());
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        long u = m45219u() + 52;
        String str = this.f24444z;
        long length = u + (str != null ? str.length() : 0);
        return length + ((this.f24386q || 8 + length >= 4294967296L) ? 16 : 8);
    }

    /* renamed from: b */
    public int m45653b() {
        return this.f24430c;
    }

    /* renamed from: b */
    public void m45652b(int i) {
        this.f24430c = i;
    }

    /* renamed from: d */
    public int m45647d() {
        return this.f24431d;
    }

    /* renamed from: c */
    public void m45649c(int i) {
        this.f24431d = i;
    }

    /* renamed from: i */
    public int m45641i() {
        return this.f24432e;
    }

    /* renamed from: d */
    public void m45646d(int i) {
        this.f24432e = i;
    }

    /* renamed from: j */
    public int m45639j() {
        return this.f24433f;
    }

    /* renamed from: e */
    public void m45645e(int i) {
        this.f24433f = i;
    }

    /* renamed from: k */
    public int m45638k() {
        return this.f24434g;
    }

    /* renamed from: f */
    public void m45644f(int i) {
        this.f24434g = i;
    }

    /* renamed from: l */
    public long m45637l() {
        return this.f24435h;
    }

    /* renamed from: a */
    public void m45656a(long j) {
        this.f24435h = j;
    }

    /* renamed from: m */
    public long m45636m() {
        return this.f24436i;
    }

    /* renamed from: b */
    public void m45651b(long j) {
        this.f24436i = j;
    }

    /* renamed from: n */
    public short m45635n() {
        return this.f24437j;
    }

    /* renamed from: a */
    public void m45654a(short s) {
        this.f24437j = s;
    }

    /* renamed from: o */
    public short m45634o() {
        return this.f24438k;
    }

    /* renamed from: b */
    public void m45650b(short s) {
        this.f24438k = s;
    }

    /* renamed from: p */
    public byte m45633p() {
        return this.f24439l;
    }

    /* renamed from: a */
    public void m45657a(byte b) {
        this.f24439l = b;
    }

    /* renamed from: q */
    public short m45632q() {
        return this.f24440m;
    }

    /* renamed from: c */
    public void m45648c(short s) {
        this.f24440m = s;
    }

    /* renamed from: r */
    public int m45631r() {
        return this.f24441n;
    }

    /* renamed from: g */
    public void m45643g(int i) {
        this.f24441n = i;
    }

    /* renamed from: s */
    public int m45630s() {
        return this.f24442x;
    }

    /* renamed from: h */
    public void m45642h(int i) {
        this.f24442x = i;
    }

    /* renamed from: w */
    public int m45629w() {
        return this.f24443y;
    }

    /* renamed from: i */
    public void m45640i(int i) {
        this.f24443y = i;
    }

    /* renamed from: x */
    public String m45628x() {
        return this.f24444z;
    }

    /* renamed from: a */
    public void m45655a(String str) {
        this.f24444z = str;
    }
}
