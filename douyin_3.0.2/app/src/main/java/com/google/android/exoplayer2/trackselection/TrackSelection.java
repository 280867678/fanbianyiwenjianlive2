package com.google.android.exoplayer2.trackselection;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.p169a.MediaChunk;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.trackselection.f */
/* loaded from: classes.dex */
public interface TrackSelection {

    /* compiled from: TrackSelection.java */
    /* renamed from: com.google.android.exoplayer2.trackselection.f$a */
    /* loaded from: classes.dex */
    public interface AbstractC2438a {
        /* renamed from: b */
        TrackSelection mo20898b(TrackGroup trackGroup, int... iArr);
    }

    /* renamed from: a */
    int mo20915a();

    /* renamed from: a */
    int mo20910a(long j, List<? extends MediaChunk> list);

    /* renamed from: a */
    int mo20909a(Format format);

    /* renamed from: a */
    Format mo20913a(int i);

    /* renamed from: a */
    void mo20914a(float f);

    /* renamed from: a */
    void mo20911a(long j, long j2, long j3);

    /* renamed from: a */
    boolean mo20912a(int i, long j);

    /* renamed from: b */
    int mo20908b();

    /* renamed from: b */
    int mo20907b(int i);

    /* renamed from: c */
    int mo20905c(int i);

    @Nullable
    /* renamed from: c */
    Object mo20906c();

    /* renamed from: d */
    void mo20904d();

    /* renamed from: e */
    void mo20903e();

    /* renamed from: f */
    TrackGroup mo20902f();

    /* renamed from: g */
    int mo20901g();

    /* renamed from: h */
    Format mo20900h();

    /* renamed from: i */
    int mo20899i();
}
