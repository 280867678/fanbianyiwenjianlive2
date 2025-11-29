package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.m */
/* loaded from: classes2.dex */
public class C3908m extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11534a = "urn ";

    /* renamed from: b */
    private String f11535b;

    /* renamed from: c */
    private String f11536c;

    public C3908m() {
        super(f11534a);
    }

    /* renamed from: a */
    public String m57336a() {
        return this.f11535b;
    }

    /* renamed from: b */
    public String m57335b() {
        return this.f11536c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f11535b) + 1 + C3933l.m57246b(this.f11536c) + 1;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11535b = C3928g.m57275g(byteBuffer);
        this.f11536c = C3928g.m57275g(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3933l.m57248a(this.f11535b));
        byteBuffer.put((byte) 0);
        byteBuffer.put(C3933l.m57248a(this.f11536c));
        byteBuffer.put((byte) 0);
    }

    public String toString() {
        return "DataEntryUrlBox[name=" + m57336a() + ";location=" + m57335b() + "]";
    }
}
