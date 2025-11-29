package p006b.p058q;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: b.q.s */
/* loaded from: classes.dex */
public class C1314s {

    /* renamed from: b */
    public View f6294b;

    /* renamed from: a */
    public final Map<String, Object> f6293a = new HashMap();

    /* renamed from: c */
    final ArrayList<AbstractC1297m> f6295c = new ArrayList<>();

    @Deprecated
    public C1314s() {
    }

    public C1314s(View view) {
        this.f6294b = view;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1314s) {
            C1314s c1314s = (C1314s) obj;
            return this.f6294b == c1314s.f6294b && this.f6293a.equals(c1314s.f6293a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f6294b.hashCode() * 31) + this.f6293a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6294b + "\n") + "    values:";
        for (String str2 : this.f6293a.keySet()) {
            str = str + "    " + str2 + ": " + this.f6293a.get(str2) + "\n";
        }
        return str;
    }
}
