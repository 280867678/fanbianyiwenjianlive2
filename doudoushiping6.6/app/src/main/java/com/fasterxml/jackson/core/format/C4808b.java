package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.p168io.C4818e;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.fasterxml.jackson.core.format.b */
/* loaded from: classes4.dex */
public class C4808b {

    /* renamed from: a */
    protected final InputStream f14346a;

    /* renamed from: b */
    protected final byte[] f14347b;

    /* renamed from: c */
    protected final int f14348c;

    /* renamed from: d */
    protected final int f14349d;

    /* renamed from: e */
    protected final JsonFactory f14350e;

    /* renamed from: f */
    protected final MatchStrength f14351f;

    /* JADX INFO: Access modifiers changed from: protected */
    public C4808b(InputStream inputStream, byte[] bArr, int i, int i2, JsonFactory jsonFactory, MatchStrength matchStrength) {
        this.f14346a = inputStream;
        this.f14347b = bArr;
        this.f14348c = i;
        this.f14349d = i2;
        this.f14350e = jsonFactory;
        this.f14351f = matchStrength;
        if ((i | i2) < 0 || i + i2 > bArr.length) {
            throw new IllegalArgumentException(String.format("Illegal start/length (%d/%d) wrt input array of %d bytes", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(bArr.length)));
        }
    }

    /* renamed from: a */
    public boolean m54140a() {
        return this.f14350e != null;
    }

    /* renamed from: b */
    public MatchStrength m54139b() {
        MatchStrength matchStrength = this.f14351f;
        return matchStrength == null ? MatchStrength.INCONCLUSIVE : matchStrength;
    }

    /* renamed from: c */
    public JsonFactory m54138c() {
        return this.f14350e;
    }

    /* renamed from: d */
    public String m54137d() {
        return this.f14350e.getFormatName();
    }

    /* renamed from: e */
    public JsonParser m54136e() throws IOException {
        JsonFactory jsonFactory = this.f14350e;
        if (jsonFactory == null) {
            return null;
        }
        if (this.f14346a == null) {
            return jsonFactory.createParser(this.f14347b, this.f14348c, this.f14349d);
        }
        return jsonFactory.createParser(m54135f());
    }

    /* renamed from: f */
    public InputStream m54135f() {
        InputStream inputStream = this.f14346a;
        if (inputStream == null) {
            return new ByteArrayInputStream(this.f14347b, this.f14348c, this.f14349d);
        }
        return new C4818e(null, inputStream, this.f14347b, this.f14348c, this.f14349d);
    }
}
