package p006b.p058q;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: b.q.s */
/* loaded from: classes.dex */
public class C1340s {

    /* renamed from: b */
    public View f6287b;

    /* renamed from: a */
    public final Map<String, Object> f6286a = new HashMap();

    /* renamed from: c */
    final ArrayList<AbstractC1323m> f6288c = new ArrayList<>();

    @Deprecated
    public C1340s() {
    }

    public C1340s(View view) {
        this.f6287b = view;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1340s) {
            C1340s c1340s = (C1340s) obj;
            return this.f6287b == c1340s.f6287b && this.f6286a.equals(c1340s.f6286a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f6287b.hashCode() * 31) + this.f6286a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6287b + "\n") + "    values:";
        for (String str2 : this.f6286a.keySet()) {
            str = str + "    " + str2 + ": " + this.f6286a.get(str2) + "\n";
        }
        return str;
    }
}
