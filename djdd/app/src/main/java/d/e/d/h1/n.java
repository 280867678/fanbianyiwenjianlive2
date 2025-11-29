package d.e.d.h1;

import android.view.View;
import android.widget.ListView;

/* compiled from: LvAppendableFragment.java */
/* loaded from: classes.dex */
public class n extends a {
    public ListView L0() {
        return (ListView) this.S0;
    }

    @Override // d.e.d.h1.a
    protected void e(View view) {
        ((ListView) this.S0).addFooterView(view);
    }
}
