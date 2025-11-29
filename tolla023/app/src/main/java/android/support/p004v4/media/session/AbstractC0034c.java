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
                abstractC0034c.m27546a(new C0038d(playbackInfo.getPlaybackType(), AudioAttributesCompat.m24943c(playbackInfo.getAudioAttributes()), playbackInfo.getVolumeControl(), playbackInfo.getMaxVolume(), playbackInfo.getCurrentVolume()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onExtrasChanged(Bundle bundle) {
            MediaSessionCompat.m27570a(bundle);
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27545b(bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27544c(MediaMetadataCompat.m27576n(mediaMetadata));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onPlaybackStateChanged(PlaybackState playbackState) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c == null || abstractC0034c.f76c != null) {
                return;
            }
            abstractC0034c.m27543d(PlaybackStateCompat.m27555n(playbackState));
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueChanged(List<MediaSession.QueueItem> list) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27542e(MediaSessionCompat.QueueItem.m27568C(list));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onQueueTitleChanged(CharSequence charSequence) {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27541f(charSequence);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionDestroyed() {
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27540g();
            }
        }

        @Override // android.media.session.MediaController.Callback
        public void onSessionEvent(String str, Bundle bundle) {
            MediaSessionCompat.m27570a(bundle);
            AbstractC0034c abstractC0034c = this.f77a.get();
            if (abstractC0034c != null) {
                if (abstractC0034c.f76c != null && Build.VERSION.SDK_INT < 23) {
                    return;
                }
                abstractC0034c.m27539h(str, bundle);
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
        public void mo27537f() {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(13, null, null);
            }
        }

        /* renamed from: g */
        public void mo27536g(Bundle bundle) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(7, bundle, null);
            }
        }

        /* renamed from: h */
        public void mo27535h(List<MediaSessionCompat.QueueItem> list) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(5, list, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: j */
        public void mo27534j(boolean z) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(11, Boolean.valueOf(z), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: k */
        public void mo27533k(boolean z) {
        }

        /* renamed from: l */
        public void mo27532l(CharSequence charSequence) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(6, charSequence, null);
            }
        }

        /* renamed from: m */
        public void mo27531m() {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(8, null, null);
            }
        }

        /* renamed from: n */
        public void mo27530n(MediaMetadataCompat mediaMetadataCompat) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(3, mediaMetadataCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: o */
        public void mo27529o(int i) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(12, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        public void onRepeatModeChanged(int i) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(9, Integer.valueOf(i), null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: p */
        public void mo27528p(PlaybackStateCompat playbackStateCompat) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(2, playbackStateCompat, null);
            }
        }

        @Override // android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: q */
        public void mo27527q(String str, Bundle bundle) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(1, str, bundle);
            }
        }

        /* renamed from: r */
        public void mo27526r(ParcelableVolumeInfo parcelableVolumeInfo) {
            AbstractC0034c abstractC0034c = this.f78a.get();
            if (abstractC0034c != null) {
                abstractC0034c.m27538i(4, parcelableVolumeInfo != null ? new C0038d(parcelableVolumeInfo.f50a, parcelableVolumeInfo.f51b, parcelableVolumeInfo.f52c, parcelableVolumeInfo.f53d, parcelableVolumeInfo.f54e) : null, null);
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
    public void m27546a(C0038d c0038d) {
    }

    /* renamed from: b */
    public void m27545b(Bundle bundle) {
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        m27538i(8, null, null);
    }

    /* renamed from: c */
    public void m27544c(MediaMetadataCompat mediaMetadataCompat) {
    }

    /* renamed from: d */
    public void m27543d(PlaybackStateCompat playbackStateCompat) {
    }

    /* renamed from: e */
    public void m27542e(List<MediaSessionCompat.QueueItem> list) {
    }

    /* renamed from: f */
    public void m27541f(CharSequence charSequence) {
    }

    /* renamed from: g */
    public void m27540g() {
    }

    /* renamed from: h */
    public void m27539h(String str, Bundle bundle) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public void m27538i(int i, Object obj, Bundle bundle) {
        if (this.f75b == null) {
            return;
        }
        throw null;
    }
}
