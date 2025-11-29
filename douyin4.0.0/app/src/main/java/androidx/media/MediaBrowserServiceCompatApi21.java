package androidx.media;

import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.p002v4.media.session.MediaSessionCompat;
import androidx.annotation.RequiresApi;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(21)
/* renamed from: androidx.media.f */
/* loaded from: classes.dex */
class MediaBrowserServiceCompatApi21 {

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$d */
    /* loaded from: classes.dex */
    public interface AbstractC0897d {
        /* renamed from: a */
        C0894a mo36854a(String str, int i, Bundle bundle);

        /* renamed from: a */
        void mo36853a(String str, C0896c<List<Parcel>> cVar);
    }

    /* renamed from: a */
    public static Object m36862a(Context context, AbstractC0897d dVar) {
        return new C0895b(context, dVar);
    }

    /* renamed from: a */
    public static void m36861a(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    /* renamed from: a */
    public static IBinder m36860a(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    /* renamed from: a */
    public static void m36859a(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }

    /* renamed from: a */
    public static void m36858a(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$c */
    /* loaded from: classes.dex */
    static class C0896c<T> {

        /* renamed from: a */
        MediaBrowserService.Result f7340a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0896c(MediaBrowserService.Result result) {
            this.f7340a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m36856a(T t) {
            if (t instanceof List) {
                this.f7340a.sendResult(m36855a((List) t));
            } else if (t instanceof Parcel) {
                Parcel parcel = (Parcel) t;
                parcel.setDataPosition(0);
                this.f7340a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            } else {
                this.f7340a.sendResult(null);
            }
        }

        /* renamed from: a */
        public void m36857a() {
            this.f7340a.detach();
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m36855a(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }
    }

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$a */
    /* loaded from: classes.dex */
    static class C0894a {

        /* renamed from: a */
        final String f7337a;

        /* renamed from: b */
        final Bundle f7338b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0894a(String str, Bundle bundle) {
            this.f7337a = str;
            this.f7338b = bundle;
        }
    }

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$b */
    /* loaded from: classes.dex */
    static class C0895b extends MediaBrowserService {

        /* renamed from: a */
        final AbstractC0897d f7339a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0895b(Context context, AbstractC0897d dVar) {
            attachBaseContext(context);
            this.f7339a = dVar;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            C0894a a = this.f7339a.mo36854a(str, i, bundle == null ? null : new Bundle(bundle));
            if (a == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(a.f7337a, a.f7338b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f7339a.mo36853a(str, new C0896c<>(result));
        }
    }

    private MediaBrowserServiceCompatApi21() {
    }
}
