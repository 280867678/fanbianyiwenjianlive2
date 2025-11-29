package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameRechargeRecordBean;
import com.comod.baselib.view.CustomTextView;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameRechargeRecordVHDelegate.java */
/* loaded from: classes.dex */
public class k0 extends d<GameRechargeRecordBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8159g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8160h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8161i;

    public final void b(View view) {
        this.f8159g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f8160h = (TextView) view.findViewById(R.id.tv_time);
        this.f8161i = (TextView) view.findViewById(R.id.tv_status);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_recharge_record;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameRechargeRecordBean gameRechargeRecordBean, int i2) {
        super.a((k0) gameRechargeRecordBean, i2);
        if (a0.a(gameRechargeRecordBean)) {
            this.f8159g.setText(String.format("+%s", q0.a(gameRechargeRecordBean.getPrice())));
            this.f8160h.setText(q0.a(gameRechargeRecordBean.getCreated_str()));
            this.f8161i.setText(q0.a(gameRechargeRecordBean.getStatus_str()));
        }
    }
}
