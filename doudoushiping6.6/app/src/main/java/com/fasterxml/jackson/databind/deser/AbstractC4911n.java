package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AbstractC4862b;
import com.fasterxml.jackson.databind.DeserializationConfig;

/* renamed from: com.fasterxml.jackson.databind.deser.n */
/* loaded from: classes3.dex */
public interface AbstractC4911n {

    /* renamed from: com.fasterxml.jackson.databind.deser.n$a */
    /* loaded from: classes4.dex */
    public static class C4912a implements AbstractC4911n {
        @Override // com.fasterxml.jackson.databind.deser.AbstractC4911n
        public AbstractC4908m findValueInstantiator(DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4908m mVar) {
            return mVar;
        }
    }

    AbstractC4908m findValueInstantiator(DeserializationConfig deserializationConfig, AbstractC4862b bVar, AbstractC4908m mVar);
}
