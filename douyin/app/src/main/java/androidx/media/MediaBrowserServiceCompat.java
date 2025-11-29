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
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.media.session.IMediaSession;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media.f;
import androidx.media.g;
import androidx.media.h;
import androidx.media.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class MediaBrowserServiceCompat extends Service {
    static final int A0 = 2;
    static final int B0 = 4;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int C0 = -1;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int D0 = 0;
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final int E0 = 1;
    static final String t0 = "MBServiceCompat";
    static final boolean u0 = Log.isLoggable(t0, 3);
    private static final float v0 = 1.0E-5f;
    public static final String w0 = "android.media.browse.MediaBrowserService";
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String x0 = "media_item";
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final String y0 = "search_results";
    static final int z0 = 1;
    private g o0;
    f q0;
    MediaSessionCompat.Token s0;
    final b.b.a<IBinder, f> p0 = new b.b.a<>();
    final q r0 = new q();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class a extends m<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ f g;
        final /* synthetic */ String h;
        final /* synthetic */ Bundle i;
        final /* synthetic */ Bundle j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Object obj, f fVar, String str, Bundle bundle, Bundle bundle2) {
            super(obj);
            this.g = fVar;
            this.h = str;
            this.i = bundle;
            this.j = bundle2;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<MediaBrowserCompat.MediaItem> list) {
            if (MediaBrowserServiceCompat.this.p0.get(this.g.f.asBinder()) == this.g) {
                if ((b() & 1) != 0) {
                    list = MediaBrowserServiceCompat.this.a(list, this.i);
                }
                try {
                    this.g.f.a(this.h, list, this.i, this.j);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.t0, "Calling onLoadChildren() failed for id=" + this.h + " package=" + this.g.f1453a);
                }
            } else if (MediaBrowserServiceCompat.u0) {
                Log.d(MediaBrowserServiceCompat.t0, "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + this.g.f1453a + " id=" + this.h);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends m<MediaBrowserCompat.MediaItem> {
        final /* synthetic */ ResultReceiver g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.g = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(MediaBrowserCompat.MediaItem mediaItem) {
            if ((b() & 2) != 0) {
                this.g.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelable(MediaBrowserServiceCompat.x0, mediaItem);
            this.g.send(0, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends m<List<MediaBrowserCompat.MediaItem>> {
        final /* synthetic */ ResultReceiver g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.g = resultReceiver;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(List<MediaBrowserCompat.MediaItem> list) {
            if ((b() & 4) != 0 || list == null) {
                this.g.send(-1, null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putParcelableArray(MediaBrowserServiceCompat.y0, (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
            this.g.send(0, bundle);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class d extends m<Bundle> {
        final /* synthetic */ ResultReceiver g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(Object obj, ResultReceiver resultReceiver) {
            super(obj);
            this.g = resultReceiver;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.m
        void b(Bundle bundle) {
            this.g.send(1, bundle);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: e */
        public void a(Bundle bundle) {
            this.g.send(0, bundle);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.media.MediaBrowserServiceCompat.m
        void a(Bundle bundle) {
            this.g.send(-1, bundle);
        }
    }

    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: c  reason: collision with root package name */
        public static final String f1449c = "android.service.media.extra.RECENT";

        /* renamed from: d  reason: collision with root package name */
        public static final String f1450d = "android.service.media.extra.OFFLINE";
        public static final String e = "android.service.media.extra.SUGGESTED";
        @Deprecated
        public static final String f = "android.service.media.extra.SUGGESTION_KEYWORDS";

        /* renamed from: a  reason: collision with root package name */
        private final String f1451a;

        /* renamed from: b  reason: collision with root package name */
        private final Bundle f1452b;

        public e(@NonNull String str, @Nullable Bundle bundle) {
            if (str != null) {
                this.f1451a = str;
                this.f1452b = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead.");
        }

        public Bundle a() {
            return this.f1452b;
        }

        public String b() {
            return this.f1451a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class f implements IBinder.DeathRecipient {

        /* renamed from: a  reason: collision with root package name */
        public final String f1453a;

        /* renamed from: b  reason: collision with root package name */
        public final int f1454b;

        /* renamed from: c  reason: collision with root package name */
        public final int f1455c;

        /* renamed from: d  reason: collision with root package name */
        public final i.b f1456d;
        public final Bundle e;
        public final o f;
        public final HashMap<String, List<androidx.core.i.f<IBinder, Bundle>>> g = new HashMap<>();
        public e h;

        /* loaded from: classes.dex */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = f.this;
                MediaBrowserServiceCompat.this.p0.remove(fVar.f.asBinder());
            }
        }

        f(String str, int i, int i2, Bundle bundle, o oVar) {
            this.f1453a = str;
            this.f1454b = i;
            this.f1455c = i2;
            this.f1456d = new i.b(str, i, i2);
            this.e = bundle;
            this.f = oVar;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.r0.post(new a());
        }
    }

    /* loaded from: classes.dex */
    interface g {
        IBinder a(Intent intent);

        void a();

        void a(MediaSessionCompat.Token token);

        void a(i.b bVar, String str, Bundle bundle);

        void a(String str, Bundle bundle);

        Bundle b();

        i.b c();
    }

    @RequiresApi(21)
    /* loaded from: classes.dex */
    class h implements g, f.d {

        /* renamed from: a  reason: collision with root package name */
        final List<Bundle> f1457a = new ArrayList();

        /* renamed from: b  reason: collision with root package name */
        Object f1458b;

        /* renamed from: c  reason: collision with root package name */
        Messenger f1459c;

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ MediaSessionCompat.Token o0;

            a(MediaSessionCompat.Token token) {
                this.o0 = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (!h.this.f1457a.isEmpty()) {
                    IMediaSession extraBinder = this.o0.getExtraBinder();
                    if (extraBinder != null) {
                        for (Bundle bundle : h.this.f1457a) {
                            androidx.core.app.i.a(bundle, androidx.media.e.s, extraBinder.asBinder());
                        }
                    }
                    h.this.f1457a.clear();
                }
                androidx.media.f.a(h.this.f1458b, this.o0.getToken());
            }
        }

        /* loaded from: classes.dex */
        class b extends m<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ f.c g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(Object obj, f.c cVar) {
                super(obj);
                this.g = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public void a(List<MediaBrowserCompat.MediaItem> list) {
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
                this.g.a((f.c) arrayList);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void a() {
                this.g.a();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            final /* synthetic */ String o0;
            final /* synthetic */ Bundle p0;

            c(String str, Bundle bundle) {
                this.o0 = str;
                this.p0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.p0.keySet()) {
                    b.b.a<IBinder, f> aVar = MediaBrowserServiceCompat.this.p0;
                    h.this.a(aVar.get(iBinder), this.o0, this.p0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements Runnable {
            final /* synthetic */ i.b o0;
            final /* synthetic */ String p0;
            final /* synthetic */ Bundle q0;

            d(i.b bVar, String str, Bundle bundle) {
                this.o0 = bVar;
                this.p0 = str;
                this.q0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.p0.size(); i++) {
                    f d2 = MediaBrowserServiceCompat.this.p0.d(i);
                    if (d2.f1456d.equals(this.o0)) {
                        h.this.a(d2, this.p0, this.q0);
                    }
                }
            }
        }

        h() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            this.f1458b = androidx.media.f.a((Context) MediaBrowserServiceCompat.this, (f.d) this);
            androidx.media.f.a(this.f1458b);
        }

        @Override // androidx.media.f.d
        public void b(String str, f.c<List<Parcel>> cVar) {
            MediaBrowserServiceCompat.this.a(str, new b(str, cVar));
        }

        void c(String str, Bundle bundle) {
            androidx.media.f.a(this.f1458b, str);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public i.b c() {
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar != null) {
                return fVar.f1456d;
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder a(Intent intent) {
            return androidx.media.f.a(this.f1458b, intent);
        }

        void b(String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.r0.post(new c(str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.r0.a(new a(token));
        }

        void b(i.b bVar, String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.r0.post(new d(bVar, str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(String str, Bundle bundle) {
            c(str, bundle);
            b(str, bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle b() {
            if (this.f1459c == null) {
                return null;
            }
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar != null) {
                Bundle bundle = fVar.e;
                if (bundle == null) {
                    return null;
                }
                return new Bundle(bundle);
            }
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(i.b bVar, String str, Bundle bundle) {
            b(bVar, str, bundle);
        }

        @Override // androidx.media.f.d
        public f.a a(String str, int i, Bundle bundle) {
            Bundle bundle2;
            IBinder iBinder;
            if (bundle == null || bundle.getInt(androidx.media.e.p, 0) == 0) {
                bundle2 = null;
            } else {
                bundle.remove(androidx.media.e.p);
                this.f1459c = new Messenger(MediaBrowserServiceCompat.this.r0);
                bundle2 = new Bundle();
                bundle2.putInt(androidx.media.e.q, 2);
                androidx.core.app.i.a(bundle2, androidx.media.e.r, this.f1459c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.s0;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    if (extraBinder == null) {
                        iBinder = null;
                    } else {
                        iBinder = extraBinder.asBinder();
                    }
                    androidx.core.app.i.a(bundle2, androidx.media.e.s, iBinder);
                } else {
                    this.f1457a.add(bundle2);
                }
            }
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.q0 = new f(str, -1, i, bundle, null);
            e a2 = MediaBrowserServiceCompat.this.a(str, i, bundle);
            MediaBrowserServiceCompat.this.q0 = null;
            if (a2 == null) {
                return null;
            }
            if (bundle2 == null) {
                bundle2 = a2.a();
            } else if (a2.a() != null) {
                bundle2.putAll(a2.a());
            }
            return new f.a(a2.b(), bundle2);
        }

        void a(f fVar, String str, Bundle bundle) {
            List<androidx.core.i.f<IBinder, Bundle>> list = fVar.g.get(str);
            if (list != null) {
                for (androidx.core.i.f<IBinder, Bundle> fVar2 : list) {
                    if (androidx.media.d.b(bundle, fVar2.f973b)) {
                        MediaBrowserServiceCompat.this.a(str, fVar, fVar2.f973b, bundle);
                    }
                }
            }
        }
    }

    @RequiresApi(28)
    /* loaded from: classes.dex */
    class k extends j {
        k() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public i.b c() {
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar != null) {
                return fVar.f1456d;
            }
            return new i.b(((MediaBrowserService) this.f1458b).getCurrentBrowserInfo());
        }
    }

    /* loaded from: classes.dex */
    class l implements g {

        /* renamed from: a  reason: collision with root package name */
        private Messenger f1461a;

        /* loaded from: classes.dex */
        class a implements Runnable {
            final /* synthetic */ MediaSessionCompat.Token o0;

            a(MediaSessionCompat.Token token) {
                this.o0 = token;
            }

            @Override // java.lang.Runnable
            public void run() {
                Iterator<f> it = MediaBrowserServiceCompat.this.p0.values().iterator();
                while (it.hasNext()) {
                    f next = it.next();
                    try {
                        next.f.a(next.h.b(), this.o0, next.h.a());
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.t0, "Connection for " + next.f1453a + " is no longer valid.");
                        it.remove();
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        class b implements Runnable {
            final /* synthetic */ String o0;
            final /* synthetic */ Bundle p0;

            b(String str, Bundle bundle) {
                this.o0 = str;
                this.p0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.p0.keySet()) {
                    b.b.a<IBinder, f> aVar = MediaBrowserServiceCompat.this.p0;
                    l.this.a(aVar.get(iBinder), this.o0, this.p0);
                }
            }
        }

        /* loaded from: classes.dex */
        class c implements Runnable {
            final /* synthetic */ i.b o0;
            final /* synthetic */ String p0;
            final /* synthetic */ Bundle q0;

            c(i.b bVar, String str, Bundle bundle) {
                this.o0 = bVar;
                this.p0 = str;
                this.q0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.p0.size(); i++) {
                    f d2 = MediaBrowserServiceCompat.this.p0.d(i);
                    if (d2.f1456d.equals(this.o0)) {
                        l.this.a(d2, this.p0, this.q0);
                        return;
                    }
                }
            }
        }

        l() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            this.f1461a = new Messenger(MediaBrowserServiceCompat.this.r0);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public Bundle b() {
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar != null) {
                Bundle bundle = fVar.e;
                if (bundle == null) {
                    return null;
                }
                return new Bundle(bundle);
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public i.b c() {
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar != null) {
                return fVar.f1456d;
            }
            throw new IllegalStateException("This should be called inside of onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public IBinder a(Intent intent) {
            if (MediaBrowserServiceCompat.w0.equals(intent.getAction())) {
                return this.f1461a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(MediaSessionCompat.Token token) {
            MediaBrowserServiceCompat.this.r0.post(new a(token));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(@NonNull String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.r0.post(new b(str, bundle));
        }

        @Override // androidx.media.MediaBrowserServiceCompat.g
        public void a(@NonNull i.b bVar, @NonNull String str, Bundle bundle) {
            MediaBrowserServiceCompat.this.r0.post(new c(bVar, str, bundle));
        }

        void a(f fVar, String str, Bundle bundle) {
            List<androidx.core.i.f<IBinder, Bundle>> list = fVar.g.get(str);
            if (list != null) {
                for (androidx.core.i.f<IBinder, Bundle> fVar2 : list) {
                    if (androidx.media.d.b(bundle, fVar2.f973b)) {
                        MediaBrowserServiceCompat.this.a(str, fVar, fVar2.f973b, bundle);
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    private class n {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class a implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ int q0;
            final /* synthetic */ int r0;
            final /* synthetic */ Bundle s0;

            a(o oVar, String str, int i, int i2, Bundle bundle) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = i;
                this.r0 = i2;
                this.s0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder asBinder = this.o0.asBinder();
                MediaBrowserServiceCompat.this.p0.remove(asBinder);
                f fVar = new f(this.p0, this.q0, this.r0, this.s0, this.o0);
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.q0 = fVar;
                fVar.h = mediaBrowserServiceCompat.a(this.p0, this.r0, this.s0);
                MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat2.q0 = null;
                if (fVar.h == null) {
                    Log.i(MediaBrowserServiceCompat.t0, "No root for client " + this.p0 + " from service " + a.class.getName());
                    try {
                        this.o0.a();
                    } catch (RemoteException unused) {
                        Log.w(MediaBrowserServiceCompat.t0, "Calling onConnectFailed() failed. Ignoring. pkg=" + this.p0);
                    }
                } else {
                    try {
                        mediaBrowserServiceCompat2.p0.put(asBinder, fVar);
                        asBinder.linkToDeath(fVar, 0);
                        if (MediaBrowserServiceCompat.this.s0 != null) {
                            this.o0.a(fVar.h.b(), MediaBrowserServiceCompat.this.s0, fVar.h.a());
                        }
                    } catch (RemoteException unused2) {
                        Log.w(MediaBrowserServiceCompat.t0, "Calling onConnect() failed. Dropping client. pkg=" + this.p0);
                        MediaBrowserServiceCompat.this.p0.remove(asBinder);
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class b implements Runnable {
            final /* synthetic */ o o0;

            b(o oVar) {
                this.o0 = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                f remove = MediaBrowserServiceCompat.this.p0.remove(this.o0.asBinder());
                if (remove != null) {
                    remove.f.asBinder().unlinkToDeath(remove, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class c implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ IBinder q0;
            final /* synthetic */ Bundle r0;

            c(o oVar, String str, IBinder iBinder, Bundle bundle) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = iBinder;
                this.r0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.p0.get(this.o0.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.t0, "addSubscription for callback that isn't registered id=" + this.p0);
                    return;
                }
                MediaBrowserServiceCompat.this.a(this.p0, fVar, this.q0, this.r0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class d implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ IBinder q0;

            d(o oVar, String str, IBinder iBinder) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = iBinder;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.p0.get(this.o0.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.t0, "removeSubscription for callback that isn't registered id=" + this.p0);
                } else if (!MediaBrowserServiceCompat.this.a(this.p0, fVar, this.q0)) {
                    Log.w(MediaBrowserServiceCompat.t0, "removeSubscription called for " + this.p0 + " which is not subscribed");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class e implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ ResultReceiver q0;

            e(o oVar, String str, ResultReceiver resultReceiver) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.p0.get(this.o0.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.t0, "getMediaItem for callback that isn't registered id=" + this.p0);
                    return;
                }
                MediaBrowserServiceCompat.this.a(this.p0, fVar, this.q0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class f implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ int q0;
            final /* synthetic */ int r0;
            final /* synthetic */ Bundle s0;

            f(o oVar, String str, int i, int i2, Bundle bundle) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = i;
                this.r0 = i2;
                this.s0 = bundle;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder asBinder = this.o0.asBinder();
                MediaBrowserServiceCompat.this.p0.remove(asBinder);
                f fVar = new f(this.p0, this.q0, this.r0, this.s0, this.o0);
                MediaBrowserServiceCompat.this.p0.put(asBinder, fVar);
                try {
                    asBinder.linkToDeath(fVar, 0);
                } catch (RemoteException unused) {
                    Log.w(MediaBrowserServiceCompat.t0, "IBinder is already dead.");
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class g implements Runnable {
            final /* synthetic */ o o0;

            g(o oVar) {
                this.o0 = oVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                IBinder asBinder = this.o0.asBinder();
                f remove = MediaBrowserServiceCompat.this.p0.remove(asBinder);
                if (remove != null) {
                    asBinder.unlinkToDeath(remove, 0);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class h implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ Bundle q0;
            final /* synthetic */ ResultReceiver r0;

            h(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = bundle;
                this.r0 = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.p0.get(this.o0.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.t0, "search for callback that isn't registered query=" + this.p0);
                    return;
                }
                MediaBrowserServiceCompat.this.b(this.p0, this.q0, fVar, this.r0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes.dex */
        public class i implements Runnable {
            final /* synthetic */ o o0;
            final /* synthetic */ String p0;
            final /* synthetic */ Bundle q0;
            final /* synthetic */ ResultReceiver r0;

            i(o oVar, String str, Bundle bundle, ResultReceiver resultReceiver) {
                this.o0 = oVar;
                this.p0 = str;
                this.q0 = bundle;
                this.r0 = resultReceiver;
            }

            @Override // java.lang.Runnable
            public void run() {
                f fVar = MediaBrowserServiceCompat.this.p0.get(this.o0.asBinder());
                if (fVar == null) {
                    Log.w(MediaBrowserServiceCompat.t0, "sendCustomAction for callback that isn't registered action=" + this.p0 + ", extras=" + this.q0);
                    return;
                }
                MediaBrowserServiceCompat.this.a(this.p0, this.q0, fVar, this.r0);
            }
        }

        n() {
        }

        public void a(String str, int i2, int i3, Bundle bundle, o oVar) {
            if (MediaBrowserServiceCompat.this.a(str, i3)) {
                MediaBrowserServiceCompat.this.r0.a(new a(oVar, str, i2, i3, bundle));
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i3 + " package=" + str);
        }

        public void b(o oVar) {
            MediaBrowserServiceCompat.this.r0.a(new g(oVar));
        }

        public void b(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.r0.a(new i(oVar, str, bundle, resultReceiver));
            }
        }

        public void a(o oVar) {
            MediaBrowserServiceCompat.this.r0.a(new b(oVar));
        }

        public void a(String str, IBinder iBinder, Bundle bundle, o oVar) {
            MediaBrowserServiceCompat.this.r0.a(new c(oVar, str, iBinder, bundle));
        }

        public void a(String str, IBinder iBinder, o oVar) {
            MediaBrowserServiceCompat.this.r0.a(new d(oVar, str, iBinder));
        }

        public void a(String str, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.r0.a(new e(oVar, str, resultReceiver));
            }
        }

        public void a(o oVar, String str, int i2, int i3, Bundle bundle) {
            MediaBrowserServiceCompat.this.r0.a(new f(oVar, str, i2, i3, bundle));
        }

        public void a(String str, Bundle bundle, ResultReceiver resultReceiver, o oVar) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.r0.a(new h(oVar, str, bundle, resultReceiver));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface o {
        void a() throws RemoteException;

        void a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class q extends Handler {

        /* renamed from: a  reason: collision with root package name */
        private final n f1469a;

        q() {
            this.f1469a = new n();
        }

        public void a(Runnable runnable) {
            if (Thread.currentThread() == getLooper().getThread()) {
                runnable.run();
            } else {
                post(runnable);
            }
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Bundle data = message.getData();
            switch (message.what) {
                case 1:
                    Bundle bundle = data.getBundle(androidx.media.e.k);
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f1469a.a(data.getString(androidx.media.e.i), data.getInt(androidx.media.e.f1486c), data.getInt(androidx.media.e.f1485b), bundle, new p(message.replyTo));
                    return;
                case 2:
                    this.f1469a.a(new p(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle(androidx.media.e.g);
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f1469a.a(data.getString(androidx.media.e.f1487d), androidx.core.app.i.a(data, androidx.media.e.f1484a), bundle2, new p(message.replyTo));
                    return;
                case 4:
                    this.f1469a.a(data.getString(androidx.media.e.f1487d), androidx.core.app.i.a(data, androidx.media.e.f1484a), new p(message.replyTo));
                    return;
                case 5:
                    this.f1469a.a(data.getString(androidx.media.e.f1487d), (ResultReceiver) data.getParcelable(androidx.media.e.j), new p(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle(androidx.media.e.k);
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f1469a.a(new p(message.replyTo), data.getString(androidx.media.e.i), data.getInt(androidx.media.e.f1486c), data.getInt(androidx.media.e.f1485b), bundle3);
                    return;
                case 7:
                    this.f1469a.b(new p(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle(androidx.media.e.l);
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f1469a.a(data.getString(androidx.media.e.m), bundle4, (ResultReceiver) data.getParcelable(androidx.media.e.j), new p(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle(androidx.media.e.o);
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f1469a.b(data.getString(androidx.media.e.n), bundle5, (ResultReceiver) data.getParcelable(androidx.media.e.j), new p(message.replyTo));
                    return;
                default:
                    Log.w(MediaBrowserServiceCompat.t0, "Unhandled message: " + message + "\n  Service version: 2\n  Client version: " + message.arg1);
                    return;
            }
        }

        @Override // android.os.Handler
        public boolean sendMessageAtTime(Message message, long j) {
            Bundle data = message.getData();
            data.setClassLoader(MediaBrowserCompat.class.getClassLoader());
            data.putInt(androidx.media.e.f1485b, Binder.getCallingUid());
            data.putInt(androidx.media.e.f1486c, Binder.getCallingPid());
            return super.sendMessageAtTime(message, j);
        }
    }

    @Nullable
    public abstract e a(@NonNull String str, int i2, @Nullable Bundle bundle);

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void a(Context context) {
        attachBaseContext(context);
    }

    public abstract void a(@NonNull String str, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar);

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b(String str) {
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b(String str, Bundle bundle) {
    }

    public void b(String str, @NonNull m<MediaBrowserCompat.MediaItem> mVar) {
        mVar.a(2);
        mVar.b((m<MediaBrowserCompat.MediaItem>) null);
    }

    @Nullable
    public MediaSessionCompat.Token c() {
        return this.s0;
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.o0.a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 28) {
            this.o0 = new k();
        } else if (i2 >= 26) {
            this.o0 = new j();
        } else if (i2 >= 23) {
            this.o0 = new i();
        } else if (i2 >= 21) {
            this.o0 = new h();
        } else {
            this.o0 = new l();
        }
        this.o0.a();
    }

    @RequiresApi(23)
    /* loaded from: classes.dex */
    class i extends h implements g.b {

        /* loaded from: classes.dex */
        class a extends m<MediaBrowserCompat.MediaItem> {
            final /* synthetic */ f.c g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, f.c cVar) {
                super(obj);
                this.g = cVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public void a(MediaBrowserCompat.MediaItem mediaItem) {
                if (mediaItem == null) {
                    this.g.a((f.c) null);
                    return;
                }
                Parcel obtain = Parcel.obtain();
                mediaItem.writeToParcel(obtain, 0);
                this.g.a((f.c) obtain);
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void a() {
                this.g.a();
            }
        }

        i() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            this.f1458b = androidx.media.g.a(MediaBrowserServiceCompat.this, this);
            androidx.media.f.a(this.f1458b);
        }

        @Override // androidx.media.g.b
        public void a(String str, f.c<Parcel> cVar) {
            MediaBrowserServiceCompat.this.b(str, new a(str, cVar));
        }
    }

    @RequiresApi(26)
    /* loaded from: classes.dex */
    class j extends i implements h.c {

        /* loaded from: classes.dex */
        class a extends m<List<MediaBrowserCompat.MediaItem>> {
            final /* synthetic */ h.b g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Object obj, h.b bVar) {
                super(obj);
                this.g = bVar;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public void a(List<MediaBrowserCompat.MediaItem> list) {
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
                this.g.a(arrayList, b());
            }

            @Override // androidx.media.MediaBrowserServiceCompat.m
            public void a() {
                this.g.a();
            }
        }

        j() {
            super();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.i, androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public void a() {
            this.f1458b = androidx.media.h.a(MediaBrowserServiceCompat.this, this);
            androidx.media.f.a(this.f1458b);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h, androidx.media.MediaBrowserServiceCompat.g
        public Bundle b() {
            f fVar = MediaBrowserServiceCompat.this.q0;
            if (fVar == null) {
                return androidx.media.h.a(this.f1458b);
            }
            Bundle bundle = fVar.e;
            if (bundle == null) {
                return null;
            }
            return new Bundle(bundle);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.h
        void c(String str, Bundle bundle) {
            if (bundle != null) {
                androidx.media.h.a(this.f1458b, str, bundle);
            } else {
                super.c(str, bundle);
            }
        }

        @Override // androidx.media.h.c
        public void a(String str, h.b bVar, Bundle bundle) {
            MediaBrowserServiceCompat.this.a(str, new a(str, bVar), bundle);
        }
    }

    public void a(@NonNull String str, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar, @NonNull Bundle bundle) {
        mVar.a(1);
        a(str, mVar);
    }

    public void b(@NonNull String str, Bundle bundle, @NonNull m<List<MediaBrowserCompat.MediaItem>> mVar) {
        mVar.a(4);
        mVar.b((m<List<MediaBrowserCompat.MediaItem>>) null);
    }

    /* loaded from: classes.dex */
    public static class m<T> {

        /* renamed from: a  reason: collision with root package name */
        private final Object f1463a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f1464b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f1465c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f1466d;
        private boolean e;
        private int f;

        m(Object obj) {
            this.f1463a = obj;
        }

        private void e(Bundle bundle) {
            if (bundle != null && bundle.containsKey(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS)) {
                float f = bundle.getFloat(MediaBrowserCompat.EXTRA_DOWNLOAD_PROGRESS);
                if (f < -1.0E-5f || f > 1.00001f) {
                    throw new IllegalArgumentException("The value of the EXTRA_DOWNLOAD_PROGRESS field must be a float number within [0.0, 1.0].");
                }
            }
        }

        public void a() {
            if (this.f1464b) {
                throw new IllegalStateException("detach() called when detach() had already been called for: " + this.f1463a);
            } else if (this.f1465c) {
                throw new IllegalStateException("detach() called when sendResult() had already been called for: " + this.f1463a);
            } else if (!this.e) {
                this.f1464b = true;
            } else {
                throw new IllegalStateException("detach() called when sendError() had already been called for: " + this.f1463a);
            }
        }

        void a(T t) {
        }

        public void b(T t) {
            if (this.f1465c || this.e) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f1463a);
            }
            this.f1465c = true;
            a((m<T>) t);
        }

        public void c(Bundle bundle) {
            if (this.f1465c || this.e) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f1463a);
            }
            this.e = true;
            a(bundle);
        }

        public void d(Bundle bundle) {
            if (this.f1465c || this.e) {
                throw new IllegalStateException("sendProgressUpdate() called when either sendResult() or sendError() had already been called for: " + this.f1463a);
            }
            e(bundle);
            this.f1466d = true;
            b(bundle);
        }

        int b() {
            return this.f;
        }

        boolean c() {
            return this.f1464b || this.f1465c || this.e;
        }

        void b(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an interim update for " + this.f1463a);
        }

        void a(int i) {
            this.f = i;
        }

        void a(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f1463a);
        }
    }

    public void a(@NonNull String str, Bundle bundle, @NonNull m<Bundle> mVar) {
        mVar.c(null);
    }

    public void a(MediaSessionCompat.Token token) {
        if (token == null) {
            throw new IllegalArgumentException("Session token may not be null.");
        } else if (this.s0 == null) {
            this.s0 = token;
            this.o0.a(token);
        } else {
            throw new IllegalStateException("The session token has already been set.");
        }
    }

    @NonNull
    public final i.b b() {
        return this.o0.c();
    }

    void b(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        c cVar = new c(str, resultReceiver);
        this.q0 = fVar;
        b(str, bundle, cVar);
        this.q0 = null;
        if (!cVar.c()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* loaded from: classes.dex */
    private static class p implements o {

        /* renamed from: a  reason: collision with root package name */
        final Messenger f1468a;

        p(Messenger messenger) {
            this.f1468a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt(androidx.media.e.q, 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString(androidx.media.e.f1487d, str);
            bundle2.putParcelable(androidx.media.e.f, token);
            bundle2.putBundle(androidx.media.e.k, bundle);
            a(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public IBinder asBinder() {
            return this.f1468a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void a() throws RemoteException {
            a(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.o
        public void a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString(androidx.media.e.f1487d, str);
            bundle3.putBundle(androidx.media.e.g, bundle);
            bundle3.putBundle(androidx.media.e.h, bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList(androidx.media.e.e, list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            a(3, bundle3);
        }

        private void a(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f1468a.send(obtain);
        }
    }

    public final Bundle a() {
        return this.o0.b();
    }

    public void a(@NonNull String str) {
        if (str != null) {
            this.o0.a(str, null);
            return;
        }
        throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
    }

    public void a(@NonNull String str, @NonNull Bundle bundle) {
        if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.o0.a(str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void a(@NonNull i.b bVar, @NonNull String str, @NonNull Bundle bundle) {
        if (bVar == null) {
            throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
        } else if (str == null) {
            throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
        } else if (bundle != null) {
            this.o0.a(bVar, str, bundle);
        } else {
            throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
        }
    }

    boolean a(String str, int i2) {
        if (str == null) {
            return false;
        }
        for (String str2 : getPackageManager().getPackagesForUid(i2)) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    void a(String str, f fVar, IBinder iBinder, Bundle bundle) {
        List<androidx.core.i.f<IBinder, Bundle>> list = fVar.g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (androidx.core.i.f<IBinder, Bundle> fVar2 : list) {
            if (iBinder == fVar2.f972a && androidx.media.d.a(bundle, fVar2.f973b)) {
                return;
            }
        }
        list.add(new androidx.core.i.f<>(iBinder, bundle));
        fVar.g.put(str, list);
        a(str, fVar, bundle, (Bundle) null);
        this.q0 = fVar;
        b(str, bundle);
        this.q0 = null;
    }

    boolean a(String str, f fVar, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (fVar.g.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<androidx.core.i.f<IBinder, Bundle>> list = fVar.g.get(str);
            if (list != null) {
                Iterator<androidx.core.i.f<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f972a) {
                        it.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    fVar.g.remove(str);
                }
            }
            return z2;
        } finally {
            this.q0 = fVar;
            b(str);
            this.q0 = null;
        }
    }

    void a(String str, f fVar, Bundle bundle, Bundle bundle2) {
        a aVar = new a(str, fVar, str, bundle, bundle2);
        this.q0 = fVar;
        if (bundle == null) {
            a(str, aVar);
        } else {
            a(str, aVar, bundle);
        }
        this.q0 = null;
        if (!aVar.c()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + fVar.f1453a + " id=" + str);
        }
    }

    List<MediaBrowserCompat.MediaItem> a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
        if (list == null) {
            return null;
        }
        int i2 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1);
        int i3 = bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1);
        if (i2 == -1 && i3 == -1) {
            return list;
        }
        int i4 = i3 * i2;
        int i5 = i4 + i3;
        if (i2 < 0 || i3 < 1 || i4 >= list.size()) {
            return Collections.emptyList();
        }
        if (i5 > list.size()) {
            i5 = list.size();
        }
        return list.subList(i4, i5);
    }

    void a(String str, f fVar, ResultReceiver resultReceiver) {
        b bVar = new b(str, resultReceiver);
        this.q0 = fVar;
        b(str, bVar);
        this.q0 = null;
        if (!bVar.c()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    void a(String str, Bundle bundle, f fVar, ResultReceiver resultReceiver) {
        d dVar = new d(str, resultReceiver);
        this.q0 = fVar;
        a(str, bundle, dVar);
        this.q0 = null;
        if (!dVar.c()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }
}
