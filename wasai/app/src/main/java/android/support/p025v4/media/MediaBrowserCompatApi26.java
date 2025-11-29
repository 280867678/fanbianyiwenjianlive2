package android.support.p025v4.media;

import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.support.p025v4.media.MediaBrowserCompatApi21;
import android.support.p025v4.media.session.MediaSessionCompat;
import java.util.List;

/* renamed from: android.support.v4.media.e */
/* loaded from: classes.dex */
class MediaBrowserCompatApi26 {

    /* compiled from: MediaBrowserCompatApi26.java */
    /* renamed from: android.support.v4.media.e$a */
    /* loaded from: classes.dex */
    interface AbstractC0424a extends MediaBrowserCompatApi21.AbstractC0422d {
        /* renamed from: a */
        void mo24000a(String str, Bundle bundle);

        /* renamed from: a */
        void mo23999a(String str, List<?> list, Bundle bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static Object m24001a(AbstractC0424a aVar) {
        return new C0425b(aVar);
    }

    /* compiled from: MediaBrowserCompatApi26.java */
    /* renamed from: android.support.v4.media.e$b */
    /* loaded from: classes.dex */
    static class C0425b<T extends AbstractC0424a> extends MediaBrowserCompatApi21.C0423e<T> {
        C0425b(T t) {
            super(t);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list, Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            ((AbstractC0424a) this.f2325a).mo23999a(str, list, bundle);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str, Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            ((AbstractC0424a) this.f2325a).mo24000a(str, bundle);
        }
    }
}
