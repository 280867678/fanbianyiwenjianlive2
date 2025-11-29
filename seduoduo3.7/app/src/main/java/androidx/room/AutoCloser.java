package androidx.room;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.arch.core.util.Function;
import androidx.room.util.SneakyThrow;
import androidx.sqlite.p009db.SupportSQLiteDatabase;
import androidx.sqlite.p009db.SupportSQLiteOpenHelper;
import java.io.IOException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class AutoCloser {

    /* renamed from: e */
    public final long f5522e;
    @NonNull

    /* renamed from: f */
    public final Executor f5523f;
    @Nullable

    /* renamed from: i */
    public SupportSQLiteDatabase f5526i;
    @Nullable

    /* renamed from: a */
    public SupportSQLiteOpenHelper f5518a = null;
    @NonNull

    /* renamed from: b */
    public final Handler f5519b = new Handler(Looper.getMainLooper());
    @Nullable

    /* renamed from: c */
    public Runnable f5520c = null;
    @NonNull

    /* renamed from: d */
    public final Object f5521d = new Object();

    /* renamed from: g */
    public int f5524g = 0;

    /* renamed from: h */
    public long f5525h = SystemClock.uptimeMillis();

    /* renamed from: j */
    public boolean f5527j = false;

    /* renamed from: k */
    public final Runnable f5528k = new Runnable() { // from class: androidx.room.AutoCloser.1
        @Override // java.lang.Runnable
        public void run() {
            AutoCloser autoCloser = AutoCloser.this;
            autoCloser.f5523f.execute(autoCloser.f5529l);
        }
    };
    @NonNull

    /* renamed from: l */
    public final Runnable f5529l = new Runnable() { // from class: androidx.room.AutoCloser.2
        @Override // java.lang.Runnable
        public void run() {
            synchronized (AutoCloser.this.f5521d) {
                if (SystemClock.uptimeMillis() - AutoCloser.this.f5525h >= AutoCloser.this.f5522e) {
                    if (AutoCloser.this.f5524g == 0) {
                        if (AutoCloser.this.f5520c != null) {
                            AutoCloser.this.f5520c.run();
                            if (AutoCloser.this.f5526i != null && AutoCloser.this.f5526i.isOpen()) {
                                try {
                                    AutoCloser.this.f5526i.close();
                                    AutoCloser.this.f5526i = null;
                                } catch (IOException e) {
                                    SneakyThrow.m36817a((Exception) e);
                                    throw null;
                                }
                            }
                            return;
                        }
                        throw new IllegalStateException("mOnAutoCloseCallback is null but it should have been set before use. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
                    }
                }
            }
        }
    };

    public AutoCloser(long j, @NonNull TimeUnit timeUnit, @NonNull Executor executor) {
        this.f5522e = timeUnit.toMillis(j);
        this.f5523f = executor;
    }

    /* renamed from: a */
    public void m36947a(@NonNull SupportSQLiteOpenHelper supportSQLiteOpenHelper) {
        if (this.f5518a != null) {
            Log.e("ROOM", "AutoCloser initialized multiple times. Please file a bug against room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
        } else {
            this.f5518a = supportSQLiteOpenHelper;
        }
    }

    /* renamed from: b */
    public void m36945b() {
        synchronized (this.f5521d) {
            if (this.f5524g > 0) {
                this.f5524g--;
                if (this.f5524g == 0) {
                    if (this.f5526i != null) {
                        this.f5519b.postDelayed(this.f5528k, this.f5522e);
                    } else {
                        return;
                    }
                }
                return;
            }
            throw new IllegalStateException("ref count is 0 or lower but we're supposed to decrement");
        }
    }

    @Nullable
    /* renamed from: c */
    public SupportSQLiteDatabase m36944c() {
        SupportSQLiteDatabase supportSQLiteDatabase;
        synchronized (this.f5521d) {
            supportSQLiteDatabase = this.f5526i;
        }
        return supportSQLiteDatabase;
    }

    @NonNull
    /* renamed from: d */
    public SupportSQLiteDatabase m36943d() {
        synchronized (this.f5521d) {
            this.f5519b.removeCallbacks(this.f5528k);
            this.f5524g++;
            if (this.f5527j) {
                throw new IllegalStateException("Attempting to open already closed database.");
            } else if (this.f5526i != null && this.f5526i.isOpen()) {
                return this.f5526i;
            } else if (this.f5518a != null) {
                this.f5526i = this.f5518a.getWritableDatabase();
                return this.f5526i;
            } else {
                throw new IllegalStateException("AutoCloser has not been initialized. Please file a bug against Room at: https://issuetracker.google.com/issues/new?component=413107&template=1096568");
            }
        }
    }

    /* renamed from: e */
    public boolean m36942e() {
        return !this.f5527j;
    }

    @Nullable
    /* renamed from: a */
    public <V> V m36948a(@NonNull Function<SupportSQLiteDatabase, V> function) {
        try {
            return function.apply(m36943d());
        } finally {
            m36945b();
        }
    }

    /* renamed from: a */
    public void m36949a() throws IOException {
        synchronized (this.f5521d) {
            this.f5527j = true;
            if (this.f5526i != null) {
                this.f5526i.close();
            }
            this.f5526i = null;
        }
    }

    /* renamed from: a */
    public void m36946a(Runnable runnable) {
        this.f5520c = runnable;
    }
}
