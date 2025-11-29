package org.java_websocket.framing;

import java.nio.ByteBuffer;
import org.java_websocket.exceptions.InvalidDataException;
import org.java_websocket.exceptions.InvalidFrameException;
import org.java_websocket.framing.Framedata;
import org.java_websocket.p587f.C21164b;
import org.java_websocket.p587f.C21165c;

/* renamed from: org.java_websocket.framing.b */
/* loaded from: classes.dex */
public class C21167b extends AbstractC21169d {

    /* renamed from: a */
    public static final int f65736a = 1000;

    /* renamed from: b */
    public static final int f65737b = 1001;

    /* renamed from: c */
    public static final int f65738c = 1002;

    /* renamed from: d */
    public static final int f65739d = 1003;

    /* renamed from: e */
    public static final int f65740e = 1005;

    /* renamed from: f */
    public static final int f65741f = 1006;

    /* renamed from: g */
    public static final int f65742g = 1007;

    /* renamed from: h */
    public static final int f65743h = 1008;

    /* renamed from: i */
    public static final int f65744i = 1009;

    /* renamed from: j */
    public static final int f65745j = 1010;

    /* renamed from: k */
    public static final int f65746k = 1011;

    /* renamed from: l */
    public static final int f65747l = 1012;

    /* renamed from: m */
    public static final int f65748m = 1013;

    /* renamed from: n */
    public static final int f65749n = 1014;

    /* renamed from: o */
    public static final int f65750o = 1015;

    /* renamed from: p */
    public static final int f65751p = -1;

    /* renamed from: q */
    public static final int f65752q = -2;

    /* renamed from: r */
    public static final int f65753r = -3;

    /* renamed from: s */
    private int f65754s;

    /* renamed from: t */
    private String f65755t;

    public C21167b() {
        super(Framedata.Opcode.CLOSING);
        m2625a("");
        m2626a(1000);
    }

    /* renamed from: a */
    public void m2626a(int i) {
        this.f65754s = i;
        if (i == 1015) {
            this.f65754s = 1005;
            this.f65755t = "";
        }
        m2623k();
    }

    /* renamed from: a */
    public void m2625a(String str) {
        if (str == null) {
            str = "";
        }
        this.f65755t = str;
        m2623k();
    }

    /* renamed from: a */
    public int m2627a() {
        return this.f65754s;
    }

    /* renamed from: b */
    public String m2624b() {
        return this.f65755t;
    }

    @Override // org.java_websocket.framing.AbstractC21171f
    public String toString() {
        return super.toString() + "code: " + this.f65754s;
    }

    @Override // org.java_websocket.framing.AbstractC21169d, org.java_websocket.framing.AbstractC21171f
    /* renamed from: c */
    public void mo2607c() throws InvalidDataException {
        super.mo2607c();
        if (this.f65754s == 1007 && this.f65755t == null) {
            throw new InvalidDataException(1007, "Received text is no valid utf8 string!");
        } else if (this.f65754s != 1005 || this.f65755t.length() <= 0) {
            int i = this.f65754s;
            if (i <= 1015 || i >= 3000) {
                int i2 = this.f65754s;
                if (i2 == 1006 || i2 == 1015 || i2 == 1005 || i2 > 4999 || i2 < 1000 || i2 == 1004) {
                    throw new InvalidFrameException("closecode must not be sent over the wire: " + this.f65754s);
                }
                return;
            }
            throw new InvalidDataException(1002, "Trying to send an illegal close code!");
        } else {
            throw new InvalidDataException(1002, "A close frame must have a closecode if it has a reason");
        }
    }

    @Override // org.java_websocket.framing.AbstractC21171f
    /* renamed from: a */
    public void mo2622a(ByteBuffer byteBuffer) {
        this.f65754s = 1005;
        this.f65755t = "";
        byteBuffer.mark();
        if (byteBuffer.remaining() == 0) {
            this.f65754s = 1000;
        } else if (byteBuffer.remaining() == 1) {
            this.f65754s = 1002;
        } else {
            if (byteBuffer.remaining() >= 2) {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                allocate.position(2);
                allocate.putShort(byteBuffer.getShort());
                allocate.position(0);
                this.f65754s = allocate.getInt();
            }
            byteBuffer.reset();
            try {
                int position = byteBuffer.position();
                try {
                    byteBuffer.position(byteBuffer.position() + 2);
                    this.f65755t = C21165c.m2634a(byteBuffer);
                    byteBuffer.position(position);
                } catch (IllegalArgumentException unused) {
                    throw new InvalidDataException(1007);
                }
            } catch (InvalidDataException unused2) {
                this.f65754s = 1007;
                this.f65755t = null;
            }
        }
    }

    /* renamed from: k */
    private void m2623k() {
        byte[] a = C21165c.m2635a(this.f65755t);
        ByteBuffer allocate = ByteBuffer.allocate(4);
        allocate.putInt(this.f65754s);
        allocate.position(2);
        ByteBuffer allocate2 = ByteBuffer.allocate(a.length + 2);
        allocate2.put(allocate);
        allocate2.put(a);
        allocate2.rewind();
        super.mo2622a(allocate2);
    }

    @Override // org.java_websocket.framing.AbstractC21171f, org.java_websocket.framing.Framedata
    /* renamed from: d */
    public ByteBuffer mo2616d() {
        if (this.f65754s == 1005) {
            return C21164b.m2637a();
        }
        return super.mo2616d();
    }
}
