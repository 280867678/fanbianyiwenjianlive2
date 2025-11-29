package android.support.p004v4.media.session;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.p004v4.media.MediaMetadataCompat;
import android.support.p004v4.media.session.AbstractC0031b;
import android.support.p004v4.media.session.AbstractC0034c;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.core.app.C0446e;
import androidx.versionedparcelable.C0811a;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 */
/* loaded from: classes.dex */
class C0020x81fc7d3b {

    /* renamed from: a */
    final Object f37a;

    /* renamed from: b */
    private final List<AbstractC0034c> f38b;

    /* renamed from: c */
    private HashMap<AbstractC0034c, BinderC0022a> f39c;

    /* renamed from: d */
    final MediaSessionCompat.Token f40d;

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
    /* loaded from: classes.dex */
    private static class ResultReceiverC0021x580dd801 extends ResultReceiver {

        /* renamed from: a */
        private WeakReference<C0020x81fc7d3b> f41a;

        @Override // android.os.ResultReceiver
        protected void onReceiveResult(int i, Bundle bundle) {
            C0020x81fc7d3b c0020x81fc7d3b = this.f41a.get();
            if (c0020x81fc7d3b == null || bundle == null) {
                return;
            }
            synchronized (c0020x81fc7d3b.f37a) {
                c0020x81fc7d3b.f40d.m26527C(AbstractC0031b.AbstractBinderC0032a.m26514c(C0446e.m24711a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                c0020x81fc7d3b.f40d.m26526D(C0811a.m22936b(bundle, "android.support.v4.media.session.SESSION_TOKEN2"));
                c0020x81fc7d3b.m26536a();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
    /* loaded from: classes.dex */
    public static class BinderC0022a extends AbstractC0034c.BinderC0037c {
        BinderC0022a(AbstractC0034c abstractC0034c) {
            super(abstractC0034c);
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: g */
        public void mo26501g(Bundle bundle) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: h */
        public void mo26500h(List<MediaSessionCompat.QueueItem> list) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: l */
        public void mo26497l(CharSequence charSequence) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: m */
        public void mo26496m() {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: n */
        public void mo26495n(MediaMetadataCompat mediaMetadataCompat) {
            throw new AssertionError();
        }

        @Override // android.support.p004v4.media.session.AbstractC0034c.BinderC0037c, android.support.p004v4.media.session.AbstractC0029a
        /* renamed from: r */
        public void mo26491r(ParcelableVolumeInfo parcelableVolumeInfo) {
            throw new AssertionError();
        }
    }

    /* renamed from: a */
    void m26536a() {
        if (this.f40d.m26525l() == null) {
            return;
        }
        for (AbstractC0034c abstractC0034c : this.f38b) {
            BinderC0022a binderC0022a = new BinderC0022a(abstractC0034c);
            this.f39c.put(abstractC0034c, binderC0022a);
            abstractC0034c.f76c = binderC0022a;
            try {
                this.f40d.m26525l().mo26512a(binderC0022a);
                abstractC0034c.m26503i(13, null, null);
            } catch (RemoteException e) {
                Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
            }
        }
        this.f38b.clear();
    }
}
