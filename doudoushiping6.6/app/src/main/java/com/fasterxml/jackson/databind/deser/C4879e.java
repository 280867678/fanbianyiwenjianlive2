package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.format.AbstractC4809c;
import com.fasterxml.jackson.core.format.MatchStrength;
import com.fasterxml.jackson.core.p168io.C4818e;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;

/* renamed from: com.fasterxml.jackson.databind.deser.e */
/* loaded from: classes4.dex */
public class C4879e {

    /* renamed from: a */
    public static final int f14557a = 64;

    /* renamed from: b */
    protected final ObjectReader[] f14558b;

    /* renamed from: c */
    protected final MatchStrength f14559c;

    /* renamed from: d */
    protected final MatchStrength f14560d;

    /* renamed from: e */
    protected final int f14561e;

    public C4879e(ObjectReader... objectReaderArr) {
        this(objectReaderArr, MatchStrength.SOLID_MATCH, MatchStrength.WEAK_MATCH, 64);
    }

    public C4879e(Collection<ObjectReader> collection) {
        this((ObjectReader[]) collection.toArray(new ObjectReader[collection.size()]));
    }

    private C4879e(ObjectReader[] objectReaderArr, MatchStrength matchStrength, MatchStrength matchStrength2, int i) {
        this.f14558b = objectReaderArr;
        this.f14559c = matchStrength;
        this.f14560d = matchStrength2;
        this.f14561e = i;
    }

    /* renamed from: a */
    public C4879e m53737a(MatchStrength matchStrength) {
        return matchStrength == this.f14559c ? this : new C4879e(this.f14558b, matchStrength, this.f14560d, this.f14561e);
    }

    /* renamed from: b */
    public C4879e m53729b(MatchStrength matchStrength) {
        return matchStrength == this.f14560d ? this : new C4879e(this.f14558b, this.f14559c, matchStrength, this.f14561e);
    }

    /* renamed from: a */
    public C4879e m53730a(ObjectReader[] objectReaderArr) {
        return new C4879e(objectReaderArr, this.f14559c, this.f14560d, this.f14561e);
    }

    /* renamed from: a */
    public C4879e m53738a(int i) {
        return i == this.f14561e ? this : new C4879e(this.f14558b, this.f14559c, this.f14560d, i);
    }

    /* renamed from: a */
    public C4879e m53736a(DeserializationConfig deserializationConfig) {
        int length = this.f14558b.length;
        ObjectReader[] objectReaderArr = new ObjectReader[length];
        for (int i = 0; i < length; i++) {
            objectReaderArr[i] = this.f14558b[i].with(deserializationConfig);
        }
        return new C4879e(objectReaderArr, this.f14559c, this.f14560d, this.f14561e);
    }

    /* renamed from: a */
    public C4879e m53735a(JavaType javaType) {
        int length = this.f14558b.length;
        ObjectReader[] objectReaderArr = new ObjectReader[length];
        for (int i = 0; i < length; i++) {
            objectReaderArr[i] = this.f14558b[i].forType(javaType);
        }
        return new C4879e(objectReaderArr, this.f14559c, this.f14560d, this.f14561e);
    }

    /* renamed from: a */
    public C4881b m53733a(InputStream inputStream) throws IOException {
        return m53734a(new C4880a(inputStream, new byte[this.f14561e]));
    }

    /* renamed from: a */
    public C4881b m53732a(byte[] bArr) throws IOException {
        return m53734a(new C4880a(bArr));
    }

