package com.kwad.sdk.crash.a;

import android.text.TextUtils;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private Set<String> f3551a = new HashSet();

    /* renamed from: b  reason: collision with root package name */
    private Set<String> f3552b = new HashSet();

    public final synchronized void a(String[] strArr, String[] strArr2) {
        if (strArr != null) {
            try {
                if (strArr.length > 0) {
                    for (String str : strArr) {
                        if (!TextUtils.isEmpty(str)) {
                            this.f3551a.add(str);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (strArr2 != null && strArr2.length > 0) {
            for (String str2 : strArr2) {
                if (!TextUtils.isEmpty(str2)) {
                    this.f3552b.add(str2);
                }
            }
        }
    }

    public final synchronized String[] a() {
        Set<String> set;
        set = this.f3551a;
        return (String[]) set.toArray(new String[set.size()]);
    }

    public final synchronized String[] b() {
        Set<String> set;
        set = this.f3552b;
        return (String[]) set.toArray(new String[set.size()]);
    }
}
