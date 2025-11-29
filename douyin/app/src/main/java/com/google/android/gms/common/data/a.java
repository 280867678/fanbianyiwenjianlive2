package com.google.android.gms.common.data;

import android.os.Bundle;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class a<T> implements b<T> {
    protected final DataHolder o0;

    /* JADX INFO: Access modifiers changed from: protected */
    @KeepForSdk
    public a(DataHolder dataHolder) {
        this.o0 = dataHolder;
    }

    @Override // com.google.android.gms.common.data.b
    public Iterator<T> S() {
        return new l(this);
    }

    @Override // com.google.android.gms.common.data.b
    @Deprecated
    public final void close() {
        release();
    }

    @Override // com.google.android.gms.common.data.b
    public abstract T get(int i);

    @Override // com.google.android.gms.common.data.b
    public int getCount() {
        DataHolder dataHolder = this.o0;
        if (dataHolder == null) {
            return 0;
        }
        return dataHolder.getCount();
    }

    @Override // com.google.android.gms.common.data.b
    public Bundle getMetadata() {
        return this.o0.getMetadata();
    }

    @Override // com.google.android.gms.common.data.b
    @Deprecated
    public boolean isClosed() {
        DataHolder dataHolder = this.o0;
        return dataHolder == null || dataHolder.isClosed();
    }

    @Override // com.google.android.gms.common.data.b, java.lang.Iterable
    public Iterator<T> iterator() {
        return new c(this);
    }

    @Override // com.google.android.gms.common.data.b, com.google.android.gms.common.api.m
    public void release() {
        DataHolder dataHolder = this.o0;
        if (dataHolder != null) {
            dataHolder.close();
        }
    }
}
