package p067e.p103c.p104a.p107e;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.comod.baselib.bean.VideoEditInfo;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p130f.p131a.p133b.VHDelegateImpl;

/* renamed from: e.c.a.e.j2 */
/* loaded from: classes.dex */
public class VideoCoverVHDelegate extends VHDelegateImpl<VideoEditInfo> {

    /* renamed from: g */
    public ImageView f12482g;

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_video_cover;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        this.f12482g = (ImageView) view.findViewById(R.id.img_cover);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(VideoEditInfo videoEditInfo, int i) {
        try {
            Context b = m9232b();
            ImgLoader.m9423c(b, "file://" + CustomWordUtil.m9462a(videoEditInfo.path), this.f12482g);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
