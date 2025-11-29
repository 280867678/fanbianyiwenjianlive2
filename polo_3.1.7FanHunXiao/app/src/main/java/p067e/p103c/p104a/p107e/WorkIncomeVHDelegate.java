package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.IncomeDetailActivity;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.NumberUtil;

/* renamed from: e.c.a.e.z2 */
/* loaded from: classes.dex */
public class WorkIncomeVHDelegate extends VHDelegateImpl<VideoBean> {

    /* renamed from: g */
    public RoundedImageView f12714g;

    /* renamed from: h */
    public CustomTextView f12715h;

    /* renamed from: i */
    public CustomTextView f12716i;

    /* renamed from: j */
    public TextView f12717j;

    /* renamed from: k */
    public TextView f12718k;

    /* renamed from: l */
    public TextView f12719l;

    /* renamed from: b */
    public final void m9946b(View view) {
        this.f12714g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f12715h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f12716i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.f12717j = (TextView) view.findViewById(R.id.tv_title);
        this.f12718k = (TextView) view.findViewById(R.id.tv_view_detail);
        this.f12718k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                WorkIncomeVHDelegate.this.m9945c(view2);
            }
        });
        this.f12719l = (TextView) view.findViewById(R.id.tv_total);
    }

    /* renamed from: c */
    public /* synthetic */ void m9945c(View view) {
        IncomeDetailActivity.m21075a(m9232b(), m9230c());
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_work_income;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m9946b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoBean videoBean, int i) {
        super.mo9233a((WorkIncomeVHDelegate) videoBean, i);
        if (videoBean != null) {
            try {
                this.f12717j.setText(CustomWordUtil.m9462a(videoBean.getTitle()));
                this.f12716i.setText(CustomWordUtil.m9462a(videoBean.getDuration_str()));
                this.f12719l.setText(String.format("總收益：%s%s", String.valueOf(videoBean.getCoins() * videoBean.getCount_pay()), "菠蘿幣"));
                this.f12715h.setText(String.format("%s次播放", NumberUtil.m9067a(videoBean.getRating(), 1)));
                ImgLoader.m9424b(CustomWordUtil.m9462a(videoBean.getCover_thumb_url()), this.f12714g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
