package io.reactivex.internal.util;

import io.reactivex.p468c.AbstractC17769c;
import java.util.List;

/* loaded from: classes.dex */
public enum ListAddBiConsumer implements AbstractC17769c<List, Object, List> {
    INSTANCE;

    public static <T> AbstractC17769c<List<T>, T, List<T>> instance() {
        return INSTANCE;
    }

    public List apply(List list, Object obj) throws Exception {
        list.add(obj);
        return list;
    }
}
