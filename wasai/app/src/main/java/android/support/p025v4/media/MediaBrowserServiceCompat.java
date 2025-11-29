package android.support.p025v4.media;

import android.app.Service;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.p025v4.app.BundleCompat;
import android.support.p025v4.media.MediaBrowserCompat;
import android.support.p025v4.media.MediaSessionManager;
import android.support.p025v4.media.session.MediaSessionCompat;
import android.support.p025v4.p029c.ResultReceiver;
import android.support.p025v4.p033f.ArrayMap;
import android.support.p025v4.p033f.Pair;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: android.support.v4.media.MediaBrowserServiceCompat */
/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: a */
    static final boolean f2217a = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: c */
    C0399b f2219c;

    /* renamed from: e */
    MediaSessionCompat.Token f2221e;

    /* renamed from: b */
    final ArrayMap<IBinder, C0399b> f2218b = new ArrayMap<>();

    /* renamed from: d */
    final HandlerC0414g f2220d = new HandlerC0414g();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$e */
    /* loaded from: classes.dex */
    public interface AbstractC0412e {
        /* renamed from: a */
        IBinder mo24044a();

        /* renamed from: a */
        void mo24042a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        /* renamed from: a */
        void mo24041a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        /* renamed from: b */
        void mo24040b() throws RemoteException;
    }

    /* renamed from: a */
    public abstract C0398a m24080a(String str, int i, Bundle bundle);

    /* renamed from: a */
    public void m24082a(String str) {
    }

    /* renamed from: a */
    public void m24079a(String str, Bundle bundle) {
    }

    /* renamed from: a */
    public abstract void m24072a(String str, C0401c<List<MediaBrowserCompat.MediaItem>> cVar);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$g */
    /* loaded from: classes.dex */
    public final class HandlerC0414g extends Handler {

        /* renamed from: b */
        private final C0402d f2292b;

        HandlerC0414g() {
            this.f2292b = new C0402d();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.m23951a(bundle);
                    this.f2292b.m24051a(data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle, new C0413f(message.replyTo));
                    return;
                case 2:
                    this.f2292b.m24053a(new C0413f(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.m23951a(bundle2);
                    this.f2292b.m24049a(data.getString("data_media_item_id"), BundleCompat.m24800a(data, "data_callback_token"), bundle2, new C0413f(message.replyTo));
                    return;
                case 4:
                    this.f2292b.m24048a(data.getString("data_media_item_id"), BundleCompat.m24800a(data, "data_callback_token"), new C0413f(message.replyTo));
                    return;
                case 5:
                    this.f2292b.m24047a(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new C0413f(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.m23951a(bundle3);
                    this.f2292b.m24052a(new C0413f(message.replyTo), data.getString("data_package_name"), data.getInt("data_calling_pid"), data.getInt("data_calling_uid"), bundle3);
                    return;
                case 7:
                    this.f2292b.m24046b(new C0413f(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.m23951a(bundle4);
                    this.f2292b.m24050a(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new C0413f(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.m23951a(bundle5);
                    this.f2292b.m24045b(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new C0413f(message.replyTo));
                    return;
                default:
                    Log.w("MBServiceCompat", "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt("data_calling_uid", Binder.getCallingUid());
            data.putInt("data_calling_pid", Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }

        /* renamed from: a */
        public void m24039a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$b */
    /* loaded from: classes.dex */
    public class C0399b implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f2235a;

        /* renamed from: b */
        public final int f2236b;

        /* renamed from: c */
        public final int f2237c;

        /* renamed from: d */
        public final MediaSessionManager.C0428a f2238d;

        /* renamed from: e */
        public final Bundle f2239e;

        /* renamed from: f */
        public final AbstractC0412e f2240f;

        /* renamed from: g */
        public final HashMap<String, List<Pair<IBinder, Bundle>>> f2241g = new HashMap<>();

        /* renamed from: h */
        public C0398a f2242h;

        C0399b(String str, int i, int i2, Bundle bundle, AbstractC0412e eVar) {
            this.f2235a = str;
            this.f2236b = i;
            this.f2237c = i2;
            this.f2238d = new MediaSessionManager.C0428a(str, i, i2);
            this.f2239e = bundle;
            this.f2240f = eVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f2220d.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.b.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaBrowserServiceCompat.this.f2218b.remove(C0399b.this.f2240f.mo24044a());
                }
            });
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$c */
    /* loaded from: classes.dex */
    public static class C0401c<T> {

        /* renamed from: a */
        private final Object f2245a;

        /* renamed from: b */
        private boolean f2246b;

        /* renamed from: c */
        private boolean f2247c;

        /* renamed from: d */
        private boolean f2248d;

        /* renamed from: e */
        private int f2249e;

        /* renamed from: a */
        void mo24058a(T t) {
        }

        C0401c(Object obj) {
            this.f2245a = obj;
        }

        /* renamed from: b */
        public void m24055b(T t) {
            if (this.f2247c || this.f2248d) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f2245a);
            }
            this.f2247c = true;
            mo24058a((C0401c<T>) t);
        }

        /* renamed from: c */
        public void m24054c(Bundle bundle) {
            if (this.f2247c || this.f2248d) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f2245a);
            }
            this.f2248d = true;
            mo24056b(bundle);
        }

        /* renamed from: a */
        boolean m24060a() {
            return this.f2246b || this.f2247c || this.f2248d;
        }

        /* renamed from: a */
        void m24059a(int i) {
            this.f2249e = i;
        }

        /* renamed from: b */
        int m24057b() {
            return this.f2249e;
        }

        /* renamed from: b */
        void mo24056b(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f2245a);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$d */
    /* loaded from: classes.dex */
    private class C0402d {
        C0402d() {
        }

        /* renamed from: a */
        public void m24051a(final String str, final int i, final int i2, final Bundle bundle, final AbstractC0412e eVar) {
            if (MediaBrowserServiceCompat.this.m24081a(str, i2)) {
                MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IBinder a = eVar.mo24044a();
                        MediaBrowserServiceCompat.this.f2218b.remove(a);
                        C0399b bVar = new C0399b(str, i, i2, bundle, eVar);
                        MediaBrowserServiceCompat.this.f2219c = bVar;
                        bVar.f2242h = MediaBrowserServiceCompat.this.m24080a(str, i2, bundle);
                        MediaBrowserServiceCompat.this.f2219c = null;
                        if (bVar.f2242h == null) {
                            Log.i("MBServiceCompat", "No root for client " + str + " from service " + getClass().getName());
                            try {
                                eVar.mo24040b();
                            } catch (RemoteException unused) {
                                Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                            }
                        } else {
                            try {
                                MediaBrowserServiceCompat.this.f2218b.put(a, bVar);
                                a.linkToDeath(bVar, 0);
                                if (MediaBrowserServiceCompat.this.f2221e != null) {
                                    eVar.mo24042a(bVar.f2242h.m24062a(), MediaBrowserServiceCompat.this.f2221e, bVar.f2242h.m24061b());
                                }
                            } catch (RemoteException unused2) {
                                Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
                                MediaBrowserServiceCompat.this.f2218b.remove(a);
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i2 + " package=" + str);
        }

        /* renamed from: a */
        public void m24053a(final AbstractC0412e eVar) {
            MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.2
                @Override // java.lang.Runnable
                public void run() {
                    C0399b remove = MediaBrowserServiceCompat.this.f2218b.remove(eVar.mo24044a());
                    if (remove != null) {
                        remove.f2240f.mo24044a().unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m24049a(final String str, final IBinder iBinder, final Bundle bundle, final AbstractC0412e eVar) {
            MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.3
                @Override // java.lang.Runnable
                public void run() {
                    C0399b bVar = MediaBrowserServiceCompat.this.f2218b.get(eVar.mo24044a());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.m24074a(str, bVar, iBinder, bundle);
                }
            });
        }

        /* renamed from: a */
        public void m24048a(final String str, final IBinder iBinder, final AbstractC0412e eVar) {
            MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.4
                @Override // java.lang.Runnable
                public void run() {
                    C0399b bVar = MediaBrowserServiceCompat.this.f2218b.get(eVar.mo24044a());
                    if (bVar == null) {
                        Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                    } else if (!MediaBrowserServiceCompat.this.m24075a(str, bVar, iBinder)) {
                        Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    }
                }
            });
        }

        /* renamed from: a */
        public void m24047a(final String str, final ResultReceiver gVar, final AbstractC0412e eVar) {
            if (!TextUtils.isEmpty(str) && gVar != null) {
                MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C0399b bVar = MediaBrowserServiceCompat.this.f2218b.get(eVar.mo24044a());
                        if (bVar == null) {
                            Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m24073a(str, bVar, gVar);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m24052a(final AbstractC0412e eVar, final String str, final int i, final int i2, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.6
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = eVar.mo24044a();
                    MediaBrowserServiceCompat.this.f2218b.remove(a);
                    C0399b bVar = new C0399b(str, i, i2, bundle, eVar);
                    MediaBrowserServiceCompat.this.f2218b.put(a, bVar);
                    try {
                        a.linkToDeath(bVar, 0);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                    }
                }
            });
        }

        /* renamed from: b */
        public void m24046b(final AbstractC0412e eVar) {
            MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = eVar.mo24044a();
                    C0399b remove = MediaBrowserServiceCompat.this.f2218b.remove(a);
                    if (remove != null) {
                        a.unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m24050a(final String str, final Bundle bundle, final ResultReceiver gVar, final AbstractC0412e eVar) {
            if (!TextUtils.isEmpty(str) && gVar != null) {
                MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C0399b bVar = MediaBrowserServiceCompat.this.f2218b.get(eVar.mo24044a());
                        if (bVar == null) {
                            Log.w("MBServiceCompat", "search for callback that isn't registered query=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m24078a(str, bundle, bVar, gVar);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m24045b(final String str, final Bundle bundle, final ResultReceiver gVar, final AbstractC0412e eVar) {
            if (!TextUtils.isEmpty(str) && gVar != null) {
                MediaBrowserServiceCompat.this.f2220d.m24039a(new Runnable() { // from class: android.support.v4.media.MediaBrowserServiceCompat.d.9
                    @Override // java.lang.Runnable
                    public void run() {
                        C0399b bVar = MediaBrowserServiceCompat.this.f2218b.get(eVar.mo24044a());
                        if (bVar == null) {
                            Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m24069b(str, bundle, bVar, gVar);
                    }
                });
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$f */
    /* loaded from: classes.dex */
    private static class C0413f implements AbstractC0412e {

        /* renamed from: a */
        final Messenger f2290a;

        C0413f(Messenger messenger) {
            this.f2290a = messenger;
        }

        @Override // android.support.p025v4.media.MediaBrowserServiceCompat.AbstractC0412e
        /* renamed from: a */
        public IBinder mo24044a() {
            return this.f2290a.getBinder();
        }

        @Override // android.support.p025v4.media.MediaBrowserServiceCompat.AbstractC0412e
        /* renamed from: a */
        public void mo24042a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            m24043a(1, bundle2);
        }

        @Override // android.support.p025v4.media.MediaBrowserServiceCompat.AbstractC0412e
        /* renamed from: b */
        public void mo24040b() throws RemoteException {
            m24043a(2, null);
        }

        @Override // android.support.p025v4.media.MediaBrowserServiceCompat.AbstractC0412e
        /* renamed from: a */
        public void mo24041a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m24043a(3, bundle3);
        }

        /* renamed from: a */
        private void m24043a(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f2290a.send(obtain);
        }
    }

    /* renamed from: a */
    public void m24071a(String str, C0401c<List<MediaBrowserCompat.MediaItem>> cVar, Bundle bundle) {
        cVar.m24059a(1);
        m24072a(str, cVar);
    }

    /* renamed from: b */
    public void m24067b(String str, C0401c<MediaBrowserCompat.MediaItem> cVar) {
        cVar.m24059a(2);
        cVar.m24055b((C0401c<MediaBrowserCompat.MediaItem>) null);
    }

    /* renamed from: a */
    public void m24077a(String str, Bundle bundle, C0401c<List<MediaBrowserCompat.MediaItem>> cVar) {
        cVar.m24059a(4);
        cVar.m24055b((C0401c<List<MediaBrowserCompat.MediaItem>>) null);
    }

    /* renamed from: b */
    public void m24068b(String str, Bundle bundle, C0401c<Bundle> cVar) {
        cVar.m24054c(null);
    }

    /* renamed from: a */
    boolean m24081a(String str, int i) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    void m24074a(String str, C0399b bVar, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> list = bVar.f2241g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> jVar : list) {
            if (iBinder == jVar.f2078a && MediaBrowserCompatUtils.m23998a(bundle, jVar.f2079b)) {
                return;
            }
        }
        list.add(new Pair<>(iBinder, bundle));
        bVar.f2241g.put(str, list);
        m24076a(str, bVar, bundle, (Bundle) null);
        this.f2219c = bVar;
        m24079a(str, bundle);
        this.f2219c = null;
    }

    /* renamed from: a */
    boolean m24075a(String str, C0399b bVar, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (bVar.f2241g.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<Pair<IBinder, Bundle>> list = bVar.f2241g.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (iBinder == it2.next().f2078a) {
                        it2.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    bVar.f2241g.remove(str);
                }
            }
            return z2;
        } finally {
            this.f2219c = bVar;
            m24082a(str);
            this.f2219c = null;
        }
    }

    /* renamed from: a */
    void m24076a(final String str, final C0399b bVar, final Bundle bundle, final Bundle bundle2) {
        C0401c<List<MediaBrowserCompat.MediaItem>> cVar = new C0401c<List<MediaBrowserCompat.MediaItem>>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo24058a(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.f2218b.get(bVar.f2240f.mo24044a()) == bVar) {
                    if ((m24057b() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m24070a(list, bundle);
                    }
                    try {
                        bVar.f2240f.mo24041a(str, list, bundle, bundle2);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str + " package=" + bVar.f2235a);
                    }
                } else if (MediaBrowserServiceCompat.f2217a) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + bVar.f2235a + " id=" + str);
                }
            }
        };
        this.f2219c = bVar;
        if (bundle == null) {
            m24072a(str, cVar);
        } else {
            m24071a(str, cVar, bundle);
        }
        this.f2219c = null;
        if (!cVar.m24060a()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + bVar.f2235a + " id=" + str);
        }
    }

    /* renamed from: a */
    List<MediaBrowserCompat.MediaItem> m24070a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt("android.media.browse.extra.PAGE", -1);
        int i2 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
        if (i == -1 && i2 == -1) {
            return list;
        }
        int i3 = i2 * i;
        int i4 = i3 + i2;
        if (i < 0 || i2 < 1 || i3 >= list.size()) {
            return Collections.emptyList();
        }
        if (i4 > list.size()) {
            i4 = list.size();
        }
        return list.subList(i3, i4);
    }

    /* renamed from: a */
    void m24073a(String str, C0399b bVar, final ResultReceiver gVar) {
        C0401c<MediaBrowserCompat.MediaItem> cVar = new C0401c<MediaBrowserCompat.MediaItem>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo24058a(MediaBrowserCompat.MediaItem mediaItem) {
                if ((m24057b() & 2) != 0) {
                    gVar.m24476b(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem);
                gVar.m24476b(0, bundle);
            }
        };
        this.f2219c = bVar;
        m24067b(str, cVar);
        this.f2219c = null;
        if (!cVar.m24060a()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    /* renamed from: a */
    void m24078a(String str, Bundle bundle, C0399b bVar, final ResultReceiver gVar) {
        C0401c<List<MediaBrowserCompat.MediaItem>> cVar = new C0401c<List<MediaBrowserCompat.MediaItem>>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo24058a(List<MediaBrowserCompat.MediaItem> list) {
                if ((m24057b() & 4) != 0 || list == null) {
                    gVar.m24476b(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                gVar.m24476b(0, bundle2);
            }
        };
        this.f2219c = bVar;
        m24077a(str, bundle, cVar);
        this.f2219c = null;
        if (!cVar.m24060a()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* renamed from: b */
    void m24069b(String str, Bundle bundle, C0399b bVar, final ResultReceiver gVar) {
        C0401c<Bundle> cVar = new C0401c<Bundle>(str) { // from class: android.support.v4.media.MediaBrowserServiceCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo24058a(Bundle bundle2) {
                gVar.m24476b(0, bundle2);
            }

            @Override // android.support.p025v4.media.MediaBrowserServiceCompat.C0401c
            /* renamed from: b */
            void mo24056b(Bundle bundle2) {
                gVar.m24476b(-1, bundle2);
            }
        };
        this.f2219c = bVar;
        m24068b(str, bundle, cVar);
        this.f2219c = null;
        if (!cVar.m24060a()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserServiceCompat$a */
    /* loaded from: classes.dex */
    public static final class C0398a {

        /* renamed from: a */
        private final String f2233a;

        /* renamed from: b */
        private final Bundle f2234b;

        /* renamed from: a */
        public String m24062a() {
            return this.f2233a;
        }

        /* renamed from: b */
        public Bundle m24061b() {
            return this.f2234b;
        }
    }
}
