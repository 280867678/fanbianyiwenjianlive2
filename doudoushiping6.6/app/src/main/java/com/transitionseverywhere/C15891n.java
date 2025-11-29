package com.transitionseverywhere;

import android.support.p019v4.util.ArrayMap;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* renamed from: com.transitionseverywhere.n */
/* loaded from: classes5.dex */
public class C15891n {

    /* renamed from: a */
    public View f49397a;

    /* renamed from: b */
    public final Map<String, Object> f49398b = new ArrayMap();

    /* renamed from: c */
    final ArrayList<Transition> f49399c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof C15891n)) {
            return false;
        }
        C15891n nVar = (C15891n) obj;
        return this.f49397a == nVar.f49397a && this.f49398b.equals(nVar.f49398b);
    }

    public int hashCode() {
        return (this.f49397a.hashCode() * 31) + this.f49398b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f49397a + "\n") + "    values:";
        for (String str2 : this.f49398b.keySet()) {
            str = str + "    " + str2 + ": " + this.f49398b.get(str2) + "\n";
        }
        return str;
    }
}
