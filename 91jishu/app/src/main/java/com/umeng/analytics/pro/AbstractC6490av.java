package com.umeng.analytics.pro;

import com.umeng.analytics.pro.AbstractC6490av;
import com.umeng.analytics.pro.AbstractC6502bc;
import java.io.Serializable;

/* renamed from: com.umeng.analytics.pro.av */
/* loaded from: classes.dex */
public interface AbstractC6490av<T extends AbstractC6490av<?, ?>, F extends AbstractC6502bc> extends Serializable {
    void clear();

    AbstractC6490av<T, F> deepCopy();

    F fieldForId(int i);

    void read(AbstractC6528bu abstractC6528bu);

    void write(AbstractC6528bu abstractC6528bu);
}
