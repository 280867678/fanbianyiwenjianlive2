package com.google.android.gms.common.internal;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.y */
/* loaded from: classes.dex */
public final class C3262y {
    @KeepForSdk
    /* renamed from: a */
    public static boolean m21261a(@Nullable Object obj, @Nullable Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @KeepForSdk
    /* renamed from: a */
    public static int m21260a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    @KeepForSdk
    /* renamed from: a */
    public static C3263a m21262a(Object obj) {
        return new C3263a(obj);
    }

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.internal.y$a */
    /* loaded from: classes.dex */
    public static final class C3263a {

        /* renamed from: a */
        private final List<String> f21620a;

        /* renamed from: b */
        private final Object f21621b;

        private C3263a(Object obj) {
            this.f21621b = C3156aa.m21635a(obj);
            this.f21620a = new ArrayList();
        }

        @KeepForSdk
        /* renamed from: a */
        public final C3263a m21259a(String str, @Nullable Object obj) {
            List<String> list = this.f21620a;
            String str2 = (String) C3156aa.m21635a(str);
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
            sb.append(this.f21621b.getClass().getSimpleName());
            sb.append('{');
            int size = this.f21620a.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f21620a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append('}');
            return sb.toString();
        }
    }

    private C3262y() {
        throw new AssertionError("Uninstantiable");
    }
}
