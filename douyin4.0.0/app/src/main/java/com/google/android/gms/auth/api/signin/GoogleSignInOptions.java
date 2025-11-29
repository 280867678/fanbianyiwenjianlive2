package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.internal.C2894a;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.C3267j;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3185b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class(creator = "GoogleSignInOptionsCreator")
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements C2917a.AbstractC2921d.AbstractC2927f, ReflectedParcelable {
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: h */
    private final int f20739h;
    @SafeParcelable.Field(getter = "getScopes", m21352id = 2)

    /* renamed from: i */
    private final ArrayList<Scope> f20740i;
    @SafeParcelable.Field(getter = "getAccount", m21352id = 3)

    /* renamed from: j */
    private Account f20741j;
    @SafeParcelable.Field(getter = "isIdTokenRequested", m21352id = 4)

    /* renamed from: k */
    private boolean f20742k;
    @SafeParcelable.Field(getter = "isServerAuthCodeRequested", m21352id = 5)

    /* renamed from: l */
    private final boolean f20743l;
    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", m21352id = 6)

    /* renamed from: m */
    private final boolean f20744m;
    @SafeParcelable.Field(getter = "getServerClientId", m21352id = 7)

    /* renamed from: n */
    private String f20745n;
    @SafeParcelable.Field(getter = "getHostedDomain", m21352id = 8)

    /* renamed from: o */
    private String f20746o;
    @SafeParcelable.Field(getter = "getExtensions", m21352id = 9)

    /* renamed from: p */
    private ArrayList<GoogleSignInOptionsExtensionParcelable> f20747p;

    /* renamed from: q */
    private Map<Integer, GoogleSignInOptionsExtensionParcelable> f20748q;
    @VisibleForTesting

    /* renamed from: a */
    public static final Scope f20731a = new Scope(C3267j.f21631a);
    @VisibleForTesting

    /* renamed from: b */
    public static final Scope f20732b = new Scope("email");
    @VisibleForTesting

    /* renamed from: c */
    public static final Scope f20733c = new Scope(C3267j.f21633c);
    @VisibleForTesting

    /* renamed from: d */
    public static final Scope f20734d = new Scope(C3267j.f21637g);
    @VisibleForTesting

    /* renamed from: e */
    public static final Scope f20735e = new Scope(C3267j.f21636f);

    /* renamed from: f */
    public static final GoogleSignInOptions f20736f = new C2888a().m22537a().m22530c().m22528d();

    /* renamed from: g */
    public static final GoogleSignInOptions f20737g = new C2888a().m22535a(f20734d, new Scope[0]).m22528d();
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = new C2893e();

    /* renamed from: r */
    private static Comparator<Scope> f20738r = new C2892d();

    @Nullable
    /* renamed from: a */
    public static GoogleSignInOptions m22556a(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        String optString = jSONObject.optString("accountName", null);
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, C3185b.f21487a) : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.optString("serverClientId", null), jSONObject.optString("hostedDomain", null), new HashMap());
    }

    /* renamed from: com.google.android.gms.auth.api.signin.GoogleSignInOptions$a */
    /* loaded from: classes.dex */
    public static final class C2888a {

        /* renamed from: a */
        private Set<Scope> f20749a;

        /* renamed from: b */
        private boolean f20750b;

        /* renamed from: c */
        private boolean f20751c;

        /* renamed from: d */
        private boolean f20752d;

        /* renamed from: e */
        private String f20753e;

        /* renamed from: f */
        private Account f20754f;

        /* renamed from: g */
        private String f20755g;

        /* renamed from: h */
        private Map<Integer, GoogleSignInOptionsExtensionParcelable> f20756h;

        public C2888a() {
            this.f20749a = new HashSet();
            this.f20756h = new HashMap();
        }

        public C2888a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f20749a = new HashSet();
            this.f20756h = new HashMap();
            C3156aa.m21635a(googleSignInOptions);
            this.f20749a = new HashSet(googleSignInOptions.f20740i);
            this.f20750b = googleSignInOptions.f20743l;
            this.f20751c = googleSignInOptions.f20744m;
            this.f20752d = googleSignInOptions.f20742k;
            this.f20753e = googleSignInOptions.f20745n;
            this.f20754f = googleSignInOptions.f20741j;
            this.f20755g = googleSignInOptions.f20746o;
            this.f20756h = GoogleSignInOptions.m22552b(googleSignInOptions.f20747p);
        }

        /* renamed from: a */
        public final C2888a m22537a() {
            this.f20749a.add(GoogleSignInOptions.f20733c);
            return this;
        }

        /* renamed from: b */
        public final C2888a m22532b() {
            this.f20749a.add(GoogleSignInOptions.f20732b);
            return this;
        }

        /* renamed from: c */
        public final C2888a m22530c() {
            this.f20749a.add(GoogleSignInOptions.f20731a);
            return this;
        }

        /* renamed from: a */
        public final C2888a m22535a(Scope scope, Scope... scopeArr) {
            this.f20749a.add(scope);
            this.f20749a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        /* renamed from: a */
        public final C2888a m22534a(String str) {
            this.f20752d = true;
            this.f20753e = m22526e(str);
            return this;
        }

        /* renamed from: b */
        public final C2888a m22531b(String str) {
            return m22533a(str, false);
        }

        /* renamed from: a */
        public final C2888a m22533a(String str, boolean z) {
            this.f20750b = true;
            this.f20753e = m22526e(str);
            this.f20751c = z;
            return this;
        }

        /* renamed from: c */
        public final C2888a m22529c(String str) {
            this.f20754f = new Account(C3156aa.m21633a(str), C3185b.f21487a);
            return this;
        }

        /* renamed from: d */
        public final C2888a m22527d(String str) {
            this.f20755g = C3156aa.m21633a(str);
            return this;
        }

        /* renamed from: a */
        public final C2888a m22536a(AbstractC2889a aVar) {
            if (!this.f20756h.containsKey(Integer.valueOf(aVar.m22525a()))) {
                if (aVar.m22523c() != null) {
                    this.f20749a.addAll(aVar.m22523c());
                }
                this.f20756h.put(Integer.valueOf(aVar.m22525a()), new GoogleSignInOptionsExtensionParcelable(aVar));
                return this;
            }
            throw new IllegalStateException("Only one extension per type may be added");
        }

        /* renamed from: d */
        public final GoogleSignInOptions m22528d() {
            if (this.f20749a.contains(GoogleSignInOptions.f20735e) && this.f20749a.contains(GoogleSignInOptions.f20734d)) {
                this.f20749a.remove(GoogleSignInOptions.f20734d);
            }
            if (this.f20752d && (this.f20754f == null || !this.f20749a.isEmpty())) {
                m22537a();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.f20749a), this.f20754f, this.f20752d, this.f20750b, this.f20751c, this.f20753e, this.f20755g, this.f20756h, null);
        }

        /* renamed from: e */
        private final String m22526e(String str) {
            C3156aa.m21633a(str);
            String str2 = this.f20753e;
            C3156aa.m21626b(str2 == null || str2.equals(str), "two different server client ids provided");
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInOptions(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) ArrayList<Scope> arrayList, @SafeParcelable.Param(m21351id = 3) Account account, @SafeParcelable.Param(m21351id = 4) boolean z, @SafeParcelable.Param(m21351id = 5) boolean z2, @SafeParcelable.Param(m21351id = 6) boolean z3, @SafeParcelable.Param(m21351id = 7) String str, @SafeParcelable.Param(m21351id = 8) String str2, @SafeParcelable.Param(m21351id = 9) ArrayList<GoogleSignInOptionsExtensionParcelable> arrayList2) {
        this(i, arrayList, account, z, z2, z3, str, str2, m22552b(arrayList2));
    }

    private GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map<Integer, GoogleSignInOptionsExtensionParcelable> map) {
        this.f20739h = i;
        this.f20740i = arrayList;
        this.f20741j = account;
        this.f20742k = z;
        this.f20743l = z2;
        this.f20744m = z3;
        this.f20745n = str;
        this.f20746o = str2;
        this.f20747p = new ArrayList<>(map.values());
        this.f20748q = map;
    }

    @KeepForSdk
    /* renamed from: a */
    public ArrayList<Scope> m22558a() {
        return new ArrayList<>(this.f20740i);
    }

    /* renamed from: b */
    public Scope[] m22554b() {
        ArrayList<Scope> arrayList = this.f20740i;
        return (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
    }

    @KeepForSdk
    /* renamed from: c */
    public Account m22551c() {
        return this.f20741j;
    }

    @KeepForSdk
    /* renamed from: d */
    public boolean m22549d() {
        return this.f20742k;
    }

    @KeepForSdk
    /* renamed from: e */
    public boolean m22547e() {
        return this.f20743l;
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m22545f() {
        return this.f20744m;
    }

    @KeepForSdk
    /* renamed from: g */
    public String m22543g() {
        return this.f20745n;
    }

    @KeepForSdk
    /* renamed from: h */
    public ArrayList<GoogleSignInOptionsExtensionParcelable> m22541h() {
        return this.f20747p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Map<Integer, GoogleSignInOptionsExtensionParcelable> m22552b(@Nullable List<GoogleSignInOptionsExtensionParcelable> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : list) {
            hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.m22522a()), googleSignInOptionsExtensionParcelable);
        }
        return hashMap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f20739h);
        C3253a.m21292h(parcel, 2, m22558a(), false);
        C3253a.m21338a(parcel, 3, (Parcelable) m22551c(), i, false);
        C3253a.m21323a(parcel, 4, m22549d());
        C3253a.m21323a(parcel, 5, m22547e());
        C3253a.m21323a(parcel, 6, m22545f());
        C3253a.m21328a(parcel, 7, m22543g(), false);
        C3253a.m21328a(parcel, 8, this.f20746o, false);
        C3253a.m21292h(parcel, 9, m22541h(), false);
        C3253a.m21348a(parcel, a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r3.f20741j.equals(r4.m22551c()) != false) goto L_0x004c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        if (r3.f20745n.equals(r4.m22543g()) != false) goto L_0x006b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r4) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: ClassCastException -> 0x0088
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r3.f20747p     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            if (r1 > 0) goto L_0x0087
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r4.f20747p     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            if (r1 <= 0) goto L_0x0018
            goto L_0x0087
        L_0x0018:
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f20740i     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            java.util.ArrayList r2 = r4.m22558a()     // Catch: ClassCastException -> 0x0088
            int r2 = r2.size()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0086
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f20740i     // Catch: ClassCastException -> 0x0088
            java.util.ArrayList r2 = r4.m22558a()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.containsAll(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0035
            goto L_0x0086
        L_0x0035:
            android.accounts.Account r1 = r3.f20741j     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0040
            android.accounts.Account r1 = r4.m22551c()     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0085
            goto L_0x004c
        L_0x0040:
            android.accounts.Account r1 = r3.f20741j     // Catch: ClassCastException -> 0x0088
            android.accounts.Account r2 = r4.m22551c()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
        L_0x004c:
            java.lang.String r1 = r3.f20745n     // Catch: ClassCastException -> 0x0088
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x005f
            java.lang.String r1 = r4.m22543g()     // Catch: ClassCastException -> 0x0088
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
            goto L_0x006b
        L_0x005f:
            java.lang.String r1 = r3.f20745n     // Catch: ClassCastException -> 0x0088
            java.lang.String r2 = r4.m22543g()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
        L_0x006b:
            boolean r1 = r3.f20744m     // Catch: ClassCastException -> 0x0088
            boolean r2 = r4.m22545f()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.f20742k     // Catch: ClassCastException -> 0x0088
            boolean r2 = r4.m22549d()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.f20743l     // Catch: ClassCastException -> 0x0088
            boolean r4 = r4.m22547e()     // Catch: ClassCastException -> 0x0088
            if (r1 != r4) goto L_0x0085
            r4 = 1
            return r4
        L_0x0085:
            return r0
        L_0x0086:
            return r0
        L_0x0087:
            return r0
        L_0x0088:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Scope> arrayList2 = this.f20740i;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Scope scope = arrayList2.get(i);
            i++;
            arrayList.add(scope.m22454a());
        }
        Collections.sort(arrayList);
        return new C2894a().m22520a(arrayList).m22520a(this.f20741j).m22520a(this.f20745n).m22519a(this.f20744m).m22519a(this.f20742k).m22519a(this.f20743l).m22521a();
    }

    /* renamed from: i */
    public final String m22539i() {
        return m22538j().toString();
    }

    /* renamed from: j */
    private final JSONObject m22538j() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f20740i, f20738r);
            ArrayList<Scope> arrayList = this.f20740i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Scope scope = arrayList.get(i);
                i++;
                jSONArray.put(scope.m22454a());
            }
            jSONObject.put("scopes", jSONArray);
            if (this.f20741j != null) {
                jSONObject.put("accountName", this.f20741j.name);
            }
            jSONObject.put("idTokenRequested", this.f20742k);
            jSONObject.put("forceCodeForRefreshToken", this.f20744m);
            jSONObject.put("serverAuthRequested", this.f20743l);
            if (!TextUtils.isEmpty(this.f20745n)) {
                jSONObject.put("serverClientId", this.f20745n);
            }
            if (!TextUtils.isEmpty(this.f20746o)) {
                jSONObject.put("hostedDomain", this.f20746o);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* synthetic */ GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, C2892d dVar) {
        this(3, arrayList, account, z, z2, z3, str, str2, map);
    }
}
