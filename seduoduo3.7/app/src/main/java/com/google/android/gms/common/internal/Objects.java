package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public final class Objects {

    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class ToStringHelper {

        /* renamed from: a */
        public final List<String> f20008a;

        /* renamed from: b */
        public final Object f20009b;

        public ToStringHelper(Object obj) {
            Preconditions.m24858a(obj);
            this.f20009b = obj;
            this.f20008a = new ArrayList();
        }

        @KeepForSdk
        /* renamed from: a */
        public final ToStringHelper m24861a(String str, @Nullable Object obj) {
            List<String> list = this.f20008a;
            Preconditions.m24858a(str);
            String str2 = str;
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
            sb.append(this.f20009b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f20008a.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f20008a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    public Objects() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    /* renamed from: a */
    public static boolean m24863a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m24862a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @KeepForSdk
    /* renamed from: a */
    public static ToStringHelper m24864a(Object obj) {
        return new ToStringHelper(obj);
    }
}
