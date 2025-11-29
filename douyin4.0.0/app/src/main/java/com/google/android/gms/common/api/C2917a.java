package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a.AbstractC2921d;
import com.google.android.gms.common.internal.AbstractC3215e;
import com.google.android.gms.common.internal.AbstractC3242p;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3228f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.a */
/* loaded from: classes.dex */
public final class C2917a<O extends AbstractC2921d> {

    /* renamed from: a */
    private final AbstractC2918a<?, O> f20850a;

    /* renamed from: c */
    private final C2930g<?> f20852c;

    /* renamed from: e */
    private final String f20854e;

    /* renamed from: b */
    private final AbstractC2932i<?, O> f20851b = null;

    /* renamed from: d */
    private final C2933j<?> f20853d = null;

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2918a<T extends AbstractC2929f, O> extends AbstractC2928e<T, O> {
        @KeepForSdk
        /* renamed from: a */
        public abstract T mo18230a(Context context, Looper looper, C3228f fVar, O o, AbstractC2944i.AbstractC2946b bVar, AbstractC2944i.AbstractC2947c cVar);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2919b {
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$c */
    /* loaded from: classes.dex */
    public static class C2920c<C extends AbstractC2919b> {
    }

    /* renamed from: com.google.android.gms.common.api.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC2921d {

        /* renamed from: com.google.android.gms.common.api.a$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC2922a extends AbstractC2924c, AbstractC2926e {
            /* renamed from: a */
            Account m22440a();
        }

        /* renamed from: com.google.android.gms.common.api.a$d$b */
        /* loaded from: classes.dex */
        public interface AbstractC2923b extends AbstractC2924c {
            /* renamed from: a */
            GoogleSignInAccount m22439a();
        }

        /* renamed from: com.google.android.gms.common.api.a$d$c */
        /* loaded from: classes.dex */
        public interface AbstractC2924c extends AbstractC2921d {
        }

        /* renamed from: com.google.android.gms.common.api.a$d$d */
        /* loaded from: classes.dex */
        public static final class C2925d implements AbstractC2926e {
            private C2925d() {
            }
        }

        /* renamed from: com.google.android.gms.common.api.a$d$e */
        /* loaded from: classes.dex */
        public interface AbstractC2926e extends AbstractC2921d {
        }

        /* renamed from: com.google.android.gms.common.api.a$d$f */
        /* loaded from: classes.dex */
        public interface AbstractC2927f extends AbstractC2924c, AbstractC2926e {
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC2929f extends AbstractC2919b {
        @KeepForSdk
        /* renamed from: a */
        void mo21275a();

        @KeepForSdk
        /* renamed from: a */
        void m22436a(AbstractC3215e.AbstractC3218c cVar);

        @KeepForSdk
        /* renamed from: a */
        void m22435a(AbstractC3215e.AbstractC3220e eVar);

        @KeepForSdk
        /* renamed from: a */
        void m22434a(AbstractC3242p pVar, Set<Scope> set);

        @KeepForSdk
        /* renamed from: a */
        void m22433a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        @KeepForSdk
        /* renamed from: b */
        boolean m22432b();

        @KeepForSdk
        /* renamed from: c */
        boolean m22431c();

        @KeepForSdk
        /* renamed from: d */
        boolean mo18223d();

        @KeepForSdk
        /* renamed from: e */
        boolean m22430e();

        @KeepForSdk
        /* renamed from: f */
        boolean m22429f();

        @KeepForSdk
        /* renamed from: g */
        boolean m22428g();

        @KeepForSdk
        /* renamed from: h */
        Intent m22427h();

        @Nullable
        @KeepForSdk
        /* renamed from: i */
        IBinder m22426i();

        @KeepForSdk
        /* renamed from: j */
        Feature[] mo21472j();

        @KeepForSdk
        /* renamed from: k */
        String m22425k();

        @KeepForSdk
        /* renamed from: l */
        int mo18222l();

        @KeepForSdk
        /* renamed from: m */
        Feature[] m22424m();
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$g */
    /* loaded from: classes.dex */
    public static final class C2930g<C extends AbstractC2929f> extends C2920c<C> {
    }

    /* renamed from: com.google.android.gms.common.api.a$h */
    /* loaded from: classes.dex */
    public interface AbstractC2931h<T extends IInterface> extends AbstractC2919b {
        /* renamed from: a */
        T m22421a(IBinder iBinder);

        /* renamed from: a */
        String m22423a();

        /* renamed from: a */
        void m22422a(int i, T t);

        /* renamed from: b */
        String m22420b();

        /* renamed from: c */
        Context m22419c();
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.a$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2932i<T extends AbstractC2931h, O> extends AbstractC2928e<T, O> {
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.a$j */
    /* loaded from: classes.dex */
    public static final class C2933j<C extends AbstractC2931h> extends C2920c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends AbstractC2929f> C2917a(String str, AbstractC2918a<C, O> aVar, C2930g<C> gVar) {
        C3156aa.m21634a(aVar, "Cannot construct an Api with a null ClientBuilder");
        C3156aa.m21634a(gVar, "Cannot construct an Api with a null ClientKey");
        this.f20854e = str;
        this.f20850a = aVar;
        this.f20852c = gVar;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2928e<T extends AbstractC2919b, O> {
        @KeepForSdk

        /* renamed from: a */
        public static final int f20855a = 1;
        @KeepForSdk

        /* renamed from: b */
        public static final int f20856b = 2;
        @KeepForSdk

        /* renamed from: c */
        public static final int f20857c = Integer.MAX_VALUE;

        @KeepForSdk
        /* renamed from: a */
        public int m22438a() {
            return Integer.MAX_VALUE;
        }

        @KeepForSdk
        /* renamed from: a */
        public List<Scope> m22437a(O o) {
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public final AbstractC2928e<?, O> m22444a() {
        return this.f20850a;
    }

    /* renamed from: b */
    public final AbstractC2918a<?, O> m22443b() {
        C3156aa.m21630a(this.f20850a != null, "This API was constructed with a SimpleClientBuilder. Use getSimpleClientBuilder");
        return this.f20850a;
    }

    /* renamed from: c */
    public final C2920c<?> m22442c() {
        C2930g<?> gVar = this.f20852c;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null client keys. This should not be possible.");
    }

    /* renamed from: d */
    public final String m22441d() {
        return this.f20854e;
    }
}
