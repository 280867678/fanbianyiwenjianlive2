package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6463av;
import com.umeng.analytics.pro.AbstractC6475bc;
import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.av */
/* loaded from: classes.dex */
public interface AbstractC6463av<T extends AbstractC6463av<?, ?>, F extends AbstractC6475bc> extends Serializable {
    void clear();

    AbstractC6463av<T, F> deepCopy();

    F fieldForId(int i);

    void read(AbstractC6501bu abstractC6501bu);

    void write(AbstractC6501bu abstractC6501bu);
}
