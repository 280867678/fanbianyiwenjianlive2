package androidx.room;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.io.File;
import java.io.InputStream;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public class SQLiteCopyOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
    @Nullable

    /* renamed from: a */
    public final String f5718a;
    @Nullable

    /* renamed from: b */
    public final File f5719b;
    @Nullable

    /* renamed from: c */
    public final Callable<InputStream> f5720c;
    @NonNull

    /* renamed from: d */
    public final SupportSQLiteOpenHelper.Factory f5721d;

    public SQLiteCopyOpenHelperFactory(@Nullable String str, @Nullable File file, @Nullable Callable<InputStream> callable, @NonNull SupportSQLiteOpenHelper.Factory factory) {
        this.f5718a = str;
        this.f5719b = file;
        this.f5720c = callable;
        this.f5721d = factory;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Factory
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo36733a(SupportSQLiteOpenHelper.Configuration configuration) {
        return new SQLiteCopyOpenHelper(configuration.f5804a, this.f5718a, this.f5719b, this.f5720c, configuration.f5806c.f5803a, this.f5721d.mo36733a(configuration));
    }
}
