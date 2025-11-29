package com.p117c.p118a.p119a;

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

/* renamed from: com.c.a.a.s */
/* loaded from: classes2.dex */
public class C3915s extends AbstractC7231a {

    /* renamed from: a */
    public static final String f11551a = "ftyp";

    /* renamed from: b */
    private String f11552b;

    /* renamed from: c */
    private long f11553c;

    /* renamed from: d */
    private List<String> f11554d;

    public C3915s() {
        super(f11551a);
        this.f11554d = Collections.emptyList();
    }

    public C3915s(String str, long j, List<String> list) {
        super(f11551a);
        this.f11554d = Collections.emptyList();
        this.f11552b = str;
        this.f11553c = j;
        this.f11554d = list;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return (this.f11554d.size() * 4) + 8;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        this.f11552b = C3928g.m57269m(byteBuffer);
        this.f11553c = C3928g.m57280b(byteBuffer);
        int remaining = byteBuffer.remaining() / 4;
        this.f11554d = new LinkedList();
        for (int i = 0; i < remaining; i++) {
            this.f11554d.add(C3928g.m57269m(byteBuffer));
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        byteBuffer.put(C3927f.m57287a(this.f11552b));
        C3930i.m57260b(byteBuffer, this.f11553c);
        for (String str : this.f11554d) {
            byteBuffer.put(C3927f.m57287a(str));
        }
    }

    /* renamed from: a */
    public String m57321a() {
        return this.f11552b;
    }

    /* renamed from: a */
    public void m57319a(String str) {
        this.f11552b = str;
    }

    /* renamed from: a */
    public void m57320a(long j) {
        this.f11553c = j;
    }

    /* renamed from: b */
    public long m57317b() {
        return this.f11553c;
    }

    /* renamed from: c */
    public List<String> m57316c() {
        return this.f11554d;
    }

    /* renamed from: a */
    public void m57318a(List<String> list) {
        this.f11554d = list;
    }

    @AbstractC7232a
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("FileTypeBox[");
        sb.append("majorBrand=");
        sb.append(m57321a());
        sb.append(C2794j.f5764b);
        sb.append("minorVersion=");
        sb.append(m57317b());
        for (String str : this.f11554d) {
            sb.append(C2794j.f5764b);
            sb.append("compatibleBrand=");
            sb.append(str);
        }
        sb.append("]");
        return sb.toString();
    }
}
