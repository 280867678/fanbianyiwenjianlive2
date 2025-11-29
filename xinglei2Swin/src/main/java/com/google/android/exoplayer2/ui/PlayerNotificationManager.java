package com.google.android.exoplayer2.ui;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.media.session.MediaSessionCompat.Token;
import androidx.annotation.DrawableRes;
import androidx.annotation.Nullable;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat.Action;
import androidx.core.app.NotificationCompat.Builder;
import androidx.core.app.NotificationCompat.Style;
import androidx.core.app.NotificationManagerCompat;
import androidx.media.app.NotificationCompat.MediaStyle;
import com.google.android.exoplayer2.ControlDispatcher;
import com.google.android.exoplayer2.DefaultControlDispatcher;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Player$EventListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NotificationUtil;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public class PlayerNotificationManager {
    public static final String ACTION_FAST_FORWARD = "com.google.android.exoplayer.ffwd";
    public static final String ACTION_NEXT = "com.google.android.exoplayer.next";
    public static final String ACTION_PAUSE = "com.google.android.exoplayer.pause";
    public static final String ACTION_PLAY = "com.google.android.exoplayer.play";
    public static final String ACTION_PREVIOUS = "com.google.android.exoplayer.prev";
    public static final String ACTION_REWIND = "com.google.android.exoplayer.rewind";
    public static final String ACTION_STOP = "com.google.android.exoplayer.stop";
    public static final int DEFAULT_FAST_FORWARD_MS = 15000;
    public static final int DEFAULT_REWIND_MS = 5000;
    private static final long MAX_POSITION_FOR_SEEK_TO_PREVIOUS = 3000;
    private int badgeIconType;
    private final String channelId;
    private int color;
    private boolean colorized;
    private final Context context;
    private ControlDispatcher controlDispatcher;
    private int currentNotificationTag;
    @Nullable
    private final PlayerNotificationManager$CustomActionReceiver customActionReceiver;
    private final Map<String, Action> customActions;
    private int defaults;
    private long fastForwardMs;
    private final IntentFilter intentFilter;
    private boolean isNotificationStarted;
    private int lastPlaybackState;
    private final Handler mainHandler;
    private final PlayerNotificationManager$MediaDescriptionAdapter mediaDescriptionAdapter;
    @Nullable
    private Token mediaSessionToken;
    private final PlayerNotificationManager$NotificationBroadcastReceiver notificationBroadcastReceiver;
    private final int notificationId;
    @Nullable
    private PlayerNotificationManager$NotificationListener notificationListener;
    private final NotificationManagerCompat notificationManager;
    private boolean ongoing;
    private final Map<String, Action> playbackActions;
    @Nullable
    private Player player;
    private final Player$EventListener playerListener;
    private int priority;
    private long rewindMs;
    @DrawableRes
    private int smallIconResourceId;
    @Nullable
    private String stopAction;
    @Nullable
    private PendingIntent stopPendingIntent;
    private boolean useChronometer;
    private boolean useNavigationActions;
    private boolean usePlayPauseActions;
    private int visibility;
    private boolean wasPlayWhenReady;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Priority {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Visibility {
    }

    public static PlayerNotificationManager createWithNotificationChannel(Context context, String str, @StringRes int i, int i2, PlayerNotificationManager$MediaDescriptionAdapter playerNotificationManager$MediaDescriptionAdapter) {
        NotificationUtil.createNotificationChannel(context, str, i, 2);
        return new PlayerNotificationManager(context, str, i2, playerNotificationManager$MediaDescriptionAdapter);
    }

    public PlayerNotificationManager(Context context, String str, int i, PlayerNotificationManager$MediaDescriptionAdapter playerNotificationManager$MediaDescriptionAdapter) {
        this(context, str, i, playerNotificationManager$MediaDescriptionAdapter, null);
    }

    public PlayerNotificationManager(Context context, String str, int i, PlayerNotificationManager$MediaDescriptionAdapter playerNotificationManager$MediaDescriptionAdapter, @Nullable PlayerNotificationManager$CustomActionReceiver playerNotificationManager$CustomActionReceiver) {
        this.context = context.getApplicationContext();
        this.channelId = str;
        this.notificationId = i;
        this.mediaDescriptionAdapter = playerNotificationManager$MediaDescriptionAdapter;
        this.customActionReceiver = playerNotificationManager$CustomActionReceiver;
        this.controlDispatcher = new DefaultControlDispatcher();
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.notificationManager = NotificationManagerCompat.from(context);
        this.playerListener = new PlayerNotificationManager$PlayerListener(this, 0);
        this.notificationBroadcastReceiver = new PlayerNotificationManager$NotificationBroadcastReceiver(this);
        this.intentFilter = new IntentFilter();
        this.useNavigationActions = true;
        this.usePlayPauseActions = true;
        this.ongoing = true;
        this.colorized = true;
        this.useChronometer = true;
        this.color = 0;
        this.smallIconResourceId = R.drawable.exo_notification_small_icon;
        this.defaults = 0;
        this.priority = -1;
        this.fastForwardMs = 15000;
        this.rewindMs = 5000;
        i = ACTION_STOP;
        this.stopAction = i;
        this.badgeIconType = 1;
        this.visibility = 1;
        this.playbackActions = createPlaybackActions(context);
        for (String addAction : this.playbackActions.keySet()) {
            this.intentFilter.addAction(addAction);
        }
        if (playerNotificationManager$CustomActionReceiver != null) {
            context = playerNotificationManager$CustomActionReceiver.createCustomActions(context);
        } else {
            context = Collections.emptyMap();
        }
        this.customActions = context;
        for (String str2 : this.customActions.keySet()) {
            this.intentFilter.addAction(str2);
        }
        this.stopPendingIntent = ((Action) Assertions.checkNotNull(this.playbackActions.get(i))).actionIntent;
    }

    public final void setPlayer(@Nullable Player player) {
        Player player2 = this.player;
        if (player2 != player) {
            if (player2 != null) {
                player2.removeListener(this.playerListener);
                if (player == null) {
                    stopNotification();
                }
            }
            this.player = player;
            if (player != null) {
                this.wasPlayWhenReady = player.getPlayWhenReady();
                this.lastPlaybackState = player.getPlaybackState();
                player.addListener(this.playerListener);
                if (this.lastPlaybackState != 1) {
                    startOrUpdateNotification();
                }
            }
        }
    }

    public final void setControlDispatcher(ControlDispatcher controlDispatcher) {
        if (controlDispatcher == null) {
            controlDispatcher = new DefaultControlDispatcher();
        }
        this.controlDispatcher = controlDispatcher;
    }

    public final void setNotificationListener(PlayerNotificationManager$NotificationListener playerNotificationManager$NotificationListener) {
        this.notificationListener = playerNotificationManager$NotificationListener;
    }

    public final void setFastForwardIncrementMs(long j) {
        if (this.fastForwardMs != j) {
            this.fastForwardMs = j;
            maybeUpdateNotification();
        }
    }

    public final void setRewindIncrementMs(long j) {
        if (this.rewindMs != j) {
            this.rewindMs = j;
            maybeUpdateNotification();
        }
    }

    public final void setUseNavigationActions(boolean z) {
        if (this.useNavigationActions != z) {
            this.useNavigationActions = z;
            maybeUpdateNotification();
        }
    }

    public final void setUsePlayPauseActions(boolean z) {
        if (this.usePlayPauseActions != z) {
            this.usePlayPauseActions = z;
            maybeUpdateNotification();
        }
    }

    public final void setStopAction(@Nullable String str) {
        if (!Util.areEqual(str, this.stopAction)) {
            this.stopAction = str;
            String str2 = ACTION_STOP;
            if (str2.equals(str)) {
                this.stopPendingIntent = ((Action) Assertions.checkNotNull(this.playbackActions.get(str2))).actionIntent;
            } else if (str != null) {
                this.stopPendingIntent = ((Action) Assertions.checkNotNull(this.customActions.get(str))).actionIntent;
            } else {
                this.stopPendingIntent = null;
            }
            maybeUpdateNotification();
        }
    }

    public final void setMediaSessionToken(Token token) {
        if (!Util.areEqual(this.mediaSessionToken, token)) {
            this.mediaSessionToken = token;
            maybeUpdateNotification();
        }
    }

    public final void setBadgeIconType(int i) {
        if (this.badgeIconType != i) {
            if (!(i == 0 || i == 1)) {
                if (i != 2) {
                    throw new IllegalArgumentException();
                }
            }
            this.badgeIconType = i;
            maybeUpdateNotification();
        }
    }

    public final void setColorized(boolean z) {
        if (this.colorized != z) {
            this.colorized = z;
            maybeUpdateNotification();
        }
    }

    public final void setDefaults(int i) {
        if (this.defaults != i) {
            this.defaults = i;
            maybeUpdateNotification();
        }
    }

    public final void setColor(int i) {
        if (this.color != i) {
            this.color = i;
            maybeUpdateNotification();
        }
    }

    public final void setOngoing(boolean z) {
        if (this.ongoing != z) {
            this.ongoing = z;
            maybeUpdateNotification();
        }
    }

    public final void setPriority(int i) {
        if (this.priority != i) {
            if (!(i == -2 || i == -1 || i == 0 || i == 1)) {
                if (i != 2) {
                    throw new IllegalArgumentException();
                }
            }
            this.priority = i;
            maybeUpdateNotification();
        }
    }

    public final void setSmallIcon(@DrawableRes int i) {
        if (this.smallIconResourceId != i) {
            this.smallIconResourceId = i;
            maybeUpdateNotification();
        }
    }

    public final void setUseChronometer(boolean z) {
        if (this.useChronometer != z) {
            this.useChronometer = z;
            maybeUpdateNotification();
        }
    }

    public final void setVisibility(int i) {
        if (this.visibility != i) {
            if (!(i == -1 || i == 0)) {
                if (i != 1) {
                    throw new IllegalStateException();
                }
            }
            this.visibility = i;
            maybeUpdateNotification();
        }
    }

    @RequiresNonNull({"player"})
    private Notification updateNotification(@Nullable Bitmap bitmap) {
        bitmap = createNotification(this.player, bitmap);
        this.notificationManager.notify(this.notificationId, bitmap);
        return bitmap;
    }

    private void startOrUpdateNotification() {
        if (this.player != null) {
            Notification updateNotification = updateNotification(null);
            if (!this.isNotificationStarted) {
                this.isNotificationStarted = true;
                this.context.registerReceiver(this.notificationBroadcastReceiver, this.intentFilter);
                PlayerNotificationManager$NotificationListener playerNotificationManager$NotificationListener = this.notificationListener;
                if (playerNotificationManager$NotificationListener != null) {
                    playerNotificationManager$NotificationListener.onNotificationStarted(this.notificationId, updateNotification);
                }
            }
        }
    }

    private void maybeUpdateNotification() {
        if (this.isNotificationStarted && this.player != null) {
            updateNotification(null);
        }
    }

    private void stopNotification() {
        if (this.isNotificationStarted) {
            this.notificationManager.cancel(this.notificationId);
            this.isNotificationStarted = false;
            this.context.unregisterReceiver(this.notificationBroadcastReceiver);
            PlayerNotificationManager$NotificationListener playerNotificationManager$NotificationListener = this.notificationListener;
            if (playerNotificationManager$NotificationListener != null) {
                playerNotificationManager$NotificationListener.onNotificationCancelled(this.notificationId);
            }
        }
    }

    protected Notification createNotification(Player player, @Nullable Bitmap bitmap) {
        boolean isPlayingAd = player.isPlayingAd();
        Builder builder = new Builder(this.context, this.channelId);
        List actions = getActions(player);
        for (int i = 0; i < actions.size(); i++) {
            Action action;
            String str = (String) actions.get(i);
            if (this.playbackActions.containsKey(str)) {
                action = (Action) this.playbackActions.get(str);
            } else {
                action = (Action) this.customActions.get(str);
            }
            if (action != null) {
                builder.addAction(action);
            }
        }
        Style mediaStyle = new MediaStyle();
        builder.setStyle(mediaStyle);
        Token token = this.mediaSessionToken;
        if (token != null) {
            mediaStyle.setMediaSession(token);
        }
        mediaStyle.setShowActionsInCompactView(getActionIndicesForCompactView(player));
        isPlayingAd = (this.stopAction == null || isPlayingAd) ? false : true;
        mediaStyle.setShowCancelButton(isPlayingAd);
        if (isPlayingAd) {
            PendingIntent pendingIntent = this.stopPendingIntent;
            if (pendingIntent != null) {
                builder.setDeleteIntent(pendingIntent);
                mediaStyle.setCancelButtonIntent(this.stopPendingIntent);
            }
        }
        builder.setBadgeIconType(this.badgeIconType).setOngoing(this.ongoing).setColor(this.color).setColorized(this.colorized).setSmallIcon(this.smallIconResourceId).setVisibility(this.visibility).setPriority(this.priority).setDefaults(this.defaults);
        if (this.useChronometer && !player.isCurrentWindowDynamic() && player.getPlayWhenReady() && player.getPlaybackState() == 3) {
            builder.setWhen(System.currentTimeMillis() - player.getContentPosition()).setShowWhen(true).setUsesChronometer(true);
        } else {
            builder.setShowWhen(false).setUsesChronometer(false);
        }
        builder.setContentTitle(this.mediaDescriptionAdapter.getCurrentContentTitle(player));
        builder.setContentText(this.mediaDescriptionAdapter.getCurrentContentText(player));
        if (bitmap == null) {
            bitmap = this.mediaDescriptionAdapter;
            int i2 = this.currentNotificationTag + 1;
            this.currentNotificationTag = i2;
            bitmap = bitmap.getCurrentLargeIcon(player, new PlayerNotificationManager$BitmapCallback(this, i2, null));
        }
        if (bitmap != null) {
            builder.setLargeIcon(bitmap);
        }
        player = this.mediaDescriptionAdapter.createCurrentContentIntent(player);
        if (player != null) {
            builder.setContentIntent(player);
        }
        return builder.build();
    }

    protected List<String> getActions(Player player) {
        List<String> arrayList = new ArrayList();
        if (!player.isPlayingAd()) {
            if (this.useNavigationActions) {
                arrayList.add(ACTION_PREVIOUS);
            }
            if (this.rewindMs > 0) {
                arrayList.add(ACTION_REWIND);
            }
            if (this.usePlayPauseActions) {
                if (player.getPlayWhenReady()) {
                    arrayList.add(ACTION_PAUSE);
                } else {
                    arrayList.add(ACTION_PLAY);
                }
            }
            if (this.fastForwardMs > 0) {
                arrayList.add(ACTION_FAST_FORWARD);
            }
            if (this.useNavigationActions && player.getNextWindowIndex() != -1) {
                arrayList.add(ACTION_NEXT);
            }
            PlayerNotificationManager$CustomActionReceiver playerNotificationManager$CustomActionReceiver = this.customActionReceiver;
            if (playerNotificationManager$CustomActionReceiver != null) {
                arrayList.addAll(playerNotificationManager$CustomActionReceiver.getCustomActions(player));
            }
            if (ACTION_STOP.equals(this.stopAction) != null) {
                arrayList.add(this.stopAction);
            }
        }
        return arrayList;
    }

    protected int[] getActionIndicesForCompactView(Player player) {
        if (this.usePlayPauseActions == null) {
            return new int[0];
        }
        player = this.useNavigationActions + (this.fastForwardMs > 0 ? 1 : 0);
        return new int[]{player};
    }

    private static Map<String, Action> createPlaybackActions(Context context) {
        Map<String, Action> hashMap = new HashMap();
        String str = ACTION_PLAY;
        hashMap.put(str, new Action(R.drawable.exo_notification_play, context.getString(R.string.exo_controls_play_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_PAUSE;
        hashMap.put(str, new Action(R.drawable.exo_notification_pause, context.getString(R.string.exo_controls_pause_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_STOP;
        hashMap.put(str, new Action(R.drawable.exo_notification_stop, context.getString(R.string.exo_controls_stop_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_REWIND;
        hashMap.put(str, new Action(R.drawable.exo_notification_rewind, context.getString(R.string.exo_controls_rewind_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_FAST_FORWARD;
        hashMap.put(str, new Action(R.drawable.exo_notification_fastforward, context.getString(R.string.exo_controls_fastforward_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_PREVIOUS;
        hashMap.put(str, new Action(R.drawable.exo_notification_previous, context.getString(R.string.exo_controls_previous_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        str = ACTION_NEXT;
        hashMap.put(str, new Action(R.drawable.exo_notification_next, context.getString(R.string.exo_controls_next_description), PendingIntent.getBroadcast(context, 0, new Intent(str).setPackage(context.getPackageName()), 268435456)));
        return hashMap;
    }
}
