package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.C6369cg;

/* renamed from: com.xiaomi.push.ci */
/* loaded from: classes2.dex */
class RunnableC6376ci implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f24168a;

    /* renamed from: a */
    final /* synthetic */ C6369cg.AbstractRunnableC6370a f24169a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6376ci(C6369cg.AbstractRunnableC6370a aVar, Context context) {
        this.f24169a = aVar;
        this.f24168a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Exception e;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.f24169a.mo2405a();
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.beginTransaction();
                    this.f24169a.mo2401a(this.f24168a, sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                }
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC6188c.m3170a(e);
                        this.f24169a.mo2402a(this.f24168a);
                    }
                }
                if (this.f24169a.f24149a != null) {
                    this.f24169a.f24149a.close();
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e3) {
                        AbstractC6188c.m3170a(e3);
                        this.f24169a.mo2402a(this.f24168a);
                        throw th;
                    }
                }
                if (this.f24169a.f24149a != null) {
                    this.f24169a.f24149a.close();
                }
                this.f24169a.mo2402a(this.f24168a);
                throw th;
            }
        } catch (Exception e4) {
            AbstractC6188c.m3170a(e4);
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e5) {
                    e = e5;
                    AbstractC6188c.m3170a(e);
                    this.f24169a.mo2402a(this.f24168a);
                }
            }
            if (this.f24169a.f24149a != null) {
                this.f24169a.f24149a.close();
            }
        }
        this.f24169a.mo2402a(this.f24168a);
    }
}
