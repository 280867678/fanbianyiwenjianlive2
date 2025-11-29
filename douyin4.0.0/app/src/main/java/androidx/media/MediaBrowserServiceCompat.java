package androidx.media;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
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
import android.service.media.MediaBrowserService;
import android.support.p002v4.media.MediaBrowserCompat;
import android.support.p002v4.media.session.IMediaSession;
import android.support.p002v4.media.session.MediaSessionCompat;
import android.support.p002v4.p003os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.app.BundleCompat;
import androidx.core.p032h.Pair;
import androidx.media.MediaBrowserServiceCompatApi21;
import androidx.media.MediaBrowserServiceCompatApi23;
import androidx.media.MediaBrowserServiceCompatApi26;
import androidx.media.MediaSessionManager;
import androidx.p013b.ArrayMap;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {

    /* renamed from: a */
    static final String f7152a = "MBServiceCompat";

    /* renamed from: b */
    static final boolean f7153b = Log.isLoggable(f7152a, 3);

    /* renamed from: c */
    public static final String f7154c = "android.media.browse.MediaBrowserService";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: d */
    public static final String f7155d = "media_item";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e */
    public static final String f7156e = "search_results";

    /* renamed from: f */
    static final int f7157f = 1;

    /* renamed from: g */
    static final int f7158g = 2;

    /* renamed from: h */
    static final int f7159h = 4;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: i */
    public static final int f7160i = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: j */
    public static final int f7161j = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: k */
    public static final int f7162k = 1;

    /* renamed from: p */
    private static final float f7163p = 1.0E-5f;

    /* renamed from: m */
    C0855b f7165m;

    /* renamed from: o */
    MediaSessionCompat.Token f7167o;

    /* renamed from: q */
    private AbstractC0857c f7168q;

    /* renamed from: l */
    final ArrayMap<IBinder, C0855b> f7164l = new ArrayMap<>();

    /* renamed from: n */
    final HandlerC0885m f7166n = new HandlerC0885m();

    /* renamed from: androidx.media.MediaBrowserServiceCompat$c */
    /* loaded from: classes.dex */
    interface AbstractC0857c {
        /* renamed from: a */
        IBinder mo36932a(Intent intent);

        /* renamed from: a */
        void mo36933a();

        /* renamed from: a */
        void mo36931a(MediaSessionCompat.Token token);

        /* renamed from: a */
        void mo36929a(MediaSessionManager.C0904b bVar, String str, Bundle bundle);

        /* renamed from: a */
        void mo36928a(String str, Bundle bundle);

        /* renamed from: b */
        Bundle mo36927b();

        /* renamed from: c */
        MediaSessionManager.C0904b mo36926c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.media.MediaBrowserServiceCompat$k */
    /* loaded from: classes.dex */
    public interface AbstractC0883k {
        /* renamed from: a */
        IBinder mo36905a();

        /* renamed from: a */
        void mo36903a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        /* renamed from: a */
        void mo36902a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        /* renamed from: b */
        void mo36901b() throws RemoteException;
    }

    @Nullable
    /* renamed from: a */
    public abstract C0854a m36964a(@NonNull String str, int i, @Nullable Bundle bundle);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m36966a(String str) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m36963a(String str, Bundle bundle) {
    }

    /* renamed from: a */
    public abstract void m36956a(@NonNull String str, @NonNull C0872i<List<MediaBrowserCompat.MediaItem>> iVar);

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$h */
    /* loaded from: classes.dex */
    class C0868h implements AbstractC0857c {

        /* renamed from: b */
        private Messenger f7219b;

        C0868h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36933a() {
            this.f7219b = new Messenger(MediaBrowserServiceCompat.this.f7166n);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public IBinder mo36932a(Intent intent) {
            if (MediaBrowserServiceCompat.f7154c.equals(intent.getAction())) {
                return this.f7219b.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36931a(final MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<C0855b> it = MediaBrowserServiceCompat.this.f7164l.values().iterator();
                    while (it.hasNext()) {
                        C0855b next = it.next();
                        try {
                            next.f7191f.mo36903a(next.f7193h.m36942a(), token, next.f7193h.m36941b());
                        } catch (RemoteException unused) {
                            Log.w(MediaBrowserServiceCompat.f7152a, "Connection for " + next.f7186a + " is no longer valid.");
                            it.remove();
                        }
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36928a(@NonNull final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.2
                @Override // java.lang.Runnable
                public void run() {
                    for (IBinder iBinder : MediaBrowserServiceCompat.this.f7164l.keySet()) {
                        ArrayMap<IBinder, C0855b> aVar = MediaBrowserServiceCompat.this.f7164l;
                        C0868h.this.m36930a(aVar.get(iBinder), str, bundle);
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36929a(@NonNull final MediaSessionManager.C0904b bVar, @NonNull final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.3
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceCompat.this.f7164l.size(); i++) {
                        C0855b c = MediaBrowserServiceCompat.this.f7164l.m42199c(i);
                        if (c.f7189d.equals(bVar)) {
                            C0868h.this.m36930a(c, str, bundle);
                            return;
                        }
                    }
                }
            });
        }

        /* renamed from: a */
        void m36930a(C0855b bVar, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = bVar.f7192g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> fVar : list) {
                    if (MediaBrowserCompatUtils.m36863b(bundle, fVar.f4872b)) {
                        MediaBrowserServiceCompat.this.m36960a(str, bVar, fVar.f4872b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: b */
        public Bundle mo36927b() {
            if (MediaBrowserServiceCompat.this.f7165m == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (MediaBrowserServiceCompat.this.f7165m.f7190e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f7165m.f7190e);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: c */
        public MediaSessionManager.C0904b mo36926c() {
            if (MediaBrowserServiceCompat.this.f7165m != null) {
                return MediaBrowserServiceCompat.this.f7165m.f7189d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    @RequiresApi(21)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$d */
    /* loaded from: classes.dex */
    class C0858d implements AbstractC0857c, MediaBrowserServiceCompatApi21.AbstractC0897d {

        /* renamed from: a */
        final List<Bundle> f7196a = new ArrayList();

        /* renamed from: b */
        Object f7197b;

        /* renamed from: c */
        Messenger f7198c;

        C0858d() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36933a() {
            this.f7197b = MediaBrowserServiceCompatApi21.m36862a((Context) MediaBrowserServiceCompat.this, (MediaBrowserServiceCompatApi21.AbstractC0897d) this);
            MediaBrowserServiceCompatApi21.m36861a(this.f7197b);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public IBinder mo36932a(Intent intent) {
            return MediaBrowserServiceCompatApi21.m36860a(this.f7197b, intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36931a(final MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!C0858d.this.f7196a.isEmpty()) {
                        IMediaSession extraBinder = token.getExtraBinder();
                        if (extraBinder != null) {
                            for (Bundle bundle : C0858d.this.f7196a) {
                                BundleCompat.m39938a(bundle, MediaBrowserProtocol.f7329s, extraBinder.asBinder());
                            }
                        }
                        C0858d.this.f7196a.clear();
                    }
                    MediaBrowserServiceCompatApi21.m36859a(C0858d.this.f7197b, token.getToken());
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36928a(String str, Bundle bundle) {
            mo36935b(str, bundle);
            m36938c(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36929a(MediaSessionManager.C0904b bVar, String str, Bundle bundle) {
            m36939b(bVar, str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.AbstractC0897d
        /* renamed from: a */
        public MediaBrowserServiceCompatApi21.C0894a mo36854a(String str, int i, Bundle bundle) {
            Bundle bundle2;
            IBinder iBinder;
            if (bundle == null || bundle.getInt(MediaBrowserProtocol.f7326p, 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove(MediaBrowserProtocol.f7326p);
                this.f7198c = new Messenger(MediaBrowserServiceCompat.this.f7166n);
                bundle2 = new Bundle();
                bundle2.putInt(MediaBrowserProtocol.f7327q, 2);
                BundleCompat.m39938a(bundle2, MediaBrowserProtocol.f7328r, this.f7198c.getBinder());
                if (MediaBrowserServiceCompat.this.f7167o != null) {
                    IMediaSession extraBinder = MediaBrowserServiceCompat.this.f7167o.getExtraBinder();
                    if (extraBinder == null) {
                        iBinder = null;
                    } else {
                        iBinder = extraBinder.asBinder();
                    }
                    BundleCompat.m39938a(bundle2, MediaBrowserProtocol.f7329s, iBinder);
                } else {
                    this.f7196a.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f7165m = new C0855b(str, -1, i, bundle, null);
            C0854a a = MediaBrowserServiceCompat.this.m36964a(str, i, bundle);
            MediaBrowserServiceCompat.this.f7165m = null;
            if (a == null) {
                return null;
            }
            if (bundle2 == null) {
                bundle2 = a.m36941b();
            } else if (a.m36941b() != null) {
                bundle2.putAll(a.m36941b());
            }
            return new MediaBrowserServiceCompatApi21.C0894a(a.m36942a(), bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.AbstractC0897d
        /* renamed from: a */
        public void mo36853a(String str, final MediaBrowserServiceCompatApi21.C0896c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.m36956a(str, new C0872i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.d.2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo36922a(List<MediaBrowserCompat.MediaItem> list) {
                    ArrayList arrayList;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (MediaBrowserCompat.MediaItem mediaItem : list) {
                            Parcel obtain = Parcel.obtain();
                            mediaItem.writeToParcel(obtain, 0);
                            arrayList.add(obtain);
                        }
                    } else {
                        arrayList = null;
                    }
                    cVar.m36856a((MediaBrowserServiceCompatApi21.C0896c) arrayList);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0872i
                /* renamed from: a */
                public void mo36925a() {
                    cVar.m36857a();
                }
            });
        }

        /* renamed from: b */
        void mo36935b(String str, Bundle bundle) {
            MediaBrowserServiceCompatApi21.m36858a(this.f7197b, str);
        }

        /* renamed from: c */
        void m36938c(final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.3
                @Override // java.lang.Runnable
                public void run() {
                    for (IBinder iBinder : MediaBrowserServiceCompat.this.f7164l.keySet()) {
                        ArrayMap<IBinder, C0855b> aVar = MediaBrowserServiceCompat.this.f7164l;
                        C0858d.this.m36940a(aVar.get(iBinder), str, bundle);
                    }
                }
            });
        }

        /* renamed from: b */
        void m36939b(final MediaSessionManager.C0904b bVar, final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.4
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceCompat.this.f7164l.size(); i++) {
                        C0855b c = MediaBrowserServiceCompat.this.f7164l.m42199c(i);
                        if (c.f7189d.equals(bVar)) {
                            C0858d.this.m36940a(c, str, bundle);
                        }
                    }
                }
            });
        }

        /* renamed from: a */
        void m36940a(C0855b bVar, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = bVar.f7192g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> fVar : list) {
                    if (MediaBrowserCompatUtils.m36863b(bundle, fVar.f4872b)) {
                        MediaBrowserServiceCompat.this.m36960a(str, bVar, fVar.f4872b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: b */
        public Bundle mo36927b() {
            if (this.f7198c == null) {
                return null;
            }
            if (MediaBrowserServiceCompat.this.f7165m == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (MediaBrowserServiceCompat.this.f7165m.f7190e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f7165m.f7190e);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: c */
        public MediaSessionManager.C0904b mo36926c() {
            if (MediaBrowserServiceCompat.this.f7165m != null) {
                return MediaBrowserServiceCompat.this.f7165m.f7189d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    @RequiresApi(23)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$e */
    /* loaded from: classes.dex */
    class C0863e extends C0858d implements MediaBrowserServiceCompatApi23.AbstractC0899b {
        C0863e() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0858d, androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36933a() {
            this.f7197b = MediaBrowserServiceCompatApi23.m36852a(MediaBrowserServiceCompat.this, this);
            MediaBrowserServiceCompatApi21.m36861a(this.f7197b);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi23.AbstractC0899b
        /* renamed from: b */
        public void mo36851b(String str, final MediaBrowserServiceCompatApi21.C0896c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.m36948b(str, new C0872i<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.e.1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo36922a(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        cVar.m36856a((MediaBrowserServiceCompatApi21.C0896c) null);
                        return;
                    }
                    Parcel obtain = Parcel.obtain();
                    mediaItem.writeToParcel(obtain, 0);
                    cVar.m36856a((MediaBrowserServiceCompatApi21.C0896c) obtain);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0872i
                /* renamed from: a */
                public void mo36925a() {
                    cVar.m36857a();
                }
            });
        }
    }

    @RequiresApi(26)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$f */
    /* loaded from: classes.dex */
    class C0865f extends C0863e implements MediaBrowserServiceCompatApi26.AbstractC0902c {
        C0865f() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0863e, androidx.media.MediaBrowserServiceCompat.C0858d, androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: a */
        public void mo36933a() {
            this.f7197b = MediaBrowserServiceCompatApi26.m36850a(MediaBrowserServiceCompat.this, this);
            MediaBrowserServiceCompatApi21.m36861a(this.f7197b);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi26.AbstractC0902c
        /* renamed from: a */
        public void mo36844a(String str, final MediaBrowserServiceCompatApi26.C0901b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.m36955a(str, new C0872i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.f.1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo36922a(List<MediaBrowserCompat.MediaItem> list) {
                    ArrayList arrayList;
                    if (list != null) {
                        arrayList = new ArrayList();
                        for (MediaBrowserCompat.MediaItem mediaItem : list) {
                            Parcel obtain = Parcel.obtain();
                            mediaItem.writeToParcel(obtain, 0);
                            arrayList.add(obtain);
                        }
                    } else {
                        arrayList = null;
                    }
                    bVar.m36845a(arrayList, m36918c());
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0872i
                /* renamed from: a */
                public void mo36925a() {
                    bVar.m36847a();
                }
            }, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0858d, androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: b */
        public Bundle mo36927b() {
            if (MediaBrowserServiceCompat.this.f7165m == null) {
                return MediaBrowserServiceCompatApi26.m36849a(this.f7197b);
            }
            if (MediaBrowserServiceCompat.this.f7165m.f7190e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f7165m.f7190e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0858d
        /* renamed from: b */
        void mo36935b(String str, Bundle bundle) {
            if (bundle != null) {
                MediaBrowserServiceCompatApi26.m36848a(this.f7197b, str, bundle);
            } else {
                super.mo36935b(str, bundle);
            }
        }
    }

    @RequiresApi(28)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$g */
    /* loaded from: classes.dex */
    class C0867g extends C0865f {
        C0867g() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0858d, androidx.media.MediaBrowserServiceCompat.AbstractC0857c
        /* renamed from: c */
        public MediaSessionManager.C0904b mo36926c() {
            if (MediaBrowserServiceCompat.this.f7165m != null) {
                return MediaBrowserServiceCompat.this.f7165m.f7189d;
            }
            return new MediaSessionManager.C0904b(((MediaBrowserService) this.f7197b).getCurrentBrowserInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.media.MediaBrowserServiceCompat$m */
    /* loaded from: classes.dex */
    public final class HandlerC0885m extends Handler {

        /* renamed from: b */
        private final C0873j f7277b;

        HandlerC0885m() {
            this.f7277b = new C0873j();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.f7321k);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f7277b.m36912a(data.getString(MediaBrowserProtocol.f7319i), data.getInt(MediaBrowserProtocol.f7313c), data.getInt(MediaBrowserProtocol.f7312b), bundle, new C0884l(message.replyTo));
                    return;
                case 2:
                    this.f7277b.m36914a(new C0884l(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle(MediaBrowserProtocol.f7317g);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f7277b.m36910a(data.getString(MediaBrowserProtocol.f7314d), BundleCompat.m39939a(data, MediaBrowserProtocol.f7311a), bundle2, new C0884l(message.replyTo));
                    return;
                case 4:
                    this.f7277b.m36909a(data.getString(MediaBrowserProtocol.f7314d), BundleCompat.m39939a(data, MediaBrowserProtocol.f7311a), new C0884l(message.replyTo));
                    return;
                case 5:
                    this.f7277b.m36908a(data.getString(MediaBrowserProtocol.f7314d), (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f7320j), new C0884l(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle(MediaBrowserProtocol.f7321k);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f7277b.m36913a(new C0884l(message.replyTo), data.getString(MediaBrowserProtocol.f7319i), data.getInt(MediaBrowserProtocol.f7313c), data.getInt(MediaBrowserProtocol.f7312b), bundle3);
                    return;
                case 7:
                    this.f7277b.m36907b(new C0884l(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle(MediaBrowserProtocol.f7322l);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f7277b.m36911a(data.getString(MediaBrowserProtocol.f7323m), bundle4, (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f7320j), new C0884l(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle(MediaBrowserProtocol.f7325o);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f7277b.m36906b(data.getString(MediaBrowserProtocol.f7324n), bundle5, (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f7320j), new C0884l(message.replyTo));
                    return;
                default:
                    Log.w(MediaBrowserServiceCompat.f7152a, "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(MediaBrowserProtocol.f7312b, Binder.getCallingUid());
            data.putInt(MediaBrowserProtocol.f7313c, Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }

        /* renamed from: a */
        public void m36900a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.media.MediaBrowserServiceCompat$b */
    /* loaded from: classes.dex */
    public class C0855b implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f7186a;

        /* renamed from: b */
        public final int f7187b;

        /* renamed from: c */
        public final int f7188c;

        /* renamed from: d */
        public final MediaSessionManager.C0904b f7189d;

        /* renamed from: e */
        public final Bundle f7190e;

        /* renamed from: f */
        public final AbstractC0883k f7191f;

        /* renamed from: g */
        public final HashMap<String, List<Pair<IBinder, Bundle>>> f7192g = new HashMap<>();

        /* renamed from: h */
        public C0854a f7193h;

        C0855b(String str, int i, int i2, Bundle bundle, AbstractC0883k kVar) {
            this.f7186a = str;
            this.f7187b = i;
            this.f7188c = i2;
            this.f7189d = new MediaSessionManager.C0904b(str, i, i2);
            this.f7190e = bundle;
            this.f7191f = kVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f7166n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.b.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaBrowserServiceCompat.this.f7164l.remove(C0855b.this.f7191f.mo36905a());
                }
            });
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$i */
    /* loaded from: classes.dex */
    public static class C0872i<T> {

        /* renamed from: a */
        private final Object f7229a;

        /* renamed from: b */
        private boolean f7230b;

        /* renamed from: c */
        private boolean f7231c;

        /* renamed from: d */
        private boolean f7232d;

        /* renamed from: e */
        private boolean f7233e;

        /* renamed from: f */
        private int f7234f;

        /* renamed from: a */
        void mo36922a(T t) {
        }

        C0872i(Object obj) {
            this.f7229a = obj;
        }

        /* renamed from: b */
        public void m36919b(T t) {
            if (this.f7231c || this.f7233e) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f7229a);
            }
            this.f7231c = true;
            mo36922a((C0872i<T>) t);
        }

        /* renamed from: d */
        public void m36916d(Bundle bundle) {
            if (this.f7231c || this.f7233e) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.f7229a);
            }
            m36923a(bundle);
            this.f7232d = true;
            mo36920b(bundle);
        }

        /* renamed from: e */
        public void m36915e(Bundle bundle) {
            if (this.f7231c || this.f7233e) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f7229a);
            }
            this.f7233e = true;
            mo36917c(bundle);
        }

        /* renamed from: a */
        public void mo36925a() {
            if (this.f7230b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f7229a);
            } else if (this.f7231c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f7229a);
            } else if (!this.f7233e) {
                this.f7230b = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f7229a);
            }
        }

        /* renamed from: b */
        boolean m36921b() {
            return this.f7230b || this.f7231c || this.f7233e;
        }

        /* renamed from: a */
        void m36924a(int i) {
            this.f7234f = i;
        }

        /* renamed from: c */
        int m36918c() {
            return this.f7234f;
        }

        /* renamed from: b */
        void mo36920b(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.f7229a);
        }

        /* renamed from: c */
        void mo36917c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f7229a);
        }

        /* renamed from: a */
        private void m36923a(Bundle bundle) {
            if (bundle != null && bundle.containsKey(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS)) {
                float f = bundle.getFloat(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS);
                if (f < -1.0E-5f || f > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0].");
                }
            }
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$j */
    /* loaded from: classes.dex */
    private class C0873j {
        C0873j() {
        }

        /* renamed from: a */
        public void m36912a(final String str, final int i, final int i2, final Bundle bundle, final AbstractC0883k kVar) {
            if (MediaBrowserServiceCompat.this.m36965a(str, i2)) {
                MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IBinder a = kVar.mo36905a();
                        MediaBrowserServiceCompat.this.f7164l.remove(a);
                        C0855b bVar = new C0855b(str, i, i2, bundle, kVar);
                        MediaBrowserServiceCompat.this.f7165m = bVar;
                        bVar.f7193h = MediaBrowserServiceCompat.this.m36964a(str, i2, bundle);
                        MediaBrowserServiceCompat.this.f7165m = null;
                        if (bVar.f7193h == null) {
                            Log.i(MediaBrowserServiceCompat.f7152a, "No root for client " + str + " from service " + getClass().getName());
                            try {
                                kVar.mo36901b();
                            } catch (RemoteException unused) {
                                Log.w(MediaBrowserServiceCompat.f7152a, "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                            }
                        } else {
                            try {
                                MediaBrowserServiceCompat.this.f7164l.put(a, bVar);
                                a.linkToDeath(bVar, 0);
                                if (MediaBrowserServiceCompat.this.f7167o != null) {
                                    kVar.mo36903a(bVar.f7193h.m36942a(), MediaBrowserServiceCompat.this.f7167o, bVar.f7193h.m36941b());
                                }
                            } catch (RemoteException unused2) {
                                Log.w(MediaBrowserServiceCompat.f7152a, "Calling onConnect() failed. Dropping client. pkg=" + str);
                                MediaBrowserServiceCompat.this.f7164l.remove(a);
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i2 + " package=" + str);
        }

        /* renamed from: a */
        public void m36914a(final AbstractC0883k kVar) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.2
                @Override // java.lang.Runnable
                public void run() {
                    C0855b remove = MediaBrowserServiceCompat.this.f7164l.remove(kVar.mo36905a());
                    if (remove != null) {
                        remove.f7191f.mo36905a().unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m36910a(final String str, final IBinder iBinder, final Bundle bundle, final AbstractC0883k kVar) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.3
                @Override // java.lang.Runnable
                public void run() {
                    C0855b bVar = MediaBrowserServiceCompat.this.f7164l.get(kVar.mo36905a());
                    if (bVar == null) {
                        Log.w(MediaBrowserServiceCompat.f7152a, "addSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.m36958a(str, bVar, iBinder, bundle);
                }
            });
        }

        /* renamed from: a */
        public void m36909a(final String str, final IBinder iBinder, final AbstractC0883k kVar) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.4
                @Override // java.lang.Runnable
                public void run() {
                    C0855b bVar = MediaBrowserServiceCompat.this.f7164l.get(kVar.mo36905a());
                    if (bVar == null) {
                        Log.w(MediaBrowserServiceCompat.f7152a, "removeSubscription for callback that isn't registered id=" + str);
                    } else if (!MediaBrowserServiceCompat.this.m36959a(str, bVar, iBinder)) {
                        Log.w(MediaBrowserServiceCompat.f7152a, "removeSubscription called for " + str + " which is not subscribed");
                    }
                }
            });
        }

        /* renamed from: a */
        public void m36908a(final String str, final ResultReceiver resultReceiver, final AbstractC0883k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C0855b bVar = MediaBrowserServiceCompat.this.f7164l.get(kVar.mo36905a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f7152a, "getMediaItem for callback that isn't registered id=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m36957a(str, bVar, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m36913a(final AbstractC0883k kVar, final String str, final int i, final int i2, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.6
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = kVar.mo36905a();
                    MediaBrowserServiceCompat.this.f7164l.remove(a);
                    C0855b bVar = new C0855b(str, i, i2, bundle, kVar);
                    MediaBrowserServiceCompat.this.f7164l.put(a, bVar);
                    try {
                        a.linkToDeath(bVar, 0);
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f7152a, "IBinder is already dead.");
                    }
                }
            });
        }

        /* renamed from: b */
        public void m36907b(final AbstractC0883k kVar) {
            MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = kVar.mo36905a();
                    C0855b remove = MediaBrowserServiceCompat.this.f7164l.remove(a);
                    if (remove != null) {
                        a.unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m36911a(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final AbstractC0883k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C0855b bVar = MediaBrowserServiceCompat.this.f7164l.get(kVar.mo36905a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f7152a, "search for callback that isn't registered query=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m36962a(str, bundle, bVar, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m36906b(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final AbstractC0883k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f7166n.m36900a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.9
                    @Override // java.lang.Runnable
                    public void run() {
                        C0855b bVar = MediaBrowserServiceCompat.this.f7164l.get(kVar.mo36905a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f7152a, "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m36950b(str, bundle, bVar, resultReceiver);
                    }
                });
            }
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$l */
    /* loaded from: classes.dex */
    private static class C0884l implements AbstractC0883k {

        /* renamed from: a */
        final Messenger f7275a;

        C0884l(Messenger messenger) {
            this.f7275a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0883k
        /* renamed from: a */
        public IBinder mo36905a() {
            return this.f7275a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0883k
        /* renamed from: a */
        public void mo36903a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(MediaBrowserProtocol.f7327q, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(MediaBrowserProtocol.f7314d, str);
            bundle2.putParcelable(MediaBrowserProtocol.f7316f, token);
            bundle2.putBundle(MediaBrowserProtocol.f7321k, bundle);
            m36904a(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0883k
        /* renamed from: b */
        public void mo36901b() throws RemoteException {
            m36904a(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0883k
        /* renamed from: a */
        public void mo36902a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString(MediaBrowserProtocol.f7314d, str);
            bundle3.putBundle(MediaBrowserProtocol.f7317g, bundle);
            bundle3.putBundle(MediaBrowserProtocol.f7318h, bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList(MediaBrowserProtocol.f7315e, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m36904a(3, bundle3);
        }

        /* renamed from: a */
        private void m36904a(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f7275a.send(obtain);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m36969a(Context context) {
        attachBaseContext(context);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7168q = new C0867g();
        } else if (Build.VERSION.SDK_INT >= 26) {
            this.f7168q = new C0865f();
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.f7168q = new C0863e();
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f7168q = new C0858d();
        } else {
            this.f7168q = new C0868h();
        }
        this.f7168q.mo36933a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f7168q.mo36932a(intent);
    }

    /* renamed from: a */
    public void m36955a(@NonNull String str, @NonNull C0872i<List<MediaBrowserCompat.MediaItem>> iVar, @NonNull Bundle bundle) {
        iVar.m36924a(1);
        m36956a(str, iVar);
    }

    /* renamed from: b */
    public void m36948b(String str, @NonNull C0872i<MediaBrowserCompat.MediaItem> iVar) {
        iVar.m36924a(2);
        iVar.m36919b((C0872i<MediaBrowserCompat.MediaItem>) null);
    }

    /* renamed from: a */
    public void m36961a(@NonNull String str, Bundle bundle, @NonNull C0872i<List<MediaBrowserCompat.MediaItem>> iVar) {
        iVar.m36924a(4);
        iVar.m36919b((C0872i<List<MediaBrowserCompat.MediaItem>>) null);
    }

    /* renamed from: b */
    public void m36949b(@NonNull String str, Bundle bundle, @NonNull C0872i<Bundle> iVar) {
        iVar.m36915e(null);
    }

    /* renamed from: a */
    public void m36968a(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        } else if (this.f7167o == null) {
            this.f7167o = token;
            this.f7168q.mo36931a(token);
        } else {
            throw new IllegalStateException("The session token has already been set.");
        }
    }

    @Nullable
    /* renamed from: a */
    public MediaSessionCompat.Token m36970a() {
        return this.f7167o;
    }

    /* renamed from: b */
    public final Bundle m36953b() {
        return this.f7168q.mo36927b();
    }

    @NonNull
    /* renamed from: c */
    public final MediaSessionManager.C0904b m36947c() {
        return this.f7168q.mo36926c();
    }

    /* renamed from: b */
    public void m36952b(@NonNull String str) {
        if (str != null) {
            this.f7168q.mo36928a(str, null);
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    /* renamed from: b */
    public void m36951b(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f7168q.mo36928a(str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m36967a(@NonNull MediaSessionManager.C0904b bVar, @NonNull String str, @NonNull Bundle bundle) {
        if (bVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        } else if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f7168q.mo36929a(bVar, str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    /* renamed from: a */
    boolean m36965a(String str, int i) {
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
    void m36958a(String str, C0855b bVar, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> list = bVar.f7192g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> fVar : list) {
            if (iBinder == fVar.f4871a && MediaBrowserCompatUtils.m36864a(bundle, fVar.f4872b)) {
                return;
            }
        }
        list.add(new Pair<>(iBinder, bundle));
        bVar.f7192g.put(str, list);
        m36960a(str, bVar, bundle, (Bundle) null);
        this.f7165m = bVar;
        m36963a(str, bundle);
        this.f7165m = null;
    }

    /* renamed from: a */
    boolean m36959a(String str, C0855b bVar, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (bVar.f7192g.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<Pair<IBinder, Bundle>> list = bVar.f7192g.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f4871a) {
                        it.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    bVar.f7192g.remove(str);
                }
            }
            return z2;
        } finally {
            this.f7165m = bVar;
            m36966a(str);
            this.f7165m = null;
        }
    }

    /* renamed from: a */
    void m36960a(final String str, final C0855b bVar, final Bundle bundle, final Bundle bundle2) {
        C0872i<List<MediaBrowserCompat.MediaItem>> iVar = new C0872i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo36922a(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.f7164l.get(bVar.f7191f.mo36905a()) == bVar) {
                    if ((m36918c() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m36954a(list, bundle);
                    }
                    try {
                        bVar.f7191f.mo36902a(str, list, bundle, bundle2);
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f7152a, "Calling onLoadChildren() failed for id=" + str + " package=" + bVar.f7186a);
                    }
                } else if (MediaBrowserServiceCompat.f7153b) {
                    Log.d(MediaBrowserServiceCompat.f7152a, "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + bVar.f7186a + " id=" + str);
                }
            }
        };
        this.f7165m = bVar;
        if (bundle == null) {
            m36956a(str, iVar);
        } else {
            m36955a(str, iVar, bundle);
        }
        this.f7165m = null;
        if (!iVar.m36921b()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + bVar.f7186a + " id=" + str);
        }
    }

    /* renamed from: a */
    List<MediaBrowserCompat.MediaItem> m36954a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i2 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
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
    void m36957a(String str, C0855b bVar, final ResultReceiver resultReceiver) {
        C0872i<MediaBrowserCompat.MediaItem> iVar = new C0872i<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo36922a(MediaBrowserCompat.MediaItem mediaItem) {
                if ((m36918c() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable(MediaBrowserServiceCompat.f7155d, mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.f7165m = bVar;
        m36948b(str, iVar);
        this.f7165m = null;
        if (!iVar.m36921b()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    /* renamed from: a */
    void m36962a(String str, Bundle bundle, C0855b bVar, final ResultReceiver resultReceiver) {
        C0872i<List<MediaBrowserCompat.MediaItem>> iVar = new C0872i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo36922a(List<MediaBrowserCompat.MediaItem> list) {
                if ((m36918c() & 4) != 0 || list == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray(MediaBrowserServiceCompat.f7156e, (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.f7165m = bVar;
        m36961a(str, bundle, iVar);
        this.f7165m = null;
        if (!iVar.m36921b()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* renamed from: b */
    void m36950b(String str, Bundle bundle, C0855b bVar, final ResultReceiver resultReceiver) {
        C0872i<Bundle> iVar = new C0872i<Bundle>(str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo36922a(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C0872i
            /* renamed from: b */
            void mo36920b(Bundle bundle2) {
                resultReceiver.send(1, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C0872i
            /* renamed from: c */
            void mo36917c(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }
        };
        this.f7165m = bVar;
        m36949b(str, bundle, iVar);
        this.f7165m = null;
        if (!iVar.m36921b()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$a */
    /* loaded from: classes.dex */
    public static final class C0854a {

        /* renamed from: a */
        public static final String f7180a = "android.service.media.extra.RECENT";

        /* renamed from: b */
        public static final String f7181b = "android.service.media.extra.OFFLINE";

        /* renamed from: c */
        public static final String f7182c = "android.service.media.extra.SUGGESTED";
        @Deprecated

        /* renamed from: d */
        public static final String f7183d = "android.service.media.extra.SUGGESTION_KEYWORDS";

        /* renamed from: e */
        private final String f7184e;

        /* renamed from: f */
        private final Bundle f7185f;

        public C0854a(@NonNull String str, @Nullable Bundle bundle) {
            if (str != null) {
                this.f7184e = str;
                this.f7185f = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
        }

        /* renamed from: a */
        public String m36942a() {
            return this.f7184e;
        }

        /* renamed from: b */
        public Bundle m36941b() {
            return this.f7185f;
        }
    }
}
