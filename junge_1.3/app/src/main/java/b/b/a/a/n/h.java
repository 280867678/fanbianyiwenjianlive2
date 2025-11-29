package b.b.a.a.n;

import a.h.j.a;
import a.h.j.w.b;
import android.view.View;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class h extends a {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ f f2173d;

    public h(f fVar) {
        this.f2173d = fVar;
    }

    @Override // a.h.j.a
    public void d(View view, b bVar) {
        f fVar;
        int i;
        this.f892a.onInitializeAccessibilityNodeInfo(view, bVar.f935a);
        if (this.f2173d.f0.getVisibility() == 0) {
            fVar = this.f2173d;
            i = R.string.mtrl_picker_toggle_to_year_selection;
        } else {
            fVar = this.f2173d;
            i = R.string.mtrl_picker_toggle_to_day_selection;
        }
        bVar.p(fVar.Q().getResources().getString(i));
    }
}
