package e.a.a.c;

import android.view.View;
import e.a.a.c.c;
import e.a.a.d.b.d;
import e.a.a.d.b.m;

/* compiled from: IDanmakuView.java */
/* loaded from: classes.dex */
public interface f {
    public static final int THREAD_TYPE_HIGH_PRIORITY = 2;
    public static final int THREAD_TYPE_LOW_PRIORITY = 3;
    public static final int THREAD_TYPE_MAIN_THREAD = 1;
    public static final int THREAD_TYPE_NORMAL_PRIORITY = 0;

    /* compiled from: IDanmakuView.java */
    /* loaded from: classes.dex */
    public interface a {
        boolean a(f fVar);

        boolean a(m mVar);

        boolean b(m mVar);
    }

    void a();

    void a(long j2);

    void a(d dVar);

    void a(d dVar, boolean z);

    void a(e.a.a.d.c.a aVar, e.a.a.d.b.s.d dVar);

    void a(Long l);

    void a(boolean z);

    void b();

    void b(Long l);

    void b(boolean z);

    void c(boolean z);

    boolean c();

    void d();

    boolean e();

    boolean f();

    long g();

    e.a.a.d.b.s.d getConfig();

    long getCurrentTime();

    m getCurrentVisibleDanmakus();

    int getHeight();

    a getOnDanmakuClickListener();

    View getView();

    int getWidth();

    float getXOff();

    float getYOff();

    void i();

    boolean isHardwareAccelerated();

    boolean isShown();

    void j();

    void l();

    void pause();

    void resume();

    void setCallback(c.d dVar);

    void setDrawingThreadType(int i2);

    void setOnDanmakuClickListener(a aVar);

    void setOnDanmakuClickListener(a aVar, float f2, float f3);

    void setVisibility(int i2);

    void start();

    void stop();

    void toggle();
}
