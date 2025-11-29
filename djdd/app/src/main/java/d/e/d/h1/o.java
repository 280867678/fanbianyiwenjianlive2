package d.e.d.h1;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.t;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.ui.widgets.lrcview.LrcView;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.duoduo.util.w0.d;
import com.duoduo.util.w0.k;
import com.shoujiduoduo.dj.R;
import d.e.a.a.c;
import d.e.b.f.q;
import d.e.b.g.f;
import i.b.a.j;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* compiled from: LyricFragment.java */
/* loaded from: classes.dex */
public class o extends Fragment {
    private TextView d0;
    private LrcView e0;
    private Timer f0;
    private String g0;

    /* compiled from: LyricFragment.java */
    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            r m = com.duoduo.media.e.x().m();
            if (m == null || m.f3687a <= 0) {
                n0.a(k0.b((int) R.string.ui_can_not_create_lyric));
            } else {
                d.e.d.o.a(o.this.b(), m);
            }
            o0.d("SongDetail", "制作歌词");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LyricFragment.java */
    /* loaded from: classes.dex */
    public class b extends TimerTask {

        /* compiled from: LyricFragment.java */
        /* loaded from: classes.dex */
        class a extends c.d {
            a() {
            }

            @Override // d.e.a.a.c.d, d.e.a.a.c.AbstractRunnableC0197c
            public void a() {
                o.this.x0();
            }
        }

        b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            d.e.a.a.c.b().a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LyricFragment.java */
    /* loaded from: classes.dex */
    public class c implements d.a<JSONObject> {
        c() {
        }

        public void a(JSONObject jSONObject) {
            o.this.a(jSONObject, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LyricFragment.java */
    /* loaded from: classes.dex */
    public class d implements d.c<JSONObject> {
        d() {
        }

        public void a(JSONObject jSONObject) {
            o.this.a(jSONObject, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LyricFragment.java */
    /* loaded from: classes.dex */
    public class e implements d.b {
        e() {
        }

        @Override // com.duoduo.util.w0.d.b
        public void onError() {
        }
    }

    private void c(String str) {
        if (!k0.e(str)) {
            this.e0.a(this.g0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x0() {
        LrcView lrcView = this.e0;
        if (lrcView != null && lrcView.a()) {
            this.e0.b(com.duoduo.media.e.x().k());
            this.e0.setVisibility(0);
            this.d0.setVisibility(8);
        } else if (f.b().a("Lyric", "IsEnable", 1) == 1) {
            this.d0.setVisibility(0);
            this.e0.setVisibility(8);
        } else {
            this.d0.setVisibility(8);
            this.e0.setVisibility(0);
        }
    }

    private void y0() {
        this.f0 = new Timer();
        this.f0.schedule(new b(), 1000L, 100L);
    }

    public void g0() {
        o.super.g0();
        a(com.duoduo.media.e.x().m());
        i.b.a.c.e().e(this);
        y0();
    }

    public void h0() {
        o.super.h0();
        i.b.a.c.e().g(this);
        Timer timer = this.f0;
        if (timer != null) {
            timer.cancel();
        }
    }

    public void l(boolean z) {
        o.super.l(z);
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventPlayStateChanged(d.e.b.f.b0.f fVar) {
        if (fVar.f7831b == com.duoduo.media.j.PREPARING) {
            a(com.duoduo.media.e.x().m());
        }
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventRefreshLyric(q qVar) {
        LrcView lrcView = this.e0;
        if (lrcView != null && lrcView.a()) {
            c(this.g0);
        }
    }

    public static void a(android.support.v4.app.o oVar, int i2) {
        o oVar2 = new o();
        t a2 = oVar.a();
        a2.a(i2, oVar2);
        a2.f();
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_lyric, viewGroup, false);
        this.e0 = (LrcView) inflate.findViewById(R.id.view_lrc);
        this.d0 = (TextView) inflate.findViewById(R.id.btn_make_lyric);
        this.d0.setOnClickListener(new a());
        return inflate;
    }

    private void a(r rVar) {
        int i2;
        int i3;
        if (rVar == null || (i2 = rVar.u) == -2 || i2 == -1 || (i3 = rVar.f3687a) < 0) {
            a((JSONObject) null, 0);
        } else {
            k.a().a(d.e.b.c.f(i3), (d.a<JSONObject>) new c(), false, true, (d.c<JSONObject>) new d(), (d.b) new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(JSONObject jSONObject, int i2) {
        if (jSONObject != null && jSONObject.optInt("RetCode") == 304) {
            return;
        }
        if (jSONObject == null || !jSONObject.has("Lyric")) {
            this.e0.a("");
            return;
        }
        this.g0 = jSONObject.optString("Lyric");
        this.e0.a(this.g0);
    }
}
