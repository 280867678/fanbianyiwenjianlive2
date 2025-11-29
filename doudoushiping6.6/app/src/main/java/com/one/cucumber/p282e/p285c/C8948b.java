package com.one.cucumber.p282e.p285c;

import com.one.cucumber.constants.C8917j;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.e.c.b */
/* loaded from: classes3.dex */
public class C8948b implements DbManager.DbUpgradeListener {

    /* renamed from: b */
    private static volatile C8948b f29472b;

    /* renamed from: a */
    private final DbManager f29473a = C21620x.getDb(new DbManager.DaoConfig().setDbName(C8917j.C8919b.f29398b).setDbVersion(2).setDbOpenListener($$Lambda$b$4Aa7fsTRl6Q3Qmulu_AA6L6Pqv4.INSTANCE).setDbUpgradeListener(this));

    @Override // org.xutils.DbManager.DbUpgradeListener
    public void onUpgrade(DbManager dbManager, int i, int i2) {
    }

    private C8948b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m41256a(DbManager dbManager) {
        dbManager.getDatabase().enableWriteAheadLogging();
    }

    public static C8948b getInstance() {
        if (f29472b == null) {
            synchronized (C8948b.class) {
                if (f29472b == null) {
                    f29472b = new C8948b();
                }
            }
        }
        return f29472b;
    }

    public DbManager getDbManager() {
        return this.f29473a;
    }

    public void dropDB() {
        try {
            this.f29473a.dropDb();
        } catch (DbException e) {
            e.printStackTrace();
        }
    }
}
