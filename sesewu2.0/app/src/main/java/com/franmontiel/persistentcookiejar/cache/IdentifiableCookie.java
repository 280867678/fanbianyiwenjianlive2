package com.franmontiel.persistentcookiejar.cache;

import tencent.p332jt.Cookie;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class IdentifiableCookie {

    /* renamed from: a */
    public Cookie f1453a;

    public IdentifiableCookie(Cookie oVar) {
        this.f1453a = oVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IdentifiableCookie)) {
            return false;
        }
        IdentifiableCookie identifiableCookie = (IdentifiableCookie) obj;
        if (!identifiableCookie.f1453a.f12253a.equals(this.f1453a.f12253a) || !identifiableCookie.f1453a.f12256d.equals(this.f1453a.f12256d) || !identifiableCookie.f1453a.f12257e.equals(this.f1453a.f12257e)) {
            return false;
        }
        Cookie oVar = identifiableCookie.f1453a;
        boolean z = oVar.f12258f;
        Cookie oVar2 = this.f1453a;
        return z == oVar2.f12258f && oVar.f12261i == oVar2.f12261i;
    }

    public int hashCode() {
        int S = outline.m3647S(this.f1453a.f12257e, outline.m3647S(this.f1453a.f12256d, outline.m3647S(this.f1453a.f12253a, 527, 31), 31), 31);
        Cookie oVar = this.f1453a;
        return ((S + (!oVar.f12258f ? 1 : 0)) * 31) + (!oVar.f12261i ? 1 : 0);
    }
}
