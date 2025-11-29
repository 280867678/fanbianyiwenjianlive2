package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameTipsBean;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameTipsVHDelegate.java */
/* loaded from: classes.dex */
public class l0 extends d<GameTipsBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8171g;

    public final void b(View view) {
        this.f8171g = (TextView) view.findViewById(R.id.tv_tips);
        this.f8171g.setSelected(true);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_tips;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameTipsBean gameTipsBean, int i2) {
        super.a((l0) gameTipsBean, i2);
        if (a0.a(gameTipsBean.getTips())) {
            this.f8171g.setText(q0.a(gameTipsBean.getTips()));
        }
    }
}
