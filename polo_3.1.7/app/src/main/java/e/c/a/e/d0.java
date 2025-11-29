package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: FeedbackCustomerServiceVHDelegate.java */
/* loaded from: classes.dex */
public class d0 extends d<FeedbackInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8089g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8090h;

    public final void b(View view) {
        this.f8089g = (CustomTextView) view.findViewById(R.id.tv_time);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.f8090h = (TextView) view.findViewById(R.id.tv_content);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_customer_service;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(FeedbackInfoBean feedbackInfoBean, int i2) {
        super.a((d0) feedbackInfoBean, i2);
        if (feedbackInfoBean != null) {
            try {
                this.f8089g.setText(n.a(feedbackInfoBean.getCreated_at_str()));
                this.f8090h.setText(n.a(feedbackInfoBean.getReply_content()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
