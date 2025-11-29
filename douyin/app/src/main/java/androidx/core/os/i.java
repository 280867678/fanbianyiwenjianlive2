package androidx.core.os;

import android.os.LocaleList;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.util.Locale;

/* compiled from: LocaleListPlatformWrapper.java */
@RequiresApi(24)
/* loaded from: classes.dex */
final class i implements h {

    /* renamed from: a  reason: collision with root package name */
    private final LocaleList f1001a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(LocaleList localeList) {
        this.f1001a = localeList;
    }

    @Override // androidx.core.os.h
    public int a(Locale locale) {
        return this.f1001a.indexOf(locale);
    }

    @Override // androidx.core.os.h
    public Object b() {
        return this.f1001a;
    }

    public boolean equals(Object obj) {
        return this.f1001a.equals(((h) obj).b());
    }

    @Override // androidx.core.os.h
    public Locale get(int i) {
        return this.f1001a.get(i);
    }

    public int hashCode() {
        return this.f1001a.hashCode();
    }

    @Override // androidx.core.os.h
    public boolean isEmpty() {
        return this.f1001a.isEmpty();
    }

    @Override // androidx.core.os.h
    public int size() {
        return this.f1001a.size();
    }

    public String toString() {
        return this.f1001a.toString();
    }

    @Override // androidx.core.os.h
    public String a() {
        return this.f1001a.toLanguageTags();
    }

    @Override // androidx.core.os.h
    @Nullable
    public Locale a(@NonNull String[] strArr) {
        return this.f1001a.getFirstMatch(strArr);
    }
}
