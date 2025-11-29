package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.adapter.WorkManageAdapter;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.c0;
import e.c.a.k.h;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.q0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: WorkManageVHDelegate.java */
/* loaded from: classes.dex */
public class b3 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8076g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8077h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8078i;
    public TextView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;
    public WorkManageAdapter.a o;

    public b3(int i2, WorkManageAdapter.a aVar) {
        this.o = aVar;
    }

    public final void b(View view) {
        this.f8076g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8077h = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8078i = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.k = (TextView) view.findViewById(R.id.tv_num);
        this.l = (TextView) view.findViewById(R.id.tv_time_hint);
        this.m = (ImageView) view.findViewById(R.id.img_more);
        this.m.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                b3.this.c(view2);
            }
        });
        this.m.setVisibility(8);
        this.n = (TextView) view.findViewById(R.id.tv_status);
        this.n.setText("");
        this.n.setBackground(null);
    }

    public /* synthetic */ void c(View view) {
        WorkManageAdapter.a aVar = this.o;
        if (aVar != null) {
            aVar.a(view, c(), d());
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_work_manage;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((b3) videoBean, i2);
        if (videoBean != null) {
            try {
                String title = videoBean.getTitle();
                String str = h.f8579a;
                if (!TextUtils.isEmpty(str)) {
                    this.j.setText(c0.a(b().getResources().getColor(R.color.color_fcd935), title, str));
                } else {
                    this.j.setText(title);
                }
                this.f8078i.setText(String.format("%s", n.a(videoBean.getDuration_str())));
                if (videoBean.getCoins() > 0) {
                    this.k.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
                    this.k.setTextColor(b().getResources().getColor(R.color.color_d2a152));
                } else {
                    this.k.setText(b().getString(R.string.str_free));
                    this.k.setTextColor(b().getResources().getColor(R.color.third_text_color));
                }
                this.f8077h.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                s.b(q0.a(videoBean.getCover_thumb_url()), this.f8076g, (int) R.drawable.bg_cover_default_horizontal);
                this.l.setText(n.a(videoBean.getCreated_str()));
                if (videoBean.getIs_hide() == 1) {
                    this.m.setVisibility(0);
                } else if (videoBean.getStatus() == 1) {
                    if (videoBean.getIs_top() == 1) {
                        this.n.setText(b().getString(R.string.str_top));
                        this.n.setBackgroundResource(R.drawable.bg_img_top);
                    } else {
                        this.n.setText("");
                        this.n.setBackground(null);
                    }
                    this.m.setVisibility(0);
                } else if (videoBean.getStatus() == 2) {
                    this.m.setVisibility(8);
                } else if (videoBean.getStatus() == 0) {
                    this.m.setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
