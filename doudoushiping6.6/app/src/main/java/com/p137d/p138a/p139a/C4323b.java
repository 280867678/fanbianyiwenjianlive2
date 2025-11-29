package com.p137d.p138a.p139a;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p254f.C7466c;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;

/* renamed from: com.d.a.a.b */
/* loaded from: classes2.dex */
public class C4323b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f12627a = "saio";

    /* renamed from: b */
    private long[] f12628b = new long[0];

    /* renamed from: c */
    private String f12629c;

    /* renamed from: d */
    private String f12630d;

    public C4323b() {
        super(f12627a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int i = 8;
        int length = (mo45085n_() == 0 ? this.f12628b.length * 4 : this.f12628b.length * 8) + 8;
        if ((mo45084o_() & 1) != 1) {
            i = 0;
        }
        return length + i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            byteBuffer.put(C3927f.m57287a(this.f12629c));
            byteBuffer.put(C3927f.m57287a(this.f12630d));
        }
        C3930i.m57260b(byteBuffer, this.f12628b.length);
        for (long j : this.f12628b) {
            Long valueOf = Long.valueOf(j);
            if (mo45085n_() == 0) {
                C3930i.m57260b(byteBuffer, valueOf.longValue());
            } else {
                C3930i.m57264a(byteBuffer, valueOf.longValue());
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        if ((mo45084o_() & 1) == 1) {
            this.f12629c = C3928g.m57269m(byteBuffer);
            this.f12630d = C3928g.m57269m(byteBuffer);
        }
        int a = C7466c.m45137a(C3928g.m57280b(byteBuffer));
        this.f12628b = new long[a];
        for (int i = 0; i < a; i++) {
            if (mo45085n_() == 0) {
                this.f12628b[i] = C3928g.m57280b(byteBuffer);
            } else {
                this.f12628b[i] = C3928g.m57274h(byteBuffer);
            }
        }
    }

    /* renamed from: c */
    public String m56228c() {
        return this.f12629c;
    }

    /* renamed from: a */
    public void m56231a(String str) {
        this.f12629c = str;
    }

    /* renamed from: i */
    public String m56227i() {
        return this.f12630d;
    }

    /* renamed from: b */
    public void m56229b(String str) {
        this.f12630d = str;
    }

    /* renamed from: j */
    public long[] m56226j() {
        return this.f12628b;
    }

    /* renamed from: a */
    public void m56230a(long[] jArr) {
        this.f12628b = jArr;
    }
}
