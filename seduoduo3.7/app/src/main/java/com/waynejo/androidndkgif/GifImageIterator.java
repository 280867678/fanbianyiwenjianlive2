package com.waynejo.androidndkgif;

import java.util.Iterator;

/* loaded from: classes2.dex */
public abstract class GifImageIterator implements Iterator<GifImage> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public abstract GifImage next();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
