package android.support.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: android.support.transition.ah */
/* loaded from: classes3.dex */
public class C0618ah {

    /* renamed from: b */
    public View f2643b;

    /* renamed from: a */
    public final Map<String, Object> f2642a = new HashMap();

    /* renamed from: c */
    final ArrayList<Transition> f2644c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof C0618ah)) {
            return false;
        }
        C0618ah ahVar = (C0618ah) obj;
        return this.f2643b == ahVar.f2643b && this.f2642a.equals(ahVar.f2642a);
    }

    public int hashCode() {
        return (this.f2643b.hashCode() * 31) + this.f2642a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f2643b + "\n") + "    values:";
        for (String str2 : this.f2642a.keySet()) {
            str = str + "    " + str2 + ": " + this.f2642a.get(str2) + "\n";
        }
        return str;
    }
}
