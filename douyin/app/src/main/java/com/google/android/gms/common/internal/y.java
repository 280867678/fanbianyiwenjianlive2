package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* loaded from: classes.dex */
public final class y {

    @KeepForSdk
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final List<String> f6043a;

        /* renamed from: b  reason: collision with root package name */
        private final Object f6044b;

        private a(Object obj) {
            this.f6044b = a0.a(obj);
            this.f6043a = new ArrayList();
        }

        @KeepForSdk
        public final a a(String str, @Nullable Object obj) {
            List<String> list = this.f6043a;
            String str2 = (String) a0.a(str);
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
            sb.append(this.f6044b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f6043a.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f6043a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private y() {
        throw new AssertionError("Uninstantiable");
    }

    @KeepForSdk
    public static boolean a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @KeepForSdk
    public static int a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @KeepForSdk
    public static a a(Object obj) {
        return new a(obj);
    }
}
