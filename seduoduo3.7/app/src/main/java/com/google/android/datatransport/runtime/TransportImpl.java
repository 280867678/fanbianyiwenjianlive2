package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportScheduleCallback;

/* loaded from: classes.dex */
public final class TransportImpl<T> implements Transport<T> {

    /* renamed from: a */
    public final TransportContext f13491a;

    /* renamed from: b */
    public final String f13492b;

    /* renamed from: c */
    public final Encoding f13493c;

    /* renamed from: d */
    public final Transformer<T, byte[]> f13494d;

    /* renamed from: e */
    public final TransportInternal f13495e;

    public TransportImpl(TransportContext transportContext, String str, Encoding encoding, Transformer<T, byte[]> transformer, TransportInternal transportInternal) {
        this.f13491a = transportContext;
        this.f13492b = str;
        this.f13493c = encoding;
        this.f13494d = transformer;
        this.f13495e = transportInternal;
    }

    /* renamed from: a */
    public static /* synthetic */ void m31037a(Exception exc) {
    }

    @Override // com.google.android.datatransport.Transport
    /* renamed from: a */
    public void mo31038a(Event<T> event, TransportScheduleCallback transportScheduleCallback) {
        this.f13495e.mo31032a(SendRequest.m31061a().mo31050a(this.f13491a).mo31052a((Event<?>) event).mo31049a(this.f13492b).mo31051a((Transformer<?, byte[]>) this.f13494d).mo31053a(this.f13493c).mo31054a(), transportScheduleCallback);
    }
}
