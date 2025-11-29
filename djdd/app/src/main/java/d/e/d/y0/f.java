package d.e.d.y0;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.duoduo.data.model.q;
import com.duoduo.data.model.v;
import com.duoduo.dj.RootActivity;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;
import d.e.d.h1.g;
import d.e.d.n0;
import d.e.d.o;

/* compiled from: MyMessageFragment.java */
/* loaded from: classes.dex */
public class f extends g implements View.OnClickListener {
    public f() {
        this.z0 = new n0[]{new n0(k0.b((int) R.string.mine_chat), new q(q.b.MessageList, q.c.Mine, q.c.Chat, 1, "私信")), new n0(k0.b((int) R.string.mine_notice), new q(q.b.MessageList, q.c.Mine, q.c.Notification, 4, "通知"))};
        this.y0 = k0.b((int) R.string.mine_message_center);
    }

    @Override // d.e.d.h1.g
    protected void A0() {
        this.H0.setVisibility(0);
    }

    @Override // d.e.d.h1.g
    protected void B0() {
        this.I0.setVisibility(8);
    }

    @Override // d.e.d.h1.g
    protected void D0() {
        o.b(b());
    }

    @Override // d.e.d.h1.g
    public View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View a2 = super.a(layoutInflater, viewGroup, bundle);
        RootActivity.a(a2);
        return a2;
    }

    public void e0() {
        f.super.e0();
        o0.b("MyMessageFragment");
    }

    public void f0() {
        f.super.f0();
        o0.c("MyMessageFragment");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.btn_mine_buy) {
            o.c(b(), "Mine");
        } else if (id == R.id.tv_mine_login_info) {
            d.e.b.g.q.k().a((Activity) b(), (q.g) new a());
        }
    }

    /* compiled from: MyMessageFragment.java */
    /* loaded from: classes.dex */
    class a implements q.g {
        a() {
        }

        @Override // d.e.b.g.q.g
        public void a() {
            v vVar = d.e.b.g.q.k().f8059c;
            q.b bVar = q.b.Gift;
            q.c cVar = q.c.MyUserFond;
            o.a(f.this.b(), new com.duoduo.data.model.q(bVar, cVar, cVar, vVar.f3717a, vVar.f3720d));
        }

        @Override // d.e.b.g.q.g
        public void a(String str) {
            com.duoduo.util.n0.b(n0.e.Error, str);
        }
    }
}
