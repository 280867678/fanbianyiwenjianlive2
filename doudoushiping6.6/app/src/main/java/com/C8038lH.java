package com;

import arm.pa;
import arm.xa;
import java.io.File;

/* compiled from: ۖۢۖۖۖۢۖۢۖۢۖۖۢۢۢۢۢۖۖۖۢۢۖۖۖۖۢۢۖۢ */
/* renamed from: com.lH */
/* loaded from: classes6.dex */
public class C8038lH<Data> implements xa<File, Data> {

    /* renamed from: a */
    public final pa.d<Data> f26174a;

    public C8038lH(pa.d<Data> dVar) {
        this.f26174a = dVar;
    }

    /* renamed from: a */
    public C11437rQ m43560a(Object obj, int i, int i2, C7637iC iCVar) {
        File file = (File) obj;
        return new C11437rQ(new C8045lO(file), new C8035lE(file, this.f26174a));
    }

    /* renamed from: a */
    public boolean m43561a(Object obj) {
        File file = (File) obj;
        return true;
    }
}
