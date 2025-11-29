package com.xiaomi.push;

/* renamed from: com.xiaomi.push.du */
/* loaded from: classes2.dex */
public final class C6422du {

    /* renamed from: com.xiaomi.push.du$a */
    /* loaded from: classes2.dex */
    public static final class C6423a extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24293a;

        /* renamed from: b */
        private boolean f24296b;

        /* renamed from: c */
        private boolean f24299c;

        /* renamed from: d */
        private boolean f24302d;

        /* renamed from: e */
        private boolean f24305e;

        /* renamed from: f */
        private boolean f24307f;

        /* renamed from: g */
        private boolean f24308g;

        /* renamed from: h */
        private boolean f24309h;

        /* renamed from: i */
        private boolean f24310i;

        /* renamed from: j */
        private boolean f24311j;

        /* renamed from: k */
        private boolean f24312k;

        /* renamed from: a */
        private int f24290a = 0;

        /* renamed from: a */
        private long f24291a = 0;

        /* renamed from: a */
        private String f24292a = "";

        /* renamed from: b */
        private String f24295b = "";

        /* renamed from: c */
        private String f24298c = "";

        /* renamed from: d */
        private String f24301d = "";

        /* renamed from: e */
        private String f24304e = "";

        /* renamed from: b */
        private int f24294b = 1;

        /* renamed from: c */
        private int f24297c = 0;

        /* renamed from: d */
        private int f24300d = 0;

        /* renamed from: f */
        private String f24306f = "";

