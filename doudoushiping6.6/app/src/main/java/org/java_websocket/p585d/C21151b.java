package org.java_websocket.p585d;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;

/* renamed from: org.java_websocket.d.b */
/* loaded from: classes.dex */
public class C21151b implements AbstractC21150a {

    /* renamed from: a */
    private final String f65653a;

    public C21151b(String str) {
        if (str != null) {
            this.f65653a = str;
            return;
        }
        throw new IllegalArgumentException();
    }

    @Override // org.java_websocket.p585d.AbstractC21150a
    /* renamed from: a */
    public boolean mo2740a(String str) {
        for (String str2 : str.replaceAll(ConstantUtils.PLACEHOLDER_STR_ONE, "").split(C16737c.f52602r)) {
            if (this.f65653a.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.java_websocket.p585d.AbstractC21150a
    /* renamed from: a */
    public String mo2741a() {
        return this.f65653a;
    }

    @Override // org.java_websocket.p585d.AbstractC21150a
    /* renamed from: b */
    public AbstractC21150a mo2739b() {
        return new C21151b(mo2741a());
    }

    @Override // org.java_websocket.p585d.AbstractC21150a
    public String toString() {
        return mo2741a();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f65653a.equals(((C21151b) obj).f65653a);
    }

    public int hashCode() {
        return this.f65653a.hashCode();
    }
}
