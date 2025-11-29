package p007b.p023c.p024a;

import java.util.HashMap;
import java.util.Map;

/* renamed from: b.c.a.ma */
public class C0797ma {

    /* renamed from: a */
    public int f720a;

    /* renamed from: b */
    public String f721b;

    /* renamed from: c */
    public String f722c;

    /* renamed from: d */
    public int f723d;

    /* renamed from: e */
    public int f724e;

    /* access modifiers changed from: package-private */
    /* renamed from: b.c.a.ma$a */
    public static class C0798a {

        /* renamed from: a */
        public String f725a;

        /* renamed from: b */
        public String f726b;

        /* renamed from: c */
        public int f727c;

        /* renamed from: d */
        public Map<String, C0797ma> f728d = new HashMap();

        public C0798a(String str, String str2) {
            this.f725a = str;
            this.f726b = str2;
        }

        /* renamed from: a */
        public int mo11808a() {
            return this.f728d.size();
        }

        /* renamed from: a */
        public C0797ma mo11809a(int i) {
            for (Map.Entry<String, C0797ma> entry : this.f728d.entrySet()) {
                C0797ma value = entry.getValue();
                if (value.mo11803a() == i) {
                    return value;
                }
            }
            return null;
        }

        /* renamed from: a */
        public C0797ma mo11810a(long j) {
            for (Map.Entry<String, C0797ma> entry : this.f728d.entrySet()) {
                C0797ma value = entry.getValue();
                int b = value.mo11804b();
                int c = value.mo11805c();
                if (j >= ((long) b) && j < ((long) (b + c))) {
                    return value;
                }
            }
            return null;
        }

        /* renamed from: a */
        public C0797ma mo11811a(String str) {
            return this.f728d.get(str);
        }

        /* renamed from: a */
        public void mo11812a(C0797ma maVar) {
            this.f728d.put(maVar.mo11807e(), maVar);
        }

        /* renamed from: b */
        public int mo11813b() {
            return this.f727c;
        }

        /* renamed from: b */
        public void mo11814b(int i) {
            this.f727c = i;
        }

        /* renamed from: b */
        public void mo11815b(String str) {
            this.f726b = str;
        }

        /* renamed from: c */
        public String mo11816c() {
            return this.f726b;
        }

        /* renamed from: d */
        public String mo11817d() {
            return this.f725a;
        }
    }

    public C0797ma(int i, String str, String str2, int i2, int i3) {
        this.f720a = i;
        this.f721b = str;
        this.f722c = str2;
        this.f723d = i2;
        this.f724e = i3;
    }

    /* renamed from: a */
    public int mo11803a() {
        return this.f720a;
    }

    /* renamed from: b */
    public int mo11804b() {
        return this.f723d;
    }

    /* renamed from: c */
    public int mo11805c() {
        return this.f724e;
    }

    /* renamed from: d */
    public String mo11806d() {
        return this.f722c;
    }

    /* renamed from: e */
    public String mo11807e() {
        return this.f721b;
    }
}
