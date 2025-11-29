package com.google.android.datatransport.runtime;

import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.runtime.SendRequest;

/* loaded from: classes.dex */
public final class AutoValue_SendRequest extends SendRequest {

    /* renamed from: a */
    public final TransportContext f13454a;

    /* renamed from: b */
    public final String f13455b;

    /* renamed from: c */
    public final Event<?> f13456c;

    /* renamed from: d */
    public final Transformer<?, byte[]> f13457d;

    /* renamed from: e */
    public final Encoding f13458e;

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* renamed from: b */
    public Encoding mo31060b() {
        return this.f13458e;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* renamed from: c */
    public Event<?> mo31059c() {
        return this.f13456c;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* renamed from: e */
    public Transformer<?, byte[]> mo31057e() {
        return this.f13457d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendRequest)) {
            return false;
        }
        SendRequest sendRequest = (SendRequest) obj;
        return this.f13454a.equals(sendRequest.mo31056f()) && this.f13455b.equals(sendRequest.mo31055g()) && this.f13456c.equals(sendRequest.mo31059c()) && this.f13457d.equals(sendRequest.mo31057e()) && this.f13458e.equals(sendRequest.mo31060b());
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* renamed from: f */
    public TransportContext mo31056f() {
        return this.f13454a;
    }

    @Override // com.google.android.datatransport.runtime.SendRequest
    /* renamed from: g */
    public String mo31055g() {
        return this.f13455b;
    }

    public int hashCode() {
        return ((((((((this.f13454a.hashCode() ^ 1000003) * 1000003) ^ this.f13455b.hashCode()) * 1000003) ^ this.f13456c.hashCode()) * 1000003) ^ this.f13457d.hashCode()) * 1000003) ^ this.f13458e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f13454a + ", transportName=" + this.f13455b + ", event=" + this.f13456c + ", transformer=" + this.f13457d + ", encoding=" + this.f13458e + "}";
    }

    /* loaded from: classes.dex */
    static final class Builder extends SendRequest.Builder {

        /* renamed from: a */
        public TransportContext f13459a;

        /* renamed from: b */
        public String f13460b;

        /* renamed from: c */
        public Event<?> f13461c;

        /* renamed from: d */
        public Transformer<?, byte[]> f13462d;

        /* renamed from: e */
        public Encoding f13463e;

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest.Builder mo31050a(TransportContext transportContext) {
            if (transportContext != null) {
                this.f13459a = transportContext;
                return this;
            }
            throw new NullPointerException("Null transportContext");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest.Builder mo31049a(String str) {
            if (str != null) {
                this.f13460b = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest.Builder mo31052a(Event<?> event) {
            if (event != null) {
                this.f13461c = event;
                return this;
            }
            throw new NullPointerException("Null event");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest.Builder mo31051a(Transformer<?, byte[]> transformer) {
            if (transformer != null) {
                this.f13462d = transformer;
                return this;
            }
            throw new NullPointerException("Null transformer");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest.Builder mo31053a(Encoding encoding) {
            if (encoding != null) {
                this.f13463e = encoding;
                return this;
            }
            throw new NullPointerException("Null encoding");
        }

        @Override // com.google.android.datatransport.runtime.SendRequest.Builder
        /* renamed from: a */
        public SendRequest mo31054a() {
            String str = "";
            if (this.f13459a == null) {
                str = str + " transportContext";
            }
            if (this.f13460b == null) {
                str = str + " transportName";
            }
            if (this.f13461c == null) {
                str = str + " event";
            }
            if (this.f13462d == null) {
                str = str + " transformer";
            }
            if (this.f13463e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new AutoValue_SendRequest(this.f13459a, this.f13460b, this.f13461c, this.f13462d, this.f13463e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }
    }

    public AutoValue_SendRequest(TransportContext transportContext, String str, Event<?> event, Transformer<?, byte[]> transformer, Encoding encoding) {
        this.f13454a = transportContext;
        this.f13455b = str;
        this.f13456c = event;
        this.f13457d = transformer;
        this.f13458e = encoding;
    }
}
