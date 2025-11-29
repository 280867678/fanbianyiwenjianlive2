package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.m;
import java.util.Iterator;

/* loaded from: classes.dex */
public interface b<T> extends m, Iterable<T> {
    Iterator<T> S();

    @Deprecated
    void close();

    T get(int i);

    int getCount();

    @KeepForSdk
    Bundle getMetadata();

    @Deprecated
    boolean isClosed();

    Iterator<T> iterator();

    @Override // com.google.android.gms.common.api.m
    void release();
}
