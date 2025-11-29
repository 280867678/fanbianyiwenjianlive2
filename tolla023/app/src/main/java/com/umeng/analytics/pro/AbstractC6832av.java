package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6832av;
import com.umeng.analytics.pro.AbstractC6844bc;
import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.av */
/* loaded from: classes2.dex */
public interface AbstractC6832av<T extends AbstractC6832av<?, ?>, F extends AbstractC6844bc> extends Serializable {
    void clear();

    AbstractC6832av<T, F> deepCopy();

    F fieldForId(int i);

    void read(AbstractC6870bu abstractC6870bu);

    void write(AbstractC6870bu abstractC6870bu);
}
