package com.google.android.gms.common.util;

import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.a0;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@KeepForSdk
/* loaded from: classes.dex */
public final class y {
    private y() {
    }

    @KeepForSdk
    public static Set<Scope> a(Collection<String> collection) {
        a0.a(collection, "scopeStrings can't be null.");
        return a((String[]) collection.toArray(new String[collection.size()]));
    }

    @KeepForSdk
    public static Set<Scope> a(String... strArr) {
        a0.a(strArr, "scopeStrings can't be null.");
        HashSet hashSet = new HashSet(strArr.length);
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                hashSet.add(new Scope(str));
            }
        }
        return hashSet;
    }

    @KeepForSdk
    public static String[] a(Scope[] scopeArr) {
        a0.a(scopeArr, "scopes can't be null.");
        String[] strArr = new String[scopeArr.length];
        for (int i = 0; i < scopeArr.length; i++) {
            strArr[i] = scopeArr[i].X();
        }
        return strArr;
    }

    @KeepForSdk
    public static String[] a(Set<Scope> set) {
        a0.a(set, "scopes can't be null.");
        return a((Scope[]) set.toArray(new Scope[set.size()]));
    }
}
