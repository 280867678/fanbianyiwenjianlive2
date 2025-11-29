package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.p013b.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2581i;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.C3783a;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

@VisibleForTesting
@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.f */
/* loaded from: classes.dex */
public final class C2865f {

    /* renamed from: a */
    public static final String f19534a = "com.google.android.gms.common.internal.ClientSettings.sessionId";

    /* renamed from: b */
    private final Account f19535b;

    /* renamed from: c */
    private final Set<Scope> f19536c;

    /* renamed from: d */
    private final Set<Scope> f19537d;

    /* renamed from: e */
    private final Map<C2554a<?>, C2867b> f19538e;

    /* renamed from: f */
    private final int f19539f;

    /* renamed from: g */
    private final View f19540g;

    /* renamed from: h */
    private final String f19541h;

    /* renamed from: i */
    private final String f19542i;

    /* renamed from: j */
    private final C3783a f19543j;

    /* renamed from: k */
    private final boolean f19544k;

    /* renamed from: l */
    private Integer f19545l;

    /* renamed from: com.google.android.gms.common.internal.f$b */
    /* loaded from: classes.dex */
    public static final class C2867b {

        /* renamed from: a */
        public final Set<Scope> f19555a;

        public C2867b(Set<Scope> set) {
            C2793aa.m19050a(set);
            this.f19555a = Collections.unmodifiableSet(set);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2865f m18932a(Context context) {
        return new AbstractC2581i.C2582a(context).m19775b();
    }

    @KeepForSdk
    public C2865f(Account account, Set<Scope> set, Map<C2554a<?>, C2867b> map, int i, View view, String str, String str2, C3783a aVar) {
        this(account, set, map, i, view, str, str2, aVar, false);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.f$a */
    /* loaded from: classes.dex */
    public static final class C2866a {

        /* renamed from: a */
        private Account f19546a;

        /* renamed from: b */
        private ArraySet<Scope> f19547b;

        /* renamed from: c */
        private Map<C2554a<?>, C2867b> f19548c;

        /* renamed from: e */
        private View f19550e;

        /* renamed from: f */
        private String f19551f;

        /* renamed from: g */
        private String f19552g;

        /* renamed from: i */
        private boolean f19554i;

        /* renamed from: d */
        private int f19549d = 0;

        /* renamed from: h */
        private C3783a f19553h = C3783a.f21563a;

        /* renamed from: a */
        public final C2866a m18915a(Account account) {
            this.f19546a = account;
            return this;
        }

        /* renamed from: a */
        public final C2866a m18913a(Scope scope) {
            if (this.f19547b == null) {
                this.f19547b = new ArraySet<>();
            }
            this.f19547b.add(scope);
            return this;
        }

        /* renamed from: a */
        public final C2866a m18910a(Collection<Scope> collection) {
            if (this.f19547b == null) {
                this.f19547b = new ArraySet<>();
            }
            this.f19547b.addAll(collection);
            return this;
        }

        /* renamed from: a */
        public final C2866a m18909a(Map<C2554a<?>, C2867b> map) {
            this.f19548c = map;
            return this;
        }

        /* renamed from: a */
        public final C2866a m18916a(int i) {
            this.f19549d = i;
            return this;
        }

        /* renamed from: a */
        public final C2866a m18914a(View view) {
            this.f19550e = view;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public final C2866a m18911a(String str) {
            this.f19551f = str;
            return this;
        }

        /* renamed from: b */
        public final C2866a m18907b(String str) {
            this.f19552g = str;
            return this;
        }

        /* renamed from: a */
        public final C2866a m18912a(C3783a aVar) {
            this.f19553h = aVar;
            return this;
        }

        /* renamed from: a */
        public final C2866a m18917a() {
            this.f19554i = true;
            return this;
        }

        @KeepForSdk
        /* renamed from: b */
        public final C2865f m18908b() {
            return new C2865f(this.f19546a, this.f19547b, this.f19548c, this.f19549d, this.f19550e, this.f19551f, this.f19552g, this.f19553h, this.f19554i);
        }
    }

    public C2865f(Account account, Set<Scope> set, Map<C2554a<?>, C2867b> map, int i, View view, String str, String str2, C3783a aVar, boolean z) {
        this.f19535b = account;
        this.f19536c = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f19538e = map == null ? Collections.EMPTY_MAP : map;
        this.f19540g = view;
        this.f19539f = i;
        this.f19541h = str;
        this.f19542i = str2;
        this.f19543j = aVar;
        this.f19544k = z;
        HashSet hashSet = new HashSet(this.f19536c);
        for (C2867b bVar : this.f19538e.values()) {
            hashSet.addAll(bVar.f19555a);
        }
        this.f19537d = Collections.unmodifiableSet(hashSet);
    }

    @KeepForSdk
    @Nullable
    @Deprecated
    /* renamed from: a */
    public final String m18933a() {
        Account account = this.f19535b;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: b */
    public final Account m18929b() {
        return this.f19535b;
    }

    @KeepForSdk
    /* renamed from: c */
    public final Account m18928c() {
        Account account = this.f19535b;
        return account != null ? account : new Account("<<default account>>", C2822b.f19461a);
    }

    @KeepForSdk
    /* renamed from: d */
    public final int m18927d() {
        return this.f19539f;
    }

    @KeepForSdk
    /* renamed from: e */
    public final Set<Scope> m18926e() {
        return this.f19536c;
    }

    @KeepForSdk
    /* renamed from: f */
    public final Set<Scope> m18925f() {
        return this.f19537d;
    }

    /* renamed from: g */
    public final Map<C2554a<?>, C2867b> m18924g() {
        return this.f19538e;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: h */
    public final String m18923h() {
        return this.f19541h;
    }

    @Nullable
    /* renamed from: i */
    public final String m18922i() {
        return this.f19542i;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: j */
    public final View m18921j() {
        return this.f19540g;
    }

    @Nullable
    /* renamed from: k */
    public final C3783a m18920k() {
        return this.f19543j;
    }

    @Nullable
    /* renamed from: l */
    public final Integer m18919l() {
        return this.f19545l;
    }

    /* renamed from: a */
    public final void m18930a(Integer num) {
        this.f19545l = num;
    }

    @KeepForSdk
    /* renamed from: a */
    public final Set<Scope> m18931a(C2554a<?> aVar) {
        C2867b bVar = this.f19538e.get(aVar);
        if (bVar == null || bVar.f19555a.isEmpty()) {
            return this.f19536c;
        }
        HashSet hashSet = new HashSet(this.f19536c);
        hashSet.addAll(bVar.f19555a);
        return hashSet;
    }

    /* renamed from: m */
    public final boolean m18918m() {
        return this.f19544k;
    }
}
