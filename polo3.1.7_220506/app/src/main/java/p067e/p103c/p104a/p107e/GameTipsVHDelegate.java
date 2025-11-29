package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameTipsBean;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import p067e.p130f.p131a.p135d.WordUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.l0 */
/* loaded from: classes.dex */
public class GameTipsVHDelegate extends VHDelegateImpl<GameTipsBean> {

    /* renamed from: g */
    public TextView f12504g;

    /* renamed from: b */
    public final void m10078b(View view) {
        this.f12504g = (TextView) view.findViewById(R.id.tv_tips);
        this.f12504g.setSelected(true);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_tips;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10078b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameTipsBean gameTipsBean, int i) {
        super.mo9233a((GameTipsVHDelegate) gameTipsBean, i);
        if (ObjUtil.m9224a(gameTipsBean.getTips())) {
            this.f12504g.setText(WordUtil.m9084a(gameTipsBean.getTips()));
        }
    }
}
