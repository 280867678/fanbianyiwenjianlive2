package com.p137d.p138a.p141c;

import com.googlecode.mp4parser.AbstractC7461e;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.p119a.p124e.AbstractC3883a;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* renamed from: com.d.a.c.e */
/* loaded from: classes2.dex */
public class C4341e extends AbstractC3883a {

    /* renamed from: b */
    public static final String f12740b = "stpp";

    /* renamed from: c */
    private String f12741c = "";

    /* renamed from: d */
    private String f12742d = "";

    /* renamed from: e */
    private String f12743e = "";

    public C4341e() {
        super(f12740b);
    }

    @Override // com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        int i = 8;
        long u = m45219u() + this.f12741c.length() + 8 + this.f12742d.length() + this.f12743e.length() + 3;
        if (this.f24386q || 8 + u >= 4294967296L) {
            i = 16;
        }
        return u + i;
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        eVar.mo45078a((ByteBuffer) allocate.rewind());
        allocate.position(6);
        this.f11418a = C3928g.m57278d(allocate);
        long b = eVar.mo45077b();
        ByteBuffer allocate2 = ByteBuffer.allocate(1024);
        eVar.mo45078a((ByteBuffer) allocate2.rewind());
        this.f12741c = C3928g.m57275g((ByteBuffer) allocate2.rewind());
        eVar.mo45081a(this.f12741c.length() + b + 1);
        eVar.mo45078a((ByteBuffer) allocate2.rewind());
        this.f12742d = C3928g.m57275g((ByteBuffer) allocate2.rewind());
        eVar.mo45081a(this.f12741c.length() + b + this.f12742d.length() + 2);
        eVar.mo45078a((ByteBuffer) allocate2.rewind());
        this.f12743e = C3928g.m57275g((ByteBuffer) allocate2.rewind());
        eVar.mo45081a(b + this.f12741c.length() + this.f12742d.length() + this.f12743e.length() + 3);
        mo45224a(eVar, j - ((((byteBuffer.remaining() + this.f12741c.length()) + this.f12742d.length()) + this.f12743e.length()) + 3), cVar);
    }

    @Override // com.p117c.p118a.p119a.p124e.AbstractC3883a, com.googlecode.mp4parser.C7315b, com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        writableByteChannel.write(mo45083t());
        ByteBuffer allocate = ByteBuffer.allocate(this.f12741c.length() + 8 + this.f12742d.length() + this.f12743e.length() + 3);
        allocate.position(6);
        C3930i.m57261b(allocate, this.f11418a);
        C3930i.m57255c(allocate, this.f12741c);
        C3930i.m57255c(allocate, this.f12742d);
        C3930i.m57255c(allocate, this.f12743e);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        mo45221b(writableByteChannel);
    }

    /* renamed from: b */
    public String m56038b() {
        return this.f12741c;
    }

    /* renamed from: a */
    public void m56039a(String str) {
        this.f12741c = str;
    }

    /* renamed from: d */
    public String m56035d() {
        return this.f12742d;
    }

    /* renamed from: b */
    public void m56037b(String str) {
        this.f12742d = str;
    }

    /* renamed from: i */
    public String m56034i() {
        return this.f12743e;
    }

    /* renamed from: c */
    public void m56036c(String str) {
        this.f12743e = str;
    }
}
