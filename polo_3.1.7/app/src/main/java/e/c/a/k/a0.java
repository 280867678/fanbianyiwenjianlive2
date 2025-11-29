package e.c.a.k;

import android.content.Context;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import e.r.a.a.b.b;
import me.pzyhe.gdlrup.R;

/* compiled from: SmartRefreshLayoutUtil.java */
/* loaded from: classes.dex */
public class a0 {
    public static ClassicsHeader a(Context context, int i2, int i3, int i4) {
        ClassicsHeader classicsHeader = new ClassicsHeader(context);
        classicsHeader.b(i2);
        classicsHeader.a(context.getResources().getColor(i3));
        classicsHeader.setBackgroundColor(context.getResources().getColor(i4));
        classicsHeader.a(true);
        classicsHeader.c(12.0f);
        classicsHeader.d(11.0f);
        classicsHeader.a(15.0f);
        classicsHeader.b(15.0f);
        return classicsHeader;
    }

    public static ClassicsHeader b(Context context) {
        return a(context, R.mipmap.icon_down_arrow, R.color.color_b4, R.color.transparent);
    }

    public static ClassicsHeader c(Context context) {
        return a(context, R.mipmap.icon_down_arrow_white, R.color.white, R.color.transparent);
    }

    public static BallPulseFooter a(Context context) {
        BallPulseFooter a2 = new BallPulseFooter(context).a(b.f11622e);
        a2.a(context.getResources().getColor(R.color.color_fcd935));
        return a2;
    }
}
