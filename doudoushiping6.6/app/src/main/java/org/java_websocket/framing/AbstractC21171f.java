package org.java_websocket.framing;

import java.nio.ByteBuffer;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p587f.C21164b;

/* renamed from: org.java_websocket.framing.f */
/* loaded from: classes.dex */
public abstract class AbstractC21171f implements Framedata {

    /* renamed from: b */
    private Framedata.Opcode f65757b;

    /* renamed from: c */
    private ByteBuffer f65758c = C21164b.m2637a();

    /* renamed from: a */
    private boolean f65756a = true;

    /* renamed from: d */
    private boolean f65759d = false;

    /* renamed from: e */
    private boolean f65760e = false;

    /* renamed from: f */
    private boolean f65761f = false;

    /* renamed from: g */
    private boolean f65762g = false;

    /* renamed from: c */
    public abstract void mo2607c() throws InvalidDataException;

    public AbstractC21171f(Framedata.Opcode opcode) {
        this.f65757b = opcode;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: f */
    public boolean mo2612f() {
        return this.f65760e;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: g */
    public boolean mo2611g() {
        return this.f65761f;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: h */
    public boolean mo2610h() {
        return this.f65762g;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: e */
    public boolean mo2614e() {
        return this.f65756a;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: j */
    public Framedata.Opcode mo2608j() {
        return this.f65757b;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: i */
    public boolean mo2609i() {
        return this.f65759d;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: d */
    public ByteBuffer mo2616d() {
        return this.f65758c;
    }

    @Override // org.java_websocket.framing.Framedata
    /* renamed from: a */
    public void mo2620a(Framedata framedata) {
        ByteBuffer d = framedata.mo2616d();
        if (this.f65758c == null) {
            this.f65758c = ByteBuffer.allocate(d.remaining());
            d.mark();
            this.f65758c.put(d);
            d.reset();
        } else {
            d.mark();
            ByteBuffer byteBuffer = this.f65758c;
            byteBuffer.position(byteBuffer.limit());
            ByteBuffer byteBuffer2 = this.f65758c;
            byteBuffer2.limit(byteBuffer2.capacity());
            if (d.remaining() > this.f65758c.remaining()) {
                ByteBuffer allocate = ByteBuffer.allocate(d.remaining() + this.f65758c.capacity());
                this.f65758c.flip();
                allocate.put(this.f65758c);
                allocate.put(d);
                this.f65758c = allocate;
            } else {
                this.f65758c.put(d);
            }
            this.f65758c.rewind();
            d.reset();
        }
        this.f65756a = framedata.mo2614e();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Framedata{ optcode:");
        sb.append(mo2608j());
        sb.append(", fin:");
        sb.append(mo2614e());
        sb.append(", rsv1:");
        sb.append(mo2612f());
        sb.append(", rsv2:");
        sb.append(mo2611g());
        sb.append(", rsv3:");
        sb.append(mo2610h());
        sb.append(", payloadlength:[pos:");
        sb.append(this.f65758c.position());
        sb.append(", len:");
        sb.append(this.f65758c.remaining());
        sb.append("], payload:");
        sb.append(this.f65758c.remaining() > 1000 ? "(too big to display)" : new String(this.f65758c.array()));
        sb.append('}');
        return sb.toString();
    }

    /* renamed from: a */
    public void mo2622a(ByteBuffer byteBuffer) {
        this.f65758c = byteBuffer;
    }

    /* renamed from: a */
    public void m2619a(boolean z) {
        this.f65756a = z;
    }

    /* renamed from: b */
    public void m2618b(boolean z) {
        this.f65760e = z;
    }

    /* renamed from: c */
    public void m2617c(boolean z) {
        this.f65761f = z;
    }

    /* renamed from: d */
    public void m2615d(boolean z) {
        this.f65762g = z;
    }

    /* renamed from: e */
    public void m2613e(boolean z) {
        this.f65759d = z;
    }

    /* renamed from: a */
    public static AbstractC21171f m2621a(Framedata.Opcode opcode) {
        if (opcode != null) {
            switch (opcode) {
                case PING:
                    return new C21173g();
                case PONG:
                    return new C21174h();
                case TEXT:
                    return new C21175i();
                case BINARY:
                    return new C21166a();
                case CLOSING:
                    return new C21167b();
                case CONTINUOUS:
                    return new C21168c();
                default:
                    throw new IllegalArgumentException("Supplied opcode is invalid");
            }
        } else {
            throw new IllegalArgumentException("Supplied opcode cannot be null");
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractC21171f fVar = (AbstractC21171f) obj;
        if (this.f65756a != fVar.f65756a || this.f65759d != fVar.f65759d || this.f65760e != fVar.f65760e || this.f65761f != fVar.f65761f || this.f65762g != fVar.f65762g || this.f65757b != fVar.f65757b) {
            return false;
        }
        ByteBuffer byteBuffer = this.f65758c;
        return byteBuffer != null ? byteBuffer.equals(fVar.f65758c) : fVar.f65758c == null;
    }

    public int hashCode() {
        int hashCode = (((this.f65756a ? 1 : 0) * 31) + this.f65757b.hashCode()) * 31;
        ByteBuffer byteBuffer = this.f65758c;
        return ((((((((hashCode + (byteBuffer != null ? byteBuffer.hashCode() : 0)) * 31) + (this.f65759d ? 1 : 0)) * 31) + (this.f65760e ? 1 : 0)) * 31) + (this.f65761f ? 1 : 0)) * 31) + (this.f65762g ? 1 : 0);
    }
}
