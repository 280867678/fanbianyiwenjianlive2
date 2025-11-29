package androidx.room.p058b;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.p046h.p047a.SupportSQLiteQuery;
import androidx.paging.PositionalDataSource;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.room.b.a */
/* loaded from: classes.dex */
public abstract class LimitOffsetDataSource<T> extends PositionalDataSource<T> {

    /* renamed from: a */
    private final RoomSQLiteQuery f8144a;

    /* renamed from: b */
    private final String f8145b;

    /* renamed from: c */
    private final String f8146c;

    /* renamed from: d */
    private final RoomDatabase f8147d;

    /* renamed from: e */
    private final InvalidationTracker.AbstractC1072b f8148e;

    /* renamed from: f */
    private final boolean f8149f;

    /* renamed from: a */
    protected abstract List<T> m35972a(Cursor cursor);

    protected LimitOffsetDataSource(RoomDatabase roomDatabase, SupportSQLiteQuery fVar, boolean z, String... strArr) {
        this(roomDatabase, RoomSQLiteQuery.m35881a(fVar), z, strArr);
    }

    protected LimitOffsetDataSource(RoomDatabase roomDatabase, RoomSQLiteQuery mVar, boolean z, String... strArr) {
        this.f8147d = roomDatabase;
        this.f8144a = mVar;
        this.f8149f = z;
        this.f8145b = "SELECT COUNT(*) FROM ( " + this.f8144a.mo35878b() + " )";
        this.f8146c = "SELECT * FROM ( " + this.f8144a.mo35878b() + " ) LIMIT ? OFFSET ?";
        this.f8148e = new InvalidationTracker.AbstractC1072b(strArr) { // from class: androidx.room.b.a.1
            @Override // androidx.room.InvalidationTracker.AbstractC1072b
            public void onInvalidated(@NonNull Set<String> set) {
                LimitOffsetDataSource.this.invalidate();
            }
        };
        roomDatabase.getInvalidationTracker().m35913b(this.f8148e);
    }

    /* renamed from: a */
    public int m35974a() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a(this.f8145b, this.f8144a.mo35876c());
        a.m35880a(this.f8144a);
        Cursor query = this.f8147d.query(a);
        try {
            if (query.moveToFirst()) {
                return query.getInt(0);
            }
            return 0;
        } finally {
            query.close();
            a.m35883a();
        }
    }

    /* renamed from: b */
    public boolean m35969b() {
        this.f8147d.getInvalidationTracker().m35908d();
        return LimitOffsetDataSource.super.isInvalid();
    }

    /* renamed from: a */
    public void m35971a(@NonNull PositionalDataSource.LoadInitialParams loadInitialParams, @NonNull PositionalDataSource.LoadInitialCallback<T> loadInitialCallback) {
        Throwable th;
        RoomSQLiteQuery mVar;
        List<T> list;
        int i;
        List<T> emptyList = Collections.emptyList();
        this.f8147d.beginTransaction();
        Cursor cursor = null;
        try {
            int a = m35974a();
            if (a != 0) {
                i = computeInitialLoadPosition(loadInitialParams, a);
                mVar = m35968b(i, computeInitialLoadSize(loadInitialParams, i, a));
                try {
                    cursor = this.f8147d.query(mVar);
                    list = m35972a(cursor);
                    this.f8147d.setTransactionSuccessful();
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    this.f8147d.endTransaction();
                    if (mVar != null) {
                        mVar.m35883a();
                    }
                    throw th;
                }
            } else {
                list = emptyList;
                mVar = null;
                i = 0;
            }
            if (cursor != null) {
                cursor.close();
            }
            this.f8147d.endTransaction();
            if (mVar != null) {
                mVar.m35883a();
            }
            loadInitialCallback.onResult(list, i, a);
        } catch (Throwable th3) {
            th = th3;
            mVar = null;
        }
    }

    /* renamed from: a */
    public void m35970a(@NonNull PositionalDataSource.LoadRangeParams loadRangeParams, @NonNull PositionalDataSource.LoadRangeCallback<T> loadRangeCallback) {
        loadRangeCallback.onResult(m35973a(loadRangeParams.startPosition, loadRangeParams.loadSize));
    }

    @NonNull
    /* renamed from: a */
    public List<T> m35973a(int i, int i2) {
        RoomSQLiteQuery b = m35968b(i, i2);
        if (this.f8149f) {
            this.f8147d.beginTransaction();
            Cursor cursor = null;
            try {
                cursor = this.f8147d.query(b);
                List<T> a = m35972a(cursor);
                this.f8147d.setTransactionSuccessful();
                return a;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                this.f8147d.endTransaction();
                b.m35883a();
            }
        } else {
            Cursor query = this.f8147d.query(b);
            try {
                return m35972a(query);
            } finally {
                query.close();
                b.m35883a();
            }
        }
    }

    /* renamed from: b */
    private RoomSQLiteQuery m35968b(int i, int i2) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m35879a(this.f8146c, this.f8144a.mo35876c() + 2);
        a.m35880a(this.f8144a);
        a.mo35872a(a.mo35876c() - 1, i2);
        a.mo35872a(a.mo35876c(), i);
        return a;
    }
}
