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
    static Field f7341a = null;

    /* renamed from: b */
    private static final String f7342b = "MBSCompatApi26";

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* renamed from: androidx.media.h$c */
    /* loaded from: classes.dex */
    public interface AbstractC0902c extends MediaBrowserServiceCompatApi23.AbstractC0899b {
        /* renamed from: a */
        void mo36844a(String str, C0901b bVar, Bundle bundle);
    }

    static {
        try {
            f7341a = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f7341a.setAccessible(true);
        } catch (NoSuchFieldException e) {
            Log.w(f7342b, e);
        }
    }

    /* renamed from: a */
    public static Object m36850a(Context context, AbstractC0902c cVar) {
        return new C0900a(context, cVar);
    }

    /* renamed from: a */
    public static void m36848a(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }

    /* renamed from: a */
    public static Bundle m36849a(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* renamed from: androidx.media.h$b */
    /* loaded from: classes.dex */
    static class C0901b {

        /* renamed from: a */
        MediaBrowserService.Result f7343a;

        C0901b(MediaBrowserService.Result result) {
            this.f7343a = result;
        }

        /* renamed from: a */
        public void m36845a(List<Parcel> list, int i) {
            try {
                MediaBrowserServiceCompatApi26.f7341a.setInt(this.f7343a, i);
            } catch (IllegalAccessException e) {
                Log.w(MediaBrowserServiceCompatApi26.f7342b, e);
            }
            this.f7343a.sendResult(m36846a(list));
        }

        /* renamed from: a */
        public void m36847a() {
            this.f7343a.detach();
        }

        /* renamed from: a */
        List<MediaBrowser.MediaItem> m36846a(List<Parcel> list) {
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
    static class C0900a extends MediaBrowserServiceCompatApi23.C0898a {
        C0900a(Context context, AbstractC0902c cVar) {
            super(context, cVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((AbstractC0902c) this.f7339a).mo36844a(str, new C0901b(result), bundle);
        }
    }

    private MediaBrowserServiceCompatApi26() {
    }
}
