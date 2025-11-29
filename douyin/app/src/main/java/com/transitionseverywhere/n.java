package com.transitionseverywhere;

import android.view.View;
import b.b.a;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* loaded from: classes2.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    public View f9679a;

    /* renamed from: b  reason: collision with root package name */
    public final Map<String, Object> f9680b = new a();

    /* renamed from: c  reason: collision with root package name */
    final ArrayList<Transition> f9681c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f9679a == nVar.f9679a && this.f9680b.equals(nVar.f9680b);
    }

    public int hashCode() {
        return (this.f9679a.hashCode() * 31) + this.f9680b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f9679a + "\n") + "    values:";
        for (String str2 : this.f9680b.keySet()) {
            str = str + "    " + str2 + ": " + this.f9680b.get(str2) + "\n";
        }
        return str;
    }
}
