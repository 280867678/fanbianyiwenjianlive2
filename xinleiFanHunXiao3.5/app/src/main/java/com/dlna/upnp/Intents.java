package com.dlna.upnp;

import android.content.Intent;
import java.io.Serializable;

/* loaded from: classes7.dex */
public class Intents {
    public static final String ACTION_CHANGE_DEVICE = "com.zane.androidupnp.action.change_device";
    public static final String ACTION_GET_POSITION = "com.zane.androidupnp.action.get_position";
    public static final String ACTION_PAUSED_PLAYBACK = "com.zane.androidupnp.action.paused_playback";
    public static final String ACTION_PLAYING = "com.zane.androidupnp.action.playing";
    public static final String ACTION_PLAY_COMPLETE = "com.zane.androidupnp.action.play_complete";
    public static final String ACTION_POSITION_CALLBACK = "com.zane.androidupnp.action.position_callback";
    public static final String ACTION_SET_VOLUME = "com.zane.androidupnp.action.set_volume";
    public static final String ACTION_STOPPED = "com.zane.androidupnp.action.stopped";
    public static final String ACTION_TRANSITIONING = "com.zane.androidupnp.action.transitioning";
    public static final String ACTION_UPDATE_LAST_CHANGE = "com.zane.androidupnp.action.update_last_change";
    public static final String ACTION_VOLUME_CALLBACK = "com.zane.androidupnp.action.volume_callback";
    public static final String EXTRA_POSITION = "com.zane.androidupnp.action.extra_position";
    public static final String EXTRA_VOLUME = "com.zane.androidupnp.action.extra_volume";
    public static final String INTENT_ACTION_PREFIX = "com.zane.androidupnp.action.";
    public static final String INTENT_EXTRA_PREFIX = "com.zane.androidupnp.extra.";
    public static final String INTENT_PREFIX = "com.zane.androidupnp.";

    /* loaded from: classes7.dex */
    public static class Builder {
        private final Intent intent;

        public Builder(String str) {
            this.intent = new Intent(Intents.INTENT_PREFIX + str);
        }

        public Builder add(String str, String str2) {
            this.intent.putExtra(str, str2);
            return this;
        }

        public Builder add(String str, CharSequence[] charSequenceArr) {
            this.intent.putExtra(str, charSequenceArr);
            return this;
        }

        public Builder add(String str, int i) {
            this.intent.putExtra(str, i);
            return this;
        }

        public Builder add(String str, int[] iArr) {
            this.intent.putExtra(str, iArr);
            return this;
        }

        public Builder add(String str, boolean[] zArr) {
            this.intent.putExtra(str, zArr);
            return this;
        }

        public Builder add(String str, Serializable serializable) {
            this.intent.putExtra(str, serializable);
            return this;
        }

        public Intent toIntent() {
            return this.intent;
        }
    }
}
