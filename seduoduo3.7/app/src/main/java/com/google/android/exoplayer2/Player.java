package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.audio.AudioListener;
import com.google.android.exoplayer2.device.DeviceListener;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.util.ExoFlags;
import com.google.android.exoplayer2.video.VideoListener;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import p013c.p017b.p018a.p019a.C0770L;

/* loaded from: classes.dex */
public interface Player {

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Command {
    }

    /* loaded from: classes.dex */
    public static final class Commands {

        /* renamed from: a */
        public static final Commands f14194a = new Builder().m30276a();

        /* renamed from: b */
        public final ExoFlags f14195b;

        /* loaded from: classes.dex */
        public static final class Builder {

            /* renamed from: a */
            public final ExoFlags.Builder f14196a = new ExoFlags.Builder();

            /* renamed from: a */
            public Builder m30275a(int i) {
                this.f14196a.m25637a(i);
                return this;
            }

            /* renamed from: a */
            public Builder m30274a(int i, boolean z) {
                this.f14196a.m25636a(i, z);
                return this;
            }

            /* renamed from: a */
            public Builder m30272a(int... iArr) {
                this.f14196a.m25634a(iArr);
                return this;
            }

            /* renamed from: a */
            public Builder m30273a(Commands commands) {
                this.f14196a.m25635a(commands.f14195b);
                return this;
            }

            /* renamed from: a */
            public Commands m30276a() {
                return new Commands(this.f14196a.m25638a());
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Commands)) {
                return false;
            }
            return this.f14195b.equals(((Commands) obj).f14195b);
        }

        public int hashCode() {
            return this.f14195b.hashCode();
        }

        public Commands(ExoFlags exoFlags) {
            this.f14195b = exoFlags;
        }

