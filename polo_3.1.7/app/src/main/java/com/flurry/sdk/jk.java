package com.flurry.sdk;

import android.os.SystemClock;
import com.flurry.sdk.jl;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class jk extends jn {

    /* renamed from: a  reason: collision with root package name */
    public static String f2266a = "UserPropertiesFrame";

    /* renamed from: b  reason: collision with root package name */
    public static String f2267b = "true";

    /* renamed from: c  reason: collision with root package name */
    public static final AtomicInteger f2268c = new AtomicInteger(0);

    public jk(jp jpVar) {
        super(jpVar);
    }

    public static void b(String str, String str2) {
        if (str2 == null) {
            cy.a(2, f2266a, "User Property is null, do not send the frame.");
        } else {
            a(str, str2, jl.a.Add);
        }
    }

    public static void c(String str, String str2) {
        if (str2 == null) {
            cy.a(2, f2266a, "User Property is null, do not send the frame.");
        } else {
            a(str, str2, jl.a.Remove);
        }
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.USER_PROPERTY;
    }

    public static void a(String str, String str2, jl.a aVar) {
        a(str, str2 == null ? Collections.emptyList() : Collections.singletonList(str2), aVar);
    }

    public static void b(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            cy.a(2, f2266a, "User Properties list is empty, do not send the frame.");
        } else {
            a(str, list, jl.a.Add);
        }
    }

    public static void c(String str, List<String> list) {
        if (list == null || list.isEmpty()) {
            cy.a(2, f2266a, "User Properties list is empty, do not send the frame.");
        } else {
            a(str, list, jl.a.Remove);
        }
    }

    public static void a(String str, List<String> list, jl.a aVar) {
        fb.a().a(new jk(new jl(f2268c.incrementAndGet(), SystemClock.elapsedRealtime(), str, list, aVar)));
    }

    public static void b(String str) {
        a(str, f2267b, jl.a.Flag);
    }

    public static void a(String str, String str2) {
        a(str, str2, jl.a.Assign);
    }

    public static void a(String str, List<String> list) {
        a(str, list, jl.a.Set);
    }

    public static void a(String str) {
        a(str, Collections.emptyList(), jl.a.Clear);
    }
}
