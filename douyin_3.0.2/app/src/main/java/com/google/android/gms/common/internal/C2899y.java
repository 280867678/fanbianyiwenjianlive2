package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.y */
/* loaded from: classes.dex */
public final class C2899y {
    @KeepForSdk
    /* renamed from: a */
    public static boolean m18676a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m18675a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @KeepForSdk
    /* renamed from: a */
    public static C2900a m18677a(Object obj) {
        return new C2900a(obj);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.y$a */
    /* loaded from: classes.dex */
    public static final class C2900a {

        /* renamed from: a */
        private final List<String> f19594a;

        /* renamed from: b */
        private final Object f19595b;

        private C2900a(Object obj) {
            this.f19595b = C2793aa.m19050a(obj);
            this.f19594a = new ArrayList();
        }

        @KeepForSdk
        /* renamed from: a */
        public final C2900a m18674a(String str, @Nullable Object obj) {
            List<String> list = this.f19594a;
            String str2 = (String) C2793aa.m19050a(str);
            String valueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 1 + String.valueOf(valueOf).length());
            sb.append(str2);
            sb.append("=");
            sb.append(valueOf);
            list.add(sb.toString());
            return this;
        }

        @KeepForSdk
        public final String toString() {
            StringBuilder sb = new StringBuilder(100);
            sb.append(this.f19595b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f19594a.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f19594a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private C2899y() {
        throw new AssertionError("Uninstantiable");
    }
}
