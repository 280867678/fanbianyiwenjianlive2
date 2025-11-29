package p007b.p012b.p013a.p016c;

import android.text.TextUtils;
import com.j256.ormlite.stmt.query.SimpleComparison;

/* renamed from: b.b.a.c.a */
public class C0626a implements AbstractC0683g, Cloneable {

    /* renamed from: a */
    public final String f188a;

    /* renamed from: b */
    public final String f189b;

    public C0626a(String str, String str2) {
        if (str != null) {
            this.f188a = str;
            this.f189b = str2;
            return;
        }
        throw new IllegalArgumentException("Name may not be null");
    }

    @Override // java.lang.Object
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
        if (!(obj instanceof AbstractC0683g)) {
            return false;
        }
        C0626a aVar = (C0626a) obj;
        return this.f188a.equals(aVar.f188a) && TextUtils.equals(this.f189b, aVar.f189b);
    }

    @Override // p007b.p012b.p013a.p016c.AbstractC0683g
    public String getName() {
        return this.f188a;
    }

    @Override // p007b.p012b.p013a.p016c.AbstractC0683g
    public String getValue() {
        return this.f189b;
    }

    public int hashCode() {
        return this.f188a.hashCode() ^ this.f189b.hashCode();
    }

    public String toString() {
        return this.f188a + SimpleComparison.EQUAL_TO_OPERATION + this.f189b;
    }
}
