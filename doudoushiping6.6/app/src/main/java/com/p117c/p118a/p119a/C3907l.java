package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7434c;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.l */
/* loaded from: classes2.dex */
public class C3907l extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11533a = "url ";

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 4L;
    }

    public String toString() {
        return "DataEntryUrlBox[]";
    }

    public C3907l() {
        super(f11533a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
    }
}
