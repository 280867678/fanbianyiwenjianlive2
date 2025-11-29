package p067e.p103c.p104a.p107e;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.smtt.sdk.TbsListener;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;

/* renamed from: e.c.a.e.e0 */
/* loaded from: classes.dex */
public class FeedbackImgVHDelegate extends VHDelegateImpl<FeedbackInfoBean> {

    /* renamed from: g */
    public CustomTextView f12376g;

    /* renamed from: h */
    public RoundedImageView f12377h;

    /* renamed from: i */
    public RoundedImageView f12378i;

    /* renamed from: b */
    public final void m10145b(View view) {
        this.f12376g = (CustomTextView) view.findViewById(R.id.tv_time);
        this.f12377h = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f12378i = (RoundedImageView) view.findViewById(R.id.img_upload);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_feedback_img;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10145b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(FeedbackInfoBean feedbackInfoBean, int i) {
        super.mo9233a((FeedbackImgVHDelegate) feedbackInfoBean, i);
        if (feedbackInfoBean != null) {
            try {
                this.f12376g.setText(CustomWordUtil.m9462a(feedbackInfoBean.getAddtime_str()));
                ImgLoader.m9426b(m9232b(), CustomWordUtil.m9462a(AppUser.getInstance().getUser().getAvatar_url()), this.f12377h);
                ImgLoader.m9429a(CustomWordUtil.m9462a(feedbackInfoBean.getThumb_full()), (int) R.drawable.bg_cover_default_horizontal, new ImgLoader.AbstractC4247b() { // from class: e.c.a.e.a
                    @Override // p067e.p103c.p104a.p113k.ImgLoader.AbstractC4247b
                    /* renamed from: a */
                    public final void mo9419a(Drawable drawable) {
                        FeedbackImgVHDelegate.this.m10147a(drawable);
                    }
                });
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m10147a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int min = Math.min(DpUtil.m9101a(m9232b(), TbsListener.ErrorCode.RENAME_SUCCESS), intrinsicWidth);
            int i = (intrinsicHeight * min) / intrinsicWidth;
            ViewGroup.LayoutParams layoutParams = this.f12378i.getLayoutParams();
            layoutParams.height = i;
            layoutParams.width = min;
            this.f12378i.setLayoutParams(layoutParams);
            this.f12378i.setImageDrawable(drawable);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
