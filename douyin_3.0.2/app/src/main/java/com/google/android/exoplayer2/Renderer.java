package com.google.android.exoplayer2;

import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public interface Renderer extends PlayerMessage.AbstractC2520b {

    /* renamed from: a_ */
    public static final int f13221a_ = 0;

    /* renamed from: b_ */
    public static final int f13222b_ = 1;

    /* renamed from: c_ */
    public static final int f13223c_ = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    /* renamed from: a */
    int mo19997a();

    /* renamed from: a */
    void mo22271a(int i);

    /* renamed from: a */
    void mo22270a(long j) throws ExoPlaybackException;

    /* renamed from: a */
    void mo21173a(long j, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo22268a(RendererConfiguration yVar, Format[] formatArr, SampleStream xVar, long j, boolean z, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo22266a(Format[] formatArr, SampleStream xVar, long j) throws ExoPlaybackException;

    /* renamed from: b */
    RendererCapabilities mo22265b();

    /* renamed from: c */
    MediaClock mo22263c();

    /* renamed from: f */
    SampleStream mo22262f();

    /* renamed from: g */
    boolean mo22261g();

    /* renamed from: h */
    void mo22260h();

    /* renamed from: h_ */
    int mo22259h_();

    /* renamed from: i */
    boolean mo22258i();

    /* renamed from: i_ */
    void mo22257i_() throws ExoPlaybackException;

    /* renamed from: j */
    void mo22256j() throws IOException;

    /* renamed from: k */
    void mo22255k() throws ExoPlaybackException;

    /* renamed from: l */
    void mo22254l();

    /* renamed from: n */
    boolean mo20048n();

    /* renamed from: o */
    boolean mo21170o();
}
