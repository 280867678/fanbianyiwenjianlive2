package p067e.slzhibo.library.ui.view.widget.guideview;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import com.slzhibo.library.ui.view.widget.guideview.MaskView;

/* renamed from: e.t.a.h.f.k.q.b */
/* loaded from: classes2.dex */
public class Common {
    /* renamed from: a */
    public static View m2149a(LayoutInflater layoutInflater, Component cVar) {
        View a = cVar.mo2146a(layoutInflater);
        MaskView.LayoutParams layoutParams = new MaskView.LayoutParams(-2, -2);
        layoutParams.f8677c = cVar.mo2145b();
        layoutParams.f8678d = cVar.mo2144c();
        layoutParams.f8675a = cVar.mo2147a();
        layoutParams.f8676b = cVar.mo2143d();
        a.setLayoutParams(layoutParams);
        return a;
    }

    /* renamed from: a */
    public static Rect m2148a(View view, int i, int i2) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        rect.set(iArr[0], iArr[1], iArr[0] + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
        rect.offset(-i, -i2);
        return rect;
    }
}
