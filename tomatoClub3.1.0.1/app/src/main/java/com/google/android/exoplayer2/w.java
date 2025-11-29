package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.util.j;
import com.google.android.exoplayer2.v;
import java.io.IOException;

/* compiled from: Renderer.java */
/* loaded from: classes.dex */
public interface w extends v.b {
    void a(int i);

    void a(long j) throws ExoPlaybackException;

    void a(long j, long j2) throws ExoPlaybackException;

    void a(y yVar, Format[] formatArr, n nVar, long j, boolean z, long j2) throws ExoPlaybackException;

    void a(Format[] formatArr, n nVar, long j) throws ExoPlaybackException;

    boolean a();

    int c();

    void d();

    boolean f();

    void g();

    int getTrackType();

    x h();

    n i();

    boolean isReady();

    void j() throws IOException;

    boolean k();

    j l();

    void start() throws ExoPlaybackException;

    void stop() throws ExoPlaybackException;
}
