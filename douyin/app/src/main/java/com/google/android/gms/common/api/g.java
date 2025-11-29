package com.google.android.gms.common.api;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.data.a;
import com.google.android.gms.common.data.b;
import java.util.Iterator;

@KeepForSdk
/* loaded from: classes.dex */
public class g<T, R extends a<T> & p> extends o<R> implements b<T> {
    @KeepForSdk
    public g() {
    }

    @Override // com.google.android.gms.common.data.b
    public Iterator<T> S() {
        return ((a) a()).S();
    }

    @Override // com.google.android.gms.common.data.b
    public void close() {
        ((a) a()).close();
    }

    @Override // com.google.android.gms.common.data.b
    public T get(int i) {
        return (T) ((a) a()).get(i);
    }

    @Override // com.google.android.gms.common.data.b
    public int getCount() {
        return ((a) a()).getCount();
    }

    @Override // com.google.android.gms.common.data.b
    public Bundle getMetadata() {
        return ((a) a()).getMetadata();
    }

    @Override // com.google.android.gms.common.data.b
    public boolean isClosed() {
        return ((a) a()).isClosed();
    }

    @Override // com.google.android.gms.common.data.b, java.lang.Iterable
    public Iterator<T> iterator() {
        return ((a) a()).iterator();
    }

    @Override // com.google.android.gms.common.data.b, com.google.android.gms.common.api.m
    public void release() {
        ((a) a()).release();
    }

    /* JADX WARN: Incorrect types in method signature: (TR;)V */
    /* JADX WARN: Multi-variable type inference failed */
    @KeepForSdk
    public g(@NonNull a aVar) {
        super(aVar);
    }
}
