package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

@VisibleForTesting
@KeepForSdk
/* loaded from: classes.dex */
public final class f {
    public static final String l = "com.google.android.gms.common.internal.ClientSettings.sessionId";

    /* renamed from: a  reason: collision with root package name */
    private final Account f5994a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<Scope> f5995b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<Scope> f5996c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<com.google.android.gms.common.api.a<?>, b> f5997d;
    private final int e;
    private final View f;
    private final String g;
    private final String h;
    private final c.c.a.a.g.a i;
    private final boolean j;
    private Integer k;

    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Account f5998a;

        /* renamed from: b  reason: collision with root package name */
        private b.b.b<Scope> f5999b;

        /* renamed from: c  reason: collision with root package name */
        private Map<com.google.android.gms.common.api.a<?>, b> f6000c;
        private View e;
        private String f;
        private String g;
        private boolean i;

        /* renamed from: d  reason: collision with root package name */
        private int f6001d = 0;
        private c.c.a.a.g.a h = c.c.a.a.g.a.w0;

        public final a a(Account account) {
            this.f5998a = account;
            return this;
        }

        @KeepForSdk
        public final a b(String str) {
            this.f = str;
            return this;
        }

        public final a a(Scope scope) {
            if (this.f5999b == null) {
                this.f5999b = new b.b.b<>();
            }
            this.f5999b.add(scope);
            return this;
        }

        public final a b() {
            this.i = true;
            return this;
        }

        public final a a(Collection<Scope> collection) {
            if (this.f5999b == null) {
                this.f5999b = new b.b.b<>();
            }
            this.f5999b.addAll(collection);
            return this;
        }

        public final a a(Map<com.google.android.gms.common.api.a<?>, b> map) {
            this.f6000c = map;
            return this;
        }

        public final a a(int i) {
            this.f6001d = i;
            return this;
        }

        public final a a(View view) {
            this.e = view;
            return this;
        }

        public final a a(String str) {
            this.g = str;
            return this;
        }

        public final a a(c.c.a.a.g.a aVar) {
            this.h = aVar;
            return this;
        }

        @KeepForSdk
        public final f a() {
            return new f(this.f5998a, this.f5999b, this.f6000c, this.f6001d, this.e, this.f, this.g, this.h, this.i);
        }
    }

    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final Set<Scope> f6002a;

        public b(Set<Scope> set) {
            a0.a(set);
            this.f6002a = Collections.unmodifiableSet(set);
        }
    }

    @KeepForSdk
    public f(Account account, Set<Scope> set, Map<com.google.android.gms.common.api.a<?>, b> map, int i, View view, String str, String str2, c.c.a.a.g.a aVar) {
        this(account, set, map, i, view, str, str2, aVar, false);
    }

    @KeepForSdk
    public static f a(Context context) {
        return new i.a(context).b();
    }

    @KeepForSdk
    @Nullable
    @Deprecated
    public final String b() {
        Account account = this.f5994a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @KeepForSdk
    public final Account c() {
        Account account = this.f5994a;
        return account != null ? account : new Account("<<default account>>", com.google.android.gms.common.internal.b.f5967a);
    }

    @KeepForSdk
    public final Set<Scope> d() {
        return this.f5996c;
    }

    @Nullable
    public final Integer e() {
        return this.k;
    }

    @KeepForSdk
    public final int f() {
        return this.e;
    }

    public final Map<com.google.android.gms.common.api.a<?>, b> g() {
        return this.f5997d;
    }

    @Nullable
    public final String h() {
        return this.h;
    }

    @KeepForSdk
    @Nullable
    public final String i() {
        return this.g;
    }

    @KeepForSdk
    public final Set<Scope> j() {
        return this.f5995b;
    }

    @Nullable
    public final c.c.a.a.g.a k() {
        return this.i;
    }

    @KeepForSdk
    @Nullable
    public final View l() {
        return this.f;
    }

    public final boolean m() {
        return this.j;
    }

    public f(Account account, Set<Scope> set, Map<com.google.android.gms.common.api.a<?>, b> map, int i, View view, String str, String str2, c.c.a.a.g.a aVar, boolean z) {
        this.f5994a = account;
        this.f5995b = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f5997d = map == null ? Collections.EMPTY_MAP : map;
        this.f = view;
        this.e = i;
        this.g = str;
        this.h = str2;
        this.i = aVar;
        this.j = z;
        HashSet hashSet = new HashSet(this.f5995b);
        for (b bVar : this.f5997d.values()) {
            hashSet.addAll(bVar.f6002a);
        }
        this.f5996c = Collections.unmodifiableSet(hashSet);
    }

    @KeepForSdk
    @Nullable
    public final Account a() {
        return this.f5994a;
    }

    public final void a(Integer num) {
        this.k = num;
    }

    @KeepForSdk
    public final Set<Scope> a(com.google.android.gms.common.api.a<?> aVar) {
        b bVar = this.f5997d.get(aVar);
        if (bVar == null || bVar.f6002a.isEmpty()) {
            return this.f5995b;
        }
        HashSet hashSet = new HashSet(this.f5995b);
        hashSet.addAll(bVar.f6002a);
        return hashSet;
    }
}
