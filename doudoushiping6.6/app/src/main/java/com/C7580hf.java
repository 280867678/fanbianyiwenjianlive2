package com;

import android.net.Uri;
import arm.qa;
import arm.xa;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۖۖۢۖۢۖۖۖۢۖۢۢۖۢۢۖۖۖۖۖۢۢۖۢۖۢۢۖۖۖ */
/* renamed from: com.hf */
/* loaded from: classes6.dex */
public class C7580hf implements xa<Uri, InputStream> {

    /* renamed from: b */
    public static final Set<String> f25326b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    public final xa<qa, InputStream> f25327a;

    public C7580hf(xa<qa, InputStream> xaVar) {
        this.f25327a = xaVar;
    }

    /* renamed from: a */
    public C11437rQ m44539a(Object obj, int i, int i2, C7637iC iCVar) {
        return this.f25327a.m68452a(new C8504mr(((Uri) obj).toString()), i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m44540a(Object obj) {
        return f25326b.contains(((Uri) obj).getScheme());
    }
}
