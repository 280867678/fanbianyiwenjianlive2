package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.internal.C2531a;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.C2904j;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2822b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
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
public class GoogleSignInOptions extends AbstractSafeParcelable implements C2554a.AbstractC2558d.AbstractC2564f, ReflectedParcelable {
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: h */
    private final int f18713h;
    @SafeParcelable.Field(getter = "getScopes", m18767id = 2)

    /* renamed from: i */
    private final ArrayList<Scope> f18714i;
    @SafeParcelable.Field(getter = "getAccount", m18767id = 3)

    /* renamed from: j */
    private Account f18715j;
    @SafeParcelable.Field(getter = "isIdTokenRequested", m18767id = 4)

    /* renamed from: k */
    private boolean f18716k;
    @SafeParcelable.Field(getter = "isServerAuthCodeRequested", m18767id = 5)

    /* renamed from: l */
    private final boolean f18717l;
    @SafeParcelable.Field(getter = "isForceCodeForRefreshToken", m18767id = 6)

    /* renamed from: m */
    private final boolean f18718m;
    @SafeParcelable.Field(getter = "getServerClientId", m18767id = 7)

    /* renamed from: n */
    private String f18719n;
    @SafeParcelable.Field(getter = "getHostedDomain", m18767id = 8)

    /* renamed from: o */
    private String f18720o;
    @SafeParcelable.Field(getter = "getExtensions", m18767id = 9)

    /* renamed from: p */
    private ArrayList<GoogleSignInOptionsExtensionParcelable> f18721p;

    /* renamed from: q */
    private Map<Integer, GoogleSignInOptionsExtensionParcelable> f18722q;
    @VisibleForTesting

    /* renamed from: a */
    public static final Scope f18705a = new Scope(C2904j.f19605a);
    @VisibleForTesting

    /* renamed from: b */
    public static final Scope f18706b = new Scope("email");
    @VisibleForTesting

    /* renamed from: c */
    public static final Scope f18707c = new Scope(C2904j.f19607c);
    @VisibleForTesting

    /* renamed from: d */
    public static final Scope f18708d = new Scope(C2904j.f19611g);
    @VisibleForTesting

    /* renamed from: e */
    public static final Scope f18709e = new Scope(C2904j.f19610f);

    /* renamed from: f */
    public static final GoogleSignInOptions f18710f = new C2525a().m19952a().m19945c().m19943d();

    /* renamed from: g */
    public static final GoogleSignInOptions f18711g = new C2525a().m19950a(f18708d, new Scope[0]).m19943d();
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR = new C2530e();

    /* renamed from: r */
    private static Comparator<Scope> f18712r = new C2529d();

