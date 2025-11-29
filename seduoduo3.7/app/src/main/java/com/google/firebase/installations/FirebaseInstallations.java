package com.google.firebase.installations;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.local.IidStore;
import com.google.firebase.installations.local.PersistedInstallation;
import com.google.firebase.installations.local.PersistedInstallationEntry;
import com.google.firebase.installations.remote.FirebaseInstallationServiceClient;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {

    /* renamed from: a */
    public static final Object f27521a = new Object();

    /* renamed from: b */
    public static final ThreadFactory f27522b = new ThreadFactory() { // from class: com.google.firebase.installations.FirebaseInstallations.1

        /* renamed from: a */
        public final AtomicInteger f27534a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f27534a.getAndIncrement())));
        }
    };

    /* renamed from: c */
    public final FirebaseApp f27523c;

    /* renamed from: d */
    public final FirebaseInstallationServiceClient f27524d;

    /* renamed from: e */
    public final PersistedInstallation f27525e;

    /* renamed from: f */
    public final Utils f27526f;

    /* renamed from: g */
    public final IidStore f27527g;

    /* renamed from: h */
    public final RandomFidGenerator f27528h;

    /* renamed from: i */
    public final Object f27529i;

    /* renamed from: j */
    public final ExecutorService f27530j;

    /* renamed from: k */
    public final ExecutorService f27531k;

    /* renamed from: l */
    public String f27532l;

    /* renamed from: m */
    public final List<StateListener> f27533m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.firebase.installations.FirebaseInstallations$2 */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class C40652 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27535a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f27536b = new int[TokenResult.ResponseCode.values().length];

        static {
            try {
                f27536b[TokenResult.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f27536b[TokenResult.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f27536b[TokenResult.ResponseCode.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27535a = new int[InstallationResponse.ResponseCode.values().length];
            try {
                f27535a[InstallationResponse.ResponseCode.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f27535a[InstallationResponse.ResponseCode.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public FirebaseInstallations(FirebaseApp firebaseApp, @Nullable UserAgentPublisher userAgentPublisher, @Nullable HeartBeatInfo heartBeatInfo) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f27522b), firebaseApp, new FirebaseInstallationServiceClient(firebaseApp.m16685c(), userAgentPublisher, heartBeatInfo), new PersistedInstallation(firebaseApp), new Utils(), new IidStore(firebaseApp), new RandomFidGenerator());
    }

    @NonNull
    /* renamed from: a */
    public static FirebaseInstallations m15599a(@NonNull FirebaseApp firebaseApp) {
        Preconditions.m24853a(firebaseApp != null, "Null is not a valid value of FirebaseApp.");
        return (FirebaseInstallations) firebaseApp.m16690a(FirebaseInstallationsApi.class);
    }

    @NonNull
    /* renamed from: f */
    public static FirebaseInstallations m15580f() {
        return m15599a(FirebaseApp.m16684d());
    }

    @Nullable
    /* renamed from: c */
    public String m15586c() {
        return this.f27523c.m16682f().m16669a();
    }

    @VisibleForTesting
    /* renamed from: d */
    public String m15584d() {
        return this.f27523c.m16682f().m16667b();
    }

    /* renamed from: e */
    public final void m15581e(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (this.f27529i) {
            Iterator<StateListener> it = this.f27533m.iterator();
            while (it.hasNext()) {
                if (it.next().mo15561a(persistedInstallationEntry)) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: g */
    public final PersistedInstallationEntry m15579g() {
        PersistedInstallationEntry b;
        synchronized (f27521a) {
            CrossProcessLock a = CrossProcessLock.m15601a(this.f27523c.m16685c(), "generatefid.lock");
            b = this.f27525e.m15544b();
            if (a != null) {
                a.m15602a();
            }
        }
        return b;
    }

    @Override // com.google.firebase.installations.FirebaseInstallationsApi
    @NonNull
    public Task<String> getId() {
        m15576j();
        String e = m15582e();
        if (e != null) {
            return Tasks.m21879a(e);
        }
        Task<String> a = m15600a();
        this.f27530j.execute(FirebaseInstallations$$Lambda$1.m15575a(this));
        return a;
    }

    /* renamed from: h */
    public final PersistedInstallationEntry m15578h() {
        PersistedInstallationEntry b;
        synchronized (f27521a) {
            CrossProcessLock a = CrossProcessLock.m15601a(this.f27523c.m16685c(), "generatefid.lock");
            b = this.f27525e.m15544b();
            if (b.m15530j()) {
                b = this.f27525e.m15545a(b.m15538b(m15585c(b)));
            }
            if (a != null) {
                a.m15602a();
            }
        }
        return b;
    }

    @Nullable
    /* renamed from: i */
    public String m15577i() {
        return this.f27523c.m16682f().m16665d();
    }

    /* renamed from: j */
    public final void m15576j() {
        Preconditions.m24855a(m15584d(), (Object) "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m24855a(m15577i(), (Object) "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m24855a(m15586c(), (Object) "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m24853a(Utils.m15556b(m15584d()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        Preconditions.m24853a(Utils.m15557a(m15586c()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    /* renamed from: c */
    public final String m15585c(PersistedInstallationEntry persistedInstallationEntry) {
        if ((!this.f27523c.m16683e().equals("CHIME_ANDROID_SDK") && !this.f27523c.m16678j()) || !persistedInstallationEntry.m15527m()) {
            return this.f27528h.m15564a();
        }
        String a = this.f27527g.m15555a();
        return TextUtils.isEmpty(a) ? this.f27528h.m15564a() : a;
    }

    /* renamed from: d */
    public final PersistedInstallationEntry m15583d(PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        InstallationResponse a = this.f27524d.m15510a(m15586c(), persistedInstallationEntry.mo15536d(), m15577i(), m15584d(), (persistedInstallationEntry.mo15536d() == null || persistedInstallationEntry.mo15536d().length() != 11) ? null : this.f27527g.m15547d());
        int i = C40652.f27535a[a.mo15492e().ordinal()];
        if (i == 1) {
            return persistedInstallationEntry.m15540a(a.mo15494c(), a.mo15493d(), this.f27526f.m15559a(), a.mo15495b().mo15482c(), a.mo15495b().mo15481d());
        }
        if (i == 2) {
            return persistedInstallationEntry.m15542a("BAD CONFIG");
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: a */
    public final Task<String> m15600a() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m15596a(new GetIdListener(taskCompletionSource));
        return taskCompletionSource.m21889a();
    }

    /* renamed from: b */
    public final void m15587b(boolean z) {
        PersistedInstallationEntry h = m15578h();
        if (z) {
            h = h.m15525o();
        }
        m15581e(h);
        this.f27531k.execute(FirebaseInstallations$$Lambda$4.m15574a(this, z));
    }

    public FirebaseInstallations(ExecutorService executorService, FirebaseApp firebaseApp, FirebaseInstallationServiceClient firebaseInstallationServiceClient, PersistedInstallation persistedInstallation, Utils utils, IidStore iidStore, RandomFidGenerator randomFidGenerator) {
        this.f27529i = new Object();
        this.f27533m = new ArrayList();
        this.f27523c = firebaseApp;
        this.f27524d = firebaseInstallationServiceClient;
        this.f27525e = persistedInstallation;
        this.f27526f = utils;
        this.f27527g = iidStore;
        this.f27528h = randomFidGenerator;
        this.f27530j = executorService;
        this.f27531k = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f27522b);
    }

    /* renamed from: a */
    public final void m15596a(StateListener stateListener) {
        synchronized (this.f27529i) {
            this.f27533m.add(stateListener);
        }
    }

    /* renamed from: b */
    public final void m15588b(PersistedInstallationEntry persistedInstallationEntry) {
        synchronized (f27521a) {
            CrossProcessLock a = CrossProcessLock.m15601a(this.f27523c.m16685c(), "generatefid.lock");
            this.f27525e.m15545a(persistedInstallationEntry);
            if (a != null) {
                a.m15602a();
            }
        }
    }

    /* renamed from: e */
    public final synchronized String m15582e() {
        return this.f27532l;
    }

    /* renamed from: a */
    public final void m15594a(PersistedInstallationEntry persistedInstallationEntry, Exception exc) {
        synchronized (this.f27529i) {
            Iterator<StateListener> it = this.f27533m.iterator();
            while (it.hasNext()) {
                if (it.next().mo15560a(persistedInstallationEntry, exc)) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: b */
    public final Void m15591b() throws FirebaseInstallationsException {
        m15593a((String) null);
        PersistedInstallationEntry g = m15579g();
        if (g.m15529k()) {
            this.f27524d.m15511a(m15586c(), g.mo15536d(), m15577i(), g.mo15534f());
        }
        m15588b(g.m15524p());
        return null;
    }

    /* renamed from: a */
    public final synchronized void m15593a(String str) {
        this.f27532l = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m15592a(boolean r3) {
        /*
            r2 = this;
            com.google.firebase.installations.local.PersistedInstallationEntry r0 = r2.m15579g()
            boolean r1 = r0.m15531i()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
            if (r1 != 0) goto L22
            boolean r1 = r0.m15528l()     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
            if (r1 == 0) goto L11
            goto L22
        L11:
            if (r3 != 0) goto L1d
            com.google.firebase.installations.Utils r3 = r2.f27526f     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
            boolean r3 = r3.m15558a(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
            if (r3 == 0) goto L1c
            goto L1d
        L1c:
            return
        L1d:
            com.google.firebase.installations.local.PersistedInstallationEntry r3 = r2.m15595a(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
            goto L26
        L22:
            com.google.firebase.installations.local.PersistedInstallationEntry r3 = r2.m15583d(r0)     // Catch: com.google.firebase.installations.FirebaseInstallationsException -> L5c
        L26:
            r2.m15588b(r3)
            boolean r0 = r3.m15529k()
            if (r0 == 0) goto L36
            java.lang.String r0 = r3.mo15536d()
            r2.m15593a(r0)
        L36:
            boolean r0 = r3.m15531i()
            if (r0 == 0) goto L47
            com.google.firebase.installations.FirebaseInstallationsException r0 = new com.google.firebase.installations.FirebaseInstallationsException
            com.google.firebase.installations.FirebaseInstallationsException$Status r1 = com.google.firebase.installations.FirebaseInstallationsException.Status.BAD_CONFIG
            r0.<init>(r1)
            r2.m15594a(r3, r0)
            goto L5b
        L47:
            boolean r0 = r3.m15530j()
            if (r0 == 0) goto L58
            java.io.IOException r0 = new java.io.IOException
            java.lang.String r1 = "Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."
            r0.<init>(r1)
            r2.m15594a(r3, r0)
            goto L5b
        L58:
            r2.m15581e(r3)
        L5b:
            return
        L5c:
            r3 = move-exception
            r2.m15594a(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.installations.FirebaseInstallations.m15592a(boolean):void");
    }

    /* renamed from: a */
    public final PersistedInstallationEntry m15595a(@NonNull PersistedInstallationEntry persistedInstallationEntry) throws FirebaseInstallationsException {
        TokenResult b = this.f27524d.m15501b(m15586c(), persistedInstallationEntry.mo15536d(), m15577i(), persistedInstallationEntry.mo15534f());
        int i = C40652.f27536b[b.mo15483b().ordinal()];
        if (i == 1) {
            return persistedInstallationEntry.m15541a(b.mo15482c(), b.mo15481d(), this.f27526f.m15559a());
        }
        if (i == 2) {
            return persistedInstallationEntry.m15542a("BAD CONFIG");
        }
        if (i == 3) {
            m15593a((String) null);
            return persistedInstallationEntry.m15524p();
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }
}
