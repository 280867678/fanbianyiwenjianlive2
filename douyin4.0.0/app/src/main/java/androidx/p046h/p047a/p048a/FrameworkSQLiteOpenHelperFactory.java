package androidx.p046h.p047a.p048a;

import androidx.annotation.NonNull;
import androidx.p046h.p047a.SupportSQLiteOpenHelper;

/* renamed from: androidx.h.a.a.c */
/* loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelperFactory implements SupportSQLiteOpenHelper.AbstractC0783c {
    @Override // androidx.p046h.p047a.SupportSQLiteOpenHelper.AbstractC0783c
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo34853a(@NonNull SupportSQLiteOpenHelper.C0781b bVar) {
        return new FrameworkSQLiteOpenHelper(bVar.f6895a, bVar.f6896b, bVar.f6897c, bVar.f6898d);
    }
}
