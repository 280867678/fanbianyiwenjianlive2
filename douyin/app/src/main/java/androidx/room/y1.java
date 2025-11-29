package androidx.room;

import androidx.annotation.RestrictTo;
import b.k.a.h;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: SharedSQLiteStatement.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* loaded from: classes.dex */
public abstract class y1 {
    private final RoomDatabase mDatabase;
    private final AtomicBoolean mLock = new AtomicBoolean(false);
    private volatile h mStmt;

    public y1(RoomDatabase roomDatabase) {
        this.mDatabase = roomDatabase;
    }

    private h createNewStatement() {
        return this.mDatabase.compileStatement(createQuery());
    }

    private h getStmt(boolean z) {
        if (!z) {
            return createNewStatement();
        }
        if (this.mStmt == null) {
            this.mStmt = createNewStatement();
        }
        return this.mStmt;
    }

    public h acquire() {
        assertNotMainThread();
        return getStmt(this.mLock.compareAndSet(false, true));
    }

    protected void assertNotMainThread() {
        this.mDatabase.assertNotMainThread();
    }

    protected abstract String createQuery();

    public void release(h hVar) {
        if (hVar == this.mStmt) {
            this.mLock.set(false);
        }
    }
}
