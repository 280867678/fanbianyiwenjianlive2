package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.SaoTalkOptionBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.q1 */
/* loaded from: classes.dex */
public class SaoTalkVHDelegate extends VHDelegateImpl<SaoTalkOptionBean> {

    /* renamed from: g */
    public TextView f12560g;

    /* renamed from: b */
    public final void m10043b(View view) {
        this.f12560g = (TextView) view.findViewById(R.id.tv_title);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_sao_talk;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10043b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(SaoTalkOptionBean saoTalkOptionBean, int i) {
        super.mo9233a((SaoTalkVHDelegate) saoTalkOptionBean, i);
        if (saoTalkOptionBean != null) {
            try {
                this.f12560g.setText(CustomWordUtil.m9462a(saoTalkOptionBean.getTips()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
