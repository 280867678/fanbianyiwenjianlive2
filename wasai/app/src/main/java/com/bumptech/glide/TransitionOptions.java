package com.bumptech.glide;

import com.bumptech.glide.TransitionOptions;
import com.bumptech.glide.p237e.p239b.NoTransition;
import com.bumptech.glide.p237e.p239b.TransitionFactory;
import com.bumptech.glide.p241g.C2725j;

/* renamed from: com.bumptech.glide.k */
/* loaded from: classes.dex */
public abstract class TransitionOptions<CHILD extends TransitionOptions<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    private TransitionFactory<? super TranscodeType> f13708a = NoTransition.m11329a();

    /* renamed from: c */
    private CHILD m11118c() {
        return this;
    }

    /* renamed from: a */
    public final CHILD m11120a(TransitionFactory<? super TranscodeType> eVar) {
        this.f13708a = (TransitionFactory) C2725j.m11214a(eVar);
        return m11118c();
    }

    /* renamed from: a */
    public final CHILD clone() {
        try {
            return (CHILD) ((TransitionOptions) super.clone());
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public final TransitionFactory<? super TranscodeType> m11119b() {
        return this.f13708a;
    }
}
