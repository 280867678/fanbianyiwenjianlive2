package androidx.media;

import android.content.Context;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.os.Parcel;
import android.service.media.MediaBrowserService;
import android.support.v4.media.session.MediaSessionCompat;
import android.util.Log;
import androidx.annotation.RequiresApi;
import androidx.media.g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

/* compiled from: MediaBrowserServiceCompatApi26.java */
@RequiresApi(26)
/* loaded from: classes.dex */
class h {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1491a = "MBSCompatApi26";

    /* renamed from: b  reason: collision with root package name */
    static Field f1492b;

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* loaded from: classes.dex */
    static class a extends g.a {
        a(Context context, c cVar) {
            super(context, cVar);
        }

        @Override // android.service.media.MediaBrowserService
        public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
            MediaSessionCompat.ensureClassLoader(bundle);
            ((c) this.o0).a(str, new b(result), bundle);
        }
    }

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* loaded from: classes.dex */
    public interface c extends g.b {
        void a(String str, b bVar, Bundle bundle);
    }

    static {
        try {
            f1492b = MediaBrowserService.Result.class.getDeclaredField("mFlags");
            f1492b.setAccessible(true);
        } catch (NoSuchFieldException e) {
            Log.w(f1491a, e);
        }
    }

    private h() {
    }

    public static Object a(Context context, c cVar) {
        return new a(context, cVar);
    }

    public static void a(Object obj, String str, Bundle bundle) {
        ((MediaBrowserService) obj).notifyChildrenChanged(str, bundle);
    }

    /* compiled from: MediaBrowserServiceCompatApi26.java */
    /* loaded from: classes.dex */
    static class b {

        /* renamed from: a  reason: collision with root package name */
        MediaBrowserService.Result f1493a;

        b(MediaBrowserService.Result result) {
            this.f1493a = result;
        }

        public void a(List<Parcel> list, int i) {
            try {
                h.f1492b.setInt(this.f1493a, i);
            } catch (IllegalAccessException e) {
                Log.w(h.f1491a, e);
            }
            this.f1493a.sendResult(a(list));
        }

        public void a() {
            this.f1493a.detach();
        }

        List<MediaBrowser.MediaItem> a(List<Parcel> list) {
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

    public static Bundle a(Object obj) {
        return ((MediaBrowserService) obj).getBrowserRootHints();
    }
}
