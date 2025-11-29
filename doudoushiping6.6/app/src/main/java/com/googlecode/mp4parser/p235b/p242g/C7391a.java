package com.googlecode.mp4parser.p235b.p242g;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b;
import com.googlecode.mp4parser.p235b.p242g.p243a.C7406m;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: com.googlecode.mp4parser.b.g.a */
/* loaded from: classes4.dex */
public class C7391a extends AbstractC7434c {

    /* renamed from: c */
    private static Logger f24577c = Logger.getLogger(C7391a.class.getName());

    /* renamed from: a */
    protected AbstractC7395b f24578a;

    /* renamed from: b */
    protected ByteBuffer f24579b;

    public C7391a(String str) {
        super(str);
    }

    /* renamed from: c */
    public ByteBuffer m45433c() {
        return this.f24579b;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        this.f24579b.rewind();
        byteBuffer.put(this.f24579b);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f24579b.limit() + 4;
    }

    /* renamed from: i */
    public AbstractC7395b m45431i() {
        return this.f24578a;
    }

    /* renamed from: j */
    public String m45430j() {
        return this.f24578a.toString();
    }

    /* renamed from: a */
    public void m45434a(AbstractC7395b bVar) {
        this.f24578a = bVar;
    }

    /* renamed from: c */
    public void m45432c(ByteBuffer byteBuffer) {
        this.f24579b = byteBuffer;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24579b = byteBuffer.slice();
        byteBuffer.position(byteBuffer.position() + byteBuffer.remaining());
        try {
            this.f24579b.rewind();
            this.f24578a = C7406m.m45348a(-1, this.f24579b);
        } catch (IOException e) {
            f24577c.log(Level.WARNING, "Error parsing ObjectDescriptor", (Throwable) e);
        } catch (IndexOutOfBoundsException e2) {
            f24577c.log(Level.WARNING, "Error parsing ObjectDescriptor", (Throwable) e2);
        }
    }
}
