package com.gen.p172mh.webapps.container;

import com.gen.p172mh.webapps.container.impl.AppContainerImpl;
import com.gen.p172mh.webapps.container.impl.WebContainerImpl;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.gen.mh.webapps.container.b */
/* loaded from: classes4.dex */
public class C5727b {
    /* renamed from: a */
    public AbstractC5726a m51565a(String str) {
        char c;
        int hashCode = str.hashCode();
        if (hashCode == 96801) {
            if (str.equals(C17720u.f56329b)) {
                c = 2;
            }
            c = 65535;
        } else if (hashCode != 117588) {
            if (hashCode == 3165170 && str.equals("game")) {
                c = 1;
            }
            c = 65535;
        } else {
            if (str.equals("web")) {
                c = 0;
            }
            c = 65535;
        }
        if (c == 0) {
            return new WebContainerImpl();
        }
        if (c == 1) {
            return new WebContainerImpl();
        }
        if (c != 2) {
            return null;
        }
        return new AppContainerImpl();
    }
}