    @Nullable
    /* renamed from: a */
    public static GoogleSignInOptions m19971a(@Nullable String str) throws JSONException {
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
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(optString) ? new Account(optString, C2822b.f19461a) : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.optString("serverClientId", null), jSONObject.optString("hostedDomain", null), new HashMap());
    }

    /* renamed from: com.google.android.gms.auth.api.signin.GoogleSignInOptions$a */
    /* loaded from: classes.dex */
    public static final class C2525a {

        /* renamed from: a */
        private Set<Scope> f18723a;

        /* renamed from: b */
        private boolean f18724b;

        /* renamed from: c */
        private boolean f18725c;

        /* renamed from: d */
        private boolean f18726d;

        /* renamed from: e */
        private String f18727e;

        /* renamed from: f */
        private Account f18728f;

        /* renamed from: g */
        private String f18729g;

        /* renamed from: h */
        private Map<Integer, GoogleSignInOptionsExtensionParcelable> f18730h;

        public C2525a() {
            this.f18723a = new HashSet();
            this.f18730h = new HashMap();
        }

        public C2525a(@NonNull GoogleSignInOptions googleSignInOptions) {
            this.f18723a = new HashSet();
            this.f18730h = new HashMap();
            C2793aa.m19050a(googleSignInOptions);
            this.f18723a = new HashSet(googleSignInOptions.f18714i);
            this.f18724b = googleSignInOptions.f18717l;
            this.f18725c = googleSignInOptions.f18718m;
            this.f18726d = googleSignInOptions.f18716k;
            this.f18727e = googleSignInOptions.f18719n;
            this.f18728f = googleSignInOptions.f18715j;
            this.f18729g = googleSignInOptions.f18720o;
            this.f18730h = GoogleSignInOptions.m19967b(googleSignInOptions.f18721p);
        }

        /* renamed from: a */
        public final C2525a m19952a() {
            this.f18723a.add(GoogleSignInOptions.f18707c);
            return this;
        }

        /* renamed from: b */
        public final C2525a m19947b() {
            this.f18723a.add(GoogleSignInOptions.f18706b);
            return this;
        }

        /* renamed from: c */
        public final C2525a m19945c() {
            this.f18723a.add(GoogleSignInOptions.f18705a);
            return this;
        }

        /* renamed from: a */
        public final C2525a m19950a(Scope scope, Scope... scopeArr) {
            this.f18723a.add(scope);
            this.f18723a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        /* renamed from: a */
        public final C2525a m19949a(String str) {
            this.f18726d = true;
            this.f18727e = m19941e(str);
            return this;
        }

        /* renamed from: b */
        public final C2525a m19946b(String str) {
            return m19948a(str, false);
        }

        /* renamed from: a */
        public final C2525a m19948a(String str, boolean z) {
            this.f18724b = true;
            this.f18727e = m19941e(str);
            this.f18725c = z;
            return this;
        }

        /* renamed from: c */
        public final C2525a m19944c(String str) {
            this.f18728f = new Account(C2793aa.m19048a(str), C2822b.f19461a);
            return this;
        }

        /* renamed from: d */
        public final C2525a m19942d(String str) {
            this.f18729g = C2793aa.m19048a(str);
            return this;
        }

        /* renamed from: a */
        public final C2525a m19951a(AbstractC2526a aVar) {
            if (!this.f18730h.containsKey(Integer.valueOf(aVar.m19940a()))) {
                if (aVar.m19938c() != null) {
                    this.f18723a.addAll(aVar.m19938c());
                }
                this.f18730h.put(Integer.valueOf(aVar.m19940a()), new GoogleSignInOptionsExtensionParcelable(aVar));
                return this;
            }
            throw new IllegalStateException("Only one extension per type may be added");
        }

        /* renamed from: d */
        public final GoogleSignInOptions m19943d() {
            if (this.f18723a.contains(GoogleSignInOptions.f18709e) && this.f18723a.contains(GoogleSignInOptions.f18708d)) {
                this.f18723a.remove(GoogleSignInOptions.f18708d);
            }
            if (this.f18726d && (this.f18728f == null || !this.f18723a.isEmpty())) {
                m19952a();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.f18723a), this.f18728f, this.f18726d, this.f18724b, this.f18725c, this.f18727e, this.f18729g, this.f18730h, null);
        }

        /* renamed from: e */
        private final String m19941e(String str) {
            C2793aa.m19048a(str);
            String str2 = this.f18727e;
            C2793aa.m19041b(str2 == null || str2.equals(str), "two different server client ids provided");
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInOptions(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) ArrayList<Scope> arrayList, @SafeParcelable.Param(m18766id = 3) Account account, @SafeParcelable.Param(m18766id = 4) boolean z, @SafeParcelable.Param(m18766id = 5) boolean z2, @SafeParcelable.Param(m18766id = 6) boolean z3, @SafeParcelable.Param(m18766id = 7) String str, @SafeParcelable.Param(m18766id = 8) String str2, @SafeParcelable.Param(m18766id = 9) ArrayList<GoogleSignInOptionsExtensionParcelable> arrayList2) {
        this(i, arrayList, account, z, z2, z3, str, str2, m19967b(arrayList2));
    }

    private GoogleSignInOptions(int i, ArrayList<Scope> arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map<Integer, GoogleSignInOptionsExtensionParcelable> map) {
        this.f18713h = i;
        this.f18714i = arrayList;
        this.f18715j = account;
        this.f18716k = z;
        this.f18717l = z2;
        this.f18718m = z3;
        this.f18719n = str;
        this.f18720o = str2;
        this.f18721p = new ArrayList<>(map.values());
        this.f18722q = map;
    }

    @KeepForSdk
    /* renamed from: a */
    public ArrayList<Scope> m19973a() {
        return new ArrayList<>(this.f18714i);
    }

    /* renamed from: b */
    public Scope[] m19969b() {
        ArrayList<Scope> arrayList = this.f18714i;
        return (Scope[]) arrayList.toArray(new Scope[arrayList.size()]);
    }

    @KeepForSdk
    /* renamed from: c */
    public Account m19966c() {
        return this.f18715j;
    }

    @KeepForSdk
    /* renamed from: d */
    public boolean m19964d() {
        return this.f18716k;
    }

    @KeepForSdk
    /* renamed from: e */
    public boolean m19962e() {
        return this.f18717l;
    }

    @KeepForSdk
    /* renamed from: f */
    public boolean m19960f() {
        return this.f18718m;
    }

    @KeepForSdk
    /* renamed from: g */
    public String m19958g() {
        return this.f18719n;
    }

    @KeepForSdk
    /* renamed from: h */
    public ArrayList<GoogleSignInOptionsExtensionParcelable> m19956h() {
        return this.f18721p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static Map<Integer, GoogleSignInOptionsExtensionParcelable> m19967b(@Nullable List<GoogleSignInOptionsExtensionParcelable> list) {
        HashMap hashMap = new HashMap();
        if (list == null) {
            return hashMap;
        }
        for (GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable : list) {
            hashMap.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.m19937a()), googleSignInOptionsExtensionParcelable);
        }
        return hashMap;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f18713h);
        C2890a.m18707h(parcel, 2, m19973a(), false);
        C2890a.m18753a(parcel, 3, (Parcelable) m19966c(), i, false);
        C2890a.m18738a(parcel, 4, m19964d());
        C2890a.m18738a(parcel, 5, m19962e());
        C2890a.m18738a(parcel, 6, m19960f());
        C2890a.m18743a(parcel, 7, m19958g(), false);
        C2890a.m18743a(parcel, 8, this.f18720o, false);
        C2890a.m18707h(parcel, 9, m19956h(), false);
        C2890a.m18763a(parcel, a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
        if (r3.f18715j.equals(r4.m19966c()) != false) goto L_0x004c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
        if (r3.f18719n.equals(r4.m19958g()) != false) goto L_0x006b;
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
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r3.f18721p     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            if (r1 > 0) goto L_0x0087
            java.util.ArrayList<com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable> r1 = r4.f18721p     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            if (r1 <= 0) goto L_0x0018
            goto L_0x0087
        L_0x0018:
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f18714i     // Catch: ClassCastException -> 0x0088
            int r1 = r1.size()     // Catch: ClassCastException -> 0x0088
            java.util.ArrayList r2 = r4.m19973a()     // Catch: ClassCastException -> 0x0088
            int r2 = r2.size()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0086
            java.util.ArrayList<com.google.android.gms.common.api.Scope> r1 = r3.f18714i     // Catch: ClassCastException -> 0x0088
            java.util.ArrayList r2 = r4.m19973a()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.containsAll(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0035
            goto L_0x0086
        L_0x0035:
            android.accounts.Account r1 = r3.f18715j     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0040
            android.accounts.Account r1 = r4.m19966c()     // Catch: ClassCastException -> 0x0088
            if (r1 != 0) goto L_0x0085
            goto L_0x004c
        L_0x0040:
            android.accounts.Account r1 = r3.f18715j     // Catch: ClassCastException -> 0x0088
            android.accounts.Account r2 = r4.m19966c()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
        L_0x004c:
            java.lang.String r1 = r3.f18719n     // Catch: ClassCastException -> 0x0088
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x005f
            java.lang.String r1 = r4.m19958g()     // Catch: ClassCastException -> 0x0088
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
            goto L_0x006b
        L_0x005f:
            java.lang.String r1 = r3.f18719n     // Catch: ClassCastException -> 0x0088
            java.lang.String r2 = r4.m19958g()     // Catch: ClassCastException -> 0x0088
            boolean r1 = r1.equals(r2)     // Catch: ClassCastException -> 0x0088
            if (r1 == 0) goto L_0x0085
        L_0x006b:
            boolean r1 = r3.f18718m     // Catch: ClassCastException -> 0x0088
            boolean r2 = r4.m19960f()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.f18716k     // Catch: ClassCastException -> 0x0088
            boolean r2 = r4.m19964d()     // Catch: ClassCastException -> 0x0088
            if (r1 != r2) goto L_0x0085
            boolean r1 = r3.f18717l     // Catch: ClassCastException -> 0x0088
            boolean r4 = r4.m19962e()     // Catch: ClassCastException -> 0x0088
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
        ArrayList<Scope> arrayList2 = this.f18714i;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Scope scope = arrayList2.get(i);
            i++;
            arrayList.add(scope.m19869a());
        }
        Collections.sort(arrayList);
        return new C2531a().m19935a(arrayList).m19935a(this.f18715j).m19935a(this.f18719n).m19934a(this.f18718m).m19934a(this.f18716k).m19934a(this.f18717l).m19936a();
    }

    /* renamed from: i */
    public final String m19954i() {
        return m19953j().toString();
    }

    /* renamed from: j */
    private final JSONObject m19953j() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            Collections.sort(this.f18714i, f18712r);
            ArrayList<Scope> arrayList = this.f18714i;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Scope scope = arrayList.get(i);
                i++;
                jSONArray.put(scope.m19869a());
            }
            jSONObject.put("scopes", jSONArray);
            if (this.f18715j != null) {
                jSONObject.put("accountName", this.f18715j.name);
            }
            jSONObject.put("idTokenRequested", this.f18716k);
            jSONObject.put("forceCodeForRefreshToken", this.f18718m);
            jSONObject.put("serverAuthRequested", this.f18717l);
            if (!TextUtils.isEmpty(this.f18719n)) {
                jSONObject.put("serverClientId", this.f18719n);
            }
            if (!TextUtils.isEmpty(this.f18720o)) {
                jSONObject.put("hostedDomain", this.f18720o);
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* synthetic */ GoogleSignInOptions(int i, ArrayList arrayList, Account account, boolean z, boolean z2, boolean z3, String str, String str2, Map map, C2529d dVar) {
        this(3, arrayList, account, z, z2, z3, str, str2, map);
    }
}
