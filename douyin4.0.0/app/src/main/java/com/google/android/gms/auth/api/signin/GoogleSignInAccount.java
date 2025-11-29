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
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.C3185b;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.C3253a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.common.util.C3324k;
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
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C2891c();
    @VisibleForTesting

    /* renamed from: a */
    private static AbstractC3319f f20717a = C3324k.m21027e();
    @SafeParcelable.VersionField(m21350id = 1)

    /* renamed from: b */
    private final int f20718b;
    @SafeParcelable.Field(getter = "getId", m21352id = 2)

    /* renamed from: c */
    private String f20719c;
    @SafeParcelable.Field(getter = "getIdToken", m21352id = 3)

    /* renamed from: d */
    private String f20720d;
    @SafeParcelable.Field(getter = "getEmail", m21352id = 4)

    /* renamed from: e */
    private String f20721e;
    @SafeParcelable.Field(getter = "getDisplayName", m21352id = 5)

    /* renamed from: f */
    private String f20722f;
    @SafeParcelable.Field(getter = "getPhotoUrl", m21352id = 6)

    /* renamed from: g */
    private Uri f20723g;
    @SafeParcelable.Field(getter = "getServerAuthCode", m21352id = 7)

    /* renamed from: h */
    private String f20724h;
    @SafeParcelable.Field(getter = "getExpirationTimeSecs", m21352id = 8)

    /* renamed from: i */
    private long f20725i;
    @SafeParcelable.Field(getter = "getObfuscatedIdentifier", m21352id = 9)

    /* renamed from: j */
    private String f20726j;
    @SafeParcelable.Field(m21352id = 10)

    /* renamed from: k */
    private List<Scope> f20727k;
    @SafeParcelable.Field(getter = "getGivenName", m21352id = 11)

    /* renamed from: l */
    private String f20728l;
    @SafeParcelable.Field(getter = "getFamilyName", m21352id = 12)

    /* renamed from: m */
    private String f20729m;

    /* renamed from: n */
    private Set<Scope> f20730n = new HashSet();

    @Nullable
    /* renamed from: a */
    public static GoogleSignInAccount m22576a(@Nullable String str) throws JSONException {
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
        GoogleSignInAccount a = m22575a(jSONObject.optString("id"), jSONObject.optString("tokenId", null), jSONObject.optString("email", null), jSONObject.optString("displayName", null), jSONObject.optString("givenName", null), jSONObject.optString("familyName", null), parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        a.f20724h = jSONObject.optString("serverAuthCode", null);
        return a;
    }

    /* renamed from: a */
    private static GoogleSignInAccount m22575a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Uri uri, @Nullable Long l, @NonNull String str7, @NonNull Set<Scope> set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, (l == null ? Long.valueOf(f20717a.mo21031a() / 1000) : l).longValue(), C3156aa.m21633a(str7), new ArrayList((Collection) C3156aa.m21635a(set)), str5, str6);
    }

    @KeepForSdk
    /* renamed from: a */
    public static GoogleSignInAccount m22578a() {
        Account account = new Account("<<default account>>", C3185b.f21487a);
        return m22575a(null, null, account.name, null, null, null, null, 0L, account.name, new HashSet());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInAccount(@SafeParcelable.Param(m21351id = 1) int i, @SafeParcelable.Param(m21351id = 2) String str, @SafeParcelable.Param(m21351id = 3) String str2, @SafeParcelable.Param(m21351id = 4) String str3, @SafeParcelable.Param(m21351id = 5) String str4, @SafeParcelable.Param(m21351id = 6) Uri uri, @SafeParcelable.Param(m21351id = 7) String str5, @SafeParcelable.Param(m21351id = 8) long j, @SafeParcelable.Param(m21351id = 9) String str6, @SafeParcelable.Param(m21351id = 10) List<Scope> list, @SafeParcelable.Param(m21351id = 11) String str7, @SafeParcelable.Param(m21351id = 12) String str8) {
        this.f20718b = i;
        this.f20719c = str;
        this.f20720d = str2;
        this.f20721e = str3;
        this.f20722f = str4;
        this.f20723g = uri;
        this.f20724h = str5;
        this.f20725i = j;
        this.f20726j = str6;
        this.f20727k = list;
        this.f20728l = str7;
        this.f20729m = str8;
    }

    @Nullable
    /* renamed from: b */
    public String m22573b() {
        return this.f20719c;
    }

    @Nullable
    /* renamed from: c */
    public String m22572c() {
        return this.f20720d;
    }

    @Nullable
    /* renamed from: d */
    public String m22571d() {
        return this.f20721e;
    }

    @Nullable
    /* renamed from: e */
    public Account m22570e() {
        String str = this.f20721e;
        if (str == null) {
            return null;
        }
        return new Account(str, C3185b.f21487a);
    }

    @Nullable
    /* renamed from: f */
    public String m22569f() {
        return this.f20722f;
    }

    @Nullable
    /* renamed from: g */
    public String m22568g() {
        return this.f20728l;
    }

    @Nullable
    /* renamed from: h */
    public String m22567h() {
        return this.f20729m;
    }

    @Nullable
    /* renamed from: i */
    public Uri m22566i() {
        return this.f20723g;
    }

    @KeepForSdk
    /* renamed from: a */
    public GoogleSignInAccount m22574a(Scope... scopeArr) {
        if (scopeArr != null) {
            Collections.addAll(this.f20730n, scopeArr);
        }
        return this;
    }

    @Nullable
    /* renamed from: j */
    public String m22565j() {
        return this.f20724h;
    }

    @KeepForSdk
    /* renamed from: k */
    public boolean m22564k() {
        return f20717a.mo21031a() / 1000 >= this.f20725i - 300;
    }

    @NonNull
    /* renamed from: l */
    public final String m22563l() {
        return this.f20726j;
    }

    @NonNull
    /* renamed from: m */
    public Set<Scope> m22562m() {
        return new HashSet(this.f20727k);
    }

    @NonNull
    @KeepForSdk
    /* renamed from: n */
    public Set<Scope> m22561n() {
        HashSet hashSet = new HashSet(this.f20727k);
        hashSet.addAll(this.f20730n);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = C3253a.m21349a(parcel);
        C3253a.m21343a(parcel, 1, this.f20718b);
        C3253a.m21328a(parcel, 2, m22573b(), false);
        C3253a.m21328a(parcel, 3, m22572c(), false);
        C3253a.m21328a(parcel, 4, m22571d(), false);
        C3253a.m21328a(parcel, 5, m22569f(), false);
        C3253a.m21338a(parcel, 6, (Parcelable) m22566i(), i, false);
        C3253a.m21328a(parcel, 7, m22565j(), false);
        C3253a.m21342a(parcel, 8, this.f20725i);
        C3253a.m21328a(parcel, 9, this.f20726j, false);
        C3253a.m21292h(parcel, 10, this.f20727k, false);
        C3253a.m21328a(parcel, 11, m22568g(), false);
        C3253a.m21328a(parcel, 12, m22567h(), false);
        C3253a.m21348a(parcel, a);
    }

    public int hashCode() {
        return ((this.f20726j.hashCode() + 527) * 31) + m22561n().hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f20726j.equals(this.f20726j) && googleSignInAccount.m22561n().equals(m22561n());
    }

    /* renamed from: o */
    public final String m22560o() {
        JSONObject p = m22559p();
        p.remove("serverAuthCode");
        return p.toString();
    }

    /* renamed from: p */
    private final JSONObject m22559p() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (m22573b() != null) {
                jSONObject.put("id", m22573b());
            }
            if (m22572c() != null) {
                jSONObject.put("tokenId", m22572c());
            }
            if (m22571d() != null) {
                jSONObject.put("email", m22571d());
            }
            if (m22569f() != null) {
                jSONObject.put("displayName", m22569f());
            }
            if (m22568g() != null) {
                jSONObject.put("givenName", m22568g());
            }
            if (m22567h() != null) {
                jSONObject.put("familyName", m22567h());
            }
            if (m22566i() != null) {
                jSONObject.put("photoUrl", m22566i().toString());
            }
            if (m22565j() != null) {
                jSONObject.put("serverAuthCode", m22565j());
            }
            jSONObject.put("expirationTime", this.f20725i);
            jSONObject.put("obfuscatedIdentifier", this.f20726j);
            JSONArray jSONArray = new JSONArray();
            Scope[] scopeArr = (Scope[]) this.f20727k.toArray(new Scope[this.f20727k.size()]);
            Arrays.sort(scopeArr, C2890b.f20759a);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.m22454a());
            }
            jSONObject.put("grantedScopes", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }
}
