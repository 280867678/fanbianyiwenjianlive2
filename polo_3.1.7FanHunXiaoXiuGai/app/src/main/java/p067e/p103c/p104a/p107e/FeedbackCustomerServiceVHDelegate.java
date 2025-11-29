package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.d0 */
/* loaded from: classes.dex */
public class FeedbackCustomerServiceVHDelegate extends VHDelegateImpl<FeedbackInfoBean> {

    /* renamed from: g */
    public CustomTextView f12368g;

    /* renamed from: h */
    public TextView f12369h;

    /* renamed from: b */
    public final void m10151b(View view) {
        this.f12368g = (CustomTextView) view.findViewById(R.id.tv_time);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12369h = (TextView) view.findViewById(R.id.tv_content);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_customer_service;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10151b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(FeedbackInfoBean feedbackInfoBean, int i) {
        super.mo9233a((FeedbackCustomerServiceVHDelegate) feedbackInfoBean, i);
        if (feedbackInfoBean != null) {
            try {
                this.f12368g.setText(CustomWordUtil.m9462a(feedbackInfoBean.getCreated_at_str()));
                this.f12369h.setText(CustomWordUtil.m9462a(feedbackInfoBean.getReply_content()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
