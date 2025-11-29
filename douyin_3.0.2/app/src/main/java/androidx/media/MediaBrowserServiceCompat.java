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
import androidx.core.p029h.Pair;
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
    static final String f5709a = "MBServiceCompat";

    /* renamed from: b */
    static final boolean f5710b = Log.isLoggable(f5709a, 3);

    /* renamed from: c */
    public static final String f5711c = "android.media.browse.MediaBrowserService";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: d */
    public static final String f5712d = "media_item";
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: e */
    public static final String f5713e = "search_results";

    /* renamed from: f */
    static final int f5714f = 1;

    /* renamed from: g */
    static final int f5715g = 2;

    /* renamed from: h */
    static final int f5716h = 4;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: i */
    public static final int f5717i = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: j */
    public static final int f5718j = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY})

    /* renamed from: k */
    public static final int f5719k = 1;

    /* renamed from: p */
    private static final float f5720p = 1.0E-5f;

    /* renamed from: m */
    C0729b f5722m;

    /* renamed from: o */
    MediaSessionCompat.Token f5724o;

    /* renamed from: q */
    private AbstractC0731c f5725q;

    /* renamed from: l */
    final ArrayMap<IBinder, C0729b> f5721l = new ArrayMap<>();

    /* renamed from: n */
    final HandlerC0759m f5723n = new HandlerC0759m();

    /* renamed from: androidx.media.MediaBrowserServiceCompat$c */
    /* loaded from: classes.dex */
    interface AbstractC0731c {
        /* renamed from: a */
        IBinder mo33234a(Intent intent);

        /* renamed from: a */
        void mo33235a();

        /* renamed from: a */
        void mo33233a(MediaSessionCompat.Token token);

        /* renamed from: a */
        void mo33231a(MediaSessionManager.C0778b bVar, String str, Bundle bundle);

        /* renamed from: a */
        void mo33230a(String str, Bundle bundle);

        /* renamed from: b */
        Bundle mo33229b();

        /* renamed from: c */
        MediaSessionManager.C0778b mo33228c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.media.MediaBrowserServiceCompat$k */
    /* loaded from: classes.dex */
    public interface AbstractC0757k {
        /* renamed from: a */
        IBinder mo33207a();

        /* renamed from: a */
        void mo33205a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        /* renamed from: a */
        void mo33204a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        /* renamed from: b */
        void mo33203b() throws RemoteException;
    }

    @Nullable
    /* renamed from: a */
    public abstract C0728a m33266a(@NonNull String str, int i, @Nullable Bundle bundle);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m33268a(String str) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m33265a(String str, Bundle bundle) {
    }

    /* renamed from: a */
    public abstract void m33258a(@NonNull String str, @NonNull C0746i<List<MediaBrowserCompat.MediaItem>> iVar);

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$h */
    /* loaded from: classes.dex */
    class C0742h implements AbstractC0731c {

        /* renamed from: b */
        private Messenger f5776b;

        C0742h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33235a() {
            this.f5776b = new Messenger(MediaBrowserServiceCompat.this.f5723n);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public IBinder mo33234a(Intent intent) {
            if (MediaBrowserServiceCompat.f5711c.equals(intent.getAction())) {
                return this.f5776b.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33233a(final MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.1
                @Override // java.lang.Runnable
                public void run() {
                    Iterator<C0729b> it = MediaBrowserServiceCompat.this.f5721l.values().iterator();
                    while (it.hasNext()) {
                        C0729b next = it.next();
                        try {
                            next.f5748f.mo33205a(next.f5750h.m33244a(), token, next.f5750h.m33243b());
                        } catch (RemoteException unused) {
                            Log.w(MediaBrowserServiceCompat.f5709a, "Connection for " + next.f5743a + " is no longer valid.");
                            it.remove();
                        }
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33230a(@NonNull final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.2
                @Override // java.lang.Runnable
                public void run() {
                    for (IBinder iBinder : MediaBrowserServiceCompat.this.f5721l.keySet()) {
                        ArrayMap<IBinder, C0729b> aVar = MediaBrowserServiceCompat.this.f5721l;
                        C0742h.this.m33232a(aVar.get(iBinder), str, bundle);
                    }
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33231a(@NonNull final MediaSessionManager.C0778b bVar, @NonNull final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.h.3
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceCompat.this.f5721l.size(); i++) {
                        C0729b c = MediaBrowserServiceCompat.this.f5721l.m37277c(i);
                        if (c.f5746d.equals(bVar)) {
                            C0742h.this.m33232a(c, str, bundle);
                            return;
                        }
                    }
                }
            });
        }

        /* renamed from: a */
        void m33232a(C0729b bVar, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = bVar.f5749g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> fVar : list) {
                    if (MediaBrowserCompatUtils.m33165b(bundle, fVar.f3498b)) {
                        MediaBrowserServiceCompat.this.m33262a(str, bVar, fVar.f3498b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: b */
        public Bundle mo33229b() {
            if (MediaBrowserServiceCompat.this.f5722m == null) {
                throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (MediaBrowserServiceCompat.this.f5722m.f5747e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f5722m.f5747e);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: c */
        public MediaSessionManager.C0778b mo33228c() {
            if (MediaBrowserServiceCompat.this.f5722m != null) {
                return MediaBrowserServiceCompat.this.f5722m.f5746d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    @RequiresApi(21)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$d */
    /* loaded from: classes.dex */
    class C0732d implements AbstractC0731c, MediaBrowserServiceCompatApi21.AbstractC0771d {

        /* renamed from: a */
        final List<Bundle> f5753a = new ArrayList();

        /* renamed from: b */
        Object f5754b;

        /* renamed from: c */
        Messenger f5755c;

        C0732d() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33235a() {
            this.f5754b = MediaBrowserServiceCompatApi21.m33164a((Context) MediaBrowserServiceCompat.this, (MediaBrowserServiceCompatApi21.AbstractC0771d) this);
            MediaBrowserServiceCompatApi21.m33163a(this.f5754b);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public IBinder mo33234a(Intent intent) {
            return MediaBrowserServiceCompatApi21.m33162a(this.f5754b, intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33233a(final MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.1
                @Override // java.lang.Runnable
                public void run() {
                    if (!C0732d.this.f5753a.isEmpty()) {
                        IMediaSession extraBinder = token.getExtraBinder();
                        if (extraBinder != null) {
                            for (Bundle bundle : C0732d.this.f5753a) {
                                BundleCompat.m36137a(bundle, MediaBrowserProtocol.f5886s, extraBinder.asBinder());
                            }
                        }
                        C0732d.this.f5753a.clear();
                    }
                    MediaBrowserServiceCompatApi21.m33161a(C0732d.this.f5754b, token.getToken());
                }
            });
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33230a(String str, Bundle bundle) {
            mo33237b(str, bundle);
            m33240c(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33231a(MediaSessionManager.C0778b bVar, String str, Bundle bundle) {
            m33241b(bVar, str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.AbstractC0771d
        /* renamed from: a */
        public MediaBrowserServiceCompatApi21.C0768a mo33156a(String str, int i, Bundle bundle) {
            Bundle bundle2;
            IBinder iBinder;
            if (bundle == null || bundle.getInt(MediaBrowserProtocol.f5883p, 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove(MediaBrowserProtocol.f5883p);
                this.f5755c = new Messenger(MediaBrowserServiceCompat.this.f5723n);
                bundle2 = new Bundle();
                bundle2.putInt(MediaBrowserProtocol.f5884q, 2);
                BundleCompat.m36137a(bundle2, MediaBrowserProtocol.f5885r, this.f5755c.getBinder());
                if (MediaBrowserServiceCompat.this.f5724o != null) {
                    IMediaSession extraBinder = MediaBrowserServiceCompat.this.f5724o.getExtraBinder();
                    if (extraBinder == null) {
                        iBinder = null;
                    } else {
                        iBinder = extraBinder.asBinder();
                    }
                    BundleCompat.m36137a(bundle2, MediaBrowserProtocol.f5886s, iBinder);
                } else {
                    this.f5753a.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f5722m = new C0729b(str, -1, i, bundle, null);
            C0728a a = MediaBrowserServiceCompat.this.m33266a(str, i, bundle);
            MediaBrowserServiceCompat.this.f5722m = null;
            if (a == null) {
                return null;
            }
            if (bundle2 == null) {
                bundle2 = a.m33243b();
            } else if (a.m33243b() != null) {
                bundle2.putAll(a.m33243b());
            }
            return new MediaBrowserServiceCompatApi21.C0768a(a.m33244a(), bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi21.AbstractC0771d
        /* renamed from: a */
        public void mo33155a(String str, final MediaBrowserServiceCompatApi21.C0770c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.m33258a(str, new C0746i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.d.2
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo33224a(List<MediaBrowserCompat.MediaItem> list) {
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
                    cVar.m33158a((MediaBrowserServiceCompatApi21.C0770c) arrayList);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0746i
                /* renamed from: a */
                public void mo33227a() {
                    cVar.m33159a();
                }
            });
        }

        /* renamed from: b */
        void mo33237b(String str, Bundle bundle) {
            MediaBrowserServiceCompatApi21.m33160a(this.f5754b, str);
        }

        /* renamed from: c */
        void m33240c(final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.3
                @Override // java.lang.Runnable
                public void run() {
                    for (IBinder iBinder : MediaBrowserServiceCompat.this.f5721l.keySet()) {
                        ArrayMap<IBinder, C0729b> aVar = MediaBrowserServiceCompat.this.f5721l;
                        C0732d.this.m33242a(aVar.get(iBinder), str, bundle);
                    }
                }
            });
        }

        /* renamed from: b */
        void m33241b(final MediaSessionManager.C0778b bVar, final String str, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.d.4
                @Override // java.lang.Runnable
                public void run() {
                    for (int i = 0; i < MediaBrowserServiceCompat.this.f5721l.size(); i++) {
                        C0729b c = MediaBrowserServiceCompat.this.f5721l.m37277c(i);
                        if (c.f5746d.equals(bVar)) {
                            C0732d.this.m33242a(c, str, bundle);
                        }
                    }
                }
            });
        }

        /* renamed from: a */
        void m33242a(C0729b bVar, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = bVar.f5749g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> fVar : list) {
                    if (MediaBrowserCompatUtils.m33165b(bundle, fVar.f3498b)) {
                        MediaBrowserServiceCompat.this.m33262a(str, bVar, fVar.f3498b, bundle);
                    }
                }
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: b */
        public Bundle mo33229b() {
            if (this.f5755c == null) {
                return null;
            }
            if (MediaBrowserServiceCompat.this.f5722m == null) {
                throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
            } else if (MediaBrowserServiceCompat.this.f5722m.f5747e == null) {
                return null;
            } else {
                return new Bundle(MediaBrowserServiceCompat.this.f5722m.f5747e);
            }
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: c */
        public MediaSessionManager.C0778b mo33228c() {
            if (MediaBrowserServiceCompat.this.f5722m != null) {
                return MediaBrowserServiceCompat.this.f5722m.f5746d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
    }

    @RequiresApi(23)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$e */
    /* loaded from: classes.dex */
    class C0737e extends C0732d implements MediaBrowserServiceCompatApi23.AbstractC0773b {
        C0737e() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0732d, androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33235a() {
            this.f5754b = MediaBrowserServiceCompatApi23.m33154a(MediaBrowserServiceCompat.this, this);
            MediaBrowserServiceCompatApi21.m33163a(this.f5754b);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi23.AbstractC0773b
        /* renamed from: b */
        public void mo33153b(String str, final MediaBrowserServiceCompatApi21.C0770c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.m33250b(str, new C0746i<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.e.1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo33224a(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        cVar.m33158a((MediaBrowserServiceCompatApi21.C0770c) null);
                        return;
                    }
                    Parcel obtain = Parcel.obtain();
                    mediaItem.writeToParcel(obtain, 0);
                    cVar.m33158a((MediaBrowserServiceCompatApi21.C0770c) obtain);
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0746i
                /* renamed from: a */
                public void mo33227a() {
                    cVar.m33159a();
                }
            });
        }
    }

    @RequiresApi(26)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$f */
    /* loaded from: classes.dex */
    class C0739f extends C0737e implements MediaBrowserServiceCompatApi26.AbstractC0776c {
        C0739f() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0737e, androidx.media.MediaBrowserServiceCompat.C0732d, androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: a */
        public void mo33235a() {
            this.f5754b = MediaBrowserServiceCompatApi26.m33152a(MediaBrowserServiceCompat.this, this);
            MediaBrowserServiceCompatApi21.m33163a(this.f5754b);
        }

        @Override // androidx.media.MediaBrowserServiceCompatApi26.AbstractC0776c
        /* renamed from: a */
        public void mo33146a(String str, final MediaBrowserServiceCompatApi26.C0775b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.m33257a(str, new C0746i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.f.1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo33224a(List<MediaBrowserCompat.MediaItem> list) {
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
                    bVar.m33147a(arrayList, m33220c());
                }

                @Override // androidx.media.MediaBrowserServiceCompat.C0746i
                /* renamed from: a */
                public void mo33227a() {
                    bVar.m33149a();
                }
            }, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0732d, androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: b */
        public Bundle mo33229b() {
            if (MediaBrowserServiceCompat.this.f5722m == null) {
                return MediaBrowserServiceCompatApi26.m33151a(this.f5754b);
            }
            if (MediaBrowserServiceCompat.this.f5722m.f5747e == null) {
                return null;
            }
            return new Bundle(MediaBrowserServiceCompat.this.f5722m.f5747e);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0732d
        /* renamed from: b */
        void mo33237b(String str, Bundle bundle) {
            if (bundle != null) {
                MediaBrowserServiceCompatApi26.m33150a(this.f5754b, str, bundle);
            } else {
                super.mo33237b(str, bundle);
            }
        }
    }

    @RequiresApi(28)
    /* renamed from: androidx.media.MediaBrowserServiceCompat$g */
    /* loaded from: classes.dex */
    class C0741g extends C0739f {
        C0741g() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.C0732d, androidx.media.MediaBrowserServiceCompat.AbstractC0731c
        /* renamed from: c */
        public MediaSessionManager.C0778b mo33228c() {
            if (MediaBrowserServiceCompat.this.f5722m != null) {
                return MediaBrowserServiceCompat.this.f5722m.f5746d;
            }
            return new MediaSessionManager.C0778b(((MediaBrowserService) this.f5754b).getCurrentBrowserInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: androidx.media.MediaBrowserServiceCompat$m */
    /* loaded from: classes.dex */
    public final class HandlerC0759m extends Handler {

        /* renamed from: b */
        private final C0747j f5834b;

        HandlerC0759m() {
            this.f5834b = new C0747j();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(MediaBrowserProtocol.f5878k);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f5834b.m33214a(data.getString(MediaBrowserProtocol.f5876i), data.getInt(MediaBrowserProtocol.f5870c), data.getInt(MediaBrowserProtocol.f5869b), bundle, new C0758l(message.replyTo));
                    return;
                case 2:
                    this.f5834b.m33216a(new C0758l(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle(MediaBrowserProtocol.f5874g);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f5834b.m33212a(data.getString(MediaBrowserProtocol.f5871d), BundleCompat.m36138a(data, MediaBrowserProtocol.f5868a), bundle2, new C0758l(message.replyTo));
                    return;
                case 4:
                    this.f5834b.m33211a(data.getString(MediaBrowserProtocol.f5871d), BundleCompat.m36138a(data, MediaBrowserProtocol.f5868a), new C0758l(message.replyTo));
                    return;
                case 5:
                    this.f5834b.m33210a(data.getString(MediaBrowserProtocol.f5871d), (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f5877j), new C0758l(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle(MediaBrowserProtocol.f5878k);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f5834b.m33215a(new C0758l(message.replyTo), data.getString(MediaBrowserProtocol.f5876i), data.getInt(MediaBrowserProtocol.f5870c), data.getInt(MediaBrowserProtocol.f5869b), bundle3);
                    return;
                case 7:
                    this.f5834b.m33209b(new C0758l(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle(MediaBrowserProtocol.f5879l);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f5834b.m33213a(data.getString(MediaBrowserProtocol.f5880m), bundle4, (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f5877j), new C0758l(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle(MediaBrowserProtocol.f5882o);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f5834b.m33208b(data.getString(MediaBrowserProtocol.f5881n), bundle5, (ResultReceiver) data.getParcelable(MediaBrowserProtocol.f5877j), new C0758l(message.replyTo));
                    return;
                default:
                    Log.w(MediaBrowserServiceCompat.f5709a, "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(MediaBrowserProtocol.f5869b, Binder.getCallingUid());
            data.putInt(MediaBrowserProtocol.f5870c, Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }

        /* renamed from: a */
        public void m33202a(Runnable runnable) {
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
    public class C0729b implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f5743a;

        /* renamed from: b */
        public final int f5744b;

        /* renamed from: c */
        public final int f5745c;

        /* renamed from: d */
        public final MediaSessionManager.C0778b f5746d;

        /* renamed from: e */
        public final Bundle f5747e;

        /* renamed from: f */
        public final AbstractC0757k f5748f;

        /* renamed from: g */
        public final HashMap<String, List<Pair<IBinder, Bundle>>> f5749g = new HashMap<>();

        /* renamed from: h */
        public C0728a f5750h;

        C0729b(String str, int i, int i2, Bundle bundle, AbstractC0757k kVar) {
            this.f5743a = str;
            this.f5744b = i;
            this.f5745c = i2;
            this.f5746d = new MediaSessionManager.C0778b(str, i, i2);
            this.f5747e = bundle;
            this.f5748f = kVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f5723n.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.b.1
                @Override // java.lang.Runnable
                public void run() {
                    MediaBrowserServiceCompat.this.f5721l.remove(C0729b.this.f5748f.mo33207a());
                }
            });
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$i */
    /* loaded from: classes.dex */
    public static class C0746i<T> {

        /* renamed from: a */
        private final Object f5786a;

        /* renamed from: b */
        private boolean f5787b;

        /* renamed from: c */
        private boolean f5788c;

        /* renamed from: d */
        private boolean f5789d;

        /* renamed from: e */
        private boolean f5790e;

        /* renamed from: f */
        private int f5791f;

        /* renamed from: a */
        void mo33224a(T t) {
        }

        C0746i(Object obj) {
            this.f5786a = obj;
        }

        /* renamed from: b */
        public void m33221b(T t) {
            if (this.f5788c || this.f5790e) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f5786a);
            }
            this.f5788c = true;
            mo33224a((C0746i<T>) t);
        }

        /* renamed from: d */
        public void m33218d(Bundle bundle) {
            if (this.f5788c || this.f5790e) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.f5786a);
            }
            m33225a(bundle);
            this.f5789d = true;
            mo33222b(bundle);
        }

        /* renamed from: e */
        public void m33217e(Bundle bundle) {
            if (this.f5788c || this.f5790e) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f5786a);
            }
            this.f5790e = true;
            mo33219c(bundle);
        }

        /* renamed from: a */
        public void mo33227a() {
            if (this.f5787b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f5786a);
            } else if (this.f5788c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f5786a);
            } else if (!this.f5790e) {
                this.f5787b = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f5786a);
            }
        }

        /* renamed from: b */
        boolean m33223b() {
            return this.f5787b || this.f5788c || this.f5790e;
        }

        /* renamed from: a */
        void m33226a(int i) {
            this.f5791f = i;
        }

        /* renamed from: c */
        int m33220c() {
            return this.f5791f;
        }

        /* renamed from: b */
        void mo33222b(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.f5786a);
        }

        /* renamed from: c */
        void mo33219c(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f5786a);
        }

        /* renamed from: a */
        private void m33225a(Bundle bundle) {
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
    private class C0747j {
        C0747j() {
        }

        /* renamed from: a */
        public void m33214a(final String str, final int i, final int i2, final Bundle bundle, final AbstractC0757k kVar) {
            if (MediaBrowserServiceCompat.this.m33267a(str, i2)) {
                MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IBinder a = kVar.mo33207a();
                        MediaBrowserServiceCompat.this.f5721l.remove(a);
                        C0729b bVar = new C0729b(str, i, i2, bundle, kVar);
                        MediaBrowserServiceCompat.this.f5722m = bVar;
                        bVar.f5750h = MediaBrowserServiceCompat.this.m33266a(str, i2, bundle);
                        MediaBrowserServiceCompat.this.f5722m = null;
                        if (bVar.f5750h == null) {
                            Log.i(MediaBrowserServiceCompat.f5709a, "No root for client " + str + " from service " + getClass().getName());
                            try {
                                kVar.mo33203b();
                            } catch (RemoteException unused) {
                                Log.w(MediaBrowserServiceCompat.f5709a, "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                            }
                        } else {
                            try {
                                MediaBrowserServiceCompat.this.f5721l.put(a, bVar);
                                a.linkToDeath(bVar, 0);
                                if (MediaBrowserServiceCompat.this.f5724o != null) {
                                    kVar.mo33205a(bVar.f5750h.m33244a(), MediaBrowserServiceCompat.this.f5724o, bVar.f5750h.m33243b());
                                }
                            } catch (RemoteException unused2) {
                                Log.w(MediaBrowserServiceCompat.f5709a, "Calling onConnect() failed. Dropping client. pkg=" + str);
                                MediaBrowserServiceCompat.this.f5721l.remove(a);
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i2 + " package=" + str);
        }

        /* renamed from: a */
        public void m33216a(final AbstractC0757k kVar) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.2
                @Override // java.lang.Runnable
                public void run() {
                    C0729b remove = MediaBrowserServiceCompat.this.f5721l.remove(kVar.mo33207a());
                    if (remove != null) {
                        remove.f5748f.mo33207a().unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m33212a(final String str, final IBinder iBinder, final Bundle bundle, final AbstractC0757k kVar) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.3
                @Override // java.lang.Runnable
                public void run() {
                    C0729b bVar = MediaBrowserServiceCompat.this.f5721l.get(kVar.mo33207a());
                    if (bVar == null) {
                        Log.w(MediaBrowserServiceCompat.f5709a, "addSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.m33260a(str, bVar, iBinder, bundle);
                }
            });
        }

        /* renamed from: a */
        public void m33211a(final String str, final IBinder iBinder, final AbstractC0757k kVar) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.4
                @Override // java.lang.Runnable
                public void run() {
                    C0729b bVar = MediaBrowserServiceCompat.this.f5721l.get(kVar.mo33207a());
                    if (bVar == null) {
                        Log.w(MediaBrowserServiceCompat.f5709a, "removeSubscription for callback that isn't registered id=" + str);
                    } else if (!MediaBrowserServiceCompat.this.m33261a(str, bVar, iBinder)) {
                        Log.w(MediaBrowserServiceCompat.f5709a, "removeSubscription called for " + str + " which is not subscribed");
                    }
                }
            });
        }

        /* renamed from: a */
        public void m33210a(final String str, final ResultReceiver resultReceiver, final AbstractC0757k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.5
                    @Override // java.lang.Runnable
                    public void run() {
                        C0729b bVar = MediaBrowserServiceCompat.this.f5721l.get(kVar.mo33207a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f5709a, "getMediaItem for callback that isn't registered id=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m33259a(str, bVar, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m33215a(final AbstractC0757k kVar, final String str, final int i, final int i2, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.6
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = kVar.mo33207a();
                    MediaBrowserServiceCompat.this.f5721l.remove(a);
                    C0729b bVar = new C0729b(str, i, i2, bundle, kVar);
                    MediaBrowserServiceCompat.this.f5721l.put(a, bVar);
                    try {
                        a.linkToDeath(bVar, 0);
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f5709a, "IBinder is already dead.");
                    }
                }
            });
        }

        /* renamed from: b */
        public void m33209b(final AbstractC0757k kVar) {
            MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder a = kVar.mo33207a();
                    C0729b remove = MediaBrowserServiceCompat.this.f5721l.remove(a);
                    if (remove != null) {
                        a.unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m33213a(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final AbstractC0757k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.8
                    @Override // java.lang.Runnable
                    public void run() {
                        C0729b bVar = MediaBrowserServiceCompat.this.f5721l.get(kVar.mo33207a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f5709a, "search for callback that isn't registered query=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m33264a(str, bundle, bVar, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: b */
        public void m33208b(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final AbstractC0757k kVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f5723n.m33202a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.j.9
                    @Override // java.lang.Runnable
                    public void run() {
                        C0729b bVar = MediaBrowserServiceCompat.this.f5721l.get(kVar.mo33207a());
                        if (bVar == null) {
                            Log.w(MediaBrowserServiceCompat.f5709a, "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m33252b(str, bundle, bVar, resultReceiver);
                    }
                });
            }
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$l */
    /* loaded from: classes.dex */
    private static class C0758l implements AbstractC0757k {

        /* renamed from: a */
        final Messenger f5832a;

        C0758l(Messenger messenger) {
            this.f5832a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0757k
        /* renamed from: a */
        public IBinder mo33207a() {
            return this.f5832a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0757k
        /* renamed from: a */
        public void mo33205a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(MediaBrowserProtocol.f5884q, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(MediaBrowserProtocol.f5871d, str);
            bundle2.putParcelable(MediaBrowserProtocol.f5873f, token);
            bundle2.putBundle(MediaBrowserProtocol.f5878k, bundle);
            m33206a(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0757k
        /* renamed from: b */
        public void mo33203b() throws RemoteException {
            m33206a(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.AbstractC0757k
        /* renamed from: a */
        public void mo33204a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString(MediaBrowserProtocol.f5871d, str);
            bundle3.putBundle(MediaBrowserProtocol.f5874g, bundle);
            bundle3.putBundle(MediaBrowserProtocol.f5875h, bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList(MediaBrowserProtocol.f5872e, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m33206a(3, bundle3);
        }

        /* renamed from: a */
        private void m33206a(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f5832a.send(obtain);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* renamed from: a */
    public void m33271a(Context context) {
        attachBaseContext(context);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5725q = new C0741g();
        } else if (Build.VERSION.SDK_INT >= 26) {
            this.f5725q = new C0739f();
        } else if (Build.VERSION.SDK_INT >= 23) {
            this.f5725q = new C0737e();
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f5725q = new C0732d();
        } else {
            this.f5725q = new C0742h();
        }
        this.f5725q.mo33235a();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f5725q.mo33234a(intent);
    }

    /* renamed from: a */
    public void m33257a(@NonNull String str, @NonNull C0746i<List<MediaBrowserCompat.MediaItem>> iVar, @NonNull Bundle bundle) {
        iVar.m33226a(1);
        m33258a(str, iVar);
    }

    /* renamed from: b */
    public void m33250b(String str, @NonNull C0746i<MediaBrowserCompat.MediaItem> iVar) {
        iVar.m33226a(2);
        iVar.m33221b((C0746i<MediaBrowserCompat.MediaItem>) null);
    }

    /* renamed from: a */
    public void m33263a(@NonNull String str, Bundle bundle, @NonNull C0746i<List<MediaBrowserCompat.MediaItem>> iVar) {
        iVar.m33226a(4);
        iVar.m33221b((C0746i<List<MediaBrowserCompat.MediaItem>>) null);
    }

    /* renamed from: b */
    public void m33251b(@NonNull String str, Bundle bundle, @NonNull C0746i<Bundle> iVar) {
        iVar.m33217e(null);
    }

    /* renamed from: a */
    public void m33270a(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        } else if (this.f5724o == null) {
            this.f5724o = token;
            this.f5725q.mo33233a(token);
        } else {
            throw new IllegalStateException("The session token has already been set.");
        }
    }

    @Nullable
    /* renamed from: a */
    public MediaSessionCompat.Token m33272a() {
        return this.f5724o;
    }

    /* renamed from: b */
    public final Bundle m33255b() {
        return this.f5725q.mo33229b();
    }

    @NonNull
    /* renamed from: c */
    public final MediaSessionManager.C0778b m33249c() {
        return this.f5725q.mo33228c();
    }

    /* renamed from: b */
    public void m33254b(@NonNull String str) {
        if (str != null) {
            this.f5725q.mo33230a(str, null);
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    /* renamed from: b */
    public void m33253b(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f5725q.mo33230a(str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m33269a(@NonNull MediaSessionManager.C0778b bVar, @NonNull String str, @NonNull Bundle bundle) {
        if (bVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        } else if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.f5725q.mo33231a(bVar, str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    /* renamed from: a */
    boolean m33267a(String str, int i) {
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
    void m33260a(String str, C0729b bVar, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> list = bVar.f5749g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> fVar : list) {
            if (iBinder == fVar.f3497a && MediaBrowserCompatUtils.m33166a(bundle, fVar.f3498b)) {
                return;
            }
        }
        list.add(new Pair<>(iBinder, bundle));
        bVar.f5749g.put(str, list);
        m33262a(str, bVar, bundle, (Bundle) null);
        this.f5722m = bVar;
        m33265a(str, bundle);
        this.f5722m = null;
    }

    /* renamed from: a */
    boolean m33261a(String str, C0729b bVar, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (bVar.f5749g.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<Pair<IBinder, Bundle>> list = bVar.f5749g.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f3497a) {
                        it.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    bVar.f5749g.remove(str);
                }
            }
            return z2;
        } finally {
            this.f5722m = bVar;
            m33268a(str);
            this.f5722m = null;
        }
    }

    /* renamed from: a */
    void m33262a(final String str, final C0729b bVar, final Bundle bundle, final Bundle bundle2) {
        C0746i<List<MediaBrowserCompat.MediaItem>> iVar = new C0746i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo33224a(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.f5721l.get(bVar.f5748f.mo33207a()) == bVar) {
                    if ((m33220c() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m33256a(list, bundle);
                    }
                    try {
                        bVar.f5748f.mo33204a(str, list, bundle, bundle2);
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.f5709a, "Calling onLoadChildren() failed for id=" + str + " package=" + bVar.f5743a);
                    }
                } else if (MediaBrowserServiceCompat.f5710b) {
                    Log.d(MediaBrowserServiceCompat.f5709a, "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + bVar.f5743a + " id=" + str);
                }
            }
        };
        this.f5722m = bVar;
        if (bundle == null) {
            m33258a(str, iVar);
        } else {
            m33257a(str, iVar, bundle);
        }
        this.f5722m = null;
        if (!iVar.m33223b()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + bVar.f5743a + " id=" + str);
        }
    }

    /* renamed from: a */
    List<MediaBrowserCompat.MediaItem> m33256a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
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
    void m33259a(String str, C0729b bVar, final ResultReceiver resultReceiver) {
        C0746i<MediaBrowserCompat.MediaItem> iVar = new C0746i<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo33224a(MediaBrowserCompat.MediaItem mediaItem) {
                if ((m33220c() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable(MediaBrowserServiceCompat.f5712d, mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.f5722m = bVar;
        m33250b(str, iVar);
        this.f5722m = null;
        if (!iVar.m33223b()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    /* renamed from: a */
    void m33264a(String str, Bundle bundle, C0729b bVar, final ResultReceiver resultReceiver) {
        C0746i<List<MediaBrowserCompat.MediaItem>> iVar = new C0746i<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo33224a(List<MediaBrowserCompat.MediaItem> list) {
                if ((m33220c() & 4) != 0 || list == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray(MediaBrowserServiceCompat.f5713e, (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.f5722m = bVar;
        m33263a(str, bundle, iVar);
        this.f5722m = null;
        if (!iVar.m33223b()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* renamed from: b */
    void m33252b(String str, Bundle bundle, C0729b bVar, final ResultReceiver resultReceiver) {
        C0746i<Bundle> iVar = new C0746i<Bundle>(str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo33224a(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C0746i
            /* renamed from: b */
            void mo33222b(Bundle bundle2) {
                resultReceiver.send(1, bundle2);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.C0746i
            /* renamed from: c */
            void mo33219c(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }
        };
        this.f5722m = bVar;
        m33251b(str, bundle, iVar);
        this.f5722m = null;
        if (!iVar.m33223b()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }

    /* renamed from: androidx.media.MediaBrowserServiceCompat$a */
    /* loaded from: classes.dex */
    public static final class C0728a {

        /* renamed from: a */
        public static final String f5737a = "android.service.media.extra.RECENT";

        /* renamed from: b */
        public static final String f5738b = "android.service.media.extra.OFFLINE";

        /* renamed from: c */
        public static final String f5739c = "android.service.media.extra.SUGGESTED";
        @Deprecated

        /* renamed from: d */
        public static final String f5740d = "android.service.media.extra.SUGGESTION_KEYWORDS";

        /* renamed from: e */
        private final String f5741e;

        /* renamed from: f */
        private final Bundle f5742f;

        public C0728a(@NonNull String str, @Nullable Bundle bundle) {
            if (str != null) {
                this.f5741e = str;
                this.f5742f = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
        }

        /* renamed from: a */
        public String m33244a() {
            return this.f5741e;
        }

        /* renamed from: b */
        public Bundle m33243b() {
            return this.f5742f;
        }
    }
}
