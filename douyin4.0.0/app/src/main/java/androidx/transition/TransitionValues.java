package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.transition.x */
/* loaded from: classes.dex */
public class TransitionValues {

    /* renamed from: b */
    public View f8886b;

    /* renamed from: a */
    public final Map<String, Object> f8885a = new HashMap();

    /* renamed from: c */
    final ArrayList<Transition> f8887c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues xVar = (TransitionValues) obj;
        return this.f8886b == xVar.f8886b && this.f8885a.equals(xVar.f8885a);
    }

    public int hashCode() {
        return (this.f8886b.hashCode() * 31) + this.f8885a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f8886b + "\n") + "    values:";
        for (String str2 : this.f8885a.keySet()) {
            str = str + "    " + str2 + ": " + this.f8885a.get(str2) + "\n";
        }
        return str;
    }
}
