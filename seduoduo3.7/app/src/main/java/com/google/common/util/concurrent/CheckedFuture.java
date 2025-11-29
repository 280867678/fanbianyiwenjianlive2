package com.google.common.util.concurrent;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import java.lang.Exception;

@Beta
@GwtCompatible
@Deprecated
/* loaded from: classes2.dex */
public interface CheckedFuture<V, X extends Exception> extends ListenableFuture<V> {
}
