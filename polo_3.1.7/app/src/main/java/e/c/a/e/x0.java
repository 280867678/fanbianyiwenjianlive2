package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.blmvl.blvl.activity.TagVideoActivity;
import com.blmvl.blvl.activity.VideoCollectActivity;
import com.blmvl.blvl.bean.MainVideoBodyDiscoverItemBean;
import com.comod.baselib.view.CustomTextView;
import com.lzy.okgo.model.Progress;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: MainVideoBodyDiscoverItemVHDelegate.java */
/* loaded from: classes.dex */
public class x0 extends d<MainVideoBodyDiscoverItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8284g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8285h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8286i;
    public TextView j;
    public LinearLayout k;
    public LinearLayout l;
    public TextView m;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_main_video_discover_item;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8284g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8285h = (TextView) view.findViewById(R.id.tv_title);
        this.f8286i = (CustomTextView) view.findViewById(R.id.tv_num);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        this.j = (TextView) view.findViewById(R.id.tv_tag);
        this.k = (LinearLayout) view.findViewById(R.id.layout_tag);
        this.l = (LinearLayout) view.findViewById(R.id.layout_set);
        this.k.setVisibility(8);
        this.l.setVisibility(8);
        this.m = (TextView) view.findViewById(R.id.tv_mark);
        l.c(b(), this.f8284g);
    }

    public void a(MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean, int i2) {
        super.a((x0) mainVideoBodyDiscoverItemBean, i2);
        if (mainVideoBodyDiscoverItemBean != null) {
            try {
                s.b(b(), n.a(mainVideoBodyDiscoverItemBean.getBgUrl()), this.f8284g, R.drawable.bg_cover_default_horizontal);
                if (mainVideoBodyDiscoverItemBean.getType().equals(Progress.TAG)) {
                    this.k.setVisibility(0);
                    this.l.setVisibility(8);
                    if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                        this.j.setText(String.format("#%s", mainVideoBodyDiscoverItemBean.getFlag()));
                    }
                    this.m.setBackgroundResource(R.drawable.bg_tag_mark);
                    this.m.setText(b().getString(R.string.str_tag));
                } else if (mainVideoBodyDiscoverItemBean.getType().equals("topic")) {
                    this.k.setVisibility(8);
                    this.l.setVisibility(0);
                    this.f8286i.setText(String.format("%s部視頻", String.valueOf(mainVideoBodyDiscoverItemBean.getExp())));
                    if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                        this.f8285h.setText(mainVideoBodyDiscoverItemBean.getTitle());
                    }
                    this.m.setBackgroundResource(R.drawable.bg_set_mark);
                    this.m.setText(b().getString(R.string.str_set));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(View view, MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean, int i2) {
        super.a(view, (View) mainVideoBodyDiscoverItemBean, i2);
        try {
            if (mainVideoBodyDiscoverItemBean.getType().equals(Progress.TAG)) {
                if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getFlag())) {
                    TagVideoActivity.a(b(), mainVideoBodyDiscoverItemBean.getFlag());
                }
            } else if (mainVideoBodyDiscoverItemBean.getType().equals("topic") && !TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                VideoCollectActivity.a(b(), mainVideoBodyDiscoverItemBean.getTitle(), Integer.parseInt(mainVideoBodyDiscoverItemBean.getFlag()));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
