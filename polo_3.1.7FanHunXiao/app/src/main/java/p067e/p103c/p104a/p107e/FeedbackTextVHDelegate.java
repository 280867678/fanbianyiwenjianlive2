package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.TextUtil;

/* renamed from: e.c.a.e.f0 */
/* loaded from: classes.dex */
public class FeedbackTextVHDelegate extends VHDelegateImpl<FeedbackInfoBean> {

    /* renamed from: g */
    public CustomTextView f12388g;

    /* renamed from: h */
    public RoundedImageView f12389h;

    /* renamed from: i */
    public TextView f12390i;

    /* renamed from: b */
    public final void m10137b(View view) {
        this.f12388g = (CustomTextView) view.findViewById(R.id.tv_time);
        this.f12389h = (RoundedImageView) view.findViewById(R.id.img_avatar);
        ImageView imageView = (ImageView) view.findViewById(R.id.img_triangle);
        this.f12390i = (TextView) view.findViewById(R.id.tv_content);
        TextUtil.m9114a(this.f12390i, m9232b().getResources().getColor(R.color.white));
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_feedback_text;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10137b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(FeedbackInfoBean feedbackInfoBean, int i) {
        super.mo9233a((FeedbackTextVHDelegate) feedbackInfoBean, i);
        if (feedbackInfoBean != null) {
            try {
                this.f12388g.setText(CustomWordUtil.m9462a(feedbackInfoBean.getAddtime_str()));
                this.f12390i.setText(CustomWordUtil.m9462a(feedbackInfoBean.getContent()));
                ImgLoader.m9428a(CustomWordUtil.m9462a(AppUser.getInstance().getUser().getAvatar_url()), this.f12389h);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
