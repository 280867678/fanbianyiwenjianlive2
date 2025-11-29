package d.e.d.g1;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.data.model.q;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.b.a;
import d.e.b.g.k;
import d.e.d.h1.g;
import d.e.d.n0;
import d.e.d.o;

/* compiled from: UGCSelectSongFragment.java */
/* loaded from: classes.dex */
public class m extends g {
    public m() {
        String b2 = k0.b((int) R.string.ugc_sel_local);
        q.b bVar = q.b.SelLocalSong;
        q.c cVar = q.c.Local;
        this.z0 = new n0[]{new n0(b2, new q(bVar, cVar, cVar, 2, "本地"))};
        this.y0 = k0.b((int) R.string.ugc_ple_sel_song);
        this.e0 = 0;
    }

    public static m F0() {
        return new m();
    }

    @Override // d.e.d.h1.g
    protected void A0() {
        this.H0.setVisibility(0);
    }

    @Override // d.e.d.h1.g
    protected void B0() {
        this.I0.setVisibility(0);
        this.I0.setImageResource(R.drawable.ugc_next_selector);
    }

    @Override // d.e.d.h1.g
    protected void D0() {
        o.b(b());
    }

    @Override // d.e.d.h1.g
    protected void E0() {
        if (a.CurSelUploadSong != null) {
            k a2 = k.a();
            if (a2.e("UGCSub" + d.e.b.g.q.k().f8059c.f3717a, a.CurSelUploadSong.F)) {
                com.duoduo.util.n0.a("你已上传过该歌曲，请勿重复上传");
            } else {
                o.s(b());
            }
        } else {
            com.duoduo.util.n0.a(k0.b((int) R.string.ugc_sel_post_song));
        }
    }

    @Override // d.e.d.h1.g
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View a2 = super.a(layoutInflater, viewGroup, bundle);
        RootActivity.a(a2);
        return a2;
    }

    public void a0() {
        m.super.a0();
        a.CurSelUploadSong = null;
        a.CurChnId = 0;
        a.CurChnName = null;
        a.CurSelCover = null;
    }
}
