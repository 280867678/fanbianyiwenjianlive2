package b.b.a.c;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* loaded from: classes2.dex */
public class a implements g, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    public final String f61a;

    /* renamed from: b  reason: collision with root package name */
    public final String f62b;

    public a(String str, String str2) {
        if (str != null) {
            this.f61a = str;
            this.f62b = str2;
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
        return this.f61a.equals(aVar.f61a) && TextUtils.equals(this.f62b, aVar.f62b);
    }

    @Override // b.b.a.c.g
    public String getName() {
        return this.f61a;
    }

    @Override // b.b.a.c.g
    public String getValue() {
        return this.f62b;
    }

    public int hashCode() {
        return this.f61a.hashCode() ^ this.f62b.hashCode();
    }

    public String toString() {
        return this.f61a + SimpleComparison.EQUAL_TO_OPERATION + this.f62b;
    }
}
