package com.gg.ssp.net.x.a.b;

/* compiled from: KeyValue */
public class e {
    public final String a;
    public final Object b;

    public e(String str, Object obj) {
        this.a = str;
        this.b = obj;
    }

    public String a() {
        Object obj = this.b;
        return obj == null ? "" : obj.toString();
    }

    public String b() {
        Object obj = this.b;
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        String str = this.a;
        if (str != null) {
            return str.equals(eVar.a);
        }
        if (eVar.a == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "KeyValue{key='" + this.a + '\'' + ", value=" + this.b + '}';
    }
}
