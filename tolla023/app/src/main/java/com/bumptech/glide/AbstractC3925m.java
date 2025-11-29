package com.bumptech.glide;

import com.bumptech.glide.AbstractC3925m;
import com.bumptech.glide.p296r.p298k.AbstractC4010e;
import com.bumptech.glide.p296r.p298k.C4006c;
import com.bumptech.glide.p300t.C4029j;

/* renamed from: com.bumptech.glide.m */
/* loaded from: classes.dex */
public abstract class AbstractC3925m<CHILD extends AbstractC3925m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private AbstractC4010e<? super TranscodeType> f14876a = C4006c.m13917c();

    /* renamed from: c */
    private CHILD m14240c() {
        return this;
    }

    /* renamed from: a */
    public final CHILD clone() {
        try {
            return (CHILD) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: b */
    public final AbstractC4010e<? super TranscodeType> m14241b() {
        return this.f14876a;
    }

    /* renamed from: d */
    public final CHILD m14239d(AbstractC4010e<? super TranscodeType> abstractC4010e) {
        this.f14876a = (AbstractC4010e) C4029j.m13872d(abstractC4010e);
        return m14240c();
    }
}
