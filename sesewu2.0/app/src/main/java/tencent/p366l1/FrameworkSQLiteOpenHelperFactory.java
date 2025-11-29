package tencent.p366l1;

import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.l1.c */
/* loaded from: classes.dex */
public final class FrameworkSQLiteOpenHelperFactory implements SupportSQLiteOpenHelper.AbstractC2814c {
    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2814c
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo7262a(SupportSQLiteOpenHelper.C2813b bVar) {
        return new FrameworkSQLiteOpenHelper(bVar.f12335a, bVar.f12336b, bVar.f12337c, false);
    }
}
