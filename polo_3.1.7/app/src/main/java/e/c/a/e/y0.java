package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoCollectActivity;
import com.blmvl.blvl.bean.MainVideoBodySetItemBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.c.a.k.t;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoBodySetItemVHDelegate.java */
/* loaded from: classes.dex */
public class y0 extends d<MainVideoBodySetItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8294g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8295h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8296i;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_set_item;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8294g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8295h = (TextView) view.findViewById(R.id.tv_title);
        this.f8296i = (CustomTextView) view.findViewById(R.id.tv_num);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        l.c(b(), this.f8294g);
    }

    public void a(MainVideoBodySetItemBean mainVideoBodySetItemBean, int i2) {
        super.a((y0) mainVideoBodySetItemBean, i2);
        if (mainVideoBodySetItemBean != null) {
            try {
                s.b(b(), t.a(mainVideoBodySetItemBean.getY_cover_url(), mainVideoBodySetItemBean.getImage_full()), this.f8294g, R.drawable.bg_cover_default_horizontal);
                this.f8295h.setText(n.a(mainVideoBodySetItemBean.getTitle()));
                this.f8296i.setText(String.format("%s部視頻", String.valueOf(mainVideoBodySetItemBean.getMv_number())));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, MainVideoBodySetItemBean mainVideoBodySetItemBean, int i2) {
        super.a(view, (View) mainVideoBodySetItemBean, i2);
        if (!TextUtils.isEmpty(mainVideoBodySetItemBean.getTitle())) {
            VideoCollectActivity.a(b(), mainVideoBodySetItemBean.getTitle(), mainVideoBodySetItemBean.getId());
        }
    }
}
