package org.xutils.view;

import android.app.Activity;
import android.view.View;

/* renamed from: org.xutils.view.a */
/* loaded from: classes.dex */
final class C21618a {

    /* renamed from: a */
    private View f67105a;

    /* renamed from: b */
    private Activity f67106b;

    public C21618a(View view) {
        this.f67105a = view;
    }

    public C21618a(Activity activity) {
        this.f67106b = activity;
    }

    /* renamed from: a */
    public View m851a(int i) {
        View view = this.f67105a;
        if (view != null) {
            return view.findViewById(i);
        }
        Activity activity = this.f67106b;
        if (activity != null) {
            return activity.findViewById(i);
        }
        return null;
    }

    /* renamed from: a */
    public View m849a(C21619b bVar) {
        return m850a(bVar.f67107a, bVar.f67108b);
    }

    /* renamed from: a */
    public View m850a(int i, int i2) {
        View a = i2 > 0 ? m851a(i2) : null;
        if (a != null) {
            return a.findViewById(i);
        }
        return m851a(i);
    }
}
