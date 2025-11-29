package com.google.android.exoplayer2.util;

import android.app.Activity;
import androidx.appcompat.widget.ActivityChooserModel;
import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: com.google.android.exoplayer2.util.f */
/* loaded from: classes3.dex */
public final class C1378f {
    public static final C1378f OooO0O0 = new C1378f();
    public static final LinkedList<Activity> OooO00o = new LinkedList<>();

    public final void OooO00o() {
        Iterator<Activity> it = OooO00o.iterator();
        while (it.hasNext()) {
            it.next().finish();
        }
    }

    public final void OooO0O0() {
        Activity OooO0OO = OooO0OO();
        if (OooO0OO != null) {
            OooO0OO.finish();
        }
    }

    public final Activity OooO0OO() {
        if (OooO00o.isEmpty()) {
            return null;
        }
        return OooO00o.getLast();
    }

    public final void OooO0Oo(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        OooO00o.remove(activity);
    }

    public final void OooO0o0(Activity activity) {
        C1907tw.OooO0o0(activity, ActivityChooserModel.ATTRIBUTE_ACTIVITY);
        if (!OooO00o.contains(activity)) {
            OooO00o.add(activity);
        } else if (!C1907tw.OooO00o(OooO00o.getLast(), activity)) {
            OooO00o.remove(activity);
            OooO00o.add(activity);
        }
    }
}
