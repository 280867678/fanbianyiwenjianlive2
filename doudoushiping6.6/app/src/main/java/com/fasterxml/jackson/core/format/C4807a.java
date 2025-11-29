package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.format.AbstractC4809c;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

/* renamed from: com.fasterxml.jackson.core.format.a */
/* loaded from: classes4.dex */
public class C4807a {

    /* renamed from: a */
    public static final int f14341a = 64;

    /* renamed from: b */
    protected final JsonFactory[] f14342b;

    /* renamed from: c */
    protected final MatchStrength f14343c;

    /* renamed from: d */
    protected final MatchStrength f14344d;

    /* renamed from: e */
    protected final int f14345e;

    public C4807a(JsonFactory... jsonFactoryArr) {
        this(jsonFactoryArr, MatchStrength.SOLID_MATCH, MatchStrength.WEAK_MATCH, 64);
    }

    public C4807a(Collection<JsonFactory> collection) {
        this((JsonFactory[]) collection.toArray(new JsonFactory[collection.size()]));
    }

    /* renamed from: a */
    public C4807a m54146a(MatchStrength matchStrength) {
        return matchStrength == this.f14343c ? this : new C4807a(this.f14342b, matchStrength, this.f14344d, this.f14345e);
    }

    /* renamed from: b */
    public C4807a m54141b(MatchStrength matchStrength) {
        return matchStrength == this.f14344d ? this : new C4807a(this.f14342b, this.f14343c, matchStrength, this.f14345e);
    }

    /* renamed from: a */
    public C4807a m54147a(int i) {
        return i == this.f14345e ? this : new C4807a(this.f14342b, this.f14343c, this.f14344d, i);
    }

    private C4807a(JsonFactory[] jsonFactoryArr, MatchStrength matchStrength, MatchStrength matchStrength2, int i) {
        this.f14342b = jsonFactoryArr;
        this.f14343c = matchStrength;
        this.f14344d = matchStrength2;
        this.f14345e = i;
    }

    /* renamed from: a */
    public C4808b m54144a(InputStream inputStream) throws IOException {
        return m54145a(new AbstractC4809c.C4810a(inputStream, new byte[this.f14345e]));
    }

    /* renamed from: a */
    public C4808b m54143a(byte[] bArr) throws IOException {
        return m54145a(new AbstractC4809c.C4810a(bArr));
    }

    /* renamed from: a */
    public C4808b m54142a(byte[] bArr, int i, int i2) throws IOException {
        return m54145a(new AbstractC4809c.C4810a(bArr, i, i2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        JsonFactory[] jsonFactoryArr = this.f14342b;
        int length = jsonFactoryArr.length;
        if (length > 0) {
            sb.append(jsonFactoryArr[0].getFormatName());
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(this.f14342b[i].getFormatName());
            }
        }
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    private C4808b m54145a(AbstractC4809c.C4810a aVar) throws IOException {
        JsonFactory[] jsonFactoryArr = this.f14342b;
        int length = jsonFactoryArr.length;
        JsonFactory jsonFactory = null;
        int i = 0;
        MatchStrength matchStrength = null;
        while (true) {
            if (i >= length) {
                break;
            }
            JsonFactory jsonFactory2 = jsonFactoryArr[i];
            aVar.mo54131c();
            MatchStrength hasFormat = jsonFactory2.hasFormat(aVar);
            if (hasFormat != null && hasFormat.ordinal() >= this.f14344d.ordinal() && (jsonFactory == null || matchStrength.ordinal() < hasFormat.ordinal())) {
                if (hasFormat.ordinal() >= this.f14343c.ordinal()) {
                    jsonFactory = jsonFactory2;
                    matchStrength = hasFormat;
                    break;
                }
                jsonFactory = jsonFactory2;
                matchStrength = hasFormat;
            }
            i++;
        }
        return aVar.m54133a(jsonFactory, matchStrength);
    }
}
