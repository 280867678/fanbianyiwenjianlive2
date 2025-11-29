package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoMakerRateRuleBean;
import com.comod.baselib.view.CustomTextView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.s2 */
/* loaded from: classes.dex */
public class VideoMakerRuleVHDelegate extends VHDelegateImpl<VideoMakerRateRuleBean> {

    /* renamed from: g */
    public TextView f12595g;

    /* renamed from: h */
    public TextView f12596h;

    /* renamed from: i */
    public CustomTextView f12597i;

    /* renamed from: j */
    public CustomTextView f12598j;

    /* renamed from: b */
    public final void m10025b(View view) {
        this.f12595g = (TextView) view.findViewById(R.id.tv_grade);
        this.f12596h = (TextView) view.findViewById(R.id.tv_vip_grade);
        this.f12597i = (CustomTextView) view.findViewById(R.id.tv_income);
        this.f12598j = (CustomTextView) view.findViewById(R.id.tv_rate);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_maker_rule;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10025b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoMakerRateRuleBean videoMakerRateRuleBean, int i) {
        super.mo9233a((VideoMakerRuleVHDelegate) videoMakerRateRuleBean, i);
        if (videoMakerRateRuleBean != null) {
            try {
                this.f12595g.setText(CustomWordUtil.m9462a(videoMakerRateRuleBean.getName()));
                this.f12596h.setText(CustomWordUtil.m9462a(videoMakerRateRuleBean.getVip()));
                this.f12597i.setText(CustomWordUtil.m9462a(videoMakerRateRuleBean.getMv_coins()));
                this.f12598j.setText(CustomWordUtil.m9462a(videoMakerRateRuleBean.getRate()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
