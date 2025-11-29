package com.kingja.loadsir.core;

import com.kingja.loadsir.callback.Callback;

/* loaded from: classes.dex */
public interface Convertor<T> {
    Class<? extends Callback> map(T t);
}
