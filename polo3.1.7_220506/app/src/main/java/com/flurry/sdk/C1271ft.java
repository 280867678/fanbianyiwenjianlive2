package com.flurry.sdk;

import android.text.TextUtils;
import com.flurry.sdk.AbstractC1272fu;
import com.flurry.sdk.C1306gn;
import java.util.HashSet;
import java.util.Set;

/* renamed from: com.flurry.sdk.ft */
/* loaded from: classes.dex */
public final class C1271ft implements AbstractC1272fu {

    /* renamed from: j */
    public final Set<String> f2872j = new HashSet();

    /* renamed from: k */
    public final Set<Integer> f2873k = new HashSet();

    /* renamed from: l */
    public final Set<Integer> f2874l = new HashSet();

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final AbstractC1272fu.C1273a mo19402a(AbstractC1397jq jqVar) {
        if (jqVar.mo19325a().equals(EnumC1395jo.FLUSH_FRAME)) {
            return new AbstractC1272fu.C1273a(AbstractC1272fu.EnumC1274b.DO_NOT_DROP, new C1308go(new C1309gp(this.f2873k.size() + this.f2874l.size(), this.f2874l.isEmpty())));
        }
        if (!jqVar.mo19325a().equals(EnumC1395jo.ANALYTICS_EVENT)) {
            return AbstractC1272fu.f2875a;
        }
        C1306gn gnVar = (C1306gn) jqVar.mo19321f();
        if (gnVar.f2985h != C1306gn.EnumC1307a.CUSTOM_EVENT) {
            return AbstractC1272fu.f2875a;
        }
        String str = gnVar.f2978a;
        int i = gnVar.f2979b;
        if (TextUtils.isEmpty(str)) {
            return AbstractC1272fu.f2877c;
        }
        if (m19404a(gnVar) && !this.f2873k.contains(Integer.valueOf(i))) {
            this.f2874l.add(Integer.valueOf(i));
            return AbstractC1272fu.f2879e;
        } else if (this.f2873k.size() >= 1000 && !m19404a(gnVar)) {
            this.f2874l.add(Integer.valueOf(i));
            return AbstractC1272fu.f2878d;
        } else if (this.f2872j.contains(str) || this.f2872j.size() < 500) {
            this.f2872j.add(str);
            this.f2873k.add(Integer.valueOf(i));
            return AbstractC1272fu.f2875a;
        } else {
            this.f2874l.add(Integer.valueOf(i));
            return AbstractC1272fu.f2876b;
        }
    }

    @Override // com.flurry.sdk.AbstractC1272fu
    /* renamed from: a */
    public final void mo19403a() {
        this.f2872j.clear();
        this.f2873k.clear();
        this.f2874l.clear();
    }

    /* renamed from: a */
    public static boolean m19404a(C1306gn gnVar) {
        return gnVar.f2982e && !gnVar.f2983f;
    }
}
