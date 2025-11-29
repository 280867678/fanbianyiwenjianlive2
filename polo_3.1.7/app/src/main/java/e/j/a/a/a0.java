package e.j.a.a;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import e.j.a.a.r0.d0;
import e.j.a.a.w0.q;
import e.j.a.a.y;
import java.io.IOException;

/* compiled from: Renderer.java */
/* loaded from: classes.dex */
public interface a0 extends y.b {
    void a(float f2) throws ExoPlaybackException;

    void a(int i2);

    void a(long j) throws ExoPlaybackException;

    void a(long j, long j2) throws ExoPlaybackException;

    void a(c0 c0Var, Format[] formatArr, d0 d0Var, long j, boolean z, long j2) throws ExoPlaybackException;

    void a(Format[] formatArr, d0 d0Var, long j) throws ExoPlaybackException;

    boolean a();

    void c();

    boolean e();

    void f();

    b0 g();

    int getState();

    int getTrackType();

    d0 h();

    void i() throws IOException;

    boolean isReady();

    boolean j();

    q k();

    void start() throws ExoPlaybackException;

    void stop() throws ExoPlaybackException;
}
