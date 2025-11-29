package com.transitionseverywhere;

import android.view.View;
import androidx.p013b.ArrayMap;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: TransitionValues.java */
/* renamed from: com.transitionseverywhere.n */
/* loaded from: classes2.dex */
public class C6883n {

    /* renamed from: a */
    public View f34726a;

    /* renamed from: b */
    public final Map<String, Object> f34727b = new ArrayMap();

    /* renamed from: c */
    final ArrayList<Transition> f34728c = new ArrayList<>();

    public boolean equals(Object obj) {
        if (!(obj instanceof C6883n)) {
            return false;
        }
        C6883n nVar = (C6883n) obj;
        return this.f34726a == nVar.f34726a && this.f34727b.equals(nVar.f34727b);
    }

    public int hashCode() {
        return (this.f34726a.hashCode() * 31) + this.f34727b.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f34726a + "\n") + "    values:";
        for (String str2 : this.f34727b.keySet()) {
            str = str + "    " + str2 + ": " + this.f34727b.get(str2) + "\n";
        }
        return str;
    }
}
