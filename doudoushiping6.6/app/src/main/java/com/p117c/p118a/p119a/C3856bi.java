package com.p117c.p118a.p119a;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.bi */
/* loaded from: classes2.dex */
public class C3856bi extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11334a = "hint";

    /* renamed from: b */
    public static final String f11335b = "cdsc";

    /* renamed from: c */
    private long[] f11336c;

    public C3856bi(String str) {
        super(str);
    }

    /* renamed from: a */
    public long[] m57623a() {
        return this.f11336c;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        int remaining = byteBuffer.remaining() / 4;
        this.f11336c = new long[remaining];
        for (int i = 0; i < remaining; i++) {
            this.f11336c[i] = C3928g.m57280b(byteBuffer);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        for (long j : this.f11336c) {
            C3930i.m57260b(byteBuffer, j);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return this.f11336c.length * 4;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TrackReferenceTypeBox[type=");
        sb.append(mo44135h());
        for (int i = 0; i < this.f11336c.length; i++) {
            sb.append(";trackId");
            sb.append(i);
            sb.append("=");
            sb.append(this.f11336c[i]);
        }
        sb.append("]");
        return sb.toString();
    }
}
