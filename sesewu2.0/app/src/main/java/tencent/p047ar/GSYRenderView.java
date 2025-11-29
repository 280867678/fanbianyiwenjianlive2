package tencent.p047ar;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.shuyu.gsyvideoplayer.utils.GSYVideoType;
import tencent.p142dr.IGSYRenderView;

/* renamed from: tencent.ar.a */
/* loaded from: classes.dex */
public class GSYRenderView {

    /* renamed from: a */
    public IGSYRenderView f5641a;

    /* renamed from: a */
    public static void m9853a(ViewGroup viewGroup, View view) {
        int i = GSYVideoType.getShowType() != 0 ? -2 : -1;
        if (viewGroup instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i, i);
            layoutParams.addRule(13);
            viewGroup.addView(view, layoutParams);
        } else if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i, i);
            layoutParams2.gravity = 17;
            viewGroup.addView(view, layoutParams2);
        }
    }
}
