package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameWithdrawRecordBean;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.WordUtil;

/* renamed from: e.c.a.e.m0 */
/* loaded from: classes.dex */
public class GameWithdrawRecordVHDelegate extends VHDelegateImpl<GameWithdrawRecordBean> {

    /* renamed from: g */
    public CustomTextView f12512g;

    /* renamed from: h */
    public TextView f12513h;

    /* renamed from: i */
    public TextView f12514i;

    /* renamed from: b */
    public final void m10072b(View view) {
        this.f12512g = (CustomTextView) view.findViewById(R.id.tv_price);
        this.f12513h = (TextView) view.findViewById(R.id.tv_time);
        this.f12514i = (TextView) view.findViewById(R.id.tv_status);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_withdraw_record;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10072b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameWithdrawRecordBean gameWithdrawRecordBean, int i) {
        super.mo9233a((GameWithdrawRecordVHDelegate) gameWithdrawRecordBean, i);
        try {
            if (ObjUtil.m9224a(gameWithdrawRecordBean)) {
                this.f12512g.setText(String.format("-%s", WordUtil.m9084a(gameWithdrawRecordBean.getPrice())));
                this.f12513h.setText(WordUtil.m9084a(gameWithdrawRecordBean.getCreated_str()));
                this.f12514i.setText(WordUtil.m9084a(gameWithdrawRecordBean.getStatus_str()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
