package com.bumptech.glide;

import com.bumptech.glide.AbstractC3834m;
import com.bumptech.glide.p292r.p294k.AbstractC3919e;
import com.bumptech.glide.p292r.p294k.C3915c;
import com.bumptech.glide.p296t.C3938j;

/* renamed from: com.bumptech.glide.m */
/* loaded from: classes.dex */
public abstract class AbstractC3834m<CHILD extends AbstractC3834m<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private AbstractC3919e<? super TranscodeType> f14697a = C3915c.m17392c();

    /* renamed from: c */
    private CHILD m16952c() {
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
    public final AbstractC3919e<? super TranscodeType> mo13491b() {
        return this.f14697a;
    }

    /* renamed from: d */
    public final CHILD mo13493d(AbstractC3919e<? super TranscodeType> abstractC3919e) {
        this.f14697a = (AbstractC3919e) C3938j.m17439d(abstractC3919e);
        return m16952c();
    }
}
