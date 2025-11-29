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
import android.support.p004v4.media.session.AbstractC0029a;
import android.support.p004v4.media.session.MediaSessionCompat;
import androidx.media.AudioAttributesCompat;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: android.support.v4.media.session.c */
/* loaded from: classes.dex */
public abstract class AbstractC0034c implements IBinder.DeathRecipient {

    /* renamed from: a */
    final MediaController.Callback f74a;

    /* renamed from: b */
    HandlerC0036b f75b;

    /* renamed from: c */
    AbstractC0029a f76c;

    /* renamed from: android.support.v4.media.session.c$a */
    /* loaded from: classes.dex */
    private static class C0035a extends MediaController.Callback {

        /* renamed from: a */
        private final WeakReference<AbstractC0034c> f77a;

        C0035a(AbstractC0034c abstractC0034c) {
            this.f77a = new WeakReference<>(abstractC0034c);
        }

        @Override // android.media.session.MediaController.Callback
        public void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26511a(new C0038d(playbackInfo.getPlaybackType(), AudioAttributesCompat.m23908c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.m26535a(bundle);
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26510b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26509c(MediaMetadataCompat.m26541l(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c == null || abstractC0034c.f76c != null) {
                return;
            }
            abstractC0034c.m26508d(PlaybackStateCompat.m26520l(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26507e(MediaSessionCompat.QueueItem.m26533C(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26506f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26505g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.m26535a(bundle);
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                if (abstractC0034c.f76c != null && Build.VERSION.SDK_INT < 23) {
                    return;
                }
                abstractC0034c.m26504h(str, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.c$b */
    /* loaded from: classes.dex */
    public class HandlerC0036b extends Handler {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.c$c */
    /* loaded from: classes.dex */
    public static class BinderC0037c extends AbstractC0029a.AbstractBinderC0030a {

        /* renamed from: a */
        private final WeakReference<AbstractC0034c> f78a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public BinderC0037c(AbstractC0034c abstractC0034c) {
            this.f78a = new WeakReference<>(abstractC0034c);
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: f */
        public void mo26502f() {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(13, null, null);
            }
        }

        /* renamed from: g */
        public void mo26501g(Bundle bundle) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(7, bundle, null);
            }
        }

        /* renamed from: h */
        public void mo26500h(List<MediaSessionCompat.QueueItem> list) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(5, list, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: j */
        public void mo26499j(boolean z) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(11, Boolean.valueOf(z), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: k */
        public void mo26498k(boolean z) {
        }

        /* renamed from: l */
        public void mo26497l(CharSequence charSequence) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(6, charSequence, null);
            }
        }

        /* renamed from: m */
        public void mo26496m() {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(8, null, null);
            }
        }

        /* renamed from: n */
        public void mo26495n(MediaMetadataCompat mediaMetadataCompat) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: o */
        public void mo26494o(int i) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(12, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        public void onRepeatModeChanged(int i) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(9, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: p */
        public void mo26493p(PlaybackStateCompat playbackStateCompat) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: q */
        public void mo26492q(String str, Bundle bundle) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(1, str, bundle);
            }
        }

        /* renamed from: r */
        public void mo26491r(ParcelableVolumeInfo parcelableVolumeInfo) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m26503i(4, parcelableVolumeInfo != null ? new C0038d(parcelableVolumeInfo.f50a, parcelableVolumeInfo.f51b, parcelableVolumeInfo.f52c, parcelableVolumeInfo.f53d, parcelableVolumeInfo.f54e) : null, null);
            }
        }
    }

    public AbstractC0034c() {
        if (Build.VERSION.SDK_INT >= 21) {
            this.f74a = new C0035a(this);
            return;
        }
        this.f74a = null;
        this.f76c = new BinderC0037c(this);
    }

    /* renamed from: a */
    public void m26511a(C0038d c0038d) {
    }

    /* renamed from: b */
    public void m26510b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        m26503i(8, null, null);
    }

    /* renamed from: c */
    public void m26509c(MediaMetadataCompat mediaMetadataCompat) {
    }

    /* renamed from: d */
    public void m26508d(PlaybackStateCompat playbackStateCompat) {
    }

    /* renamed from: e */
    public void m26507e(List<MediaSessionCompat.QueueItem> list) {
    }

    /* renamed from: f */
    public void m26506f(CharSequence charSequence) {
    }

    /* renamed from: g */
    public void m26505g() {
    }

    /* renamed from: h */
    public void m26504h(String str, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m26503i(int i, Object obj, Bundle bundle) {
        if (this.f75b == null) {
            return;
        }
        throw null;
    }
}
