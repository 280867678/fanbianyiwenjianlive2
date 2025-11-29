package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.al */
/* loaded from: classes2.dex */
public class C3824al extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11248a = "frma";

    /* renamed from: b */
    static final /* synthetic */ boolean f11249b = !C3824al.class.desiredAssertionStatus();

    /* renamed from: c */
    private String f11250c = "    ";

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 4L;
    }

    public C3824al() {
        super(f11248a);
    }

    /* renamed from: a */
    public String m57758a() {
        return this.f11250c;
    }

    /* renamed from: a */
    public void m57757a(String str) {
        if (f11249b || str.length() == 4) {
            this.f11250c = str;
            return;
        }
        throw new AssertionError();
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11250c = C3928g.m57269m(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3927f.m57287a(this.f11250c));
    }

    public String toString() {
        return "OriginalFormatBox[dataFormat=" + m57758a() + "]";
    }
}
