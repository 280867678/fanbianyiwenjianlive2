package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.IncomeDetailActivity;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: WorkIncomeVHDelegate.java */
/* loaded from: classes.dex */
public class z2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8309g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8310h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8311i;
    public TextView j;
    public TextView k;
    public TextView l;

    public final void b(View view) {
        this.f8309g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8310h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8311i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.k = (TextView) view.findViewById(R.id.tv_view_detail);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                z2.this.c(view2);
            }
        });
        this.l = (TextView) view.findViewById(R.id.tv_total);
    }

    public /* synthetic */ void c(View view) {
        IncomeDetailActivity.a(b(), c());
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_work_income;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((z2) videoBean, i2);
        if (videoBean != null) {
            try {
                this.j.setText(n.a(videoBean.getTitle()));
                this.f8311i.setText(n.a(videoBean.getDuration_str()));
                this.l.setText(String.format("總收益：%s%s", String.valueOf(videoBean.getCoins() * videoBean.getCount_pay()), "菠蘿幣"));
                this.f8310h.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                s.b(n.a(videoBean.getCover_thumb_url()), this.f8309g, (int) R.drawable.bg_cover_default_horizontal);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
