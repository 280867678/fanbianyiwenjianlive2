package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.bean.MainVideoBodyTagItemBean;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoBodyTagItemVHDelegate.java */
/* loaded from: classes.dex */
public class z0 extends d<MainVideoBodyTagItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8305g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8306h;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_tag_item;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8305g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8306h = (TextView) view.findViewById(R.id.tv_title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        l.c(b(), this.f8305g);
    }

    public void a(MainVideoBodyTagItemBean mainVideoBodyTagItemBean, int i2) {
        super.a((z0) mainVideoBodyTagItemBean, i2);
        if (mainVideoBodyTagItemBean != null) {
            try {
                s.b(b(), n.a(mainVideoBodyTagItemBean.getImg_url_full()), this.f8305g, R.drawable.bg_cover_default_horizontal);
                if (!TextUtils.isEmpty(mainVideoBodyTagItemBean.getName())) {
                    this.f8306h.setText(String.format("#%s", n.a(mainVideoBodyTagItemBean.getName())));
                } else {
                    this.f8306h.setText("");
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, MainVideoBodyTagItemBean mainVideoBodyTagItemBean, int i2) {
        super.a(view, (View) mainVideoBodyTagItemBean, i2);
        try {
            if (!TextUtils.isEmpty(mainVideoBodyTagItemBean.getName())) {
                TagVideoActivity.a(b(), mainVideoBodyTagItemBean.getName());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
