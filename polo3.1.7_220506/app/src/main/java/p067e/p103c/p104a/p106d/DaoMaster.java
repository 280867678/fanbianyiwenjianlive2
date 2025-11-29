package p067e.p103c.p104a.p106d;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.blmvl.blvl.p011db.UploadVideoTaskBeanDao;
import org.greenrobot.greendao.identityscope.IdentityScopeType;
import org1.greenrobot.greendao.AbstractDaoMaster;
import org1.greenrobot.greendao.p530h.Database;
import org1.greenrobot.greendao.p530h.DatabaseOpenHelper;
import org1.greenrobot.greendao.p530h.StandardDatabase;

/* renamed from: e.c.a.d.a */
/* loaded from: classes.dex */
public class DaoMaster extends AbstractDaoMaster {

    /* compiled from: DaoMaster.java */
    /* renamed from: e.c.a.d.a$a */
    /* loaded from: classes.dex */
    public static class C4079a extends AbstractC4080b {
        public C4079a(Context context, String str) {
            super(context, str);
        }

        @Override // p522h.p523a.p528b.p530h.DatabaseOpenHelper
        /* renamed from: a */
        public void mo231a(Database aVar, int i, int i2) {
            Log.i("greenDAO", "Upgrading schema from version " + i + " to " + i2 + " by dropping all tables");
            DaoMaster.m10182b(aVar, true);
            mo232a(aVar);
        }
    }

    /* compiled from: DaoMaster.java */
    /* renamed from: e.c.a.d.a$b */
    /* loaded from: classes.dex */
    public static abstract class AbstractC4080b extends DatabaseOpenHelper {
        public AbstractC4080b(Context context, String str) {
            super(context, str, 1);
        }

        @Override // p522h.p523a.p528b.p530h.DatabaseOpenHelper
        /* renamed from: a */
        public void mo232a(Database aVar) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            DaoMaster.m10183a(aVar, false);
        }
    }

    public DaoMaster(SQLiteDatabase sQLiteDatabase) {
        this(new StandardDatabase(sQLiteDatabase));
    }

    /* renamed from: a */
    public static void m10183a(Database aVar, boolean z) {
        UploadVideoTaskBeanDao.m20580a(aVar, z);
    }

    /* renamed from: b */
    public static void m10182b(Database aVar, boolean z) {
        UploadVideoTaskBeanDao.m20577b(aVar, z);
    }

    public DaoMaster(Database aVar) {
        super(aVar, 1);
        m240a(UploadVideoTaskBeanDao.class);
    }

    /* renamed from: a */
    public DaoSession m10184a() {
        return new DaoSession(this.f21011a, IdentityScopeType.Session, this.f21012b);
    }
}
