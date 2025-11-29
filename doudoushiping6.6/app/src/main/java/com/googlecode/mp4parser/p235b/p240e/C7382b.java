package com.googlecode.mp4parser.p235b.p240e;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;

/* renamed from: com.googlecode.mp4parser.b.e.b */
/* loaded from: classes4.dex */
public class C7382b extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24540a = "bloc";

    /* renamed from: b */
    String f24541b;

    /* renamed from: c */
    String f24542c;

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        return 1028L;
    }

    public C7382b() {
        super(f24540a);
        this.f24541b = "";
        this.f24542c = "";
    }

    public C7382b(String str, String str2) {
        super(f24540a);
        this.f24541b = "";
        this.f24542c = "";
        this.f24541b = str;
        this.f24542c = str2;
    }

    /* renamed from: c */
    public String m45498c() {
        return this.f24541b;
    }

    /* renamed from: a */
    public void m45500a(String str) {
        this.f24541b = str;
    }

    /* renamed from: i */
    public String m45497i() {
        return this.f24542c;
    }

    /* renamed from: b */
    public void m45499b(String str) {
        this.f24542c = str;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24541b = C3928g.m57275g(byteBuffer);
        byteBuffer.get(new byte[(256 - C3933l.m57246b(this.f24541b)) - 1]);
        this.f24542c = C3928g.m57275g(byteBuffer);
        byteBuffer.get(new byte[(256 - C3933l.m57246b(this.f24542c)) - 1]);
        byteBuffer.get(new byte[512]);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        byteBuffer.put(C3933l.m57248a(this.f24541b));
        byteBuffer.put(new byte[256 - C3933l.m57246b(this.f24541b)]);
        byteBuffer.put(C3933l.m57248a(this.f24542c));
        byteBuffer.put(new byte[256 - C3933l.m57246b(this.f24542c)]);
        byteBuffer.put(new byte[512]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7382b bVar = (C7382b) obj;
        String str = this.f24541b;
        if (str == null ? bVar.f24541b != null : !str.equals(bVar.f24541b)) {
            return false;
        }
        String str2 = this.f24542c;
        return str2 == null ? bVar.f24542c == null : str2.equals(bVar.f24542c);
    }

    public int hashCode() {
        String str = this.f24541b;
        int i = 0;
        int hashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f24542c;
        if (str2 != null) {
            i = str2.hashCode();
        }
        return hashCode + i;
    }

    public String toString() {
        return "BaseLocationBox{baseLocation='" + this.f24541b + "', purchaseLocation='" + this.f24542c + "'}";
    }
}
