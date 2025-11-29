package com.amazonaws.mobile.auth.core.signin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import com.amazonaws.mobile.auth.core.IdentityManager;
import com.amazonaws.mobile.auth.core.IdentityProvider;
import com.amazonaws.mobile.auth.core.SignInResultHandler;
import com.amazonaws.mobile.auth.core.internal.util.ThreadUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class SignInManager {

    /* renamed from: a */
    private static final String f6520a = "SignInManager";

    /* renamed from: c */
    private static volatile SignInManager f6521c;

    /* renamed from: d */
    private volatile SignInResultHandler f6523d;

    /* renamed from: f */
    private SignInProviderResultAdapter f6525f;

    /* renamed from: b */
    private final Map<Class<? extends SignInProvider>, SignInProvider> f6522b = new HashMap();

    /* renamed from: e */
    private final SparseArray<SignInPermissionsHandler> f6524e = new SparseArray<>();

    private SignInManager(Context context) {
        for (Class<? extends SignInProvider> cls : IdentityManager.m65797a().m65759j()) {
            try {
                SignInProvider newInstance = cls.newInstance();
                if (newInstance != null) {
                    newInstance.m65745a(context, IdentityManager.m65797a().m65777b());
                    this.f6522b.put(cls, newInstance);
                    if (newInstance instanceof SignInPermissionsHandler) {
                        SignInPermissionsHandler signInPermissionsHandler = (SignInPermissionsHandler) newInstance;
                        this.f6524e.put(signInPermissionsHandler.m65707a(), signInPermissionsHandler);
                    }
                }
            } catch (IllegalAccessException unused) {
                String str = f6520a;
                Log.e(str, "Unable to instantiate " + cls.getSimpleName() + " . Skipping this provider.");
            } catch (InstantiationException unused2) {
                String str2 = f6520a;
                Log.e(str2, "Unable to instantiate " + cls.getSimpleName() + " . Skipping this provider.");
            }
        }
        f6521c = this;
    }

    /* renamed from: a */
    public static synchronized SignInManager m65722a() {
        SignInManager signInManager;
        synchronized (SignInManager.class) {
            signInManager = f6521c;
        }
        return signInManager;
    }

    /* renamed from: a */
    public static synchronized SignInManager m65717a(Context context) {
        SignInManager signInManager;
        synchronized (SignInManager.class) {
            if (f6521c == null) {
                f6521c = new SignInManager(context);
            }
            signInManager = f6521c;
        }
        return signInManager;
    }

    /* renamed from: a */
    public void m65716a(SignInResultHandler signInResultHandler) {
        this.f6523d = signInResultHandler;
    }

    /* renamed from: b */
    public SignInResultHandler m65713b() {
        return this.f6523d;
    }

    /* renamed from: c */
    public static synchronized void m65712c() {
        synchronized (SignInManager.class) {
            f6521c = null;
        }
    }

    /* renamed from: d */
    public SignInProvider m65711d() {
        String str = f6520a;
        Log.d(str, "Providers: " + Collections.singletonList(this.f6522b));
        for (SignInProvider signInProvider : this.f6522b.values()) {
            if (signInProvider.m65743c()) {
                String str2 = f6520a;
                Log.d(str2, "Refreshing provider: " + signInProvider.m65746a());
                return signInProvider;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class SignInProviderResultAdapter implements SignInProviderResultHandler {

        /* renamed from: b */
        private final SignInProviderResultHandler f6527b;

        /* renamed from: c */
        private final Activity f6528c;

        private SignInProviderResultAdapter(Activity activity, SignInProviderResultHandler signInProviderResultHandler) {
            this.f6527b = signInProviderResultHandler;
            this.f6528c = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Activity m65710a() {
            return this.f6528c;
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: a */
        public void mo65702a(final IdentityProvider identityProvider) {
            ThreadUtils.m65725a(new Runnable() { // from class: com.amazonaws.mobile.auth.core.signin.SignInManager.SignInProviderResultAdapter.1
                @Override // java.lang.Runnable
                public void run() {
                    SignInProviderResultAdapter.this.f6527b.mo65702a(identityProvider);
                }
            });
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: b */
        public void mo65700b(final IdentityProvider identityProvider) {
            ThreadUtils.m65725a(new Runnable() { // from class: com.amazonaws.mobile.auth.core.signin.SignInManager.SignInProviderResultAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    SignInProviderResultAdapter.this.f6527b.mo65700b(identityProvider);
                }
            });
        }

        @Override // com.amazonaws.mobile.auth.core.signin.SignInProviderResultHandler
        /* renamed from: a */
        public void mo65701a(final IdentityProvider identityProvider, final Exception exc) {
            ThreadUtils.m65725a(new Runnable() { // from class: com.amazonaws.mobile.auth.core.signin.SignInManager.SignInProviderResultAdapter.3
                @Override // java.lang.Runnable
                public void run() {
                    SignInProviderResultAdapter.this.f6527b.mo65701a(identityProvider, exc);
                }
            });
        }
    }

    /* renamed from: a */
    public void m65719a(Activity activity, IdentityProvider identityProvider, SignInProviderResultHandler signInProviderResultHandler) {
        if (identityProvider != null) {
            if (identityProvider.m65742d() == null) {
                signInProviderResultHandler.mo65701a(identityProvider, new IllegalArgumentException("Given provider not previously logged in."));
            }
            this.f6525f = new SignInProviderResultAdapter(activity, signInProviderResultHandler);
            IdentityManager.m65797a().m65782a(this.f6525f);
            IdentityManager.m65797a().m65784a(identityProvider);
            return;
        }
        throw new IllegalArgumentException("The sign-in provider cannot be null.");
    }

    /* renamed from: a */
    public void m65718a(Activity activity, SignInProviderResultHandler signInProviderResultHandler) {
        this.f6525f = new SignInProviderResultAdapter(activity, signInProviderResultHandler);
        IdentityManager.m65797a().m65782a(this.f6525f);
    }

    /* renamed from: a */
    public View.OnClickListener m65714a(Class<? extends SignInProvider> cls, View view) {
        return m65715a(cls).m65703a(this.f6525f.m65710a(), view, IdentityManager.m65797a().m65762g());
    }

    /* renamed from: a */
    private SignInProvider m65715a(Class<? extends SignInProvider> cls) {
        SignInProvider signInProvider = this.f6522b.get(cls);
        if (signInProvider != null) {
            return signInProvider;
        }
        throw new IllegalArgumentException("No such provider : " + cls.getName());
    }

    /* renamed from: a */
    public boolean m65721a(int i, int i2, Intent intent) {
        for (SignInProvider signInProvider : this.f6522b.values()) {
            if (signInProvider.m65705a(i)) {
                signInProvider.m65704a(i, i2, intent);
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public void m65720a(int i, String[] strArr, int[] iArr) {
        SignInPermissionsHandler signInPermissionsHandler = this.f6524e.get(i);
        if (signInPermissionsHandler != null) {
            signInPermissionsHandler.m65706a(i, strArr, iArr);
        }
    }
}
