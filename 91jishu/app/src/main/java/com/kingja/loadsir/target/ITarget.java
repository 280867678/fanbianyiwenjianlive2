package com.kingja.loadsir.target;

import com.kingja.loadsir.callback.Callback;
import com.kingja.loadsir.core.LoadLayout;

/* loaded from: classes.dex */
public interface ITarget {
    boolean equals(Object obj);

    LoadLayout replaceView(Object obj, Callback.OnReloadListener onReloadListener);
}
