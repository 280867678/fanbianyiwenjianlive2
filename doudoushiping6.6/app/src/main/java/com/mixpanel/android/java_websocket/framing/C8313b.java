package com.mixpanel.android.java_websocket.framing;

import com.mixpanel.android.java_websocket.exceptions.InvalidDataException;
import com.mixpanel.android.java_websocket.exceptions.InvalidFrameException;
import com.mixpanel.android.java_websocket.framing.Framedata;
import com.mixpanel.android.java_websocket.p275c.C8305b;
import java.nio.ByteBuffer;

/* renamed from: com.mixpanel.android.java_websocket.framing.b */
/* loaded from: classes3.dex */
public class C8313b extends C8315d implements AbstractC8312a {

    /* renamed from: p */
    static final ByteBuffer f26691p = ByteBuffer.allocate(0);

    /* renamed from: q */
    private int f26692q;

    /* renamed from: r */
    private String f26693r;

    public C8313b() {
        super(Framedata.Opcode.CLOSING);
        mo43088a(true);
    }

    public C8313b(int i) throws InvalidDataException {
        super(Framedata.Opcode.CLOSING);
        mo43088a(true);
        m43095a(i, "");
    }

    public C8313b(int i, String str) throws InvalidDataException {
        super(Framedata.Opcode.CLOSING);
        mo43088a(true);
        m43095a(i, str);
    }

    /* renamed from: a */
    private void m43095a(int i, String str) throws InvalidDataException {
        if (str == null) {
            str = "";
        }
        if (i == 1015) {
            str = "";
            i = 1005;
        }
        if (i != 1005) {
            byte[] a = C8305b.m43192a(str);
            ByteBuffer allocate = ByteBuffer.allocate(4);
            allocate.putInt(i);
            allocate.position(2);
            ByteBuffer allocate2 = ByteBuffer.allocate(a.length + 2);
            allocate2.put(allocate);
            allocate2.put(a);
            allocate2.rewind();
            mo43089a(allocate2);
        } else if (str.length() > 0) {
            throw new InvalidDataException(1002, "A close frame must have a closecode if it has a reason");
        }
    }

    /* renamed from: g */
    private void m43093g() throws InvalidFrameException {
        this.f26692q = 1005;
        ByteBuffer c = super.mo43086c();
        c.mark();
        if (c.remaining() >= 2) {
            ByteBuffer allocate = ByteBuffer.allocate(4);
            allocate.position(2);
            allocate.putShort(c.getShort());
            allocate.position(0);
            this.f26692q = allocate.getInt();
            int i = this.f26692q;
            if (i == 1006 || i == 1015 || i == 1005 || i > 4999 || i < 1000 || i == 1004) {
                throw new InvalidFrameException("closecode must not be sent over the wire: " + this.f26692q);
            }
        }
        c.reset();
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8312a
    /* renamed from: a */
    public int mo43096a() {
        return this.f26692q;
    }

    /* renamed from: h */
    private void m43092h() throws InvalidDataException {
        if (this.f26692q == 1005) {
            this.f26693r = C8305b.m43191a(super.mo43086c());
            return;
        }
        ByteBuffer c = super.mo43086c();
        int position = c.position();
        try {
            try {
                c.position(c.position() + 2);
                this.f26693r = C8305b.m43191a(c);
            } catch (IllegalArgumentException e) {
                throw new InvalidFrameException(e);
            }
        } finally {
            c.position(position);
        }
    }

    @Override // com.mixpanel.android.java_websocket.framing.AbstractC8312a
    /* renamed from: b */
    public String mo43094b() {
        return this.f26693r;
    }

    @Override // com.mixpanel.android.java_websocket.framing.C8315d
    public String toString() {
        return super.toString() + "code: " + this.f26692q;
    }

    @Override // com.mixpanel.android.java_websocket.framing.C8315d, com.mixpanel.android.java_websocket.framing.AbstractC8314c
    /* renamed from: a */
    public void mo43089a(ByteBuffer byteBuffer) throws InvalidDataException {
        super.mo43089a(byteBuffer);
        m43093g();
        m43092h();
    }

    @Override // com.mixpanel.android.java_websocket.framing.C8315d, com.mixpanel.android.java_websocket.framing.Framedata
    /* renamed from: c */
    public ByteBuffer mo43086c() {
        if (this.f26692q == 1005) {
            return f26691p;
        }
        return super.mo43086c();
    }
}
