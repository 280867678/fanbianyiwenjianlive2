package tencent.p251ha;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.internal.UMInternalConfig;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import tencent.p188f9.FirebaseApp;
import tencent.p189fa.HeartBeatController;
import tencent.p220ga.Provider;
import tencent.p251ha.FirebaseInstallationsException;
import tencent.p282ia.FidListener;
import tencent.p313ja.AutoValue_PersistedInstallationEntry;
import tencent.p313ja.IidStore;
import tencent.p313ja.PersistedInstallation;
import tencent.p313ja.PersistedInstallationEntry;
import tencent.p344ka.AutoValue_InstallationResponse;
import tencent.p344ka.AutoValue_TokenResult;
import tencent.p344ka.FirebaseInstallationServiceClient;
import tencent.p344ka.InstallationResponse;
import tencent.p344ka.TokenResult;
import tencent.p620t7.AbstractC5415h;
import tencent.p620t7.C5416i;
import tencent.p681v6.C5817h0;

/* renamed from: tencent.ha.e */
/* loaded from: classes.dex */
public class FirebaseInstallations implements FirebaseInstallationsApi {

    /* renamed from: m */
    public static final Object f10176m = new Object();

    /* renamed from: n */
    public static final ThreadFactory f10177n = new ThreadFactoryC2246a();

    /* renamed from: a */
    public final FirebaseApp f10178a;

    /* renamed from: b */
    public final FirebaseInstallationServiceClient f10179b;

    /* renamed from: c */
    public final PersistedInstallation f10180c;

    /* renamed from: d */
    public final C2248k f10181d;

    /* renamed from: e */
    public final IidStore f10182e;

    /* renamed from: f */
    public final RandomFidGenerator f10183f;

    /* renamed from: h */
    public final ExecutorService f10185h;

    /* renamed from: i */
    public final ExecutorService f10186i;

    /* renamed from: j */
    public String f10187j;

    /* renamed from: g */
    public final Object f10184g = new Object();

    /* renamed from: k */
    public Set<FidListener> f10188k = new HashSet();

    /* renamed from: l */
    public final List<StateListener> f10189l = new ArrayList();

    /* compiled from: FirebaseInstallations.java */
    /* renamed from: tencent.ha.e$a */
    /* loaded from: classes.dex */
    public class ThreadFactoryC2246a implements ThreadFactory {

