package com.googlecode.mp4parser.p235b.p240e;

import com.googlecode.mp4parser.AbstractC7434c;
import com.googlecode.mp4parser.p228a.AbstractC7232a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.e.a */
/* loaded from: classes4.dex */
public class C7380a extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24533a = "ainf";

    /* renamed from: d */
    static final /* synthetic */ boolean f24534d = !C7380a.class.desiredAssertionStatus();

    /* renamed from: b */
    String f24535b = "";

    /* renamed from: c */
    String f24536c = "0000";

    /* renamed from: com.googlecode.mp4parser.b.e.a$a */
    /* loaded from: classes4.dex */
    public static class C7381a {

        /* renamed from: a */
        public String f24537a;

        /* renamed from: b */
        public String f24538b;

        /* renamed from: c */
        public String f24539c;

        public C7381a(String str, String str2, String str3) {
            this.f24537a = str;
            this.f24538b = str2;
            this.f24539c = str3;
        }

        public String toString() {
            return "{namespace='" + this.f24537a + "', profileLevelIdc='" + this.f24538b + "', assetId='" + this.f24539c + "'}";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C7381a aVar = (C7381a) obj;
            return this.f24539c.equals(aVar.f24539c) && this.f24537a.equals(aVar.f24537a) && this.f24538b.equals(aVar.f24538b);
        }

        public int hashCode() {
            return (((this.f24537a.hashCode() * 31) + this.f24538b.hashCode()) * 31) + this.f24539c.hashCode();
        }

        /* renamed from: a */
        public int m45501a() {
            return C3933l.m57246b(this.f24537a) + 3 + C3933l.m57246b(this.f24538b) + C3933l.m57246b(this.f24539c);
        }
    }

    public C7380a() {
        super(f24533a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return C3933l.m57246b(this.f24535b) + 9;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        if (mo45085n_() == 0) {
            byteBuffer.put(C3933l.m57248a(this.f24536c), 0, 4);
            byteBuffer.put(C3933l.m57248a(this.f24535b));
            byteBuffer.put((byte) 0);
            return;
        }
        throw new RuntimeException("Unknown ainf version " + mo45085n_());
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24536c = C3928g.m57281a(byteBuffer, 4);
        this.f24535b = C3928g.m57275g(byteBuffer);
    }

    /* renamed from: c */
    public String m45504c() {
        return this.f24535b;
    }

    /* renamed from: a */
    public void m45507a(String str) {
        this.f24535b = str;
    }

    /* renamed from: i */
    public String m45503i() {
        return this.f24536c;
    }

    /* renamed from: b */
    public void m45505b(String str) {
        if (f24534d || (str != null && str.length() == 4)) {
            this.f24536c = str;
            return;
        }
        throw new AssertionError();
    }

    @AbstractC7232a
    /* renamed from: j */
    public boolean m45502j() {
        return (mo45084o_() & 1) == 1;
    }

    @AbstractC7232a
    /* renamed from: a */
    public void m45506a(boolean z) {
        int o_ = mo45084o_();
        if (!(m45502j() ^ z)) {
            return;
        }
        if (z) {
            mo45088b(o_ | 1);
        } else {
            mo45088b(16777214 & o_);
        }
    }
}
