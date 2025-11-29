package p067e.p130f.p131a.p135d;

import android.content.Context;
import com.comod.baselib.R$color;
import com.comod.baselib.R$mipmap;
import com.scwang.smartrefresh.layout.footer.BallPulseFooter;
import com.scwang.smartrefresh.layout.header.ClassicsHeader;
import p067e.p282r.p283a.p284a.p286b.SpinnerStyle;

/* compiled from: SmartRefreshLayoutUtil.java */
/* renamed from: e.f.a.d.g0 */
/* loaded from: classes.dex */
public class C4323g0 {
    /* renamed from: a */
    public static ClassicsHeader m9140a(Context context, int i, int i2, int i3) {
        ClassicsHeader classicsHeader = new ClassicsHeader(context);
        classicsHeader.m18494b(i);
        classicsHeader.mo18496a(context.getResources().getColor(i2));
        classicsHeader.setBackgroundColor(context.getResources().getColor(i3));
        classicsHeader.m18503a(true);
        classicsHeader.m18493c(12.0f);
        classicsHeader.m18502d(11.0f);
        classicsHeader.m18497a(15.0f);
        classicsHeader.m18495b(15.0f);
        return classicsHeader;
    }

    /* renamed from: b */
    public static ClassicsHeader m9139b(Context context) {
        return m9140a(context, R$mipmap.icon_down_arrow, R$color.color_b4, R$color.transparent);
    }

    /* renamed from: a */
    public static BallPulseFooter m9141a(Context context) {
        BallPulseFooter a = new BallPulseFooter(context).m18512a(SpinnerStyle.f17376e);
        a.m18513a(context.getResources().getColor(R$color.primary_color));
        return a;
    }
}
