package com.amazonaws.services.p092s3.internal;

import com.amazonaws.services.p092s3.internal.crypto.CipherFactory;
import java.io.FilterInputStream;
import java.io.InputStream;
import javax.crypto.CipherInputStream;

/* renamed from: com.amazonaws.services.s3.internal.RepeatableCipherInputStream */
/* loaded from: classes2.dex */
public class RepeatableCipherInputStream extends AbstractRepeatableCipherInputStream<CipherFactory> {
    public RepeatableCipherInputStream(InputStream inputStream, CipherFactory cipherFactory) {
        super(inputStream, m63286b(inputStream, cipherFactory), cipherFactory);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public FilterInputStream mo63287a(InputStream inputStream, CipherFactory cipherFactory) {
        return m63286b(inputStream, cipherFactory);
    }

    /* renamed from: b */
    private static FilterInputStream m63286b(InputStream inputStream, CipherFactory cipherFactory) {
        return new CipherInputStream(inputStream, cipherFactory.m63223a());
    }
}
