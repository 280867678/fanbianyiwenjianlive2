package d.e.d.z0;

import android.app.Activity;
import android.os.Bundle;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.duoduo.data.model.Video;
import com.duoduo.data.model.q;
import com.duoduo.media.e;
import com.duoduo.util.k0;
import com.shoujiduoduo.dj.R;
import d.e.b.f.i;
import d.e.b.g.q;
import d.e.d.h1.c;
import d.e.d.o;
import d.e.d.z0.c;
import i.b.a.j;
import java.util.ArrayList;

/* compiled from: MVDownloadFragment.java */
/* loaded from: classes.dex */
public class b extends c {
    private c v0;
    private RecyclerView w0;
    private View x0;
    private TextView y0;
    private Button z0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MVDownloadFragment.java */
    /* loaded from: classes.dex */
    public class a implements View.OnClickListener {

        /* compiled from: MVDownloadFragment.java */
        /* renamed from: d.e.d.z0.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0274a implements q.g {
            C0274a() {
            }

            @Override // d.e.b.g.q.g
            public void a() {
            }

            @Override // d.e.b.g.q.g
            public void a(String str) {
            }
        }

        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q.k().a((Activity) b.this.b(), (q.g) new C0274a());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MVDownloadFragment.java */
    /* renamed from: d.e.d.z0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0275b implements c.d {
        C0275b() {
        }

        @Override // d.e.d.z0.c.d
        public void a(View view) {
            if (view.getTag() != null) {
                if (e.x().q()) {
                    e.x().v();
                }
                Video f2 = b.this.v0.f(Integer.parseInt(view.getTag().toString()));
                com.duoduo.data.model.q qVar = new com.duoduo.data.model.q(q.b.Video);
                qVar.f3678b = q.c.DownloadMV;
                o.a(b.this.b(), (ArrayList) b.this.v0.g(), f2, qVar, 0);
            }
        }
    }

    private void A0() {
        this.v0.a(d.e.b.g.e.c().a());
    }

    private void B0() {
        D0();
        C0();
        this.x0.setVisibility(E0() ? 0 : 8);
    }

    private void C0() {
        if (d.e.b.g.q.k().f8059c != null) {
            this.z0.setVisibility(8);
            this.y0.setText("你还没有收藏过视频，收藏后视频将会出现在这里");
            return;
        }
        this.z0.setVisibility(0);
        this.y0.setText("登录后，收藏的视频可以同步到云端不丢失");
    }

    private void D0() {
        if (d.e.b.g.q.k().f8059c != null) {
            A0();
        } else {
            this.v0.e();
        }
    }

    private boolean E0() {
        c cVar = this.v0;
        return cVar == null || cVar.f() == 0;
    }

    public static b F0() {
        return new b();
    }

    public void a0() {
        b.super.a0();
    }

    public void c(Bundle bundle) {
        b.super.c(bundle);
        this.v0 = new c(b());
    }

    protected void d(View view) {
        this.w0 = view.findViewById(R.id.data_view);
        this.w0.setAdapter(this.v0);
        this.w0.setLayoutManager(new GridLayoutManager(b(), 3));
        view.findViewById(R.id.iv_tips_nocontent).setVisibility(8);
        this.x0 = view.findViewById(R.id.state_no_content);
        this.y0 = (TextView) view.findViewById(R.id.tv_tips_nocontent);
        this.z0 = (Button) view.findViewById(R.id.bt_tips_nocontent);
        this.z0.setText(k0.b((int) R.string.concern_login));
        this.z0.setOnClickListener(new a());
        this.v0.a(this.w0);
        this.v0.a(new C0275b());
        this.h0 = true;
        B0();
    }

    public void e0() {
        b.super.e0();
    }

    public void g0() {
        b.super.g0();
        i.b.a.c.e().e(this);
    }

    public void h0() {
        b.super.h0();
        i.b.a.c.e().g(this);
    }

    @j(threadMode = i.b.a.o.MAIN)
    public void onEventFavoriteDataChanged(i iVar) {
        if (iVar.f7854a == i.a.DataChanged) {
            com.duoduo.util.v0.a.a("event", "onMessageEvent: " + iVar.f7855b);
            B0();
        }
    }

    protected int z0() {
        return R.layout.fragment_mv_download;
    }

    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(z0(), viewGroup, false);
        d(inflate);
        return inflate;
    }
}
