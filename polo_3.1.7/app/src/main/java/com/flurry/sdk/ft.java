package com.flurry.sdk;

import android.text.TextUtils;
import com.flurry.sdk.fu;
import com.flurry.sdk.gn;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class ft implements fu {
    public final Set<String> j = new HashSet();
    public final Set<Integer> k = new HashSet();
    public final Set<Integer> l = new HashSet();

    @Override // com.flurry.sdk.fu
    public final fu.a a(jq jqVar) {
        if (jqVar.a().equals(jo.FLUSH_FRAME)) {
            return new fu.a(fu.b.DO_NOT_DROP, new go(new gp(this.k.size() + this.l.size(), this.l.isEmpty())));
        }
        if (!jqVar.a().equals(jo.ANALYTICS_EVENT)) {
            return fu.f2069a;
        }
        gn gnVar = (gn) jqVar.f();
        if (gnVar.f2166h != gn.a.CUSTOM_EVENT) {
            return fu.f2069a;
        }
        String str = gnVar.f2159a;
        int i2 = gnVar.f2160b;
        if (TextUtils.isEmpty(str)) {
            return fu.f2071c;
        }
        if (a(gnVar) && !this.k.contains(Integer.valueOf(i2))) {
            this.l.add(Integer.valueOf(i2));
            return fu.f2073e;
        } else if (this.k.size() >= 1000 && !a(gnVar)) {
            this.l.add(Integer.valueOf(i2));
            return fu.f2072d;
        } else if (this.j.contains(str) || this.j.size() < 500) {
            this.j.add(str);
            this.k.add(Integer.valueOf(i2));
            return fu.f2069a;
        } else {
            this.l.add(Integer.valueOf(i2));
            return fu.f2070b;
        }
    }

    @Override // com.flurry.sdk.fu
    public final void a() {
        this.j.clear();
        this.k.clear();
        this.l.clear();
    }

    public static boolean a(gn gnVar) {
        return gnVar.f2163e && !gnVar.f2164f;
    }
}
