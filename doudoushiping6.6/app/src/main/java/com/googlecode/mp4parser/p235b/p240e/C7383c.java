package com.googlecode.mp4parser.p235b.p240e;

import com.googlecode.mp4parser.AbstractC7434c;
import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import com.p117c.p118a.C3933l;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: com.googlecode.mp4parser.b.e.c */
/* loaded from: classes4.dex */
public class C7383c extends AbstractC7434c {

    /* renamed from: a */
    public static final String f24543a = "cinf";

    /* renamed from: b */
    String f24544b;

    /* renamed from: c */
    String f24545c;

    /* renamed from: d */
    String f24546d;

    /* renamed from: e */
    String f24547e;

    /* renamed from: f */
    String f24548f;

    /* renamed from: o */
    Map<String, String> f24549o = new LinkedHashMap();

    /* renamed from: p */
    Map<String, String> f24550p = new LinkedHashMap();

    public C7383c() {
        super(f24543a);
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: d */
    protected long mo45215d() {
        long b = C3933l.m57246b(this.f24544b) + 1 + 4 + C3933l.m57246b(this.f24545c) + 1 + C3933l.m57246b(this.f24546d) + 1 + C3933l.m57246b(this.f24547e) + 1 + C3933l.m57246b(this.f24548f) + 1 + 1;
        for (Map.Entry<String, String> entry : this.f24549o.entrySet()) {
            b = b + C3933l.m57246b(entry.getKey()) + 1 + C3933l.m57246b(entry.getValue()) + 1;
        }
        long j = b + 1;
        for (Map.Entry<String, String> entry2 : this.f24550p.entrySet()) {
            j = j + C3933l.m57246b(entry2.getKey()) + 1 + C3933l.m57246b(entry2.getValue()) + 1;
        }
        return j;
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: b */
    protected void mo45216b(ByteBuffer byteBuffer) {
        m45237g(byteBuffer);
        C3930i.m57255c(byteBuffer, this.f24544b);
        C3930i.m57255c(byteBuffer, this.f24545c);
        C3930i.m57255c(byteBuffer, this.f24546d);
        C3930i.m57255c(byteBuffer, this.f24547e);
        C3930i.m57255c(byteBuffer, this.f24548f);
        C3930i.m57254d(byteBuffer, this.f24549o.size());
        for (Map.Entry<String, String> entry : this.f24549o.entrySet()) {
            C3930i.m57255c(byteBuffer, entry.getKey());
            C3930i.m57255c(byteBuffer, entry.getValue());
        }
        C3930i.m57254d(byteBuffer, this.f24550p.size());
        for (Map.Entry<String, String> entry2 : this.f24550p.entrySet()) {
            C3930i.m57255c(byteBuffer, entry2.getKey());
            C3930i.m57255c(byteBuffer, entry2.getValue());
        }
    }

    @Override // com.googlecode.mp4parser.AbstractC7231a
    /* renamed from: a */
    protected void mo45217a(ByteBuffer byteBuffer) {
        m45238f(byteBuffer);
        this.f24544b = C3928g.m57275g(byteBuffer);
        this.f24545c = C3928g.m57275g(byteBuffer);
        this.f24546d = C3928g.m57275g(byteBuffer);
        this.f24547e = C3928g.m57275g(byteBuffer);
        this.f24548f = C3928g.m57275g(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        while (true) {
            f--;
            if (f <= 0) {
                break;
            }
            this.f24549o.put(C3928g.m57275g(byteBuffer), C3928g.m57275g(byteBuffer));
        }
        int f2 = C3928g.m57276f(byteBuffer);
        while (true) {
            f2--;
            if (f2 > 0) {
                this.f24550p.put(C3928g.m57275g(byteBuffer), C3928g.m57275g(byteBuffer));
            } else {
                return;
            }
        }
    }

    /* renamed from: com.googlecode.mp4parser.b.e.c$a */
    /* loaded from: classes4.dex */
    public static class C7384a {

        /* renamed from: a */
        String f24551a;

        /* renamed from: b */
        String f24552b;

        public C7384a(String str, String str2) {
            this.f24551a = str;
            this.f24552b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C7384a aVar = (C7384a) obj;
            String str = this.f24551a;
            if (str == null ? aVar.f24551a != null : !str.equals(aVar.f24551a)) {
                return false;
            }
            String str2 = this.f24552b;
            return str2 == null ? aVar.f24552b == null : str2.equals(aVar.f24552b);
        }

        public int hashCode() {
            String str = this.f24551a;
            int i = 0;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            String str2 = this.f24552b;
            if (str2 != null) {
                i = str2.hashCode();
            }
            return hashCode + i;
        }
    }

    /* renamed from: c */
    public String m45492c() {
        return this.f24544b;
    }

    /* renamed from: a */
    public void m45496a(String str) {
        this.f24544b = str;
    }

    /* renamed from: i */
    public String m45488i() {
        return this.f24545c;
    }

    /* renamed from: b */
    public void m45494b(String str) {
        this.f24545c = str;
    }

    /* renamed from: j */
    public String m45487j() {
        return this.f24546d;
    }

    /* renamed from: c */
    public void m45491c(String str) {
        this.f24546d = str;
    }

    /* renamed from: k */
    public String m45486k() {
        return this.f24547e;
    }

    /* renamed from: d */
    public void m45490d(String str) {
        this.f24547e = str;
    }

    /* renamed from: l */
    public String m45485l() {
        return this.f24548f;
    }

    /* renamed from: e */
    public void m45489e(String str) {
        this.f24548f = str;
    }

    /* renamed from: m */
    public Map<String, String> m45484m() {
        return this.f24549o;
    }

    /* renamed from: a */
    public void m45495a(Map<String, String> map) {
        this.f24549o = map;
    }

    /* renamed from: n */
    public Map<String, String> m45483n() {
        return this.f24550p;
    }

    /* renamed from: b */
    public void m45493b(Map<String, String> map) {
        this.f24550p = map;
    }
}
