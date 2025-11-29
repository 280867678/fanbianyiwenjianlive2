package androidx.core.p030os;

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
    private final LocaleList f3554a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LocaleListPlatformWrapper(LocaleList localeList) {
        this.f3554a = localeList;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public Object mo35498a() {
        return this.f3554a;
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public Locale mo35497a(int i) {
        return this.f3554a.get(i);
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: b */
    public boolean mo35494b() {
        return this.f3554a.isEmpty();
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: c */
    public int mo35493c() {
        return this.f3554a.size();
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: a */
    public int mo35496a(Locale locale) {
        return this.f3554a.indexOf(locale);
    }

    public boolean equals(Object obj) {
        return this.f3554a.equals(((LocaleListInterface) obj).mo35498a());
    }

    public int hashCode() {
        return this.f3554a.hashCode();
    }

    public String toString() {
        return this.f3554a.toString();
    }

    @Override // androidx.core.p030os.LocaleListInterface
    /* renamed from: d */
    public String mo35492d() {
        return this.f3554a.toLanguageTags();
    }

    @Override // androidx.core.p030os.LocaleListInterface
    @Nullable
    /* renamed from: a */
    public Locale mo35495a(@NonNull String[] strArr) {
        return this.f3554a.getFirstMatch(strArr);
    }
}
