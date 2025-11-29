package com.airbnb.lottie;

import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0225au;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.airbnb.lottie.m */
/* loaded from: classes2.dex */
public class C2558m {

    /* renamed from: a */
    private final Map<String, String> f4921a;
    @AbstractC0209ag

    /* renamed from: b */
    private final LottieAnimationView f4922b;
    @AbstractC0209ag

    /* renamed from: c */
    private final C2537g f4923c;

    /* renamed from: d */
    private boolean f4924d;

    /* renamed from: c */
    private String m67374c(String str) {
        return str;
    }

    @AbstractC0225au
    C2558m() {
        this.f4921a = new HashMap();
        this.f4924d = true;
        this.f4922b = null;
        this.f4923c = null;
    }

    public C2558m(LottieAnimationView lottieAnimationView) {
        this.f4921a = new HashMap();
        this.f4924d = true;
        this.f4922b = lottieAnimationView;
        this.f4923c = null;
    }

    public C2558m(C2537g gVar) {
        this.f4921a = new HashMap();
        this.f4924d = true;
        this.f4923c = gVar;
        this.f4922b = null;
    }

    /* renamed from: a */
    public void m67378a(String str, String str2) {
        this.f4921a.put(str, str2);
        m67376b();
    }

    /* renamed from: a */
    public void m67377a(boolean z) {
        this.f4924d = z;
    }

    /* renamed from: a */
    public void m67379a(String str) {
        this.f4921a.remove(str);
        m67376b();
    }

    /* renamed from: a */
    public void m67380a() {
        this.f4921a.clear();
        m67376b();
    }

    /* renamed from: b */
    public final String m67375b(String str) {
        if (this.f4924d && this.f4921a.containsKey(str)) {
            return this.f4921a.get(str);
        }
        String c = m67374c(str);
        if (this.f4924d) {
            this.f4921a.put(str, c);
        }
        return c;
    }

    /* renamed from: b */
    private void m67376b() {
        LottieAnimationView lottieAnimationView = this.f4922b;
        if (lottieAnimationView != null) {
            lottieAnimationView.invalidate();
        }
        C2537g gVar = this.f4923c;
        if (gVar != null) {
            gVar.invalidateSelf();
        }
    }
}
