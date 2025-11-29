package com.p117c.p118a.p119a.p123d;

import com.googlecode.mp4parser.AbstractC7461e;
import com.p117c.p118a.AbstractC3924c;
import com.p117c.p118a.p119a.AbstractC3879d;
import com.p117c.p118a.p119a.AbstractC3905j;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.logging.Logger;

/* renamed from: com.c.a.a.d.a */
/* loaded from: classes2.dex */
public final class C3880a implements AbstractC3879d {

    /* renamed from: a */
    public static final String f11408a = "mdat";

    /* renamed from: d */
    private static Logger f11409d = Logger.getLogger(C3880a.class.getName());

    /* renamed from: b */
    AbstractC3905j f11410b;

    /* renamed from: c */
    boolean f11411c = false;

    /* renamed from: e */
    private AbstractC7461e f11412e;

    /* renamed from: f */
    private long f11413f;

    /* renamed from: g */
    private long f11414g;

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: h */
    public String mo44135h() {
        return f11408a;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: e */
    public AbstractC3905j mo44138e() {
        return this.f11410b;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44143a(AbstractC3905j jVar) {
        this.f11410b = jVar;
    }

    /* renamed from: a */
    private static void m57473a(AbstractC7461e eVar, long j, long j2, WritableByteChannel writableByteChannel) throws IOException {
        long j3 = 0;
        while (j3 < j2) {
            j3 += eVar.mo45079a(j + j3, Math.min(67076096L, j2 - j3), writableByteChannel);
        }
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44141a(WritableByteChannel writableByteChannel) throws IOException {
        m57473a(this.f11412e, this.f11413f, this.f11414g, writableByteChannel);
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: f */
    public long mo44137f() {
        return this.f11414g;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: g */
    public long mo44136g() {
        return this.f11413f;
    }

    @Override // com.p117c.p118a.p119a.AbstractC3879d
    /* renamed from: a */
    public void mo44142a(AbstractC7461e eVar, ByteBuffer byteBuffer, long j, AbstractC3924c cVar) throws IOException {
        this.f11413f = eVar.mo45077b() - byteBuffer.remaining();
        this.f11412e = eVar;
        this.f11414g = byteBuffer.remaining() + j;
        eVar.mo45081a(eVar.mo45077b() + j);
    }

    public String toString() {
        return "MediaDataBox{size=" + this.f11414g + '}';
    }
}
