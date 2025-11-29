package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.C2793aa;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.y */
/* loaded from: classes.dex */
public final class C2975y {
    private C2975y() {
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<Scope> m18389a(Collection<String> collection) {
        C2793aa.m19049a(collection, "scopeStrings can't be null.");
        return m18386a((String[]) collection.toArray(new String[collection.size()]));
    }

    @KeepForSdk
    /* renamed from: a */
    public static Set<Scope> m18386a(String... strArr) {
        C2793aa.m19049a(strArr, "scopeStrings can't be null.");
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
    public static String[] m18387a(Scope[] scopeArr) {
        C2793aa.m19049a(scopeArr, "scopes can't be null.");
        String[] strArr = new String[scopeArr.length];
        for (int i = 0; i < scopeArr.length; i++) {
            strArr[i] = scopeArr[i].m19869a();
        }
        return strArr;
    }

    @KeepForSdk
    /* renamed from: a */
    public static String[] m18388a(Set<Scope> set) {
        C2793aa.m19049a(set, "scopes can't be null.");
        return m18387a((Scope[]) set.toArray(new Scope[set.size()]));
    }
}
