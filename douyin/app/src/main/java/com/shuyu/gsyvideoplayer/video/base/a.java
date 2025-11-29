package com.shuyu.gsyvideoplayer.video.base;

import android.content.Context;
import android.view.Surface;
import java.io.File;
import java.util.Map;

/* compiled from: GSYVideoViewBridge.java */
/* loaded from: classes2.dex */
public interface a {
    int a();

    void a(float f, boolean z);

    void a(int i);

    void a(Context context, File file, String str);

    void a(Surface surface);

    void a(com.shuyu.gsyvideoplayer.g.a aVar);

    void a(String str);

    void a(String str, Map<String, String> map, boolean z, float f, boolean z2, File file);

    int b();

    void b(float f, boolean z);

    void b(int i);

    void b(Surface surface);

    void b(com.shuyu.gsyvideoplayer.g.a aVar);

    boolean b(Context context, File file, String str);

    int c();

    void c(int i);

    int d();

    void d(int i);

    long e();

    boolean f();

    com.shuyu.gsyvideoplayer.i.a g();

    long getCurrentPosition();

    int getCurrentVideoHeight();

    int getCurrentVideoWidth();

    long getDuration();

    int getVideoSarDen();

    int getVideoSarNum();

    int h();

    com.shuyu.gsyvideoplayer.g.a i();

    boolean isPlaying();

    void j();

    boolean k();

    int l();

    String m();

    com.shuyu.gsyvideoplayer.g.a n();

    void pause();

    void seekTo(long j);

    void start();

    void stop();
}
