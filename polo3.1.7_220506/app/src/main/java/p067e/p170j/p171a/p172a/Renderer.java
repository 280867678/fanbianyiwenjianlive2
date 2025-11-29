package p067e.p170j.p171a.p172a;

import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.PlayerMessage;
import p067e.p170j.p171a.p172a.p196r0.SampleStream;
import p067e.p170j.p171a.p172a.p219w0.MediaClock;

/* renamed from: e.j.a.a.a0 */
/* loaded from: classes.dex */
public interface Renderer extends PlayerMessage.AbstractC4668b {
    /* renamed from: a */
    void mo8827a(float f) throws ExoPlaybackException;

    /* renamed from: a */
    void mo8826a(int i);

    /* renamed from: a */
    void mo8825a(long j) throws ExoPlaybackException;

    /* renamed from: a */
    void mo5978a(long j, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo8824a(RendererConfiguration c0Var, Format[] formatArr, SampleStream d0Var, long j, boolean z, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo8821a(Format[] formatArr, SampleStream d0Var, long j) throws ExoPlaybackException;

    /* renamed from: a */
    boolean mo5979a();

    /* renamed from: c */
    void mo8819c();

    /* renamed from: e */
    boolean mo8818e();

    /* renamed from: f */
    void mo8817f();

    /* renamed from: g */
    RendererCapabilities mo8816g();

    int getState();

    int getTrackType();

    /* renamed from: h */
    SampleStream mo8815h();

    /* renamed from: i */
    void mo8814i() throws IOException;

    boolean isReady();

    /* renamed from: j */
    boolean mo8813j();

    /* renamed from: k */
    MediaClock mo8576k();

    void start() throws ExoPlaybackException;

    void stop() throws ExoPlaybackException;
}
