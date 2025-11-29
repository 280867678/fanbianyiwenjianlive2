package androidx.room.b2;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.paging.PositionalDataSource;
import androidx.room.RoomDatabase;
import androidx.room.i1;
import androidx.room.t1;
import b.k.a.f;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: LimitOffsetDataSource.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class a<T> extends PositionalDataSource<T> {

    /* renamed from: a  reason: collision with root package name */
    private final t1 f1807a;

    /* renamed from: b  reason: collision with root package name */
    private final String f1808b;

    /* renamed from: c  reason: collision with root package name */
    private final String f1809c;

    /* renamed from: d  reason: collision with root package name */
    private final RoomDatabase f1810d;
    private final i1.c e;
    private final boolean f;
    private final AtomicBoolean g;

    /* compiled from: LimitOffsetDataSource.java */
    /* renamed from: androidx.room.b2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0055a extends i1.c {
        C0055a(String[] strArr) {
            super(strArr);
        }

        @Override // androidx.room.i1.c
        public void a(@NonNull Set<String> set) {
            a.this.invalidate();
        }
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull f fVar, boolean z, @NonNull String... strArr) {
        this(roomDatabase, t1.a(fVar), z, strArr);
    }

    private void c() {
        if (this.g.compareAndSet(false, true)) {
            this.f1810d.getInvalidationTracker().b(this.e);
        }
    }

    public int a() {
        c();
        t1 b2 = t1.b(this.f1808b, this.f1807a.a());
        b2.a(this.f1807a);
        Cursor query = this.f1810d.query(b2);
        try {
            if (query.moveToFirst()) {
                return query.getInt(0);
            }
            return 0;
        } finally {
            query.close();
            b2.d();
        }
    }

    @NonNull
    protected abstract List<T> a(@NonNull Cursor cursor);

    public boolean b() {
        c();
        this.f1810d.getInvalidationTracker().d();
        return a.super.isInvalid();
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull f fVar, boolean z, boolean z2, @NonNull String... strArr) {
        this(roomDatabase, t1.a(fVar), z, z2, strArr);
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull t1 t1Var, boolean z, @NonNull String... strArr) {
        this(roomDatabase, t1Var, z, true, strArr);
    }

    protected a(@NonNull RoomDatabase roomDatabase, @NonNull t1 t1Var, boolean z, boolean z2, @NonNull String... strArr) {
        this.g = new AtomicBoolean(false);
        this.f1810d = roomDatabase;
        this.f1807a = t1Var;
        this.f = z;
        this.f1808b = "SELECT COUNT(*) FROM ( " + this.f1807a.c() + " )";
        this.f1809c = "SELECT * FROM ( " + this.f1807a.c() + " ) LIMIT ? OFFSET ?";
        this.e = new C0055a(strArr);
        if (z2) {
            c();
        }
    }

    private t1 b(int i, int i2) {
        t1 b2 = t1.b(this.f1809c, this.f1807a.a() + 2);
        b2.a(this.f1807a);
        b2.a(b2.a() - 1, i2);
        b2.a(b2.a(), i);
        return b2;
    }

    public void a(@NonNull PositionalDataSource.LoadInitialParams loadInitialParams, @NonNull PositionalDataSource.LoadInitialCallback<T> loadInitialCallback) {
        Throwable th;
        t1 t1Var;
        List<T> list;
        int i;
        c();
        List<T> emptyList = Collections.emptyList();
        this.f1810d.beginTransaction();
        Cursor cursor = null;
        try {
            int a2 = a();
            if (a2 != 0) {
                i = computeInitialLoadPosition(loadInitialParams, a2);
                t1Var = b(i, computeInitialLoadSize(loadInitialParams, i, a2));
                try {
                    cursor = this.f1810d.query(t1Var);
                    list = a(cursor);
                    this.f1810d.setTransactionSuccessful();
                } catch (Throwable th2) {
                    th = th2;
                    if (cursor != null) {
                        cursor.close();
                    }
                    this.f1810d.endTransaction();
                    if (t1Var != null) {
                        t1Var.d();
                    }
                    throw th;
                }
            } else {
                list = emptyList;
                t1Var = null;
                i = 0;
            }
            if (cursor != null) {
                cursor.close();
            }
            this.f1810d.endTransaction();
            if (t1Var != null) {
                t1Var.d();
            }
            loadInitialCallback.onResult(list, i, a2);
        } catch (Throwable th3) {
            th = th3;
            t1Var = null;
        }
    }

    public void a(@NonNull PositionalDataSource.LoadRangeParams loadRangeParams, @NonNull PositionalDataSource.LoadRangeCallback<T> loadRangeCallback) {
        loadRangeCallback.onResult(a(loadRangeParams.startPosition, loadRangeParams.loadSize));
    }

    @NonNull
    public List<T> a(int i, int i2) {
        t1 b2 = b(i, i2);
        if (this.f) {
            this.f1810d.beginTransaction();
            Cursor cursor = null;
            try {
                cursor = this.f1810d.query(b2);
                List<T> a2 = a(cursor);
                this.f1810d.setTransactionSuccessful();
                return a2;
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
                this.f1810d.endTransaction();
                b2.d();
            }
        } else {
            Cursor query = this.f1810d.query(b2);
            try {
                return a(query);
            } finally {
                query.close();
                b2.d();
            }
        }
    }
}
