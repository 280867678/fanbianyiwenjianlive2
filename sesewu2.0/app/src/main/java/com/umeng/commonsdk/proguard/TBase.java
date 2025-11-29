package com.umeng.commonsdk.proguard;

import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import java.io.Serializable;

/* renamed from: com.umeng.commonsdk.proguard.i */
/* loaded from: classes.dex */
public interface TBase<T extends TBase<?, ?>, F extends TFieldIdEnum> extends Serializable {
    void clear();

    TBase<T, F> deepCopy();

    F fieldForId(int i);

    void read(TProtocol ahVar);

    void write(TProtocol ahVar);
}
