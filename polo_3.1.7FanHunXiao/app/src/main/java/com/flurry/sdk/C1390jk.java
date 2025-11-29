package com.flurry.sdk;

import android.os.SystemClock;
import com.flurry.sdk.C1391jl;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.flurry.sdk.jk */
/* loaded from: classes.dex */
public final class C1390jk extends AbstractC1394jn {

    /* renamed from: a */
    public static String f3093a = "UserPropertiesFrame";

    /* renamed from: b */
    public static String f3094b = "true";

    /* renamed from: c */
    public static final AtomicInteger f3095c = new AtomicInteger(0);

    public C1390jk(AbstractC1396jp jpVar) {
        super(jpVar);
    }

    /* renamed from: b */
    public static void m19332b(String str, String str2) {
        if (str2 == null) {
            C1150cy.m19609a(2, f3093a, "User Property is null, do not send the frame.");
        } else {
            m19336a(str, str2, C1391jl.EnumC1392a.Add);
        }
    }

    /* renamed from: c */
    public static void m19330c(String str, String str2) {
        if (str2 == null) {
            C1150cy.m19609a(2, f3093a, "User Property is null, do not send the frame.");
        } else {
            m19336a(str, str2, C1391jl.EnumC1392a.Remove);
        }
    }

    @Override // com.flurry.sdk.AbstractC1397jq
    /* renamed from: a */
    public final EnumC1395jo mo19325a() {
        return EnumC1395jo.USER_PROPERTY;
    }

    /* renamed from: a */
    public static void m19336a(String str, String str2, C1391jl.EnumC1392a aVar) {
        m19334a(str, str2 == null ? Collections.emptyList() : Collections.singletonList(str2), aVar);
    }

    /* renamed from: b */
    public static void m19331b(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            C1150cy.m19609a(2, f3093a, "User Properties list is empty, do not send the frame.");
        } else {
            m19334a(str, list, C1391jl.EnumC1392a.Add);
        }
    }

    /* renamed from: c */
    public static void m19329c(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            C1150cy.m19609a(2, f3093a, "User Properties list is empty, do not send the frame.");
        } else {
            m19334a(str, list, C1391jl.EnumC1392a.Remove);
        }
    }

    /* renamed from: a */
    public static void m19334a(String str, List<String> list, C1391jl.EnumC1392a aVar) {
        C1237fb.m19463a().m19462a(new C1390jk(new C1391jl(f3095c.incrementAndGet(), SystemClock.elapsedRealtime(), str, list, aVar)));
    }

    /* renamed from: b */
    public static void m19333b(String str) {
        m19336a(str, f3094b, C1391jl.EnumC1392a.Flag);
    }

    /* renamed from: a */
    public static void m19337a(String str, String str2) {
        m19336a(str, str2, C1391jl.EnumC1392a.Assign);
    }

    /* renamed from: a */
    public static void m19335a(String str, List<String> list) {
        m19334a(str, list, C1391jl.EnumC1392a.Set);
    }

    /* renamed from: a */
    public static void m19338a(String str) {
        m19334a(str, Collections.emptyList(), C1391jl.EnumC1392a.Clear);
    }
}
