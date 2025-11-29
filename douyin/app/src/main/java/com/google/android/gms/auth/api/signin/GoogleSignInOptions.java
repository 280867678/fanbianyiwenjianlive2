package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.j;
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
public class GoogleSignInOptions extends AbstractSafeParcelable implements a.d.f, ReflectedParcelable {
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(getter = "getScopes", id = 2)
    private final ArrayList<Scope> p0;
    @SafeParcelable.Field(getter = "getAccount", id = 3)
    private Account q0;
    @SafeParcelable.Field(getter = "isIdTokenRequested", id = 4)
    private boolean r0;
    @SafeParcelable.Field(getter = "isServerAuthCodeRequested", id = 5)
    private final boolean s0;
    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", id = 6)
    private final boolean t0;
    @SafeParcelable.Field(getter = "getServerClientId", id = 7)
    private String u0;
    @SafeParcelable.Field(getter = "getHostedDomain", id = 8)
    private String v0;
    @SafeParcelable.Field(getter = "getExtensions", id = 9)
    private ArrayList<GoogleSignInOptionsExtensionParcelable> w0;
    private Map<Integer, GoogleSignInOptionsExtensionParcelable> x0;
    @VisibleForTesting
    public static final Scope y0 = new Scope(j.f6046a);
    @VisibleForTesting
    public static final Scope z0 = new Scope("email");
    @VisibleForTesting
    public static final Scope A0 = new Scope(j.f6048c);
    @VisibleForTesting
    public static final Scope B0 = new Scope(j.g);
    @VisibleForTesting
    public static final Scope C0 = new Scope(j.f);
    public static final GoogleSignInOptions D0 = new a().c().d().a();
    public static final GoogleSignInOptions E0 = new a().a(B0, new Scope[0]).a();
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = new e();
    private static Comparator<Scope> F0 = new d();

    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private Set<Scope> f5726a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5727b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5728c;

        /* renamed from: d  reason: collision with root package name */
        private boolean f5729d;
        private String e;
        private Account f;
        private String g;
        private Map<Integer, GoogleSignInOptionsExtensionParcelable> h;

        public a() {
            this.f5726a = new HashSet();
            this.h = new HashMap();
        }

        private final String e(String str) {
            a0.b(str);
            String str2 = this.e;
            a0.a(str2 == null || str2.equals(str), "two different server client ids provided");
            return str;
        }

        public final a a(Scope scope, Scope... scopeArr) {
            this.f5726a.add(scope);
            this.f5726a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        public final a b() {
            this.f5726a.add(GoogleSignInOptions.z0);
            return this;
        }

        public final a c() {
            this.f5726a.add(GoogleSignInOptions.A0);
            return this;
        }

        public final a d() {
            this.f5726a.add(GoogleSignInOptions.y0);
            return this;
        }

        public final a b(String str) {
            return a(str, false);
        }

        public final a c(String str) {
            this.f = new Account(a0.b(str), b.f5967a);
            return this;
        }

        public final a d(String str) {
            this.g = a0.b(str);
            return this;
        }

        public final a a(String str) {
            this.f5729d = true;
            this.e = e(str);
            return this;
        }

        public a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f5726a = new HashSet();
            this.h = new HashMap();
            a0.a(googleSignInOptions);
            this.f5726a = new HashSet(googleSignInOptions.p0);
            this.f5727b = googleSignInOptions.s0;
            this.f5728c = googleSignInOptions.t0;
            this.f5729d = googleSignInOptions.r0;
            this.e = googleSignInOptions.u0;
            this.f = googleSignInOptions.q0;
            this.g = googleSignInOptions.v0;
            this.h = GoogleSignInOptions.a(googleSignInOptions.w0);
        }

        public final a a(String str, boolean z) {
            this.f5727b = true;
            this.e = e(str);
            this.f5728c = z;
            return this;
        }

