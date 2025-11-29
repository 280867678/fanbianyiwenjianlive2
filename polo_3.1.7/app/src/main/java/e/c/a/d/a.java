package e.c.a.d;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.blmvl.blvl.db.UploadVideoTaskBeanDao;
import h.a.b.h.f;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* compiled from: DaoMaster.java */
/* loaded from: classes.dex */
public class a extends h.a.b.b {

    /* compiled from: DaoMaster.java */
    /* renamed from: e.c.a.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0074a extends b {
        public C0074a(Context context, String str) {
            super(context, str);
        }

        @Override // h.a.b.h.b
        public void a(h.a.b.h.a aVar, int i2, int i3) {
            Log.i("greenDAO", "Upgrading schema from version " + i2 + " to " + i3 + " by dropping all tables");
            a.b(aVar, true);
            a(aVar);
        }
    }

    /* compiled from: DaoMaster.java */
    /* loaded from: classes.dex */
    public static abstract class b extends h.a.b.h.b {
        public b(Context context, String str) {
            super(context, str, 1);
        }

        @Override // h.a.b.h.b
        public void a(h.a.b.h.a aVar) {
            Log.i("greenDAO", "Creating tables for schema version 1");
            a.a(aVar, false);
        }
    }

    public a(SQLiteDatabase sQLiteDatabase) {
        this(new f(sQLiteDatabase));
    }

    public static void a(h.a.b.h.a aVar, boolean z) {
        UploadVideoTaskBeanDao.a(aVar, z);
    }

    public static void b(h.a.b.h.a aVar, boolean z) {
        UploadVideoTaskBeanDao.b(aVar, z);
    }

    public a(h.a.b.h.a aVar) {
        super(aVar, 1);
        a(UploadVideoTaskBeanDao.class);
    }

    public e.c.a.d.b a() {
        return new e.c.a.d.b(this.f14715a, IdentityScopeType.Session, this.f14716b);
    }
}
