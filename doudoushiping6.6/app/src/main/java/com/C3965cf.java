package com;

import java.util.ArrayList;
import java.util.List;

/* compiled from: ۢۢۖۢۢۖۖۢۢۢۢۢۢۖۖۢۢۢۢۖۖۖۢۖۢۖۖۖۖۢ */
/* renamed from: com.cf */
/* loaded from: classes6.dex */
public final class C3965cf {

    /* renamed from: a */
    public final List<String> f11649a = new ArrayList(20);

    /* renamed from: a */
    public C3965cf m57193a(String str) {
        int i = 0;
        while (i < this.f11649a.size()) {
            if (str.equalsIgnoreCase(this.f11649a.get(i))) {
                this.f11649a.remove(i);
                this.f11649a.remove(i);
                i -= 2;
            }
            i += 2;
        }
        return this;
    }

    /* renamed from: a */
    public C3965cf m57192a(String str, String str2) {
        this.f11649a.add(str);
        this.f11649a.add(str2.trim());
        return this;
    }

    /* renamed from: b */
    public final void m57191b(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (!str.isEmpty()) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                char charAt = str.charAt(i);
                if (charAt <= ' ' || charAt >= 127) {
                    throw new IllegalArgumentException(C8600oh.m42072a("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i), str));
                }
            }
            if (str2 != null) {
                int length2 = str2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    char charAt2 = str2.charAt(i2);
                    if ((charAt2 <= 31 && charAt2 != '\t') || charAt2 >= 127) {
                        throw new IllegalArgumentException(C8600oh.m42072a("Unexpected char %#04x at %d in %s value: %s", Integer.valueOf(charAt2), Integer.valueOf(i2), str, str2));
                    }
                }
                return;
            }
            throw new NullPointerException("value == null");
        } else {
            throw new IllegalArgumentException("name is empty");
        }
    }
}