        public final a a(com.google.android.gms.auth.api.signin.a aVar) {
            if (!this.h.containsKey(Integer.valueOf(aVar.b()))) {
                if (aVar.c() != null) {
                    this.f5726a.addAll(aVar.c());
                }
                this.h.put(Integer.valueOf(aVar.b()), new GoogleSignInOptionsExtensionParcelable(aVar));
                return this;
            }
            throw new IllegalStateException("Only one extension per type may be added");
        }

        public final GoogleSignInOptions a() {
            if (this.f5726a.contains(GoogleSignInOptions.C0) && this.f5726a.contains(GoogleSignInOptions.B0)) {
                this.f5726a.remove(GoogleSignInOptions.B0);
            }
            if (this.f5729d && (this.f == null || !this.f5726a.isEmpty())) {
                c();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.f5726a), this.f, this.f5729d, this.f5727b, this.f5728c, this.e, this.g, this.h, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInOptions(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) ArrayList<Scope> arrayList, @SafeParcelable.Param(id = 3) Account account, @SafeParcelable.Param(id = 4) boolean z, @SafeParcelable.Param(id = 5) boolean z2, @SafeParcelable.Param(id = 6) boolean z3, @SafeParcelable.Param(id = 7) String str, @SafeParcelable.Param(id = 8) String str2, @SafeParcelable.Param(id = 9) ArrayList<GoogleSignInOptionsExtensionParcelable> arrayList2) {
        this(i, arrayList, account, z, z2, z3, str, str2, a(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Map<Integer, GoogleSignInOptionsExtensionParcelable> a(@Nullable List<GoogleSignInOptionsExtensionParcelable> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : list) {
            hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.X()), googleSignInOptionsExtensionParcelable);
        }
        return hashMap;
    }

