package com.google.android.exoplayer2.source.hls.p320v;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2195a;

/* renamed from: com.google.android.exoplayer2.source.hls.v.h */
/* loaded from: classes.dex */
public abstract class AbstractC4356h implements AbstractC2195a<AbstractC4356h> {

    /* renamed from: a */
    public final String f16442a;

    /* renamed from: b */
    public final List<String> f16443b;

    /* renamed from: c */
    public final boolean f16444c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4356h(String str, List<String> list, boolean z) {
        this.f16442a = str;
        this.f16443b = Collections.unmodifiableList(list);
        this.f16444c = z;
    }
}
