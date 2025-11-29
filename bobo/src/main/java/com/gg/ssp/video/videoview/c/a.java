package com.gg.ssp.video.videoview.c;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BundlePool */
public class a {
    private static List<Bundle> a = new ArrayList();

    static {
        for (int i = 0; i < 3; i++) {
            a.add(new Bundle());
        }
    }

    public static synchronized Bundle a() {
        synchronized (a.class) {
            for (int i = 0; i < 3; i++) {
                if (a.get(i).isEmpty()) {
                    return a.get(i);
                }
            }
            com.gg.ssp.video.videoview.d.a.b("BundlePool", "<create new bundle object>");
            return new Bundle();
        }
    }
}
