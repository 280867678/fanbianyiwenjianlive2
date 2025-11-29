package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.l;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: BoughtVideoVHDelegate.java */
/* loaded from: classes.dex */
public class t extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8238g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8239h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8240i;
    public TextView j;
    public TextView k;
    public TextView l;

    public final void b(View view) {
        this.f8238g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8240i = (CustomTextView) view.findViewById(R.id.tv_play_num);
        this.f8239h = (CustomTextView) view.findViewById(R.id.tv_video_duration);
        this.j = (TextView) view.findViewById(R.id.tv_title);
        this.k = (TextView) view.findViewById(R.id.tv_author);
        this.l = (TextView) view.findViewById(R.id.tv_coin_num);
        l.a(b(), (ImageView) this.f8238g);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_bought_video;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoBean videoBean, int i2) {
        super.a((t) videoBean, i2);
        if (videoBean != null) {
            try {
                this.j.setText(n.a(videoBean.getTitle()));
                if (videoBean.getUser() == null || TextUtils.isEmpty(videoBean.getUser().getNickname())) {
                    this.k.setText("");
                } else {
                    this.k.setText(String.format("作者：%s", videoBean.getUser().getNickname()));
                }
                s.b(b(), n.a(videoBean.getCover_thumb_url()), this.f8238g, R.drawable.bg_cover_default_horizontal);
                this.f8240i.setText(String.format("%s次播放", z.a(videoBean.getRating(), 1)));
                this.f8239h.setText(n.a(videoBean.getDuration_str()));
                this.l.setText(String.format("%s%s", String.valueOf(videoBean.getCoins()), "鑽石"));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
