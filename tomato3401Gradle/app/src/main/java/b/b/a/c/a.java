package b.b.a.c;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* loaded from: classes2.dex */
public class a implements g, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final String f73a;

    /* renamed from: b  reason: collision with root package name */
    public final String f74b;

    public a(String str, String str2) {
        if (str != null) {
            this.f73a = str;
            this.f74b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    public Object clone() {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f73a.equals(aVar.f73a) && TextUtils.equals(this.f74b, aVar.f74b);
    }

    @Override // b.b.a.c.g
    public String getName() {
        return this.f73a;
    }

    @Override // b.b.a.c.g
    public String getValue() {
        return this.f74b;
    }

    public int hashCode() {
        return this.f73a.hashCode() ^ this.f74b.hashCode();
    }

    public String toString() {
        return this.f73a + SimpleComparison.EQUAL_TO_OPERATION + this.f74b;
    }
}
