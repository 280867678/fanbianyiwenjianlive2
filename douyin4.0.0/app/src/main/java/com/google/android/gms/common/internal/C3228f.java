package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.view.View;
import androidx.p013b.ArraySet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2944i;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.signin.C4146a;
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
public final class C3228f {

    /* renamed from: a */
    public static final String f21560a = "com.google.android.gms.common.internal.ClientSettings.sessionId";

    /* renamed from: b */
    private final Account f21561b;

    /* renamed from: c */
    private final Set<Scope> f21562c;

    /* renamed from: d */
    private final Set<Scope> f21563d;

    /* renamed from: e */
    private final Map<C2917a<?>, C3230b> f21564e;

    /* renamed from: f */
    private final int f21565f;

    /* renamed from: g */
    private final View f21566g;

    /* renamed from: h */
    private final String f21567h;

    /* renamed from: i */
    private final String f21568i;

    /* renamed from: j */
    private final C4146a f21569j;

    /* renamed from: k */
    private final boolean f21570k;

    /* renamed from: l */
    private Integer f21571l;

    /* renamed from: com.google.android.gms.common.internal.f$b */
    /* loaded from: classes.dex */
    public static final class C3230b {

        /* renamed from: a */
        public final Set<Scope> f21581a;

        public C3230b(Set<Scope> set) {
            C3156aa.m21635a(set);
            this.f21581a = Collections.unmodifiableSet(set);
        }
    }

    @KeepForSdk
    /* renamed from: a */
    public static C3228f m21517a(Context context) {
        return new AbstractC2944i.C2945a(context).m22360b();
    }

    @KeepForSdk
    public C3228f(Account account, Set<Scope> set, Map<C2917a<?>, C3230b> map, int i, View view, String str, String str2, C4146a aVar) {
        this(account, set, map, i, view, str, str2, aVar, false);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.f$a */
    /* loaded from: classes.dex */
    public static final class C3229a {

        /* renamed from: a */
        private Account f21572a;

        /* renamed from: b */
        private ArraySet<Scope> f21573b;

        /* renamed from: c */
        private Map<C2917a<?>, C3230b> f21574c;

        /* renamed from: e */
        private View f21576e;

        /* renamed from: f */
        private String f21577f;

        /* renamed from: g */
        private String f21578g;

        /* renamed from: i */
        private boolean f21580i;

        /* renamed from: d */
        private int f21575d = 0;

        /* renamed from: h */
        private C4146a f21579h = C4146a.f23589a;

        /* renamed from: a */
        public final C3229a m21500a(Account account) {
            this.f21572a = account;
            return this;
        }

        /* renamed from: a */
        public final C3229a m21498a(Scope scope) {
            if (this.f21573b == null) {
                this.f21573b = new ArraySet<>();
            }
            this.f21573b.add(scope);
            return this;
        }

        /* renamed from: a */
        public final C3229a m21495a(Collection<Scope> collection) {
            if (this.f21573b == null) {
                this.f21573b = new ArraySet<>();
            }
            this.f21573b.addAll(collection);
            return this;
        }

        /* renamed from: a */
        public final C3229a m21494a(Map<C2917a<?>, C3230b> map) {
            this.f21574c = map;
            return this;
        }

        /* renamed from: a */
        public final C3229a m21501a(int i) {
            this.f21575d = i;
            return this;
        }

        /* renamed from: a */
        public final C3229a m21499a(View view) {
            this.f21576e = view;
            return this;
        }

        @KeepForSdk
        /* renamed from: a */
        public final C3229a m21496a(String str) {
            this.f21577f = str;
            return this;
        }

        /* renamed from: b */
        public final C3229a m21492b(String str) {
            this.f21578g = str;
            return this;
        }

        /* renamed from: a */
        public final C3229a m21497a(C4146a aVar) {
            this.f21579h = aVar;
            return this;
        }

        /* renamed from: a */
        public final C3229a m21502a() {
            this.f21580i = true;
            return this;
        }

        @KeepForSdk
        /* renamed from: b */
        public final C3228f m21493b() {
            return new C3228f(this.f21572a, this.f21573b, this.f21574c, this.f21575d, this.f21576e, this.f21577f, this.f21578g, this.f21579h, this.f21580i);
        }
    }

    public C3228f(Account account, Set<Scope> set, Map<C2917a<?>, C3230b> map, int i, View view, String str, String str2, C4146a aVar, boolean z) {
        this.f21561b = account;
        this.f21562c = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f21564e = map == null ? Collections.EMPTY_MAP : map;
        this.f21566g = view;
        this.f21565f = i;
        this.f21567h = str;
        this.f21568i = str2;
        this.f21569j = aVar;
        this.f21570k = z;
        HashSet hashSet = new HashSet(this.f21562c);
        for (C3230b bVar : this.f21564e.values()) {
            hashSet.addAll(bVar.f21581a);
        }
        this.f21563d = Collections.unmodifiableSet(hashSet);
    }

    @KeepForSdk
    @Nullable
    @Deprecated
    /* renamed from: a */
    public final String m21518a() {
        Account account = this.f21561b;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: b */
    public final Account m21514b() {
        return this.f21561b;
    }

    @KeepForSdk
    /* renamed from: c */
    public final Account m21513c() {
        Account account = this.f21561b;
        return account != null ? account : new Account("<<default account>>", C3185b.f21487a);
    }

    @KeepForSdk
    /* renamed from: d */
    public final int m21512d() {
        return this.f21565f;
    }

    @KeepForSdk
    /* renamed from: e */
    public final Set<Scope> m21511e() {
        return this.f21562c;
    }

    @KeepForSdk
    /* renamed from: f */
    public final Set<Scope> m21510f() {
        return this.f21563d;
    }

    /* renamed from: g */
    public final Map<C2917a<?>, C3230b> m21509g() {
        return this.f21564e;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: h */
    public final String m21508h() {
        return this.f21567h;
    }

    @Nullable
    /* renamed from: i */
    public final String m21507i() {
        return this.f21568i;
    }

    @KeepForSdk
    @Nullable
    /* renamed from: j */
    public final View m21506j() {
        return this.f21566g;
    }

    @Nullable
    /* renamed from: k */
    public final C4146a m21505k() {
        return this.f21569j;
    }

    @Nullable
    /* renamed from: l */
    public final Integer m21504l() {
        return this.f21571l;
    }

    /* renamed from: a */
    public final void m21515a(Integer num) {
        this.f21571l = num;
    }

    @KeepForSdk
    /* renamed from: a */
    public final Set<Scope> m21516a(C2917a<?> aVar) {
        C3230b bVar = this.f21564e.get(aVar);
        if (bVar == null || bVar.f21581a.isEmpty()) {
            return this.f21562c;
        }
        HashSet hashSet = new HashSet(this.f21562c);
        hashSet.addAll(bVar.f21581a);
        return hashSet;
    }

    /* renamed from: m */
    public final boolean m21503m() {
        return this.f21570k;
    }
}
