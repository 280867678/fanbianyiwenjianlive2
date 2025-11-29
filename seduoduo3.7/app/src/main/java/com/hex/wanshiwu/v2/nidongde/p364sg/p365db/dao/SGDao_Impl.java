package com.hex.wanshiwu.v2.nidongde.p364sg.p365db.dao;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.RxRoom;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.QKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.SGVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.XRKVideo;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBSort;
import com.hex.wanshiwu.v2.nidongde.p364sg.p365db.model.YTBVideo;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

/* renamed from: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl */
/* loaded from: classes2.dex */
public final class SGDao_Impl implements SGDao {

    /* renamed from: a */
    public final RoomDatabase f31228a;

    public SGDao_Impl(RoomDatabase roomDatabase) {
        this.f31228a = roomDatabase;
    }

    /* renamed from: e */
    public static List<Class<?>> m11308e() {
        return Collections.emptyList();
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: b */
    public Single<List<XRKSort>> mo11314b() {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM xrk_sort", 0);
        return RxRoom.m36839a(new Callable<List<XRKSort>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.1
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<XRKSort> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, VUserManagerService.TAG_NAME);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new XRKSort(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: c */
    public Single<List<QKSort>> mo11312c() {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM qk_sort", 0);
        return RxRoom.m36839a(new Callable<List<QKSort>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.3
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<QKSort> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, VUserManagerService.TAG_NAME);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new QKSort(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: d */
    public Single<List<SGSort>> mo11310d() {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM sg_sort", 0);
        return RxRoom.m36839a(new Callable<List<SGSort>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.2
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<SGSort> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, VUserManagerService.TAG_NAME);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new SGSort(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: a */
    public Single<List<YTBSort>> mo11317a() {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM ytb_sort", 0);
        return RxRoom.m36839a(new Callable<List<YTBSort>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.4
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<YTBSort> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, VUserManagerService.TAG_NAME);
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new YTBSort(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: b */
    public Single<List<YTBVideo>> mo11313b(String str, int i, int i2) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM ytb_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        if (str == null) {
            a.mo36728d(1);
        } else {
            a.mo36730a(1, str);
        }
        a.mo36731a(2, i);
        a.mo36731a(3, i2);
        return RxRoom.m36839a(new Callable<List<YTBVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.8
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<YTBVideo> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, NiDongDeListActivity.TITLE);
                    int c3 = CursorUtil.m36822c(a2, "sort_id");
                    int c4 = CursorUtil.m36822c(a2, "coverpath");
                    int c5 = CursorUtil.m36822c(a2, "videopath");
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new YTBVideo(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2), a2.getInt(c3), a2.isNull(c4) ? null : a2.getString(c4), a2.isNull(c5) ? null : a2.getString(c5)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: c */
    public Single<List<XRKVideo>> mo11311c(String str, int i, int i2) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM xrk_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        if (str == null) {
            a.mo36728d(1);
        } else {
            a.mo36730a(1, str);
        }
        a.mo36731a(2, i);
        a.mo36731a(3, i2);
        return RxRoom.m36839a(new Callable<List<XRKVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.6
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<XRKVideo> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, NiDongDeListActivity.TITLE);
                    int c3 = CursorUtil.m36822c(a2, "sort_id");
                    int c4 = CursorUtil.m36822c(a2, "cover");
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new XRKVideo(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2), a2.getInt(c3), a2.isNull(c4) ? null : a2.getString(c4)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: d */
    public Single<List<QKVideo>> mo11309d(String str, int i, int i2) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM qk_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        if (str == null) {
            a.mo36728d(1);
        } else {
            a.mo36730a(1, str);
        }
        a.mo36731a(2, i);
        a.mo36731a(3, i2);
        return RxRoom.m36839a(new Callable<List<QKVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.7
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<QKVideo> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, NiDongDeListActivity.TITLE);
                    int c3 = CursorUtil.m36822c(a2, "sort_id");
                    int c4 = CursorUtil.m36822c(a2, "coverpath");
                    int c5 = CursorUtil.m36822c(a2, "videopath");
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new QKVideo(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2), a2.getInt(c3), a2.isNull(c4) ? null : a2.getString(c4), a2.isNull(c5) ? null : a2.getString(c5)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }

    @Override // com.hex.wanshiwu.p345v2.nidongde.p364sg.p365db.dao.SGDao
    /* renamed from: a */
    public Single<List<SGVideo>> mo11315a(String str, int i, int i2) {
        final RoomSQLiteQuery a = RoomSQLiteQuery.m36847a("SELECT * FROM sg_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        if (str == null) {
            a.mo36728d(1);
        } else {
            a.mo36730a(1, str);
        }
        a.mo36731a(2, i);
        a.mo36731a(3, i2);
        return RxRoom.m36839a(new Callable<List<SGVideo>>() { // from class: com.hex.wanshiwu.v2.nidongde.sg.db.dao.SGDao_Impl.5
            public void finalize() {
                a.m36844c();
            }

            @Override // java.util.concurrent.Callable
            public List<SGVideo> call() throws Exception {
                Cursor a2 = DBUtil.m36821a(SGDao_Impl.this.f31228a, a, false, null);
                try {
                    int c = CursorUtil.m36822c(a2, VUserManagerService.ATTR_ID);
                    int c2 = CursorUtil.m36822c(a2, NiDongDeListActivity.TITLE);
                    int c3 = CursorUtil.m36822c(a2, "sort_id");
                    int c4 = CursorUtil.m36822c(a2, "cover");
                    ArrayList arrayList = new ArrayList(a2.getCount());
                    while (a2.moveToNext()) {
                        arrayList.add(new SGVideo(a2.getInt(c), a2.isNull(c2) ? null : a2.getString(c2), a2.getInt(c3), a2.isNull(c4) ? null : a2.getString(c4)));
                    }
                    return arrayList;
                } finally {
                    a2.close();
                }
            }
        });
    }
}
