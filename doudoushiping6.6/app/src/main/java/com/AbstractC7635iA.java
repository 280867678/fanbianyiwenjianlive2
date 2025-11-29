package com;

import arm.nf;
import arm.v6;

/* compiled from: ۢۖۢۖۢۢۢۖۢۢۢۢۢۖۢۢۢۢۢۢۢۖۖۢۢۖۢۢۖۢ */
/* renamed from: com.iA */
/* loaded from: classes6.dex */
public abstract class AbstractC7635iA<CHILD extends v6<CHILD, TranscodeType>, TranscodeType> implements Cloneable {

    /* renamed from: a */
    public nf<? super TranscodeType> f25466a = (nf<? super TranscodeType>) C7655iU.f25478b;

    public final CHILD clone() {
        try {
            return (AbstractC7635iA) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    /* renamed from: clone  reason: collision with other method in class */
    public Object m73488clone() {
        try {
            return (AbstractC7635iA) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
