package d.l.c;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import d.l.a.a.a.c;
import d.l.c.y0;

/* loaded from: classes.dex */
class a1 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ Context f10041a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ y0.a f10042b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a1(y0.a aVar, Context context) {
        this.f10042b = aVar;
        this.f10041a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Exception e2;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.f10042b.a();
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.beginTransaction();
                    this.f10042b.a(this.f10041a, sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                }
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e3) {
                        e2 = e3;
                        c.a(e2);
                        this.f10042b.a(this.f10041a);
                    }
                }
                if (this.f10042b.f11028b != null) {
                    this.f10042b.f11028b.close();
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e4) {
                        c.a(e4);
                        this.f10042b.a(this.f10041a);
                        throw th;
                    }
                }
                if (this.f10042b.f11028b != null) {
                    this.f10042b.f11028b.close();
                }
                this.f10042b.a(this.f10041a);
                throw th;
            }
        } catch (Exception e5) {
            c.a(e5);
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e6) {
                    e2 = e6;
                    c.a(e2);
                    this.f10042b.a(this.f10041a);
                }
            }
            if (this.f10042b.f11028b != null) {
                this.f10042b.f11028b.close();
            }
        }
        this.f10042b.a(this.f10041a);
    }
}
