package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.transition.x */
/* loaded from: classes.dex */
public class TransitionValues {

    /* renamed from: b */
    public View f7500b;

    /* renamed from: a */
    public final Map<String, Object> f7499a = new HashMap();

    /* renamed from: c */
    final ArrayList<Transition> f7501c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues xVar = (TransitionValues) obj;
        return this.f7500b == xVar.f7500b && this.f7499a.equals(xVar.f7499a);
    }

    public int hashCode() {
        return (this.f7500b.hashCode() * 31) + this.f7499a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f7500b + "\n") + "    values:";
        for (String str2 : this.f7499a.keySet()) {
            str = str + "    " + str2 + ": " + this.f7499a.get(str2) + "\n";
        }
        return str;
    }
}
