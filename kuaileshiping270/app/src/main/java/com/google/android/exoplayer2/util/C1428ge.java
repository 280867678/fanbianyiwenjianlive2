package com.google.android.exoplayer2.util;

import android.os.Bundle;
import com.google.android.exoplayer2.util.C1315d9;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.util.ge */
/* loaded from: classes6.dex */
public final class C1428ge implements AbstractC1893tg<C1315d9> {
    public static void OooO0O0(C1315d9 d9Var) {
        Bundle bundle;
        Bundle bundle2 = d9Var.OooO0O0;
        if (!(bundle2 == null || (bundle = bundle2.getBundle("launch_options")) == null)) {
            C1779qa.OooO0OO(3, "LifecycleObserver", "Launch Options Bundle is present " + bundle.toString());
            for (String str : bundle.keySet()) {
                if (str != null) {
                    Object obj = bundle.get(str);
                    String obj2 = obj != null ? obj.toString() : "null";
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(obj2);
                    if (str == null || str.isEmpty()) {
                        C1779qa.OooO0OO(2, "LaunchOptionsFrame", "Launch option key is empty, do not send the frame.");
                    } else if (arrayList.size() == 0) {
                        C1779qa.OooO0OO(2, "LaunchOptionsFrame", "Launch option values is empty, do not send the frame.");
                    } else {
                        C1208ac.OooO00o().OooO0O0(new C1569kf(new C1604lf(str, arrayList)));
                    }
                    C1779qa.OooO0OO(3, "LifecycleObserver", "Launch options Key: " + str + ". Its value: " + obj2);
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1893tg
    public final /* synthetic */ void OooO00o(C1315d9 d9Var) {
        Bundle bundle;
        C1315d9 d9Var2 = d9Var;
        if (C1315d9.OooO00o.APP_ORIENTATION_CHANGE.equals(d9Var2.OooO00o) && (bundle = d9Var2.OooO0O0) != null && bundle.containsKey("orientation_name")) {
            int i = bundle.getInt("orientation_name");
            C1926ue.OooO0o0(i);
            C1779qa.OooO0OO(5, "LifecycleObserver", d9Var2.OooO00o.name() + " orientation: " + i);
        }
        if (C1315d9.OooO00o.CREATED.equals(d9Var2.OooO00o)) {
            OooO0O0(d9Var2);
        }
    }
}
