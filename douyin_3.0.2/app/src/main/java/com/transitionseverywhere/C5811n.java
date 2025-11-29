package com.transitionseverywhere;

import android.view.View;
import androidx.p013b.ArrayMap;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* renamed from: com.transitionseverywhere.n */
/* loaded from: classes2.dex */
public class C5811n {

    /* renamed from: a */
    public View f31093a;

    /* renamed from: b */
    public final Map<String, Object> f31094b = new ArrayMap();

    /* renamed from: c */
    final ArrayList<Transition> f31095c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof C5811n)) {
            return false;
        }
        C5811n nVar = (C5811n) obj;
        return this.f31093a == nVar.f31093a && this.f31094b.equals(nVar.f31094b);
    }

    public int hashCode() {
        return (this.f31093a.hashCode() * 31) + this.f31094b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f31093a + "\n") + "    values:";
        for (String str2 : this.f31094b.keySet()) {
            str = str + "    " + str2 + ": " + this.f31094b.get(str2) + "\n";
        }
        return str;
    }
}
