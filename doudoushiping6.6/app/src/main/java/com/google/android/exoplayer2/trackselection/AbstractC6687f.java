package com.google.android.exoplayer2.trackselection;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.f */
/* loaded from: classes4.dex */
public interface AbstractC6687f {

    /* renamed from: com.google.android.exoplayer2.trackselection.f$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6688a {
        /* renamed from: b */
        AbstractC6687f mo48322b(TrackGroup trackGroup, int... iArr);
    }

    /* renamed from: a */
    int mo48339a();

    /* renamed from: a */
    int mo48334a(long j, List<? extends AbstractC6371l> list);

    /* renamed from: a */
    int mo48333a(Format format);

    /* renamed from: a */
    Format mo48337a(int i);

    /* renamed from: a */
    void mo48338a(float f);

    /* renamed from: a */
    void mo48335a(long j, long j2, long j3);

    /* renamed from: a */
    boolean mo48336a(int i, long j);

    /* renamed from: b */
    int mo48332b();

    /* renamed from: b */
    int mo48331b(int i);

    /* renamed from: c */
    int mo48329c(int i);

    @AbstractC0209ag
    /* renamed from: c */
    Object mo48330c();

    /* renamed from: d */
    void mo48328d();

    /* renamed from: e */
    void mo48327e();

    /* renamed from: f */
    TrackGroup mo48326f();

    /* renamed from: g */
    int mo48325g();

    /* renamed from: h */
    Format mo48324h();

    /* renamed from: i */
    int mo48323i();
}
