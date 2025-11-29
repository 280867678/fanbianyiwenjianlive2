package e.c.a.e;

import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: PersonalVideoCollectListVHDelegate.java */
/* loaded from: classes.dex */
public class j1 extends d<VideoCollectInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8154g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8155h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8156i;
    public CustomTextView j;
    public TextView k;
    public int l;

    public j1(int i2) {
        this.l = i2;
    }

    public final void b(View view) {
        this.f8154g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8155h = (TextView) view.findViewById(R.id.tv_title);
        this.f8156i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.j = (CustomTextView) view.findViewById(R.id.tv_video_num);
        this.k = (TextView) view.findViewById(R.id.tv_status);
        this.k.setText(b().getString(R.string.str_top));
        this.k.setBackgroundResource(R.drawable.bg_img_top);
        this.k.setVisibility(8);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_personal_video_collect;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoCollectInfoBean videoCollectInfoBean, int i2) {
        super.a((j1) videoCollectInfoBean, i2);
        if (videoCollectInfoBean != null) {
            try {
                this.f8155h.setText(n.a(videoCollectInfoBean.getTitle()));
                s.b(b(), n.a(videoCollectInfoBean.getImage_url()), this.f8154g, R.drawable.bg_cover_default_horizontal);
                this.f8156i.setText(String.format("%s人喜欢", z.a(videoCollectInfoBean.getLike_count(), 1)));
                this.j.setText(String.format("共%s集", String.valueOf(videoCollectInfoBean.getVideo_count())));
                if (this.l == 1 && videoCollectInfoBean.getIs_top() == 1) {
                    this.k.setVisibility(0);
                } else {
                    this.k.setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
