package com.kwad.components.ad.interstitial.b;

import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* loaded from: classes6.dex */
public class b extends Presenter {
    public void d() {
        List<Presenter> r = r();
        if (r == null) {
            return;
        }
        for (Presenter presenter : r) {
            if (presenter instanceof b) {
                ((b) presenter).d();
            }
        }
    }

    public void e() {
        List<Presenter> r = r();
        if (r == null) {
            return;
        }
        for (Presenter presenter : r) {
            if (presenter instanceof b) {
                ((b) presenter).e();
            }
        }
    }
}
