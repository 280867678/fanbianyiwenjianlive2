package d.c.c.c.c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import d.c.c.c.c.a.a;
import d.c.c.c.m.j;

/* compiled from: NpthDataManager.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    private static volatile b f7530c;

    /* renamed from: a  reason: collision with root package name */
    private d.c.c.c.c.c.b f7531a;

    /* renamed from: b  reason: collision with root package name */
    private SQLiteDatabase f7532b;

    private b() {
    }

    public static b a() {
        if (f7530c == null) {
            synchronized (b.class) {
                if (f7530c == null) {
                    f7530c = new b();
                }
            }
        }
        return f7530c;
    }

    public void a(Context context) {
        try {
            this.f7532b = new d(context).getWritableDatabase();
        } catch (Throwable th) {
            j.b(th);
        }
        this.f7531a = new d.c.c.c.c.c.b();
    }

    public synchronized void a(a aVar) {
        if (this.f7531a != null) {
            this.f7531a.a(this.f7532b, aVar);
        }
    }

    public synchronized boolean a(String str) {
        if (this.f7531a == null) {
            return false;
        }
        return this.f7531a.a(this.f7532b, str);
    }
}
