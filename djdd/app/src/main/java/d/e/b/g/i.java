package d.e.b.g;

import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.d.n0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: HomeTabItemMgr.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: c  reason: collision with root package name */
    private static i f7976c = new i();

    /* renamed from: d  reason: collision with root package name */
    private static final String f7977d = "KEY_ADDED_FL_ITEM";

    /* renamed from: a  reason: collision with root package name */
    private List<n0> f7978a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private int f7979b = f.b().a("UGC", "CPListOpen", 0);

    private i() {
        String a2 = f0.a(n0.KEY_CHANNEL_STATE, (String) null);
        if (a2 == null) {
            c();
        } else {
            a(a2);
        }
    }

    public static i b() {
        return f7976c;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v10, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v18, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v20, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v19, types: [android.app.Application, com.duoduo.dj.App] */
    private void c() {
        this.f7978a.add(new n0(App.d().getString(R.string.ui_concern), new q(q.b.ConcernList, q.c.Special, q.c.Concern, -1, "关注")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_hot), new q(q.b.HotSongList, q.c.Special, q.c.Hottest, -1, "热门")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_new), new q(q.b.SongList, q.c.Special, q.c.Latest, -2, "最新")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_sikztah), new q(q.b.SongList, q.c.HomeChn, q.c.CatElect, 105, "电音")));
        this.f7978a.add(new n0(k0.b((int) R.string.vehicle_mounted), new q(q.b.SongList, q.c.HomeChn, q.c.CatCar, 104, "车载")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_sq), new q(q.b.SongList, q.c.Special, q.c.CatSQ, 0, "无损专区")));
        this.f7978a.add(new n0(k0.b((int) R.string.original_bang), new q(q.b.SongList, q.c.Special, q.c.CatOri, -1, "原创榜")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_chinese), new q(q.b.SongList, q.c.HomeChn, q.c.CatChinese, 107, "中文")));
        this.f7978a.add(new n0("外文", new q(q.b.SongList, q.c.HomeChn, q.c.CatForeign, 110, "外文")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_mawkishness), new q(q.b.SongList, q.c.HomeChn, q.c.CatSad, 103, "伤感")));
        this.f7978a.add(new n0(App.d().getString(R.string.ui_3d), new q(q.b.SongList, q.c.HomeChn, q.c.Cat3D, 100, "3D")));
        if (this.f7979b == 1) {
            this.f7978a.add(new n0("HiFi母带", new q(q.b.HiFiList, q.c.Special, q.c.HiFi, 0, "HiFi母带")));
        }
        this.f7978a.add(new n0(App.d().getString(R.string.ui_bell), new q(q.b.SongList, q.c.HomeChn, q.c.CatRing, 109, "铃声")));
        this.f7978a.add(new n0(k0.b((int) R.string.oldies), new q(q.b.SongList, q.c.HomeChn, q.c.CatOldies, 108, "老歌")));
        this.f7978a.add(new n0(k0.b((int) R.string.ui_dj), new q(q.b.SongList, q.c.HomeChn, q.c.DJ, 101, "DJ")));
        n0.a(true, this.f7978a);
    }

    public List<n0> a() {
        return this.f7978a;
    }

    private void a(String str) {
        List<n0> a2 = n0.a(str);
        if (a2 == null || a2.size() <= 0) {
            c();
            return;
        }
        if (this.f7979b == 1) {
            n0 n0Var = new n0(true, "HiFi母带", new q(q.b.HiFiList, q.c.Special, q.c.HiFi, 0, "HiFi母带"));
            if (!a2.contains(n0Var)) {
                a2.add(n0Var);
            }
        }
        for (int i2 = 0; i2 < a2.size(); i2++) {
            n0 n0Var2 = a2.get(i2);
            if (n0Var2.f8971c) {
                if ("最新".equals(n0Var2.f8969a)) {
                    n0Var2.f8969a = k0.b((int) R.string.ui_new);
                }
                if ("最热".equals(n0Var2.f8969a)) {
                    n0Var2.f8969a = k0.b((int) R.string.ui_hot);
                }
                if (!"HiFi母带".equals(n0Var2.f8969a)) {
                    this.f7978a.add(n0Var2);
                } else if (this.f7979b == 1) {
                    this.f7978a.add(n0Var2);
                }
            }
        }
        if (a(this.f7978a)) {
            n0.a(false, this.f7978a);
        }
    }

    private boolean a(List<n0> list) {
        if (f0.a(f7977d, false)) {
            return false;
        }
        f0.b(f7977d, true);
        n0 n0Var = new n0(true, "外文", new q(q.b.SongList, q.c.HomeChn, q.c.CatForeign, 110, "外文"));
        if (list.contains(n0Var)) {
            return false;
        }
        if (list.size() > 8) {
            list.add(8, n0Var);
        } else {
            list.add(n0Var);
        }
        return true;
    }
}
