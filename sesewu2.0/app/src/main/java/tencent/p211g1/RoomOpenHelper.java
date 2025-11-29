package tencent.p211g1;

import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: tencent.g1.i */
/* loaded from: classes.dex */
public class RoomOpenHelper extends SupportSQLiteOpenHelper.AbstractC2812a {

    /* renamed from: b */
    public DatabaseConfiguration f9555b;

    /* renamed from: c */
    public final AbstractC2083a f9556c;

    /* compiled from: RoomOpenHelper.java */
    /* renamed from: tencent.g1.i$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2083a {

        /* renamed from: a */
        public final int f9557a;

        public AbstractC2083a(int i) {
            this.f9557a = i;
        }

        /* renamed from: a */
        public abstract void mo8504a(SupportSQLiteDatabase bVar);

        /* renamed from: b */
        public abstract C2084b mo8503b(SupportSQLiteDatabase bVar);
    }

    /* compiled from: RoomOpenHelper.java */
    /* renamed from: tencent.g1.i$b */
    /* loaded from: classes.dex */
    public static class C2084b {

        /* renamed from: a */
        public final boolean f9558a;

        /* renamed from: b */
        public final String f9559b;

        public C2084b(boolean z, String str) {
            this.f9558a = z;
            this.f9559b = str;
        }
    }

    public RoomOpenHelper(DatabaseConfiguration bVar, AbstractC2083a aVar, String str, String str2) {
        super(aVar.f9557a);
        this.f9555b = bVar;
        this.f9556c = aVar;
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2812a
    /* renamed from: b */
    public void mo7557b(SupportSQLiteDatabase bVar) {
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b A[ORIG_RETURN, RETURN] */
    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2812a
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7556c(tencent.p335k1.SupportSQLiteDatabase r4) {
        /*
            r3 = this;
            r0 = r4
            tencent.l1.a r0 = (tencent.p366l1.FrameworkSQLiteDatabase) r0
            tencent.k1.a r1 = new tencent.k1.a
            java.lang.String r2 = "SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'"
            r1.<init>(r2)
            android.database.Cursor r0 = r0.mo7267r(r1)
            boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L6c
            r2 = 0
            if (r1 == 0) goto L1d
            int r1 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L6c
            if (r1 != 0) goto L1d
            r1 = 1
            goto L1e
        L1d:
            r1 = r2
        L1e:
            r0.close()
            tencent.g1.i$a r0 = r3.f9556c
            r0.mo8504a(r4)
            if (r1 != 0) goto L48
            tencent.g1.i$a r0 = r3.f9556c
            tencent.g1.i$b r0 = r0.mo8503b(r4)
            boolean r1 = r0.f9558a
            if (r1 == 0) goto L33
            goto L48
        L33:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r1 = "Pre-packaged database has an invalid schema: "
            java.lang.StringBuilder r1 = tencent.p583s1.outline.m3646T(r1)
            java.lang.String r0 = r0.f9559b
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            r4.<init>(r0)
            throw r4
        L48:
            r3.m8505g(r4)
            tencent.g1.i$a r4 = r3.f9556c
            com.qq.ssw.v2.nidongde.sg.db.SGRoomDatabase_Impl$a r4 = (com.p003qq.ssw.p004v2.nidongde.p016sg.p017db.SGRoomDatabase_Impl.C0510a) r4
            com.qq.ssw.v2.nidongde.sg.db.SGRoomDatabase_Impl r0 = com.p003qq.ssw.p004v2.nidongde.p016sg.p017db.SGRoomDatabase_Impl.this
            java.util.List<tencent.g1.h$b> r0 = r0.f9537g
            if (r0 == 0) goto L6b
            int r0 = r0.size()
        L59:
            if (r2 >= r0) goto L6b
            com.qq.ssw.v2.nidongde.sg.db.SGRoomDatabase_Impl r1 = com.p003qq.ssw.p004v2.nidongde.p016sg.p017db.SGRoomDatabase_Impl.this
            java.util.List<tencent.g1.h$b> r1 = r1.f9537g
            java.lang.Object r1 = r1.get(r2)
            tencent.g1.h$b r1 = (tencent.p211g1.RoomDatabase.AbstractC2080b) r1
            java.util.Objects.requireNonNull(r1)
            int r2 = r2 + 1
            goto L59
        L6b:
            return
        L6c:
            r4 = move-exception
            r0.close()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p211g1.RoomOpenHelper.mo7556c(tencent.k1.b):void");
    }

    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2812a
    /* renamed from: d */
    public void mo7555d(SupportSQLiteDatabase bVar, int i, int i2) {
        mo7553f(bVar, i, i2);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0081 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2812a
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7554e(tencent.p335k1.SupportSQLiteDatabase r8) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p211g1.RoomOpenHelper.mo7554e(tencent.k1.b):void");
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0077 A[EDGE_INSN: B:78:0x0077->B:34:0x0077 ?: BREAK  , SYNTHETIC] */
    @Override // tencent.p335k1.SupportSQLiteOpenHelper.AbstractC2812a
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo7553f(tencent.p335k1.SupportSQLiteDatabase r12, int r13, int r14) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p211g1.RoomOpenHelper.mo7553f(tencent.k1.b, int, int):void");
    }

    /* renamed from: g */
    public final void m8505g(SupportSQLiteDatabase bVar) {
        bVar.mo7269n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        bVar.mo7269n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '76f3685801da9fbde540a9cf82edef7b')");
    }
}
