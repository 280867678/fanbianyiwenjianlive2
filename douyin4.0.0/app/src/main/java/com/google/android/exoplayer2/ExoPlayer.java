package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.PlayerMessage;
import com.google.android.exoplayer2.source.MediaSource;

/* renamed from: com.google.android.exoplayer2.h */
/* loaded from: classes.dex */
public interface ExoPlayer extends Player {
    @Deprecated

    /* renamed from: a */
    public static final int f17209a = 1;
    @Deprecated

    /* renamed from: b */
    public static final int f17210b = 2;
    @Deprecated

    /* renamed from: c */
    public static final int f17211c = 3;
    @Deprecated

    /* renamed from: d */
    public static final int f17212d = 4;
    @Deprecated

    /* renamed from: e */
    public static final int f17213e = 0;
    @Deprecated

    /* renamed from: f */
    public static final int f17214f = 1;
    @Deprecated

    /* renamed from: g */
    public static final int f17215g = 2;

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2566a extends Player.AbstractC2426b {
    }

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC2567b extends PlayerMessage.AbstractC2883b {
    }

    /* renamed from: a */
    Looper mo25333a();

    /* renamed from: a */
    PlayerMessage mo25321a(PlayerMessage.AbstractC2883b bVar);

    /* renamed from: a */
    void mo25327a(@Nullable SeekParameters aaVar);

    /* renamed from: a */
    void mo25326a(MediaSource sVar);

    /* renamed from: a */
    void mo25325a(MediaSource sVar, boolean z, boolean z2);

    @Deprecated
    /* renamed from: a */
    void mo25318a(C2568c... cVarArr);

    @Deprecated
    /* renamed from: b */
    void mo25312b(C2568c... cVarArr);

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$c */
    /* loaded from: classes.dex */
    public static final class C2568c {

        /* renamed from: a */
        public final PlayerMessage.AbstractC2883b f17216a;

        /* renamed from: b */
        public final int f17217b;

        /* renamed from: c */
        public final Object f17218c;

        @Deprecated
        public C2568c(PlayerMessage.AbstractC2883b bVar, int i, Object obj) {
            this.f17216a = bVar;
            this.f17217b = i;
            this.f17218c = obj;
        }
    }
}
