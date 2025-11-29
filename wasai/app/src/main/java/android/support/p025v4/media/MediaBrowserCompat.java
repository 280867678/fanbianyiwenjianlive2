package android.support.p025v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.p025v4.app.BundleCompat;
import android.support.p025v4.media.MediaBrowserCompatApi21;
import android.support.p025v4.media.MediaBrowserCompatApi26;
import android.support.p025v4.media.session.IMediaSession;
import android.support.p025v4.media.session.MediaSessionCompat;
import android.support.p025v4.p029c.ResultReceiver;
import android.support.p025v4.p033f.ArrayMap;
import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: android.support.v4.media.MediaBrowserCompat */
/* loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* renamed from: a */
    static final boolean f2159a = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: b */
    private final AbstractC0377e f2160b;

    /* renamed from: android.support.v4.media.MediaBrowserCompat$c */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0375c {
        /* renamed from: a */
        public void m24119a(String str, Bundle bundle, Bundle bundle2) {
        }

        /* renamed from: b */
        public void m24118b(String str, Bundle bundle, Bundle bundle2) {
        }

        /* renamed from: c */
        public void m24117c(String str, Bundle bundle, Bundle bundle2) {
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$d */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0376d {
        /* renamed from: a */
        public void m24116a(MediaItem mediaItem) {
        }

        /* renamed from: a */
        public void m24115a(String str) {
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$e */
    /* loaded from: classes.dex */
    interface AbstractC0377e {
        /* renamed from: d */
        void mo24106d();

        /* renamed from: e */
        void mo24105e();

        /* renamed from: f */
        MediaSessionCompat.Token mo24104f();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$j */
    /* loaded from: classes.dex */
    interface AbstractC0387j {
        /* renamed from: a */
        void mo24101a(Messenger messenger);

        /* renamed from: a */
        void mo24100a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        /* renamed from: a */
        void mo24099a(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$k */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0388k {
        /* renamed from: a */
        public void m24098a(String str, Bundle bundle) {
        }

        /* renamed from: a */
        public void m24097a(String str, Bundle bundle, List<MediaItem> list) {
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, C0372b bVar, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 26) {
            this.f2160b = new C0380h(context, componentName, bVar, bundle);
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.f2160b = new C0379g(context, componentName, bVar, bundle);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f2160b = new C0378f(context, componentName, bVar, bundle);
        } else {
            this.f2160b = new C0381i(context, componentName, bVar, bundle);
        }
    }

    /* renamed from: a */
    public void m24129a() {
        this.f2160b.mo24106d();
    }

    /* renamed from: b */
    public void m24128b() {
        this.f2160b.mo24105e();
    }

    /* renamed from: c */
    public MediaSessionCompat.Token m24127c() {
        return this.f2160b.mo24104f();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem */
    /* loaded from: classes.dex */
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new Parcelable.Creator<MediaItem>() { // from class: android.support.v4.media.MediaBrowserCompat.MediaItem.1
            /* renamed from: a */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            /* renamed from: a */
            public MediaItem[] newArray(int i) {
                return new MediaItem[i];
            }
        };

        /* renamed from: a */
        private final int f2166a;

        /* renamed from: b */
        private final MediaDescriptionCompat f2167b;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: a */
        public static MediaItem m24126a(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            return new MediaItem(MediaDescriptionCompat.m24037a(MediaBrowserCompatApi21.C0421c.m24004b(obj)), MediaBrowserCompatApi21.C0421c.m24005a(obj));
        }

        /* renamed from: a */
        public static List<MediaItem> m24125a(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(m24126a(it2.next()));
            }
            return arrayList;
        }

        public MediaItem(MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            } else if (!TextUtils.isEmpty(mediaDescriptionCompat.m24038a())) {
                this.f2166a = i;
                this.f2167b = mediaDescriptionCompat;
            } else {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
        }

        MediaItem(Parcel parcel) {
            this.f2166a = parcel.readInt();
            this.f2167b = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f2166a);
            this.f2167b.writeToParcel(parcel, i);
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.f2166a + ", mDescription=" + this.f2167b + '}';
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$b */
    /* loaded from: classes.dex */
    public static class C0372b {

        /* renamed from: a */
        final Object f2173a;

        /* renamed from: b */
        AbstractC0373a f2174b;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: android.support.v4.media.MediaBrowserCompat$b$a */
        /* loaded from: classes.dex */
        public interface AbstractC0373a {
            /* renamed from: a */
            void mo24114a();

            /* renamed from: b */
            void mo24113b();

            /* renamed from: c */
            void mo24112c();
        }

        /* renamed from: a */
        public void mo23974a() {
        }

        /* renamed from: b */
        public void mo23972b() {
        }

        /* renamed from: c */
        public void mo23971c() {
        }

        public C0372b() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.f2173a = MediaBrowserCompatApi21.m24014a((MediaBrowserCompatApi21.AbstractC0419a) new C0374b());
            } else {
                this.f2173a = null;
            }
        }

        /* renamed from: a */
        void m24120a(AbstractC0373a aVar) {
            this.f2174b = aVar;
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$b$b */
        /* loaded from: classes.dex */
        private class C0374b implements MediaBrowserCompatApi21.AbstractC0419a {
            C0374b() {
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi21.AbstractC0419a
            /* renamed from: a */
            public void mo24008a() {
                if (C0372b.this.f2174b != null) {
                    C0372b.this.f2174b.mo24114a();
                }
                C0372b.this.mo23974a();
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi21.AbstractC0419a
            /* renamed from: b */
            public void mo24007b() {
                if (C0372b.this.f2174b != null) {
                    C0372b.this.f2174b.mo24113b();
                }
                C0372b.this.mo23972b();
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi21.AbstractC0419a
            /* renamed from: c */
            public void mo24006c() {
                if (C0372b.this.f2174b != null) {
                    C0372b.this.f2174b.mo24112c();
                }
                C0372b.this.mo23971c();
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$n */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0391n {

        /* renamed from: a */
        final Object f2212a;

        /* renamed from: b */
        final IBinder f2213b = new Binder();

        /* renamed from: c */
        WeakReference<C0390m> f2214c;

        /* renamed from: a */
        public void m24087a(String str) {
        }

        /* renamed from: a */
        public void m24086a(String str, Bundle bundle) {
        }

        /* renamed from: a */
        public void m24085a(String str, List<MediaItem> list) {
        }

        /* renamed from: a */
        public void m24084a(String str, List<MediaItem> list, Bundle bundle) {
        }

        public AbstractC0391n() {
            if (Build.VERSION.SDK_INT >= 26) {
                this.f2212a = MediaBrowserCompatApi26.m24001a(new C0393b());
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f2212a = MediaBrowserCompatApi21.m24013a((MediaBrowserCompatApi21.AbstractC0422d) new C0392a());
            } else {
                this.f2212a = null;
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$n$a */
        /* loaded from: classes.dex */
        private class C0392a implements MediaBrowserCompatApi21.AbstractC0422d {
            C0392a() {
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi21.AbstractC0422d
            /* renamed from: a */
            public void mo24002a(String str, List<?> list) {
                C0390m mVar = AbstractC0391n.this.f2214c == null ? null : AbstractC0391n.this.f2214c.get();
                if (mVar == null) {
                    AbstractC0391n.this.m24085a(str, MediaItem.m24125a(list));
                    return;
                }
                List<MediaItem> a = MediaItem.m24125a(list);
                List<AbstractC0391n> b = mVar.m24088b();
                List<Bundle> a2 = mVar.m24090a();
                for (int i = 0; i < b.size(); i++) {
                    Bundle bundle = a2.get(i);
                    if (bundle == null) {
                        AbstractC0391n.this.m24085a(str, a);
                    } else {
                        AbstractC0391n.this.m24084a(str, m24083a(a, bundle), bundle);
                    }
                }
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi21.AbstractC0422d
            /* renamed from: a */
            public void mo24003a(String str) {
                AbstractC0391n.this.m24087a(str);
            }

            /* renamed from: a */
            List<MediaItem> m24083a(List<MediaItem> list, Bundle bundle) {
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
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$n$b */
        /* loaded from: classes.dex */
        private class C0393b extends C0392a implements MediaBrowserCompatApi26.AbstractC0424a {
            C0393b() {
                super();
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi26.AbstractC0424a
            /* renamed from: a */
            public void mo23999a(String str, List<?> list, Bundle bundle) {
                AbstractC0391n.this.m24084a(str, MediaItem.m24125a(list), bundle);
            }

            @Override // android.support.p025v4.media.MediaBrowserCompatApi26.AbstractC0424a
            /* renamed from: a */
            public void mo24000a(String str, Bundle bundle) {
                AbstractC0391n.this.m24086a(str, bundle);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: android.support.v4.media.MediaBrowserCompat$i */
    /* loaded from: classes.dex */
    public static class C0381i implements AbstractC0377e, AbstractC0387j {

        /* renamed from: a */
        final Context f2186a;

        /* renamed from: b */
        final ComponentName f2187b;

        /* renamed from: c */
        final C0372b f2188c;

        /* renamed from: d */
        final Bundle f2189d;

        /* renamed from: g */
        ServiceConnectionC0384a f2192g;

        /* renamed from: h */
        C0389l f2193h;

        /* renamed from: i */
        Messenger f2194i;

        /* renamed from: k */
        private String f2196k;

        /* renamed from: l */
        private MediaSessionCompat.Token f2197l;

        /* renamed from: m */
        private Bundle f2198m;

        /* renamed from: n */
        private Bundle f2199n;

        /* renamed from: e */
        final HandlerC0371a f2190e = new HandlerC0371a(this);

        /* renamed from: j */
        private final ArrayMap<String, C0390m> f2195j = new ArrayMap<>();

        /* renamed from: f */
        int f2191f = 1;

        public C0381i(Context context, ComponentName componentName, C0372b bVar, Bundle bundle) {
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            } else if (componentName == null) {
                throw new IllegalArgumentException("service component must not be null");
            } else if (bVar != null) {
                this.f2186a = context;
                this.f2187b = componentName;
                this.f2188c = bVar;
                this.f2189d = bundle == null ? null : new Bundle(bundle);
            } else {
                throw new IllegalArgumentException("connection callback must not be null");
            }
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: d */
        public void mo24106d() {
            int i = this.f2191f;
            if (i == 0 || i == 1) {
                this.f2191f = 2;
                this.f2190e.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (C0381i.this.f2191f != 0) {
                            C0381i.this.f2191f = 2;
                            if (MediaBrowserCompat.f2159a && C0381i.this.f2192g != null) {
                                throw new RuntimeException("mServiceConnection should be null. Instead it is " + C0381i.this.f2192g);
                            } else if (C0381i.this.f2193h != null) {
                                throw new RuntimeException("mServiceBinderWrapper should be null. Instead it is " + C0381i.this.f2193h);
                            } else if (C0381i.this.f2194i == null) {
                                Intent intent = new Intent("android.media.browse.MediaBrowserService");
                                intent.setComponent(C0381i.this.f2187b);
                                C0381i iVar = C0381i.this;
                                iVar.f2192g = new ServiceConnectionC0384a();
                                boolean z = false;
                                try {
                                    z = C0381i.this.f2186a.bindService(intent, C0381i.this.f2192g, 1);
                                } catch (Exception unused) {
                                    Log.e("MediaBrowserCompat", "Failed binding to service " + C0381i.this.f2187b);
                                }
                                if (!z) {
                                    C0381i.this.m24111a();
                                    C0381i.this.f2188c.mo23971c();
                                }
                                if (MediaBrowserCompat.f2159a) {
                                    Log.d("MediaBrowserCompat", "connect...");
                                    C0381i.this.m24107c();
                                }
                            } else {
                                throw new RuntimeException("mCallbacksMessenger should be null. Instead it is " + C0381i.this.f2194i);
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalStateException("connect() called while neigther disconnecting nor disconnected (state=" + m24110a(this.f2191f) + ")");
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: e */
        public void mo24105e() {
            this.f2191f = 0;
            this.f2190e.post(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.2
                @Override // java.lang.Runnable
                public void run() {
                    if (C0381i.this.f2194i != null) {
                        try {
                            C0381i.this.f2193h.m24094a(C0381i.this.f2194i);
                        } catch (RemoteException unused) {
                            Log.w("MediaBrowserCompat", "RemoteException during connect for " + C0381i.this.f2187b);
                        }
                    }
                    int i = C0381i.this.f2191f;
                    C0381i.this.m24111a();
                    if (i != 0) {
                        C0381i.this.f2191f = i;
                    }
                    if (MediaBrowserCompat.f2159a) {
                        Log.d("MediaBrowserCompat", "disconnect...");
                        C0381i.this.m24107c();
                    }
                }
            });
        }

        /* renamed from: a */
        void m24111a() {
            ServiceConnectionC0384a aVar = this.f2192g;
            if (aVar != null) {
                this.f2186a.unbindService(aVar);
            }
            this.f2191f = 1;
            this.f2192g = null;
            this.f2193h = null;
            this.f2194i = null;
            this.f2190e.m24121a(null);
            this.f2196k = null;
            this.f2197l = null;
        }

        /* renamed from: b */
        public boolean m24108b() {
            return this.f2191f == 3;
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: f */
        public MediaSessionCompat.Token mo24104f() {
            if (m24108b()) {
                return this.f2197l;
            }
            throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.f2191f + ")");
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24100a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
            if (m24109a(messenger, "onConnect")) {
                if (this.f2191f != 2) {
                    Log.w("MediaBrowserCompat", "onConnect from service while mState=" + m24110a(this.f2191f) + "... ignoring");
                    return;
                }
                this.f2196k = str;
                this.f2197l = token;
                this.f2198m = bundle;
                this.f2191f = 3;
                if (MediaBrowserCompat.f2159a) {
                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                    m24107c();
                }
                this.f2188c.mo23974a();
                try {
                    for (Map.Entry<String, C0390m> entry : this.f2195j.entrySet()) {
                        String key = entry.getKey();
                        C0390m value = entry.getValue();
                        List<AbstractC0391n> b = value.m24088b();
                        List<Bundle> a = value.m24090a();
                        for (int i = 0; i < b.size(); i++) {
                            this.f2193h.m24093a(key, b.get(i).f2213b, a.get(i), this.f2194i);
                        }
                    }
                } catch (RemoteException unused) {
                    Log.d("MediaBrowserCompat", "addSubscription failed with RemoteException.");
                }
            }
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24101a(Messenger messenger) {
            Log.e("MediaBrowserCompat", "onConnectFailed for " + this.f2187b);
            if (m24109a(messenger, "onConnectFailed")) {
                if (this.f2191f != 2) {
                    Log.w("MediaBrowserCompat", "onConnect from service while mState=" + m24110a(this.f2191f) + "... ignoring");
                    return;
                }
                m24111a();
                this.f2188c.mo23971c();
            }
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24099a(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (m24109a(messenger, "onLoadChildren")) {
                if (MediaBrowserCompat.f2159a) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for " + this.f2187b + " id=" + str);
                }
                C0390m mVar = this.f2195j.get(str);
                if (mVar != null) {
                    AbstractC0391n a = mVar.m24089a(bundle);
                    if (a == null) {
                        return;
                    }
                    if (bundle == null) {
                        if (list == null) {
                            a.m24087a(str);
                            return;
                        }
                        this.f2199n = bundle2;
                        a.m24085a(str, list);
                        this.f2199n = null;
                    } else if (list == null) {
                        a.m24086a(str, bundle);
                    } else {
                        this.f2199n = bundle2;
                        a.m24084a(str, list, bundle);
                        this.f2199n = null;
                    }
                } else if (MediaBrowserCompat.f2159a) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                }
            }
        }

        /* renamed from: a */
        private static String m24110a(int i) {
            switch (i) {
                case 0:
                    return "CONNECT_STATE_DISCONNECTING";
                case 1:
                    return "CONNECT_STATE_DISCONNECTED";
                case 2:
                    return "CONNECT_STATE_CONNECTING";
                case 3:
                    return "CONNECT_STATE_CONNECTED";
                case 4:
                    return "CONNECT_STATE_SUSPENDED";
                default:
                    return "UNKNOWN/" + i;
            }
        }

        /* renamed from: a */
        private boolean m24109a(Messenger messenger, String str) {
            int i;
            if (this.f2194i == messenger && (i = this.f2191f) != 0 && i != 1) {
                return true;
            }
            int i2 = this.f2191f;
            if (i2 == 0 || i2 == 1) {
                return false;
            }
            Log.i("MediaBrowserCompat", str + " for " + this.f2187b + " with mCallbacksMessenger=" + this.f2194i + " this=" + this);
            return false;
        }

        /* renamed from: c */
        void m24107c() {
            Log.d("MediaBrowserCompat", "MediaBrowserCompat...");
            Log.d("MediaBrowserCompat", "  mServiceComponent=" + this.f2187b);
            Log.d("MediaBrowserCompat", "  mCallback=" + this.f2188c);
            Log.d("MediaBrowserCompat", "  mRootHints=" + this.f2189d);
            Log.d("MediaBrowserCompat", "  mState=" + m24110a(this.f2191f));
            Log.d("MediaBrowserCompat", "  mServiceConnection=" + this.f2192g);
            Log.d("MediaBrowserCompat", "  mServiceBinderWrapper=" + this.f2193h);
            Log.d("MediaBrowserCompat", "  mCallbacksMessenger=" + this.f2194i);
            Log.d("MediaBrowserCompat", "  mRootId=" + this.f2196k);
            Log.d("MediaBrowserCompat", "  mMediaSessionToken=" + this.f2197l);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.MediaBrowserCompat$i$a */
        /* loaded from: classes.dex */
        public class ServiceConnectionC0384a implements ServiceConnection {
            ServiceConnectionC0384a() {
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(final ComponentName componentName, final IBinder iBinder) {
                m24103a(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.f2159a) {
                            Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceConnected name=" + componentName + " binder=" + iBinder);
                            C0381i.this.m24107c();
                        }
                        if (ServiceConnectionC0384a.this.m24102a("onServiceConnected")) {
                            C0381i.this.f2193h = new C0389l(iBinder, C0381i.this.f2189d);
                            C0381i.this.f2194i = new Messenger(C0381i.this.f2190e);
                            C0381i.this.f2190e.m24121a(C0381i.this.f2194i);
                            C0381i.this.f2191f = 2;
                            try {
                                if (MediaBrowserCompat.f2159a) {
                                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                    C0381i.this.m24107c();
                                }
                                C0381i.this.f2193h.m24095a(C0381i.this.f2186a, C0381i.this.f2194i);
                            } catch (RemoteException unused) {
                                Log.w("MediaBrowserCompat", "RemoteException during connect for " + C0381i.this.f2187b);
                                if (MediaBrowserCompat.f2159a) {
                                    Log.d("MediaBrowserCompat", "ServiceCallbacks.onConnect...");
                                    C0381i.this.m24107c();
                                }
                            }
                        }
                    }
                });
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(final ComponentName componentName) {
                m24103a(new Runnable() { // from class: android.support.v4.media.MediaBrowserCompat.i.a.2
                    @Override // java.lang.Runnable
                    public void run() {
                        if (MediaBrowserCompat.f2159a) {
                            Log.d("MediaBrowserCompat", "MediaServiceConnection.onServiceDisconnected name=" + componentName + " this=" + this + " mServiceConnection=" + C0381i.this.f2192g);
                            C0381i.this.m24107c();
                        }
                        if (ServiceConnectionC0384a.this.m24102a("onServiceDisconnected")) {
                            C0381i.this.f2193h = null;
                            C0381i.this.f2194i = null;
                            C0381i.this.f2190e.m24121a(null);
                            C0381i.this.f2191f = 4;
                            C0381i.this.f2188c.mo23972b();
                        }
                    }
                });
            }

            /* renamed from: a */
            private void m24103a(Runnable runnable) {
                if (Thread.currentThread() == C0381i.this.f2190e.getLooper().getThread()) {
                    runnable.run();
                } else {
                    C0381i.this.f2190e.post(runnable);
                }
            }

            /* renamed from: a */
            boolean m24102a(String str) {
                if (C0381i.this.f2192g == this && C0381i.this.f2191f != 0 && C0381i.this.f2191f != 1) {
                    return true;
                }
                if (C0381i.this.f2191f == 0 || C0381i.this.f2191f == 1) {
                    return false;
                }
                Log.i("MediaBrowserCompat", str + " for " + C0381i.this.f2187b + " with mServiceConnection=" + C0381i.this.f2192g + " this=" + this);
                return false;
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$f */
    /* loaded from: classes.dex */
    static class C0378f implements C0372b.AbstractC0373a, AbstractC0377e, AbstractC0387j {

        /* renamed from: a */
        final Context f2176a;

        /* renamed from: b */
        protected final Object f2177b;

        /* renamed from: c */
        protected final Bundle f2178c;

        /* renamed from: e */
        protected int f2180e;

        /* renamed from: f */
        protected C0389l f2181f;

        /* renamed from: g */
        protected Messenger f2182g;

        /* renamed from: i */
        private MediaSessionCompat.Token f2184i;

        /* renamed from: j */
        private Bundle f2185j;

        /* renamed from: d */
        protected final HandlerC0371a f2179d = new HandlerC0371a(this);

        /* renamed from: h */
        private final ArrayMap<String, C0390m> f2183h = new ArrayMap<>();

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24101a(Messenger messenger) {
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24100a(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b.AbstractC0373a
        /* renamed from: c */
        public void mo24112c() {
        }

        C0378f(Context context, ComponentName componentName, C0372b bVar, Bundle bundle) {
            this.f2176a = context;
            this.f2178c = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f2178c.putInt("extra_client_version", 1);
            bVar.m24120a(this);
            this.f2177b = MediaBrowserCompatApi21.m24015a(context, componentName, bVar.f2173a, this.f2178c);
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: d */
        public void mo24106d() {
            MediaBrowserCompatApi21.m24012a(this.f2177b);
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: e */
        public void mo24105e() {
            Messenger messenger;
            C0389l lVar = this.f2181f;
            if (!(lVar == null || (messenger = this.f2182g) == null)) {
                try {
                    lVar.m24091b(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            MediaBrowserCompatApi21.m24011b(this.f2177b);
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0377e
        /* renamed from: f */
        public MediaSessionCompat.Token mo24104f() {
            if (this.f2184i == null) {
                this.f2184i = MediaSessionCompat.Token.m23941a(MediaBrowserCompatApi21.m24009d(this.f2177b));
            }
            return this.f2184i;
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b.AbstractC0373a
        /* renamed from: a */
        public void mo24114a() {
            Bundle c = MediaBrowserCompatApi21.m24010c(this.f2177b);
            if (c != null) {
                this.f2180e = c.getInt("extra_service_version", 0);
                IBinder a = BundleCompat.m24800a(c, "extra_messenger");
                if (a != null) {
                    this.f2181f = new C0389l(a, this.f2178c);
                    this.f2182g = new Messenger(this.f2179d);
                    this.f2179d.m24121a(this.f2182g);
                    try {
                        this.f2181f.m24092b(this.f2176a, this.f2182g);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                IMediaSession a2 = IMediaSession.AbstractBinderC0451a.m23914a(BundleCompat.m24800a(c, "extra_session_binder"));
                if (a2 != null) {
                    this.f2184i = MediaSessionCompat.Token.m23940a(MediaBrowserCompatApi21.m24009d(this.f2177b), a2);
                }
            }
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.C0372b.AbstractC0373a
        /* renamed from: b */
        public void mo24113b() {
            this.f2181f = null;
            this.f2182g = null;
            this.f2184i = null;
            this.f2179d.m24121a(null);
        }

        @Override // android.support.p025v4.media.MediaBrowserCompat.AbstractC0387j
        /* renamed from: a */
        public void mo24099a(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.f2182g == messenger) {
                C0390m mVar = this.f2183h.get(str);
                if (mVar != null) {
                    AbstractC0391n a = mVar.m24089a(bundle);
                    if (a == null) {
                        return;
                    }
                    if (bundle == null) {
                        if (list == null) {
                            a.m24087a(str);
                            return;
                        }
                        this.f2185j = bundle2;
                        a.m24085a(str, list);
                        this.f2185j = null;
                    } else if (list == null) {
                        a.m24086a(str, bundle);
                    } else {
                        this.f2185j = bundle2;
                        a.m24084a(str, list, bundle);
                        this.f2185j = null;
                    }
                } else if (MediaBrowserCompat.f2159a) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$g */
    /* loaded from: classes.dex */
    static class C0379g extends C0378f {
        C0379g(Context context, ComponentName componentName, C0372b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$h */
    /* loaded from: classes.dex */
    static class C0380h extends C0379g {
        C0380h(Context context, ComponentName componentName, C0372b bVar, Bundle bundle) {
            super(context, componentName, bVar, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$m */
    /* loaded from: classes.dex */
    private static class C0390m {

        /* renamed from: a */
        private final List<AbstractC0391n> f2210a = new ArrayList();

        /* renamed from: b */
        private final List<Bundle> f2211b = new ArrayList();

        /* renamed from: a */
        public List<Bundle> m24090a() {
            return this.f2211b;
        }

        /* renamed from: b */
        public List<AbstractC0391n> m24088b() {
            return this.f2210a;
        }

        /* renamed from: a */
        public AbstractC0391n m24089a(Bundle bundle) {
            for (int i = 0; i < this.f2211b.size(); i++) {
                if (MediaBrowserCompatUtils.m23998a(this.f2211b.get(i), bundle)) {
                    return this.f2210a.get(i);
                }
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.MediaBrowserCompat$a */
    /* loaded from: classes.dex */
    public static class HandlerC0371a extends Handler {

        /* renamed from: a */
        private final WeakReference<AbstractC0387j> f2171a;

        /* renamed from: b */
        private WeakReference<Messenger> f2172b;

        HandlerC0371a(AbstractC0387j jVar) {
            this.f2171a = new WeakReference<>(jVar);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.f2172b;
            if (weakReference != null && weakReference.get() != null && this.f2171a.get() != null) {
                Bundle data = message.getData();
                MediaSessionCompat.m23951a(data);
                AbstractC0387j jVar = this.f2171a.get();
                Messenger messenger = this.f2172b.get();
                try {
                    switch (message.what) {
                        case 1:
                            Bundle bundle = data.getBundle("data_root_hints");
                            MediaSessionCompat.m23951a(bundle);
                            jVar.mo24100a(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                            break;
                        case 2:
                            jVar.mo24101a(messenger);
                            break;
                        case 3:
                            Bundle bundle2 = data.getBundle("data_options");
                            MediaSessionCompat.m23951a(bundle2);
                            Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                            MediaSessionCompat.m23951a(bundle3);
                            jVar.mo24099a(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                            break;
                        default:
                            Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
                            break;
                    }
                } catch (BadParcelableException unused) {
                    Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                    if (message.what == 1) {
                        jVar.mo24101a(messenger);
                    }
                }
            }
        }

        /* renamed from: a */
        void m24121a(Messenger messenger) {
            this.f2172b = new WeakReference<>(messenger);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: android.support.v4.media.MediaBrowserCompat$l */
    /* loaded from: classes.dex */
    public static class C0389l {

        /* renamed from: a */
        private Messenger f2208a;

        /* renamed from: b */
        private Bundle f2209b;

        public C0389l(IBinder iBinder, Bundle bundle) {
            this.f2208a = new Messenger(iBinder);
            this.f2209b = bundle;
        }

        /* renamed from: a */
        void m24095a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putBundle("data_root_hints", this.f2209b);
            m24096a(1, bundle, messenger);
        }

        /* renamed from: a */
        void m24094a(Messenger messenger) throws RemoteException {
            m24096a(2, null, messenger);
        }

        /* renamed from: a */
        void m24093a(String str, IBinder iBinder, Bundle bundle, Messenger messenger) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            BundleCompat.m24799a(bundle2, "data_callback_token", iBinder);
            bundle2.putBundle("data_options", bundle);
            m24096a(3, bundle2, messenger);
        }

        /* renamed from: b */
        void m24092b(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putBundle("data_root_hints", this.f2209b);
            m24096a(6, bundle, messenger);
        }

        /* renamed from: b */
        void m24091b(Messenger messenger) throws RemoteException {
            m24096a(7, null, messenger);
        }

        /* renamed from: a */
        private void m24096a(int i, Bundle bundle, Messenger messenger) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 1;
            obtain.setData(bundle);
            obtain.replyTo = messenger;
            this.f2208a.send(obtain);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$ItemReceiver */
    /* loaded from: classes.dex */
    private static class ItemReceiver extends ResultReceiver {

        /* renamed from: d */
        private final String f2164d;

        /* renamed from: e */
        private final AbstractC0376d f2165e;

        @Override // android.support.p025v4.p029c.ResultReceiver
        /* renamed from: a */
        protected void mo24122a(int i, Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
                this.f2165e.m24115a(this.f2164d);
                return;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.f2165e.m24116a((MediaItem) parcelable);
            } else {
                this.f2165e.m24115a(this.f2164d);
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$SearchResultReceiver */
    /* loaded from: classes.dex */
    private static class SearchResultReceiver extends ResultReceiver {

        /* renamed from: d */
        private final String f2168d;

        /* renamed from: e */
        private final Bundle f2169e;

        /* renamed from: f */
        private final AbstractC0388k f2170f;

        @Override // android.support.p025v4.p029c.ResultReceiver
        /* renamed from: a */
        protected void mo24122a(int i, Bundle bundle) {
            MediaSessionCompat.m23951a(bundle);
            if (i != 0 || bundle == null || !bundle.containsKey("search_results")) {
                this.f2170f.m24098a(this.f2168d, this.f2169e);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            ArrayList arrayList = null;
            if (parcelableArray != null) {
                arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaItem) parcelable);
                }
            }
            this.f2170f.m24097a(this.f2168d, this.f2169e, arrayList);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver */
    /* loaded from: classes.dex */
    private static class CustomActionResultReceiver extends ResultReceiver {

        /* renamed from: d */
        private final String f2161d;

        /* renamed from: e */
        private final Bundle f2162e;

        /* renamed from: f */
        private final AbstractC0375c f2163f;

        @Override // android.support.p025v4.p029c.ResultReceiver
        /* renamed from: a */
        protected void mo24122a(int i, Bundle bundle) {
            if (this.f2163f != null) {
                MediaSessionCompat.m23951a(bundle);
                switch (i) {
                    case -1:
                        this.f2163f.m24117c(this.f2161d, this.f2162e, bundle);
                        return;
                    case 0:
                        this.f2163f.m24118b(this.f2161d, this.f2162e, bundle);
                        return;
                    case 1:
                        this.f2163f.m24119a(this.f2161d, this.f2162e, bundle);
                        return;
                    default:
                        Log.w("MediaBrowserCompat", "Unknown result code: " + i + " (extras=" + this.f2162e + ", resultData=" + bundle + ")");
                        return;
                }
            }
        }
    }
}
