package p067e.p103c.p104a.p107e;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.blmvl.blvl.bean.VideoCollectManageActionBean;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.d2 */
/* loaded from: classes.dex */
public class VideoCollectManageVHDelegate extends VHDelegateImpl<VideoCollectManageActionBean> {

    /* renamed from: g */
    public ImageView f12372g;

    /* renamed from: h */
    public TextView f12373h;

    /* renamed from: i */
    public TextView f12374i;

    /* renamed from: b */
    public final void m10148b(View view) {
        this.f12372g = (ImageView) view.findViewById(R.id.img_type);
        this.f12373h = (TextView) view.findViewById(R.id.tv_title);
        this.f12374i = (TextView) view.findViewById(R.id.tv_desc);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_collect_manage;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10148b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoCollectManageActionBean videoCollectManageActionBean, int i) {
        super.mo9233a((VideoCollectManageVHDelegate) videoCollectManageActionBean, i);
        if (videoCollectManageActionBean != null) {
            try {
                this.f12372g.setImageResource(videoCollectManageActionBean.getIconType());
                this.f12373h.setText(CustomWordUtil.m9462a(videoCollectManageActionBean.getTitle()));
                this.f12374i.setText(CustomWordUtil.m9462a(videoCollectManageActionBean.getDesc()));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
