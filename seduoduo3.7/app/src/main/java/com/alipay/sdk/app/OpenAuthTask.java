package com.alipay.sdk.app;

import android.os.Bundle;
import com.alipay.sdk.util.C2613c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class OpenAuthTask {

    /* renamed from: a */
    public static final Map<String, Callback> f8767a = new ConcurrentHashMap();

    /* renamed from: b */
    public static long f8768b = -1;

    /* renamed from: c */
    public Callback f8769c;

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C25581 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f8770a = new int[BizType.values().length];

        static {
            try {
                f8770a[BizType.Deduct.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8770a[BizType.AccountAuth.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f8770a[BizType.Invoice.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum BizType {
        Invoice("20000920"),
        AccountAuth("20000067"),
        Deduct("60000157");
        

        /* renamed from: e */
        public String f8775e;

        BizType(String str) {
            this.f8775e = str;
        }
    }

    /* loaded from: classes.dex */
    public interface Callback {
        /* renamed from: a */
        void m35709a(int i, String str, Bundle bundle);
    }

    /* renamed from: com.alipay.sdk.app.OpenAuthTask$a */
    /* loaded from: classes.dex */
    private final class RunnableC2559a implements Runnable {

        /* renamed from: a */
        public final int f8776a;

        /* renamed from: b */
        public final String f8777b;

        /* renamed from: c */
        public final Bundle f8778c;

        /* renamed from: d */
        public final /* synthetic */ OpenAuthTask f8779d;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f8779d.f8769c != null) {
                this.f8779d.f8769c.m35709a(this.f8776a, this.f8777b, this.f8778c);
            }
        }
    }

    /* renamed from: a */
    public static void m35710a(String str, int i, String str2, Bundle bundle) {
        Callback remove = f8767a.remove(str);
        if (remove != null) {
            try {
                remove.m35709a(i, str2, bundle);
            } catch (Throwable th) {
                C2613c.m35466a(th);
            }
        }
    }
}
