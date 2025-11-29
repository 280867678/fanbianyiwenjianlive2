package com.google.android.exoplayer2.p338ui;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.PlaybackPreparer;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.TrackSelectionArray;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager */
/* loaded from: classes.dex */
public class PlayerNotificationManager {

    /* renamed from: a */
    public final Context f18790a;

    /* renamed from: b */
    public final int f18791b;
    @Nullable

    /* renamed from: c */
    public final NotificationListener f18792c;
    @Nullable

    /* renamed from: d */
    public final CustomActionReceiver f18793d;

    /* renamed from: e */
    public final Handler f18794e;

    /* renamed from: f */
    public final NotificationManagerCompat f18795f;

    /* renamed from: g */
    public final NotificationBroadcastReceiver f18796g;

    /* renamed from: h */
    public final Map<String, NotificationCompat.Action> f18797h;

    /* renamed from: i */
    public final int f18798i;
    @Nullable

    /* renamed from: j */
    public Player f18799j;
    @Nullable

    /* renamed from: k */
    public PlaybackPreparer f18800k;

    /* renamed from: l */
    public ControlDispatcher f18801l;

    /* renamed from: m */
    public boolean f18802m;

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$BitmapCallback */
    /* loaded from: classes.dex */
    public final class BitmapCallback {
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$Builder */
    /* loaded from: classes.dex */
    public static class Builder {
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$CustomActionReceiver */
    /* loaded from: classes.dex */
    public interface CustomActionReceiver {
        /* renamed from: a */
        void m26323a(Player player, String str, Intent intent);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$MediaDescriptionAdapter */
    /* loaded from: classes.dex */
    public interface MediaDescriptionAdapter {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$NotificationBroadcastReceiver */
    /* loaded from: classes.dex */
    public class NotificationBroadcastReceiver extends BroadcastReceiver {
        public final /* synthetic */ PlayerNotificationManager this$0;

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Player player = this.this$0.f18799j;
            if (player != null && this.this$0.f18802m && intent.getIntExtra("INSTANCE_ID", this.this$0.f18798i) == this.this$0.f18798i) {
                String action = intent.getAction();
                if ("com.google.android.exoplayer.play".equals(action)) {
                    if (player.getPlaybackState() == 1) {
                        if (this.this$0.f18800k != null) {
                            this.this$0.f18800k.m30283a();
                        } else {
                            this.this$0.f18801l.mo30759c(player);
                        }
                    } else if (player.getPlaybackState() == 4) {
                        this.this$0.f18801l.mo30768a(player, player.mo30159g(), -9223372036854775807L);
                    }
                    this.this$0.f18801l.mo30758c(player, true);
                } else if ("com.google.android.exoplayer.pause".equals(action)) {
                    this.this$0.f18801l.mo30758c(player, false);
                } else if ("com.google.android.exoplayer.prev".equals(action)) {
                    this.this$0.f18801l.mo30756d(player);
                } else if ("com.google.android.exoplayer.rewind".equals(action)) {
                    this.this$0.f18801l.mo30770a(player);
                } else if ("com.google.android.exoplayer.ffwd".equals(action)) {
                    this.this$0.f18801l.mo30762b(player);
                } else if ("com.google.android.exoplayer.next".equals(action)) {
                    this.this$0.f18801l.mo30755e(player);
                } else if ("com.google.android.exoplayer.stop".equals(action)) {
                    this.this$0.f18801l.mo30761b(player, true);
                } else if ("com.google.android.exoplayer.dismiss".equals(action)) {
                    this.this$0.m26331a(true);
                } else if (action != null && this.this$0.f18793d != null && this.this$0.f18797h.containsKey(action)) {
                    this.this$0.f18793d.m26323a(player, action, intent);
                }
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$NotificationListener */
    /* loaded from: classes.dex */
    public interface NotificationListener {
        /* renamed from: a */
        void m26322a(int i, boolean z);
    }

    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$PlayerListener */
    /* loaded from: classes.dex */
    private class PlayerListener implements Player.EventListener {
        public final /* synthetic */ PlayerNotificationManager this$0;

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo22a() {
            p013c.p017b.p018a.p019a.Player.m36103a(this);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo20a(int i) {
            p013c.p017b.p018a.p019a.Player.m36088b(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo16a(@Nullable MediaItem mediaItem, int i) {
            p013c.p017b.p018a.p019a.Player.m36100a(this, mediaItem, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo15a(MediaMetadata mediaMetadata) {
            p013c.p017b.p018a.p019a.Player.m36099a(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo14a(Player.Commands commands) {
            p013c.p017b.p018a.p019a.Player.m36097a(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public void mo13a(Player player, Player.Events events) {
            if (events.m30270a(5, 6, 8, 0, 13, 12, 9, 10)) {
                this.this$0.m26334a();
            }
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo12a(Timeline timeline, int i) {
            p013c.p017b.p018a.p019a.Player.m36094a(this, timeline, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: a */
        public /* synthetic */ void mo11a(Timeline timeline, @Nullable Object obj, int i) {
            p013c.p017b.p018a.p019a.Player.m36093a(this, timeline, obj, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: a */
        public /* synthetic */ void mo9a(List<Metadata> list) {
            p013c.p017b.p018a.p019a.Player.m36091a(this, list);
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

        @Override // com.google.android.exoplayer2.Player.EventListener
        @Deprecated
        /* renamed from: b */
        public /* synthetic */ void mo5b(int i) {
            p013c.p017b.p018a.p019a.Player.m36085c(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        /* renamed from: b */
        public /* synthetic */ void mo4b(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36087b(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onIsLoadingChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36090a(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
            p013c.p017b.p018a.p019a.Player.m36089a(this, z, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            p013c.p017b.p018a.p019a.Player.m36098a(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlaybackStateChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36102a(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPlayerError(ExoPlaybackException exoPlaybackException) {
            p013c.p017b.p018a.p019a.Player.m36101a(this, exoPlaybackException);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
            p013c.p017b.p018a.p019a.Player.m36096a(this, positionInfo, positionInfo2, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onRepeatModeChanged(int i) {
            p013c.p017b.p018a.p019a.Player.m36083d(this, i);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
            p013c.p017b.p018a.p019a.Player.m36082d(this, z);
        }

        @Override // com.google.android.exoplayer2.Player.EventListener
        public /* synthetic */ void onTracksChanged(TrackGroupArray trackGroupArray, TrackSelectionArray trackSelectionArray) {
            p013c.p017b.p018a.p019a.Player.m36092a(this, trackGroupArray, trackSelectionArray);
        }
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$Priority */
    /* loaded from: classes.dex */
    public @interface Priority {
    }

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.ui.PlayerNotificationManager$Visibility */
    /* loaded from: classes.dex */
    public @interface Visibility {
    }

    /* renamed from: a */
    public final void m26331a(boolean z) {
        if (this.f18802m) {
            this.f18802m = false;
            this.f18794e.removeMessages(0);
            this.f18795f.m40199a(this.f18791b);
            this.f18790a.unregisterReceiver(this.f18796g);
            NotificationListener notificationListener = this.f18792c;
            if (notificationListener != null) {
                notificationListener.m26322a(this.f18791b, z);
            }
        }
    }

    /* renamed from: a */
    public final void m26334a() {
        if (!this.f18794e.hasMessages(0)) {
            this.f18794e.sendEmptyMessage(0);
        }
    }
}
