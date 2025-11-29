package io.reactivex.internal.util;

import io.reactivex.p468c.AbstractC17774h;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public enum ArrayListSupplier implements AbstractC17774h<Object, List<Object>>, Callable<List<Object>> {
    INSTANCE;

    public static <T> Callable<List<T>> asCallable() {
        return INSTANCE;
    }

    public static <T, O> AbstractC17774h<O, List<T>> asFunction() {
        return INSTANCE;
    }

    @Override // java.util.concurrent.Callable
    public List<Object> call() throws Exception {
        return new ArrayList();
    }

    @Override // io.reactivex.p468c.AbstractC17774h
    public List<Object> apply(Object obj) throws Exception {
        return new ArrayList();
    }
}
