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
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.internal.b;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.internal.safeparcel.a;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.common.util.g;
import com.google.android.gms.common.util.k;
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
    private Set<Scope> A0 = new HashSet();
    @SafeParcelable.VersionField(id = 1)
    private final int o0;
    @SafeParcelable.Field(getter = "getId", id = 2)
    private String p0;
    @SafeParcelable.Field(getter = "getIdToken", id = 3)
    private String q0;
    @SafeParcelable.Field(getter = "getEmail", id = 4)
    private String r0;
    @SafeParcelable.Field(getter = "getDisplayName", id = 5)
    private String s0;
    @SafeParcelable.Field(getter = "getPhotoUrl", id = 6)
    private Uri t0;
    @SafeParcelable.Field(getter = "getServerAuthCode", id = 7)
    private String u0;
    @SafeParcelable.Field(getter = "getExpirationTimeSecs", id = 8)
    private long v0;
    @SafeParcelable.Field(getter = "getObfuscatedIdentifier", id = 9)
    private String w0;
    @SafeParcelable.Field(id = 10)
    private List<Scope> x0;
    @SafeParcelable.Field(getter = "getGivenName", id = 11)
    private String y0;
    @SafeParcelable.Field(getter = "getFamilyName", id = 12)
    private String z0;
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new c();
    @VisibleForTesting
    private static g B0 = k.e();

    /* JADX INFO: Access modifiers changed from: package-private */
    @SafeParcelable.Constructor
    public GoogleSignInAccount(@SafeParcelable.Param(id = 1) int i, @SafeParcelable.Param(id = 2) String str, @SafeParcelable.Param(id = 3) String str2, @SafeParcelable.Param(id = 4) String str3, @SafeParcelable.Param(id = 5) String str4, @SafeParcelable.Param(id = 6) Uri uri, @SafeParcelable.Param(id = 7) String str5, @SafeParcelable.Param(id = 8) long j, @SafeParcelable.Param(id = 9) String str6, @SafeParcelable.Param(id = 10) List<Scope> list, @SafeParcelable.Param(id = 11) String str7, @SafeParcelable.Param(id = 12) String str8) {
        this.o0 = i;
        this.p0 = str;
        this.q0 = str2;
        this.r0 = str3;
        this.s0 = str4;
        this.t0 = uri;
        this.u0 = str5;
        this.v0 = j;
        this.w0 = str6;
        this.x0 = list;
        this.y0 = str7;
        this.z0 = str8;
    }

    private static GoogleSignInAccount a(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable Uri uri, @Nullable Long l, @NonNull String str7, @NonNull Set<Scope> set) {
        return new GoogleSignInAccount(3, str, str2, str3, str4, uri, null, (l == null ? Long.valueOf(B0.b() / 1000) : l).longValue(), a0.b(str7), new ArrayList((Collection) a0.a(set)), str5, str6);
    }

    @Nullable
    public static GoogleSignInAccount e(@Nullable String str) throws JSONException {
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
        GoogleSignInAccount a2 = a(jSONObject.optString("id"), jSONObject.optString("tokenId", null), jSONObject.optString("email", null), jSONObject.optString("displayName", null), jSONObject.optString("givenName", null), jSONObject.optString("familyName", null), parse, Long.valueOf(parseLong), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        a2.u0 = jSONObject.optString("serverAuthCode", null);
        return a2;
    }

    @KeepForSdk
    public static GoogleSignInAccount l0() {
        Account account = new Account("<<default account>>", b.f5967a);
        return a(null, null, account.name, null, null, null, null, 0L, account.name, new HashSet());
    }

    private final JSONObject m0() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (d0() != null) {
                jSONObject.put("id", d0());
            }
            if (e0() != null) {
                jSONObject.put("tokenId", e0());
            }
            if (Z() != null) {
                jSONObject.put("email", Z());
            }
            if (Y() != null) {
                jSONObject.put("displayName", Y());
            }
            if (b0() != null) {
                jSONObject.put("givenName", b0());
            }
            if (a0() != null) {
                jSONObject.put("familyName", a0());
            }
            if (f0() != null) {
                jSONObject.put("photoUrl", f0().toString());
            }
            if (h0() != null) {
                jSONObject.put("serverAuthCode", h0());
            }
            jSONObject.put("expirationTime", this.v0);
            jSONObject.put("obfuscatedIdentifier", this.w0);
            JSONArray jSONArray = new JSONArray();
            Scope[] scopeArr = (Scope[]) this.x0.toArray(new Scope[this.x0.size()]);
            Arrays.sort(scopeArr, b.o0);
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.X());
            }
            jSONObject.put("grantedScopes", jSONArray);
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Nullable
    public Account X() {
        String str = this.r0;
        if (str == null) {
            return null;
        }
        return new Account(str, b.f5967a);
    }

    @Nullable
    public String Y() {
        return this.s0;
    }

    @Nullable
    public String Z() {
        return this.r0;
    }

    @Nullable
    public String a0() {
        return this.z0;
    }

    @Nullable
    public String b0() {
        return this.y0;
    }

    @NonNull
    public Set<Scope> c0() {
        return new HashSet(this.x0);
    }

    @Nullable
    public String d0() {
        return this.p0;
    }

    @Nullable
    public String e0() {
        return this.q0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.w0.equals(this.w0) && googleSignInAccount.g0().equals(g0());
    }

    @Nullable
    public Uri f0() {
        return this.t0;
    }

    @NonNull
    @KeepForSdk
    public Set<Scope> g0() {
        HashSet hashSet = new HashSet(this.x0);
        hashSet.addAll(this.A0);
        return hashSet;
    }

    @Nullable
    public String h0() {
        return this.u0;
    }

    public int hashCode() {
        return ((this.w0.hashCode() + 527) * 31) + g0().hashCode();
    }

    @KeepForSdk
    public boolean i0() {
        return B0.b() / 1000 >= this.v0 - 300;
    }

    @NonNull
    public final String j0() {
        return this.w0;
    }

    public final String k0() {
        JSONObject m0 = m0();
        m0.remove("serverAuthCode");
        return m0.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a2 = a.a(parcel);
        a.a(parcel, 1, this.o0);
        a.a(parcel, 2, d0(), false);
        a.a(parcel, 3, e0(), false);
        a.a(parcel, 4, Z(), false);
        a.a(parcel, 5, Y(), false);
        a.a(parcel, 6, (Parcelable) f0(), i, false);
        a.a(parcel, 7, h0(), false);
        a.a(parcel, 8, this.v0);
        a.a(parcel, 9, this.w0, false);
        a.j(parcel, 10, this.x0, false);
        a.a(parcel, 11, b0(), false);
        a.a(parcel, 12, a0(), false);
        a.a(parcel, a2);
    }

    @KeepForSdk
    public GoogleSignInAccount a(Scope... scopeArr) {
        if (scopeArr != null) {
            Collections.addAll(this.A0, scopeArr);
        }
        return this;
    }
}
