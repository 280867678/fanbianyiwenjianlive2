package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedDestination;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class CCTDestination implements EncodedDestination {

    /* renamed from: a */
    public static final String f13306a = zzd.m31093a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");

    /* renamed from: b */
    public static final String f13307b = zzd.m31093a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");

    /* renamed from: c */
    public static final String f13308c = zzd.m31093a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");

    /* renamed from: d */
    public static final Set<Encoding> f13309d = Collections.unmodifiableSet(new HashSet(Arrays.asList(Encoding.m31182a("proto"), Encoding.m31182a("json"))));

    /* renamed from: e */
    public static final CCTDestination f13310e = new CCTDestination(f13306a, null);

    /* renamed from: f */
    public static final CCTDestination f13311f = new CCTDestination(f13307b, f13308c);
    @NonNull

    /* renamed from: g */
    public final String f13312g;
    @Nullable

    /* renamed from: h */
    public final String f13313h;

    public CCTDestination(@NonNull String str, @Nullable String str2) {
        this.f13312g = str;
        this.f13313h = str2;
    }

    @NonNull
    /* renamed from: a */
    public static CCTDestination m31177a(@NonNull byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (str.startsWith("1$")) {
            String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
            if (split.length == 2) {
                String str2 = split[0];
                if (!str2.isEmpty()) {
                    String str3 = split[1];
                    if (str3.isEmpty()) {
                        str3 = null;
                    }
                    return new CCTDestination(str2, str3);
                }
                throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
            }
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    @Nullable
    /* renamed from: b */
    public byte[] m31176b() {
        if (this.f13313h == null && this.f13312g == null) {
            return null;
        }
        Object[] objArr = new Object[4];
        objArr[0] = "1$";
        objArr[1] = this.f13312g;
        objArr[2] = "\\";
        String str = this.f13313h;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        return String.format("%s%s%s%s", objArr).getBytes(Charset.forName("UTF-8"));
    }

    @Nullable
    /* renamed from: c */
    public String m31175c() {
        return this.f13313h;
    }

    @NonNull
    /* renamed from: d */
    public String m31174d() {
        return this.f13312g;
    }

    @Override // com.google.android.datatransport.runtime.Destination
    @Nullable
    public byte[] getExtras() {
        return m31176b();
    }

    @Override // com.google.android.datatransport.runtime.Destination
    @NonNull
    public String getName() {
        return "cct";
    }

    @Override // com.google.android.datatransport.runtime.EncodedDestination
    /* renamed from: a */
    public Set<Encoding> mo31090a() {
        return f13309d;
    }
}
