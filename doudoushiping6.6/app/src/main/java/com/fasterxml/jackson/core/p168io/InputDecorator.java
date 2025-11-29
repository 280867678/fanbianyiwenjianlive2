package com.fasterxml.jackson.core.p168io;

import java.io.DataInput;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;

/* renamed from: com.fasterxml.jackson.core.io.InputDecorator */
/* loaded from: classes3.dex */
public abstract class InputDecorator implements Serializable {
    private static final long serialVersionUID = 1;

    public abstract InputStream decorate(C4816c cVar, InputStream inputStream) throws IOException;

    public abstract InputStream decorate(C4816c cVar, byte[] bArr, int i, int i2) throws IOException;

    public abstract Reader decorate(C4816c cVar, Reader reader) throws IOException;

    public DataInput decorate(C4816c cVar, DataInput dataInput) throws IOException {
        throw new UnsupportedOperationException();
    }
}
