package com.android.dex;

import com.android.dex.util.Unsigned;

/* loaded from: classes.dex */
public class MethodHandle implements Comparable<MethodHandle> {

    /* renamed from: a */
    public final Dex f9122a;

    /* renamed from: b */
    public final MethodHandleType f9123b;

    /* renamed from: c */
    public final int f9124c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dex.MethodHandle$1 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C26851 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f9125a = new int[MethodHandleType.values().length];

        static {
            try {
                f9125a[MethodHandleType.METHOD_HANDLE_TYPE_STATIC_PUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9125a[MethodHandleType.METHOD_HANDLE_TYPE_STATIC_GET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9125a[MethodHandleType.METHOD_HANDLE_TYPE_INSTANCE_PUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9125a[MethodHandleType.METHOD_HANDLE_TYPE_INSTANCE_GET.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum MethodHandleType {
        METHOD_HANDLE_TYPE_STATIC_PUT(0),
        METHOD_HANDLE_TYPE_STATIC_GET(1),
        METHOD_HANDLE_TYPE_INSTANCE_PUT(2),
        METHOD_HANDLE_TYPE_INSTANCE_GET(3),
        METHOD_HANDLE_TYPE_INVOKE_STATIC(4),
        METHOD_HANDLE_TYPE_INVOKE_INSTANCE(5),
        METHOD_HANDLE_TYPE_INVOKE_DIRECT(6),
        METHOD_HANDLE_TYPE_INVOKE_CONSTRUCTOR(7),
        METHOD_HANDLE_TYPE_INVOKE_INTERFACE(8);
        

        /* renamed from: k */
        public final int f9136k;

        MethodHandleType(int i) {
            this.f9136k = i;
        }

        /* renamed from: c */
        public boolean m35157c() {
            int i = C26851.f9125a[ordinal()];
            return i == 1 || i == 2 || i == 3 || i == 4;
        }
    }

    /* renamed from: a */
    public int compareTo(MethodHandle methodHandle) {
        MethodHandleType methodHandleType = this.f9123b;
        MethodHandleType methodHandleType2 = methodHandle.f9123b;
        if (methodHandleType != methodHandleType2) {
            return methodHandleType.compareTo(methodHandleType2);
        }
        return Unsigned.m35146a(this.f9124c, methodHandle.f9124c);
    }

    public String toString() {
        MethodId methodId;
        if (this.f9122a == null) {
            return this.f9123b + " " + this.f9124c;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9123b);
        sb.append(" ");
        if (this.f9123b.m35157c()) {
            methodId = this.f9122a.m35198a().get(this.f9124c);
        } else {
            methodId = this.f9122a.m35194b().get(this.f9124c);
        }
        sb.append(methodId);
        return sb.toString();
    }
}
