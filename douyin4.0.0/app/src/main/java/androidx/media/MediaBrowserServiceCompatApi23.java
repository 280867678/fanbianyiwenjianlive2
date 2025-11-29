package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import androidx.annotation.RequiresApi;
import androidx.media.MediaBrowserServiceCompatApi21;

@RequiresApi(23)
/* renamed from: androidx.media.g */
/* loaded from: classes.dex */
class MediaBrowserServiceCompatApi23 {

    /* compiled from: MediaBrowserServiceCompatApi23.java */
    /* renamed from: androidx.media.g$b */
    /* loaded from: classes.dex */
    public interface AbstractC0899b extends MediaBrowserServiceCompatApi21.AbstractC0897d {
        /* renamed from: b */
        void mo36851b(String str, MediaBrowserServiceCompatApi21.C0896c<Parcel> cVar);
    }

    /* renamed from: a */
    public static Object m36852a(Context context, AbstractC0899b bVar) {
        return new C0898a(context, bVar);
    }

    /* compiled from: MediaBrowserServiceCompatApi23.java */
    /* renamed from: androidx.media.g$a */
    /* loaded from: classes.dex */
    static class C0898a extends MediaBrowserServiceCompatApi21.C0895b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C0898a(Context context, AbstractC0899b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((AbstractC0899b) this.f7339a).mo36851b(str, new MediaBrowserServiceCompatApi21.C0896c<>(result));
        }
    }

    private MediaBrowserServiceCompatApi23() {
    }
}
