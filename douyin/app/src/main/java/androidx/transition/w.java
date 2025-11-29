package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* loaded from: classes.dex */
public class w {

    /* renamed from: b  reason: collision with root package name */
    public View f2070b;

    /* renamed from: a  reason: collision with root package name */
    public final Map<String, Object> f2069a = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<Transition> f2071c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        return this.f2070b == wVar.f2070b && this.f2069a.equals(wVar.f2069a);
    }

    public int hashCode() {
        return (this.f2070b.hashCode() * 31) + this.f2069a.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f2070b + "\n") + "    values:";
        for (String str2 : this.f2069a.keySet()) {
            str = str + "    " + str2 + ": " + this.f2069a.get(str2) + "\n";
        }
        return str;
    }
}
