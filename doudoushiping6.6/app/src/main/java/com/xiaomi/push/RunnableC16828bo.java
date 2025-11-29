package com.xiaomi.push;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16821bm;

/* renamed from: com.xiaomi.push.bo */
/* loaded from: classes3.dex */
class RunnableC16828bo implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52825a;

    /* renamed from: b */
    final /* synthetic */ C16821bm.AbstractRunnableC16822a f52826b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16828bo(C16821bm.AbstractRunnableC16822a aVar, Context context) {
        this.f52826b = aVar;
        this.f52825a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Exception e;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            try {
                sQLiteDatabase = this.f52826b.mo21279d();
                if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
                    sQLiteDatabase.beginTransaction();
                    this.f52826b.mo21277a(this.f52825a, sQLiteDatabase);
                    sQLiteDatabase.setTransactionSuccessful();
                }
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e2) {
                        e = e2;
                        AbstractC16662c.m22020a(e);
                        this.f52826b.mo21278a(this.f52825a);
                    }
                }
                if (this.f52826b.f52807c != null) {
                    this.f52826b.f52807c.close();
                }
            } catch (Throwable th) {
                if (sQLiteDatabase != null) {
                    try {
                        sQLiteDatabase.endTransaction();
                    } catch (Exception e3) {
                        AbstractC16662c.m22020a(e3);
                        this.f52826b.mo21278a(this.f52825a);
                        throw th;
                    }
                }
                if (this.f52826b.f52807c != null) {
                    this.f52826b.f52807c.close();
                }
                this.f52826b.mo21278a(this.f52825a);
                throw th;
            }
        } catch (Exception e4) {
            AbstractC16662c.m22020a(e4);
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Exception e5) {
                    e = e5;
                    AbstractC16662c.m22020a(e);
                    this.f52826b.mo21278a(this.f52825a);
                }
            }
            if (this.f52826b.f52807c != null) {
                this.f52826b.f52807c.close();
            }
        }
        this.f52826b.mo21278a(this.f52825a);
    }
}
