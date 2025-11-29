package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameWithdrawRecordBean;
import com.comod.baselib.view.CustomTextView;
import e.f.a.b.d;
import e.f.a.d.a0;
import e.f.a.d.q0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameWithdrawRecordVHDelegate.java */
/* loaded from: classes.dex */
public class m0 extends d<GameWithdrawRecordBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8179g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8180h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8181i;

    public final void b(View view) {
        this.f8179g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f8180h = (TextView) view.findViewById(R.id.tv_time);
        this.f8181i = (TextView) view.findViewById(R.id.tv_status);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_withdraw_record;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameWithdrawRecordBean gameWithdrawRecordBean, int i2) {
        super.a((m0) gameWithdrawRecordBean, i2);
        try {
            if (a0.a(gameWithdrawRecordBean)) {
                this.f8179g.setText(String.format("-%s", q0.a(gameWithdrawRecordBean.getPrice())));
                this.f8180h.setText(q0.a(gameWithdrawRecordBean.getCreated_str()));
                this.f8181i.setText(q0.a(gameWithdrawRecordBean.getStatus_str()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
