package com;

import android.net.Uri;
import arm.qa;
import arm.xa;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۢۖۖۖۢۖۖۢۢۢۖۢۢۖۢۢۢۢۖۢۖۢۢۖۢۢۢۢۖۢ */
/* renamed from: com.fE */
/* loaded from: classes6.dex */
public class C4663fE<Data> implements xa<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f13558b = Collections.unmodifiableSet(new HashSet(Arrays.asList("http", "https")));

    /* renamed from: a */
    public final xa<qa, Data> f13559a;

    public C4663fE(xa<qa, Data> xaVar) {
        this.f13559a = xaVar;
    }

    /* renamed from: a */
    public C11437rQ m55173a(Object obj, int i, int i2, C7637iC iCVar) {
        return this.f13559a.m68452a(new C8504mr(((Uri) obj).toString()), i, i2, iCVar);
    }

    /* renamed from: a */
    public boolean m55174a(Object obj) {
        return f13558b.contains(((Uri) obj).getScheme());
    }
}
