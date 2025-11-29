package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C3156aa;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.y */
/* loaded from: classes.dex */
public final class C3338y {
    private C3338y() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<Scope> m20974a(Collection<String> collection) {
        C3156aa.m21634a(collection, "scopeStrings can't be null.");
        return m20971a((String[]) collection.toArray(new String[collection.size()]));
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<Scope> m20971a(String... strArr) {
        C3156aa.m21634a(strArr, "scopeStrings can't be null.");
        HashSet hashSet = new HashSet(strArr.length);
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                hashSet.add(new Scope(str));
            }
        }
        return hashSet;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String[] m20972a(Scope[] scopeArr) {
        C3156aa.m21634a(scopeArr, "scopes can't be null.");
        String[] strArr = new String[scopeArr.length];
        for (int i = 0; i < scopeArr.length; i++) {
            strArr[i] = scopeArr[i].m22454a();
        }
        return strArr;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String[] m20973a(Set<Scope> set) {
        C3156aa.m21634a(set, "scopes can't be null.");
        return m20972a((Scope[]) set.toArray(new Scope[set.size()]));
    }
}
