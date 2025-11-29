package com.mixpanel.android.java_websocket.framing;

import com.alipay.sdk.util.C2794j;
import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* renamed from: com.mixpanel.android.java_websocket.framing.d */
/* loaded from: classes3.dex */
public class C8315d implements AbstractC8314c {

    /* renamed from: n_ */
    protected static byte[] f26694n_ = new byte[0];

    /* renamed from: e */
    private ByteBuffer f26695e;

    /* renamed from: o_ */
    protected boolean f26696o_;

    /* renamed from: p_ */
    protected Framedata.Opcode f26697p_;

    /* renamed from: q_ */
    protected boolean f26698q_;

    public C8315d() {
    }

    public C8315d(Framedata.Opcode opcode) {
        this.f26697p_ = opcode;
        this.f26695e = ByteBuffer.wrap(f26694n_);
    }

    public C8315d(Framedata framedata) {
        this.f26696o_ = framedata.mo43085d();
        this.f26697p_ = framedata.mo43083f();
        this.f26695e = framedata.mo43086c();
        this.f26698q_ = framedata.mo43084e();
    }

    @Override // com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: d */
    public boolean mo43085d() {
        return this.f26696o_;
    }

    @Override // com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: f */
    public Framedata.Opcode mo43083f() {
        return this.f26697p_;
    }

    @Override // com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: e */
    public boolean mo43084e() {
        return this.f26698q_;
    }

    @Override // com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: c */
    public ByteBuffer mo43086c() {
        return this.f26695e;
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8314c
    /* renamed from: a */
    public void mo43088a(boolean z) {
        this.f26696o_ = z;
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8314c
    /* renamed from: a */
    public void mo43091a(Framedata.Opcode opcode) {
        this.f26697p_ = opcode;
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8314c
    /* renamed from: a */
    public void mo43089a(ByteBuffer byteBuffer) throws InvalidDataException {
        this.f26695e = byteBuffer;
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8314c
    /* renamed from: b */
    public void mo43087b(boolean z) {
        this.f26698q_ = z;
    }

    @Override // com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: a */
    public void mo43090a(Framedata framedata) throws InvalidFrameException {
        ByteBuffer c = framedata.mo43086c();
        if (this.f26695e == null) {
            this.f26695e = ByteBuffer.allocate(c.remaining());
            c.mark();
            this.f26695e.put(c);
            c.reset();
        } else {
            c.mark();
            ByteBuffer byteBuffer = this.f26695e;
            byteBuffer.position(byteBuffer.limit());
            ByteBuffer byteBuffer2 = this.f26695e;
            byteBuffer2.limit(byteBuffer2.capacity());
            if (c.remaining() > this.f26695e.remaining()) {
                ByteBuffer allocate = ByteBuffer.allocate(c.remaining() + this.f26695e.capacity());
                this.f26695e.flip();
                allocate.put(this.f26695e);
                allocate.put(c);
                this.f26695e = allocate;
            } else {
                this.f26695e.put(c);
            }
            this.f26695e.rewind();
            c.reset();
        }
        this.f26696o_ = framedata.mo43085d();
    }

    public String toString() {
        return "Framedata{ optcode:" + mo43083f() + ", fin:" + mo43085d() + ", payloadlength:[pos:" + this.f26695e.position() + ", len:" + this.f26695e.remaining() + "], payload:" + Arrays.toString(C8305b.m43192a(new String(this.f26695e.array()))) + C2794j.f5766d;
    }
}
