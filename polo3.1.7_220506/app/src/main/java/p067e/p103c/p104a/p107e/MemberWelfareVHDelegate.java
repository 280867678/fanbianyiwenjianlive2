package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.MemberWelfareBean;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.d1 */
/* loaded from: classes.dex */
public class MemberWelfareVHDelegate extends VHDelegateImpl<MemberWelfareBean> {

    /* renamed from: g */
    public ImageView f12370g;

    /* renamed from: h */
    public TextView f12371h;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_member_welfare;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12370g = (ImageView) view.findViewById(R.id.img_member_welfare);
        this.f12371h = (TextView) view.findViewById(R.id.tv_member_welfare);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MemberWelfareBean memberWelfareBean, int i) {
        super.mo9233a((MemberWelfareVHDelegate) memberWelfareBean, i);
        if (memberWelfareBean != null) {
            try {
                ImgLoader.m9430a(m9232b(), CustomWordUtil.m9462a(memberWelfareBean.getImgUrl()), this.f12370g, R.drawable.bg_square_default);
                this.f12371h.setText(CustomWordUtil.m9462a(memberWelfareBean.getName()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
