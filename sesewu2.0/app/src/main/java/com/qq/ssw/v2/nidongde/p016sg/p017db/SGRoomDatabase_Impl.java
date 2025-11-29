package com.qq.ssw.v2.nidongde.p016sg.p017db;

import android.content.Context;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import tencent.p211g1.DatabaseConfiguration;
import tencent.p211g1.InvalidationTracker;
import tencent.p211g1.RoomOpenHelper;
import tencent.p273i1.TableInfo;
import tencent.p293il.SGDao;
import tencent.p293il.SGDao_Impl;
import tencent.p335k1.SupportSQLiteDatabase;
import tencent.p335k1.SupportSQLiteOpenHelper;

/* renamed from: com.qq.ssw.v2.nidongde.sg.db.SGRoomDatabase_Impl */
/* loaded from: classes.dex */
public final class SGRoomDatabase_Impl extends SGRoomDatabase {

    /* renamed from: m */
    public volatile SGDao f2951m;

    /* renamed from: com.qq.ssw.v2.nidongde.sg.db.SGRoomDatabase_Impl$a */
    /* loaded from: classes.dex */
    public class C0510a extends RoomOpenHelper.AbstractC2083a {
        public C0510a(int i) {
            super(i);
        }

        @Override // tencent.p211g1.RoomOpenHelper.AbstractC2083a
        /* renamed from: a */
        public void mo8504a(SupportSQLiteDatabase bVar) {
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `sg_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `sg_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `cover` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `qk_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `qk_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `coverpath` TEXT NOT NULL, `videopath` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `xrk_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `xrk_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `cover` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `ytb_sort` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS `ytb_video` (`id` INTEGER NOT NULL, `title` TEXT NOT NULL, `sort_id` INTEGER NOT NULL, `coverpath` TEXT NOT NULL, `videopath` TEXT NOT NULL, PRIMARY KEY(`id`))");
            bVar.mo7269n("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            bVar.mo7269n("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '76f3685801da9fbde540a9cf82edef7b')");
        }

