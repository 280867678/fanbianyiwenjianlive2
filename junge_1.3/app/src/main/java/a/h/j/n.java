package a.h.j;

import a.h.j.m;
import android.view.View;

/* loaded from: classes.dex */
public final class n extends m.b<Boolean> {
    public n(int i, Class cls, int i2) {
        super(i, cls, i2);
    }

    @Override // a.h.j.m.b
    public Boolean b(View view) {
        return Boolean.valueOf(view.isScreenReaderFocusable());
    }
}
