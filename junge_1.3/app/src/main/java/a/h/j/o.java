package a.h.j;

import a.h.j.m;
import android.view.View;

/* loaded from: classes.dex */
public final class o extends m.b<CharSequence> {
    public o(int i, Class cls, int i2, int i3) {
        super(i, cls, i2, i3);
    }

    @Override // a.h.j.m.b
    public CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }
}
