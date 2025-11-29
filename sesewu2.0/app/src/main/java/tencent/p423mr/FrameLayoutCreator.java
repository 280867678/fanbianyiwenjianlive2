package tencent.p423mr;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.umeng.analytics.pro.UContent;
import tencent.p299ir.UltimateBarX;
import tencent.p455ns.TypeCastException;
import tencent.p703vs.C5964j;

/* renamed from: tencent.mr.e */
/* loaded from: classes.dex */
public final class FrameLayoutCreator extends BaseCreator {

    /* renamed from: c */
    public final FrameLayout f13994c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameLayoutCreator(FrameLayout frameLayout, AbstractC3316g gVar, boolean z) {
        super(gVar, z);
        C5964j.m2152f(frameLayout, "frameLayout");
        C5964j.m2152f(gVar, "tag");
        this.f13994c = frameLayout;
    }

    @Override // tencent.p423mr.Creator
    /* renamed from: a */
    public View mo6984a(Context context, boolean z) {
        int i;
        int i2;
        C5964j.m2152f(context, UContent.f3484Q);
        View findViewWithTag = this.f13994c.findViewWithTag(this.f13991a.mo6982a());
        int i3 = -1;
        if (this.f13992b) {
            i = 5;
            i3 = UltimateBarX.m8094a();
            i2 = -1;
        } else {
            i2 = UltimateBarX.m8094a();
            i = 80;
        }
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i2);
            layoutParams.gravity = i;
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(this.f13991a.mo6982a());
            this.f13994c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            int i4 = 0;
            if (this.f13992b) {
                if (z) {
                    i4 = -UltimateBarX.m8094a();
                }
                layoutParams3.rightMargin = i4;
            } else {
                if (z) {
                    i4 = -UltimateBarX.m8094a();
                }
                layoutParams3.bottomMargin = i4;
            }
            findViewWithTag.setLayoutParams(layoutParams3);
            return findViewWithTag;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    @Override // tencent.p423mr.Creator
    /* renamed from: b */
    public View mo6983b(Context context, boolean z) {
        C5964j.m2152f(context, UContent.f3484Q);
        View findViewWithTag = this.f13994c.findViewWithTag(this.f13991a.mo6981b());
        if (findViewWithTag == null) {
            findViewWithTag = new View(context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, UltimateBarX.m8093b());
            layoutParams.gravity = 48;
            findViewWithTag.setLayoutParams(layoutParams);
            findViewWithTag.setTag(this.f13991a.mo6981b());
            this.f13994c.addView(findViewWithTag);
        }
        ViewGroup.LayoutParams layoutParams2 = findViewWithTag.getLayoutParams();
        if (layoutParams2 != null) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) layoutParams2;
            layoutParams3.topMargin = z ? -UltimateBarX.m8093b() : 0;
            findViewWithTag.setLayoutParams(layoutParams3);
            return findViewWithTag;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }
}
