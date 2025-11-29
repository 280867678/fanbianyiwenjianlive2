package a.t;

import a.h.j.m;
import a.t.z;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public class t extends z implements v {
    public t(Context context, ViewGroup viewGroup, View view) {
        super(context, viewGroup, view);
    }

    @Override // a.t.v
    public void a(View view) {
        z.a aVar = this.f1467a;
        if (!aVar.f1472f) {
            if (view.getParent() instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (!(viewGroup == aVar.f1468b || viewGroup.getParent() == null || !m.l(viewGroup))) {
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    viewGroup.getLocationOnScreen(iArr);
                    aVar.f1468b.getLocationOnScreen(iArr2);
                    m.o(view, iArr[0] - iArr2[0]);
                    m.p(view, iArr[1] - iArr2[1]);
                }
                viewGroup.removeView(view);
                if (view.getParent() != null) {
                    viewGroup.removeView(view);
                }
            }
            aVar.addView(view);
            return;
        }
        throw new IllegalStateException("This overlay was disposed already. Please use a new one via ViewGroupUtils.getOverlay()");
    }

    @Override // a.t.v
    public void b(View view) {
        z.a aVar = this.f1467a;
        aVar.removeView(view);
        aVar.a();
    }
}
