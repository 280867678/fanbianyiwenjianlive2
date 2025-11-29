package android.support.p025v4.media.session;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.support.p025v4.app.BundleCompat;
import android.support.p025v4.media.MediaMetadataCompat;
import android.support.p025v4.media.session.IMediaControllerCallback;
import android.support.p025v4.media.session.IMediaSession;
import android.support.p025v4.media.session.MediaControllerCompatApi21;
import android.support.p025v4.media.session.MediaSessionCompat;
import android.util.Log;
import android.view.KeyEvent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* renamed from: android.support.v4.media.session.MediaControllerCompat */
/* loaded from: classes.dex */
public final class MediaControllerCompat {

    /* renamed from: a */
    private final AbstractC0438b f2338a;

    /* renamed from: b */
    private final MediaSessionCompat.Token f2339b;

    /* renamed from: c */
    private final HashSet<AbstractC0434a> f2340c = new HashSet<>();

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$b */
    /* loaded from: classes.dex */
    interface AbstractC0438b {
        /* renamed from: a */
        boolean mo23952a(KeyEvent keyEvent);
    }

    public MediaControllerCompat(Context context, MediaSessionCompat.Token token) throws RemoteException {
        if (token != null) {
            this.f2339b = token;
            if (Build.VERSION.SDK_INT >= 24) {
                this.f2338a = new C0440d(context, token);
            } else if (Build.VERSION.SDK_INT >= 23) {
                this.f2338a = new C0439c(context, token);
            } else if (Build.VERSION.SDK_INT >= 21) {
                this.f2338a = new MediaControllerImplApi21(context, token);
            } else {
                this.f2338a = new C0441e(token);
            }
        } else {
            throw new IllegalArgumentException("sessionToken must not be null");
        }
    }

