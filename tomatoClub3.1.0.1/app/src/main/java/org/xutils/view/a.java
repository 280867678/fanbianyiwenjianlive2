package org.xutils.view;

import android.app.Activity;
import android.view.View;

/* compiled from: ViewFinder.java */
/* loaded from: classes2.dex */
final class a {
    private View a;
    private Activity b;

    public a(View view) {
        this.a = view;
    }

    public View a(int i) {
        View view = this.a;
        if (view != null) {
            return view.findViewById(i);
        }
        Activity activity = this.b;
        if (activity != null) {
            return activity.findViewById(i);
        }
        return null;
    }

    public a(Activity activity) {
        this.b = activity;
    }

    public View a(b bVar) {
        return a(bVar.a, bVar.b);
    }

    public View a(int i, int i2) {
        View a = i2 > 0 ? a(i2) : null;
        if (a != null) {
            return a.findViewById(i);
        }
        return a(i);
    }
}
