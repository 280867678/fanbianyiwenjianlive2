package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.cz */
/* loaded from: classes5.dex */
public final class C16873cz {

    /* renamed from: com.xiaomi.push.cz$a */
    /* loaded from: classes5.dex */
    public static final class C16874a extends AbstractC16893dg {

        /* renamed from: a */
        private boolean f52941a;

        /* renamed from: c */
        private boolean f52943c;

        /* renamed from: e */
        private boolean f52945e;

        /* renamed from: g */
        private boolean f52947g;

        /* renamed from: b */
        private int f52942b = 0;

        /* renamed from: d */
        private boolean f52944d = false;

        /* renamed from: f */
        private int f52946f = 0;

        /* renamed from: h */
        private boolean f52948h = false;

        /* renamed from: i */
        private List<String> f52949i = Collections.emptyList();

        /* renamed from: j */
        private int f52950j = -1;

        /* renamed from: a */
        public static C16874a m21069a(byte[] bArr) {
            return (C16874a) new C16874a().m20846b(bArr);
        }

        /* renamed from: b */
        public static C16874a m21066b(C16783af afVar) {
            return new C16874a().mo20844c(afVar);
        }

        /* renamed from: a */
        public int m21074a() {
            return this.f52942b;
        }

        /* renamed from: a */
        public C16874a m21073a(int i) {
            this.f52941a = true;
            this.f52942b = i;
            return this;
        }

        /* renamed from: a */
        public C16874a mo20844c(C16783af afVar) {
            while (true) {
                int a = afVar.m21442a();
                if (a == 0) {
                    return this;
                }
                if (a == 8) {
                    m21073a(afVar.m21424i());
                } else if (a == 16) {
                    m21070a(afVar.m21428f());
                } else if (a == 24) {
                    m21067b(afVar.m21430e());
                } else if (a == 32) {
                    m21065b(afVar.m21428f());
                } else if (a == 42) {
                    m21071a(afVar.m21426g());
                } else if (!m20849a(afVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C16874a m21071a(String str) {
            if (str != null) {
                if (this.f52949i.isEmpty()) {
                    this.f52949i = new ArrayList();
                }
                this.f52949i.add(str);
                return this;
            }
            throw new NullPointerException();
        }

        /* renamed from: a */
        public C16874a m21070a(boolean z) {
            this.f52943c = true;
            this.f52944d = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC16893dg
        /* renamed from: a */
        public void mo20848a(C16842c cVar) {
            if (m21068b()) {
                cVar.m21189b(1, m21074a());
            }
            if (m21063d()) {
                cVar.m21201a(2, m21064c());
            }
            if (m21061f()) {
                cVar.m21206a(3, m21062e());
            }
            if (m21059h()) {
                cVar.m21201a(4, m21060g());
            }
            for (String str : m21058i()) {
                cVar.m21202a(5, str);
            }
        }

        /* renamed from: b */
        public C16874a m21067b(int i) {
            this.f52945e = true;
            this.f52946f = i;
            return this;
        }

        /* renamed from: b */
        public C16874a m21065b(boolean z) {
            this.f52947g = true;
            this.f52948h = z;
            return this;
        }

        /* renamed from: b */
        public boolean m21068b() {
            return this.f52941a;
        }

        /* renamed from: c */
        public boolean m21064c() {
            return this.f52944d;
        }

        /* renamed from: d */
        public boolean m21063d() {
            return this.f52943c;
        }

        /* renamed from: e */
        public int m21062e() {
            return this.f52946f;
        }

        /* renamed from: f */
        public boolean m21061f() {
            return this.f52945e;
        }

        /* renamed from: g */
        public boolean m21060g() {
            return this.f52948h;
        }

        /* renamed from: h */
        public boolean m21059h() {
            return this.f52947g;
        }

        /* renamed from: i */
        public List<String> m21058i() {
            return this.f52949i;
        }

        /* renamed from: j */
        public int m21057j() {
            return this.f52949i.size();
        }

        @Override // com.xiaomi.push.AbstractC16893dg
        /* renamed from: k */
        public int mo20843k() {
            if (this.f52950j < 0) {
                mo20842l();
            }
            return this.f52950j;
        }

        @Override // com.xiaomi.push.AbstractC16893dg
        /* renamed from: l */
        public int mo20842l() {
            int i = 0;
            int d = m21068b() ? C16842c.m21170d(1, m21074a()) + 0 : 0;
            if (m21063d()) {
                d += C16842c.m21184b(2, m21064c());
            }
            if (m21061f()) {
                d += C16842c.m21175c(3, m21062e());
            }
            if (m21059h()) {
                d += C16842c.m21184b(4, m21060g());
            }
            for (String str : m21058i()) {
                i += C16842c.m21180b(str);
            }
            int size = d + i + (m21058i().size() * 1);
            this.f52950j = size;
            return size;
        }
    }
}
