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
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a.AbstractC2558d;
import com.google.android.gms.common.internal.AbstractC2852e;
import com.google.android.gms.common.internal.AbstractC2879p;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2865f;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* renamed from: com.google.android.gms.common.api.a */
/* loaded from: classes.dex */
public final class C2554a<O extends AbstractC2558d> {

    /* renamed from: a */
    private final AbstractC2555a<?, O> f18824a;

    /* renamed from: c */
    private final C2567g<?> f18826c;

    /* renamed from: e */
    private final String f18828e;

    /* renamed from: b */
    private final AbstractC2569i<?, O> f18825b = null;

    /* renamed from: d */
    private final C2570j<?> f18827d = null;

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$a */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2555a<T extends AbstractC2566f, O> extends AbstractC2565e<T, O> {
        @KeepForSdk
        /* renamed from: a */
        public abstract T mo15645a(Context context, Looper looper, C2865f fVar, O o, AbstractC2581i.AbstractC2583b bVar, AbstractC2581i.AbstractC2584c cVar);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2556b {
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$c */
    /* loaded from: classes.dex */
    public static class C2557c<C extends AbstractC2556b> {
    }

    /* renamed from: com.google.android.gms.common.api.a$d */
    /* loaded from: classes.dex */
    public interface AbstractC2558d {

        /* renamed from: com.google.android.gms.common.api.a$d$a */
        /* loaded from: classes.dex */
        public interface AbstractC2559a extends AbstractC2561c, AbstractC2563e {
            /* renamed from: a */
            Account m19855a();
        }

        /* renamed from: com.google.android.gms.common.api.a$d$b */
        /* loaded from: classes.dex */
        public interface AbstractC2560b extends AbstractC2561c {
            /* renamed from: a */
            GoogleSignInAccount m19854a();
        }

        /* renamed from: com.google.android.gms.common.api.a$d$c */
        /* loaded from: classes.dex */
        public interface AbstractC2561c extends AbstractC2558d {
        }

        /* renamed from: com.google.android.gms.common.api.a$d$d */
        /* loaded from: classes.dex */
        public static final class C2562d implements AbstractC2563e {
            private C2562d() {
            }
        }

        /* renamed from: com.google.android.gms.common.api.a$d$e */
        /* loaded from: classes.dex */
        public interface AbstractC2563e extends AbstractC2558d {
        }

        /* renamed from: com.google.android.gms.common.api.a$d$f */
        /* loaded from: classes.dex */
        public interface AbstractC2564f extends AbstractC2561c, AbstractC2563e {
        }
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$f */
    /* loaded from: classes.dex */
    public interface AbstractC2566f extends AbstractC2556b {
        @KeepForSdk
        /* renamed from: a */
        void mo18690a();

        @KeepForSdk
        /* renamed from: a */
        void m19851a(AbstractC2852e.AbstractC2855c cVar);

        @KeepForSdk
        /* renamed from: a */
        void m19850a(AbstractC2852e.AbstractC2857e eVar);

        @KeepForSdk
        /* renamed from: a */
        void m19849a(AbstractC2879p pVar, Set<Scope> set);

        @KeepForSdk
        /* renamed from: a */
        void m19848a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        @KeepForSdk
        /* renamed from: b */
        boolean m19847b();

        @KeepForSdk
        /* renamed from: c */
        boolean m19846c();

        @KeepForSdk
        /* renamed from: d */
        boolean mo15638d();

        @KeepForSdk
        /* renamed from: e */
        boolean m19845e();

        @KeepForSdk
        /* renamed from: f */
        boolean m19844f();

        @KeepForSdk
        /* renamed from: g */
        boolean m19843g();

        @KeepForSdk
        /* renamed from: h */
        Intent m19842h();

        @Nullable
        @KeepForSdk
        /* renamed from: i */
        IBinder m19841i();

        @KeepForSdk
        /* renamed from: j */
        Feature[] mo18887j();

        @KeepForSdk
        /* renamed from: k */
        String m19840k();

        @KeepForSdk
        /* renamed from: l */
        int mo15637l();

        @KeepForSdk
        /* renamed from: m */
        Feature[] m19839m();
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$g */
    /* loaded from: classes.dex */
    public static final class C2567g<C extends AbstractC2566f> extends C2557c<C> {
    }

    /* renamed from: com.google.android.gms.common.api.a$h */
    /* loaded from: classes.dex */
    public interface AbstractC2568h<T extends IInterface> extends AbstractC2556b {
        /* renamed from: a */
        T m19836a(IBinder iBinder);

        /* renamed from: a */
        String m19838a();

        /* renamed from: a */
        void m19837a(int i, T t);

        /* renamed from: b */
        String m19835b();

        /* renamed from: c */
        Context m19834c();
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.a$i */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2569i<T extends AbstractC2568h, O> extends AbstractC2565e<T, O> {
    }

    @VisibleForTesting
    /* renamed from: com.google.android.gms.common.api.a$j */
    /* loaded from: classes.dex */
    public static final class C2570j<C extends AbstractC2568h> extends C2557c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends AbstractC2566f> C2554a(String str, AbstractC2555a<C, O> aVar, C2567g<C> gVar) {
        C2793aa.m19049a(aVar, "Cannot construct an Api with a null ClientBuilder");
        C2793aa.m19049a(gVar, "Cannot construct an Api with a null ClientKey");
        this.f18828e = str;
        this.f18824a = aVar;
        this.f18826c = gVar;
    }

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$e */
    /* loaded from: classes.dex */
    public static abstract class AbstractC2565e<T extends AbstractC2556b, O> {
        @KeepForSdk

        /* renamed from: a */
        public static final int f18829a = 1;
        @KeepForSdk

        /* renamed from: b */
        public static final int f18830b = 2;
        @KeepForSdk

        /* renamed from: c */
        public static final int f18831c = Integer.MAX_VALUE;

        @KeepForSdk
        /* renamed from: a */
        public int m19853a() {
            return Integer.MAX_VALUE;
        }

        @KeepForSdk
        /* renamed from: a */
        public List<Scope> m19852a(O o) {
            return Collections.emptyList();
        }
    }

    /* renamed from: a */
    public final AbstractC2565e<?, O> m19859a() {
        return this.f18824a;
    }

    /* renamed from: b */
    public final AbstractC2555a<?, O> m19858b() {
        C2793aa.m19045a(this.f18824a != null, "This API was constructed with a SimpleClientBuilder. Use getSimpleClientBuilder");
        return this.f18824a;
    }

    /* renamed from: c */
    public final C2557c<?> m19857c() {
        C2567g<?> gVar = this.f18826c;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null client keys. This should not be possible.");
    }

    /* renamed from: d */
    public final String m19856d() {
        return this.f18828e;
    }
}
