package com.google.android.exoplayer2;

import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Renderer extends PlayerMessage.AbstractC2883b {

    /* renamed from: a_ */
    public static final int f15247a_ = 0;

    /* renamed from: b_ */
    public static final int f15248b_ = 1;

    /* renamed from: c_ */
    public static final int f15249c_ = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: a */
    int mo22582a();

    /* renamed from: a */
    void mo24856a(int i);

    /* renamed from: a */
    void mo24855a(long j) throws ExoPlaybackException;

    /* renamed from: a */
    void mo23758a(long j, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo24853a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo24851a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException;

    /* renamed from: b */
    RendererCapabilities mo24850b();

    /* renamed from: c */
    MediaClock mo24848c();

    /* renamed from: f */
    SampleStream mo24847f();

    /* renamed from: g */
    boolean mo24846g();

    /* renamed from: g_ */
    int mo24845g_();

    /* renamed from: h */
    void mo24844h();

    /* renamed from: h_ */
    void mo24843h_() throws ExoPlaybackException;

    /* renamed from: i */
    boolean mo24842i();

    /* renamed from: j */
    void mo24841j() throws IOException;

    /* renamed from: k */
    void mo24840k() throws ExoPlaybackException;

    /* renamed from: l */
    void mo24839l();

    /* renamed from: n */
    boolean mo22633n();

    /* renamed from: o */
    boolean mo23755o();
}