    /* renamed from: a */
    public C4881b m53731a(byte[] bArr, int i, int i2) throws IOException {
        return m53734a(new C4880a(bArr, i, i2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        ObjectReader[] objectReaderArr = this.f14558b;
        int length = objectReaderArr.length;
        if (length > 0) {
            sb.append(objectReaderArr[0].getFactory().getFormatName());
            for (int i = 1; i < length; i++) {
                sb.append(", ");
                sb.append(this.f14558b[i].getFactory().getFormatName());
            }
        }
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    private C4881b m53734a(C4880a aVar) throws IOException {
        ObjectReader[] objectReaderArr = this.f14558b;
        int length = objectReaderArr.length;
        ObjectReader objectReader = null;
        int i = 0;
        MatchStrength matchStrength = null;
        while (true) {
            if (i >= length) {
                break;
            }
            ObjectReader objectReader2 = objectReaderArr[i];
            aVar.mo54131c();
            MatchStrength hasFormat = objectReader2.getFactory().hasFormat(aVar);
            if (hasFormat != null && hasFormat.ordinal() >= this.f14560d.ordinal() && (objectReader == null || matchStrength.ordinal() < hasFormat.ordinal())) {
                if (hasFormat.ordinal() >= this.f14559c.ordinal()) {
                    objectReader = objectReader2;
                    matchStrength = hasFormat;
                    break;
                }
                objectReader = objectReader2;
                matchStrength = hasFormat;
            }
            i++;
        }
        return aVar.m53728a(objectReader, matchStrength);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.fasterxml.jackson.databind.deser.e$a */
    /* loaded from: classes4.dex */
    public class C4880a extends AbstractC4809c.C4810a {
        public C4880a(InputStream inputStream, byte[] bArr) {
            super(inputStream, bArr);
        }

        public C4880a(byte[] bArr) {
            super(bArr);
        }

        public C4880a(byte[] bArr, int i, int i2) {
            super(bArr, i, i2);
        }

        /* renamed from: a */
        public C4881b m53728a(ObjectReader objectReader, MatchStrength matchStrength) {
            return new C4881b(this.f14352a, this.f14353b, this.f14354c, this.f14355d - this.f14354c, objectReader, matchStrength);
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.e$b */
    /* loaded from: classes4.dex */
    public static class C4881b {

        /* renamed from: a */
        protected final InputStream f14563a;

        /* renamed from: b */
        protected final byte[] f14564b;

        /* renamed from: c */
        protected final int f14565c;

        /* renamed from: d */
        protected final int f14566d;

        /* renamed from: e */
        protected final ObjectReader f14567e;

        /* renamed from: f */
        protected final MatchStrength f14568f;

        protected C4881b(InputStream inputStream, byte[] bArr, int i, int i2, ObjectReader objectReader, MatchStrength matchStrength) {
            this.f14563a = inputStream;
            this.f14564b = bArr;
            this.f14565c = i;
            this.f14566d = i2;
            this.f14567e = objectReader;
            this.f14568f = matchStrength;
        }

        /* renamed from: a */
        public boolean m53727a() {
            return this.f14567e != null;
        }

        /* renamed from: b */
        public MatchStrength m53726b() {
            MatchStrength matchStrength = this.f14568f;
            return matchStrength == null ? MatchStrength.INCONCLUSIVE : matchStrength;
        }

        /* renamed from: c */
        public ObjectReader m53725c() {
            return this.f14567e;
        }

        /* renamed from: d */
        public String m53724d() {
            return this.f14567e.getFactory().getFormatName();
        }

        /* renamed from: e */
        public JsonParser m53723e() throws IOException {
            ObjectReader objectReader = this.f14567e;
            if (objectReader == null) {
                return null;
            }
            JsonFactory factory = objectReader.getFactory();
            if (this.f14563a == null) {
                return factory.createParser(this.f14564b, this.f14565c, this.f14566d);
            }
            return factory.createParser(m53722f());
        }

        /* renamed from: f */
        public InputStream m53722f() {
            InputStream inputStream = this.f14563a;
            if (inputStream == null) {
                return new ByteArrayInputStream(this.f14564b, this.f14565c, this.f14566d);
            }
            return new C4818e(null, inputStream, this.f14564b, this.f14565c, this.f14566d);
        }
    }
}
