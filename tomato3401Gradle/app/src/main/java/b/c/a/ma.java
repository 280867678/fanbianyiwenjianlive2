package b.c.a;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ma {

    /* renamed from: a  reason: collision with root package name */
    public int f246a;

    /* renamed from: b  reason: collision with root package name */
    public String f247b;
    public String c;
    public int d;
    public int e;

    /* loaded from: classes2.dex */
    static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f248a;

        /* renamed from: b  reason: collision with root package name */
        public String f249b;
        public int c;
        public Map<String, ma> d = new HashMap();

        public a(String str, String str2) {
            this.f248a = str;
            this.f249b = str2;
        }

        public int a() {
            return this.d.size();
        }

        public ma a(int i) {
            for (Map.Entry<String, ma> entry : this.d.entrySet()) {
                ma value = entry.getValue();
                if (value.a() == i) {
                    return value;
                }
            }
            return null;
        }

        public ma a(long j) {
            for (Map.Entry<String, ma> entry : this.d.entrySet()) {
                ma value = entry.getValue();
                int b2 = value.b();
                int c = value.c();
                if (j >= b2 && j < b2 + c) {
                    return value;
                }
            }
            return null;
        }

        public ma a(String str) {
            return this.d.get(str);
        }

        public void a(ma maVar) {
            this.d.put(maVar.e(), maVar);
        }

        public int b() {
            return this.c;
        }

        public void b(int i) {
            this.c = i;
        }

        public void b(String str) {
            this.f249b = str;
        }

        public String c() {
            return this.f249b;
        }

        public String d() {
            return this.f248a;
        }
    }

    public ma(int i, String str, String str2, int i2, int i3) {
        this.f246a = i;
        this.f247b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
    }

    public int a() {
        return this.f246a;
    }

    public int b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public String d() {
        return this.c;
    }

    public String e() {
        return this.f247b;
    }
}