    /* renamed from: a */
    public boolean m23969a(KeyEvent keyEvent) {
        if (keyEvent != null) {
            return this.f2338a.mo23952a(keyEvent);
        }
        throw new IllegalArgumentException("KeyEvent may not be null");
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0434a implements IBinder.DeathRecipient {

        /* renamed from: a */
        final Object f2347a;

        /* renamed from: b */
        HandlerC0435a f2348b;

        /* renamed from: c */
        IMediaControllerCallback f2349c;

        /* renamed from: a */
        public void m23965a() {
        }

        /* renamed from: a */
        public void m23964a(int i) {
        }

        /* renamed from: a */
        public void m23962a(Bundle bundle) {
        }

        /* renamed from: a */
        public void m23961a(MediaMetadataCompat mediaMetadataCompat) {
        }

        /* renamed from: a */
        public void m23960a(C0442f fVar) {
        }

        /* renamed from: a */
        public void m23959a(PlaybackStateCompat playbackStateCompat) {
        }

        /* renamed from: a */
        public void m23958a(CharSequence charSequence) {
        }

        /* renamed from: a */
        public void m23957a(String str, Bundle bundle) {
        }

        /* renamed from: a */
        public void m23956a(List<MediaSessionCompat.QueueItem> list) {
        }

        /* renamed from: a */
        public void m23955a(boolean z) {
        }

        /* renamed from: b */
        public void m23954b() {
        }

        /* renamed from: b */
        public void m23953b(int i) {
        }

        public AbstractC0434a() {
            if (Build.VERSION.SDK_INT >= 21) {
                this.f2347a = MediaControllerCompatApi21.m23863a(new C0436b(this));
                return;
            }
            BinderC0437c cVar = new BinderC0437c(this);
            this.f2349c = cVar;
            this.f2347a = cVar;
        }

        /* renamed from: a */
        void m23963a(int i, Object obj, Bundle bundle) {
            HandlerC0435a aVar = this.f2348b;
            if (aVar != null) {
                Message obtainMessage = aVar.obtainMessage(i, obj);
                obtainMessage.setData(bundle);
                obtainMessage.sendToTarget();
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$b */
        /* loaded from: classes.dex */
        private static class C0436b implements MediaControllerCompatApi21.AbstractC0453a {

            /* renamed from: a */
            private final WeakReference<AbstractC0434a> f2352a;

            C0436b(AbstractC0434a aVar) {
                this.f2352a = new WeakReference<>(aVar);
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23860a() {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23954b();
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23855a(String str, Bundle bundle) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar == null) {
                    return;
                }
                if (aVar.f2349c == null || Build.VERSION.SDK_INT >= 23) {
                    aVar.m23957a(str, bundle);
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23856a(Object obj) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null && aVar.f2349c == null) {
                    aVar.m23959a(PlaybackStateCompat.m23934a(obj));
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: b */
            public void mo23853b(Object obj) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23961a(MediaMetadataCompat.m24024a(obj));
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23854a(List<?> list) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23956a(MediaSessionCompat.QueueItem.m23949a(list));
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23857a(CharSequence charSequence) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23958a(charSequence);
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23858a(Bundle bundle) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23962a(bundle);
                }
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompatApi21.AbstractC0453a
            /* renamed from: a */
            public void mo23859a(int i, int i2, int i3, int i4, int i5) {
                AbstractC0434a aVar = this.f2352a.get();
                if (aVar != null) {
                    aVar.m23960a(new C0442f(i, i2, i3, i4, i5));
                }
            }
        }

        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$c */
        /* loaded from: classes.dex */
        private static class BinderC0437c extends IMediaControllerCallback.AbstractBinderC0449a {

            /* renamed from: a */
            private final WeakReference<AbstractC0434a> f2353a;

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23918a(boolean z) throws RemoteException {
            }

            BinderC0437c(AbstractC0434a aVar) {
                this.f2353a = new WeakReference<>(aVar);
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23920a(String str, Bundle bundle) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(1, str, bundle);
                }
            }

            /* renamed from: a */
            public void mo23927a() throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(8, null, null);
                }
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23922a(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(2, playbackStateCompat, null);
                }
            }

            /* renamed from: a */
            public void mo23924a(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(3, mediaMetadataCompat, null);
                }
            }

            /* renamed from: a */
            public void mo23919a(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(5, list, null);
                }
            }

            /* renamed from: a */
            public void mo23921a(CharSequence charSequence) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(6, charSequence, null);
                }
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: b */
            public void mo23915b(boolean z) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(11, Boolean.valueOf(z), null);
                }
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23926a(int i) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(9, Integer.valueOf(i), null);
                }
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: b */
            public void mo23916b(int i) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(12, Integer.valueOf(i), null);
                }
            }

            /* renamed from: a */
            public void mo23925a(Bundle bundle) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(7, bundle, null);
                }
            }

            /* renamed from: a */
            public void mo23923a(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(4, parcelableVolumeInfo != null ? new C0442f(parcelableVolumeInfo.f2367a, parcelableVolumeInfo.f2368b, parcelableVolumeInfo.f2369c, parcelableVolumeInfo.f2370d, parcelableVolumeInfo.f2371e) : null, null);
                }
            }

            @Override // android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: b */
            public void mo23917b() throws RemoteException {
                AbstractC0434a aVar = this.f2353a.get();
                if (aVar != null) {
                    aVar.m23963a(13, null, null);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.MediaControllerCompat$a$a */
        /* loaded from: classes.dex */
        public class HandlerC0435a extends Handler {

            /* renamed from: a */
            boolean f2350a;

            /* renamed from: b */
            final /* synthetic */ AbstractC0434a f2351b;

            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (this.f2350a) {
                    switch (message.what) {
                        case 1:
                            Bundle data = message.getData();
                            MediaSessionCompat.m23951a(data);
                            this.f2351b.m23957a((String) message.obj, data);
                            return;
                        case 2:
                            this.f2351b.m23959a((PlaybackStateCompat) message.obj);
                            return;
                        case 3:
                            this.f2351b.m23961a((MediaMetadataCompat) message.obj);
                            return;
                        case 4:
                            this.f2351b.m23960a((C0442f) message.obj);
                            return;
                        case 5:
                            this.f2351b.m23956a((List) message.obj);
                            return;
                        case 6:
                            this.f2351b.m23958a((CharSequence) message.obj);
                            return;
                        case 7:
                            Bundle bundle = (Bundle) message.obj;
                            MediaSessionCompat.m23951a(bundle);
                            this.f2351b.m23962a(bundle);
                            return;
                        case 8:
                            this.f2351b.m23954b();
                            return;
                        case 9:
                            this.f2351b.m23964a(((Integer) message.obj).intValue());
                            return;
                        case 10:
                        default:
                            return;
                        case 11:
                            this.f2351b.m23955a(((Boolean) message.obj).booleanValue());
                            return;
                        case 12:
                            this.f2351b.m23953b(((Integer) message.obj).intValue());
                            return;
                        case 13:
                            this.f2351b.m23965a();
                            return;
                    }
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$f */
    /* loaded from: classes.dex */
    public static final class C0442f {

        /* renamed from: a */
        private final int f2355a;

        /* renamed from: b */
        private final int f2356b;

        /* renamed from: c */
        private final int f2357c;

        /* renamed from: d */
        private final int f2358d;

        /* renamed from: e */
        private final int f2359e;

        C0442f(int i, int i2, int i3, int i4, int i5) {
            this.f2355a = i;
            this.f2356b = i2;
            this.f2357c = i3;
            this.f2358d = i4;
            this.f2359e = i5;
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$e */
    /* loaded from: classes.dex */
    static class C0441e implements AbstractC0438b {

        /* renamed from: a */
        private IMediaSession f2354a;

        public C0441e(MediaSessionCompat.Token token) {
            this.f2354a = IMediaSession.AbstractBinderC0451a.m23914a((IBinder) token.m23944a());
        }

        @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0438b
        /* renamed from: a */
        public boolean mo23952a(KeyEvent keyEvent) {
            if (keyEvent != null) {
                try {
                    this.f2354a.mo23903a(keyEvent);
                    return false;
                } catch (RemoteException e) {
                    Log.e("MediaControllerCompat", "Dead object in dispatchMediaButtonEvent.", e);
                    return false;
                }
            } else {
                throw new IllegalArgumentException("event may not be null.");
            }
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21 */
    /* loaded from: classes.dex */
    static class MediaControllerImplApi21 implements AbstractC0438b {

        /* renamed from: a */
        protected final Object f2341a;

        /* renamed from: c */
        final MediaSessionCompat.Token f2343c;

        /* renamed from: b */
        final Object f2342b = new Object();

        /* renamed from: d */
        private final List<AbstractC0434a> f2344d = new ArrayList();

        /* renamed from: e */
        private HashMap<AbstractC0434a, BinderC0433a> f2345e = new HashMap<>();

        public MediaControllerImplApi21(Context context, MediaSessionCompat.Token token) throws RemoteException {
            this.f2343c = token;
            this.f2341a = MediaControllerCompatApi21.m23864a(context, this.f2343c.m23944a());
            if (this.f2341a == null) {
                throw new RemoteException();
            } else if (this.f2343c.m23939b() == null) {
                m23966b();
            }
        }

        @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0438b
        /* renamed from: a */
        public boolean mo23952a(KeyEvent keyEvent) {
            return MediaControllerCompatApi21.m23862a(this.f2341a, keyEvent);
        }

        /* renamed from: a */
        public void m23967a(String str, Bundle bundle, ResultReceiver resultReceiver) {
            MediaControllerCompatApi21.m23861a(this.f2341a, str, bundle, resultReceiver);
        }

        /* renamed from: b */
        private void m23966b() {
            m23967a("android.support.v4.media.session.command.GET_EXTRA_BINDER", null, new ExtraBinderRequestResultReceiver(this));
        }

        /* renamed from: a */
        void m23968a() {
            if (this.f2343c.m23939b() != null) {
                for (AbstractC0434a aVar : this.f2344d) {
                    BinderC0433a aVar2 = new BinderC0433a(aVar);
                    this.f2345e.put(aVar, aVar2);
                    aVar.f2349c = aVar2;
                    try {
                        this.f2343c.m23939b().mo23904a(aVar2);
                        aVar.m23963a(13, null, null);
                    } catch (RemoteException e) {
                        Log.e("MediaControllerCompat", "Dead object in registerCallback.", e);
                    }
                }
                this.f2344d.clear();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$ExtraBinderRequestResultReceiver */
        /* loaded from: classes.dex */
        public static class ExtraBinderRequestResultReceiver extends ResultReceiver {

            /* renamed from: a */
            private WeakReference<MediaControllerImplApi21> f2346a;

            ExtraBinderRequestResultReceiver(MediaControllerImplApi21 mediaControllerImplApi21) {
                super(null);
                this.f2346a = new WeakReference<>(mediaControllerImplApi21);
            }

            @Override // android.os.ResultReceiver
            protected void onReceiveResult(int i, Bundle bundle) {
                MediaControllerImplApi21 mediaControllerImplApi21 = this.f2346a.get();
                if (mediaControllerImplApi21 != null && bundle != null) {
                    synchronized (mediaControllerImplApi21.f2342b) {
                        mediaControllerImplApi21.f2343c.m23942a(IMediaSession.AbstractBinderC0451a.m23914a(BundleCompat.m24800a(bundle, "android.support.v4.media.session.EXTRA_BINDER")));
                        mediaControllerImplApi21.f2343c.m23943a(bundle.getBundle("android.support.v4.media.session.SESSION_TOKEN2_BUNDLE"));
                        mediaControllerImplApi21.m23968a();
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: android.support.v4.media.session.MediaControllerCompat$MediaControllerImplApi21$a */
        /* loaded from: classes.dex */
        public static class BinderC0433a extends AbstractC0434a.BinderC0437c {
            BinderC0433a(AbstractC0434a aVar) {
                super(aVar);
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23927a() throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23924a(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23919a(List<MediaSessionCompat.QueueItem> list) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23921a(CharSequence charSequence) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23925a(Bundle bundle) throws RemoteException {
                throw new AssertionError();
            }

            @Override // android.support.p025v4.media.session.MediaControllerCompat.AbstractC0434a.BinderC0437c, android.support.p025v4.media.session.IMediaControllerCallback
            /* renamed from: a */
            public void mo23923a(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                throw new AssertionError();
            }
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$c */
    /* loaded from: classes.dex */
    static class C0439c extends MediaControllerImplApi21 {
        public C0439c(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }

    /* renamed from: android.support.v4.media.session.MediaControllerCompat$d */
    /* loaded from: classes.dex */
    static class C0440d extends C0439c {
        public C0440d(Context context, MediaSessionCompat.Token token) throws RemoteException {
            super(context, token);
        }
    }
}
