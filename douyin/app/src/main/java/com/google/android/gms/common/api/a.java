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
import com.google.android.gms.common.api.a.d;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.e;
import com.google.android.gms.common.internal.p;
import com.google.android.gms.common.util.VisibleForTesting;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class a<O extends d> {

    /* renamed from: a  reason: collision with root package name */
    private final AbstractC0213a<?, O> f5738a;

    /* renamed from: c  reason: collision with root package name */
    private final g<?> f5740c;
    private final String e;

    /* renamed from: b  reason: collision with root package name */
    private final i<?, O> f5739b = null;

    /* renamed from: d  reason: collision with root package name */
    private final j<?> f5741d = null;

    @VisibleForTesting
    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractC0213a<T extends f, O> extends e<T, O> {
        @KeepForSdk
        public abstract T a(Context context, Looper looper, com.google.android.gms.common.internal.f fVar, O o, i.b bVar, i.c cVar);
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface b {
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public static class c<C extends b> {
    }

    /* loaded from: classes.dex */
    public interface d {

        /* renamed from: com.google.android.gms.common.api.a$d$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public interface AbstractC0214a extends c, e {
            Account f();
        }

        /* loaded from: classes.dex */
        public interface b extends c {
            GoogleSignInAccount a();
        }

        /* loaded from: classes.dex */
        public interface c extends d {
        }

        /* renamed from: com.google.android.gms.common.api.a$d$d  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0215d implements e {
            private C0215d() {
            }
        }

        /* loaded from: classes.dex */
        public interface e extends d {
        }

        /* loaded from: classes.dex */
        public interface f extends c, e {
        }
    }

    @VisibleForTesting
    @KeepForSdk
    /* loaded from: classes.dex */
    public static abstract class e<T extends b, O> {
        @KeepForSdk

        /* renamed from: a  reason: collision with root package name */
        public static final int f5742a = 1;
        @KeepForSdk

        /* renamed from: b  reason: collision with root package name */
        public static final int f5743b = 2;
        @KeepForSdk

        /* renamed from: c  reason: collision with root package name */
        public static final int f5744c = Integer.MAX_VALUE;

        @KeepForSdk
        public int a() {
            return Integer.MAX_VALUE;
        }

        @KeepForSdk
        public List<Scope> a(O o) {
            return Collections.emptyList();
        }
    }

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface f extends b {
        @KeepForSdk
        void a(e.c cVar);

        @KeepForSdk
        void a(e.AbstractC0218e eVar);

        @KeepForSdk
        void a(p pVar, Set<Scope> set);

        @KeepForSdk
        void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

        @KeepForSdk
        boolean a();

        @KeepForSdk
        boolean b();

        @KeepForSdk
        boolean c();

        @KeepForSdk
        String d();

        @KeepForSdk
        void disconnect();

        @KeepForSdk
        Feature[] f();

        @KeepForSdk
        boolean g();

        @KeepForSdk
        int h();

        @KeepForSdk
        Feature[] i();

        @KeepForSdk
        boolean isConnected();

        @KeepForSdk
        Intent j();

        @KeepForSdk
        boolean k();

        @Nullable
        @KeepForSdk
        IBinder l();
    }

    @VisibleForTesting
    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class g<C extends f> extends c<C> {
    }

    /* loaded from: classes.dex */
    public interface h<T extends IInterface> extends b {
        T a(IBinder iBinder);

        void a(int i, T t);

        Context getContext();

        String m();

        String n();
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static abstract class i<T extends h, O> extends e<T, O> {
    }

    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class j<C extends h> extends c<C> {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <C extends f> a(String str, AbstractC0213a<C, O> aVar, g<C> gVar) {
        a0.a(aVar, "Cannot construct an Api with a null ClientBuilder");
        a0.a(gVar, "Cannot construct an Api with a null ClientKey");
        this.e = str;
        this.f5738a = aVar;
        this.f5740c = gVar;
    }

    public final c<?> a() {
        g<?> gVar = this.f5740c;
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This API was constructed with null client keys. This should not be possible.");
    }

    public final String b() {
        return this.e;
    }

    public final e<?, O> c() {
        return this.f5738a;
    }

    public final AbstractC0213a<?, O> d() {
        a0.b(this.f5738a != null, "This API was constructed with a SimpleClientBuilder. Use getSimpleClientBuilder");
        return this.f5738a;
    }
}
