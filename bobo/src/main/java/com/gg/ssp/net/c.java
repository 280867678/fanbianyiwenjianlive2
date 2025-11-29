package com.gg.ssp.net;

import android.widget.ImageView;
import com.gg.ssp.ggs.listener.SspLoadImageListener;
import com.gg.ssp.net.x.a;
import com.gg.ssp.net.x.e.m;
import com.gg.ssp.net.x.e.n;

/* compiled from: SspImageLoader */
public class c {
    public static void a(String str, ImageView imageView) {
        a(str, imageView, (SspLoadImageListener) null);
    }

    public static void a(String str, ImageView imageView, SspLoadImageListener sspLoadImageListener) {
        a(str, imageView, new n().b(), sspLoadImageListener);
    }

    public static void a(String str, ImageView imageView, int i) {
        a(str, imageView, i, (SspLoadImageListener) null);
    }

    public static void a(String str, ImageView imageView, int i, SspLoadImageListener sspLoadImageListener) {
        a(str, imageView, new n().a(i, i).a(i / 2).b(), sspLoadImageListener);
    }

    private static void a(String str, ImageView imageView, m mVar, SspLoadImageListener sspLoadImageListener) {
        a.e().a(imageView, str, mVar, new d(sspLoadImageListener));
    }
}
