package d.e.d.a1;

import a.b.a.h0;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.duoduo.data.model.r;
import com.duoduo.data.model.v;
import com.duoduo.util.o0;
import com.shoujiduoduo.dj.R;
import d.e.b.g.q;

/* compiled from: SetCailingDialog.java */
/* loaded from: classes.dex */
public class h extends a {
    private r t0;
    private v u0;

    @Override // d.e.d.a1.a
    protected int F0() {
        return R.layout.dialog_set_cailing;
    }

    @Override // d.e.d.a1.a
    public void a(View view, @h0 Bundle bundle) {
        super.a(view, bundle);
        Bundle g2 = g();
        if (g2 != null) {
            this.t0 = (r) g2.getSerializable(a.KEY_SONG);
        }
        this.s0 = (Button) view.findViewById(R.id.positiveButton);
        View findViewById = view.findViewById(R.id.set_cailing_tips);
        View findViewById2 = view.findViewById(R.id.set_cailing_tips_vip);
        this.s0.setOnClickListener(this);
        ((TextView) view.findViewById(R.id.tv_song_name)).setText("确定将" + this.t0.f3688b + "设置为最新彩铃吗?");
        this.u0 = q.k().f8059c;
        if (!this.u0.e() || !this.u0.c()) {
            findViewById2.setVisibility(8);
            findViewById.setVisibility(0);
            return;
        }
        findViewById2.setVisibility(0);
        findViewById.setVisibility(8);
    }

    @Override // d.e.d.a1.a, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.positiveButton) {
            if (d.getInstance().isInited()) {
                d.getInstance().toOrderRingView(b(), this.t0);
            } else {
                d.getInstance().toInitAndOrderRingView(b(), this.u0.F, this.t0);
            }
            E0();
            if (!this.u0.e() || !this.u0.c()) {
                o0.d("Cailing", "ClickBt_unSubscribe");
            } else {
                o0.d("Cailing", "ClickBt_Subscribed");
            }
        }
    }
}
