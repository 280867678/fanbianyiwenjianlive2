package org.apache.http;

import java.nio.charset.CharacterCodingException;

/* loaded from: classes3.dex */
public class MessageConstraintException extends CharacterCodingException {

    /* renamed from: a */
    public final String f42567a;

    public MessageConstraintException(String str) {
        this.f42567a = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f42567a;
    }
}