        @Override // tencent.p211g1.RoomOpenHelper.AbstractC2083a
        /* renamed from: b */
        public RoomOpenHelper.C2084b mo8503b(SupportSQLiteDatabase bVar) {
            HashMap hashMap = new HashMap(2);
            hashMap.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap.put("name", new TableInfo.C2349a("name", "TEXT", true, 0, null, 1));
            TableInfo cVar = new TableInfo("sg_sort", hashMap, new HashSet(0), new HashSet(0));
            TableInfo a = TableInfo.m8212a(bVar, "sg_sort");
            if (!cVar.equals(a)) {
                return new RoomOpenHelper.C2084b(false, "sg_sort(com.qq.ssw.v2.nidongde.sg.db.model.SGSort).\n Expected:\n" + cVar + "\n Found:\n" + a);
            }
            HashMap hashMap2 = new HashMap(4);
            hashMap2.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap2.put("title", new TableInfo.C2349a("title", "TEXT", true, 0, null, 1));
            hashMap2.put("sort_id", new TableInfo.C2349a("sort_id", "INTEGER", true, 0, null, 1));
            hashMap2.put("cover", new TableInfo.C2349a("cover", "TEXT", true, 0, null, 1));
            TableInfo cVar2 = new TableInfo("sg_video", hashMap2, new HashSet(0), new HashSet(0));
            TableInfo a2 = TableInfo.m8212a(bVar, "sg_video");
            if (!cVar2.equals(a2)) {
                return new RoomOpenHelper.C2084b(false, "sg_video(com.qq.ssw.v2.nidongde.sg.db.model.SGVideo).\n Expected:\n" + cVar2 + "\n Found:\n" + a2);
            }
            HashMap hashMap3 = new HashMap(2);
            hashMap3.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap3.put("name", new TableInfo.C2349a("name", "TEXT", true, 0, null, 1));
            TableInfo cVar3 = new TableInfo("qk_sort", hashMap3, new HashSet(0), new HashSet(0));
            TableInfo a3 = TableInfo.m8212a(bVar, "qk_sort");
            if (!cVar3.equals(a3)) {
                return new RoomOpenHelper.C2084b(false, "qk_sort(com.qq.ssw.v2.nidongde.sg.db.model.QKSort).\n Expected:\n" + cVar3 + "\n Found:\n" + a3);
            }
            HashMap hashMap4 = new HashMap(5);
            hashMap4.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap4.put("title", new TableInfo.C2349a("title", "TEXT", true, 0, null, 1));
            hashMap4.put("sort_id", new TableInfo.C2349a("sort_id", "INTEGER", true, 0, null, 1));
            hashMap4.put("coverpath", new TableInfo.C2349a("coverpath", "TEXT", true, 0, null, 1));
            hashMap4.put("videopath", new TableInfo.C2349a("videopath", "TEXT", true, 0, null, 1));
            TableInfo cVar4 = new TableInfo("qk_video", hashMap4, new HashSet(0), new HashSet(0));
            TableInfo a4 = TableInfo.m8212a(bVar, "qk_video");
            if (!cVar4.equals(a4)) {
                return new RoomOpenHelper.C2084b(false, "qk_video(com.qq.ssw.v2.nidongde.sg.db.model.QKVideo).\n Expected:\n" + cVar4 + "\n Found:\n" + a4);
            }
            HashMap hashMap5 = new HashMap(2);
            hashMap5.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap5.put("name", new TableInfo.C2349a("name", "TEXT", true, 0, null, 1));
            TableInfo cVar5 = new TableInfo("xrk_sort", hashMap5, new HashSet(0), new HashSet(0));
            TableInfo a5 = TableInfo.m8212a(bVar, "xrk_sort");
            if (!cVar5.equals(a5)) {
                return new RoomOpenHelper.C2084b(false, "xrk_sort(com.qq.ssw.v2.nidongde.sg.db.model.XRKSort).\n Expected:\n" + cVar5 + "\n Found:\n" + a5);
            }
            HashMap hashMap6 = new HashMap(4);
            hashMap6.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap6.put("title", new TableInfo.C2349a("title", "TEXT", true, 0, null, 1));
            hashMap6.put("sort_id", new TableInfo.C2349a("sort_id", "INTEGER", true, 0, null, 1));
            hashMap6.put("cover", new TableInfo.C2349a("cover", "TEXT", true, 0, null, 1));
            TableInfo cVar6 = new TableInfo("xrk_video", hashMap6, new HashSet(0), new HashSet(0));
            TableInfo a6 = TableInfo.m8212a(bVar, "xrk_video");
            if (!cVar6.equals(a6)) {
                return new RoomOpenHelper.C2084b(false, "xrk_video(com.qq.ssw.v2.nidongde.sg.db.model.XRKVideo).\n Expected:\n" + cVar6 + "\n Found:\n" + a6);
            }
            HashMap hashMap7 = new HashMap(2);
            hashMap7.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap7.put("name", new TableInfo.C2349a("name", "TEXT", true, 0, null, 1));
            TableInfo cVar7 = new TableInfo("ytb_sort", hashMap7, new HashSet(0), new HashSet(0));
            TableInfo a7 = TableInfo.m8212a(bVar, "ytb_sort");
            if (!cVar7.equals(a7)) {
                return new RoomOpenHelper.C2084b(false, "ytb_sort(com.qq.ssw.v2.nidongde.sg.db.model.YTBSort).\n Expected:\n" + cVar7 + "\n Found:\n" + a7);
            }
            HashMap hashMap8 = new HashMap(5);
            hashMap8.put("id", new TableInfo.C2349a("id", "INTEGER", true, 1, null, 1));
            hashMap8.put("title", new TableInfo.C2349a("title", "TEXT", true, 0, null, 1));
            hashMap8.put("sort_id", new TableInfo.C2349a("sort_id", "INTEGER", true, 0, null, 1));
            hashMap8.put("coverpath", new TableInfo.C2349a("coverpath", "TEXT", true, 0, null, 1));
            hashMap8.put("videopath", new TableInfo.C2349a("videopath", "TEXT", true, 0, null, 1));
            TableInfo cVar8 = new TableInfo("ytb_video", hashMap8, new HashSet(0), new HashSet(0));
            TableInfo a8 = TableInfo.m8212a(bVar, "ytb_video");
            if (cVar8.equals(a8)) {
                return new RoomOpenHelper.C2084b(true, null);
            }
            return new RoomOpenHelper.C2084b(false, "ytb_video(com.qq.ssw.v2.nidongde.sg.db.model.YTBVideo).\n Expected:\n" + cVar8 + "\n Found:\n" + a8);
        }
    }

    @Override // tencent.p211g1.RoomDatabase
    /* renamed from: a */
    public InvalidationTracker mo8511a() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "sg_sort", "sg_video", "qk_sort", "qk_video", "xrk_sort", "xrk_video", "ytb_sort", "ytb_video");
    }

    @Override // tencent.p211g1.RoomDatabase
    /* renamed from: b */
    public SupportSQLiteOpenHelper mo8510b(DatabaseConfiguration bVar) {
        RoomOpenHelper iVar = new RoomOpenHelper(bVar, new C0510a(3), "76f3685801da9fbde540a9cf82edef7b", "229ab8d288642a773165fd43671fa3ee");
        Context context = bVar.f9504b;
        String str = bVar.f9505c;
        if (context != null) {
            return bVar.f9503a.mo7262a(new SupportSQLiteOpenHelper.C2813b(context, str, iVar, false));
        }
        throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
    }

    @Override // tencent.p211g1.RoomDatabase
    /* renamed from: c */
    public Map<Class<?>, List<Class<?>>> mo8509c() {
        HashMap hashMap = new HashMap();
        hashMap.put(SGDao.class, Collections.emptyList());
        return hashMap;
    }

    @Override // com.p003qq.ssw.p004v2.nidongde.p016sg.p017db.SGRoomDatabase
    /* renamed from: f */
    public SGDao mo11467f() {
        SGDao aVar;
        if (this.f2951m != null) {
            return this.f2951m;
        }
        synchronized (this) {
            if (this.f2951m == null) {
                this.f2951m = new SGDao_Impl(this);
            }
            aVar = this.f2951m;
        }
        return aVar;
    }
}
