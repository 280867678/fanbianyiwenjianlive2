package com.gg.ssp.video.videoview.e;

import android.view.Surface;
import android.view.SurfaceHolder;
import com.gg.ssp.video.videoview.b.a;
import com.gg.ssp.video.videoview.c.c;

/* compiled from: IPlayer */
public interface b {
    void a(float f);

    void a(float f, float f2);

    void a(int i);

    void a(Surface surface);

    void a(SurfaceHolder surfaceHolder);

    void a(a aVar);

    boolean c();

    int d();

    int e();

    int f();

    void i();

    void j();

    void k();

    void l();

    void setOnBufferingListener(c cVar);

    void setOnErrorEventListener(com.gg.ssp.video.videoview.c.b bVar);

    void setOnPlayerEventListener(c cVar);
}
