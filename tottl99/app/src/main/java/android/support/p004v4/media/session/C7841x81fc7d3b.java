package android.support.p004v4.media.session;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.p004v4.media.MediaMetadataCompat;
import android.support.p004v4.media.session.AbstractC0022b;
import android.support.p004v4.media.session.AbstractC0025c;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.core.app.C0435e;
import androidx.versionedparcelable.C0794a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 */
/* loaded from: classes.dex */
class C7841x81fc7d3b {

    /* renamed from: a */
    final Object f37a;

    /* renamed from: b */
    private final List<AbstractC0025c> f38b;

    /* renamed from: c */
    private HashMap<AbstractC0025c, BinderC0013a> f39c;

    /* renamed from: d */
    final MediaSessionCompat.Token f40d;

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
    /* loaded from: classes.dex */
    private static class ResultReceiverC7842x580dd801 extends ResultReceiver {

        /* renamed from: a */
        private WeakReference<C7841x81fc7d3b> f41a;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            C7841x81fc7d3b c7841x81fc7d3b = this.f41a.get();
            if (c7841x81fc7d3b == null || bundle == null) {
                return;
            }
            synchronized (c7841x81fc7d3b.f37a) {
                c7841x81fc7d3b.f40d.mo71C(AbstractC0022b.AbstractBinderC0023a.m70c(C0435e.m2400a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                c7841x81fc7d3b.f40d.mo72D(C0794a.m4589b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                c7841x81fc7d3b.mo50a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
    /* loaded from: classes.dex */
    public static class BinderC0013a extends AbstractC0025c.BinderC0028c {
        BinderC0013a(AbstractC0025c abstractC0025c) {
            super(abstractC0025c);
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: g */
        public void mo52g(Bundle bundle) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: h */
        public void mo53h(List<MediaSessionCompat.QueueItem> list) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: l */
        public void mo54l(CharSequence charSequence) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: m */
        public void mo55m() {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: n */
        public void mo56n(MediaMetadataCompat mediaMetadataCompat) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0025c.BinderC0028c, android.support.p004v4.media.session.AbstractC0020a
        /* renamed from: r */
        public void mo57r(ParcelableVolumeInfo parcelableVolumeInfo) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    void mo50a() {
        if (this.f40d.mo76l() == null) {
            return;
        }
        for (AbstractC0025c abstractC0025c : this.f38b) {
            BinderC0013a binderC0013a = new BinderC0013a(abstractC0025c);
            this.f39c.put(abstractC0025c, binderC0013a);
            abstractC0025c.f76c = binderC0013a;
            try {
                this.f40d.mo76l().mo111a(binderC0013a);
                abstractC0025c.mo122i(13, null, null);
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        this.f38b.clear();
    }
}
