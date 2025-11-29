package android.support.p000v4.media.session;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.p000v4.media.MediaMetadataCompat;
import android.support.p000v4.media.session.MediaSessionCompat;
import android.view.KeyEvent;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.app.BundleCompat;
import com.google.android.exoplayer2.util.OooOo;
import com.google.android.exoplayer2.util.Oooo0;
import com.google.android.exoplayer2.util.Oooo000;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaControllerCompat */
/* loaded from: classes7.dex */
public final class MediaControllerCompat {
    public final OooO0O0 OooO00o;
    public final MediaSessionCompat.Token OooO0O0;

    @RequiresApi(21)
    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 */
    /* loaded from: classes7.dex */
    public static class MediaControllerImplApi21 implements OooO0O0 {
        public final Object OooO00o;
        public final Object OooO0O0 = new Object();
        @GuardedBy("mLock")
        public final List<OooO00o> OooO0OO = new ArrayList();
        public HashMap<OooO00o, OooO00o> OooO0Oo = new HashMap<>();
        public final MediaSessionCompat.Token OooO0o0;

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
        /* loaded from: classes7.dex */
        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {
            public WeakReference<MediaControllerImplApi21> OooO0Oo;

            public ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.OooO0Oo = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            public void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.OooO0Oo.get();
                if (mediaControllerImplApi21 != null && bundle != null) {
                    synchronized (mediaControllerImplApi21.OooO0O0) {
                        mediaControllerImplApi21.OooO0o0.OooO0o0(Oooo000.OooO00o.OooOOoo(BundleCompat.getBinder(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                        mediaControllerImplApi21.OooO0o0.OooO0o(bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE"));
                        mediaControllerImplApi21.OooO0O0();
                    }
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o extends OooO00o.OooO0OO {
            public OooO00o(OooO00o oooO00o) {
                super(oooO00o);
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooO00o(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooO0O0(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooO0OO(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooO0Oo() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooOO0O(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO00o.OooO0OO, com.google.android.exoplayer2.util.OooOo
            public void OooOOo(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }
        }

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) throws RemoteException {
            this.OooO0o0 = token;
            Object OooO0OO = Oooo0.OooO0OO(context, token.OooO0Oo());
            this.OooO00o = OooO0OO;
            if (OooO0OO == null) {
                throw new RemoteException();
            } else if (this.OooO0o0.OooO0OO() == null) {
                OooO0OO();
            }
        }

        @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO0O0
        public boolean OooO00o(KeyEvent keyEvent) {
            return Oooo0.OooO0O0(this.OooO00o, keyEvent);
        }

        @GuardedBy("mLock")
        public void OooO0O0() {
            if (this.OooO0o0.OooO0OO() != null) {
                for (OooO00o oooO00o : this.OooO0OO) {
                    OooO00o oooO00o2 = new OooO00o(oooO00o);
                    this.OooO0Oo.put(oooO00o, oooO00o2);
                    oooO00o.OooO0OO = oooO00o2;
                    try {
                        this.OooO0o0.OooO0OO().OooO0o0(oooO00o2);
                        oooO00o.OooO(13, null, null);
                    } catch (RemoteException unused) {
                    }
                }
                this.OooO0OO.clear();
            }
        }

        public final void OooO0OO() {
            OooO0Oo("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        public void OooO0Oo(String str, Bundle bundle, ResultReceiver resultReceiver) {
            Oooo0.OooO0Oo(this.OooO00o, str, bundle, resultReceiver);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO */
    /* loaded from: classes7.dex */
    public static class OooO implements OooO0O0 {
        public Oooo000 OooO00o;

        public OooO(MediaSessionCompat.Token token) {
            this.OooO00o = Oooo000.OooO00o.OooOOoo((IBinder) token.OooO0Oo());
        }

        @Override // android.support.p000v4.media.session.MediaControllerCompat.OooO0O0
        public boolean OooO00o(KeyEvent keyEvent) {
            if (keyEvent != null) {
                try {
                    this.OooO00o.OooO(keyEvent);
                    return false;
                } catch (RemoteException unused) {
                    return false;
                }
            } else {
                throw new IllegalArgumentException("event may not be null.");
            }
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO00o */
    /* loaded from: classes7.dex */
    public static abstract class OooO00o implements IBinder.DeathRecipient {
        public final Object OooO00o;
        public HandlerC2783OooO00o OooO0O0;
        public OooOo OooO0OO;

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO00o$OooO00o  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public class HandlerC2783OooO00o extends Handler {
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO00o$OooO0O0 */
        /* loaded from: classes7.dex */
        public static class OooO0O0 implements Oooo0.OooO00o {
            public final WeakReference<OooO00o> OooO00o;

            public OooO0O0(OooO00o oooO00o) {
                this.OooO00o = new WeakReference<>(oooO00o);
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO00o(Bundle bundle) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO0O0(bundle);
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0O0(List<?> list) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO0o0(MediaSessionCompat.QueueItem.OooO0O0(list));
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0OO(CharSequence charSequence) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO0o(charSequence);
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0Oo() {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO0oO();
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0o(int i, int i2, int i3, int i4, int i5) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO00o(new OooOO0(i, i2, i3, i4, i5));
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0o0(Object obj) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null) {
                    oooO00o.OooO0OO(MediaMetadataCompat.OooO00o(obj));
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0oO(Object obj) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o != null && oooO00o.OooO0OO == null) {
                    oooO00o.OooO0Oo(PlaybackStateCompat.OooO00o(obj));
                }
            }

            @Override // com.google.android.exoplayer2.util.Oooo0.OooO00o
            public void OooO0oo(String str, Bundle bundle) {
                OooO00o oooO00o = this.OooO00o.get();
                if (oooO00o == null) {
                    return;
                }
                if (oooO00o.OooO0OO == null || Build.VERSION.SDK_INT >= 23) {
                    oooO00o.OooO0oo(str, bundle);
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO00o$OooO0OO */
        /* loaded from: classes7.dex */
        public static class OooO0OO extends OooOo.OooO00o {
            public final WeakReference<OooO00o> OooO0Oo;

            public OooO0OO(OooO00o oooO00o) {
                this.OooO0Oo = new WeakReference<>(oooO00o);
            }

            public void OooO00o(Bundle bundle) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(7, bundle, null);
                }
            }

            public void OooO0O0(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(5, list, null);
                }
            }

            public void OooO0OO(CharSequence charSequence) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(6, charSequence, null);
                }
            }

            public void OooO0Oo() throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(8, null, null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooO0o() throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(13, null, null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooO0oo(boolean z) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(11, Boolean.valueOf(z), null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooOO0(boolean z) throws RemoteException {
            }

            public void OooOO0O(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(3, mediaMetadataCompat, null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooOOO0(int i) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(12, Integer.valueOf(i), null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooOOOO(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(2, playbackStateCompat, null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void OooOOOo(String str, Bundle bundle) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(1, str, bundle);
                }
            }

            public void OooOOo(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(4, parcelableVolumeInfo != null ? new OooOO0(parcelableVolumeInfo.OooO0Oo, parcelableVolumeInfo.OooO0o0, parcelableVolumeInfo.OooO0o, parcelableVolumeInfo.OooO0oO, parcelableVolumeInfo.OooO0oo) : null, null);
                }
            }

            @Override // com.google.android.exoplayer2.util.OooOo
            public void onRepeatModeChanged(int i) throws RemoteException {
                OooO00o oooO00o = this.OooO0Oo.get();
                if (oooO00o != null) {
                    oooO00o.OooO(9, Integer.valueOf(i), null);
                }
            }
        }

        public OooO00o() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.OooO00o = Oooo0.OooO00o(new OooO0O0(this));
            } else {
                this.OooO0OO = new OooO0OO(this);
            }
        }

        public void OooO(int i, Object obj, Bundle bundle) {
            HandlerC2783OooO00o oooO00o = this.OooO0O0;
            if (oooO00o != null) {
                Message obtainMessage = oooO00o.obtainMessage(i, obj);
                obtainMessage.setData(bundle);
                obtainMessage.sendToTarget();
            }
        }

        public void OooO00o(OooOO0 oooOO0) {
        }

        public void OooO0O0(Bundle bundle) {
        }

        public void OooO0OO(MediaMetadataCompat mediaMetadataCompat) {
        }

        public void OooO0Oo(PlaybackStateCompat playbackStateCompat) {
        }

        public void OooO0o(CharSequence charSequence) {
        }

        public void OooO0o0(List<MediaSessionCompat.QueueItem> list) {
        }

        public void OooO0oO() {
        }

        public void OooO0oo(String str, Bundle bundle) {
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            OooO(8, null, null);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO0O0 */
    /* loaded from: classes7.dex */
    public interface OooO0O0 {
        boolean OooO00o(KeyEvent keyEvent);
    }

    @RequiresApi(23)
    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO0OO */
    /* loaded from: classes7.dex */
    public static class OooO0OO extends MediaControllerImplApi21 {
        public OooO0OO(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }

    @RequiresApi(24)
    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooO0o */
    /* loaded from: classes7.dex */
    public static class OooO0o extends OooO0OO {
        public OooO0o(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$OooOO0 */
    /* loaded from: classes7.dex */
    public static final class OooOO0 {
        public OooOO0(int i, int i2, int i3, int i4, int i5) {
        }
    }

    public MediaControllerCompat(Context context, @NonNull MediaSessionCompat.Token token) throws RemoteException {
        new HashSet();
        if (token != null) {
            this.OooO0O0 = token;
            int i = Build.VERSION.SDK_INT;
            if (i >= 24) {
                this.OooO00o = new OooO0o(context, token);
            } else if (i >= 23) {
                this.OooO00o = new OooO0OO(context, token);
            } else if (i >= 21) {
                this.OooO00o = new MediaControllerImplApi21(context, token);
            } else {
                this.OooO00o = new OooO(token);
            }
        } else {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
    }

    public boolean OooO00o(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.OooO00o.OooO00o(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }
}