        /* renamed from: a */
        public boolean m30278a(int i) {
            return this.f14195b.m25641a(i);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface DiscontinuityReason {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface EventFlags {
    }

    @Deprecated
    /* loaded from: classes.dex */
    public interface EventListener {
        @Deprecated
        /* renamed from: a */
        void mo22a();

        /* renamed from: a */
        void mo20a(int i);

        /* renamed from: a */
        void mo16a(@Nullable MediaItem mediaItem, int i);

        /* renamed from: a */
        void mo15a(MediaMetadata mediaMetadata);

        /* renamed from: a */
        void mo14a(Commands commands);

        /* renamed from: a */
        void mo13a(Player player, Events events);

        /* renamed from: a */
        void mo12a(Timeline timeline, int i);

        @Deprecated
        /* renamed from: a */
        void mo11a(Timeline timeline, @Nullable Object obj, int i);

        /* renamed from: a */
        void mo9a(List<Metadata> list);

        @Deprecated
        /* renamed from: a */
        void mo8a(boolean z);

        @Deprecated
        /* renamed from: a */
        void mo7a(boolean z, int i);

        @Deprecated
        /* renamed from: b */
        void mo5b(int i);

        /* renamed from: b */
        void mo4b(boolean z);

        void onIsLoadingChanged(boolean z);

        void onPlayWhenReadyChanged(boolean z, int i);

        void onPlaybackParametersChanged(PlaybackParameters playbackParameters);

        void onPlaybackStateChanged(int i);

        void onPlayerError(ExoPlaybackException exoPlaybackException);

        void onPositionDiscontinuity(PositionInfo positionInfo, PositionInfo positionInfo2, int i);

        void onRepeatModeChanged(int i);

        void onShuffleModeEnabledChanged(boolean z);

        void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray);
    }

    /* loaded from: classes.dex */
    public static final class Events {

        /* renamed from: a */
        public final ExoFlags f14197a;

        public Events(ExoFlags exoFlags) {
            this.f14197a = exoFlags;
        }

        /* renamed from: a */
        public boolean m30271a(int i) {
            return this.f14197a.m25641a(i);
        }

        /* renamed from: a */
        public boolean m30270a(int... iArr) {
            return this.f14197a.m25640a(iArr);
        }
    }

    /* loaded from: classes.dex */
    public interface Listener extends VideoListener, AudioListener, TextOutput, MetadataOutput, DeviceListener, EventListener {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface MediaItemTransitionReason {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlayWhenReadyChangeReason {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface PlaybackSuppressionReason {
    }

    /* loaded from: classes.dex */
    public static final class PositionInfo implements Bundleable {

        /* renamed from: a */
        public static final Bundleable.Creator<PositionInfo> f14198a = C0770L.f6554a;
        @Nullable

        /* renamed from: b */
        public final Object f14199b;

        /* renamed from: c */
        public final int f14200c;
        @Nullable

        /* renamed from: d */
        public final Object f14201d;

        /* renamed from: e */
        public final int f14202e;

        /* renamed from: f */
        public final long f14203f;

        /* renamed from: g */
        public final long f14204g;

        /* renamed from: h */
        public final int f14205h;

        /* renamed from: i */
        public final int f14206i;

        public PositionInfo(@Nullable Object obj, int i, @Nullable Object obj2, int i2, long j, long j2, int i3, int i4) {
            this.f14199b = obj;
            this.f14200c = i;
            this.f14201d = obj2;
            this.f14202e = i2;
            this.f14203f = j;
            this.f14204g = j2;
            this.f14205h = i3;
            this.f14206i = i4;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || PositionInfo.class != obj.getClass()) {
                return false;
            }
            PositionInfo positionInfo = (PositionInfo) obj;
            return this.f14200c == positionInfo.f14200c && this.f14202e == positionInfo.f14202e && this.f14203f == positionInfo.f14203f && this.f14204g == positionInfo.f14204g && this.f14205h == positionInfo.f14205h && this.f14206i == positionInfo.f14206i && Objects.m19052a(this.f14199b, positionInfo.f14199b) && Objects.m19052a(this.f14201d, positionInfo.f14201d);
        }

        public int hashCode() {
            return Objects.m19051a(this.f14199b, Integer.valueOf(this.f14200c), this.f14201d, Integer.valueOf(this.f14202e), Integer.valueOf(this.f14200c), Long.valueOf(this.f14203f), Long.valueOf(this.f14204g), Integer.valueOf(this.f14205h), Integer.valueOf(this.f14206i));
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface RepeatMode {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface State {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface TimelineChangeReason {
    }

    /* renamed from: a */
    PlaybackParameters mo30226a();

    /* renamed from: a */
    void mo30224a(int i, int i2);

    /* renamed from: a */
    void mo30222a(int i, long j);

    /* renamed from: a */
    void mo30218a(@Nullable SurfaceView surfaceView);

    /* renamed from: a */
    void mo30217a(@Nullable TextureView textureView);

    /* renamed from: a */
    void mo30216a(PlaybackParameters playbackParameters);

    @Deprecated
    /* renamed from: a */
    void mo30215a(EventListener eventListener);

    /* renamed from: a */
    void mo30214a(Listener listener);

    /* renamed from: a */
    void mo30192a(boolean z);

    /* renamed from: a */
    boolean mo30282a(int i);

    /* renamed from: b */
    void mo30185b(@Nullable SurfaceView surfaceView);

    /* renamed from: b */
    void mo30184b(@Nullable TextureView textureView);

    @Deprecated
    /* renamed from: b */
    void mo30183b(EventListener eventListener);

    /* renamed from: b */
    void mo30182b(Listener listener);

    /* renamed from: b */
    void mo30171b(boolean z);

    /* renamed from: b */
    boolean mo30189b();

    /* renamed from: c */
    long mo30169c();

    @Deprecated
    /* renamed from: c */
    void mo30165c(boolean z);

    /* renamed from: e */
    List<Metadata> mo30162e();

    /* renamed from: f */
    boolean mo30281f();

    /* renamed from: g */
    int mo30159g();

    long getCurrentPosition();

    long getDuration();

    int getPlaybackState();

    int getRepeatMode();

    @Nullable
    /* renamed from: h */
    ExoPlaybackException mo30157h();

    /* renamed from: i */
    List<Cue> mo30155i();

    boolean isPlaying();

    /* renamed from: j */
    int mo30153j();

    /* renamed from: k */
    int mo30151k();

    /* renamed from: l */
    TrackGroupArray mo30149l();

    /* renamed from: m */
    Timeline mo30147m();

    /* renamed from: n */
    Looper mo30145n();

    /* renamed from: o */
    TrackSelectionArray mo30143o();

    /* renamed from: p */
    Commands mo30141p();

    void prepare();

    /* renamed from: q */
    boolean mo30139q();

    /* renamed from: r */
    int mo30138r();

    /* renamed from: s */
    int mo30137s();

    void setRepeatMode(int i);

    /* renamed from: t */
    long mo30136t();

    /* renamed from: u */
    int mo30280u();

    /* renamed from: v */
    long mo30135v();

    /* renamed from: w */
    int mo30279w();

    /* renamed from: x */
    boolean mo30134x();

    /* renamed from: y */
    long mo30133y();
}
