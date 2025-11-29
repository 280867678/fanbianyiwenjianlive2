package com.google.android.exoplayer2;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.u;

/* compiled from: ExoPlayer.java */
/* loaded from: classes.dex */
public interface g extends Player {
    @Deprecated

    /* renamed from: a  reason: collision with root package name */
    public static final int f4921a = 1;
    @Deprecated

    /* renamed from: b  reason: collision with root package name */
    public static final int f4922b = 2;
    @Deprecated

    /* renamed from: c  reason: collision with root package name */
    public static final int f4923c = 3;
    @Deprecated

    /* renamed from: d  reason: collision with root package name */
    public static final int f4924d = 4;
    @Deprecated
    public static final int e = 0;
    @Deprecated
    public static final int f = 1;
    @Deprecated
    public static final int g = 2;

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface a extends Player.b {
    }

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public interface b extends u.b {
    }

    /* compiled from: ExoPlayer.java */
    @Deprecated
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final u.b f4925a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4926b;

        /* renamed from: c  reason: collision with root package name */
        public final Object f4927c;

        @Deprecated
        public c(u.b bVar, int i, Object obj) {
            this.f4925a = bVar;
            this.f4926b = i;
            this.f4927c = obj;
        }
    }

    u a(u.b bVar);

    void a(s sVar);

    void a(s sVar, boolean z, boolean z2);

    void a(@Nullable y yVar);

    @Deprecated
    void a(c... cVarArr);

    Looper b();

    @Deprecated
    void b(c... cVarArr);
}
