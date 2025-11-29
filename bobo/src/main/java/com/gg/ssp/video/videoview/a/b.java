package com.gg.ssp.video.videoview.a;

import android.support.v4.util.SparseArrayCompat;
import com.gg.ssp.video.videoview.e.d;

/* compiled from: PlayerConfig */
public class b {
    private static int a;
    private static SparseArrayCompat<com.gg.ssp.video.videoview.b.b> b = new SparseArrayCompat<>(2);

    static {
        a(new com.gg.ssp.video.videoview.b.b(0, d.class.getName(), "MediaPlayer"));
        a(0);
    }

    public static void a(com.gg.ssp.video.videoview.b.b bVar) {
        b.put(bVar.a(), bVar);
    }

    public static void a(int i) {
        a = i;
    }

    public static int a() {
        return a;
    }

    public static com.gg.ssp.video.videoview.b.b b(int i) {
        return b.get(i);
    }
}
