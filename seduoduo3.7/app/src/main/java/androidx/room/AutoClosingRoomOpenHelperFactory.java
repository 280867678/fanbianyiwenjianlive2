package androidx.room;

import androidx.annotation.NonNull;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;

/* loaded from: classes.dex */
public final class AutoClosingRoomOpenHelperFactory implements SupportSQLiteOpenHelper.Factory {
    @NonNull

    /* renamed from: a */
    public final SupportSQLiteOpenHelper.Factory f5539a;
    @NonNull

    /* renamed from: b */
    public final AutoCloser f5540b;

    public AutoClosingRoomOpenHelperFactory(@NonNull SupportSQLiteOpenHelper.Factory factory, @NonNull AutoCloser autoCloser) {
        this.f5539a = factory;
        this.f5540b = autoCloser;
    }

    @Override // androidx.sqlite.p009db.SupportSQLiteOpenHelper.Factory
    @NonNull
    /* renamed from: a */
    public AutoClosingRoomOpenHelper mo36733a(@NonNull SupportSQLiteOpenHelper.Configuration configuration) {
        return new AutoClosingRoomOpenHelper(this.f5539a.mo36733a(configuration), this.f5540b);
    }
}
