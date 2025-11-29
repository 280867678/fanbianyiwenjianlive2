package com.google.android.exoplayer2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Renderer extends PlayerMessage.Target {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface VideoScalingMode {
    }

    /* loaded from: classes.dex */
    public interface WakeupListener {
        /* renamed from: a */
        void mo30242a();

        /* renamed from: a */
        void mo30241a(long j);
    }

    /* renamed from: a */
    void mo25187a(float f, float f2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo30253a(long j) throws ExoPlaybackException;

    /* renamed from: a */
    void mo25069a(long j, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo30252a(RendererConfiguration rendererConfiguration, Format[] formatArr, SampleStream sampleStream, long j, boolean z, boolean z2, long j2, long j3) throws ExoPlaybackException;

    /* renamed from: a */
    void mo30251a(Format[] formatArr, SampleStream sampleStream, long j, long j2) throws ExoPlaybackException;

    /* renamed from: b */
    boolean mo25064b();

    /* renamed from: c */
    boolean mo25063c();

    /* renamed from: d */
    void mo30250d();

    @Nullable
    /* renamed from: e */
    SampleStream mo30249e();

    /* renamed from: f */
    boolean mo30248f();

    /* renamed from: g */
    void mo30247g();

    String getName();

    int getState();

    int getTrackType();

    /* renamed from: h */
    void mo30246h() throws IOException;

    /* renamed from: i */
    boolean mo30245i();

    /* renamed from: j */
    RendererCapabilities mo30244j();

    /* renamed from: l */
    long mo30243l();

    @Nullable
    /* renamed from: m */
    MediaClock mo26427m();

    void reset();

    void setIndex(int i);

    void start() throws ExoPlaybackException;

    void stop();
}
