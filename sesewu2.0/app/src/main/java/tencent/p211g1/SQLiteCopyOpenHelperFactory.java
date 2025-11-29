package tencent.p211g1;

import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.g1.m */
/* loaded from: classes.dex */
public class SQLiteCopyOpenHelperFactory implements SupportSQLiteOpenHelper.AbstractC2814c {

    /* renamed from: a */
    public final Callable<InputStream> f9578a;

    /* renamed from: b */
    public final SupportSQLiteOpenHelper.AbstractC2814c f9579b;

    public SQLiteCopyOpenHelperFactory(String str, File file, Callable<InputStream> callable, SupportSQLiteOpenHelper.AbstractC2814c cVar) {
        this.f9578a = callable;
        this.f9579b = cVar;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2814c
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo7262a(SupportSQLiteOpenHelper.C2813b bVar) {
        return new SQLiteCopyOpenHelper(bVar.f12335a, null, null, this.f9578a, bVar.f12337c.f12334a, this.f9579b.mo7262a(bVar));
    }
}