        /* renamed from: e */
        private int f24303e = -1;

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24303e < 0) {
                mo26328b();
            }
            return this.f24303e;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public long mo26326a() {
            return this.f24291a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6423a mo26326a() {
            this.f24307f = false;
            this.f24301d = "";
            return this;
        }

        /* renamed from: a */
        public C6423a m2231a(int i) {
            this.f24293a = true;
            this.f24290a = i;
            return this;
        }

        /* renamed from: a */
        public C6423a m2230a(long j) {
            this.f24296b = true;
            this.f24291a = j;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6423a mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                switch (a) {
                    case 0:
                        return this;
                    case 8:
                        m2231a(bVar.m2598b());
                        break;
                    case 16:
                        m2230a(bVar.m2597b());
                        break;
                    case 26:
                        m2229a(bVar.m2609a());
                        break;
                    case 34:
                        m2227b(bVar.m2609a());
                        break;
                    case 42:
                        m2222c(bVar.m2609a());
                        break;
                    case 50:
                        m2217d(bVar.m2609a());
                        break;
                    case 58:
                        m2213e(bVar.m2609a());
                        break;
                    case 64:
                        m2228b(bVar.m2598b());
                        break;
                    case 72:
                        m2223c(bVar.m2598b());
                        break;
                    case 80:
                        m2218d(bVar.m2598b());
                        break;
                    case 90:
                        m2209f(bVar.m2609a());
                        break;
                    default:
                        if (m2085a(bVar, a)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }

        /* renamed from: a */
        public C6423a m2229a(String str) {
            this.f24299c = true;
            this.f24292a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public String mo26326a() {
            return this.f24292a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2471a(1, m2226c());
            }
            if (mo26328b()) {
                cVar.m2439b(2, mo26326a());
            }
            if (m2224c()) {
                cVar.m2463a(3, mo26326a());
            }
            if (m2219d()) {
                cVar.m2463a(4, mo26328b());
            }
            if (m2214e()) {
                cVar.m2463a(5, m2225c());
            }
            if (m2210f()) {
                cVar.m2463a(6, m2220d());
            }
            if (m2208g()) {
                cVar.m2463a(7, m2215e());
            }
            if (m2207h()) {
                cVar.m2471a(8, m2221d());
            }
            if (m2206i()) {
                cVar.m2471a(9, m2216e());
            }
            if (m2205j()) {
                cVar.m2471a(10, m2212f());
            }
            if (m2204k()) {
                cVar.m2463a(11, m2211f());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24293a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2472a(1, m2226c());
            }
            if (mo26328b()) {
                i += C6361c.m2440b(2, mo26326a());
            }
            if (m2224c()) {
                i += C6361c.m2464a(3, mo26326a());
            }
            if (m2219d()) {
                i += C6361c.m2464a(4, mo26328b());
            }
            if (m2214e()) {
                i += C6361c.m2464a(5, m2225c());
            }
            if (m2210f()) {
                i += C6361c.m2464a(6, m2220d());
            }
            if (m2208g()) {
                i += C6361c.m2464a(7, m2215e());
            }
            if (m2207h()) {
                i += C6361c.m2472a(8, m2221d());
            }
            if (m2206i()) {
                i += C6361c.m2472a(9, m2216e());
            }
            if (m2205j()) {
                i += C6361c.m2472a(10, m2212f());
            }
            if (m2204k()) {
                i += C6361c.m2464a(11, m2211f());
            }
            this.f24303e = i;
            return i;
        }

        /* renamed from: b */
        public C6423a m2228b(int i) {
            this.f24309h = true;
            this.f24294b = i;
            return this;
        }

        /* renamed from: b */
        public C6423a m2227b(String str) {
            this.f24302d = true;
            this.f24295b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24295b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24296b;
        }

        /* renamed from: c */
        public int m2226c() {
            return this.f24290a;
        }

        /* renamed from: c */
        public C6423a m2223c(int i) {
            this.f24310i = true;
            this.f24297c = i;
            return this;
        }

        /* renamed from: c */
        public C6423a m2222c(String str) {
            this.f24305e = true;
            this.f24298c = str;
            return this;
        }

        /* renamed from: c */
        public String m2225c() {
            return this.f24298c;
        }

        /* renamed from: c */
        public boolean m2224c() {
            return this.f24299c;
        }

        /* renamed from: d */
        public int m2221d() {
            return this.f24294b;
        }

        /* renamed from: d */
        public C6423a m2218d(int i) {
            this.f24311j = true;
            this.f24300d = i;
            return this;
        }

        /* renamed from: d */
        public C6423a m2217d(String str) {
            this.f24307f = true;
            this.f24301d = str;
            return this;
        }

        /* renamed from: d */
        public String m2220d() {
            return this.f24301d;
        }

        /* renamed from: d */
        public boolean m2219d() {
            return this.f24302d;
        }

        /* renamed from: e */
        public int m2216e() {
            return this.f24297c;
        }

        /* renamed from: e */
        public C6423a m2213e(String str) {
            this.f24308g = true;
            this.f24304e = str;
            return this;
        }

        /* renamed from: e */
        public String m2215e() {
            return this.f24304e;
        }

        /* renamed from: e */
        public boolean m2214e() {
            return this.f24305e;
        }

        /* renamed from: f */
        public int m2212f() {
            return this.f24300d;
        }

        /* renamed from: f */
        public C6423a m2209f(String str) {
            this.f24312k = true;
            this.f24306f = str;
            return this;
        }

        /* renamed from: f */
        public String m2211f() {
            return this.f24306f;
        }

        /* renamed from: f */
        public boolean m2210f() {
            return this.f24307f;
        }

        /* renamed from: g */
        public boolean m2208g() {
            return this.f24308g;
        }

        /* renamed from: h */
        public boolean m2207h() {
            return this.f24309h;
        }

        /* renamed from: i */
        public boolean m2206i() {
            return this.f24310i;
        }

        /* renamed from: j */
        public boolean m2205j() {
            return this.f24311j;
        }

        /* renamed from: k */
        public boolean m2204k() {
            return this.f24312k;
        }
    }

    /* renamed from: com.xiaomi.push.du$b */
    /* loaded from: classes2.dex */
    public static final class C6424b extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24314a;

        /* renamed from: c */
        private boolean f24318c;

        /* renamed from: d */
        private boolean f24320d;

        /* renamed from: e */
        private boolean f24321e;

        /* renamed from: b */
        private boolean f24316b = false;

        /* renamed from: a */
        private int f24313a = 0;

        /* renamed from: b */
        private int f24315b = 0;

        /* renamed from: c */
        private int f24317c = 0;

        /* renamed from: d */
        private int f24319d = -1;

        /* renamed from: a */
        public static C6424b m2201a(byte[] bArr) {
            return (C6424b) new C6424b().m2201a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24319d < 0) {
                mo26328b();
            }
            return this.f24319d;
        }

        /* renamed from: a */
        public C6424b m2203a(int i) {
            this.f24318c = true;
            this.f24313a = i;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6424b mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 8) {
                    m2202a(bVar.m2607a());
                } else if (a == 24) {
                    m2203a(bVar.m2598b());
                } else if (a == 32) {
                    m2200b(bVar.m2598b());
                } else if (a == 40) {
                    m2197c(bVar.m2598b());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6424b m2202a(boolean z) {
            this.f24314a = true;
            this.f24316b = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26328b()) {
                cVar.m2461a(1, mo26326a());
            }
            if (m2198c()) {
                cVar.m2471a(3, m2199c());
            }
            if (m2195d()) {
                cVar.m2471a(4, m2196d());
            }
            if (m2193e()) {
                cVar.m2471a(5, m2194e());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26326a() {
            return this.f24316b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26328b()) {
                i = 0 + C6361c.m2462a(1, mo26326a());
            }
            if (m2198c()) {
                i += C6361c.m2472a(3, m2199c());
            }
            if (m2195d()) {
                i += C6361c.m2472a(4, m2196d());
            }
            if (m2193e()) {
                i += C6361c.m2472a(5, m2194e());
            }
            this.f24319d = i;
            return i;
        }

        /* renamed from: b */
        public C6424b m2200b(int i) {
            this.f24320d = true;
            this.f24315b = i;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo26328b() {
            return this.f24314a;
        }

        /* renamed from: c */
        public int m2199c() {
            return this.f24313a;
        }

        /* renamed from: c */
        public C6424b m2197c(int i) {
            this.f24321e = true;
            this.f24317c = i;
            return this;
        }

        /* renamed from: c */
        public boolean m2198c() {
            return this.f24318c;
        }

        /* renamed from: d */
        public int m2196d() {
            return this.f24315b;
        }

        /* renamed from: d */
        public boolean m2195d() {
            return this.f24320d;
        }

        /* renamed from: e */
        public int m2194e() {
            return this.f24317c;
        }

        /* renamed from: e */
        public boolean m2193e() {
            return this.f24321e;
        }
    }

    /* renamed from: com.xiaomi.push.du$c */
    /* loaded from: classes2.dex */
    public static final class C6425c extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24324a;

        /* renamed from: b */
        private boolean f24326b;

        /* renamed from: c */
        private boolean f24328c;

        /* renamed from: d */
        private boolean f24330d;

        /* renamed from: e */
        private boolean f24332e;

        /* renamed from: f */
        private boolean f24334f;

        /* renamed from: a */
        private String f24323a = "";

        /* renamed from: b */
        private String f24325b = "";

        /* renamed from: c */
        private String f24327c = "";

        /* renamed from: d */
        private String f24329d = "";

        /* renamed from: e */
        private String f24331e = "";

        /* renamed from: f */
        private String f24333f = "";

        /* renamed from: a */
        private int f24322a = -1;

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24322a < 0) {
                mo26328b();
            }
            return this.f24322a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6425c mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2192a(bVar.m2609a());
                } else if (a == 18) {
                    m2191b(bVar.m2609a());
                } else if (a == 26) {
                    m2188c(bVar.m2609a());
                } else if (a == 34) {
                    m2185d(bVar.m2609a());
                } else if (a == 42) {
                    m2182e(bVar.m2609a());
                } else if (a == 50) {
                    m2179f(bVar.m2609a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6425c m2192a(String str) {
            this.f24324a = true;
            this.f24323a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public String mo26326a() {
            return this.f24323a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2463a(1, mo26326a());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26328b());
            }
            if (m2189c()) {
                cVar.m2463a(3, m2190c());
            }
            if (m2186d()) {
                cVar.m2463a(4, m2187d());
            }
            if (m2183e()) {
                cVar.m2463a(5, m2184e());
            }
            if (m2180f()) {
                cVar.m2463a(6, m2181f());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24324a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2464a(1, mo26326a());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26328b());
            }
            if (m2189c()) {
                i += C6361c.m2464a(3, m2190c());
            }
            if (m2186d()) {
                i += C6361c.m2464a(4, m2187d());
            }
            if (m2183e()) {
                i += C6361c.m2464a(5, m2184e());
            }
            if (m2180f()) {
                i += C6361c.m2464a(6, m2181f());
            }
            this.f24322a = i;
            return i;
        }

        /* renamed from: b */
        public C6425c m2191b(String str) {
            this.f24326b = true;
            this.f24325b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24325b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24326b;
        }

        /* renamed from: c */
        public C6425c m2188c(String str) {
            this.f24328c = true;
            this.f24327c = str;
            return this;
        }

        /* renamed from: c */
        public String m2190c() {
            return this.f24327c;
        }

        /* renamed from: c */
        public boolean m2189c() {
            return this.f24328c;
        }

        /* renamed from: d */
        public C6425c m2185d(String str) {
            this.f24330d = true;
            this.f24329d = str;
            return this;
        }

        /* renamed from: d */
        public String m2187d() {
            return this.f24329d;
        }

        /* renamed from: d */
        public boolean m2186d() {
            return this.f24330d;
        }

        /* renamed from: e */
        public C6425c m2182e(String str) {
            this.f24332e = true;
            this.f24331e = str;
            return this;
        }

        /* renamed from: e */
        public String m2184e() {
            return this.f24331e;
        }

        /* renamed from: e */
        public boolean m2183e() {
            return this.f24332e;
        }

        /* renamed from: f */
        public C6425c m2179f(String str) {
            this.f24334f = true;
            this.f24333f = str;
            return this;
        }

        /* renamed from: f */
        public String m2181f() {
            return this.f24333f;
        }

        /* renamed from: f */
        public boolean m2180f() {
            return this.f24334f;
        }
    }

    /* renamed from: com.xiaomi.push.du$d */
    /* loaded from: classes2.dex */
    public static final class C6426d extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24337a;

        /* renamed from: c */
        private boolean f24341c;

        /* renamed from: d */
        private boolean f24342d;

        /* renamed from: e */
        private boolean f24343e;

        /* renamed from: b */
        private boolean f24339b = false;

        /* renamed from: a */
        private String f24336a = "";

        /* renamed from: b */
        private String f24338b = "";

        /* renamed from: c */
        private String f24340c = "";

        /* renamed from: a */
        private int f24335a = -1;

        /* renamed from: a */
        public static C6426d m2176a(byte[] bArr) {
            return (C6426d) new C6426d().m2176a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24335a < 0) {
                mo26328b();
            }
            return this.f24335a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6426d mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 8) {
                    m2177a(bVar.m2607a());
                } else if (a == 18) {
                    m2178a(bVar.m2609a());
                } else if (a == 26) {
                    m2175b(bVar.m2609a());
                } else if (a == 34) {
                    m2172c(bVar.m2609a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6426d m2178a(String str) {
            this.f24341c = true;
            this.f24336a = str;
            return this;
        }

        /* renamed from: a */
        public C6426d m2177a(boolean z) {
            this.f24337a = true;
            this.f24339b = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public String mo26326a() {
            return this.f24336a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26328b()) {
                cVar.m2461a(1, mo26326a());
            }
            if (m2173c()) {
                cVar.m2463a(2, mo26326a());
            }
            if (m2171d()) {
                cVar.m2463a(3, mo26328b());
            }
            if (m2170e()) {
                cVar.m2463a(4, m2174c());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24339b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26328b()) {
                i = 0 + C6361c.m2462a(1, mo26326a());
            }
            if (m2173c()) {
                i += C6361c.m2464a(2, mo26326a());
            }
            if (m2171d()) {
                i += C6361c.m2464a(3, mo26328b());
            }
            if (m2170e()) {
                i += C6361c.m2464a(4, m2174c());
            }
            this.f24335a = i;
            return i;
        }

        /* renamed from: b */
        public C6426d m2175b(String str) {
            this.f24342d = true;
            this.f24338b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24338b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24337a;
        }

        /* renamed from: c */
        public C6426d m2172c(String str) {
            this.f24343e = true;
            this.f24340c = str;
            return this;
        }

        /* renamed from: c */
        public String m2174c() {
            return this.f24340c;
        }

        /* renamed from: c */
        public boolean m2173c() {
            return this.f24341c;
        }

        /* renamed from: d */
        public boolean m2171d() {
            return this.f24342d;
        }

        /* renamed from: e */
        public boolean m2170e() {
            return this.f24343e;
        }
    }

    /* renamed from: com.xiaomi.push.du$e */
    /* loaded from: classes2.dex */
    public static final class C6427e extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24347a;

        /* renamed from: b */
        private boolean f24350b;

        /* renamed from: c */
        private boolean f24353c;

        /* renamed from: d */
        private boolean f24356d;

        /* renamed from: e */
        private boolean f24358e;

        /* renamed from: f */
        private boolean f24360f;

        /* renamed from: g */
        private boolean f24361g;

        /* renamed from: h */
        private boolean f24362h;

        /* renamed from: i */
        private boolean f24363i;

        /* renamed from: j */
        private boolean f24364j;

        /* renamed from: a */
        private int f24344a = 0;

        /* renamed from: a */
        private String f24346a = "";

        /* renamed from: b */
        private String f24349b = "";

        /* renamed from: c */
        private String f24352c = "";

        /* renamed from: b */
        private int f24348b = 0;

        /* renamed from: d */
        private String f24355d = "";

        /* renamed from: e */
        private String f24357e = "";

        /* renamed from: f */
        private String f24359f = "";

        /* renamed from: a */
        private C6424b f24345a = null;

        /* renamed from: c */
        private int f24351c = 0;

        /* renamed from: d */
        private int f24354d = -1;

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24354d < 0) {
                mo26328b();
            }
            return this.f24354d;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public C6424b mo26326a() {
            return this.f24345a;
        }

        /* renamed from: a */
        public C6427e m2169a(int i) {
            this.f24347a = true;
            this.f24344a = i;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6427e mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                switch (a) {
                    case 0:
                        return this;
                    case 8:
                        m2169a(bVar.m2593c());
                        break;
                    case 18:
                        m2167a(bVar.m2609a());
                        break;
                    case 26:
                        m2165b(bVar.m2609a());
                        break;
                    case 34:
                        m2160c(bVar.m2609a());
                        break;
                    case 40:
                        m2166b(bVar.m2598b());
                        break;
                    case 50:
                        m2156d(bVar.m2609a());
                        break;
                    case 58:
                        m2152e(bVar.m2609a());
                        break;
                    case 66:
                        m2149f(bVar.m2609a());
                        break;
                    case 74:
                        C6424b bVar2 = new C6424b();
                        bVar.m2602a(bVar2);
                        m2168a(bVar2);
                        break;
                    case 80:
                        m2161c(bVar.m2598b());
                        break;
                    default:
                        if (m2085a(bVar, a)) {
                            break;
                        } else {
                            return this;
                        }
                }
            }
        }

        /* renamed from: a */
        public C6427e m2168a(C6424b bVar) {
            if (bVar != null) {
                this.f24363i = true;
                this.f24345a = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        /* renamed from: a */
        public C6427e m2167a(String str) {
            this.f24350b = true;
            this.f24346a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public String mo26326a() {
            return this.f24346a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2441b(1, m2164c());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26326a());
            }
            if (m2162c()) {
                cVar.m2463a(3, mo26328b());
            }
            if (m2157d()) {
                cVar.m2463a(4, m2163c());
            }
            if (m2153e()) {
                cVar.m2471a(5, m2159d());
            }
            if (m2150f()) {
                cVar.m2463a(6, m2158d());
            }
            if (m2148g()) {
                cVar.m2463a(7, m2154e());
            }
            if (m2147h()) {
                cVar.m2463a(8, m2151f());
            }
            if (m2146i()) {
                cVar.m2465a(9, (AbstractC6439e) mo26326a());
            }
            if (m2145j()) {
                cVar.m2471a(10, m2155e());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26326a() {
            return this.f24347a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2442b(1, m2164c());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26326a());
            }
            if (m2162c()) {
                i += C6361c.m2464a(3, mo26328b());
            }
            if (m2157d()) {
                i += C6361c.m2464a(4, m2163c());
            }
            if (m2153e()) {
                i += C6361c.m2472a(5, m2159d());
            }
            if (m2150f()) {
                i += C6361c.m2464a(6, m2158d());
            }
            if (m2148g()) {
                i += C6361c.m2464a(7, m2154e());
            }
            if (m2147h()) {
                i += C6361c.m2464a(8, m2151f());
            }
            if (m2146i()) {
                i += C6361c.m2466a(9, (AbstractC6439e) mo26326a());
            }
            if (m2145j()) {
                i += C6361c.m2472a(10, m2155e());
            }
            this.f24354d = i;
            return i;
        }

        /* renamed from: b */
        public C6427e m2166b(int i) {
            this.f24358e = true;
            this.f24348b = i;
            return this;
        }

        /* renamed from: b */
        public C6427e m2165b(String str) {
            this.f24353c = true;
            this.f24349b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24349b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24350b;
        }

        /* renamed from: c */
        public int m2164c() {
            return this.f24344a;
        }

        /* renamed from: c */
        public C6427e m2161c(int i) {
            this.f24364j = true;
            this.f24351c = i;
            return this;
        }

        /* renamed from: c */
        public C6427e m2160c(String str) {
            this.f24356d = true;
            this.f24352c = str;
            return this;
        }

        /* renamed from: c */
        public String m2163c() {
            return this.f24352c;
        }

        /* renamed from: c */
        public boolean m2162c() {
            return this.f24353c;
        }

        /* renamed from: d */
        public int m2159d() {
            return this.f24348b;
        }

        /* renamed from: d */
        public C6427e m2156d(String str) {
            this.f24360f = true;
            this.f24355d = str;
            return this;
        }

        /* renamed from: d */
        public String m2158d() {
            return this.f24355d;
        }

        /* renamed from: d */
        public boolean m2157d() {
            return this.f24356d;
        }

        /* renamed from: e */
        public int m2155e() {
            return this.f24351c;
        }

        /* renamed from: e */
        public C6427e m2152e(String str) {
            this.f24361g = true;
            this.f24357e = str;
            return this;
        }

        /* renamed from: e */
        public String m2154e() {
            return this.f24357e;
        }

        /* renamed from: e */
        public boolean m2153e() {
            return this.f24358e;
        }

        /* renamed from: f */
        public C6427e m2149f(String str) {
            this.f24362h = true;
            this.f24359f = str;
            return this;
        }

        /* renamed from: f */
        public String m2151f() {
            return this.f24359f;
        }

        /* renamed from: f */
        public boolean m2150f() {
            return this.f24360f;
        }

        /* renamed from: g */
        public boolean m2148g() {
            return this.f24361g;
        }

        /* renamed from: h */
        public boolean m2147h() {
            return this.f24362h;
        }

        /* renamed from: i */
        public boolean m2146i() {
            return this.f24363i;
        }

        /* renamed from: j */
        public boolean m2145j() {
            return this.f24364j;
        }
    }

    /* renamed from: com.xiaomi.push.du$f */
    /* loaded from: classes2.dex */
    public static final class C6428f extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24368a;

        /* renamed from: b */
        private boolean f24370b;

        /* renamed from: c */
        private boolean f24371c;

        /* renamed from: a */
        private String f24367a = "";

        /* renamed from: b */
        private String f24369b = "";

        /* renamed from: a */
        private C6424b f24366a = null;

        /* renamed from: a */
        private int f24365a = -1;

        /* renamed from: a */
        public static C6428f m2142a(byte[] bArr) {
            return (C6428f) new C6428f().m2142a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24365a < 0) {
                mo26328b();
            }
            return this.f24365a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public C6424b mo26326a() {
            return this.f24366a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6428f mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2143a(bVar.m2609a());
                } else if (a == 18) {
                    m2141b(bVar.m2609a());
                } else if (a == 26) {
                    C6424b bVar2 = new C6424b();
                    bVar.m2602a(bVar2);
                    m2144a(bVar2);
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6428f m2144a(C6424b bVar) {
            if (bVar != null) {
                this.f24371c = true;
                this.f24366a = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        /* renamed from: a */
        public C6428f m2143a(String str) {
            this.f24368a = true;
            this.f24367a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public String mo26326a() {
            return this.f24367a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2463a(1, mo26326a());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26328b());
            }
            if (m2140c()) {
                cVar.m2465a(3, (AbstractC6439e) mo26326a());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26326a() {
            return this.f24368a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2464a(1, mo26326a());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26328b());
            }
            if (m2140c()) {
                i += C6361c.m2466a(3, (AbstractC6439e) mo26326a());
            }
            this.f24365a = i;
            return i;
        }

        /* renamed from: b */
        public C6428f m2141b(String str) {
            this.f24370b = true;
            this.f24369b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24369b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24370b;
        }

        /* renamed from: c */
        public boolean m2140c() {
            return this.f24371c;
        }
    }

    /* renamed from: com.xiaomi.push.du$g */
    /* loaded from: classes2.dex */
    public static final class C6429g extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24374a;

        /* renamed from: b */
        private boolean f24376b;

        /* renamed from: c */
        private boolean f24378c;

        /* renamed from: a */
        private String f24373a = "";

        /* renamed from: b */
        private String f24375b = "";

        /* renamed from: c */
        private String f24377c = "";

        /* renamed from: a */
        private int f24372a = -1;

        /* renamed from: a */
        public static C6429g m2138a(byte[] bArr) {
            return (C6429g) new C6429g().m2138a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24372a < 0) {
                mo26328b();
            }
            return this.f24372a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6429g mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2139a(bVar.m2609a());
                } else if (a == 18) {
                    m2137b(bVar.m2609a());
                } else if (a == 26) {
                    m2134c(bVar.m2609a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6429g m2139a(String str) {
            this.f24374a = true;
            this.f24373a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public String mo26326a() {
            return this.f24373a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2463a(1, mo26326a());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26328b());
            }
            if (m2135c()) {
                cVar.m2463a(3, m2136c());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24374a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2464a(1, mo26326a());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26328b());
            }
            if (m2135c()) {
                i += C6361c.m2464a(3, m2136c());
            }
            this.f24372a = i;
            return i;
        }

        /* renamed from: b */
        public C6429g m2137b(String str) {
            this.f24376b = true;
            this.f24375b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public String mo26328b() {
            return this.f24375b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public boolean mo26328b() {
            return this.f24376b;
        }

        /* renamed from: c */
        public C6429g m2134c(String str) {
            this.f24378c = true;
            this.f24377c = str;
            return this;
        }

        /* renamed from: c */
        public String m2136c() {
            return this.f24377c;
        }

        /* renamed from: c */
        public boolean m2135c() {
            return this.f24378c;
        }
    }

    /* renamed from: com.xiaomi.push.du$h */
    /* loaded from: classes2.dex */
    public static final class C6430h extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24381a;

        /* renamed from: b */
        private boolean f24383b;

        /* renamed from: a */
        private int f24379a = 0;

        /* renamed from: a */
        private String f24380a = "";

        /* renamed from: b */
        private int f24382b = -1;

        /* renamed from: a */
        public static C6430h m2131a(byte[] bArr) {
            return (C6430h) new C6430h().m2131a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24382b < 0) {
                mo26328b();
            }
            return this.f24382b;
        }

        /* renamed from: a */
        public C6430h m2133a(int i) {
            this.f24381a = true;
            this.f24379a = i;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6430h mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 8) {
                    m2133a(bVar.m2598b());
                } else if (a == 18) {
                    m2132a(bVar.m2609a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6430h m2132a(String str) {
            this.f24383b = true;
            this.f24380a = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public String mo26326a() {
            return this.f24380a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2471a(1, m2130c());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26326a());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24381a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2472a(1, m2130c());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26326a());
            }
            this.f24382b = i;
            return i;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo26328b() {
            return this.f24383b;
        }

        /* renamed from: c */
        public int m2130c() {
            return this.f24379a;
        }
    }

    /* renamed from: com.xiaomi.push.du$i */
    /* loaded from: classes2.dex */
    public static final class C6431i extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24386a;

        /* renamed from: a */
        private C6293a f24385a = C6293a.f23975a;

        /* renamed from: a */
        private int f24384a = -1;

        /* renamed from: a */
        public static C6431i m2128a(byte[] bArr) {
            return (C6431i) new C6431i().m2128a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24384a < 0) {
                mo26328b();
            }
            return this.f24384a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public C6293a mo26326a() {
            return this.f24385a;
        }

        /* renamed from: a */
        public C6431i m2129a(C6293a aVar) {
            this.f24386a = true;
            this.f24385a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6431i mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2129a(bVar.m2610a());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2467a(1, mo26326a());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public boolean mo26326a() {
            return this.f24386a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2468a(1, mo26326a());
            }
            this.f24384a = i;
            return i;
        }
    }

    /* renamed from: com.xiaomi.push.du$j */
    /* loaded from: classes2.dex */
    public static final class C6432j extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24390a;

        /* renamed from: b */
        private boolean f24391b;

        /* renamed from: a */
        private C6293a f24388a = C6293a.f23975a;

        /* renamed from: a */
        private C6424b f24389a = null;

        /* renamed from: a */
        private int f24387a = -1;

        /* renamed from: a */
        public static C6432j m2125a(byte[] bArr) {
            return (C6432j) new C6432j().m2125a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24387a < 0) {
                mo26328b();
            }
            return this.f24387a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public C6293a mo26326a() {
            return this.f24388a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6424b mo26326a() {
            return this.f24389a;
        }

        /* renamed from: a */
        public C6432j m2127a(C6293a aVar) {
            this.f24390a = true;
            this.f24388a = aVar;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6432j mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2127a(bVar.m2610a());
                } else if (a == 18) {
                    C6424b bVar2 = new C6424b();
                    bVar.m2602a(bVar2);
                    m2126a(bVar2);
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6432j m2126a(C6424b bVar) {
            if (bVar != null) {
                this.f24391b = true;
                this.f24389a = bVar;
                return this;
            }
            throw new NullPointerException();
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2467a(1, mo26326a());
            }
            if (mo26328b()) {
                cVar.m2465a(2, (AbstractC6439e) mo26326a());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26326a() {
            return this.f24390a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2468a(1, mo26326a());
            }
            if (mo26328b()) {
                i += C6361c.m2466a(2, (AbstractC6439e) mo26326a());
            }
            this.f24387a = i;
            return i;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo26328b() {
            return this.f24391b;
        }
    }

    /* renamed from: com.xiaomi.push.du$k */
    /* loaded from: classes2.dex */
    public static final class C6433k extends AbstractC6439e {

        /* renamed from: a */
        private boolean f24395a;

        /* renamed from: b */
        private boolean f24399b;

        /* renamed from: c */
        private boolean f24400c;

        /* renamed from: d */
        private boolean f24401d;

        /* renamed from: e */
        private boolean f24402e;

        /* renamed from: g */
        private boolean f24404g;

        /* renamed from: a */
        private String f24394a = "";

        /* renamed from: b */
        private String f24398b = "";

        /* renamed from: a */
        private long f24393a = 0;

        /* renamed from: b */
        private long f24397b = 0;

        /* renamed from: f */
        private boolean f24403f = false;

        /* renamed from: a */
        private int f24392a = 0;

        /* renamed from: b */
        private int f24396b = -1;

        /* renamed from: a */
        public static C6433k m2120a(byte[] bArr) {
            return (C6433k) new C6433k().m2120a(bArr);
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public int mo26326a() {
            if (this.f24396b < 0) {
                mo26328b();
            }
            return this.f24396b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public long mo26326a() {
            return this.f24393a;
        }

        /* renamed from: a */
        public C6433k m2124a(int i) {
            this.f24404g = true;
            this.f24392a = i;
            return this;
        }

        /* renamed from: a */
        public C6433k m2123a(long j) {
            this.f24400c = true;
            this.f24393a = j;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public C6433k mo2086a(C6330b bVar) {
            while (true) {
                int a = bVar.m2612a();
                if (a == 0) {
                    return this;
                }
                if (a == 10) {
                    m2122a(bVar.m2609a());
                } else if (a == 18) {
                    m2118b(bVar.m2609a());
                } else if (a == 24) {
                    m2123a(bVar.m2611a());
                } else if (a == 32) {
                    m2119b(bVar.m2611a());
                } else if (a == 40) {
                    m2121a(bVar.m2607a());
                } else if (a == 48) {
                    m2124a(bVar.m2598b());
                } else if (!m2085a(bVar, a)) {
                    return this;
                }
            }
        }

        /* renamed from: a */
        public C6433k m2122a(String str) {
            this.f24395a = true;
            this.f24394a = str;
            return this;
        }

        /* renamed from: a */
        public C6433k m2121a(boolean z) {
            this.f24402e = true;
            this.f24403f = z;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public String mo26326a() {
            return this.f24394a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a */
        public void mo2084a(C6361c cVar) {
            if (mo26326a()) {
                cVar.m2463a(1, mo26326a());
            }
            if (mo26328b()) {
                cVar.m2463a(2, mo26328b());
            }
            if (m2116c()) {
                cVar.m2469a(3, mo26326a());
            }
            if (m2115d()) {
                cVar.m2469a(4, mo26328b());
            }
            if (m2113f()) {
                cVar.m2461a(5, m2114e());
            }
            if (m2112g()) {
                cVar.m2471a(6, m2117c());
            }
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: a  reason: collision with other method in class */
        public boolean mo26326a() {
            return this.f24395a;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public int mo26328b() {
            int i = 0;
            if (mo26326a()) {
                i = 0 + C6361c.m2464a(1, mo26326a());
            }
            if (mo26328b()) {
                i += C6361c.m2464a(2, mo26328b());
            }
            if (m2116c()) {
                i += C6361c.m2470a(3, mo26326a());
            }
            if (m2115d()) {
                i += C6361c.m2470a(4, mo26328b());
            }
            if (m2113f()) {
                i += C6361c.m2462a(5, m2114e());
            }
            if (m2112g()) {
                i += C6361c.m2472a(6, m2117c());
            }
            this.f24396b = i;
            return i;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public long mo26328b() {
            return this.f24397b;
        }

        /* renamed from: b */
        public C6433k m2119b(long j) {
            this.f24401d = true;
            this.f24397b = j;
            return this;
        }

        /* renamed from: b */
        public C6433k m2118b(String str) {
            this.f24399b = true;
            this.f24398b = str;
            return this;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b */
        public String mo26328b() {
            return this.f24398b;
        }

        @Override // com.xiaomi.push.AbstractC6439e
        /* renamed from: b  reason: collision with other method in class */
        public boolean mo26328b() {
            return this.f24399b;
        }

        /* renamed from: c */
        public int m2117c() {
            return this.f24392a;
        }

        /* renamed from: c */
        public boolean m2116c() {
            return this.f24400c;
        }

        /* renamed from: d */
        public boolean m2115d() {
            return this.f24401d;
        }

        /* renamed from: e */
        public boolean m2114e() {
            return this.f24403f;
        }

        /* renamed from: f */
        public boolean m2113f() {
            return this.f24402e;
        }

        /* renamed from: g */
        public boolean m2112g() {
            return this.f24404g;
        }
    }
}
