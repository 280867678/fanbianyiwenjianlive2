package com.xiaomi.push;

import com.xiaomi.push.C6590ix;
import java.io.ByteArrayOutputStream;

/* renamed from: com.xiaomi.push.iw */
/* loaded from: classes2.dex */
public class C6589iw {

    /* renamed from: a */
    private AbstractC6599jb f25682a;

    /* renamed from: a */
    private final C6607ji f25683a;

    /* renamed from: a */
    private final ByteArrayOutputStream f25684a;

    public C6589iw() {
        this(new C6590ix.C6591a());
    }

    public C6589iw(AbstractC6601jd jdVar) {
        this.f25684a = new ByteArrayOutputStream();
        this.f25683a = new C6607ji(this.f25684a);
        this.f25682a = jdVar.mo948a(this.f25683a);
    }

    /* renamed from: a */
    public byte[] m993a(AbstractC6582iq iqVar) {
        this.f25684a.reset();
        iqVar.mo1014b(this.f25682a);
        return this.f25684a.toByteArray();
    }
}
