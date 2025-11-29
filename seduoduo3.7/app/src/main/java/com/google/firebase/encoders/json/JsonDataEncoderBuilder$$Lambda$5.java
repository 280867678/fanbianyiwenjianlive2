package com.google.firebase.encoders.json;

import com.google.firebase.encoders.ValueEncoder;
import com.google.firebase.encoders.ValueEncoderContext;

/* compiled from: com.google.firebase:firebase-encoders-json@@16.1.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class JsonDataEncoderBuilder$$Lambda$5 implements ValueEncoder {

    /* renamed from: a */
    public static final JsonDataEncoderBuilder$$Lambda$5 f27492a = new JsonDataEncoderBuilder$$Lambda$5();

    /* renamed from: a */
    public static ValueEncoder m15636a() {
        return f27492a;
    }

    @Override // com.google.firebase.encoders.Encoder
    /* renamed from: a */
    public void mo15633a(Object obj, ValueEncoderContext valueEncoderContext) {
        valueEncoderContext.mo15620a(((Boolean) obj).booleanValue());
    }
}
