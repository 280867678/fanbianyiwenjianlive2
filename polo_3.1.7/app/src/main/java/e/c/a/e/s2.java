package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoMakerRateRuleBean;
import com.comod.baselib.view.CustomTextView;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoMakerRuleVHDelegate.java */
/* loaded from: classes.dex */
public class s2 extends d<VideoMakerRateRuleBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8235g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8236h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8237i;
    public CustomTextView j;

    public final void b(View view) {
        this.f8235g = (TextView) view.findViewById(R.id.tv_grade);
        this.f8236h = (TextView) view.findViewById(R.id.tv_vip_grade);
        this.f8237i = (CustomTextView) view.findViewById(R.id.tv_income);
        this.j = (CustomTextView) view.findViewById(R.id.tv_rate);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_maker_rule;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoMakerRateRuleBean videoMakerRateRuleBean, int i2) {
        super.a((s2) videoMakerRateRuleBean, i2);
        if (videoMakerRateRuleBean != null) {
            try {
                this.f8235g.setText(n.a(videoMakerRateRuleBean.getName()));
                this.f8236h.setText(n.a(videoMakerRateRuleBean.getVip()));
                this.f8237i.setText(n.a(videoMakerRateRuleBean.getMv_coins()));
                this.j.setText(n.a(videoMakerRateRuleBean.getRate()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
