package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoCollectDetailActivity;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: HotVideoCollectListVHDelegate.java */
/* loaded from: classes.dex */
public class r0 extends d<VideoCollectInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8219g;

    /* renamed from: h  reason: collision with root package name */
    public CustomTextView f8220h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8221i;
    public RoundedImageView j;
    public TextView k;
    public CustomTextView l;

    public final void b(View view) {
        this.f8219g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8220h = (CustomTextView) view.findViewById(R.id.tv_top);
        this.f8221i = (TextView) view.findViewById(R.id.tv_title);
        this.j = (RoundedImageView) view.findViewById(R.id.img_avatar);
        this.k = (TextView) view.findViewById(R.id.tv_name);
        this.l = (CustomTextView) view.findViewById(R.id.tv_num);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_hot_video_collect_list;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoCollectInfoBean videoCollectInfoBean, int i2) {
        super.a((r0) videoCollectInfoBean, i2);
        try {
            if (i2 == 0) {
                this.f8220h.setBackgroundResource(R.mipmap.ic_top_1);
            } else if (i2 == 1) {
                this.f8220h.setBackgroundResource(R.mipmap.ic_top_2);
            } else if (i2 == 2) {
                this.f8220h.setBackgroundResource(R.mipmap.ic_top_3);
            } else {
                this.f8220h.setBackgroundResource(R.mipmap.ic_top_other);
            }
            this.f8220h.setText(String.format("TOP%s", String.valueOf(i2 + 1)));
            if (videoCollectInfoBean != null) {
                this.f8221i.setText(n.a(videoCollectInfoBean.getTitle()));
                s.b(b(), n.a(videoCollectInfoBean.getImage_url()), this.f8219g, R.drawable.bg_cover_default_horizontal);
                if (videoCollectInfoBean.getUser() != null) {
                    s.b(b(), n.a(videoCollectInfoBean.getUser().getAvatar_url()), this.j);
                    this.k.setText(n.a(videoCollectInfoBean.getUser().getNickname()));
                }
                this.l.setText(String.format("%s人喜欢ㆍ共%s集", z.a(videoCollectInfoBean.getLike_count(), 1), String.valueOf(videoCollectInfoBean.getVideo_count())));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2) {
        super.a(view, (View) videoCollectInfoBean, i2);
        if (videoCollectInfoBean != null) {
            try {
                VideoCollectDetailActivity.a(b(), videoCollectInfoBean.getId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
