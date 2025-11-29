package d.e.d;

import com.duoduo.data.model.q;
import com.duoduo.dj.App;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.d.h1.g;

/* compiled from: MusicLibFragment.java */
/* loaded from: classes.dex */
public class x extends g {
    /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.app.Application, com.duoduo.dj.App] */
    public x() {
        String string = App.d().getString(R.string.ui_channel);
        q.b bVar = q.b.ChannelList;
        q.c cVar = q.c.ChannelList;
        String string2 = App.d().getString(R.string.ui_classify);
        q.b bVar2 = q.b.Category;
        q.c cVar2 = q.c.Category;
        String string3 = App.d().getString(R.string.ui_ranking_list);
        q.b bVar3 = q.b.RankList;
        q.c cVar3 = q.c.Rank;
        this.z0 = new n0[]{new n0(App.d().getString(R.string.ui_new_post), new q(q.b.SongList, q.c.Special, q.c.ULatest, 2, "频道")), new n0(string, new q(bVar, cVar, cVar, 2, "频道")), new n0(string2, new q(bVar2, cVar2, cVar2, 2, "分类")), new n0(string3, new q(bVar3, cVar3, cVar3, 1, "排行榜"))};
        this.y0 = App.d().getString(R.string.ui_musiclib);
        this.v0 = false;
        this.w0 = true;
    }

    public static x b(String str, n0[] n0VarArr, int i2) {
        x xVar = new x();
        xVar.m(g.a(str, n0VarArr, i2));
        return xVar;
    }

    @Override // d.e.d.h1.g
    protected void A0() {
        this.H0.setVisibility(0);
        this.H0.setImageResource(R.drawable.search_selector);
    }

    @Override // d.e.d.h1.g
    protected void D0() {
        o.r(b());
    }

    public void e0() {
        x.super.e0();
        o0.b("MusicLibFragment");
    }

    public void f0() {
        x.super.f0();
        o0.c("MusicLibFragment");
    }
}
