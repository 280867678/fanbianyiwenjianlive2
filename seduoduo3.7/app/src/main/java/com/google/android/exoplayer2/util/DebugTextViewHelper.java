package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.SimpleExoPlayer;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.device.DeviceInfo;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import com.google.android.exoplayer2.video.VideoSize;
import java.util.List;
import java.util.Locale;
import p013c.p017b.p018a.p019a.C0777V;
import p013c.p017b.p018a.p019a.p057q.VideoListener;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class DebugTextViewHelper implements Player.Listener, Runnable {

    /* renamed from: a */
    public final SimpleExoPlayer f19449a;

    /* renamed from: b */
    public final TextView f19450b;

    /* renamed from: a */
    public static String m25681a(DecoderCounters decoderCounters) {
        if (decoderCounters == null) {
            return "";
        }
        decoderCounters.m29586a();
        int i = decoderCounters.f14842d;
        int i2 = decoderCounters.f14844f;
        int i3 = decoderCounters.f14843e;
        int i4 = decoderCounters.f14845g;
        int i5 = decoderCounters.f14846h;
        int i6 = decoderCounters.f14847i;
        StringBuilder sb = new StringBuilder(93);
        sb.append(" sib:");
        sb.append(i);
        sb.append(" sb:");
        sb.append(i2);
        sb.append(" rb:");
        sb.append(i3);
        sb.append(" db:");
        sb.append(i4);
        sb.append(" mcdb:");
        sb.append(i5);
        sb.append(" dk:");
        sb.append(i6);
        return sb.toString();
    }

    /* renamed from: b */
    public static String m25680b(float f) {
        if (f == -1.0f || f == 1.0f) {
            return "";
        }
        String valueOf = String.valueOf(String.format(Locale.US, "%.02f", Float.valueOf(f)));
        return valueOf.length() != 0 ? " par:".concat(valueOf) : new String(" par:");
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo22a() {
        p013c.p017b.p018a.p019a.Player.m36103a(this);
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener
    /* renamed from: a */
    public /* synthetic */ void mo21a(float f) {
        C0777V.m36080a(this, f);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo20a(int i) {
        C0777V.m36079a((Player.Listener) this, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: a */
    public /* synthetic */ void mo19a(int i, int i2) {
        C0777V.m36078a(this, i, i2);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo18a(int i, int i2, int i3, float f) {
        VideoListener.m35926a(this, i, i2, i3, f);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo17a(int i, boolean z) {
        C0777V.m36077a(this, i, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
        C0777V.m36075a(this, mediaItem, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
        C0777V.m36074a(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo14a(Player.Commands commands) {
        C0777V.m36072a(this, commands);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo13a(Player player, Player.Events events) {
        C0777V.m36070a(this, player, events);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo12a(Timeline timeline, int i) {
        C0777V.m36069a(this, timeline, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
        p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
    }

    @Override // com.google.android.exoplayer2.device.DeviceListener
    /* renamed from: a */
    public /* synthetic */ void mo10a(DeviceInfo deviceInfo) {
        C0777V.m36068a(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: a */
    public /* synthetic */ void mo9a(List<Metadata> list) {
        C0777V.m36060b(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo8a(boolean z) {
        p013c.p017b.p018a.p019a.Player.m36084c(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: a */
    public /* synthetic */ void mo7a(boolean z, int i) {
        p013c.p017b.p018a.p019a.Player.m36086b(this, z, i);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener
    /* renamed from: b */
    public /* synthetic */ void mo6b() {
        C0777V.m36081a(this);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    @Deprecated
    /* renamed from: b */
    public /* synthetic */ void mo5b(int i) {
        p013c.p017b.p018a.p019a.Player.m36085c(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    /* renamed from: b */
    public /* synthetic */ void mo4b(boolean z) {
        C0777V.m36059b(this, z);
    }

    /* renamed from: c */
    public String m25679c() {
        Format K = this.f19449a.m30236K();
        DecoderCounters J = this.f19449a.m30237J();
        if (K == null || J == null) {
            return "";
        }
        String str = K.f13932l;
        String str2 = K.f13921a;
        int i = K.f13946z;
        int i2 = K.f13945y;
        String a = m25681a(J);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 36 + String.valueOf(str2).length() + String.valueOf(a).length());
        sb.append("\n");
        sb.append(str);
        sb.append("(id:");
        sb.append(str2);
        sb.append(" hz:");
        sb.append(i);
        sb.append(" ch:");
        sb.append(i2);
        sb.append(a);
        sb.append(")");
        return sb.toString();
    }

    /* renamed from: d */
    public String m25678d() {
        String e = m25677e();
        String f = m25676f();
        String c = m25679c();
        StringBuilder sb = new StringBuilder(String.valueOf(e).length() + String.valueOf(f).length() + String.valueOf(c).length());
        sb.append(e);
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: e */
    public String m25677e() {
        int playbackState = this.f19449a.getPlaybackState();
        return String.format("playWhenReady:%s playbackState:%s window:%s", Boolean.valueOf(this.f19449a.mo30139q()), playbackState != 1 ? playbackState != 2 ? playbackState != 3 ? playbackState != 4 ? IjkMediaMeta.IJKM_VAL_TYPE__UNKNOWN : "ended" : "ready" : "buffering" : "idle", Integer.valueOf(this.f19449a.mo30159g()));
    }

    /* renamed from: f */
    public String m25676f() {
        Format N = this.f19449a.m30233N();
        DecoderCounters M = this.f19449a.m30234M();
        if (N == null || M == null) {
            return "";
        }
        String str = N.f13932l;
        String str2 = N.f13921a;
        int i = N.f13937q;
        int i2 = N.f13938r;
        String b = m25680b(N.f13941u);
        String a = m25681a(M);
        String a2 = m25682a(M.f14848j, M.f14849k);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 39 + String.valueOf(str2).length() + String.valueOf(b).length() + String.valueOf(a).length() + String.valueOf(a2).length());
        sb.append("\n");
        sb.append(str);
        sb.append("(id:");
        sb.append(str2);
        sb.append(" r:");
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        sb.append(b);
        sb.append(a);
        sb.append(" vfpo: ");
        sb.append(a2);
        sb.append(")");
        return sb.toString();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: g */
    public final void m25675g() {
        this.f19450b.setText(m25678d());
        this.f19450b.removeCallbacks(this);
        this.f19450b.postDelayed(this, 1000L);
    }

    @Override // com.google.android.exoplayer2.text.TextOutput
    public /* synthetic */ void onCues(List<Cue> list) {
        C0777V.m36064a(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onIsLoadingChanged(boolean z) {
        C0777V.m36063a(this, z);
    }

    @Override // com.google.android.exoplayer2.metadata.MetadataOutput
    public /* synthetic */ void onMetadata(Metadata metadata) {
        C0777V.m36067a(this, metadata);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlayWhenReadyChanged(boolean z, int i) {
        m25675g();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        C0777V.m36073a(this, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPlaybackStateChanged(int i) {
        m25675g();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
        C0777V.m36076a(this, exoPlaybackException);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public final void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
        m25675g();
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onRepeatModeChanged(int i) {
        C0777V.m36061b(this, i);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        C0777V.m36058c(this, z);
    }

    @Override // com.google.android.exoplayer2.audio.AudioListener, com.google.android.exoplayer2.audio.AudioRendererEventListener
    public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        C0777V.m36057d(this, z);
    }

    @Override // com.google.android.exoplayer2.Player.EventListener
    public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
        C0777V.m36066a(this, trackGroupArray, trackSelectionArray);
    }

    @Override // com.google.android.exoplayer2.video.VideoListener, com.google.android.exoplayer2.video.VideoRendererEventListener
    public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        C0777V.m36065a(this, videoSize);
    }

    @Override // java.lang.Runnable
    public final void run() {
        m25675g();
    }

    /* renamed from: a */
    public static String m25682a(long j, int i) {
        return i == 0 ? "N/A" : String.valueOf((long) (j / i));
    }
}
