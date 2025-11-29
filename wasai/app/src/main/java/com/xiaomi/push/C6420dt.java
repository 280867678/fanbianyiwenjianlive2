package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.xiaomi.push.dt */
/* loaded from: classes2.dex */
public final class C6420dt {

    /* renamed from: com.xiaomi.push.dt$a */
    /* loaded from: classes2.dex */
    public static final class C6421a extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24282a;

        /* renamed from: b */
        private boolean f24284b;

        /* renamed from: d */
        private boolean f24287d;

        /* renamed from: e */
        private boolean f24288e;

        /* renamed from: a */
        private int f24280a = 0;

        /* renamed from: c */
        private boolean f24286c = false;

        /* renamed from: b */
        private int f24283b = 0;

        /* renamed from: f */
        private boolean f24289f = false;

        /* renamed from: a */
        private List<String> f24281a = Collections.emptyList();

        /* renamed from: c */
        private int f24285c = -1;

        /* renamed from: a */
        public static C6421a m2242a(byte[] bArr) {
            return (C6421a) new C6421a().m2242a(bArr);
        }

        /* renamed from: b */
        public static C6421a m2240b(C6330b bVar) {
            return new C6421a().mo2086a(bVar);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24285c < 0) {
                mo26328b();
            }
            return this.f24285c;
        }

        /* renamed from: a */
        public C6421a m2245a(int i) {
            this.f24282a = true;
            this.f24280a = i;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6421a mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 8) {
                    m2245a(bVar.m2593c());
                } else if (a == 16) {
                    m2243a(bVar.m2607a());
                } else if (a == 24) {
                    m2241b(bVar.m2598b());
                } else if (a == 32) {
                    m2239b(bVar.m2607a());
                } else if (a == 42) {
                    m2244a(bVar.m2609a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6421a m2244a(String str) {
            if (str != null) {
                if (this.f24281a.isEmpty()) {
                    this.f24281a = new ArrayList();
                }
                this.f24281a.add(str);
                return this;
            }
            throw new NullPointerException();
        }

        /* renamed from: a */
        public C6421a m2243a(boolean z) {
            this.f24284b = true;
            this.f24286c = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public List<String> mo26326a() {
            return this.f24281a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2441b(1, m2238c());
            }
            if (m2237c()) {
                cVar.m2461a(2, mo26328b());
            }
            if (m2235d()) {
                cVar.m2471a(3, m2236d());
            }
            if (m2232f()) {
                cVar.m2461a(4, m2233e());
            }
            for (String str : mo26326a()) {
                cVar.m2463a(5, str);
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24282a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            int b = mo26326a() ? C6361c.m2442b(1, m2238c()) + 0 : 0;
            if (m2237c()) {
                b += C6361c.m2462a(2, mo26328b());
            }
            if (m2235d()) {
                b += C6361c.m2472a(3, m2236d());
            }
            if (m2232f()) {
                b += C6361c.m2462a(4, m2233e());
            }
            for (String str : mo26326a()) {
                i += C6361c.m2452a(str);
            }
            int size = b + i + (mo26326a().size() * 1);
            this.f24285c = size;
            return size;
        }

        /* renamed from: b */
        public C6421a m2241b(int i) {
            this.f24287d = true;
            this.f24283b = i;
            return this;
        }

        /* renamed from: b */
        public C6421a m2239b(boolean z) {
            this.f24288e = true;
            this.f24289f = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo26328b() {
            return this.f24286c;
        }

        /* renamed from: c */
        public int m2238c() {
            return this.f24280a;
        }

        /* renamed from: c */
        public boolean m2237c() {
            return this.f24284b;
        }

        /* renamed from: d */
        public int m2236d() {
            return this.f24283b;
        }

        /* renamed from: d */
        public boolean m2235d() {
            return this.f24287d;
        }

        /* renamed from: e */
        public int m2234e() {
            return this.f24281a.size();
        }

        /* renamed from: e */
        public boolean m2233e() {
            return this.f24289f;
        }

        /* renamed from: f */
        public boolean m2232f() {
            return this.f24288e;
        }
    }
}