        /* renamed from: a */
        public final AtomicInteger f10190a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f10190a.getAndIncrement())));
        }
    }

    public FirebaseInstallations(FirebaseApp hVar, Provider<HeartBeatController> bVar) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        ThreadFactory threadFactory = f10177n;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, threadFactory);
        hVar.m8608a();
        FirebaseInstallationServiceClient cVar = new FirebaseInstallationServiceClient(hVar.f9151a, bVar);
        PersistedInstallation cVar2 = new PersistedInstallation(hVar);
        C2248k c = C2248k.m8301c();
        IidStore bVar2 = new IidStore(hVar);
        RandomFidGenerator iVar = new RandomFidGenerator();
        this.f10178a = hVar;
        this.f10179b = cVar;
        this.f10180c = cVar2;
        this.f10181d = c;
        this.f10182e = bVar2;
        this.f10183f = iVar;
        this.f10185h = threadPoolExecutor;
        this.f10186i = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), threadFactory);
    }

    /* renamed from: d */
    public static FirebaseInstallations m8312d() {
        FirebaseApp b = FirebaseApp.m8607b();
        C5817h0.m2451i(true, "Null is not a valid value of FirebaseApp.");
        b.m8608a();
        return (FirebaseInstallations) b.f9154d.mo7753a(FirebaseInstallationsApi.class);
    }

    /* renamed from: a */
    public final PersistedInstallationEntry m8315a(PersistedInstallationEntry dVar) {
        int responseCode;
        TokenResult f;
        FirebaseInstallationsException.EnumC2247a aVar = FirebaseInstallationsException.EnumC2247a.UNAVAILABLE;
        FirebaseInstallationServiceClient cVar = this.f10179b;
        String b = m8314b();
        AutoValue_PersistedInstallationEntry aVar2 = (AutoValue_PersistedInstallationEntry) dVar;
        String str = aVar2.f11734b;
        String e = m8311e();
        String str2 = aVar2.f11737e;
        if (cVar.f12763c.m7382a()) {
            URL a = cVar.m7396a(String.format("projects/%s/installations/%s/authTokens:generate", e, str));
            for (int i = 0; i <= 1; i++) {
                TrafficStats.setThreadStatsTag(UMInternalConfig.f4068g);
                HttpURLConnection c = cVar.m7394c(a, b);
                try {
                    c.setRequestMethod("POST");
                    c.addRequestProperty("Authorization", "FIS_v2 " + str2);
                    c.setDoOutput(true);
                    cVar.m7389h(c);
                    responseCode = c.getResponseCode();
                    cVar.f12763c.m7381b(responseCode);
                } catch (IOException | AssertionError unused) {
                } catch (Throwable th) {
                    c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
                if (responseCode >= 200 && responseCode < 300) {
                    f = cVar.m7391f(c);
                } else {
                    FirebaseInstallationServiceClient.m7395b(c, null, b, e);
                    if (!(responseCode == 401 || responseCode == 404)) {
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.EnumC2247a.TOO_MANY_REQUESTS);
                        } else if (responseCode < 500 || responseCode >= 600) {
                            Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                            AutoValue_TokenResult.C2882b bVar = (AutoValue_TokenResult.C2882b) TokenResult.m7380a();
                            bVar.f12758c = TokenResult.EnumC2885b.BAD_CONFIG;
                            f = bVar.mo7376a();
                        } else {
                            c.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    AutoValue_TokenResult.C2882b bVar2 = (AutoValue_TokenResult.C2882b) TokenResult.m7380a();
                    bVar2.f12758c = TokenResult.EnumC2885b.AUTH_ERROR;
                    f = bVar2.mo7376a();
                }
                c.disconnect();
                TrafficStats.clearThreadStatsTag();
                AutoValue_TokenResult bVar3 = (AutoValue_TokenResult) f;
                int ordinal = bVar3.f12755c.ordinal();
                if (ordinal == 0) {
                    String str3 = bVar3.f12753a;
                    long j = bVar3.f12754b;
                    long b2 = this.f10181d.m8302b();
                    AutoValue_PersistedInstallationEntry.C2637b bVar4 = (AutoValue_PersistedInstallationEntry.C2637b) dVar.mo7726j();
                    bVar4.f11743c = str3;
                    bVar4.f11745e = Long.valueOf(j);
                    bVar4.f11746f = Long.valueOf(b2);
                    return bVar4.mo7725a();
                } else if (ordinal == 1) {
                    AutoValue_PersistedInstallationEntry.C2637b bVar5 = (AutoValue_PersistedInstallationEntry.C2637b) dVar.mo7726j();
                    bVar5.f11747g = "BAD CONFIG";
                    bVar5.mo7724b(PersistedInstallation.EnumC2638a.REGISTER_ERROR);
                    return bVar5.mo7725a();
                } else if (ordinal == 2) {
                    synchronized (this) {
                        this.f10187j = null;
                    }
                    PersistedInstallationEntry.AbstractC2639a j2 = dVar.mo7726j();
                    j2.mo7724b(PersistedInstallation.EnumC2638a.NOT_GENERATED);
                    return j2.mo7725a();
                } else {
                    throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
                }
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
    }

    /* renamed from: b */
    public String m8314b() {
        FirebaseApp hVar = this.f10178a;
        hVar.m8608a();
        return hVar.f9153c.f9164a;
    }

    /* renamed from: c */
    public String m8313c() {
        FirebaseApp hVar = this.f10178a;
        hVar.m8608a();
        return hVar.f9153c.f9165b;
    }

    /* renamed from: e */
    public String m8311e() {
        FirebaseApp hVar = this.f10178a;
        hVar.m8608a();
        return hVar.f9153c.f9170g;
    }

    /* renamed from: f */
    public final String m8310f(PersistedInstallationEntry dVar) {
        String string;
        FirebaseApp hVar = this.f10178a;
        hVar.m8608a();
        if (hVar.f9152b.equals("CHIME_ANDROID_SDK") || this.f10178a.m8602g()) {
            if (((AutoValue_PersistedInstallationEntry) dVar).f11735c == PersistedInstallation.EnumC2638a.ATTEMPT_MIGRATION) {
                IidStore bVar = this.f10182e;
                synchronized (bVar.f11749a) {
                    synchronized (bVar.f11749a) {
                        string = bVar.f11749a.getString("|S|id", null);
                    }
                    if (string == null) {
                        string = bVar.m7739a();
                    }
                }
                return TextUtils.isEmpty(string) ? this.f10183f.m8306a() : string;
            }
        }
        return this.f10183f.m8306a();
    }

    /* renamed from: g */
    public final PersistedInstallationEntry m8309g(PersistedInstallationEntry dVar) {
        int responseCode;
        InstallationResponse e;
        FirebaseInstallationsException.EnumC2247a aVar = FirebaseInstallationsException.EnumC2247a.UNAVAILABLE;
        AutoValue_PersistedInstallationEntry aVar2 = (AutoValue_PersistedInstallationEntry) dVar;
        String str = aVar2.f11734b;
        String str2 = null;
        boolean z = false;
        if (str != null && str.length() == 11) {
            IidStore bVar = this.f10182e;
            synchronized (bVar.f11749a) {
                String[] strArr = IidStore.f11748c;
                int length = strArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String str3 = strArr[i];
                    String string = bVar.f11749a.getString("|T|" + bVar.f11750b + "|" + str3, null);
                    if (string == null || string.isEmpty()) {
                        i++;
                    } else if (string.startsWith("{")) {
                        try {
                            str2 = new JSONObject(string).getString("token");
                        } catch (JSONException unused) {
                        }
                    } else {
                        str2 = string;
                    }
                }
            }
        }
        FirebaseInstallationServiceClient cVar = this.f10179b;
        String b = m8314b();
        String str4 = aVar2.f11734b;
        String e2 = m8311e();
        String c = m8313c();
        if (cVar.f12763c.m7382a()) {
            URL a = cVar.m7396a(String.format("projects/%s/installations", e2));
            int i2 = 0;
            while (i2 <= 1) {
                TrafficStats.setThreadStatsTag(UMInternalConfig.f4066e);
                HttpURLConnection c2 = cVar.m7394c(a, b);
                try {
                    c2.setRequestMethod("POST");
                    c2.setDoOutput(true);
                    if (str2 != null) {
                        c2.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                    }
                    cVar.m7390g(c2, str4, c);
                    responseCode = c2.getResponseCode();
                    cVar.f12763c.m7381b(responseCode);
                } catch (IOException | AssertionError unused2) {
                } catch (Throwable th) {
                    c2.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
                if ((responseCode < 200 || responseCode >= 300) ? z : true) {
                    e = cVar.m7392e(c2);
                    c2.disconnect();
                    TrafficStats.clearThreadStatsTag();
                } else {
                    FirebaseInstallationServiceClient.m7395b(c2, c, b, e2);
                    if (responseCode == 429) {
                        throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.EnumC2247a.TOO_MANY_REQUESTS);
                    } else if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        AutoValue_InstallationResponse aVar3 = new AutoValue_InstallationResponse(null, null, null, null, InstallationResponse.EnumC2883a.BAD_CONFIG, null);
                        c2.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        e = aVar3;
                    } else {
                        c2.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        i2++;
                        z = false;
                    }
                }
                AutoValue_InstallationResponse aVar4 = (AutoValue_InstallationResponse) e;
                int ordinal = aVar4.f12752e.ordinal();
                if (ordinal == 0) {
                    String str5 = aVar4.f12749b;
                    String str6 = aVar4.f12750c;
                    long b2 = this.f10181d.m8302b();
                    String c3 = aVar4.f12751d.mo7378c();
                    long d = aVar4.f12751d.mo7377d();
                    AutoValue_PersistedInstallationEntry.C2637b bVar2 = (AutoValue_PersistedInstallationEntry.C2637b) dVar.mo7726j();
                    bVar2.f11741a = str5;
                    bVar2.mo7724b(PersistedInstallation.EnumC2638a.REGISTERED);
                    bVar2.f11743c = c3;
                    bVar2.f11744d = str6;
                    bVar2.f11745e = Long.valueOf(d);
                    bVar2.f11746f = Long.valueOf(b2);
                    return bVar2.mo7725a();
                } else if (ordinal == 1) {
                    AutoValue_PersistedInstallationEntry.C2637b bVar3 = (AutoValue_PersistedInstallationEntry.C2637b) dVar.mo7726j();
                    bVar3.f11747g = "BAD CONFIG";
                    bVar3.mo7724b(PersistedInstallation.EnumC2638a.REGISTER_ERROR);
                    return bVar3.mo7725a();
                } else {
                    throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
                }
            }
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", aVar);
    }

    @Override // tencent.p251ha.FirebaseInstallationsApi
    public AbstractC5415h<String> getId() {
        String str;
        C5817h0.m2439m(m8313c(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C5817h0.m2439m(m8311e(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C5817h0.m2439m(m8314b(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        String c = m8313c();
        Pattern pattern = C2248k.f10199c;
        C5817h0.m2451i(c.contains(":"), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        C5817h0.m2451i(C2248k.f10199c.matcher(m8314b()).matches(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        synchronized (this) {
            str = this.f10187j;
        }
        if (str != null) {
            return C5817h0.m2513H(str);
        }
        C5416i iVar = new C5416i();
        GetIdListener hVar = new GetIdListener(iVar);
        synchronized (this.f10184g) {
            this.f10189l.add(hVar);
        }
        AbstractC5415h hVar2 = iVar.f20533a;
        this.f10185h.execute(new Runnable() { // from class: tencent.ha.b
            @Override // java.lang.Runnable
            public final void run() {
                PersistedInstallationEntry c2;
                final FirebaseInstallations eVar = FirebaseInstallations.this;
                Objects.requireNonNull(eVar);
                synchronized (FirebaseInstallations.f10176m) {
                    FirebaseApp hVar3 = eVar.f10178a;
                    hVar3.m8608a();
                    CrossProcessLock a = CrossProcessLock.m8317a(hVar3.f9151a, "generatefid.lock");
                    c2 = eVar.f10180c.m7736c();
                    if (c2.m7727i()) {
                        String f = eVar.m8310f(c2);
                        PersistedInstallation cVar = eVar.f10180c;
                        AutoValue_PersistedInstallationEntry.C2637b bVar = (AutoValue_PersistedInstallationEntry.C2637b) c2.mo7726j();
                        bVar.f11741a = f;
                        bVar.mo7724b(PersistedInstallation.EnumC2638a.UNREGISTERED);
                        c2 = bVar.mo7725a();
                        cVar.m7737b(c2);
                    }
                    if (a != null) {
                        a.m8316b();
                    }
                }
                eVar.m8307i(c2);
                eVar.f10186i.execute(new Runnable() { // from class: tencent.ha.a
                    /* JADX WARN: Removed duplicated region for block: B:79:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final void run() {
                        /*
                            Method dump skipped, instructions count: 275
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: tencent.p251ha.RunnableC2243a.run():void");
                    }
                });
            }
        });
        return hVar2;
    }

    /* renamed from: h */
    public final void m8308h(Exception exc) {
        synchronized (this.f10184g) {
            Iterator<StateListener> it = this.f10189l.iterator();
            while (it.hasNext()) {
                if (it.next().mo8305a(exc)) {
                    it.remove();
                }
            }
        }
    }

    /* renamed from: i */
    public final void m8307i(PersistedInstallationEntry dVar) {
        synchronized (this.f10184g) {
            Iterator<StateListener> it = this.f10189l.iterator();
            while (it.hasNext()) {
                if (it.next().mo8304b(dVar)) {
                    it.remove();
                }
            }
        }
    }
}
