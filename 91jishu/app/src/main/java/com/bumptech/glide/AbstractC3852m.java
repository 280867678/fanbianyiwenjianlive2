package com.bumptech.glide;

import com.bumptech.glide.AbstractC3852m;
import com.bumptech.glide.p291r.p293k.AbstractC3937e;
import com.bumptech.glide.p291r.p293k.C3933c;
import com.bumptech.glide.p295t.C3956j;

/* renamed from: com.bumptech.glide.m */
/* loaded from: classes.dex */
public abstract class AbstractC3852m<CHILD extends AbstractC3852m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private AbstractC3937e<? super TranscodeType> f14703a = C3933c.m13006c();

    /* renamed from: c */
    private CHILD m13329c() {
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
    public final AbstractC3937e<? super TranscodeType> m13330b() {
        return this.f14703a;
    }

    /* renamed from: d */
    public final CHILD m13328d(AbstractC3937e<? super TranscodeType> abstractC3937e) {
        this.f14703a = (AbstractC3937e) C3956j.m12961d(abstractC3937e);
        return m13329c();
    }
}
