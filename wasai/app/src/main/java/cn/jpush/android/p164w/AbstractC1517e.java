package cn.jpush.android.p164w;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;

/* renamed from: cn.jpush.android.w.e */
/* loaded from: classes.dex */
public abstract class AbstractC1517e extends SQLiteOpenHelper {

    /* renamed from: c */
    private volatile SQLiteDatabase f7288c;

    /* renamed from: d */
    private volatile SQLiteDatabase f7289d;

    /* renamed from: g */
    private final Context f7292g;

    /* renamed from: h */
    private final String f7293h;

    /* renamed from: i */
    private final int f7294i;

    /* renamed from: j */
    private final SQLiteDatabase.CursorFactory f7295j;

    /* renamed from: a */
    private volatile int f7286a = 0;

    /* renamed from: b */
    private volatile int f7287b = 0;

    /* renamed from: e */
    private final Object f7290e = new Object();

    /* renamed from: f */
    private final Object f7291f = new Object();

    public AbstractC1517e(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f7292g = context;
        this.f7293h = str;
        this.f7294i = i;
        this.f7295j = cursorFactory;
    }

    /* renamed from: a */
    public boolean m17641a(boolean z) {
        try {
            if (z) {
                synchronized (this.f7290e) {
                    getWritableDatabase();
                    this.f7287b++;
                }
                return true;
            }
            synchronized (this.f7291f) {
                getReadableDatabase();
                this.f7286a++;
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: b */
    public void m17640b(boolean z) {
        boolean z2 = true;
        if (z) {
            synchronized (this.f7290e) {
                if (this.f7289d != null && this.f7289d.isOpen()) {
                    int i = this.f7287b - 1;
                    this.f7287b = i;
                    if (i > 0) {
                        z2 = false;
                    }
                }
                if (z2) {
                    this.f7287b = 0;
                    if (this.f7289d != null) {
                        this.f7289d.close();
                    }
                    this.f7289d = null;
                }
            }
            return;
        }
        synchronized (this.f7291f) {
            if (this.f7288c != null && this.f7288c.isOpen()) {
                int i2 = this.f7286a - 1;
                this.f7286a = i2;
                if (i2 > 0) {
                    z2 = false;
                }
            }
            if (z2) {
                this.f7286a = 0;
                if (this.f7288c != null) {
                    this.f7288c.close();
                }
                this.f7288c = null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    @Deprecated
    public void close() {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getReadableDatabase() {
        if (this.f7288c == null || !this.f7288c.isOpen()) {
            synchronized (this.f7291f) {
                if (this.f7288c == null || !this.f7288c.isOpen()) {
                    try {
                        getWritableDatabase();
                    } catch (SQLiteException unused) {
                    }
                    String path = this.f7292g.getDatabasePath(this.f7293h).getPath();
                    this.f7288c = SQLiteDatabase.openDatabase(path, this.f7295j, 1);
                    if (this.f7288c.getVersion() == this.f7294i) {
                        this.f7286a = 0;
                        onOpen(this.f7288c);
                    } else {
                        throw new SQLiteException("Can't upgrade read-only database from version " + this.f7288c.getVersion() + " to " + this.f7294i + ": " + path);
                    }
                }
            }
        }
        return this.f7288c;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public SQLiteDatabase getWritableDatabase() {
        if (this.f7289d == null || !this.f7289d.isOpen()) {
            synchronized (this.f7290e) {
                if (this.f7289d == null || !this.f7289d.isOpen()) {
                    this.f7287b = 0;
                    this.f7289d = super.getWritableDatabase();
                    if (Build.VERSION.SDK_INT >= 11) {
                        this.f7289d.enableWriteAheadLogging();
                    }
                }
            }
        }
        return this.f7289d;
    }
}
