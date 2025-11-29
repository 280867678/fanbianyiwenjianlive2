package tencent.p293il;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import tencent.p148e1.C1685a;
import tencent.p211g1.RoomDatabase;
import tencent.p211g1.RoomSQLiteQuery;
import tencent.p211g1.RxRoom;
import tencent.p273i1.DBUtil;
import tencent.p324jl.QKSort;
import tencent.p324jl.QKVideo;
import tencent.p324jl.SGSort;
import tencent.p324jl.SGVideo;
import tencent.p324jl.XRKSort;
import tencent.p324jl.XRKVideo;
import tencent.p324jl.YTBSort;
import tencent.p324jl.YTBVideo;
import tencent.p578rr.Single;

/* renamed from: tencent.il.b */
/* loaded from: classes.dex */
public final class SGDao_Impl implements SGDao {

    /* renamed from: a */
    public final RoomDatabase f10923a;

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$a */
    /* loaded from: classes.dex */
    public class CallableC2460a implements Callable<List<XRKSort>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10924a;

        public CallableC2460a(RoomSQLiteQuery jVar) {
            this.f10924a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<XRKSort> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10924a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "name");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new XRKSort(a.getInt(d), a.isNull(d2) ? null : a.getString(d2)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10924a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$b */
    /* loaded from: classes.dex */
    public class CallableC2461b implements Callable<List<SGSort>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10925a;

        public CallableC2461b(RoomSQLiteQuery jVar) {
            this.f10925a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<SGSort> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10925a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "name");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new SGSort(a.getInt(d), a.isNull(d2) ? null : a.getString(d2)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10925a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$c */
    /* loaded from: classes.dex */
    public class CallableC2462c implements Callable<List<QKSort>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10926a;

        public CallableC2462c(RoomSQLiteQuery jVar) {
            this.f10926a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<QKSort> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10926a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "name");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new QKSort(a.getInt(d), a.isNull(d2) ? null : a.getString(d2)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10926a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$d */
    /* loaded from: classes.dex */
    public class CallableC2463d implements Callable<List<YTBSort>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10927a;

        public CallableC2463d(RoomSQLiteQuery jVar) {
            this.f10927a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<YTBSort> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10927a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "name");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new YTBSort(a.getInt(d), a.isNull(d2) ? null : a.getString(d2)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10927a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$e */
    /* loaded from: classes.dex */
    public class CallableC2464e implements Callable<List<SGVideo>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10928a;

        public CallableC2464e(RoomSQLiteQuery jVar) {
            this.f10928a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<SGVideo> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10928a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "title");
                int d3 = C1685a.m8972d(a, "sort_id");
                int d4 = C1685a.m8972d(a, "cover");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new SGVideo(a.getInt(d), a.isNull(d2) ? null : a.getString(d2), a.getInt(d3), a.isNull(d4) ? null : a.getString(d4)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10928a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$f */
    /* loaded from: classes.dex */
    public class CallableC2465f implements Callable<List<XRKVideo>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10929a;

        public CallableC2465f(RoomSQLiteQuery jVar) {
            this.f10929a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<XRKVideo> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10929a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "title");
                int d3 = C1685a.m8972d(a, "sort_id");
                int d4 = C1685a.m8972d(a, "cover");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new XRKVideo(a.getInt(d), a.isNull(d2) ? null : a.getString(d2), a.getInt(d3), a.isNull(d4) ? null : a.getString(d4)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10929a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$g */
    /* loaded from: classes.dex */
    public class CallableC2466g implements Callable<List<QKVideo>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10930a;

        public CallableC2466g(RoomSQLiteQuery jVar) {
            this.f10930a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<QKVideo> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10930a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "title");
                int d3 = C1685a.m8972d(a, "sort_id");
                int d4 = C1685a.m8972d(a, "coverpath");
                int d5 = C1685a.m8972d(a, "videopath");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new QKVideo(a.getInt(d), a.isNull(d2) ? null : a.getString(d2), a.getInt(d3), a.isNull(d4) ? null : a.getString(d4), a.isNull(d5) ? null : a.getString(d5)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10930a.m8502Q();
        }
    }

    /* compiled from: SGDao_Impl.java */
    /* renamed from: tencent.il.b$h */
    /* loaded from: classes.dex */
    public class CallableC2467h implements Callable<List<YTBVideo>> {

        /* renamed from: a */
        public final /* synthetic */ RoomSQLiteQuery f10931a;

        public CallableC2467h(RoomSQLiteQuery jVar) {
            this.f10931a = jVar;
        }

        @Override // java.util.concurrent.Callable
        public List<YTBVideo> call() {
            Cursor a = DBUtil.m8214a(SGDao_Impl.this.f10923a, this.f10931a, false, null);
            try {
                int d = C1685a.m8972d(a, "id");
                int d2 = C1685a.m8972d(a, "title");
                int d3 = C1685a.m8972d(a, "sort_id");
                int d4 = C1685a.m8972d(a, "coverpath");
                int d5 = C1685a.m8972d(a, "videopath");
                ArrayList arrayList = new ArrayList(a.getCount());
                while (a.moveToNext()) {
                    arrayList.add(new YTBVideo(a.getInt(d), a.isNull(d2) ? null : a.getString(d2), a.getInt(d3), a.isNull(d4) ? null : a.getString(d4), a.isNull(d5) ? null : a.getString(d5)));
                }
                return arrayList;
            } finally {
                a.close();
            }
        }

        public void finalize() {
            this.f10931a.m8502Q();
        }
    }

    public SGDao_Impl(RoomDatabase hVar) {
        this.f10923a = hVar;
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: a */
    public Single<List<YTBSort>> mo8104a() {
        return RxRoom.m8500a(new CallableC2463d(RoomSQLiteQuery.m8501s("SELECT * FROM ytb_sort", 0)));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: b */
    public Single<List<YTBVideo>> mo8103b(String str, int i, int i2) {
        RoomSQLiteQuery s = RoomSQLiteQuery.m8501s("SELECT * FROM ytb_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        s.mo7259o(1, str);
        s.mo7261O(2, i);
        s.mo7261O(3, i2);
        return RxRoom.m8500a(new CallableC2467h(s));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: c */
    public Single<List<XRKVideo>> mo8102c(String str, int i, int i2) {
        RoomSQLiteQuery s = RoomSQLiteQuery.m8501s("SELECT * FROM xrk_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        s.mo7259o(1, str);
        s.mo7261O(2, i);
        s.mo7261O(3, i2);
        return RxRoom.m8500a(new CallableC2465f(s));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: d */
    public Single<List<QKVideo>> mo8101d(String str, int i, int i2) {
        RoomSQLiteQuery s = RoomSQLiteQuery.m8501s("SELECT * FROM qk_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        s.mo7259o(1, str);
        s.mo7261O(2, i);
        s.mo7261O(3, i2);
        return RxRoom.m8500a(new CallableC2466g(s));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: e */
    public Single<List<SGSort>> mo8100e() {
        return RxRoom.m8500a(new CallableC2461b(RoomSQLiteQuery.m8501s("SELECT * FROM sg_sort", 0)));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: f */
    public Single<List<QKSort>> mo8099f() {
        return RxRoom.m8500a(new CallableC2462c(RoomSQLiteQuery.m8501s("SELECT * FROM qk_sort", 0)));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: g */
    public Single<List<XRKSort>> mo8098g() {
        return RxRoom.m8500a(new CallableC2460a(RoomSQLiteQuery.m8501s("SELECT * FROM xrk_sort", 0)));
    }

    @Override // tencent.p293il.SGDao
    /* renamed from: h */
    public Single<List<SGVideo>> mo8097h(String str, int i, int i2) {
        RoomSQLiteQuery s = RoomSQLiteQuery.m8501s("SELECT * FROM sg_video WHERE sort_id=? LIMIT ? OFFSET ? ", 3);
        s.mo7259o(1, str);
        s.mo7261O(2, i);
        s.mo7261O(3, i2);
        return RxRoom.m8500a(new CallableC2464e(s));
    }
}
