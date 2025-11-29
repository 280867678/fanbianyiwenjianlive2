package com.amazonaws.mobile.auth.core;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.SDKGlobalConfiguration;
import com.amazonaws.auth.AWSBasicCognitoIdentityProvider;
import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.AWSCredentialsProvider;
import com.amazonaws.auth.CognitoCachingCredentialsProvider;
import com.amazonaws.internal.keyvaluestore.AWSKeyValueStore;
import com.amazonaws.mobile.auth.core.internal.util.ThreadUtils;
import com.amazonaws.mobile.auth.core.signin.AuthException;
import com.amazonaws.mobile.auth.core.signin.CognitoAuthException;
import com.amazonaws.mobile.auth.core.signin.ProviderAuthException;
import com.amazonaws.mobile.auth.core.signin.SignInManager;
import com.amazonaws.mobile.auth.core.signin.SignInProvider;
import com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler;
import com.amazonaws.mobile.config.AWSConfiguration;
import com.amazonaws.regions.Region;
import com.amazonaws.regions.Regions;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class IdentityManager {

    /* renamed from: b */
    private static final String f6472b = "IdentityManager";

    /* renamed from: c */
    private static final String f6473c = "awsconfiguration.json";

    /* renamed from: n */
    private static IdentityManager f6474n = null;

    /* renamed from: o */
    private static final String f6475o = "com.amazonaws.android.auth";

    /* renamed from: p */
    private static final String f6476p = "expirationDate";

    /* renamed from: a */
    boolean f6477a;

    /* renamed from: d */
    private final AWSCredentialsProviderHolder f6478d;

    /* renamed from: e */
    private final Context f6479e;

    /* renamed from: f */
    private AWSConfiguration f6480f;

    /* renamed from: g */
    private final ClientConfiguration f6481g;

    /* renamed from: h */
    private final ExecutorService f6482h;

    /* renamed from: i */
    private final CountDownLatch f6483i;

    /* renamed from: j */
    private final List<Class<? extends SignInProvider>> f6484j;

    /* renamed from: k */
    private volatile IdentityProvider f6485k;

    /* renamed from: l */
    private SignInProviderResultAdapter f6486l;

    /* renamed from: m */
    private final HashSet<SignInStateChangeListener> f6487m;

    /* renamed from: q */
    private AWSKeyValueStore f6488q;

    /* renamed from: r */
    private boolean f6489r;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AWSCredentialsProviderHolder implements AWSCredentialsProvider {

        /* renamed from: b */
        private volatile CognitoCachingCredentialsProvider f6511b;

        private AWSCredentialsProviderHolder() {
        }

        /* synthetic */ AWSCredentialsProviderHolder(IdentityManager identityManager, RunnableC28441 r2) {
            this();
        }

        @Override // com.amazonaws.auth.AWSCredentialsProvider
        /* renamed from: a */
        public AWSCredentials mo65666a() {
            return this.f6511b.mo65666a();
        }

        @Override // com.amazonaws.auth.AWSCredentialsProvider
        /* renamed from: b */
        public void mo65615b() {
            this.f6511b.mo65615b();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: c */
        public CognitoCachingCredentialsProvider m65751c() {
            return this.f6511b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m65754a(CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider) {
            this.f6511b = cognitoCachingCredentialsProvider;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class AWSRefreshingCognitoIdentityProvider extends AWSBasicCognitoIdentityProvider {

        /* renamed from: g */
        private final String f6513g = AWSRefreshingCognitoIdentityProvider.class.getSimpleName();

        public AWSRefreshingCognitoIdentityProvider(String str, String str2, ClientConfiguration clientConfiguration, Regions regions) {
            super(str, str2, clientConfiguration);
            this.f5969a.m64551a(Region.m64599a(regions));
        }

        @Override // com.amazonaws.auth.AWSBasicCognitoIdentityProvider, com.amazonaws.auth.AWSAbstractCognitoIdentityProvider, com.amazonaws.auth.AWSIdentityProvider
        /* renamed from: j */
        public String mo65497j() {
            if (IdentityManager.this.f6485k != null) {
                Log.d(this.f6513g, "Storing the Refresh token in the loginsMap.");
                mo66265f().put(IdentityManager.this.f6485k.m65744b(), IdentityManager.this.f6485k.m65741e());
            }
            return super.mo65497j();
        }
    }

    public IdentityManager(Context context) {
        this.f6482h = Executors.newFixedThreadPool(4);
        this.f6483i = new CountDownLatch(1);
        this.f6484j = new LinkedList();
        this.f6485k = null;
        this.f6487m = new HashSet<>();
        this.f6489r = true;
        this.f6477a = true;
        this.f6479e = context.getApplicationContext();
        this.f6480f = null;
        this.f6481g = null;
        this.f6478d = null;
        this.f6488q = new AWSKeyValueStore(this.f6479e, f6475o, this.f6489r);
    }

    public IdentityManager(Context context, AWSConfiguration aWSConfiguration) {
        this.f6482h = Executors.newFixedThreadPool(4);
        this.f6483i = new CountDownLatch(1);
        this.f6484j = new LinkedList();
        this.f6485k = null;
        this.f6487m = new HashSet<>();
        this.f6489r = true;
        this.f6477a = true;
        this.f6479e = context.getApplicationContext();
        this.f6480f = aWSConfiguration;
        this.f6481g = new ClientConfiguration().m66384b(aWSConfiguration.m65307a());
        this.f6478d = new AWSCredentialsProviderHolder(this, null);
        m65792a(this.f6479e, this.f6481g);
        this.f6488q = new AWSKeyValueStore(this.f6479e, f6475o, this.f6489r);
    }

    public IdentityManager(Context context, AWSConfiguration aWSConfiguration, ClientConfiguration clientConfiguration) {
        this.f6482h = Executors.newFixedThreadPool(4);
        this.f6483i = new CountDownLatch(1);
        this.f6484j = new LinkedList();
        this.f6485k = null;
        this.f6487m = new HashSet<>();
        this.f6489r = true;
        this.f6477a = true;
        this.f6479e = context.getApplicationContext();
        this.f6480f = aWSConfiguration;
        this.f6481g = clientConfiguration;
        String a = this.f6480f.m65307a();
        String c = this.f6481g.m66380c();
        c = c == null ? "" : c;
        if (!(a == null || a == c)) {
            ClientConfiguration clientConfiguration2 = this.f6481g;
            clientConfiguration2.m66393a(c.trim() + ConstantUtils.PLACEHOLDER_STR_ONE + a);
        }
        this.f6478d = new AWSCredentialsProviderHolder(this, null);
        m65792a(this.f6479e, this.f6481g);
        this.f6488q = new AWSKeyValueStore(this.f6479e, f6475o, this.f6489r);
    }

    public IdentityManager(Context context, CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider, ClientConfiguration clientConfiguration) {
        this.f6482h = Executors.newFixedThreadPool(4);
        this.f6483i = new CountDownLatch(1);
        this.f6484j = new LinkedList();
        this.f6485k = null;
        this.f6487m = new HashSet<>();
        this.f6489r = true;
        this.f6477a = true;
        this.f6479e = context.getApplicationContext();
        this.f6481g = clientConfiguration;
        this.f6478d = new AWSCredentialsProviderHolder(this, null);
        this.f6478d.m65754a(cognitoCachingCredentialsProvider);
        this.f6488q = new AWSKeyValueStore(this.f6479e, f6475o, this.f6489r);
    }

    /* renamed from: a */
    public void m65778a(boolean z) {
        this.f6489r = z;
        this.f6488q.m65876a(this.f6489r);
    }

    /* renamed from: b */
    public void m65771b(boolean z) {
        this.f6477a = z;
    }

    /* renamed from: a */
    public static IdentityManager m65797a() {
        return f6474n;
    }

    /* renamed from: a */
    public static void m65789a(IdentityManager identityManager) {
        f6474n = null;
        f6474n = identityManager;
    }

    /* renamed from: b */
    public AWSConfiguration m65777b() {
        return this.f6480f;
    }

    /* renamed from: a */
    public void m65781a(AWSConfiguration aWSConfiguration) {
        this.f6480f = aWSConfiguration;
    }

    /* renamed from: c */
    public boolean m65770c() {
        if (this.f6477a) {
            Date l = this.f6478d.m65751c().m66190l();
            boolean z = true;
            if (l == null) {
                Log.d(f6472b, "Credentials are EXPIRED.");
                return true;
            }
            if (l.getTime() - (System.currentTimeMillis() - (SDKGlobalConfiguration.m66303a() * 1000)) >= 0) {
                z = false;
            }
            String str = f6472b;
            StringBuilder sb = new StringBuilder();
            sb.append("Credentials are ");
            sb.append(z ? "EXPIRED." : "OK");
            Log.d(str, sb.toString());
            return z;
        }
        throw new IllegalStateException("Federation is not enabled and does not support credentials");
    }

    /* renamed from: d */
    public AWSCredentialsProvider m65768d() {
        return this.f6478d;
    }

    /* renamed from: e */
    public CognitoCachingCredentialsProvider m65766e() {
        return this.f6478d.m65751c();
    }

    /* renamed from: f */
    public String m65764f() {
        if (this.f6477a) {
            return this.f6478d.m65751c().m66222g();
        }
        throw new IllegalStateException("Federation is not enabled and does not support user id");
    }

    /* renamed from: a */
    public void m65790a(IdentityHandler identityHandler) {
        if (this.f6477a) {
            this.f6482h.submit(new RunnableC28441(identityHandler));
            return;
        }
        throw new IllegalStateException("Federation is not enabled and does not support user id");
    }

    /* renamed from: com.amazonaws.mobile.auth.core.IdentityManager$1 */
    /* loaded from: classes2.dex */
    class RunnableC28441 implements Runnable {

        /* renamed from: a */
        Exception f6490a = null;

        /* renamed from: b */
        final /* synthetic */ IdentityHandler f6491b;

        RunnableC28441(IdentityHandler identityHandler) {
            this.f6491b = identityHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Runnable runnable;
            final String c;
            try {
                try {
                    c = IdentityManager.this.f6478d.m65751c().mo66204c();
                    String str = IdentityManager.f6472b;
                    Log.d(str, "Got Amazon Cognito Federated Identity ID: " + c);
                } catch (Exception e) {
                    this.f6490a = e;
                    Log.e(IdentityManager.f6472b, e.getMessage(), e);
                    String str2 = IdentityManager.f6472b;
                    Log.d(str2, "Got Amazon Cognito Federated Identity ID: " + ((String) null));
                    if (this.f6491b != null) {
                        runnable = new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                if (RunnableC28441.this.f6490a != null) {
                                    RunnableC28441.this.f6491b.m65799a(RunnableC28441.this.f6490a);
                                } else {
                                    RunnableC28441.this.f6491b.m65798a(r2);
                                }
                            }
                        };
                    } else {
                        return;
                    }
                }
                if (this.f6491b != null) {
                    runnable = new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RunnableC28441.this.f6490a != null) {
                                RunnableC28441.this.f6491b.m65799a(RunnableC28441.this.f6490a);
                            } else {
                                RunnableC28441.this.f6491b.m65798a(c);
                            }
                        }
                    };
                    ThreadUtils.m65725a(runnable);
                }
            } catch (Throwable th) {
                String str3 = IdentityManager.f6472b;
                Log.d(str3, "Got Amazon Cognito Federated Identity ID: " + ((String) null));
                if (this.f6491b != null) {
                    ThreadUtils.m65725a(new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (RunnableC28441.this.f6490a != null) {
                                RunnableC28441.this.f6491b.m65799a(RunnableC28441.this.f6490a);
                            } else {
                                RunnableC28441.this.f6491b.m65798a(c);
                            }
                        }
                    });
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SignInProviderResultAdapter implements SignInProviderResultHandler {

        /* renamed from: b */
        private final SignInProviderResultHandler f6515b;

        /* synthetic */ SignInProviderResultAdapter(IdentityManager identityManager, SignInProviderResultHandler signInProviderResultHandler, RunnableC28441 r3) {
            this(signInProviderResultHandler);
        }

        private SignInProviderResultAdapter(SignInProviderResultHandler signInProviderResultHandler) {
            this.f6515b = signInProviderResultHandler;
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: a */
        public void mo65702a(IdentityProvider identityProvider) {
            Log.d(IdentityManager.f6472b, String.format("SignInProviderResultAdapter.onSuccess(): %s provider sign-in succeeded.", identityProvider.m65746a()));
            IdentityManager.this.m65784a(identityProvider);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m65750a() {
            Log.d(IdentityManager.f6472b, "SignInProviderResultAdapter.onCognitoSuccess()");
            this.f6515b.mo65702a(IdentityManager.this.f6485k);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m65747a(Exception exc) {
            Log.d(IdentityManager.f6472b, "SignInProviderResultAdapter.onCognitoError()", exc);
            IdentityProvider identityProvider = IdentityManager.this.f6485k;
            IdentityManager.this.m65761h();
            this.f6515b.mo65701a(identityProvider, new CognitoAuthException(identityProvider, exc));
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: b */
        public void mo65700b(IdentityProvider identityProvider) {
            Log.d(IdentityManager.f6472b, String.format("SignInProviderResultAdapter.onCancel(): %s provider sign-in canceled.", identityProvider.m65746a()));
            this.f6515b.mo65700b(identityProvider);
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: a */
        public void mo65701a(IdentityProvider identityProvider, Exception exc) {
            Log.e(IdentityManager.f6472b, String.format("SignInProviderResultAdapter.onError(): %s provider error. %s", identityProvider.m65746a(), exc.getMessage()), exc);
            this.f6515b.mo65701a(identityProvider, new ProviderAuthException(identityProvider, exc));
        }
    }

    /* renamed from: a */
    public void m65783a(SignInStateChangeListener signInStateChangeListener) {
        synchronized (this.f6487m) {
            this.f6487m.add(signInStateChangeListener);
        }
    }

    /* renamed from: b */
    public void m65772b(SignInStateChangeListener signInStateChangeListener) {
        synchronized (this.f6487m) {
            this.f6487m.remove(signInStateChangeListener);
        }
    }

    /* renamed from: g */
    public SignInProviderResultAdapter m65762g() {
        return this.f6486l;
    }

    /* renamed from: h */
    public void m65761h() {
        Log.d(f6472b, "Signing out...");
        if (this.f6485k != null) {
            this.f6482h.submit(new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.2
                @Override // java.lang.Runnable
                public void run() {
                    IdentityManager.this.f6485k.m65740f();
                    if (IdentityManager.this.f6477a) {
                        IdentityManager.this.f6478d.m65751c().mo66197e();
                    }
                    IdentityManager.this.f6485k = null;
                    synchronized (IdentityManager.this.f6487m) {
                        Iterator it2 = IdentityManager.this.f6487m.iterator();
                        while (it2.hasNext()) {
                            ((SignInStateChangeListener) it2.next()).mo65523b();
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65779a(Map<String, String> map) {
        CognitoCachingCredentialsProvider c = this.f6478d.m65751c();
        if (this.f6477a) {
            c.mo66197e();
            c.m66205b(map);
            Log.d(f6472b, "refresh credentials");
            c.mo65615b();
            AWSKeyValueStore aWSKeyValueStore = this.f6488q;
            aWSKeyValueStore.m65878a(c.m66189m() + "." + f6476p, String.valueOf(System.currentTimeMillis() + 510000));
        }
    }

    /* renamed from: a */
    public void m65782a(SignInProviderResultHandler signInProviderResultHandler) {
        if (signInProviderResultHandler != null) {
            this.f6486l = new SignInProviderResultAdapter(this, signInProviderResultHandler, null);
            return;
        }
        throw new IllegalArgumentException("signInProviderResultHandler cannot be null.");
    }

    /* renamed from: a */
    public void m65784a(IdentityProvider identityProvider) {
        Log.d(f6472b, "federate with provider: Populate loginsMap with token.");
        final HashMap hashMap = new HashMap();
        hashMap.put(identityProvider.m65744b(), identityProvider.m65742d());
        this.f6485k = identityProvider;
        this.f6482h.submit(new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (IdentityManager.this.f6477a) {
                        IdentityManager.this.m65779a(hashMap);
                    }
                    IdentityManager.this.f6486l.m65750a();
                    synchronized (IdentityManager.this.f6487m) {
                        Iterator it2 = IdentityManager.this.f6487m.iterator();
                        while (it2.hasNext()) {
                            ((SignInStateChangeListener) it2.next()).mo65524a();
                        }
                    }
                } catch (Exception e) {
                    IdentityManager.this.f6486l.m65747a(e);
                }
            }
        });
    }

    /* renamed from: i */
    public IdentityProvider m65760i() {
        return this.f6485k;
    }

    /* renamed from: a */
    public void m65780a(Class<? extends SignInProvider> cls) {
        this.f6484j.add(cls);
    }

    /* renamed from: j */
    public Collection<Class<? extends SignInProvider>> m65759j() {
        return this.f6484j;
    }

    /* renamed from: k */
    public boolean m65758k() {
        Map<String, String> q = this.f6478d.m65751c().m66185q();
        return (q == null || q.size() == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65794a(Activity activity, final StartupAuthResultHandler startupAuthResultHandler, final AuthException authException) {
        m65793a(activity, new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.4
            @Override // java.lang.Runnable
            public void run() {
                startupAuthResultHandler.m65726a(new StartupAuthResult(IdentityManager.this, new StartupAuthErrorDetails(authException, null)));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m65793a(final Activity activity, final Runnable runnable) {
        this.f6482h.submit(new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    IdentityManager.this.f6483i.await();
                } catch (InterruptedException unused) {
                    Log.d(IdentityManager.f6472b, "Interrupted while waiting for startup auth minimum delay.");
                }
                activity.runOnUiThread(runnable);
            }
        });
    }

    /* renamed from: a */
    public void m65795a(Activity activity, StartupAuthResultHandler startupAuthResultHandler, long j) {
        Log.d(f6472b, "Resume Session called.");
        this.f6482h.submit(new RunnableC28506(activity, startupAuthResultHandler, j));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.amazonaws.mobile.auth.core.IdentityManager$6 */
    /* loaded from: classes2.dex */
    public class RunnableC28506 implements Runnable {

        /* renamed from: a */
        final /* synthetic */ Activity f6504a;

        /* renamed from: b */
        final /* synthetic */ StartupAuthResultHandler f6505b;

        /* renamed from: c */
        final /* synthetic */ long f6506c;

        RunnableC28506(Activity activity, StartupAuthResultHandler startupAuthResultHandler, long j) {
            this.f6504a = activity;
            this.f6505b = startupAuthResultHandler;
            this.f6506c = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d(IdentityManager.f6472b, "Looking for a previously signed-in session.");
            SignInManager a = SignInManager.m65717a(this.f6504a.getApplicationContext());
            SignInProvider d = a.m65711d();
            if (d != null) {
                String str = IdentityManager.f6472b;
                Log.d(str, "Refreshing credentials with sign-in provider " + d.m65746a());
                a.m65719a(this.f6504a, d, new SignInProviderResultHandler() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.6.1
                    @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
                    /* renamed from: a */
                    public void mo65702a(IdentityProvider identityProvider) {
                        Log.d(IdentityManager.f6472b, "Successfully got AWS Credentials.");
                        IdentityManager.this.m65793a(RunnableC28506.this.f6504a, new Runnable() { // from class: com.amazonaws.mobile.auth.core.IdentityManager.6.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                RunnableC28506.this.f6505b.m65726a(new StartupAuthResult(IdentityManager.this, null));
                            }
                        });
                    }

                    @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
                    /* renamed from: b */
                    public void mo65700b(IdentityProvider identityProvider) {
                        Log.wtf(IdentityManager.f6472b, "Cancel can't happen when handling a previously signed-in user.");
                    }

                    @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
                    /* renamed from: a */
                    public void mo65701a(IdentityProvider identityProvider, Exception exc) {
                        Log.e(IdentityManager.f6472b, String.format("Federate with Cognito with %s Sign-in provider failed. Error: %s", identityProvider.m65746a(), exc.getMessage()), exc);
                        if (exc instanceof AuthException) {
                            IdentityManager.this.m65794a(RunnableC28506.this.f6504a, RunnableC28506.this.f6505b, (AuthException) exc);
                        } else {
                            IdentityManager.this.m65794a(RunnableC28506.this.f6504a, RunnableC28506.this.f6505b, new AuthException(identityProvider, exc));
                        }
                    }
                });
            } else {
                IdentityManager.this.m65794a(this.f6504a, this.f6505b, (AuthException) null);
            }
            long j = this.f6506c;
            if (j > 0) {
                try {
                    Thread.sleep(j);
                } catch (InterruptedException unused) {
                    Log.i(IdentityManager.f6472b, "Interrupted while waiting for resume session timeout.");
                }
            }
            IdentityManager.this.f6483i.countDown();
        }
    }

    /* renamed from: a */
    public void m65796a(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        m65795a(activity, startupAuthResultHandler, 0L);
    }

    @Deprecated
    /* renamed from: b */
    public void m65776b(Activity activity, StartupAuthResultHandler startupAuthResultHandler) {
        m65795a(activity, startupAuthResultHandler, 0L);
    }

    @Deprecated
    /* renamed from: b */
    public void m65775b(Activity activity, StartupAuthResultHandler startupAuthResultHandler, long j) {
        m65795a(activity, startupAuthResultHandler, j);
    }

    /* renamed from: l */
    public void m65757l() {
        this.f6483i.countDown();
    }

    @Deprecated
    /* renamed from: a */
    public void m65791a(Context context, SignInResultHandler signInResultHandler) {
        m65774b(context, signInResultHandler);
    }

    /* renamed from: b */
    public void m65774b(Context context, SignInResultHandler signInResultHandler) {
        try {
            SignInManager.m65717a(context.getApplicationContext()).m65716a(signInResultHandler);
        } catch (Exception e) {
            Log.e(f6472b, "Error in instantiating SignInManager. Check the context and completion handler.", e);
        }
    }

    /* renamed from: a */
    private void m65792a(Context context, ClientConfiguration clientConfiguration) {
        Log.d(f6472b, "Creating the Cognito Caching Credentials Provider with a refreshing Cognito Identity Provider.");
        if (this.f6477a) {
            JSONObject n = m65755n();
            try {
                String string = n.getString("Region");
                String string2 = n.getString("PoolId");
                Regions fromName = Regions.fromName(string);
                CognitoCachingCredentialsProvider cognitoCachingCredentialsProvider = new CognitoCachingCredentialsProvider(context, new AWSRefreshingCognitoIdentityProvider(null, string2, clientConfiguration, fromName), fromName, clientConfiguration);
                cognitoCachingCredentialsProvider.m66225a(this.f6489r);
                this.f6478d.m65754a(cognitoCachingCredentialsProvider);
            } catch (JSONException e) {
                throw new IllegalArgumentException("Failed to read configuration for CognitoIdentity", e);
            }
        }
    }

    /* renamed from: n */
    private JSONObject m65755n() throws IllegalArgumentException {
        try {
            return this.f6480f.m65304a("CredentialsProvider").getJSONObject("CognitoIdentity").getJSONObject(this.f6480f.m65303b());
        } catch (Exception e) {
            throw new IllegalArgumentException("Cannot access Cognito IdentityPoolId from the awsconfiguration.json file.", e);
        }
    }
}
