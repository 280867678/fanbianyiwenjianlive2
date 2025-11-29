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
    public static final int f15183a = 1;
    @Deprecated

    /* renamed from: b */
    public static final int f15184b = 2;
    @Deprecated

    /* renamed from: c */
    public static final int f15185c = 3;
    @Deprecated

    /* renamed from: d */
    public static final int f15186d = 4;
    @Deprecated

    /* renamed from: e */
    public static final int f15187e = 0;
    @Deprecated

    /* renamed from: f */
    public static final int f15188f = 1;
    @Deprecated

    /* renamed from: g */
    public static final int f15189g = 2;

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2204a extends Player.AbstractC2064b {
    }

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC2205b extends PlayerMessage.AbstractC2520b {
    }

    /* renamed from: a */
    Looper mo22748a();

    /* renamed from: a */
    PlayerMessage mo22736a(PlayerMessage.AbstractC2520b bVar);

    /* renamed from: a */
    void mo22742a(@Nullable SeekParameters aaVar);

    /* renamed from: a */
    void mo22741a(MediaSource sVar);

    /* renamed from: a */
    void mo22740a(MediaSource sVar, boolean z, boolean z2);

    @Deprecated
    /* renamed from: a */
    void mo22733a(C2206c... cVarArr);

    @Deprecated
    /* renamed from: b */
    void mo22727b(C2206c... cVarArr);

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* renamed from: com.google.android.exoplayer2.h$c */
    /* loaded from: classes.dex */
    public static final class C2206c {

        /* renamed from: a */
        public final PlayerMessage.AbstractC2520b f15190a;

        /* renamed from: b */
        public final int f15191b;

        /* renamed from: c */
        public final Object f15192c;

        @Deprecated
        public C2206c(PlayerMessage.AbstractC2520b bVar, int i, Object obj) {
            this.f15190a = bVar;
            this.f15191b = i;
            this.f15192c = obj;
        }
    }
}
