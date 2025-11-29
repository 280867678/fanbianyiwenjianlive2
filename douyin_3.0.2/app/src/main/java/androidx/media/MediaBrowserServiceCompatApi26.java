package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.p002v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.media.MediaBrowserServiceCompatApi23;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

@RequiresApi(26)
/* renamed from: androidx.media.h */
/* loaded from: classes.dex */
class MediaBrowserServiceCompatApi26 {

    /* renamed from: a */
    static Field f5898a = null;

    /* renamed from: b */
    private static final String f5899b = "MBSCompatApi26";

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* renamed from: androidx.media.h$c */
    /* loaded from: classes.dex */
    public interface AbstractC0776c extends MediaBrowserServiceCompatApi23.AbstractC0773b {
        /* renamed from: a */
        void mo33146a(String str, C0775b bVar, Bundle bundle);
    }

    static {
        try {
            f5898a = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f5898a.setAccessible(true);
        } catch (NoSuchFieldException e) {
            Log.w(f5899b, e);
        }
    }

    /* renamed from: a */
    public static Object m33152a(Context context, AbstractC0776c cVar) {
        return new C0774a(context, cVar);
    }

    /* renamed from: a */
    public static void m33150a(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }

    /* renamed from: a */
    public static Bundle m33151a(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* renamed from: androidx.media.h$b */
    /* loaded from: classes.dex */
    static class C0775b {

        /* renamed from: a */
        MediaBrowserService.Result f5900a;

        C0775b(MediaBrowserService.Result result) {
            this.f5900a = result;
        }

        /* renamed from: a */
        public void m33147a(List<Parcel> list, int i) {
            try {
                MediaBrowserServiceCompatApi26.f5898a.setInt(this.f5900a, i);
            } catch (IllegalAccessException e) {
                Log.w(MediaBrowserServiceCompatApi26.f5899b, e);
            }
            this.f5900a.sendResult(m33148a(list));
        }

        /* renamed from: a */
        public void m33149a() {
            this.f5900a.detach();
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m33148a(List<Parcel> list) {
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

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* renamed from: androidx.media.h$a */
    /* loaded from: classes.dex */
    static class C0774a extends MediaBrowserServiceCompatApi23.C0772a {
        C0774a(Context context, AbstractC0776c cVar) {
            super(context, cVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((AbstractC0776c) this.f5896a).mo33146a(str, new C0775b(result), bundle);
        }
    }

    private MediaBrowserServiceCompatApi26() {
    }
}
