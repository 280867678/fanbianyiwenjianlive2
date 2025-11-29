package androidx.room;

import androidx.annotation.NonNull;
import androidx.room.RoomDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final class QueryInterceptorOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.Factory f5620a;

    /* renamed from: b */
    public final RoomDatabase.QueryCallback f5621b;

    /* renamed from: c */
    public final Executor f5622c;

    public QueryInterceptorOpenHelperFactory(@NonNull SupportSQLiteOpenHelper.Factory factory, @NonNull RoomDatabase.QueryCallback queryCallback, @NonNull Executor executor) {
        this.f5620a = factory;
        this.f5621b = queryCallback;
        this.f5622c = executor;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Factory
    @NonNull
    /* renamed from: a */
    public SupportSQLiteOpenHelper mo36733a(@NonNull SupportSQLiteOpenHelper.Configuration configuration) {
        return new QueryInterceptorOpenHelper(this.f5620a.mo36733a(configuration), this.f5621b, this.f5622c);
    }
}
