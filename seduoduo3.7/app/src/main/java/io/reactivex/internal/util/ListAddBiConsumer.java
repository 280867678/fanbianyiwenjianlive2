package io.reactivex.internal.util;

import io.reactivex.functions.BiFunction;
import java.util.List;

/* loaded from: classes2.dex */
public enum ListAddBiConsumer implements BiFunction<List, Object, List> {
    INSTANCE;

    /* renamed from: a */
    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
