package p006b.p058q;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: b.q.s */
/* loaded from: classes.dex */
public class C1332s {

    /* renamed from: b */
    public View f6300b;

    /* renamed from: a */
    public final Map<String, Object> f6299a = new HashMap();

    /* renamed from: c */
    final ArrayList<AbstractC1315m> f6301c = new ArrayList<>();

    @Deprecated
    public C1332s() {
    }

    public C1332s(View view) {
        this.f6300b = view;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1332s) {
            C1332s c1332s = (C1332s) obj;
            return this.f6300b == c1332s.f6300b && this.f6299a.equals(c1332s.f6299a);
        }
        return false;
    }

    public int hashCode() {
        return (this.f6300b.hashCode() * 31) + this.f6299a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f6300b + "\n") + "    values:";
        for (String str2 : this.f6299a.keySet()) {
            str = str + "    " + str2 + ": " + this.f6299a.get(str2) + "\n";
        }
        return str;
    }
}
