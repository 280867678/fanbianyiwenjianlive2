package android.support.p000v4.media;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.media.browse.MediaBrowser;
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
import android.support.p000v4.media.session.MediaSessionCompat;
import android.support.p000v4.p001os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.collection.ArrayMap;
import androidx.core.app.BundleCompat;
import androidx.media.MediaBrowserCompatUtils;
import androidx.media.MediaBrowserProtocol;
import androidx.media.MediaBrowserServiceCompat;
import com.google.android.exoplayer2.util.Oooo000;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: android.support.v4.media.MediaBrowserCompat */
/* loaded from: classes7.dex */
public final class MediaBrowserCompat {
    public static final boolean OooO0O0 = Log.isLoggable("MediaBrowserCompat", 3);
    public final OooO OooO00o;

    /* renamed from: android.support.v4.media.MediaBrowserCompat$CustomActionResultReceiver */
    /* loaded from: classes7.dex */
    public static class CustomActionResultReceiver extends ResultReceiver {
        public final OooO0OO OooO;
        public final String OooO0oO;
        public final Bundle OooO0oo;

        @Override // android.support.p000v4.p001os.ResultReceiver
        public void OooO00o(int i, Bundle bundle) {
            if (this.OooO != null) {
                MediaSessionCompat.OooO00o(bundle);
                if (i == -1) {
                    this.OooO.OooO00o(this.OooO0oO, this.OooO0oo, bundle);
                } else if (i == 0) {
                    this.OooO.OooO0OO(this.OooO0oO, this.OooO0oo, bundle);
                } else if (i != 1) {
                    String str = "Unknown result code: " + i + " (extras=" + this.OooO0oo + ", resultData=" + bundle + ")";
                } else {
                    this.OooO.OooO0O0(this.OooO0oO, this.OooO0oo, bundle);
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$ItemReceiver */
    /* loaded from: classes7.dex */
    public static class ItemReceiver extends ResultReceiver {
        public final String OooO0oO;
        public final OooO0o OooO0oo;

        @Override // android.support.p000v4.p001os.ResultReceiver
        public void OooO00o(int i, Bundle bundle) {
            MediaSessionCompat.OooO00o(bundle);
            if (i != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_MEDIA_ITEM)) {
                this.OooO0oo.OooO00o(this.OooO0oO);
                return;
            }
            Parcelable parcelable = bundle.getParcelable(MediaBrowserServiceCompat.KEY_MEDIA_ITEM);
            if (parcelable == null || (parcelable instanceof MediaItem)) {
                this.OooO0oo.OooO0O0((MediaItem) parcelable);
            } else {
                this.OooO0oo.OooO00o(this.OooO0oO);
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO */
    /* loaded from: classes7.dex */
    public interface OooO {
        @NonNull
        MediaSessionCompat.Token OooO00o();

        void OooO0o0();

        void disconnect();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO00o */
    /* loaded from: classes7.dex */
    public static class OooO00o extends Handler {
        public final WeakReference<OooOOOO> OooO00o;
        public WeakReference<Messenger> OooO0O0;

        public OooO00o(OooOOOO oooOOOO) {
            this.OooO00o = new WeakReference<>(oooOOOO);
        }

        public void OooO00o(Messenger messenger) {
            this.OooO0O0 = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<Messenger> weakReference = this.OooO0O0;
            if (weakReference != null && weakReference.get() != null && this.OooO00o.get() != null) {
                Bundle data = message.getData();
                MediaSessionCompat.OooO00o(data);
                OooOOOO oooOOOO = this.OooO00o.get();
                Messenger messenger = this.OooO0O0.get();
                try {
                    int i = message.what;
                    if (i == 1) {
                        Bundle bundle = data.getBundle(MediaBrowserProtocol.DATA_ROOT_HINTS);
                        MediaSessionCompat.OooO00o(bundle);
                        oooOOOO.OooO0O0(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), (MediaSessionCompat.Token) data.getParcelable(MediaBrowserProtocol.DATA_MEDIA_SESSION_TOKEN), bundle);
                    } else if (i == 2) {
                        oooOOOO.OooO0o(messenger);
                    } else if (i != 3) {
                        String str = "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1;
                    } else {
                        Bundle bundle2 = data.getBundle(MediaBrowserProtocol.DATA_OPTIONS);
                        MediaSessionCompat.OooO00o(bundle2);
                        Bundle bundle3 = data.getBundle(MediaBrowserProtocol.DATA_NOTIFY_CHILDREN_CHANGED_OPTIONS);
                        MediaSessionCompat.OooO00o(bundle3);
                        oooOOOO.OooO0OO(messenger, data.getString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID), data.getParcelableArrayList(MediaBrowserProtocol.DATA_MEDIA_ITEM_LIST), bundle2, bundle3);
                    }
                } catch (BadParcelableException unused) {
                    if (message.what == 1) {
                        oooOOOO.OooO0o(messenger);
                    }
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO0O0 */
    /* loaded from: classes7.dex */
    public static class OooO0O0 {
        public final MediaBrowser.ConnectionCallback mConnectionCallbackFwk;
        public AbstractC2782OooO0O0 mConnectionCallbackInternal;

        @RequiresApi(21)
        /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO0O0$OooO00o */
        /* loaded from: classes7.dex */
        public class OooO00o extends MediaBrowser.ConnectionCallback {
            public OooO00o() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                AbstractC2782OooO0O0 oooO0O0 = OooO0O0.this.mConnectionCallbackInternal;
                if (oooO0O0 != null) {
                    oooO0O0.OooO0oO();
                }
                OooO0O0.this.onConnected();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                AbstractC2782OooO0O0 oooO0O0 = OooO0O0.this.mConnectionCallbackInternal;
                if (oooO0O0 != null) {
                    oooO0O0.OooO0oo();
                }
                OooO0O0.this.onConnectionFailed();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                AbstractC2782OooO0O0 oooO0O0 = OooO0O0.this.mConnectionCallbackInternal;
                if (oooO0O0 != null) {
                    oooO0O0.OooO0Oo();
                }
                OooO0O0.this.onConnectionSuspended();
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO0O0$OooO0O0  reason: collision with other inner class name */
        /* loaded from: classes7.dex */
        public interface AbstractC2782OooO0O0 {
            void OooO0Oo();

            void OooO0oO();

            void OooO0oo();
        }

        public OooO0O0() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.mConnectionCallbackFwk = new OooO00o();
            } else {
                this.mConnectionCallbackFwk = null;
            }
        }

        public abstract void onConnected();

        public abstract void onConnectionFailed();

        public abstract void onConnectionSuspended();

        public void setInternalConnectionCallback(AbstractC2782OooO0O0 oooO0O0) {
            this.mConnectionCallbackInternal = oooO0O0;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO0OO */
    /* loaded from: classes7.dex */
    public static abstract class OooO0OO {
        public abstract void OooO00o(String str, Bundle bundle, Bundle bundle2);

        public abstract void OooO0O0(String str, Bundle bundle, Bundle bundle2);

        public abstract void OooO0OO(String str, Bundle bundle, Bundle bundle2);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooO0o */
    /* loaded from: classes7.dex */
    public static abstract class OooO0o {
        public abstract void OooO00o(@NonNull String str);

        public abstract void OooO0O0(MediaItem mediaItem);
    }

    @RequiresApi(21)
    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOO0 */
    /* loaded from: classes7.dex */
    public static class OooOO0 implements OooO, OooOOOO, OooO0O0.AbstractC2782OooO0O0 {
        public Bundle OooO;
        public final Context OooO00o;
        public final MediaBrowser OooO0O0;
        public final Bundle OooO0OO;
        public OooOo OooO0o;
        public Messenger OooO0oO;
        public MediaSessionCompat.Token OooO0oo;
        public final OooO00o OooO0Oo = new OooO00o(this);
        public final ArrayMap<String, Oooo000> OooO0o0 = new ArrayMap<>();

        public OooOO0(Context context, ComponentName componentName, OooO0O0 oooO0O0, Bundle bundle) {
            this.OooO00o = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.OooO0OO = bundle2;
            bundle2.putInt(MediaBrowserProtocol.EXTRA_CLIENT_VERSION, 1);
            oooO0O0.setInternalConnectionCallback(this);
            this.OooO0O0 = new MediaBrowser(context, componentName, oooO0O0.mConnectionCallbackFwk, this.OooO0OO);
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        @NonNull
        public MediaSessionCompat.Token OooO00o() {
            if (this.OooO0oo == null) {
                this.OooO0oo = MediaSessionCompat.Token.OooO00o(this.OooO0O0.getSessionToken());
            }
            return this.OooO0oo;
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0O0(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0OO(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (this.OooO0oO == messenger) {
                Oooo000 oooo000 = this.OooO0o0.get(str);
                if (oooo000 != null) {
                    Oooo0 OooO00o = oooo000.OooO00o(bundle);
                    if (OooO00o == null) {
                        return;
                    }
                    if (bundle == null) {
                        if (list == null) {
                            OooO00o.OooO0OO(str);
                            return;
                        }
                        this.OooO = bundle2;
                        OooO00o.OooO00o(str, list);
                    } else if (list == null) {
                        OooO00o.OooO0Oo(str, bundle);
                    } else {
                        this.OooO = bundle2;
                        OooO00o.OooO0O0(str, list, bundle);
                    }
                } else if (MediaBrowserCompat.OooO0O0) {
                    String str2 = "onLoadChildren for id that isn't subscribed id=" + str;
                }
            }
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO0O0.AbstractC2782OooO0O0
        public void OooO0Oo() {
            this.OooO0o = null;
            this.OooO0oO = null;
            this.OooO0oo = null;
            this.OooO0Oo.OooO00o(null);
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0o(Messenger messenger) {
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        public void OooO0o0() {
            this.OooO0O0.connect();
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO0O0.AbstractC2782OooO0O0
        public void OooO0oO() {
            try {
                Bundle extras = this.OooO0O0.getExtras();
                if (extras != null) {
                    extras.getInt(MediaBrowserProtocol.EXTRA_SERVICE_VERSION, 0);
                    IBinder binder = BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_MESSENGER_BINDER);
                    if (binder != null) {
                        this.OooO0o = new OooOo(binder, this.OooO0OO);
                        Messenger messenger = new Messenger(this.OooO0Oo);
                        this.OooO0oO = messenger;
                        this.OooO0Oo.OooO00o(messenger);
                        try {
                            this.OooO0o.OooO0Oo(this.OooO00o, this.OooO0oO);
                        } catch (RemoteException unused) {
                        }
                    }
                    com.google.android.exoplayer2.util.Oooo000 OooOOoo = Oooo000.OooO00o.OooOOoo(BundleCompat.getBinder(extras, MediaBrowserProtocol.EXTRA_SESSION_BINDER));
                    if (OooOOoo != null) {
                        this.OooO0oo = MediaSessionCompat.Token.OooO0O0(this.OooO0O0.getSessionToken(), OooOOoo);
                    }
                }
            } catch (IllegalStateException unused2) {
            }
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO0O0.AbstractC2782OooO0O0
        public void OooO0oo() {
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        public void disconnect() {
            Messenger messenger;
            OooOo oooOo = this.OooO0o;
            if (!(oooOo == null || (messenger = this.OooO0oO) == null)) {
                try {
                    oooOo.OooO0o(messenger);
                } catch (RemoteException unused) {
                }
            }
            this.OooO0O0.disconnect();
        }
    }

    @RequiresApi(23)
    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOO0O */
    /* loaded from: classes7.dex */
    public static class OooOO0O extends OooOO0 {
        public OooOO0O(Context context, ComponentName componentName, OooO0O0 oooO0O0, Bundle bundle) {
            super(context, componentName, oooO0O0, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO */
    /* loaded from: classes7.dex */
    public static class OooOOO implements OooO, OooOOOO {
        public OooOo OooO;
        public final Context OooO00o;
        public final ComponentName OooO0O0;
        public final OooO0O0 OooO0OO;
        public final Bundle OooO0Oo;
        public OooO0OO OooO0oo;
        public Messenger OooOO0;
        public String OooOO0O;
        public MediaSessionCompat.Token OooOO0o;
        public Bundle OooOOO;
        public Bundle OooOOO0;
        public final OooO00o OooO0o0 = new OooO00o(this);
        public final ArrayMap<String, Oooo000> OooO0o = new ArrayMap<>();
        public int OooO0oO = 1;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO$OooO00o */
        /* loaded from: classes7.dex */
        public class OooO00o implements Runnable {
            public OooO00o() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OooOOO oooOOO = OooOOO.this;
                if (oooOOO.OooO0oO != 0) {
                    oooOOO.OooO0oO = 2;
                    if (!MediaBrowserCompat.OooO0O0 || oooOOO.OooO0oo == null) {
                        OooOOO oooOOO2 = OooOOO.this;
                        if (oooOOO2.OooO != null) {
                            throw new RuntimeException("mServiceBinderWrapper should be null. Instead it is " + OooOOO.this.OooO);
                        } else if (oooOOO2.OooOO0 == null) {
                            Intent intent = new Intent(MediaBrowserServiceCompat.SERVICE_INTERFACE);
                            intent.setComponent(OooOOO.this.OooO0O0);
                            OooOOO oooOOO3 = OooOOO.this;
                            oooOOO3.OooO0oo = new OooO0OO();
                            boolean z = false;
                            try {
                                z = OooOOO.this.OooO00o.bindService(intent, OooOOO.this.OooO0oo, 1);
                            } catch (Exception unused) {
                                String str = "Failed binding to service " + OooOOO.this.OooO0O0;
                            }
                            if (!z) {
                                OooOOO.this.OooO0oO();
                                OooOOO.this.OooO0OO.onConnectionFailed();
                            }
                            if (MediaBrowserCompat.OooO0O0) {
                                OooOOO.this.OooO0Oo();
                            }
                        } else {
                            throw new RuntimeException("mCallbacksMessenger should be null. Instead it is " + OooOOO.this.OooOO0);
                        }
                    } else {
                        throw new RuntimeException("mServiceConnection should be null. Instead it is " + OooOOO.this.OooO0oo);
                    }
                }
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO$OooO0O0 */
        /* loaded from: classes7.dex */
        public class OooO0O0 implements Runnable {
            public OooO0O0() {
            }

            @Override // java.lang.Runnable
            public void run() {
                OooOOO oooOOO = OooOOO.this;
                Messenger messenger = oooOOO.OooOO0;
                if (messenger != null) {
                    try {
                        oooOOO.OooO.OooO0OO(messenger);
                    } catch (RemoteException unused) {
                        String str = "RemoteException during connect for " + OooOOO.this.OooO0O0;
                    }
                }
                OooOOO oooOOO2 = OooOOO.this;
                int i = oooOOO2.OooO0oO;
                oooOOO2.OooO0oO();
                if (i != 0) {
                    OooOOO.this.OooO0oO = i;
                }
                if (MediaBrowserCompat.OooO0O0) {
                    OooOOO.this.OooO0Oo();
                }
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO$OooO0OO */
        /* loaded from: classes7.dex */
        public class OooO0OO implements ServiceConnection {

            /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO$OooO0OO$OooO00o */
            /* loaded from: classes7.dex */
            public class OooO00o implements Runnable {
                public final /* synthetic */ ComponentName OooO0Oo;
                public final /* synthetic */ IBinder OooO0o0;

                public OooO00o(ComponentName componentName, IBinder iBinder) {
                    this.OooO0Oo = componentName;
                    this.OooO0o0 = iBinder;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (MediaBrowserCompat.OooO0O0) {
                        String str = "MediaServiceConnection.onServiceConnected name=" + this.OooO0Oo + " binder=" + this.OooO0o0;
                        OooOOO.this.OooO0Oo();
                    }
                    if (OooO0OO.this.OooO00o("onServiceConnected")) {
                        OooOOO oooOOO = OooOOO.this;
                        oooOOO.OooO = new OooOo(this.OooO0o0, oooOOO.OooO0Oo);
                        OooOOO.this.OooOO0 = new Messenger(OooOOO.this.OooO0o0);
                        OooOOO oooOOO2 = OooOOO.this;
                        oooOOO2.OooO0o0.OooO00o(oooOOO2.OooOO0);
                        OooOOO.this.OooO0oO = 2;
                        try {
                            if (MediaBrowserCompat.OooO0O0) {
                                OooOOO.this.OooO0Oo();
                            }
                            OooOOO.this.OooO.OooO0O0(OooOOO.this.OooO00o, OooOOO.this.OooOO0);
                        } catch (RemoteException unused) {
                            String str2 = "RemoteException during connect for " + OooOOO.this.OooO0O0;
                            if (MediaBrowserCompat.OooO0O0) {
                                OooOOO.this.OooO0Oo();
                            }
                        }
                    }
                }
            }

            /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO$OooO0OO$OooO0O0 */
            /* loaded from: classes7.dex */
            public class OooO0O0 implements Runnable {
                public final /* synthetic */ ComponentName OooO0Oo;

                public OooO0O0(ComponentName componentName) {
                    this.OooO0Oo = componentName;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (MediaBrowserCompat.OooO0O0) {
                        String str = "MediaServiceConnection.onServiceDisconnected name=" + this.OooO0Oo + " this=" + this + " mServiceConnection=" + OooOOO.this.OooO0oo;
                        OooOOO.this.OooO0Oo();
                    }
                    if (OooO0OO.this.OooO00o("onServiceDisconnected")) {
                        OooOOO oooOOO = OooOOO.this;
                        oooOOO.OooO = null;
                        oooOOO.OooOO0 = null;
                        oooOOO.OooO0o0.OooO00o(null);
                        OooOOO oooOOO2 = OooOOO.this;
                        oooOOO2.OooO0oO = 4;
                        oooOOO2.OooO0OO.onConnectionSuspended();
                    }
                }
            }

            public OooO0OO() {
            }

            public boolean OooO00o(String str) {
                int i;
                OooOOO oooOOO = OooOOO.this;
                if (oooOOO.OooO0oo == this && (i = oooOOO.OooO0oO) != 0 && i != 1) {
                    return true;
                }
                int i2 = OooOOO.this.OooO0oO;
                if (i2 == 0 || i2 == 1) {
                    return false;
                }
                String str2 = str + " for " + OooOOO.this.OooO0O0 + " with mServiceConnection=" + OooOOO.this.OooO0oo + " this=" + this;
                return false;
            }

            public final void OooO0O0(Runnable runnable) {
                if (Thread.currentThread() == OooOOO.this.OooO0o0.getLooper().getThread()) {
                    runnable.run();
                } else {
                    OooOOO.this.OooO0o0.post(runnable);
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                OooO0O0(new OooO00o(componentName, iBinder));
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                OooO0O0(new OooO0O0(componentName));
            }
        }

        public OooOOO(Context context, ComponentName componentName, OooO0O0 oooO0O0, Bundle bundle) {
            if (context == null) {
                throw new IllegalArgumentException("context must not be null");
            } else if (componentName == null) {
                throw new IllegalArgumentException("service component must not be null");
            } else if (oooO0O0 != null) {
                this.OooO00o = context;
                this.OooO0O0 = componentName;
                this.OooO0OO = oooO0O0;
                this.OooO0Oo = bundle == null ? null : new Bundle(bundle);
            } else {
                throw new IllegalArgumentException("connection callback must not be null");
            }
        }

        public static String OooO0oo(int i) {
            if (i == 0) {
                return "CONNECT_STATE_DISCONNECTING";
            }
            if (i == 1) {
                return "CONNECT_STATE_DISCONNECTED";
            }
            if (i == 2) {
                return "CONNECT_STATE_CONNECTING";
            }
            if (i == 3) {
                return "CONNECT_STATE_CONNECTED";
            }
            if (i == 4) {
                return "CONNECT_STATE_SUSPENDED";
            }
            return "UNKNOWN/" + i;
        }

        public boolean OooO() {
            return this.OooO0oO == 3;
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        @NonNull
        public MediaSessionCompat.Token OooO00o() {
            if (OooO()) {
                return this.OooOO0o;
            }
            throw new IllegalStateException("getSessionToken() called while not connected(state=" + this.OooO0oO + ")");
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0O0(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
            if (OooOO0(messenger, "onConnect")) {
                if (this.OooO0oO != 2) {
                    String str2 = "onConnect from service while mState=" + OooO0oo(this.OooO0oO) + "... ignoring";
                    return;
                }
                this.OooOO0O = str;
                this.OooOO0o = token;
                this.OooOOO0 = bundle;
                this.OooO0oO = 3;
                if (MediaBrowserCompat.OooO0O0) {
                    OooO0Oo();
                }
                this.OooO0OO.onConnected();
                try {
                    for (Map.Entry<String, Oooo000> entry : this.OooO0o.entrySet()) {
                        String key = entry.getKey();
                        Oooo000 value = entry.getValue();
                        List<Oooo0> OooO0O02 = value.OooO0O0();
                        List<Bundle> OooO0OO2 = value.OooO0OO();
                        for (int i = 0; i < OooO0O02.size(); i++) {
                            this.OooO.OooO00o(key, OooO0O02.get(i).OooO00o, OooO0OO2.get(i), this.OooOO0);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0OO(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2) {
            if (OooOO0(messenger, "onLoadChildren")) {
                if (MediaBrowserCompat.OooO0O0) {
                    String str2 = "onLoadChildren for " + this.OooO0O0 + " id=" + str;
                }
                Oooo000 oooo000 = this.OooO0o.get(str);
                if (oooo000 != null) {
                    Oooo0 OooO00o2 = oooo000.OooO00o(bundle);
                    if (OooO00o2 == null) {
                        return;
                    }
                    if (bundle == null) {
                        if (list == null) {
                            OooO00o2.OooO0OO(str);
                            return;
                        }
                        this.OooOOO = bundle2;
                        OooO00o2.OooO00o(str, list);
                    } else if (list == null) {
                        OooO00o2.OooO0Oo(str, bundle);
                    } else {
                        this.OooOOO = bundle2;
                        OooO00o2.OooO0O0(str, list, bundle);
                    }
                } else if (MediaBrowserCompat.OooO0O0) {
                    String str3 = "onLoadChildren for id that isn't subscribed id=" + str;
                }
            }
        }

        public void OooO0Oo() {
            String str = "  mServiceComponent=" + this.OooO0O0;
            String str2 = "  mCallback=" + this.OooO0OO;
            String str3 = "  mRootHints=" + this.OooO0Oo;
            String str4 = "  mState=" + OooO0oo(this.OooO0oO);
            String str5 = "  mServiceConnection=" + this.OooO0oo;
            String str6 = "  mServiceBinderWrapper=" + this.OooO;
            String str7 = "  mCallbacksMessenger=" + this.OooOO0;
            String str8 = "  mRootId=" + this.OooOO0O;
            String str9 = "  mMediaSessionToken=" + this.OooOO0o;
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooOOOO
        public void OooO0o(Messenger messenger) {
            String str = "onConnectFailed for " + this.OooO0O0;
            if (OooOO0(messenger, "onConnectFailed")) {
                if (this.OooO0oO != 2) {
                    String str2 = "onConnect from service while mState=" + OooO0oo(this.OooO0oO) + "... ignoring";
                    return;
                }
                OooO0oO();
                this.OooO0OO.onConnectionFailed();
            }
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        public void OooO0o0() {
            int i = this.OooO0oO;
            if (i == 0 || i == 1) {
                this.OooO0oO = 2;
                this.OooO0o0.post(new OooO00o());
                return;
            }
            throw new IllegalStateException("connect() called while neigther disconnecting nor disconnected (state=" + OooO0oo(this.OooO0oO) + ")");
        }

        public void OooO0oO() {
            OooO0OO oooO0OO = this.OooO0oo;
            if (oooO0OO != null) {
                this.OooO00o.unbindService(oooO0OO);
            }
            this.OooO0oO = 1;
            this.OooO0oo = null;
            this.OooO = null;
            this.OooOO0 = null;
            this.OooO0o0.OooO00o(null);
            this.OooOO0O = null;
            this.OooOO0o = null;
        }

        public final boolean OooOO0(Messenger messenger, String str) {
            int i;
            if (this.OooOO0 == messenger && (i = this.OooO0oO) != 0 && i != 1) {
                return true;
            }
            int i2 = this.OooO0oO;
            if (i2 == 0 || i2 == 1) {
                return false;
            }
            String str2 = str + " for " + this.OooO0O0 + " with mCallbacksMessenger=" + this.OooOO0 + " this=" + this;
            return false;
        }

        @Override // android.support.p000v4.media.MediaBrowserCompat.OooO
        public void disconnect() {
            this.OooO0oO = 0;
            this.OooO0o0.post(new OooO0O0());
        }
    }

    @RequiresApi(26)
    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOO0 */
    /* loaded from: classes7.dex */
    public static class OooOOO0 extends OooOO0O {
        public OooOOO0(Context context, ComponentName componentName, OooO0O0 oooO0O0, Bundle bundle) {
            super(context, componentName, oooO0O0, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOOOO */
    /* loaded from: classes7.dex */
    public interface OooOOOO {
        void OooO0O0(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);

        void OooO0OO(Messenger messenger, String str, List list, Bundle bundle, Bundle bundle2);

        void OooO0o(Messenger messenger);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOo */
    /* loaded from: classes7.dex */
    public static class OooOo {
        public Messenger OooO00o;
        public Bundle OooO0O0;

        public OooOo(IBinder iBinder, Bundle bundle) {
            this.OooO00o = new Messenger(iBinder);
            this.OooO0O0 = bundle;
        }

        public void OooO00o(String str, IBinder iBinder, Bundle bundle, Messenger messenger) throws RemoteException {
            Bundle bundle2 = new Bundle();
            bundle2.putString(MediaBrowserProtocol.DATA_MEDIA_ITEM_ID, str);
            BundleCompat.putBinder(bundle2, MediaBrowserProtocol.DATA_CALLBACK_TOKEN, iBinder);
            bundle2.putBundle(MediaBrowserProtocol.DATA_OPTIONS, bundle);
            OooO0o0(3, bundle2, messenger);
        }

        public void OooO0O0(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
            bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, this.OooO0O0);
            OooO0o0(1, bundle, messenger);
        }

        public void OooO0OO(Messenger messenger) throws RemoteException {
            OooO0o0(2, null, messenger);
        }

        public void OooO0Oo(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString(MediaBrowserProtocol.DATA_PACKAGE_NAME, context.getPackageName());
            bundle.putBundle(MediaBrowserProtocol.DATA_ROOT_HINTS, this.OooO0O0);
            OooO0o0(6, bundle, messenger);
        }

        public void OooO0o(Messenger messenger) throws RemoteException {
            OooO0o0(7, null, messenger);
        }

        public final void OooO0o0(int i, Bundle bundle, Messenger messenger) throws RemoteException {
            Message obtain = Message.obtain();
            obtain.what = i;
            obtain.arg1 = 1;
            obtain.setData(bundle);
            obtain.replyTo = messenger;
            this.OooO00o.send(obtain);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$OooOo00 */
    /* loaded from: classes7.dex */
    public static abstract class OooOo00 {
        public abstract void OooO00o(@NonNull String str, Bundle bundle);

        public abstract void OooO0O0(@NonNull String str, Bundle bundle, @NonNull List<MediaItem> list);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$Oooo0 */
    /* loaded from: classes7.dex */
    public static abstract class Oooo0 {
        public final IBinder OooO00o = new Binder();
        public WeakReference<Oooo000> OooO0O0;

        @RequiresApi(21)
        /* renamed from: android.support.v4.media.MediaBrowserCompat$Oooo0$OooO00o */
        /* loaded from: classes7.dex */
        public class OooO00o extends MediaBrowser.SubscriptionCallback {
            public OooO00o() {
            }

            public List<MediaItem> OooO00o(List<MediaItem> list, Bundle bundle) {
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

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<Oooo000> weakReference = Oooo0.this.OooO0O0;
                Oooo000 oooo000 = weakReference == null ? null : weakReference.get();
                if (oooo000 == null) {
                    Oooo0.this.OooO00o(str, MediaItem.OooO0O0(list));
                    return;
                }
                List<MediaItem> OooO0O0 = MediaItem.OooO0O0(list);
                List<Oooo0> OooO0O02 = oooo000.OooO0O0();
                List<Bundle> OooO0OO = oooo000.OooO0OO();
                for (int i = 0; i < OooO0O02.size(); i++) {
                    Bundle bundle = OooO0OO.get(i);
                    if (bundle == null) {
                        Oooo0.this.OooO00o(str, OooO0O0);
                    } else {
                        Oooo0.this.OooO0O0(str, OooO00o(OooO0O0, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str) {
                Oooo0.this.OooO0OO(str);
            }
        }

        @RequiresApi(26)
        /* renamed from: android.support.v4.media.MediaBrowserCompat$Oooo0$OooO0O0 */
        /* loaded from: classes7.dex */
        public class OooO0O0 extends OooO00o {
            public OooO0O0() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.OooO00o(bundle);
                Oooo0.this.OooO0O0(str, MediaItem.OooO0O0(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.OooO00o(bundle);
                Oooo0.this.OooO0Oo(str, bundle);
            }
        }

        public Oooo0() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                new OooO0O0();
            } else if (i >= 21) {
                new OooO00o();
            }
        }

        public void OooO00o(@NonNull String str, @NonNull List<MediaItem> list) {
        }

        public void OooO0O0(@NonNull String str, @NonNull List<MediaItem> list, @NonNull Bundle bundle) {
        }

        public void OooO0OO(@NonNull String str) {
        }

        public void OooO0Oo(@NonNull String str, @NonNull Bundle bundle) {
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$Oooo000 */
    /* loaded from: classes7.dex */
    public static class Oooo000 {
        public final List<Oooo0> OooO00o = new ArrayList();
        public final List<Bundle> OooO0O0 = new ArrayList();

        public Oooo0 OooO00o(Bundle bundle) {
            for (int i = 0; i < this.OooO0O0.size(); i++) {
                if (MediaBrowserCompatUtils.areSameOptions(this.OooO0O0.get(i), bundle)) {
                    return this.OooO00o.get(i);
                }
            }
            return null;
        }

        public List<Oooo0> OooO0O0() {
            return this.OooO00o;
        }

        public List<Bundle> OooO0OO() {
            return this.OooO0O0;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$SearchResultReceiver */
    /* loaded from: classes7.dex */
    public static class SearchResultReceiver extends ResultReceiver {
        public final OooOo00 OooO;
        public final String OooO0oO;
        public final Bundle OooO0oo;

        @Override // android.support.p000v4.p001os.ResultReceiver
        public void OooO00o(int i, Bundle bundle) {
            MediaSessionCompat.OooO00o(bundle);
            if (i != 0 || bundle == null || !bundle.containsKey(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS)) {
                this.OooO.OooO00o(this.OooO0oO, this.OooO0oo);
                return;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray(MediaBrowserServiceCompat.KEY_SEARCH_RESULTS);
            ArrayList arrayList = null;
            if (parcelableArray != null) {
                arrayList = new ArrayList();
                for (Parcelable parcelable : parcelableArray) {
                    arrayList.add((MediaItem) parcelable);
                }
            }
            this.OooO.OooO0O0(this.OooO0oO, this.OooO0oo, arrayList);
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, OooO0O0 oooO0O0, Bundle bundle) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            this.OooO00o = new OooOOO0(context, componentName, oooO0O0, bundle);
        } else if (i >= 23) {
            this.OooO00o = new OooOO0O(context, componentName, oooO0O0, bundle);
        } else if (i >= 21) {
            this.OooO00o = new OooOO0(context, componentName, oooO0O0, bundle);
        } else {
            this.OooO00o = new OooOOO(context, componentName, oooO0O0, bundle);
        }
    }

    public void OooO00o() {
        this.OooO00o.OooO0o0();
    }

    public void OooO0O0() {
        this.OooO00o.disconnect();
    }

    @NonNull
    public MediaSessionCompat.Token OooO0OO() {
        return this.OooO00o.OooO00o();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem */
    /* loaded from: classes7.dex */
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new OooO00o();
        public final int OooO0Oo;
        public final MediaDescriptionCompat OooO0o0;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem$OooO00o */
        /* loaded from: classes7.dex */
        public static class OooO00o implements Parcelable.Creator<MediaItem> {
            /* renamed from: OooO00o */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            /* renamed from: OooO0O0 */
            public MediaItem[] newArray(int i) {
                return new MediaItem[i];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            } else if (!TextUtils.isEmpty(mediaDescriptionCompat.OooO0OO())) {
                this.OooO0Oo = i;
                this.OooO0o0 = mediaDescriptionCompat;
            } else {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
        }

        public static MediaItem OooO00o(Object obj) {
            if (obj == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.OooO00o(mediaItem.getDescription()), mediaItem.getFlags());
        }

        public static List<MediaItem> OooO0O0(List<?> list) {
            if (list == null || Build.VERSION.SDK_INT < 21) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(OooO00o(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaItem{mFlags=" + this.OooO0Oo + ", mDescription=" + this.OooO0o0 + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.OooO0Oo);
            this.OooO0o0.writeToParcel(parcel, i);
        }

        public MediaItem(Parcel parcel) {
            this.OooO0Oo = parcel.readInt();
            this.OooO0o0 = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }
}
