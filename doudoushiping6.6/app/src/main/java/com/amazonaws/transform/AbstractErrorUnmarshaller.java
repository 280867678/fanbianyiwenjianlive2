package com.amazonaws.transform;

import com.amazonaws.AmazonServiceException;

/* loaded from: classes2.dex */
public abstract class AbstractErrorUnmarshaller<T> implements Unmarshaller<AmazonServiceException, T> {

    /* renamed from: a */
    protected final Class<? extends AmazonServiceException> f9060a;

    public AbstractErrorUnmarshaller() {
        this(AmazonServiceException.class);
    }

    public AbstractErrorUnmarshaller(Class<? extends AmazonServiceException> cls) {
        this.f9060a = cls;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public AmazonServiceException m62091a(String str) throws Exception {
        return this.f9060a.getConstructor(String.class).newInstance(str);
    }
}
