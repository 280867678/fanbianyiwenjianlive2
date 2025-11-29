package com.googlecode.mp4parser.p235b.p247j;

import com.googlecode.mp4parser.AbstractC7231a;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;
import java.util.LinkedList;
import java.util.List;

/* renamed from: com.googlecode.mp4parser.b.j.a */
/* loaded from: classes4.dex */
public class C7432a extends AbstractC7231a {

    /* renamed from: a */
    public static final String f24766a = "ftab";

    /* renamed from: b */
    List<C7433a> f24767b = new LinkedList();

    public C7432a() {
        super(f24766a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        int i = 2;
        for (C7433a aVar : this.f24767b) {
            i += aVar.m45241a();
        }
        return i;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    public void mo45217a(ByteBuffer byteBuffer) {
        int d = C3928g.m57278d(byteBuffer);
        for (int i = 0; i < d; i++) {
            C7433a aVar = new C7433a();
            aVar.m45240a(byteBuffer);
            this.f24767b.add(aVar);
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        C3930i.m57261b(byteBuffer, this.f24767b.size());
        for (C7433a aVar : this.f24767b) {
            aVar.m45239b(byteBuffer);
        }
    }

    /* renamed from: a */
    public List<C7433a> m45243a() {
        return this.f24767b;
    }

    /* renamed from: a */
    public void m45242a(List<C7433a> list) {
        this.f24767b = list;
    }

    /* renamed from: com.googlecode.mp4parser.b.j.a$a */
    /* loaded from: classes4.dex */
    public static class C7433a {

        /* renamed from: a */
        int f24768a;

        /* renamed from: b */
        String f24769b;

        public C7433a() {
        }

        public C7433a(int i, String str) {
            this.f24768a = i;
            this.f24769b = str;
        }

        /* renamed from: a */
        public void m45240a(ByteBuffer byteBuffer) {
            this.f24768a = C3928g.m57278d(byteBuffer);
            this.f24769b = C3928g.m57281a(byteBuffer, C3928g.m57276f(byteBuffer));
        }

        /* renamed from: b */
        public void m45239b(ByteBuffer byteBuffer) {
            C3930i.m57261b(byteBuffer, this.f24768a);
            C3930i.m57254d(byteBuffer, this.f24769b.length());
            byteBuffer.put(C3933l.m57248a(this.f24769b));
        }

        /* renamed from: a */
        public int m45241a() {
            return C3933l.m57246b(this.f24769b) + 3;
        }

        public String toString() {
            return "FontRecord{fontId=" + this.f24768a + ", fontname='" + this.f24769b + "'}";
        }
    }
}
