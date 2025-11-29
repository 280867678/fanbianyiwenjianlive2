package android.support.p004v4.media.session;

import android.media.MediaMetadata;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.PlaybackState;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.support.p004v4.media.MediaMetadataCompat;
import android.support.p004v4.media.session.AbstractC0020a;
import android.support.p004v4.media.session.MediaSessionCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: android.support.v4.media.session.c */
/* loaded from: classes.dex */
public abstract class AbstractC0025c implements IBinder.DeathRecipient {

    /* renamed from: a */
    final MediaController.Callback f74a;

    /* renamed from: b */
    HandlerC0027b f75b;

    /* renamed from: c */
    AbstractC0020a f76c;

    /* renamed from: android.support.v4.media.session.c$a */
    /* loaded from: classes.dex */
    private static class C0026a extends MediaController.Callback {

        /* renamed from: a */
        private final WeakReference<AbstractC0025c> f77a;

        C0026a(AbstractC0025c abstractC0025c) {
            this.f77a = new WeakReference<>(abstractC0025c);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo113a(new C0029d(playbackInfo.getPlaybackType(), AudioAttributesCompat.m3338c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.m36a(bundle);
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo114b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo116c(MediaMetadataCompat.m24l(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c == null || abstractC0025c.f76c != null) {
                return;
            }
            abstractC0025c.mo117d(PlaybackStateCompat.m51l(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo118e(MediaSessionCompat.QueueItem.m38C(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo119f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo120g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.m36a(bundle);
            AbstractC0025c abstractC0025c = this.f77a.get();
            if (abstractC0025c != null) {
                if (abstractC0025c.f76c != null && Build.VERSION.SDK_INT < 23) {
                    return;
                }
                abstractC0025c.mo121h(str, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.c$b */
    /* loaded from: classes.dex */
    public class HandlerC0027b extends Handler {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.c$c */
    /* loaded from: classes.dex */
    public static class BinderC0028c extends AbstractC0020a.AbstractBinderC0021a {

        /* renamed from: a */
        private final WeakReference<AbstractC0025c> f78a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC0028c(AbstractC0025c abstractC0025c) {
            this.f78a = new WeakReference<>(abstractC0025c);
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: f */
        public void mo102f() {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(13, null, null);
            }
        }

        /* renamed from: g */
        public void mo52g(Bundle bundle) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(7, bundle, null);
            }
        }

        /* renamed from: h */
        public void mo53h(List<MediaSessionCompat.QueueItem> list) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(5, list, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: j */
        public void mo103j(boolean z) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(11, Boolean.valueOf(z), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: k */
        public void mo104k(boolean z) {
        }

        /* renamed from: l */
        public void mo54l(CharSequence charSequence) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(6, charSequence, null);
            }
        }

        /* renamed from: m */
        public void mo55m() {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(8, null, null);
            }
        }

        /* renamed from: n */
        public void mo56n(MediaMetadataCompat mediaMetadataCompat) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: o */
        public void mo105o(int i) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(12, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        public void onRepeatModeChanged(int i) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(9, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: p */
        public void mo107p(PlaybackStateCompat playbackStateCompat) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: q */
        public void mo108q(String str, Bundle bundle) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(1, str, bundle);
            }
        }

        /* renamed from: r */
        public void mo57r(ParcelableVolumeInfo parcelableVolumeInfo) {
            AbstractC0025c abstractC0025c = this.f78a.get();
            if (abstractC0025c != null) {
                abstractC0025c.mo122i(4, parcelableVolumeInfo != null ? new C0029d(parcelableVolumeInfo.f50a, parcelableVolumeInfo.f51b, parcelableVolumeInfo.f52c, parcelableVolumeInfo.f53d, parcelableVolumeInfo.f54e) : null, null);
            }
        }
    }

    public AbstractC0025c() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f74a = new C0026a(this);
            return;
        }
        this.f74a = null;
        this.f76c = new BinderC0028c(this);
    }

    /* renamed from: a */
    public void mo113a(C0029d c0029d) {
    }

    /* renamed from: b */
    public void mo114b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        mo122i(8, null, null);
    }

    /* renamed from: c */
    public void mo116c(MediaMetadataCompat mediaMetadataCompat) {
    }

    /* renamed from: d */
    public void mo117d(PlaybackStateCompat playbackStateCompat) {
    }

    /* renamed from: e */
    public void mo118e(List<MediaSessionCompat.QueueItem> list) {
    }

    /* renamed from: f */
    public void mo119f(CharSequence charSequence) {
    }

    /* renamed from: g */
    public void mo120g() {
    }

    /* renamed from: h */
    public void mo121h(String str, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void mo122i(int i, Object obj, Bundle bundle) {
        if (this.f75b == null) {
            return;
        }
        throw null;
    }
}
