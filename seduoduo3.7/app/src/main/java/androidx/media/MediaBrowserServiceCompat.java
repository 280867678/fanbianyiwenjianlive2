package androidx.media;

import android.annotation.SuppressLint;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.browse.MediaBrowser;
import android.media.session.MediaSession;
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
import android.support.p004v4.media.MediaBrowserCompat;
import android.support.p004v4.media.session.IMediaSession;
import android.support.p004v4.media.session.MediaSessionCompat;
import android.support.p004v4.p005os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.core.util.Pair;
import androidx.media.MediaSessionManager;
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
    public static final boolean f4778a = Log.isLoggable("MBServiceCompat", 3);

    /* renamed from: b */
    public MediaBrowserServiceImpl f4779b;

    /* renamed from: f */
    public ConnectionRecord f4783f;

    /* renamed from: h */
    public MediaSessionCompat.Token f4785h;

    /* renamed from: c */
    public final ConnectionRecord f4780c = new ConnectionRecord("android.media.session.MediaController", -1, -1, null, null);

    /* renamed from: d */
    public final ArrayList<ConnectionRecord> f4781d = new ArrayList<>();

    /* renamed from: e */
    public final ArrayMap<IBinder, ConnectionRecord> f4782e = new ArrayMap<>();

    /* renamed from: g */
    public final ServiceHandler f4784g = new ServiceHandler();

    /* loaded from: classes.dex */
    public static final class BrowserRoot {

        /* renamed from: a */
        public final String f4793a;

        /* renamed from: b */
        public final Bundle f4794b;

        public BrowserRoot(@NonNull String str, @Nullable Bundle bundle) {
            if (str != null) {
                this.f4793a = str;
                this.f4794b = bundle;
                return;
            }
            throw new IllegalArgumentException("The root id in BrowserRoot cannot be null. Use null for BrowserRoot instead");
        }

        /* renamed from: a */
        public Bundle m38059a() {
            return this.f4794b;
        }

        /* renamed from: b */
        public String m38057b() {
            return this.f4793a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class ConnectionRecord implements IBinder.DeathRecipient {

        /* renamed from: a */
        public final String f4795a;

        /* renamed from: b */
        public final int f4796b;

        /* renamed from: c */
        public final int f4797c;

        /* renamed from: d */
        public final MediaSessionManager.RemoteUserInfo f4798d;

        /* renamed from: e */
        public final Bundle f4799e;

        /* renamed from: f */
        public final ServiceCallbacks f4800f;

        /* renamed from: g */
        public final HashMap<String, List<Pair<IBinder, Bundle>>> f4801g = new HashMap<>();

        /* renamed from: h */
        public BrowserRoot f4802h;

        public ConnectionRecord(String str, int i, int i2, Bundle bundle, ServiceCallbacks serviceCallbacks) {
            this.f4795a = str;
            this.f4796b = i;
            this.f4797c = i2;
            this.f4798d = new MediaSessionManager.RemoteUserInfo(str, i, i2);
            this.f4799e = bundle;
            this.f4800f = serviceCallbacks;
        }

        @Override // android.os.IBinder.DeathRecipient
        public void binderDied() {
            MediaBrowserServiceCompat.this.f4784g.post(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ConnectionRecord.1
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = ConnectionRecord.this;
                    MediaBrowserServiceCompat.this.f4782e.remove(connectionRecord.f4800f.asBinder());
                }
            });
        }
    }

    /* loaded from: classes.dex */
    interface MediaBrowserServiceImpl {
        /* renamed from: a */
        IBinder mo38047a(Intent intent);

        void onCreate();
    }

    /* loaded from: classes.dex */
    class MediaBrowserServiceImplApi21 implements MediaBrowserServiceImpl {

        /* renamed from: a */
        public final List<Bundle> f4803a = new ArrayList();

        /* renamed from: b */
        public MediaBrowserService f4804b;

        /* renamed from: c */
        public Messenger f4805c;

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$1 */
        /* loaded from: classes.dex */
        public class RunnableC04881 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MediaSessionCompat.Token f4806a;
            public final /* synthetic */ MediaBrowserServiceImplApi21 this$1;

            @Override // java.lang.Runnable
            public void run() {
                if (!this.this$1.f4803a.isEmpty()) {
                    IMediaSession extraBinder = this.f4806a.getExtraBinder();
                    if (extraBinder != null) {
                        for (Bundle bundle : this.this$1.f4803a) {
                            BundleCompat.m40322a(bundle, "extra_session_binder", extraBinder.asBinder());
                        }
                    }
                    this.this$1.f4803a.clear();
                }
                this.this$1.f4804b.setSessionToken((MediaSession.Token) this.f4806a.getToken());
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$3 */
        /* loaded from: classes.dex */
        public class RunnableC04903 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f4808a;

            /* renamed from: b */
            public final /* synthetic */ Bundle f4809b;
            public final /* synthetic */ MediaBrowserServiceImplApi21 this$1;

            @Override // java.lang.Runnable
            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.f4782e.keySet()) {
                    ArrayMap<IBinder, ConnectionRecord> arrayMap = MediaBrowserServiceCompat.this.f4782e;
                    this.this$1.m38055a(arrayMap.get(iBinder), this.f4808a, this.f4809b);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplApi21$4 */
        /* loaded from: classes.dex */
        public class RunnableC04914 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MediaSessionManager.RemoteUserInfo f4810a;

            /* renamed from: b */
            public final /* synthetic */ String f4811b;

            /* renamed from: c */
            public final /* synthetic */ Bundle f4812c;
            public final /* synthetic */ MediaBrowserServiceImplApi21 this$1;

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.f4782e.size(); i++) {
                    ConnectionRecord e = MediaBrowserServiceCompat.this.f4782e.m41421e(i);
                    if (e.f4798d.equals(this.f4810a)) {
                        this.this$1.m38055a(e, this.f4811b, this.f4812c);
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        class MediaBrowserServiceApi21 extends MediaBrowserService {
            public MediaBrowserServiceApi21(Context context) {
                attachBaseContext(context);
            }

            @Override // android.service.media.MediaBrowserService
            @SuppressLint({"SyntheticAccessor"})
            public MediaBrowserService.BrowserRoot onGetRoot(String str, int i, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                BrowserRoot a = MediaBrowserServiceImplApi21.this.m38054a(str, i, bundle == null ? null : new Bundle(bundle));
                if (a == null) {
                    return null;
                }
                return new MediaBrowserService.BrowserRoot(a.f4793a, a.f4794b);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result) {
                MediaBrowserServiceImplApi21.this.m38053a(str, new ResultWrapper<>(result));
            }
        }

        public MediaBrowserServiceImplApi21() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        /* renamed from: a */
        public IBinder mo38047a(Intent intent) {
            return this.f4804b.onBind(intent);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.f4804b = new MediaBrowserServiceApi21(MediaBrowserServiceCompat.this);
            this.f4804b.onCreate();
        }

        /* renamed from: a */
        public BrowserRoot m38054a(String str, int i, Bundle bundle) {
            int i2;
            Bundle bundle2;
            if (bundle == null || bundle.getInt("extra_client_version", 0) == 0) {
                bundle2 = null;
                i2 = -1;
            } else {
                bundle.remove("extra_client_version");
                this.f4805c = new Messenger(MediaBrowserServiceCompat.this.f4784g);
                bundle2 = new Bundle();
                bundle2.putInt("extra_service_version", 2);
                BundleCompat.m40322a(bundle2, "extra_messenger", this.f4805c.getBinder());
                MediaSessionCompat.Token token = MediaBrowserServiceCompat.this.f4785h;
                if (token != null) {
                    IMediaSession extraBinder = token.getExtraBinder();
                    BundleCompat.m40322a(bundle2, "extra_session_binder", extraBinder == null ? null : extraBinder.asBinder());
                } else {
                    this.f4803a.add(bundle2);
                }
                int i3 = bundle.getInt("extra_calling_pid", -1);
                bundle.remove("extra_calling_pid");
                i2 = i3;
            }
            ConnectionRecord connectionRecord = new ConnectionRecord(str, i2, i, bundle, null);
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f4783f = connectionRecord;
            BrowserRoot a = mediaBrowserServiceCompat.m38077a(str, i, bundle);
            MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat2.f4783f = null;
            if (a == null) {
                return null;
            }
            if (this.f4805c != null) {
                mediaBrowserServiceCompat2.f4781d.add(connectionRecord);
            }
            if (bundle2 == null) {
                bundle2 = a.m38059a();
            } else if (a.m38059a() != null) {
                bundle2.putAll(a.m38059a());
            }
            return new BrowserRoot(a.m38057b(), bundle2);
        }

        /* renamed from: a */
        public void m38053a(String str, final ResultWrapper<List<Parcel>> resultWrapper) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21.2
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo38042a(List<MediaBrowserCompat.MediaItem> list) {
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
                    resultWrapper.m38038a((ResultWrapper) arrayList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f4783f = mediaBrowserServiceCompat.f4780c;
            mediaBrowserServiceCompat.m38069a(str, result);
            MediaBrowserServiceCompat.this.f4783f = null;
        }

        /* renamed from: a */
        public void m38055a(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = connectionRecord.f4801g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> pair : list) {
                    if (MediaBrowserCompatUtils.m38080b(bundle, pair.f3517b)) {
                        MediaBrowserServiceCompat.this.m38073a(str, connectionRecord, pair.f3517b, bundle);
                    }
                }
            }
        }
    }

    /* loaded from: classes.dex */
    class MediaBrowserServiceImplApi23 extends MediaBrowserServiceImplApi21 {

        /* loaded from: classes.dex */
        class MediaBrowserServiceApi23 extends MediaBrowserServiceImplApi21.MediaBrowserServiceApi21 {
            public MediaBrowserServiceApi23(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadItem(String str, MediaBrowserService.Result<MediaBrowser.MediaItem> result) {
                MediaBrowserServiceImplApi23.this.m38051b(str, new ResultWrapper<>(result));
            }
        }

        public MediaBrowserServiceImplApi23() {
            super();
        }

        /* renamed from: b */
        public void m38051b(String str, final ResultWrapper<Parcel> resultWrapper) {
            Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo38042a(MediaBrowserCompat.MediaItem mediaItem) {
                    if (mediaItem == null) {
                        resultWrapper.m38038a((ResultWrapper) null);
                        return;
                    }
                    Parcel obtain = Parcel.obtain();
                    mediaItem.writeToParcel(obtain, 0);
                    resultWrapper.m38038a((ResultWrapper) obtain);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f4783f = mediaBrowserServiceCompat.f4780c;
            mediaBrowserServiceCompat.m38064b(str, result);
            MediaBrowserServiceCompat.this.f4783f = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.f4804b = new MediaBrowserServiceApi23(MediaBrowserServiceCompat.this);
            this.f4804b.onCreate();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class MediaBrowserServiceImplApi26 extends MediaBrowserServiceImplApi23 {

        /* loaded from: classes.dex */
        class MediaBrowserServiceApi26 extends MediaBrowserServiceImplApi23.MediaBrowserServiceApi23 {
            public MediaBrowserServiceApi26(Context context) {
                super(context);
            }

            @Override // android.service.media.MediaBrowserService
            public void onLoadChildren(String str, MediaBrowserService.Result<List<MediaBrowser.MediaItem>> result, Bundle bundle) {
                MediaSessionCompat.ensureClassLoader(bundle);
                MediaBrowserServiceImplApi26 mediaBrowserServiceImplApi26 = MediaBrowserServiceImplApi26.this;
                MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                mediaBrowserServiceCompat.f4783f = mediaBrowserServiceCompat.f4780c;
                mediaBrowserServiceImplApi26.m38049a(str, new ResultWrapper<>(result), bundle);
                MediaBrowserServiceCompat.this.f4783f = null;
            }
        }

        public MediaBrowserServiceImplApi26() {
            super();
        }

        /* renamed from: a */
        public void m38049a(String str, final ResultWrapper<List<Parcel>> resultWrapper, final Bundle bundle) {
            Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi26.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo38042a(List<MediaBrowserCompat.MediaItem> list) {
                    if (list == null) {
                        resultWrapper.m38038a((ResultWrapper) null);
                        return;
                    }
                    if ((m38045a() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m38067a(list, bundle);
                    }
                    ArrayList arrayList = new ArrayList();
                    for (MediaBrowserCompat.MediaItem mediaItem : list) {
                        Parcel obtain = Parcel.obtain();
                        mediaItem.writeToParcel(obtain, 0);
                        arrayList.add(obtain);
                    }
                    resultWrapper.m38038a((ResultWrapper) arrayList);
                }
            };
            MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
            mediaBrowserServiceCompat.f4783f = mediaBrowserServiceCompat.f4780c;
            mediaBrowserServiceCompat.m38068a(str, result, bundle);
            MediaBrowserServiceCompat.this.f4783f = null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi23, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImplApi21, androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.f4804b = new MediaBrowserServiceApi26(MediaBrowserServiceCompat.this);
            this.f4804b.onCreate();
        }
    }

    /* loaded from: classes.dex */
    class MediaBrowserServiceImplApi28 extends MediaBrowserServiceImplApi26 {
        public MediaBrowserServiceImplApi28() {
            super();
        }
    }

    /* loaded from: classes.dex */
    public static class Result<T> {

        /* renamed from: a */
        public final Object f4823a;

        /* renamed from: b */
        public boolean f4824b;

        /* renamed from: c */
        public boolean f4825c;

        /* renamed from: d */
        public boolean f4826d;

        /* renamed from: e */
        public int f4827e;

        public Result(Object obj) {
            this.f4823a = obj;
        }

        /* renamed from: a */
        public void m38044a(int i) {
            this.f4827e = i;
        }

        /* renamed from: a */
        public void mo38042a(T t) {
        }

        /* renamed from: b */
        public void m38039b(T t) {
            if (this.f4825c || this.f4826d) {
                throw new IllegalStateException("sendResult() called when either sendResult() or sendError() had already been called for: " + this.f4823a);
            }
            this.f4825c = true;
            mo38042a((Result<T>) t);
        }

        /* renamed from: a */
        public int m38045a() {
            return this.f4827e;
        }

        /* renamed from: a */
        public void mo38043a(Bundle bundle) {
            throw new UnsupportedOperationException("It is not supported to send an error for " + this.f4823a);
        }

        /* renamed from: b */
        public void m38040b(Bundle bundle) {
            if (this.f4825c || this.f4826d) {
                throw new IllegalStateException("sendError() called when either sendResult() or sendError() had already been called for: " + this.f4823a);
            }
            this.f4826d = true;
            mo38043a(bundle);
        }

        /* renamed from: b */
        public boolean m38041b() {
            return this.f4824b || this.f4825c || this.f4826d;
        }
    }

    /* loaded from: classes.dex */
    private class ServiceBinderImpl {
        public ServiceBinderImpl() {
        }

        /* renamed from: a */
        public void m38034a(final String str, final int i, final int i2, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            if (MediaBrowserServiceCompat.this.m38078a(str, i2)) {
                MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IBinder asBinder = serviceCallbacks.asBinder();
                        MediaBrowserServiceCompat.this.f4782e.remove(asBinder);
                        ConnectionRecord connectionRecord = new ConnectionRecord(str, i, i2, bundle, serviceCallbacks);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat = MediaBrowserServiceCompat.this;
                        mediaBrowserServiceCompat.f4783f = connectionRecord;
                        connectionRecord.f4802h = mediaBrowserServiceCompat.m38077a(str, i2, bundle);
                        MediaBrowserServiceCompat mediaBrowserServiceCompat2 = MediaBrowserServiceCompat.this;
                        mediaBrowserServiceCompat2.f4783f = null;
                        if (connectionRecord.f4802h == null) {
                            Log.i("MBServiceCompat", "No root for client " + str + " from service " + RunnableC04971.class.getName());
                            try {
                                serviceCallbacks.mo38027a();
                            } catch (RemoteException unused) {
                                Log.w("MBServiceCompat", "Calling onConnectFailed() failed. Ignoring. pkg=" + str);
                            }
                        } else {
                            try {
                                mediaBrowserServiceCompat2.f4782e.put(asBinder, connectionRecord);
                                asBinder.linkToDeath(connectionRecord, 0);
                                if (MediaBrowserServiceCompat.this.f4785h != null) {
                                    serviceCallbacks.mo38025a(connectionRecord.f4802h.m38057b(), MediaBrowserServiceCompat.this.f4785h, connectionRecord.f4802h.m38059a());
                                }
                            } catch (RemoteException unused2) {
                                Log.w("MBServiceCompat", "Calling onConnect() failed. Dropping client. pkg=" + str);
                                MediaBrowserServiceCompat.this.f4782e.remove(asBinder);
                            }
                        }
                    }
                });
                return;
            }
            throw new IllegalArgumentException("Package/uid mismatch: uid=" + i2 + " package=" + str);
        }

        /* renamed from: b */
        public void m38029b(final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.7
                @Override // java.lang.Runnable
                public void run() {
                    IBinder asBinder = serviceCallbacks.asBinder();
                    ConnectionRecord remove = MediaBrowserServiceCompat.this.f4782e.remove(asBinder);
                    if (remove != null) {
                        asBinder.unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: b */
        public void m38028b(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.9
                    @Override // java.lang.Runnable
                    public void run() {
                        ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.f4782e.get(serviceCallbacks.asBinder());
                        if (connectionRecord == null) {
                            Log.w("MBServiceCompat", "sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m38075a(str, bundle, connectionRecord, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m38036a(final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.2
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord remove = MediaBrowserServiceCompat.this.f4782e.remove(serviceCallbacks.asBinder());
                    if (remove != null) {
                        remove.f4800f.asBinder().unlinkToDeath(remove, 0);
                    }
                }
            });
        }

        /* renamed from: a */
        public void m38032a(final String str, final IBinder iBinder, final Bundle bundle, final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.3
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.f4782e.get(serviceCallbacks.asBinder());
                    if (connectionRecord == null) {
                        Log.w("MBServiceCompat", "addSubscription for callback that isn't registered id=" + str);
                        return;
                    }
                    MediaBrowserServiceCompat.this.m38071a(str, connectionRecord, iBinder, bundle);
                }
            });
        }

        /* renamed from: a */
        public void m38031a(final String str, final IBinder iBinder, final ServiceCallbacks serviceCallbacks) {
            MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.4
                @Override // java.lang.Runnable
                public void run() {
                    ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.f4782e.get(serviceCallbacks.asBinder());
                    if (connectionRecord == null) {
                        Log.w("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                    } else if (!MediaBrowserServiceCompat.this.m38072a(str, connectionRecord, iBinder)) {
                        Log.w("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    }
                }
            });
        }

        /* renamed from: a */
        public void m38030a(final String str, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.5
                    @Override // java.lang.Runnable
                    public void run() {
                        ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.f4782e.get(serviceCallbacks.asBinder());
                        if (connectionRecord == null) {
                            Log.w("MBServiceCompat", "getMediaItem for callback that isn't registered id=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m38070a(str, connectionRecord, resultReceiver);
                    }
                });
            }
        }

        /* renamed from: a */
        public void m38035a(final ServiceCallbacks serviceCallbacks, final String str, final int i, final int i2, final Bundle bundle) {
            MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.6
                @Override // java.lang.Runnable
                public void run() {
                    IBinder asBinder = serviceCallbacks.asBinder();
                    MediaBrowserServiceCompat.this.f4782e.remove(asBinder);
                    Iterator<ConnectionRecord> it = MediaBrowserServiceCompat.this.f4781d.iterator();
                    ConnectionRecord connectionRecord = null;
                    while (it.hasNext()) {
                        ConnectionRecord next = it.next();
                        if (next.f4797c == i2) {
                            if (TextUtils.isEmpty(str) || i <= 0) {
                                connectionRecord = new ConnectionRecord(next.f4795a, next.f4796b, next.f4797c, bundle, serviceCallbacks);
                            }
                            it.remove();
                        }
                    }
                    ConnectionRecord connectionRecord2 = connectionRecord == null ? new ConnectionRecord(str, i, i2, bundle, serviceCallbacks) : connectionRecord;
                    MediaBrowserServiceCompat.this.f4782e.put(asBinder, connectionRecord2);
                    try {
                        asBinder.linkToDeath(connectionRecord2, 0);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "IBinder is already dead.");
                    }
                }
            });
        }

        /* renamed from: a */
        public void m38033a(final String str, final Bundle bundle, final ResultReceiver resultReceiver, final ServiceCallbacks serviceCallbacks) {
            if (!TextUtils.isEmpty(str) && resultReceiver != null) {
                MediaBrowserServiceCompat.this.f4784g.m38023a(new Runnable() { // from class: androidx.media.MediaBrowserServiceCompat.ServiceBinderImpl.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ConnectionRecord connectionRecord = MediaBrowserServiceCompat.this.f4782e.get(serviceCallbacks.asBinder());
                        if (connectionRecord == null) {
                            Log.w("MBServiceCompat", "search for callback that isn't registered query=" + str);
                            return;
                        }
                        MediaBrowserServiceCompat.this.m38066b(str, bundle, connectionRecord, resultReceiver);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface ServiceCallbacks {
        /* renamed from: a */
        void mo38027a() throws RemoteException;

        /* renamed from: a */
        void mo38025a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException;

        /* renamed from: a */
        void mo38024a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException;

        IBinder asBinder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public final class ServiceHandler extends Handler {

        /* renamed from: a */
        public final ServiceBinderImpl f4860a;

        public ServiceHandler() {
            this.f4860a = new ServiceBinderImpl();
        }

        /* renamed from: a */
        public void m38023a(Runnable runnable) {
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
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle);
                    this.f4860a.m38034a(data.getString("data_package_name"), data.getInt(MediaSessionCompat.DATA_CALLING_PID), data.getInt(MediaSessionCompat.DATA_CALLING_UID), bundle, new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 2:
                    this.f4860a.m38036a(new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 3:
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.ensureClassLoader(bundle2);
                    this.f4860a.m38032a(data.getString("data_media_item_id"), BundleCompat.m40323a(data, "data_callback_token"), bundle2, new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 4:
                    this.f4860a.m38031a(data.getString("data_media_item_id"), BundleCompat.m40323a(data, "data_callback_token"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 5:
                    this.f4860a.m38030a(data.getString("data_media_item_id"), (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 6:
                    Bundle bundle3 = data.getBundle("data_root_hints");
                    MediaSessionCompat.ensureClassLoader(bundle3);
                    this.f4860a.m38035a(new ServiceCallbacksCompat(message.replyTo), data.getString("data_package_name"), data.getInt(MediaSessionCompat.DATA_CALLING_PID), data.getInt(MediaSessionCompat.DATA_CALLING_UID), bundle3);
                    return;
                case 7:
                    this.f4860a.m38029b(new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 8:
                    Bundle bundle4 = data.getBundle("data_search_extras");
                    MediaSessionCompat.ensureClassLoader(bundle4);
                    this.f4860a.m38033a(data.getString("data_search_query"), bundle4, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
                    return;
                case 9:
                    Bundle bundle5 = data.getBundle("data_custom_action_extras");
                    MediaSessionCompat.ensureClassLoader(bundle5);
                    this.f4860a.m38028b(data.getString("data_custom_action"), bundle5, (ResultReceiver) data.getParcelable("data_result_receiver"), new ServiceCallbacksCompat(message.replyTo));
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
            data.putInt(MediaSessionCompat.DATA_CALLING_UID, Binder.getCallingUid());
            int callingPid = Binder.getCallingPid();
            if (callingPid > 0) {
                data.putInt(MediaSessionCompat.DATA_CALLING_PID, callingPid);
            } else if (!data.containsKey(MediaSessionCompat.DATA_CALLING_PID)) {
                data.putInt(MediaSessionCompat.DATA_CALLING_PID, -1);
            }
            return super.sendMessageAtTime(message, j);
        }
    }

    @Nullable
    /* renamed from: a */
    public abstract BrowserRoot m38077a(@NonNull String str, int i, @Nullable Bundle bundle);

    /* renamed from: a */
    public void m38079a(String str) {
    }

    /* renamed from: a */
    public void m38076a(String str, Bundle bundle) {
    }

    /* renamed from: a */
    public abstract void m38069a(@NonNull String str, @NonNull Result<List<MediaBrowserCompat.MediaItem>> result);

    /* renamed from: a */
    public void m38068a(@NonNull String str, @NonNull Result<List<MediaBrowserCompat.MediaItem>> result, @NonNull Bundle bundle) {
        result.m38044a(1);
        m38069a(str, result);
    }

    /* renamed from: b */
    public void m38064b(String str, @NonNull Result<MediaBrowserCompat.MediaItem> result) {
        result.m38044a(2);
        result.m38039b((Result<MediaBrowserCompat.MediaItem>) null);
    }

    @Override // android.app.Service
    public void dump(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f4779b.mo38047a(intent);
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f4779b = new MediaBrowserServiceImplApi28();
        } else if (i >= 26) {
            this.f4779b = new MediaBrowserServiceImplApi26();
        } else if (i >= 23) {
            this.f4779b = new MediaBrowserServiceImplApi23();
        } else if (i >= 21) {
            this.f4779b = new MediaBrowserServiceImplApi21();
        } else {
            this.f4779b = new MediaBrowserServiceImplBase();
        }
        this.f4779b.onCreate();
    }

    /* loaded from: classes.dex */
    class MediaBrowserServiceImplBase implements MediaBrowserServiceImpl {

        /* renamed from: a */
        public Messenger f4816a;

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$1 */
        /* loaded from: classes.dex */
        public class RunnableC04941 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MediaSessionCompat.Token f4817a;
            public final /* synthetic */ MediaBrowserServiceImplBase this$1;

            @Override // java.lang.Runnable
            public void run() {
                Iterator<ConnectionRecord> it = MediaBrowserServiceCompat.this.f4782e.values().iterator();
                while (it.hasNext()) {
                    ConnectionRecord next = it.next();
                    try {
                        next.f4800f.mo38025a(next.f4802h.m38057b(), this.f4817a, next.f4802h.m38059a());
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Connection for " + next.f4795a + " is no longer valid.");
                        it.remove();
                    }
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$2 */
        /* loaded from: classes.dex */
        public class RunnableC04952 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ String f4818a;

            /* renamed from: b */
            public final /* synthetic */ Bundle f4819b;
            public final /* synthetic */ MediaBrowserServiceImplBase this$1;

            @Override // java.lang.Runnable
            public void run() {
                for (IBinder iBinder : MediaBrowserServiceCompat.this.f4782e.keySet()) {
                    ArrayMap<IBinder, ConnectionRecord> arrayMap = MediaBrowserServiceCompat.this.f4782e;
                    this.this$1.m38046a(arrayMap.get(iBinder), this.f4818a, this.f4819b);
                }
            }
        }

        /* renamed from: androidx.media.MediaBrowserServiceCompat$MediaBrowserServiceImplBase$3 */
        /* loaded from: classes.dex */
        public class RunnableC04963 implements Runnable {

            /* renamed from: a */
            public final /* synthetic */ MediaSessionManager.RemoteUserInfo f4820a;

            /* renamed from: b */
            public final /* synthetic */ String f4821b;

            /* renamed from: c */
            public final /* synthetic */ Bundle f4822c;
            public final /* synthetic */ MediaBrowserServiceImplBase this$1;

            @Override // java.lang.Runnable
            public void run() {
                for (int i = 0; i < MediaBrowserServiceCompat.this.f4782e.size(); i++) {
                    ConnectionRecord e = MediaBrowserServiceCompat.this.f4782e.m41421e(i);
                    if (e.f4798d.equals(this.f4820a)) {
                        this.this$1.m38046a(e, this.f4821b, this.f4822c);
                        return;
                    }
                }
            }
        }

        public MediaBrowserServiceImplBase() {
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        /* renamed from: a */
        public IBinder mo38047a(Intent intent) {
            if ("android.media.browse.MediaBrowserService".equals(intent.getAction())) {
                return this.f4816a.getBinder();
            }
            return null;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.MediaBrowserServiceImpl
        public void onCreate() {
            this.f4816a = new Messenger(MediaBrowserServiceCompat.this.f4784g);
        }

        /* renamed from: a */
        public void m38046a(ConnectionRecord connectionRecord, String str, Bundle bundle) {
            List<Pair<IBinder, Bundle>> list = connectionRecord.f4801g.get(str);
            if (list != null) {
                for (Pair<IBinder, Bundle> pair : list) {
                    if (MediaBrowserCompatUtils.m38080b(bundle, pair.f3517b)) {
                        MediaBrowserServiceCompat.this.m38073a(str, connectionRecord, pair.f3517b, bundle);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m38074a(@NonNull String str, Bundle bundle, @NonNull Result<Bundle> result) {
        result.m38040b((Bundle) null);
    }

    /* renamed from: b */
    public void m38065b(@NonNull String str, Bundle bundle, @NonNull Result<List<MediaBrowserCompat.MediaItem>> result) {
        result.m38044a(4);
        result.m38039b((Result<List<MediaBrowserCompat.MediaItem>>) null);
    }

    /* renamed from: a */
    public boolean m38078a(String str, int i) {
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

    /* renamed from: b */
    public void m38066b(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.3
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38042a(List<MediaBrowserCompat.MediaItem> list) {
                if ((m38045a() & 4) != 0 || list == null) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putParcelableArray("search_results", (Parcelable[]) list.toArray(new MediaBrowserCompat.MediaItem[0]));
                resultReceiver.send(0, bundle2);
            }
        };
        this.f4783f = connectionRecord;
        m38065b(str, bundle, result);
        this.f4783f = null;
        if (!result.m38041b()) {
            throw new IllegalStateException("onSearch must call detach() or sendResult() before returning for query=" + str);
        }
    }

    /* loaded from: classes.dex */
    private static class ServiceCallbacksCompat implements ServiceCallbacks {

        /* renamed from: a */
        public final Messenger f4859a;

        public ServiceCallbacksCompat(Messenger messenger) {
            this.f4859a = messenger;
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* renamed from: a */
        public void mo38025a(String str, MediaSessionCompat.Token token, Bundle bundle) throws RemoteException {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putInt("extra_service_version", 2);
            Bundle bundle2 = new Bundle();
            bundle2.putString("data_media_item_id", str);
            bundle2.putParcelable("data_media_session_token", token);
            bundle2.putBundle("data_root_hints", bundle);
            m38026a(1, bundle2);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        public IBinder asBinder() {
            return this.f4859a.getBinder();
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* renamed from: a */
        public void mo38027a() throws RemoteException {
            m38026a(2, null);
        }

        @Override // androidx.media.MediaBrowserServiceCompat.ServiceCallbacks
        /* renamed from: a */
        public void mo38024a(String str, List<MediaBrowserCompat.MediaItem> list, Bundle bundle, Bundle bundle2) throws RemoteException {
            Bundle bundle3 = new Bundle();
            bundle3.putString("data_media_item_id", str);
            bundle3.putBundle("data_options", bundle);
            bundle3.putBundle("data_notify_children_changed_options", bundle2);
            if (list != null) {
                bundle3.putParcelableArrayList("data_media_item_list", list instanceof ArrayList ? (ArrayList) list : new ArrayList<>(list));
            }
            m38026a(3, bundle3);
        }

        /* renamed from: a */
        public final void m38026a(int i, Bundle bundle) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 2;
            obtain.setData(bundle);
            this.f4859a.send(obtain);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class ResultWrapper<T> {

        /* renamed from: a */
        public MediaBrowserService.Result f4828a;

        public ResultWrapper(MediaBrowserService.Result result) {
            this.f4828a = result;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public void m38038a(T t) {
            if (t instanceof List) {
                this.f4828a.sendResult(m38037a((List) t));
            } else if (t instanceof Parcel) {
                Parcel parcel = (Parcel) t;
                parcel.setDataPosition(0);
                this.f4828a.sendResult(MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            } else {
                this.f4828a.sendResult(null);
            }
        }

        /* renamed from: a */
        public List<MediaBrowser.MediaItem> m38037a(List<Parcel> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (Parcel parcel : list) {
                parcel.setDataPosition(0);
                arrayList.add((MediaBrowser.MediaItem) MediaBrowser.MediaItem.CREATOR.createFromParcel(parcel));
                parcel.recycle();
            }
            return arrayList;
        }
    }

    /* renamed from: a */
    public void m38071a(String str, ConnectionRecord connectionRecord, IBinder iBinder, Bundle bundle) {
        List<Pair<IBinder, Bundle>> list = connectionRecord.f4801g.get(str);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (Pair<IBinder, Bundle> pair : list) {
            if (iBinder == pair.f3516a && MediaBrowserCompatUtils.m38081a(bundle, pair.f3517b)) {
                return;
            }
        }
        list.add(new Pair<>(iBinder, bundle));
        connectionRecord.f4801g.put(str, list);
        m38073a(str, connectionRecord, bundle, (Bundle) null);
        this.f4783f = connectionRecord;
        m38076a(str, bundle);
        this.f4783f = null;
    }

    /* renamed from: a */
    public boolean m38072a(String str, ConnectionRecord connectionRecord, IBinder iBinder) {
        boolean z = true;
        boolean z2 = false;
        try {
            if (iBinder == null) {
                if (connectionRecord.f4801g.remove(str) == null) {
                    z = false;
                }
                return z;
            }
            List<Pair<IBinder, Bundle>> list = connectionRecord.f4801g.get(str);
            if (list != null) {
                Iterator<Pair<IBinder, Bundle>> it = list.iterator();
                while (it.hasNext()) {
                    if (iBinder == it.next().f3516a) {
                        it.remove();
                        z2 = true;
                    }
                }
                if (list.size() == 0) {
                    connectionRecord.f4801g.remove(str);
                }
            }
            return z2;
        } finally {
            this.f4783f = connectionRecord;
            m38079a(str);
            this.f4783f = null;
        }
    }

    /* renamed from: a */
    public void m38073a(final String str, final ConnectionRecord connectionRecord, final Bundle bundle, final Bundle bundle2) {
        Result<List<MediaBrowserCompat.MediaItem>> result = new Result<List<MediaBrowserCompat.MediaItem>>(str) { // from class: androidx.media.MediaBrowserServiceCompat.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38042a(List<MediaBrowserCompat.MediaItem> list) {
                if (MediaBrowserServiceCompat.this.f4782e.get(connectionRecord.f4800f.asBinder()) == connectionRecord) {
                    if ((m38045a() & 1) != 0) {
                        list = MediaBrowserServiceCompat.this.m38067a(list, bundle);
                    }
                    try {
                        connectionRecord.f4800f.mo38024a(str, list, bundle, bundle2);
                    } catch (RemoteException unused) {
                        Log.w("MBServiceCompat", "Calling onLoadChildren() failed for id=" + str + " package=" + connectionRecord.f4795a);
                    }
                } else if (MediaBrowserServiceCompat.f4778a) {
                    Log.d("MBServiceCompat", "Not sending onLoadChildren result for connection that has been disconnected. pkg=" + connectionRecord.f4795a + " id=" + str);
                }
            }
        };
        this.f4783f = connectionRecord;
        if (bundle == null) {
            m38069a(str, result);
        } else {
            m38068a(str, result, bundle);
        }
        this.f4783f = null;
        if (!result.m38041b()) {
            throw new IllegalStateException("onLoadChildren must call detach() or sendResult() before returning for package=" + connectionRecord.f4795a + " id=" + str);
        }
    }

    /* renamed from: a */
    public List<MediaBrowserCompat.MediaItem> m38067a(List<MediaBrowserCompat.MediaItem> list, Bundle bundle) {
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
    public void m38070a(String str, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<MediaBrowserCompat.MediaItem> result = new Result<MediaBrowserCompat.MediaItem>(str) { // from class: androidx.media.MediaBrowserServiceCompat.2
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo38042a(MediaBrowserCompat.MediaItem mediaItem) {
                if ((m38045a() & 2) != 0) {
                    resultReceiver.send(-1, null);
                    return;
                }
                Bundle bundle = new Bundle();
                bundle.putParcelable("media_item", mediaItem);
                resultReceiver.send(0, bundle);
            }
        };
        this.f4783f = connectionRecord;
        m38064b(str, result);
        this.f4783f = null;
        if (!result.m38041b()) {
            throw new IllegalStateException("onLoadItem must call detach() or sendResult() before returning for id=" + str);
        }
    }

    /* renamed from: a */
    public void m38075a(String str, Bundle bundle, ConnectionRecord connectionRecord, final ResultReceiver resultReceiver) {
        Result<Bundle> result = new Result<Bundle>(str) { // from class: androidx.media.MediaBrowserServiceCompat.4
            /* renamed from: c */
            public void mo38042a(Bundle bundle2) {
                resultReceiver.send(0, bundle2);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // androidx.media.MediaBrowserServiceCompat.Result
            /* renamed from: a */
            public void mo38043a(Bundle bundle2) {
                resultReceiver.send(-1, bundle2);
            }
        };
        this.f4783f = connectionRecord;
        m38074a(str, bundle, result);
        this.f4783f = null;
        if (!result.m38041b()) {
            throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
        }
    }
}
