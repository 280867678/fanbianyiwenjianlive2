package com.google.android.exoplayer2.source.hls.p321v;

import java.util.Collections;
import java.util.List;
import p063c.p118i.p119a.p120a.p150l2.AbstractC2177a;

/* renamed from: com.google.android.exoplayer2.source.hls.v.h */
/* loaded from: classes.dex */
public abstract class AbstractC4334h implements AbstractC2177a<AbstractC4334h> {

    /* renamed from: a */
    public final String f16429a;

    /* renamed from: b */
    public final List<String> f16430b;

    /* renamed from: c */
    public final boolean f16431c;

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4334h(String str, List<String> list, boolean z) {
        this.f16429a = str;
        this.f16430b = Collections.unmodifiableList(list);
        this.f16431c = z;
    }
}
