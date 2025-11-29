package p067e.p103c.p104a.p107e;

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
import p067e.p103c.p104a.p113k.CustomLayoutParamsUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.x0 */
/* loaded from: classes.dex */
public class MainVideoBodyDiscoverItemVHDelegate extends VHDelegateImpl<MainVideoBodyDiscoverItemBean> {

    /* renamed from: g */
    public ImageView f12674g;

    /* renamed from: h */
    public TextView f12675h;

    /* renamed from: i */
    public CustomTextView f12676i;

    /* renamed from: j */
    public TextView f12677j;

    /* renamed from: k */
    public LinearLayout f12678k;

    /* renamed from: l */
    public LinearLayout f12679l;

    /* renamed from: m */
    public TextView f12680m;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_main_video_discover_item;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12674g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12675h = (TextView) view.findViewById(R.id.tv_title);
        this.f12676i = (CustomTextView) view.findViewById(R.id.tv_num);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.layout_main);
        this.f12677j = (TextView) view.findViewById(R.id.tv_tag);
        this.f12678k = (LinearLayout) view.findViewById(R.id.layout_tag);
        this.f12679l = (LinearLayout) view.findViewById(R.id.layout_set);
        this.f12678k.setVisibility(8);
        this.f12679l.setVisibility(8);
        this.f12680m = (TextView) view.findViewById(R.id.tv_mark);
        CustomLayoutParamsUtil.m9471c(m9232b(), this.f12674g);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean, int i) {
        super.mo9233a((MainVideoBodyDiscoverItemVHDelegate) mainVideoBodyDiscoverItemBean, i);
        if (mainVideoBodyDiscoverItemBean != null) {
            try {
                ImgLoader.m9425b(m9232b(), CustomWordUtil.m9462a(mainVideoBodyDiscoverItemBean.getBgUrl()), this.f12674g, R.drawable.bg_cover_default_horizontal);
                if (mainVideoBodyDiscoverItemBean.getType().equals(Progress.TAG)) {
                    this.f12678k.setVisibility(0);
                    this.f12679l.setVisibility(8);
                    if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                        this.f12677j.setText(String.format("#%s", mainVideoBodyDiscoverItemBean.getFlag()));
                    }
                    this.f12680m.setBackgroundResource(R.drawable.bg_tag_mark);
                    this.f12680m.setText(m9232b().getString(R.string.str_tag));
                } else if (mainVideoBodyDiscoverItemBean.getType().equals("topic")) {
                    this.f12678k.setVisibility(8);
                    this.f12679l.setVisibility(0);
                    this.f12676i.setText(String.format("%s部視頻", String.valueOf(mainVideoBodyDiscoverItemBean.getExp())));
                    if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                        this.f12675h.setText(mainVideoBodyDiscoverItemBean.getTitle());
                    }
                    this.f12680m.setBackgroundResource(R.drawable.bg_set_mark);
                    this.f12680m.setText(m9232b().getString(R.string.str_set));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9235a(View view, MainVideoBodyDiscoverItemBean mainVideoBodyDiscoverItemBean, int i) {
        super.mo9235a(view, (View) mainVideoBodyDiscoverItemBean, i);
        try {
            if (mainVideoBodyDiscoverItemBean.getType().equals(Progress.TAG)) {
                if (!TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getFlag())) {
                    TagVideoActivity.m20797a(m9232b(), mainVideoBodyDiscoverItemBean.getFlag());
                }
            } else if (mainVideoBodyDiscoverItemBean.getType().equals("topic") && !TextUtils.isEmpty(mainVideoBodyDiscoverItemBean.getTitle())) {
                VideoCollectActivity.m20767a(m9232b(), mainVideoBodyDiscoverItemBean.getTitle(), Integer.parseInt(mainVideoBodyDiscoverItemBean.getFlag()));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
