package cn.jiguang.d.d;

import cn.jiguang.g.i;
import java.io.Serializable;

/* loaded from: classes.dex */
public final class a implements Serializable {
    public String a;
    public String b;
    public int c;
    public String d;

    public a() {
        this.a = "";
        this.b = "";
        this.c = 0;
    }

    public a(String str, String str2, int i) {
        this.a = "";
        this.b = "";
        this.c = 0;
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return !i.a(this.a) && !i.a(this.b) && !i.a(aVar.a) && !i.a(aVar.b) && i.a(this.a, aVar.a) && i.a(this.b, aVar.b);
    }

    public final String toString() {
        return "AWakeInfo{pk_name='" + this.a + "', sv_name='" + this.b + "', target_version=" + this.c + ", providerAuthority='" + this.d + "'}";
    }
}
