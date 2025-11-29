package com.google.android.exoplayer2;

import com.google.android.exoplayer2.C6881y;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.util.AbstractC6827m;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* renamed from: com.google.android.exoplayer2.z */
/* loaded from: classes4.dex */
public interface AbstractC6884z extends C6881y.AbstractC6883b {

    /* renamed from: a_ */
    public static final int f22825a_ = 0;

    /* renamed from: b_ */
    public static final int f22826b_ = 1;

    /* renamed from: c_ */
    public static final int f22827c_ = 2;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.z$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6885a {
    }

    /* renamed from: a */
    int mo47358a();

    /* renamed from: a */
    void mo47357a(int i);

    /* renamed from: a */
    void mo47356a(long j) throws ExoPlaybackException;

    /* renamed from: a */
    void mo47355a(long j, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo47354a(C5952ab abVar, Format[] formatArr, AbstractC6588x xVar, long j, boolean z, long j2) throws ExoPlaybackException;

    /* renamed from: a */
    void mo47353a(Format[] formatArr, AbstractC6588x xVar, long j) throws ExoPlaybackException;

    /* renamed from: b */
    AbstractC5951aa mo47352b();

    /* renamed from: c */
    AbstractC6827m mo47351c();

    /* renamed from: f */
    AbstractC6588x mo47350f();

    /* renamed from: g */
    boolean mo47349g();

    /* renamed from: h */
    void mo47348h();

    /* renamed from: i */
    boolean mo47347i();

    /* renamed from: j */
    void mo47346j() throws IOException;

    /* renamed from: k */
    void mo47345k() throws ExoPlaybackException;

    /* renamed from: l */
    void mo47344l();

    /* renamed from: n */
    boolean mo47343n();

    /* renamed from: o */
    boolean mo47342o();

    /* renamed from: u_ */
    int mo47341u_();

    /* renamed from: v_ */
    void mo47340v_() throws ExoPlaybackException;
}
