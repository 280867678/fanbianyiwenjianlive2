package e.t.a.h.f.k.q;

import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import com.slzhibo.library.ui.view.widget.guideview.MaskView;

/* compiled from: Common.java */
/* loaded from: classes2.dex */
public class b {
    public static View a(LayoutInflater layoutInflater, c cVar) {
        View a2 = cVar.a(layoutInflater);
        MaskView.LayoutParams layoutParams = new MaskView.LayoutParams(-2, -2);
        layoutParams.f5207c = cVar.b();
        layoutParams.f5208d = cVar.c();
        layoutParams.f5205a = cVar.a();
        layoutParams.f5206b = cVar.d();
        a2.setLayoutParams(layoutParams);
        return a2;
    }

    public static Rect a(View view, int i2, int i3) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        Rect rect = new Rect();
        rect.set(iArr[0], iArr[1], iArr[0] + view.getMeasuredWidth(), iArr[1] + view.getMeasuredHeight());
        rect.offset(-i2, -i3);
        return rect;
    }
}
