package androidx.core.p033os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

@RequiresApi(24)
/* renamed from: androidx.core.os.i */
/* loaded from: classes.dex */
final class LocaleListPlatformWrapper implements LocaleListInterface {

    /* renamed from: a */
    private final LocaleList f4928a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocaleListPlatformWrapper(LocaleList localeList) {
        this.f4928a = localeList;
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: a */
    public Object mo39270a() {
        return this.f4928a;
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: a */
    public Locale mo39269a(int i) {
        return this.f4928a.get(i);
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: b */
    public boolean mo39266b() {
        return this.f4928a.isEmpty();
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: c */
    public int mo39265c() {
        return this.f4928a.size();
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: a */
    public int mo39268a(Locale locale) {
        return this.f4928a.indexOf(locale);
    }

    public boolean equals(Object obj) {
        return this.f4928a.equals(((LocaleListInterface) obj).mo39270a());
    }

    public int hashCode() {
        return this.f4928a.hashCode();
    }

    public String toString() {
        return this.f4928a.toString();
    }

    @Override // androidx.core.p033os.LocaleListInterface
    /* renamed from: d */
    public String mo39264d() {
        return this.f4928a.toLanguageTags();
    }

    @Override // androidx.core.p033os.LocaleListInterface
    @Nullable
    /* renamed from: a */
    public Locale mo39267a(@NonNull String[] strArr) {
        return this.f4928a.getFirstMatch(strArr);
    }
}
