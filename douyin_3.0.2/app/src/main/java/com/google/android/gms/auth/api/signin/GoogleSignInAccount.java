package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.C2822b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C2890a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.common.util.C2961k;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SafeParcelable.Class(creator = "GoogleSignInAccountCreator")
/* loaded from: classes.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C2528c();
    @VisibleForTesting

    /* renamed from: a */
    private static AbstractC2956f f18691a = C2961k.m18442e();
    @SafeParcelable.VersionField(m18765id = 1)

    /* renamed from: b */
    private final int f18692b;
    @SafeParcelable.Field(getter = "getId", m18767id = 2)

    /* renamed from: c */
    private String f18693c;
    @SafeParcelable.Field(getter = "getIdToken", m18767id = 3)

    /* renamed from: d */
    private String f18694d;
    @SafeParcelable.Field(getter = "getEmail", m18767id = 4)

    /* renamed from: e */
    private String f18695e;
    @SafeParcelable.Field(getter = "getDisplayName", m18767id = 5)

    /* renamed from: f */
    private String f18696f;
    @SafeParcelable.Field(getter = "getPhotoUrl", m18767id = 6)

    /* renamed from: g */
    private Uri f18697g;
    @SafeParcelable.Field(getter = "getServerAuthCode", m18767id = 7)

    /* renamed from: h */
    private String f18698h;
    @SafeParcelable.Field(getter = "getExpirationTimeSecs", m18767id = 8)

    /* renamed from: i */
    private long f18699i;
    @SafeParcelable.Field(getter = "getObfuscatedIdentifier", m18767id = 9)

    /* renamed from: j */
    private String f18700j;
    @SafeParcelable.Field(m18767id = 10)

    /* renamed from: k */
    private List<Scope> f18701k;
    @SafeParcelable.Field(getter = "getGivenName", m18767id = 11)

    /* renamed from: l */
    private String f18702l;
    @SafeParcelable.Field(getter = "getFamilyName", m18767id = 12)

    /* renamed from: m */
    private String f18703m;

    /* renamed from: n */
    private Set<Scope> f18704n = new HashSet();

    @Nullable
    /* renamed from: a */
    public static GoogleSignInAccount m19991a(@Nullable String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString("photoUrl", null);
        Uri parse = !TextUtils.isEmpty(optString) ? Uri.parse(optString) : null;
        long parseLong = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            hashSet.add(new Scope(jSONArray.getString(i)));
        }
        GoogleSignInAccount a = m19990a(jSONObject.optString("id"), jSONObject.optString("tokenId", null), jSONObject.optString("email", null), jSONObject.optString("displayName", null), jSONObject.optString("givenName", null), jSONObject.optString("familyName", null), parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        a.f18698h = jSONObject.optString("serverAuthCode", null);
        return a;
    }

    /* renamed from: a */
    private static GoogleSignInAccount m19990a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Uri uri, @Nullable Long l, @NonNull String str7, @NonNull Set<Scope> set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, (l == null ? Long.valueOf(f18691a.mo18446a() / 1000) : l).longValue(), C2793aa.m19048a(str7), new ArrayList((Collection) C2793aa.m19050a(set)), str5, str6);
    }

    @KeepForSdk
    /* renamed from: a */
    public static GoogleSignInAccount m19993a() {
        Account account = new Account("<<default account>>", C2822b.f19461a);
        return m19990a(null, null, account.name, null, null, null, null, 0L, account.name, new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInAccount(@SafeParcelable.Param(m18766id = 1) int i, @SafeParcelable.Param(m18766id = 2) String str, @SafeParcelable.Param(m18766id = 3) String str2, @SafeParcelable.Param(m18766id = 4) String str3, @SafeParcelable.Param(m18766id = 5) String str4, @SafeParcelable.Param(m18766id = 6) Uri uri, @SafeParcelable.Param(m18766id = 7) String str5, @SafeParcelable.Param(m18766id = 8) long j, @SafeParcelable.Param(m18766id = 9) String str6, @SafeParcelable.Param(m18766id = 10) List<Scope> list, @SafeParcelable.Param(m18766id = 11) String str7, @SafeParcelable.Param(m18766id = 12) String str8) {
        this.f18692b = i;
        this.f18693c = str;
        this.f18694d = str2;
        this.f18695e = str3;
        this.f18696f = str4;
        this.f18697g = uri;
        this.f18698h = str5;
        this.f18699i = j;
        this.f18700j = str6;
        this.f18701k = list;
        this.f18702l = str7;
        this.f18703m = str8;
    }

    @Nullable
    /* renamed from: b */
    public String m19988b() {
        return this.f18693c;
    }

    @Nullable
    /* renamed from: c */
    public String m19987c() {
        return this.f18694d;
    }

    @Nullable
    /* renamed from: d */
    public String m19986d() {
        return this.f18695e;
    }

    @Nullable
    /* renamed from: e */
    public Account m19985e() {
        String str = this.f18695e;
        if (str == null) {
            return null;
        }
        return new Account(str, C2822b.f19461a);
    }

    @Nullable
    /* renamed from: f */
    public String m19984f() {
        return this.f18696f;
    }

    @Nullable
    /* renamed from: g */
    public String m19983g() {
        return this.f18702l;
    }

    @Nullable
    /* renamed from: h */
    public String m19982h() {
        return this.f18703m;
    }

    @Nullable
    /* renamed from: i */
    public Uri m19981i() {
        return this.f18697g;
    }

    @KeepForSdk
    /* renamed from: a */
    public GoogleSignInAccount m19989a(Scope... scopeArr) {
        if (scopeArr != null) {
            Collections.addAll(this.f18704n, scopeArr);
        }
        return this;
    }

    @Nullable
    /* renamed from: j */
    public String m19980j() {
        return this.f18698h;
    }

    @KeepForSdk
    /* renamed from: k */
    public boolean m19979k() {
        return f18691a.mo18446a() / 1000 >= this.f18699i - 300;
    }

    @NonNull
    /* renamed from: l */
    public final String m19978l() {
        return this.f18700j;
    }

    @NonNull
    /* renamed from: m */
    public Set<Scope> m19977m() {
        return new HashSet(this.f18701k);
    }

    @NonNull
    @KeepForSdk
    /* renamed from: n */
    public Set<Scope> m19976n() {
        HashSet hashSet = new HashSet(this.f18701k);
        hashSet.addAll(this.f18704n);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C2890a.m18764a(parcel);
        C2890a.m18758a(parcel, 1, this.f18692b);
        C2890a.m18743a(parcel, 2, m19988b(), false);
        C2890a.m18743a(parcel, 3, m19987c(), false);
        C2890a.m18743a(parcel, 4, m19986d(), false);
        C2890a.m18743a(parcel, 5, m19984f(), false);
        C2890a.m18753a(parcel, 6, (Parcelable) m19981i(), i, false);
        C2890a.m18743a(parcel, 7, m19980j(), false);
        C2890a.m18757a(parcel, 8, this.f18699i);
        C2890a.m18743a(parcel, 9, this.f18700j, false);
        C2890a.m18707h(parcel, 10, this.f18701k, false);
        C2890a.m18743a(parcel, 11, m19983g(), false);
        C2890a.m18743a(parcel, 12, m19982h(), false);
        C2890a.m18763a(parcel, a);
    }

    public int hashCode() {
        return ((this.f18700j.hashCode() + 527) * 31) + m19976n().hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f18700j.equals(this.f18700j) && googleSignInAccount.m19976n().equals(m19976n());
    }

    /* renamed from: o */
    public final String m19975o() {
        JSONObject p = m19974p();
        p.remove("serverAuthCode");
        return p.toString();
    }

    /* renamed from: p */
    private final JSONObject m19974p() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (m19988b() != null) {
                jSONObject.put("id", m19988b());
            }
            if (m19987c() != null) {
                jSONObject.put("tokenId", m19987c());
            }
            if (m19986d() != null) {
                jSONObject.put("email", m19986d());
            }
            if (m19984f() != null) {
                jSONObject.put("displayName", m19984f());
            }
            if (m19983g() != null) {
                jSONObject.put("givenName", m19983g());
            }
            if (m19982h() != null) {
                jSONObject.put("familyName", m19982h());
            }
            if (m19981i() != null) {
                jSONObject.put("photoUrl", m19981i().toString());
            }
            if (m19980j() != null) {
                jSONObject.put("serverAuthCode", m19980j());
            }
            jSONObject.put("expirationTime", this.f18699i);
            jSONObject.put("obfuscatedIdentifier", this.f18700j);
            JSONArray jSONArray = new JSONArray();
            Scope[] scopeArr = (Scope[]) this.f18701k.toArray(new Scope[this.f18701k.size()]);
            Arrays.sort(scopeArr, C2527b.f18733a);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.m19869a());
            }
            jSONObject.put("grantedScopes", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
