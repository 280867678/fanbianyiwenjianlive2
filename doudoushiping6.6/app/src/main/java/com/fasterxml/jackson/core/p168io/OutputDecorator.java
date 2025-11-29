package com.fasterxml.jackson.core.p168io;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.Writer;

/* renamed from: com.fasterxml.jackson.core.io.OutputDecorator */
/* loaded from: classes3.dex */
public abstract class OutputDecorator implements Serializable {
    public abstract OutputStream decorate(C4816c cVar, OutputStream outputStream) throws IOException;

    public abstract Writer decorate(C4816c cVar, Writer writer) throws IOException;
}
