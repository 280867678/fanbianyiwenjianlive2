package e.c.a.e;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.smtt.sdk.TbsListener;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: FeedbackImgVHDelegate.java */
/* loaded from: classes.dex */
public class e0 extends d<FeedbackInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8097g;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f8098h;

    /* renamed from: i  reason: collision with root package name */
    public RoundedImageView f8099i;

    public final void b(View view) {
        this.f8097g = (CustomTextView) view.findViewById(R.id.tv_time);
        this.f8098h = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8099i = (RoundedImageView) view.findViewById(R.id.img_upload);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_feedback_img;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(FeedbackInfoBean feedbackInfoBean, int i2) {
        super.a((e0) feedbackInfoBean, i2);
        if (feedbackInfoBean != null) {
            try {
                this.f8097g.setText(n.a(feedbackInfoBean.getAddtime_str()));
                s.b(b(), n.a(AppUser.getInstance().getUser().getAvatar_url()), this.f8098h);
                s.a(n.a(feedbackInfoBean.getThumb_full()), (int) R.drawable.bg_cover_default_horizontal, new s.b() { // from class: e.c.a.e.a
                    @Override // e.c.a.k.s.b
                    public final void a(Drawable drawable) {
                        e0.this.a(drawable);
                    }
                });
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public /* synthetic */ void a(Drawable drawable) {
        try {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int min = Math.min(e.f.a.d.n.a(b(), TbsListener.ErrorCode.RENAME_SUCCESS), intrinsicWidth);
            int i2 = (intrinsicHeight * min) / intrinsicWidth;
            ViewGroup.LayoutParams layoutParams = this.f8099i.getLayoutParams();
            layoutParams.height = i2;
            layoutParams.width = min;
            this.f8099i.setLayoutParams(layoutParams);
            this.f8099i.setImageDrawable(drawable);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
