package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import java.util.Set;

/* loaded from: classes.dex */
public final class TransportFactoryImpl implements TransportFactory {

    /* renamed from: a */
    public final Set<Encoding> f13488a;

    /* renamed from: b */
    public final TransportContext f13489b;

    /* renamed from: c */
    public final TransportInternal f13490c;

    public TransportFactoryImpl(Set<Encoding> set, TransportContext transportContext, TransportInternal transportInternal) {
        this.f13488a = set;
        this.f13489b = transportContext;
        this.f13490c = transportInternal;
    }

    @Override // com.google.android.datatransport.TransportFactory
    /* renamed from: a */
    public <T> Transport<T> mo31039a(String str, Class<T> cls, Encoding encoding, Transformer<T, byte[]> transformer) {
        if (this.f13488a.contains(encoding)) {
            return new TransportImpl(this.f13489b, str, encoding, transformer, this.f13490c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", encoding, this.f13488a));
    }
}
