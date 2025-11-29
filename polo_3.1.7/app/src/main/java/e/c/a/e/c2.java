package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectInfoBean;
import com.comod.baselib.view.CustomTextView;
import com.makeramen.roundedimageview.RoundedImageView;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import e.f.a.d.z;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectManageListVHDelegate.java */
/* loaded from: classes.dex */
public class c2 extends d<VideoCollectInfoBean> {

    /* renamed from: g  reason: collision with root package name */
    public RoundedImageView f8085g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8086h;

    /* renamed from: i  reason: collision with root package name */
    public CustomTextView f8087i;
    public CustomTextView j;
    public ImageView k;
    public a l;
    public TextView m;

    /* compiled from: VideoCollectManageListVHDelegate.java */
    /* loaded from: classes.dex */
    public interface a {
        void a(View view, VideoCollectInfoBean videoCollectInfoBean, int i2);
    }

    public c2(a aVar) {
        this.l = aVar;
    }

    public final void b(View view) {
        this.f8085g = (RoundedImageView) view.findViewById(R.id.img_cover);
        this.f8086h = (TextView) view.findViewById(R.id.tv_title);
        this.f8087i = (CustomTextView) view.findViewById(R.id.tv_like_num);
        this.j = (CustomTextView) view.findViewById(R.id.tv_video_num);
        this.k = (ImageView) view.findViewById(R.id.img_more);
        this.k.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                c2.this.c(view2);
            }
        });
        this.m = (TextView) view.findViewById(R.id.tv_status);
        this.m.setText(b().getString(R.string.str_top));
        this.m.setBackgroundResource(R.drawable.bg_img_top);
        this.m.setVisibility(8);
    }

    public /* synthetic */ void c(View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.a(view, c(), d());
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_collect_manage_list;
    }

    public void setOnMoreClickListener(a aVar) {
        this.l = aVar;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoCollectInfoBean videoCollectInfoBean, int i2) {
        super.a((c2) videoCollectInfoBean, i2);
        if (videoCollectInfoBean != null) {
            try {
                this.f8086h.setText(n.a(videoCollectInfoBean.getTitle()));
                s.b(b(), n.a(videoCollectInfoBean.getImage_url()), this.f8085g, R.drawable.bg_cover_default_horizontal);
                this.f8087i.setText(String.format("%s人喜欢", z.a(videoCollectInfoBean.getLike_count(), 1)));
                this.j.setText(String.format("共%s集", String.valueOf(videoCollectInfoBean.getVideo_count())));
                if (videoCollectInfoBean.getIs_top() == 1) {
                    this.m.setVisibility(0);
                } else {
                    this.m.setVisibility(8);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
