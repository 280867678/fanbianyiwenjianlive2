package com.p117c.p118a.p119a;

import com.alipay.sdk.util.C2794j;
import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.c.a.a.b */
/* loaded from: classes2.dex */
public class C3842b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f11293a = "albm";

    /* renamed from: b */
    private String f11294b;

    /* renamed from: c */
    private String f11295c;

    /* renamed from: d */
    private int f11296d;

    public C3842b() {
        super(f11293a);
    }

    /* renamed from: a */
    public String m57694a() {
        return this.f11294b;
    }

    /* renamed from: b */
    public String m57691b() {
        return this.f11295c;
    }

    /* renamed from: c */
    public int m57689c() {
        return this.f11296d;
    }

    /* renamed from: a */
    public void m57692a(String str) {
        this.f11294b = str;
    }

    /* renamed from: b */
    public void m57690b(String str) {
        this.f11295c = str;
    }

    /* renamed from: a */
    public void m57693a(int i) {
        this.f11296d = i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int i = 1;
        int b = C3933l.m57246b(this.f11295c) + 6 + 1;
        if (this.f11296d == -1) {
            i = 0;
        }
        return b + i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f11294b = C3928g.m57270l(byteBuffer);
        this.f11295c = C3928g.m57275g(byteBuffer);
        if (byteBuffer.remaining() > 0) {
            this.f11296d = C3928g.m57276f(byteBuffer);
        } else {
            this.f11296d = -1;
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57263a(byteBuffer, this.f11294b);
        byteBuffer.put(C3933l.m57248a(this.f11295c));
        byteBuffer.put((byte) 0);
        int i = this.f11296d;
        if (i != -1) {
            C3930i.m57254d(byteBuffer, i);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AlbumBox[language=");
        sb.append(m57694a());
        sb.append(C2794j.f5764b);
        sb.append("albumTitle=");
        sb.append(m57691b());
        if (this.f11296d >= 0) {
            sb.append(";trackNumber=");
            sb.append(m57689c());
        }
        sb.append("]");
        return sb.toString();
    }
}
