package com.p117c.p118a.p119a.p122c;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.AbstractC7231a;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.p117c.p118a.C3927f;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.c.a.a.c.h */
/* loaded from: classes2.dex */
public class C3870h extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11366a = "styp";

    /* renamed from: b */
    private String f11367b;

    /* renamed from: c */
    private long f11368c;

    /* renamed from: d */
    private List<String> f11369d;

    public C3870h() {
        super(f11366a);
        this.f11369d = Collections.emptyList();
    }

    public C3870h(String str, long j, List<String> list) {
        super(f11366a);
        this.f11369d = Collections.emptyList();
        this.f11367b = str;
        this.f11368c = j;
        this.f11369d = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11369d.size() * 4) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11367b = C3928g.m57269m(byteBuffer);
        this.f11368c = C3928g.m57280b(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.f11369d = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.f11369d.add(C3928g.m57269m(byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3927f.m57287a(this.f11367b));
        C3930i.m57260b(byteBuffer, this.f11368c);
        for (String str : this.f11369d) {
            byteBuffer.put(C3927f.m57287a(str));
        }
    }

    /* renamed from: a */
    public String m57581a() {
        return this.f11367b;
    }

    /* renamed from: a */
    public void m57579a(String str) {
        this.f11367b = str;
    }

    /* renamed from: a */
    public void m57580a(long j) {
        this.f11368c = j;
    }

    /* renamed from: b */
    public long m57577b() {
        return this.f11368c;
    }

    /* renamed from: c */
    public List<String> m57576c() {
        return this.f11369d;
    }

    /* renamed from: a */
    public void m57578a(List<String> list) {
        this.f11369d = list;
    }

    @AbstractC7232a
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SegmentTypeBox[");
        sb.append("majorBrand=");
        sb.append(m57581a());
        sb.append(C2794j.f5764b);
        sb.append("minorVersion=");
        sb.append(m57577b());
        for (String str : this.f11369d) {
            sb.append(C2794j.f5764b);
            sb.append("compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
