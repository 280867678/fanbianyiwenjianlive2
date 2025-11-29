package android.support.p025v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import java.util.List;

/* renamed from: android.support.v4.media.d */
/* loaded from: classes.dex */
class MediaBrowserCompatApi21 {

    /* compiled from: MediaBrowserCompatApi21.java */
    /* renamed from: android.support.v4.media.d$a */
    /* loaded from: classes.dex */
    interface AbstractC0419a {
        /* renamed from: a */
        void mo24008a();

        /* renamed from: b */
        void mo24007b();

        /* renamed from: c */
        void mo24006c();
    }

    /* compiled from: MediaBrowserCompatApi21.java */
    /* renamed from: android.support.v4.media.d$d */
    /* loaded from: classes.dex */
    interface AbstractC0422d {
        /* renamed from: a */
        void mo24003a(String str);

        /* renamed from: a */
        void mo24002a(String str, List<?> list);
    }

    /* renamed from: a */
    public static Object m24014a(AbstractC0419a aVar) {
        return new C0420b(aVar);
    }

    /* renamed from: a */
    public static Object m24015a(Context context, ComponentName componentName, Object obj, Bundle bundle) {
        return new MediaBrowser(context, componentName, (MediaBrowser.ConnectionCallback) obj, bundle);
    }

    /* renamed from: a */
    public static void m24012a(Object obj) {
        ((MediaBrowser) obj).connect();
    }

    /* renamed from: b */
    public static void m24011b(Object obj) {
        ((MediaBrowser) obj).disconnect();
    }

    /* renamed from: c */
    public static Bundle m24010c(Object obj) {
        return ((MediaBrowser) obj).getExtras();
    }

    /* renamed from: d */
    public static Object m24009d(Object obj) {
        return ((MediaBrowser) obj).getSessionToken();
    }

    /* renamed from: a */
    public static Object m24013a(AbstractC0422d dVar) {
        return new C0423e(dVar);
    }

    /* compiled from: MediaBrowserCompatApi21.java */
    /* renamed from: android.support.v4.media.d$b */
    /* loaded from: classes.dex */
    static class C0420b<T extends AbstractC0419a> extends MediaBrowser.ConnectionCallback {

        /* renamed from: a */
        protected final T f2324a;

        public C0420b(T t) {
            this.f2324a = t;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnected() {
            this.f2324a.mo24008a();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionSuspended() {
            this.f2324a.mo24007b();
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public void onConnectionFailed() {
            this.f2324a.mo24006c();
        }
    }

    /* compiled from: MediaBrowserCompatApi21.java */
    /* renamed from: android.support.v4.media.d$e */
    /* loaded from: classes.dex */
    static class C0423e<T extends AbstractC0422d> extends MediaBrowser.SubscriptionCallback {

        /* renamed from: a */
        protected final T f2325a;

        public C0423e(T t) {
            this.f2325a = t;
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onChildrenLoaded(String str, List<MediaBrowser.MediaItem> list) {
            this.f2325a.mo24002a(str, list);
        }

        @Override // android.media.browse.MediaBrowser.SubscriptionCallback
        public void onError(String str) {
            this.f2325a.mo24003a(str);
        }
    }

    /* compiled from: MediaBrowserCompatApi21.java */
    /* renamed from: android.support.v4.media.d$c */
    /* loaded from: classes.dex */
    static class C0421c {
        /* renamed from: a */
        public static int m24005a(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getFlags();
        }

        /* renamed from: b */
        public static Object m24004b(Object obj) {
            return ((MediaBrowser.MediaItem) obj).getDescription();
        }
    }
}
