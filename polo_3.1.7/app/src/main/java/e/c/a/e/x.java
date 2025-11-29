package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.blmvl.blvl.activity.WebViewActivity;
import com.blmvl.blvl.bean.CreateCourseItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.e0;
import e.f.a.d.n;
import me.pzyhe.gdlrup.R;

/* compiled from: CreateCourseItemVHDelegate.java */
/* loaded from: classes.dex */
public class x extends d<CreateCourseItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8283g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_create_course;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8283g = (RoundedImageView) view.findViewById(R.id.img_cover);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f8283g.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = ((e0.b(b()) - (n.a(b(), 15) * 2)) * 8) / 35;
    }

    public void a(CreateCourseItemBean createCourseItemBean, int i2) {
        super.a((x) createCourseItemBean, i2);
        try {
            s.b(e.c.a.k.n.a(createCourseItemBean.getBg()), this.f8283g, (int) R.drawable.bg_cover_default_horizontal);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(View view, CreateCourseItemBean createCourseItemBean, int i2) {
        super.a(view, (View) createCourseItemBean, i2);
        if (createCourseItemBean != null) {
            try {
                if (!TextUtils.isEmpty(createCourseItemBean.getUrl())) {
                    WebViewActivity.a(b(), createCourseItemBean.getUrl());
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
