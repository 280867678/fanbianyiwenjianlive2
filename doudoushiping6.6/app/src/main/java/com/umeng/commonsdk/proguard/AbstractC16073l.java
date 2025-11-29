package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16073l;
import java.io.Serializable;

/* renamed from: com.umeng.commonsdk.proguard.l */
/* loaded from: classes3.dex */
public interface AbstractC16073l<T extends AbstractC16073l<?, ?>, F extends AbstractC16053ax> extends Serializable {
    void clear();

    AbstractC16073l<T, F> deepCopy();

    F fieldForId(int i);

    void read(AbstractC16062g gVar) throws C16079r;

    void write(AbstractC16062g gVar) throws C16079r;
}
