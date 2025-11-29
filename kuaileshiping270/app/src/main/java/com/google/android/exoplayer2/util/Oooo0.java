package com.google.android.exoplayer2.util;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.support.p000v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import androidx.annotation.RequiresApi;
import java.util.List;

@RequiresApi(21)
/* loaded from: classes3.dex */
public class Oooo0 {

    /* loaded from: classes7.dex */
    public interface OooO00o {
        void OooO00o(Bundle bundle);

        void OooO0O0(List<?> list);

        void OooO0OO(CharSequence charSequence);

        void OooO0Oo();

        void OooO0o(int i, int i2, int i3, int i4, int i5);

        void OooO0o0(Object obj);

        void OooO0oO(Object obj);

        void OooO0oo(String str, Bundle bundle);
    }

    /* loaded from: classes3.dex */
    public static class OooO0O0<T extends OooO00o> extends MediaController.Callback {
        public final T OooO00o;

        public OooO0O0(T t) {
            this.OooO00o = t;
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            this.OooO00o.OooO0o(playbackInfo.getPlaybackType(), OooO0OO.OooO0O0(playbackInfo), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.OooO00o(bundle);
            this.OooO00o.OooO00o(bundle);
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            this.OooO00o.OooO0o0(mediaMetadata);
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            this.OooO00o.OooO0oO(playbackState);
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            this.OooO00o.OooO0O0(list);
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            this.OooO00o.OooO0OO(charSequence);
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            this.OooO00o.OooO0Oo();
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.OooO00o(bundle);
            this.OooO00o.OooO0oo(str, bundle);
        }
    }

    /* loaded from: classes3.dex */
    public static class OooO0OO {
        public static AudioAttributes OooO00o(Object obj) {
            return ((MediaController.PlaybackInfo) obj).getAudioAttributes();
        }

        public static int OooO0O0(Object obj) {
            return OooO0OO(OooO00o(obj));
        }

        public static int OooO0OO(AudioAttributes audioAttributes) {
            if ((audioAttributes.getFlags() & 1) == 1) {
                return 7;
            }
            if ((audioAttributes.getFlags() & 4) == 4) {
                return 6;
            }
            int usage = audioAttributes.getUsage();
            if (usage == 13) {
                return 1;
            }
            switch (usage) {
                case 2:
                    return 0;
                case 3:
                    return 8;
                case 4:
                    return 4;
                case 5:
                case 7:
                case 8:
                case 9:
                case 10:
                    return 5;
                case 6:
                    return 2;
                default:
                    return 3;
            }
        }
    }

    public static Object OooO00o(OooO00o oooO00o) {
        return new OooO0O0(oooO00o);
    }

    public static boolean OooO0O0(Object obj, KeyEvent keyEvent) {
        return ((MediaController) obj).dispatchMediaButtonEvent(keyEvent);
    }

    public static Object OooO0OO(Context context, Object obj) {
        return new MediaController(context, (MediaSession.Token) obj);
    }

    public static void OooO0Oo(Object obj, String str, Bundle bundle, ResultReceiver resultReceiver) {
        ((MediaController) obj).sendCommand(str, bundle, resultReceiver);
    }
}
