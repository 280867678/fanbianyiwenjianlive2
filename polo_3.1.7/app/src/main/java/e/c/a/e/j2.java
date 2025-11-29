package e.c.a.e;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.comod.baselib.bean.VideoEditInfo;
import e.c.a.k.n;
import e.c.a.k.s;
import e.f.a.b.d;
import me.pzyhe.gdlrup.R;

/* compiled from: VideoCoverVHDelegate.java */
/* loaded from: classes.dex */
public class j2 extends d<VideoEditInfo> {

    /* renamed from: g  reason: collision with root package name */
    public ImageView f8157g;

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_video_cover;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        this.f8157g = (ImageView) view.findViewById(R.id.img_cover);
    }

    public void a(VideoEditInfo videoEditInfo, int i2) {
        try {
            Context b2 = b();
            s.c(b2, "file://" + n.a(videoEditInfo.path), this.f8157g);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
