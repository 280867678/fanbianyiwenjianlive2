package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameRechargeRecordBean;
import com.comod.baselib.view.CustomTextView;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.k0 */
/* loaded from: classes.dex */
public class GameRechargeRecordVHDelegate extends VHDelegateImpl<GameRechargeRecordBean> {

    /* renamed from: g */
    public CustomTextView f12484g;

    /* renamed from: h */
    public TextView f12485h;

    /* renamed from: i */
    public TextView f12486i;

    /* renamed from: b */
    public final void m10087b(View view) {
        this.f12484g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f12485h = (TextView) view.findViewById(R.id.tv_time);
        this.f12486i = (TextView) view.findViewById(R.id.tv_status);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_recharge_record;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10087b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameRechargeRecordBean gameRechargeRecordBean, int i) {
        super.mo9233a((GameRechargeRecordVHDelegate) gameRechargeRecordBean, i);
        if (ObjUtil.m9224a(gameRechargeRecordBean)) {
            this.f12484g.setText(String.format("+%s", WordUtil.m9084a(gameRechargeRecordBean.getPrice())));
            this.f12485h.setText(WordUtil.m9084a(gameRechargeRecordBean.getCreated_str()));
            this.f12486i.setText(WordUtil.m9084a(gameRechargeRecordBean.getStatus_str()));
        }
    }
}
