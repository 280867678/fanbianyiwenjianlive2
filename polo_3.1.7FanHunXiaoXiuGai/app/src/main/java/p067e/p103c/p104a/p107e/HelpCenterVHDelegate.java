package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.CommonProblemBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.n0 */
/* loaded from: classes.dex */
public class HelpCenterVHDelegate extends VHDelegateImpl<CommonProblemBean> {

    /* renamed from: g */
    public TextView f12524g;

    /* renamed from: h */
    public TextView f12525h;

    /* renamed from: i */
    public TextView f12526i;

    /* renamed from: b */
    public final void m10068b(View view) {
        this.f12524g = (TextView) view.findViewById(R.id.tv_no);
        this.f12525h = (TextView) view.findViewById(R.id.tv_title);
        this.f12526i = (TextView) view.findViewById(R.id.tv_content);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_help_center;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10068b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(CommonProblemBean commonProblemBean, int i) {
        super.mo9233a((HelpCenterVHDelegate) commonProblemBean, i);
        if (commonProblemBean != null) {
            try {
                this.f12524g.setText(String.format("Q%s", String.valueOf(i + 1)));
                this.f12525h.setText(CustomWordUtil.m9462a(commonProblemBean.getQuestion()));
                this.f12526i.setText(CustomWordUtil.m9462a(commonProblemBean.getAnswer()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
