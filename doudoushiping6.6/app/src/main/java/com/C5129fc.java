package com;

import android.net.Uri;
import arm.gb;
import arm.xa;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: ۢۢۢۖۢۢۖۖۢۢۢۢۢۖۢۢۢۢۢۢۢۢۢۢۢۢۖۖۢۖ */
/* renamed from: com.fc */
/* loaded from: classes6.dex */
public class C5129fc<Data> implements xa<Uri, Data> {

    /* renamed from: b */
    public static final Set<String> f15145b = Collections.unmodifiableSet(new HashSet(Arrays.asList("file", "android.resource", C16398a.f51310e)));

    /* renamed from: a */
    public final gb.c<Data> f15146a;

    public C5129fc(gb.c<Data> cVar) {
        this.f15146a = cVar;
    }

    /* renamed from: a */
    public C11437rQ m52502a(Object obj, int i, int i2, C7637iC iCVar) {
        Uri uri = (Uri) obj;
        return new C11437rQ(new C8045lO(uri), this.f15146a.m55387a(uri));
    }

    /* renamed from: a */
    public boolean m52503a(Object obj) {
        return f15145b.contains(((Uri) obj).getScheme());
    }
}
