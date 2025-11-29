package androidx.room.p056b;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.p043h.p044a.SupportSQLiteQuery;
import androidx.paging.PositionalDataSource;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import java.util.Collections;
import java.util.List;
import java.util.Set;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.room.b.a */
/* loaded from: classes.dex */
public abstract class LimitOffsetDataSource<T> extends PositionalDataSource<T> {

    /* renamed from: a */
    private final RoomSQLiteQuery f6834a;

    /* renamed from: b */
    private final String f6835b;

    /* renamed from: c */
    private final String f6836c;

    /* renamed from: d */
    private final RoomDatabase f6837d;

    /* renamed from: e */
    private final InvalidationTracker.AbstractC0924b f6838e;

    /* renamed from: f */
    private final boolean f6839f;

    /* renamed from: a */
    protected abstract List<T> m31934a(Cursor cursor);

    protected LimitOffsetDataSource(RoomDatabase roomDatabase, SupportSQLiteQuery fVar, boolean z, String... strArr) {
        this(roomDatabase, RoomSQLiteQuery.m31884a(fVar), z, strArr);
    }

    protected LimitOffsetDataSource(RoomDatabase roomDatabase, RoomSQLiteQuery hVar, boolean z, String... strArr) {
        this.f6837d = roomDatabase;
        this.f6834a = hVar;
        this.f6839f = z;
        this.f6835b = "SELECT COUNT(*) FROM ( " + this.f6834a.mo31881b() + " )";
        this.f6836c = "SELECT * FROM ( " + this.f6834a.mo31881b() + " ) LIMIT ? OFFSET ?";
        this.f6838e = new InvalidationTracker.AbstractC0924b(strArr) { // from class: androidx.room.b.a.1
            @Override // androidx.room.InvalidationTracker.AbstractC0924b
            public void onInvalidated(@NonNull Set<String> set) {
                LimitOffsetDataSource.this.invalidate();
            }
        };
        roomDatabase.getInvalidationTracker().m31909b(this.f6838e);
    }

    /* renamed from: a */
    public int m31936a() {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a(this.f6835b, this.f6834a.mo31879c());
        a.m31883a(this.f6834a);
        Cursor query = this.f6837d.query(a);
        try {
            if (query.moveToFirst()) {
                return query.getInt(0);
            }
            return 0;
        } finally {
            query.close();
            a.m31886a();
        }
    }

    /* renamed from: b */
    public boolean m31931b() {
        this.f6837d.getInvalidationTracker().m31908c();
        return LimitOffsetDataSource.super.isInvalid();
    }

    /* renamed from: a */
    public void m31933a(@NonNull PositionalDataSource.LoadInitialParams loadInitialParams, @NonNull PositionalDataSource.LoadInitialCallback<T> loadInitialCallback) {
        int a = m31936a();
        if (a == 0) {
            loadInitialCallback.onResult(Collections.emptyList(), 0, 0);
            return;
        }
        int computeInitialLoadPosition = computeInitialLoadPosition(loadInitialParams, a);
        int computeInitialLoadSize = computeInitialLoadSize(loadInitialParams, computeInitialLoadPosition, a);
        List<T> a2 = m31935a(computeInitialLoadPosition, computeInitialLoadSize);
        if (a2 == null || a2.size() != computeInitialLoadSize) {
            invalidate();
        } else {
            loadInitialCallback.onResult(a2, computeInitialLoadPosition, a);
        }
    }

    /* renamed from: a */
    public void m31932a(@NonNull PositionalDataSource.LoadRangeParams loadRangeParams, @NonNull PositionalDataSource.LoadRangeCallback<T> loadRangeCallback) {
        List<T> a = m31935a(loadRangeParams.startPosition, loadRangeParams.loadSize);
        if (a != null) {
            loadRangeCallback.onResult(a);
        } else {
            invalidate();
        }
    }

    @Nullable
    /* renamed from: a */
    public List<T> m31935a(int i, int i2) {
        RoomSQLiteQuery a = RoomSQLiteQuery.m31882a(this.f6836c, this.f6834a.mo31879c() + 2);
        a.m31883a(this.f6834a);
        a.mo31875a(a.mo31879c() - 1, i2);
        a.mo31875a(a.mo31879c(), i);
        if (this.f6839f) {
            this.f6837d.beginTransaction();
            Cursor cursor = null;
            try {
                cursor = this.f6837d.query(a);
                List<T> a2 = m31934a(cursor);
                this.f6837d.setTransactionSuccessful();
                return a2;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                this.f6837d.endTransaction();
                a.m31886a();
            }
        } else {
            Cursor query = this.f6837d.query(a);
            try {
                return m31934a(query);
            } finally {
                query.close();
                a.m31886a();
            }
        }
    }
}