    @Nullable
    public static GoogleSignInOptions e(@Nullable String str) throws JSONException {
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
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, b.f5967a) : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.optString("serverClientId", null), jSONObject.optString("hostedDomain", null), new HashMap());
    }

    private final JSONObject g0() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.p0, F0);
            ArrayList<Scope> arrayList = this.p0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Scope scope = arrayList.get(i);
                i++;
                jSONArray.put(scope.X());
            }
            jSONObject.put("scopes", jSONArray);
            if (this.q0 != null) {
                jSONObject.put("accountName", this.q0.name);
            }
            jSONObject.put("idTokenRequested", this.r0);
            jSONObject.put("forceCodeForRefreshToken", this.t0);
            jSONObject.put("serverAuthRequested", this.s0);
            if (!TextUtils.isEmpty(this.u0)) {
                jSONObject.put("serverClientId", this.u0);
            }
            if (!TextUtils.isEmpty(this.v0)) {
                jSONObject.put("hostedDomain", this.v0);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @KeepForSdk
    public Account X() {
        return this.q0;
    }

    @KeepForSdk
    public ArrayList<GoogleSignInOptionsExtensionParcelable> Y() {
        return this.w0;
    }

    public Scope[] Z() {
        ArrayList<Scope> arrayList = this.p0;
        return (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
    }

    @KeepForSdk
    public ArrayList<Scope> a0() {
        return new ArrayList<>(this.p0);
    }

    @KeepForSdk
    public String b0() {
        return this.u0;
    }

    @KeepForSdk
    public boolean c0() {
        return this.t0;
    }

    @KeepForSdk
    public boolean d0() {
        return this.r0;
    }

    @KeepForSdk
    public boolean e0() {
        return this.s0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r3.q0.equals(r4.X()) != false) goto L_0x004c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        if (r3.u0.equals(r4.b0()) != false) goto L_0x006b;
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
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r4 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r4     // Catch: ClassCastException -> 0x0085
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r3.w0     // Catch: ClassCastException -> 0x0085
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0085
            if (r1 > 0) goto L_0x0085
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r4.w0     // Catch: ClassCastException -> 0x0085
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0085
            if (r1 <= 0) goto L_0x0018
            goto L_0x0085
        L_0x0018:
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.p0     // Catch: ClassCastException -> 0x0085
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0085
            java.util.ArrayList r2 = r4.a0()     // Catch: ClassCastException -> 0x0085
            int r2 = r2.size()     // Catch: ClassCastException -> 0x0085
            if (r1 != r2) goto L_0x0085
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.p0     // Catch: ClassCastException -> 0x0085
            java.util.ArrayList r2 = r4.a0()     // Catch: ClassCastException -> 0x0085
            boolean r1 = r1.containsAll(r2)     // Catch: ClassCastException -> 0x0085
            if (r1 != 0) goto L_0x0035
            goto L_0x0085
        L_0x0035:
            android.accounts.Account r1 = r3.q0     // Catch: ClassCastException -> 0x0085
            if (r1 != 0) goto L_0x0040
            android.accounts.Account r1 = r4.X()     // Catch: ClassCastException -> 0x0085
            if (r1 != 0) goto L_0x0085
            goto L_0x004c
        L_0x0040:
            android.accounts.Account r1 = r3.q0     // Catch: ClassCastException -> 0x0085
            android.accounts.Account r2 = r4.X()     // Catch: ClassCastException -> 0x0085
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0085
            if (r1 == 0) goto L_0x0085
        L_0x004c:
            java.lang.String r1 = r3.u0     // Catch: ClassCastException -> 0x0085
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0085
            if (r1 == 0) goto L_0x005f
            java.lang.String r1 = r4.b0()     // Catch: ClassCastException -> 0x0085
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0085
            if (r1 == 0) goto L_0x0085
            goto L_0x006b
        L_0x005f:
            java.lang.String r1 = r3.u0     // Catch: ClassCastException -> 0x0085
            java.lang.String r2 = r4.b0()     // Catch: ClassCastException -> 0x0085
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0085
            if (r1 == 0) goto L_0x0085
        L_0x006b:
            boolean r1 = r3.t0     // Catch: ClassCastException -> 0x0085
            boolean r2 = r4.c0()     // Catch: ClassCastException -> 0x0085
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.r0     // Catch: ClassCastException -> 0x0085
            boolean r2 = r4.d0()     // Catch: ClassCastException -> 0x0085
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.s0     // Catch: ClassCastException -> 0x0085
            boolean r4 = r4.e0()     // Catch: ClassCastException -> 0x0085
            if (r1 != r4) goto L_0x0085
            r4 = 1
            return r4
        L_0x0085:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public final String f0() {
        return g0().toString();
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList<Scope> arrayList2 = this.p0;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Scope scope = arrayList2.get(i);
            i++;
            arrayList.add(scope.X());
        }
        Collections.sort(arrayList);
        return new com.google.android.gms.auth.api.signin.internal.a().a(arrayList).a(this.q0).a(this.u0).a(this.t0).a(this.r0).a(this.s0).a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = com.google.android.gms.common.internal.safeparcel.a.a(parcel);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 1, this.o0);
        com.google.android.gms.common.internal.safeparcel.a.j(parcel, 2, a0(), false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 3, (Parcelable) X(), i, false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 4, d0());
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 5, e0());
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 6, c0());
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 7, b0(), false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, 8, this.v0, false);
        com.google.android.gms.common.internal.safeparcel.a.j(parcel, 9, Y(), false);
        com.google.android.gms.common.internal.safeparcel.a.a(parcel, a2);
    }

    private GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map<Integer, GoogleSignInOptionsExtensionParcelable> map) {
        this.o0 = i;
        this.p0 = arrayList;
        this.q0 = account;
        this.r0 = z;
        this.s0 = z2;
        this.t0 = z3;
        this.u0 = str;
        this.v0 = str2;
        this.w0 = new ArrayList<>(map.values());
        this.x0 = map;
    }

    /* synthetic */ GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, d dVar) {
        this(3, arrayList, account, z, z2, z3, str, str2, map);
    }
}
