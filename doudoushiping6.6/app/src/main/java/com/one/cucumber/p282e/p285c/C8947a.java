package com.one.cucumber.p282e.p285c;

import com.one.cucumber.constants.C8899c;
import com.one.cucumber.p282e.p283a.C8936b;
import org.xutils.C21620x;
import org.xutils.DbManager;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.e.c.a */
/* loaded from: classes3.dex */
public class C8947a implements DbManager.DbUpgradeListener {

    /* renamed from: b */
    private static volatile C8947a f29470b;

    /* renamed from: a */
    private DbManager f29471a = C21620x.getDb(new DbManager.DaoConfig().setDbName(C8899c.C8900a.f28955b).setDbVersion(2).setDbOpenListener($$Lambda$a$t9bI_6IZsSVdg_YroIihpqBYUA.INSTANCE).setDbUpgradeListener(this));

    private C8947a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static /* synthetic */ void m41257a(DbManager dbManager) {
        dbManager.getDatabase().enableWriteAheadLogging();
    }

    public static C8947a getInstance() {
        if (f29470b == null) {
            synchronized (C8947a.class) {
                if (f29470b == null) {
                    f29470b = new C8947a();
                }
            }
        }
        return f29470b;
    }

    @Override // org.xutils.DbManager.DbUpgradeListener
    public void onUpgrade(DbManager dbManager, int i, int i2) {
        if (i2 == 2) {
            try {
                dbManager.addColumn(C8936b.class, "h");
                dbManager.addColumn(C8936b.class, "i");
            } catch (DbException e) {
                e.printStackTrace();
            }
        }
    }

    public DbManager getDbManager() {
        return this.f29471a;
    }

    public void dropDB() {
        try {
            this.f29471a.dropDb();
        } catch (DbException e) {
            e.printStackTrace();
        }
    }
}
