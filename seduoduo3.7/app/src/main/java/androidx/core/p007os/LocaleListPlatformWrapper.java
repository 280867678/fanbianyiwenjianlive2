package androidx.core.p007os;

import android.os.LocaleList;

/* renamed from: androidx.core.os.LocaleListPlatformWrapper */
/* loaded from: classes.dex */
public final class LocaleListPlatformWrapper implements LocaleListInterface {

    /* renamed from: a */
    public final LocaleList f3383a;

    public LocaleListPlatformWrapper(LocaleList localeList) {
        this.f3383a = localeList;
    }

    @Override // androidx.core.p007os.LocaleListInterface
    /* renamed from: a */
    public Object mo39888a() {
        return this.f3383a;
    }

    public boolean equals(Object obj) {
        return this.f3383a.equals(((LocaleListInterface) obj).mo39888a());
    }

    public int hashCode() {
        return this.f3383a.hashCode();
    }

    public String toString() {
        return this.f3383a.toString();
    }
}
