package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.runtime.AutoValue_SendRequest;

/* loaded from: classes.dex */
public abstract class SendRequest {

    /* loaded from: classes.dex */
    public static abstract class Builder {
        /* renamed from: a */
        public abstract Builder mo31053a(Encoding encoding);

        /* renamed from: a */
        public abstract Builder mo31052a(Event<?> event);

        /* renamed from: a */
        public abstract Builder mo31051a(Transformer<?, byte[]> transformer);

        /* renamed from: a */
        public abstract Builder mo31050a(TransportContext transportContext);

        /* renamed from: a */
        public abstract Builder mo31049a(String str);

        /* renamed from: a */
        public abstract SendRequest mo31054a();
    }

    /* renamed from: a */
    public static Builder m31061a() {
        return new AutoValue_SendRequest.Builder();
    }

    /* renamed from: b */
    public abstract Encoding mo31060b();

    /* renamed from: c */
    public abstract Event<?> mo31059c();

    /* renamed from: d */
    public byte[] m31058d() {
        return mo31057e().apply(mo31059c().mo31179b());
    }

    /* renamed from: e */
    public abstract Transformer<?, byte[]> mo31057e();

    /* renamed from: f */
    public abstract TransportContext mo31056f();

    /* renamed from: g */
    public abstract String mo31055g();
}
