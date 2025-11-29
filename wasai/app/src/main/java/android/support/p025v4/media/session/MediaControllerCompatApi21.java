package android.support.p025v4.media.session;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.KeyEvent;
import java.util.List;

/* renamed from: android.support.v4.media.session.c */
/* loaded from: classes.dex */
class MediaControllerCompatApi21 {

    /* compiled from: MediaControllerCompatApi21.java */
    /* renamed from: android.support.v4.media.session.c$a */
    /* loaded from: classes.dex */
    public interface AbstractC0453a {
        /* renamed from: a */
        void mo23860a();

        /* renamed from: a */
        void mo23859a(int i, int i2, int i3, int i4, int i5);

        /* renamed from: a */
        void mo23858a(Bundle bundle);

        /* renamed from: a */
        void mo23857a(CharSequence charSequence);

        /* renamed from: a */
        void mo23856a(Object obj);

        /* renamed from: a */
        void mo23855a(String str, Bundle bundle);

        /* renamed from: a */
        void mo23854a(List<?> list);

        /* renamed from: b */
        void mo23853b(Object obj);
    }

    /* renamed from: a */
    public static Object m23864a(Context context, Object obj) {
        return new MediaController(context, (MediaSession.Token) obj);
    }

    /* renamed from: a */
    public static Object m23863a(AbstractC0453a aVar) {
        return new C0454b(aVar);
    }

    /* renamed from: a */
    public static boolean m23862a(Object obj, KeyEvent keyEvent) {
        return ((MediaController) obj).dispatchMediaButtonEvent(keyEvent);
    }

    /* renamed from: a */
    public static void m23861a(Object obj, String str, Bundle bundle, ResultReceiver resultReceiver) {
        ((MediaController) obj).sendCommand(str, bundle, resultReceiver);
    }

    /* compiled from: MediaControllerCompatApi21.java */
    /* renamed from: android.support.v4.media.session.c$c */
    /* loaded from: classes.dex */
    public static class C0455c {
        /* renamed from: a */
        public static AudioAttributes m23851a(Object obj) {
            return ((MediaController.PlaybackInfo) obj).getAudioAttributes();
        }

        /* renamed from: b */
        public static int m23850b(Object obj) {
            return m23852a(m23851a(obj));
        }

        /* renamed from: a */
        private static int m23852a(AudioAttributes audioAttributes) {
            if ((audioAttributes.getFlags() & 1) == 1) {
                return 7;
            }
            if ((audioAttributes.getFlags() & 4) == 4) {
                return 6;
            }
            switch (audioAttributes.getUsage()) {
                case 1:
                case 11:
                case 12:
                case 14:
                    return 3;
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
                case 13:
                    return 1;
                default:
                    return 3;
            }
        }
    }

    /* compiled from: MediaControllerCompatApi21.java */
    /* renamed from: android.support.v4.media.session.c$b */
    /* loaded from: classes.dex */
    static class C0454b<T extends AbstractC0453a> extends MediaController.Callback {

        /* renamed from: a */
        protected final T f2391a;

        public C0454b(T t) {
            this.f2391a = t;
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            this.f2391a.mo23860a();
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            this.f2391a.mo23855a(str, bundle);
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            this.f2391a.mo23856a(playbackState);
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            this.f2391a.mo23853b(mediaMetadata);
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            this.f2391a.mo23854a(list);
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            this.f2391a.mo23857a(charSequence);
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            this.f2391a.mo23858a(bundle);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            this.f2391a.mo23859a(playbackInfo.getPlaybackType(), C0455c.m23850b(playbackInfo), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume());
        }
    }
}
