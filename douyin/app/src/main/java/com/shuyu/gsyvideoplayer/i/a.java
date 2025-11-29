package com.shuyu.gsyvideoplayer.i;

import android.content.Context;
import android.os.Message;
import com.shuyu.gsyvideoplayer.f.b;
import com.shuyu.gsyvideoplayer.h.c;
import java.util.List;
import tv.danmaku.ijk.media.player.d;

/* compiled from: IPlayerManager.java */
/* loaded from: classes2.dex */
public interface a {
    int a();

    void a(float f, boolean z);

    void a(Context context, Message message, List<c> list, b bVar);

    void a(Message message);

    void a(boolean z);

    int b();

    void b(float f, boolean z);

    int d();

    long e();

    boolean f();

    void g();

    long getCurrentPosition();

    long getDuration();

    int getVideoSarDen();

    int getVideoSarNum();

    d h();

    boolean isPlaying();

    void pause();

    void release();

    void seekTo(long j);

    void start();

    void stop();
}
