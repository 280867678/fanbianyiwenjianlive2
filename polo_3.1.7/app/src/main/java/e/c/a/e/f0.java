package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.FeedbackInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.k0;
import me.pzyhe.gdlrup.R;

/* compiled from: FeedbackTextVHDelegate.java */
/* loaded from: classes.dex */
public class f0 extends d<FeedbackInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public CustomTextView f8106g;

    /* renamed from: h  reason: collision with root package name */
    public RoundedImageView f8107h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8108i;

    public final void b(View view) {
        this.f8106g = (CustomTextView) view.findViewById(R.id.tv_time);
        this.f8107h = (RoundedImageView) view.findViewById(R.id.img_avatar);
        ImageView imageView = (ImageView) view.findViewById(R.id.img_triangle);
        this.f8108i = (TextView) view.findViewById(R.id.tv_content);
        k0.a(this.f8108i, b().getResources().getColor(R.color.white));
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_feedback_text;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(FeedbackInfoBean feedbackInfoBean, int i2) {
        super.a((f0) feedbackInfoBean, i2);
        if (feedbackInfoBean != null) {
            try {
                this.f8106g.setText(n.a(feedbackInfoBean.getAddtime_str()));
                this.f8108i.setText(n.a(feedbackInfoBean.getContent()));
                s.a(n.a(AppUser.getInstance().getUser().getAvatar_url()), this.f8107h);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
