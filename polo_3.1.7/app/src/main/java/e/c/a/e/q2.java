package e.c.a.e;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.q0;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoHotRankListVHDelegate.java */
/* loaded from: classes.dex */
public class q2 extends d<VideoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8215g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8216h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8217i;
    public RoundedImageView j;
    public TextView k;
    public CustomTextView l;

    public q2(BaseListViewAdapter baseListViewAdapter) {
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_hot_rank_list;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        try {
            this.f8215g = (RoundedImageView) view.findViewById(R.id.img_cover);
            this.f8216h = (TextView) view.findViewById(R.id.tv_title);
            this.f8217i = (CustomTextView) view.findViewById(R.id.tv_top);
            this.j = (RoundedImageView) view.findViewById(R.id.img_avatar);
            this.k = (TextView) view.findViewById(R.id.tv_name);
            this.l = (CustomTextView) view.findViewById(R.id.tv_like_num);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(VideoBean videoBean, int i2) {
        try {
            if (i2 == 0) {
                this.f8217i.setBackgroundResource(R.mipmap.ic_top_1);
            } else if (i2 == 1) {
                this.f8217i.setBackgroundResource(R.mipmap.ic_top_2);
            } else if (i2 == 2) {
                this.f8217i.setBackgroundResource(R.mipmap.ic_top_3);
            } else {
                this.f8217i.setBackgroundResource(R.mipmap.ic_top_other);
            }
            this.f8217i.setText(String.format("TOP%s", String.valueOf(i2 + 1)));
            if (videoBean != null) {
                this.f8216h.setText(n.a(videoBean.getTitle()));
                s.b(b(), q0.a(videoBean.getCover_thumb_url()), this.f8215g, R.drawable.bg_cover_default_horizontal);
                if (videoBean.getUser() != null) {
                    s.a(n.a(videoBean.getUser().getAvatar_url()), this.j);
                    if (!TextUtils.isEmpty(videoBean.getUser().getNickname())) {
                        this.k.setText(n.a(videoBean.getUser().getNickname()));
                    }
                }
                this.l.setText(z.a(videoBean.getLike(), 2));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
