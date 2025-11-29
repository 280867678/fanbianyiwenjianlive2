package e.c.a.e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectManageActionBean;
import e.c.a.k.n;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCollectManageVHDelegate.java */
/* loaded from: classes.dex */
public class d2 extends d<VideoCollectManageActionBean> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8093g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8094h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8095i;

    public final void b(View view) {
        this.f8093g = (ImageView) view.findViewById(R.id.img_type);
        this.f8094h = (TextView) view.findViewById(R.id.tv_title);
        this.f8095i = (TextView) view.findViewById(R.id.tv_desc);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_collect_manage;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(VideoCollectManageActionBean videoCollectManageActionBean, int i2) {
        super.a((d2) videoCollectManageActionBean, i2);
        if (videoCollectManageActionBean != null) {
            try {
                this.f8093g.setImageResource(videoCollectManageActionBean.getIconType());
                this.f8094h.setText(n.a(videoCollectManageActionBean.getTitle()));
                this.f8095i.setText(n.a(videoCollectManageActionBean.getDesc()));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
