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
    public interface AbstractC0773b extends MediaBrowserServiceCompatApi21.AbstractC0771d {
        /* renamed from: b */
        void mo33153b(String str, MediaBrowserServiceCompatApi21.C0770c<Parcel> cVar);
    }

    /* renamed from: a */
    public static Object m33154a(Context context, AbstractC0773b bVar) {
        return new C0772a(context, bVar);
    }

    /* compiled from: MediaBrowserServiceCompatApi23.java */
    /* renamed from: androidx.media.g$a */
    /* loaded from: classes.dex */
    static class C0772a extends MediaBrowserServiceCompatApi21.C0769b {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C0772a(Context context, AbstractC0773b bVar) {
            super(context, bVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
            ((AbstractC0773b) this.f5896a).mo33153b(str, new MediaBrowserServiceCompatApi21.C0770c<>(result));
        }
    }

    private MediaBrowserServiceCompatApi23() {
    }
}
