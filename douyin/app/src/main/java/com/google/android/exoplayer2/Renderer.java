package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.x;
import com.google.android.exoplayer2.u;
import com.google.android.exoplayer2.util.m;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Renderer extends u.b {

    /* renamed from: d  reason: collision with root package name */
    public static final int f4442d = 0;
    public static final int e = 1;
    public static final int f = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    void a(int i);

    void a(long j) throws ExoPlaybackException;

    void a(long j, long j2) throws ExoPlaybackException;

    void a(w wVar, Format[] formatArr, x xVar, long j, boolean z, long j2) throws ExoPlaybackException;

    void a(Format[] formatArr, x xVar, long j) throws ExoPlaybackException;

    boolean b();

    int d();

    void e();

    boolean f();

    void g();

    int getState();

    v h();

    x i();

    boolean isReady();

    void j() throws IOException;

    boolean k();

    m l();

    void start() throws ExoPlaybackException;

    void stop() throws ExoPlaybackException;
}
