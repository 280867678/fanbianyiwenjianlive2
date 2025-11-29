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
    public interface AbstractC0771d {
        /* renamed from: a */
        C0768a mo33156a(String str, int i, Bundle bundle);

        /* renamed from: a */
        void mo33155a(String str, C0770c<List<Parcel>> cVar);
    }

    /* renamed from: a */
    public static Object m33164a(Context context, AbstractC0771d dVar) {
        return new C0769b(context, dVar);
    }

    /* renamed from: a */
    public static void m33163a(Object obj) {
        ((MediaBrowserService) obj).onCreate();
    }

    /* renamed from: a */
    public static IBinder m33162a(Object obj, Intent intent) {
        return ((MediaBrowserService) obj).onBind(intent);
    }

    /* renamed from: a */
    public static void m33161a(Object obj, Object obj2) {
        ((MediaBrowserService) obj).setSessionToken((MediaSession.Token) obj2);
    }

    /* renamed from: a */
    public static void m33160a(Object obj, String str) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str);
    }

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$c */
    /* loaded from: classes.dex */
    static class C0770c<T> {

        /* renamed from: a */
        MediaBrowserService.Result f5897a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0770c(MediaBrowserService.Result result) {
            this.f5897a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m33158a(T t) {
            if (t instanceof List) {
                this.f5897a.sendResult(m33157a((List) t));
            } else if (t instanceof Parcel) {
                Parcel parcel = (Parcel) t;
                parcel.setDataPosition(0);
                this.f5897a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            } else {
                this.f5897a.sendResult(null);
            }
        }

        /* renamed from: a */
        public void m33159a() {
            this.f5897a.detach();
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m33157a(List<Parcel> list) {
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
    static class C0768a {

        /* renamed from: a */
        final String f5894a;

        /* renamed from: b */
        final Bundle f5895b;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0768a(String str, Bundle bundle) {
            this.f5894a = str;
            this.f5895b = bundle;
        }
    }

    /* compiled from: MediaBrowserServiceCompatApi21.java */
    /* renamed from: androidx.media.f$b */
    /* loaded from: classes.dex */
    static class C0769b extends MediaBrowserService {

        /* renamed from: a */
        final AbstractC0771d f5896a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0769b(Context context, AbstractC0771d dVar) {
            attachBaseContext(context);
            this.f5896a = dVar;
        }

        @Override // android.service.media.MediaBrowserService
        public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            C0768a a = this.f5896a.mo33156a(str, i, bundle == null ? null : new Bundle(bundle));
            if (a == null) {
                return null;
            }
            return new MediaBrowserService.BrowserRoot(a.f5894a, a.f5895b);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
            this.f5896a.mo33155a(str, new C0770c<>(result));
        }
    }

    private MediaBrowserServiceCompatApi21() {
    }
}
