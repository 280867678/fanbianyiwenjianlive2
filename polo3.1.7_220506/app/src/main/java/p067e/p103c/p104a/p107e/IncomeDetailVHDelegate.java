package p067e.p103c.p104a.p107e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoIncomeDetailBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.t0 */
/* loaded from: classes.dex */
public class IncomeDetailVHDelegate extends VHDelegateImpl<VideoIncomeDetailBean> {

    /* renamed from: g */
    public RoundedImageView f12605g;

    /* renamed from: h */
    public TextView f12606h;

    /* renamed from: i */
    public TextView f12607i;

    /* renamed from: j */
    public CustomTextView f12608j;

    /* renamed from: b */
    public final void m10021b(View view) {
        this.f12605g = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12606h = (TextView) view.findViewById(R.id.tv_info);
        this.f12607i = (TextView) view.findViewById(R.id.tv_date);
        this.f12608j = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_income_detail;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10021b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoIncomeDetailBean videoIncomeDetailBean, int i) {
        super.mo9233a((IncomeDetailVHDelegate) videoIncomeDetailBean, i);
        if (videoIncomeDetailBean != null) {
            try {
                this.f12607i.setText(CustomWordUtil.m9462a(videoIncomeDetailBean.getAdd_time_str()));
                if (videoIncomeDetailBean.getWith_user() != null) {
                    ImgLoader.m9426b(m9232b(), CustomWordUtil.m9462a(videoIncomeDetailBean.getWith_user().getAvatar_url()), this.f12605g);
                }
                this.f12608j.setText(String.format("+%s%s", String.valueOf(videoIncomeDetailBean.getTotalcoin()), "菠蘿幣"));
                if (videoIncomeDetailBean.getWith_user() == null) {
                    this.f12606h.setText("");
                } else if (TextUtils.isEmpty(videoIncomeDetailBean.getAction()) || !videoIncomeDetailBean.getAction().equals("buymv")) {
                    this.f12606h.setText("");
                } else {
                    this.f12606h.setText(String.format("%s·購買了視頻", CustomWordUtil.m9462a(videoIncomeDetailBean.getWith_user().getNickname())));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
