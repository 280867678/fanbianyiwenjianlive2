package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.AbstractC4825k;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p163b.AbstractC4774c;
import com.fasterxml.jackson.core.p165d.C4785b;
import com.fasterxml.jackson.core.p165d.C4788e;
import com.fasterxml.jackson.core.util.C4832c;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.cfg.C4868d;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;

/* renamed from: com.fasterxml.jackson.databind.util.t */
/* loaded from: classes3.dex */
public class C5122t extends JsonGenerator {

    /* renamed from: b */
    protected static final int f15102b = JsonGenerator.Feature.collectDefaults();

    /* renamed from: c */
    protected AbstractC4811g f15103c;

    /* renamed from: d */
    protected AbstractC4795e f15104d;

    /* renamed from: e */
    protected int f15105e;

    /* renamed from: f */
    protected boolean f15106f;

    /* renamed from: g */
    protected boolean f15107g;

    /* renamed from: h */
    protected boolean f15108h;

    /* renamed from: i */
    protected boolean f15109i;

    /* renamed from: j */
    protected boolean f15110j;

    /* renamed from: k */
    protected C5125b f15111k;

    /* renamed from: l */
    protected C5125b f15112l;

    /* renamed from: m */
    protected int f15113m;

    /* renamed from: n */
    protected Object f15114n;

    /* renamed from: o */
    protected Object f15115o;

    /* renamed from: p */
    protected boolean f15116p;

    /* renamed from: q */
    protected C4788e f15117q;

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public JsonGenerator mo52601f() {
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: n */
    public boolean mo52596n() {
        return true;
    }

    public C5122t(AbstractC4811g gVar, boolean z) {
        this.f15116p = false;
        this.f15103c = gVar;
        this.f15105e = f15102b;
        this.f15117q = C4788e.m54521b((C4785b) null);
        C5125b bVar = new C5125b();
        this.f15112l = bVar;
        this.f15111k = bVar;
        this.f15113m = 0;
        this.f15107g = z;
        this.f15108h = z;
        this.f15109i = this.f15107g | this.f15108h;
    }

    public C5122t(JsonParser jsonParser) {
        this(jsonParser, (DeserializationContext) null);
    }

    public C5122t(JsonParser jsonParser, DeserializationContext deserializationContext) {
        boolean z = false;
        this.f15116p = false;
        this.f15103c = jsonParser.mo52570a();
        this.f15104d = jsonParser.mo52551i();
        this.f15105e = f15102b;
        this.f15117q = C4788e.m54521b((C4785b) null);
        C5125b bVar = new C5125b();
        this.f15112l = bVar;
        this.f15111k = bVar;
        this.f15113m = 0;
        this.f15107g = jsonParser.mo52563ae();
        this.f15108h = jsonParser.mo52564ad();
        this.f15109i = this.f15107g | this.f15108h;
        this.f15110j = deserializationContext != null ? deserializationContext.isEnabled(DeserializationFeature.USE_BIG_DECIMAL_FOR_FLOATS) : z;
    }

    /* renamed from: c */
    public static C5122t m52613c(JsonParser jsonParser) throws IOException {
        C5122t tVar = new C5122t(jsonParser);
        tVar.mo52625b(jsonParser);
        return tVar;
    }

    /* renamed from: a */
    public C5122t m52641a(AbstractC4795e eVar) {
        this.f15104d = eVar;
        return this;
    }

    /* renamed from: b */
    public C5122t m52617b(boolean z) {
        this.f15110j = z;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4868d.f14528a;
    }

    /* renamed from: z */
    public JsonParser m52587z() {
        return m52622b(this.f15103c);
    }

    /* renamed from: A */
    public JsonParser m52658A() throws IOException {
        JsonParser b = m52622b(this.f15103c);
        b.mo52548n();
        return b;
    }

    /* renamed from: b */
    public JsonParser m52622b(AbstractC4811g gVar) {
        return new C5124a(this.f15111k, gVar, this.f15107g, this.f15108h, this.f15104d);
    }

    /* renamed from: d */
    public JsonParser m52607d(JsonParser jsonParser) {
        C5124a aVar = new C5124a(this.f15111k, jsonParser.mo52570a(), this.f15107g, this.f15108h, this.f15104d);
        aVar.m52567a(jsonParser.mo52550j());
        return aVar;
    }

    /* renamed from: B */
    public JsonToken m52657B() {
        return this.f15111k.m52545a(0);
    }

    /* renamed from: a */
    public C5122t m52638a(C5122t tVar) throws IOException {
        if (!this.f15107g) {
            this.f15107g = tVar.mo52597m();
        }
        if (!this.f15108h) {
            this.f15108h = tVar.mo52598l();
        }
        this.f15109i = this.f15107g | this.f15108h;
        JsonParser z = tVar.m52587z();
        while (z.mo52548n() != null) {
            mo52625b(z);
        }
        return this;
    }

    /* renamed from: a */
    public void m52646a(JsonGenerator jsonGenerator) throws IOException {
        C5125b bVar = this.f15111k;
        boolean z = this.f15109i;
        boolean z2 = z && bVar.m52538b();
        int i = -1;
        while (true) {
            i++;
            if (i >= 16) {
                bVar = bVar.m52546a();
                if (bVar != null) {
                    z2 = z && bVar.m52538b();
                    i = 0;
                } else {
                    return;
                }
            }
            JsonToken a = bVar.m52545a(i);
            if (a != null) {
                if (z2) {
                    Object d = bVar.m52530d(i);
                    if (d != null) {
                        jsonGenerator.mo52605d(d);
                    }
                    Object e = bVar.m52529e(i);
                    if (e != null) {
                        jsonGenerator.mo52600f(e);
                    }
                }
                switch (a) {
                    case START_OBJECT:
                        jsonGenerator.mo52593s();
                        break;
                    case END_OBJECT:
                        jsonGenerator.mo52592t();
                        break;
                    case START_ARRAY:
                        jsonGenerator.mo52595q();
                        break;
                    case END_ARRAY:
                        jsonGenerator.mo52594r();
                        break;
                    case FIELD_NAME:
                        Object c = bVar.m52531c(i);
                        if (!(c instanceof AbstractC4813i)) {
                            jsonGenerator.mo52637a((String) c);
                            break;
                        } else {
                            jsonGenerator.mo52621b((AbstractC4813i) c);
                            break;
                        }
                    case VALUE_STRING:
                        Object c2 = bVar.m52531c(i);
                        if (!(c2 instanceof AbstractC4813i)) {
                            jsonGenerator.mo52619b((String) c2);
                            break;
                        } else {
                            jsonGenerator.mo52612c((AbstractC4813i) c2);
                            break;
                        }
                    case VALUE_NUMBER_INT:
                        Object c3 = bVar.m52531c(i);
                        if (!(c3 instanceof Integer)) {
                            if (!(c3 instanceof BigInteger)) {
                                if (!(c3 instanceof Long)) {
                                    if (!(c3 instanceof Short)) {
                                        jsonGenerator.mo52608d(((Number) c3).intValue());
                                        break;
                                    } else {
                                        jsonGenerator.mo52632a(((Short) c3).shortValue());
                                        break;
                                    }
                                } else {
                                    jsonGenerator.mo52627b(((Long) c3).longValue());
                                    break;
                                }
                            } else {
                                jsonGenerator.mo52633a((BigInteger) c3);
                                break;
                            }
                        } else {
                            jsonGenerator.mo52608d(((Integer) c3).intValue());
                            break;
                        }
                    case VALUE_NUMBER_FLOAT:
                        Object c4 = bVar.m52531c(i);
                        if (c4 instanceof Double) {
                            jsonGenerator.mo52653a(((Double) c4).doubleValue());
                            break;
                        } else if (c4 instanceof BigDecimal) {
                            jsonGenerator.mo52634a((BigDecimal) c4);
                            break;
                        } else if (c4 instanceof Float) {
                            jsonGenerator.mo52652a(((Float) c4).floatValue());
                            break;
                        } else if (c4 == null) {
                            jsonGenerator.mo52591u();
                            break;
                        } else if (c4 instanceof String) {
                            jsonGenerator.mo52602e((String) c4);
                            break;
                        } else {
                            throw new JsonGenerationException(String.format("Unrecognized value type for VALUE_NUMBER_FLOAT: %s, cannot serialize", c4.getClass().getName()), jsonGenerator);
                        }
                    case VALUE_TRUE:
                        jsonGenerator.mo52631a(true);
                        break;
                    case VALUE_FALSE:
                        jsonGenerator.mo52631a(false);
                        break;
                    case VALUE_NULL:
                        jsonGenerator.mo52591u();
                        break;
                    case VALUE_EMBEDDED_OBJECT:
                        Object c5 = bVar.m52531c(i);
                        if (!(c5 instanceof C5119q)) {
                            if (!(c5 instanceof AbstractC4924f)) {
                                jsonGenerator.mo52611c(c5);
                                break;
                            } else {
                                jsonGenerator.mo52599g(c5);
                                break;
                            }
                        } else {
                            ((C5119q) c5).m52692a(jsonGenerator);
                            break;
                        }
                    default:
                        throw new RuntimeException("Internal error: should never end up through this code path");
                }
            } else {
                return;
            }
        }
    }

    /* renamed from: a */
    public C5122t m52644a(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JsonToken n;
        if (jsonParser.mo53939x() != JsonToken.FIELD_NAME.m54793id()) {
            mo52625b(jsonParser);
            return this;
        }
        mo52593s();
        do {
            mo52625b(jsonParser);
            n = jsonParser.mo52548n();
        } while (n == JsonToken.FIELD_NAME);
        if (n != JsonToken.END_OBJECT) {
            JsonToken jsonToken = JsonToken.END_OBJECT;
            deserializationContext.reportWrongTokenException(C5122t.class, jsonToken, "Expected END_OBJECT after copying contents of a JsonParser into TokenBuffer, got " + n, new Object[0]);
        }
        mo52592t();
        return this;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[TokenBuffer: ");
        JsonParser z = m52587z();
        int i = 0;
        boolean z2 = this.f15107g || this.f15108h;
        while (true) {
            try {
                JsonToken n = z.mo52548n();
                if (n == null) {
                    break;
                }
                if (z2) {
                    m52635a(sb);
                }
                if (i < 100) {
                    if (i > 0) {
                        sb.append(", ");
                    }
                    sb.append(n.toString());
                    if (n == JsonToken.FIELD_NAME) {
                        sb.append('(');
                        sb.append(z.mo52585E());
                        sb.append(')');
                    }
                }
                i++;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (i >= 100) {
            sb.append(" ... (truncated ");
            sb.append(i - 100);
            sb.append(" entries)");
        }
        sb.append(']');
        return sb.toString();
    }

    /* renamed from: a */
    private final void m52635a(StringBuilder sb) {
        Object d = this.f15112l.m52530d(this.f15113m - 1);
        if (d != null) {
            sb.append("[objectId=");
            sb.append(String.valueOf(d));
            sb.append(']');
        }
        Object e = this.f15112l.m52529e(this.f15113m - 1);
        if (e != null) {
            sb.append("[typeId=");
            sb.append(String.valueOf(e));
            sb.append(']');
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52647a(JsonGenerator.Feature feature) {
        this.f15105e = feature.getMask() | this.f15105e;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo52626b(JsonGenerator.Feature feature) {
        this.f15105e = (feature.getMask() ^ (-1)) & this.f15105e;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public boolean mo52614c(JsonGenerator.Feature feature) {
        return (feature.getMask() & this.f15105e) != 0;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public int mo52628b() {
        return this.f15105e;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    @Deprecated
    /* renamed from: a */
    public JsonGenerator mo52651a(int i) {
        this.f15105e = i;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52650a(int i, int i2) {
        this.f15105e = (i & i2) | (mo52628b() & (i2 ^ (-1)));
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52640a(AbstractC4811g gVar) {
        this.f15103c = gVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public AbstractC4811g mo52655a() {
        return this.f15103c;
    }

    /* renamed from: C */
    public final C4788e mo52590v() {
        return this.f15117q;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f15106f = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: w */
    public boolean mo52589w() {
        return this.f15106f;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: q */
    public final void mo52595q() throws IOException {
        this.f15117q.m54514u();
        m52643a(JsonToken.START_ARRAY);
        this.f15117q = this.f15117q.m54519p();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: r */
    public final void mo52594r() throws IOException {
        m52643a(JsonToken.END_ARRAY);
        C4788e r = this.f15117q.mo52526a();
        if (r != null) {
            this.f15117q = r;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: s */
    public final void mo52593s() throws IOException {
        this.f15117q.m54514u();
        m52643a(JsonToken.START_OBJECT);
        this.f15117q = this.f15117q.m54518q();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        this.f15117q.m54514u();
        m52643a(JsonToken.START_OBJECT);
        C4788e q = this.f15117q.m54518q();
        this.f15117q = q;
        if (obj != null) {
            q.mo52524a(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: t */
    public final void mo52592t() throws IOException {
        m52643a(JsonToken.END_OBJECT);
        C4788e r = this.f15117q.mo52526a();
        if (r != null) {
            this.f15117q = r;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public final void mo52637a(String str) throws IOException {
        this.f15117q.m54522a(str);
        m52642a(JsonToken.FIELD_NAME, str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        this.f15117q.m54522a(iVar.getValue());
        m52642a(JsonToken.FIELD_NAME, iVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52619b(String str) throws IOException {
        if (str == null) {
            mo52591u();
        } else {
            m52623b(JsonToken.VALUE_STRING, str);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52629a(char[] cArr, int i, int i2) throws IOException {
        mo52619b(new String(cArr, i, i2));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52612c(AbstractC4813i iVar) throws IOException {
        if (iVar == null) {
            mo52591u();
        } else {
            m52623b(JsonToken.VALUE_STRING, iVar);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52630a(byte[] bArr, int i, int i2) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52616b(byte[] bArr, int i, int i2) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52610c(String str) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52636a(String str, int i, int i2) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52615b(char[] cArr, int i, int i2) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52654a(char c) throws IOException {
        mo52588y();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52604d(String str) throws IOException {
        m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, new C5119q(str));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52618b(String str, int i, int i2) throws IOException {
        if (i > 0 || i2 != str.length()) {
            str = str.substring(i, i2 + i);
        }
        m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, new C5119q(str));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52609c(char[] cArr, int i, int i2) throws IOException {
        m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, new String(cArr, i, i2));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52632a(short s) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_INT, Short.valueOf(s));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52608d(int i) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_INT, Integer.valueOf(i));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52627b(long j) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_INT, Long.valueOf(j));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52653a(double d) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_FLOAT, Double.valueOf(d));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52652a(float f) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_FLOAT, Float.valueOf(f));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52634a(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            mo52591u();
        } else {
            m52623b(JsonToken.VALUE_NUMBER_FLOAT, bigDecimal);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52633a(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            mo52591u();
        } else {
            m52623b(JsonToken.VALUE_NUMBER_INT, bigInteger);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo52602e(String str) throws IOException {
        m52623b(JsonToken.VALUE_NUMBER_FLOAT, str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52631a(boolean z) throws IOException {
        m52624b(z ? JsonToken.VALUE_TRUE : JsonToken.VALUE_FALSE);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: u */
    public void mo52591u() throws IOException {
        m52624b(JsonToken.VALUE_NULL);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: g */
    public void mo52599g(Object obj) throws IOException {
        if (obj == null) {
            mo52591u();
        } else if (obj.getClass() == byte[].class || (obj instanceof C5119q)) {
            m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
        } else {
            AbstractC4811g gVar = this.f15103c;
            if (gVar == null) {
                m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
            } else {
                gVar.writeValue(this, obj);
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52639a(AbstractC4825k kVar) throws IOException {
        if (kVar == null) {
            mo52591u();
            return;
        }
        AbstractC4811g gVar = this.f15103c;
        if (gVar == null) {
            m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, kVar);
        } else {
            gVar.writeTree(this, kVar);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        mo52599g(bArr2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: m */
    public boolean mo52597m() {
        return this.f15107g;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: l */
    public boolean mo52598l() {
        return this.f15108h;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public void mo52600f(Object obj) {
        this.f15114n = obj;
        this.f15116p = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52605d(Object obj) {
        this.f15115o = obj;
        this.f15116p = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52611c(Object obj) throws IOException {
        m52623b(JsonToken.VALUE_EMBEDDED_OBJECT, obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52645a(JsonParser jsonParser) throws IOException {
        if (this.f15109i) {
            m52603e(jsonParser);
        }
        switch (jsonParser.mo53940w()) {
            case START_OBJECT:
                mo52593s();
                return;
            case END_OBJECT:
                mo52592t();
                return;
            case START_ARRAY:
                mo52595q();
                return;
            case END_ARRAY:
                mo52594r();
                return;
            case FIELD_NAME:
                mo52637a(jsonParser.mo52585E());
                return;
            case VALUE_STRING:
                if (jsonParser.mo52580K()) {
                    mo52629a(jsonParser.mo52583H(), jsonParser.mo52581J(), jsonParser.mo52582I());
                    return;
                } else {
                    mo52619b(jsonParser.mo52584G());
                    return;
                }
            case VALUE_NUMBER_INT:
                int i = C51231.f15119b[jsonParser.mo52578M().ordinal()];
                if (i == 1) {
                    mo52608d(jsonParser.mo52577P());
                    return;
                } else if (i != 2) {
                    mo52627b(jsonParser.mo52576Q());
                    return;
                } else {
                    mo52633a(jsonParser.mo52575R());
                    return;
                }
            case VALUE_NUMBER_FLOAT:
                if (this.f15110j) {
                    mo52634a(jsonParser.mo52572U());
                    return;
                }
                int i2 = C51231.f15119b[jsonParser.mo52578M().ordinal()];
                if (i2 == 3) {
                    mo52634a(jsonParser.mo52572U());
                    return;
                } else if (i2 != 4) {
                    mo52653a(jsonParser.mo52573T());
                    return;
                } else {
                    mo52652a(jsonParser.mo52574S());
                    return;
                }
            case VALUE_TRUE:
                mo52631a(true);
                return;
            case VALUE_FALSE:
                mo52631a(false);
                return;
            case VALUE_NULL:
                mo52591u();
                return;
            case VALUE_EMBEDDED_OBJECT:
                mo52599g(jsonParser.mo52571W());
                return;
            default:
                throw new RuntimeException("Internal error: should never end up through this code path");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.util.t$1 */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C51231 {

        /* renamed from: b */
        static final /* synthetic */ int[] f15119b = new int[JsonParser.NumberType.values().length];

        static {
            try {
                f15119b[JsonParser.NumberType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15119b[JsonParser.NumberType.BIG_INTEGER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15119b[JsonParser.NumberType.BIG_DECIMAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15119b[JsonParser.NumberType.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15119b[JsonParser.NumberType.LONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f15118a = new int[JsonToken.values().length];
            try {
                f15118a[JsonToken.START_OBJECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15118a[JsonToken.END_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15118a[JsonToken.START_ARRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15118a[JsonToken.END_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15118a[JsonToken.FIELD_NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f15118a[JsonToken.VALUE_STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f15118a[JsonToken.VALUE_NUMBER_INT.ordinal()] = 7;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f15118a[JsonToken.VALUE_NUMBER_FLOAT.ordinal()] = 8;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f15118a[JsonToken.VALUE_TRUE.ordinal()] = 9;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f15118a[JsonToken.VALUE_FALSE.ordinal()] = 10;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f15118a[JsonToken.VALUE_NULL.ordinal()] = 11;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f15118a[JsonToken.VALUE_EMBEDDED_OBJECT.ordinal()] = 12;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52625b(JsonParser jsonParser) throws IOException {
        JsonToken w = jsonParser.mo53940w();
        if (w == JsonToken.FIELD_NAME) {
            if (this.f15109i) {
                m52603e(jsonParser);
            }
            mo52637a(jsonParser.mo52585E());
            w = jsonParser.mo52548n();
        }
        if (this.f15109i) {
            m52603e(jsonParser);
        }
        int i = C51231.f15118a[w.ordinal()];
        if (i == 1) {
            mo52593s();
            while (jsonParser.mo52548n() != JsonToken.END_OBJECT) {
                mo52625b(jsonParser);
            }
            mo52592t();
        } else if (i != 3) {
            mo52645a(jsonParser);
        } else {
            mo52595q();
            while (jsonParser.mo52548n() != JsonToken.END_ARRAY) {
                mo52625b(jsonParser);
            }
            mo52594r();
        }
    }

    /* renamed from: e */
    private final void m52603e(JsonParser jsonParser) throws IOException {
        Object ag = jsonParser.mo52561ag();
        this.f15114n = ag;
        if (ag != null) {
            this.f15116p = true;
        }
        Object af = jsonParser.mo52562af();
        this.f15115o = af;
        if (af != null) {
            this.f15116p = true;
        }
    }

    /* renamed from: a */
    protected final void m52643a(JsonToken jsonToken) {
        C5125b bVar;
        if (this.f15116p) {
            bVar = this.f15112l.m52542a(this.f15113m, jsonToken, this.f15115o, this.f15114n);
        } else {
            bVar = this.f15112l.m52544a(this.f15113m, jsonToken);
        }
        if (bVar == null) {
            this.f15113m++;
            return;
        }
        this.f15112l = bVar;
        this.f15113m = 1;
    }

    /* renamed from: a */
    protected final void m52642a(JsonToken jsonToken, Object obj) {
        C5125b bVar;
        if (this.f15116p) {
            bVar = this.f15112l.m52541a(this.f15113m, jsonToken, obj, this.f15115o, this.f15114n);
        } else {
            bVar = this.f15112l.m52543a(this.f15113m, jsonToken, obj);
        }
        if (bVar == null) {
            this.f15113m++;
            return;
        }
        this.f15112l = bVar;
        this.f15113m = 1;
    }

    /* renamed from: b */
    protected final void m52624b(JsonToken jsonToken) {
        C5125b bVar;
        this.f15117q.m54514u();
        if (this.f15116p) {
            bVar = this.f15112l.m52542a(this.f15113m, jsonToken, this.f15115o, this.f15114n);
        } else {
            bVar = this.f15112l.m52544a(this.f15113m, jsonToken);
        }
        if (bVar == null) {
            this.f15113m++;
            return;
        }
        this.f15112l = bVar;
        this.f15113m = 1;
    }

    /* renamed from: b */
    protected final void m52623b(JsonToken jsonToken, Object obj) {
        C5125b bVar;
        this.f15117q.m54514u();
        if (this.f15116p) {
            bVar = this.f15112l.m52541a(this.f15113m, jsonToken, obj, this.f15115o, this.f15114n);
        } else {
            bVar = this.f15112l.m52543a(this.f15113m, jsonToken, obj);
        }
        if (bVar == null) {
            this.f15113m++;
            return;
        }
        this.f15112l = bVar;
        this.f15113m = 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: y */
    public void mo52588y() {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.fasterxml.jackson.databind.util.t$a */
    /* loaded from: classes3.dex */
    public static final class C5124a extends AbstractC4774c {

        /* renamed from: c */
        protected AbstractC4811g f15120c;

        /* renamed from: d */
        protected final boolean f15121d;

        /* renamed from: e */
        protected final boolean f15122e;

        /* renamed from: f */
        protected final boolean f15123f;

        /* renamed from: g */
        protected C5125b f15124g;

        /* renamed from: h */
        protected int f15125h;

        /* renamed from: i */
        protected C5126u f15126i;

        /* renamed from: j */
        protected boolean f15127j;

        /* renamed from: k */
        protected transient C4832c f15128k;

        /* renamed from: l */
        protected JsonLocation f15129l;

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: J */
        public int mo52581J() {
            return 0;
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: K */
        public boolean mo52580K() {
            return false;
        }

        @Deprecated
        public C5124a(C5125b bVar, AbstractC4811g gVar, boolean z, boolean z2) {
            this(bVar, gVar, z, z2, null);
        }

        public C5124a(C5125b bVar, AbstractC4811g gVar, boolean z, boolean z2, AbstractC4795e eVar) {
            super(0);
            this.f15129l = null;
            this.f15124g = bVar;
            this.f15125h = -1;
            this.f15120c = gVar;
            this.f15126i = C5126u.m52525a(eVar);
            this.f15121d = z;
            this.f15122e = z2;
            this.f15123f = z | z2;
        }

        /* renamed from: a */
        public void m52567a(JsonLocation jsonLocation) {
            this.f15129l = jsonLocation;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: a */
        public AbstractC4811g mo52570a() {
            return this.f15120c;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: a */
        public void mo52566a(AbstractC4811g gVar) {
            this.f15120c = gVar;
        }

        @Override // com.fasterxml.jackson.core.JsonParser, com.fasterxml.jackson.core.AbstractC4826l
        public Version version() {
            return C4868d.f14528a;
        }

        /* renamed from: ak */
        public JsonToken m52560ak() throws IOException {
            if (this.f15127j) {
                return null;
            }
            C5125b bVar = this.f15124g;
            int i = this.f15125h + 1;
            if (i >= 16) {
                i = 0;
                bVar = bVar == null ? null : bVar.m52546a();
            }
            if (bVar == null) {
                return null;
            }
            return bVar.m52545a(i);
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f15127j) {
                this.f15127j = true;
            }
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: n */
        public JsonToken mo52548n() throws IOException {
            C5125b bVar;
            if (this.f15127j || (bVar = this.f15124g) == null) {
                return null;
            }
            int i = this.f15125h + 1;
            this.f15125h = i;
            if (i >= 16) {
                this.f15125h = 0;
                this.f15124g = bVar.m52546a();
                if (this.f15124g == null) {
                    return null;
                }
            }
            this.f14034az = this.f15124g.m52545a(this.f15125h);
            if (this.f14034az == JsonToken.FIELD_NAME) {
                Object al = m52559al();
                this.f15126i.m52523a(al instanceof String ? (String) al : al.toString());
            } else if (this.f14034az == JsonToken.START_OBJECT) {
                this.f15126i = this.f15126i.m52518p();
            } else if (this.f14034az == JsonToken.START_ARRAY) {
                this.f15126i = this.f15126i.m52519o();
            } else if (this.f14034az == JsonToken.END_OBJECT || this.f14034az == JsonToken.END_ARRAY) {
                this.f15126i = this.f15126i.m52517q();
            }
            return this.f14034az;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: p */
        public String mo52547p() throws IOException {
            C5125b bVar;
            if (this.f15127j || (bVar = this.f15124g) == null) {
                return null;
            }
            int i = this.f15125h + 1;
            if (i < 16 && bVar.m52545a(i) == JsonToken.FIELD_NAME) {
                this.f15125h = i;
                this.f14034az = JsonToken.FIELD_NAME;
                Object c = this.f15124g.m52531c(i);
                String obj = c instanceof String ? (String) c : c.toString();
                this.f15126i.m52523a(obj);
                return obj;
            } else if (mo52548n() == JsonToken.FIELD_NAME) {
                return mo52585E();
            } else {
                return null;
            }
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: h */
        public boolean mo52552h() {
            return this.f15127j;
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: i */
        public AbstractC4795e mo52551i() {
            return this.f15126i;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: j */
        public JsonLocation mo52550j() {
            return mo52549k();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: k */
        public JsonLocation mo52549k() {
            JsonLocation jsonLocation = this.f15129l;
            return jsonLocation == null ? JsonLocation.f13921NA : jsonLocation;
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: E */
        public String mo52585E() {
            if (this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) {
                return this.f15126i.mo52526a().mo52522k();
            }
            return this.f15126i.mo52522k();
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: b */
        public void mo52555b(String str) {
            AbstractC4795e eVar = this.f15126i;
            if (this.f14034az == JsonToken.START_OBJECT || this.f14034az == JsonToken.START_ARRAY) {
                eVar = eVar.mo52526a();
            }
            if (eVar instanceof C5126u) {
                try {
                    ((C5126u) eVar).m52523a(str);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: G */
        public String mo52584G() {
            if (this.f14034az == JsonToken.VALUE_STRING || this.f14034az == JsonToken.FIELD_NAME) {
                Object al = m52559al();
                if (al instanceof String) {
                    return (String) al;
                }
                return C5105g.m52780b(al);
            } else if (this.f14034az == null) {
                return null;
            } else {
                int i = C51231.f15118a[this.f14034az.ordinal()];
                if (i == 7 || i == 8) {
                    return C5105g.m52780b(m52559al());
                }
                return this.f14034az.asString();
            }
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: H */
        public char[] mo52583H() {
            String G = mo52584G();
            if (G == null) {
                return null;
            }
            return G.toCharArray();
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: I */
        public int mo52582I() {
            String G = mo52584G();
            if (G == null) {
                return 0;
            }
            return G.length();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: B */
        public boolean mo52586B() {
            if (this.f14034az != JsonToken.VALUE_NUMBER_FLOAT) {
                return false;
            }
            Object al = m52559al();
            if (al instanceof Double) {
                Double d = (Double) al;
                return d.isNaN() || d.isInfinite();
            } else if (!(al instanceof Float)) {
                return false;
            } else {
                Float f = (Float) al;
                return f.isNaN() || f.isInfinite();
            }
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: R */
        public BigInteger mo52575R() throws IOException {
            Number L = mo52579L();
            if (L instanceof BigInteger) {
                return (BigInteger) L;
            }
            if (mo52578M() == JsonParser.NumberType.BIG_DECIMAL) {
                return ((BigDecimal) L).toBigInteger();
            }
            return BigInteger.valueOf(L.longValue());
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: U */
        public BigDecimal mo52572U() throws IOException {
            Number L = mo52579L();
            if (L instanceof BigDecimal) {
                return (BigDecimal) L;
            }
            int i = C51231.f15119b[mo52578M().ordinal()];
            if (i != 1) {
                if (i == 2) {
                    return new BigDecimal((BigInteger) L);
                }
                if (i != 5) {
                    return BigDecimal.valueOf(L.doubleValue());
                }
            }
            return BigDecimal.valueOf(L.longValue());
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: T */
        public double mo52573T() throws IOException {
            return mo52579L().doubleValue();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: S */
        public float mo52574S() throws IOException {
            return mo52579L().floatValue();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: P */
        public int mo52577P() throws IOException {
            Number L = this.f14034az == JsonToken.VALUE_NUMBER_INT ? (Number) m52559al() : mo52579L();
            if ((L instanceof Integer) || m52554c(L)) {
                return L.intValue();
            }
            return m52565a(L);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: Q */
        public long mo52576Q() throws IOException {
            Number L = this.f14034az == JsonToken.VALUE_NUMBER_INT ? (Number) m52559al() : mo52579L();
            if ((L instanceof Long) || m52553d(L)) {
                return L.longValue();
            }
            return m52556b(L);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: M */
        public JsonParser.NumberType mo52578M() throws IOException {
            Number L = mo52579L();
            if (L instanceof Integer) {
                return JsonParser.NumberType.INT;
            }
            if (L instanceof Long) {
                return JsonParser.NumberType.LONG;
            }
            if (L instanceof Double) {
                return JsonParser.NumberType.DOUBLE;
            }
            if (L instanceof BigDecimal) {
                return JsonParser.NumberType.BIG_DECIMAL;
            }
            if (L instanceof BigInteger) {
                return JsonParser.NumberType.BIG_INTEGER;
            }
            if (L instanceof Float) {
                return JsonParser.NumberType.FLOAT;
            }
            if (L instanceof Short) {
                return JsonParser.NumberType.INT;
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: L */
        public final Number mo52579L() throws IOException {
            m52558am();
            Object al = m52559al();
            if (al instanceof Number) {
                return (Number) al;
            }
            if (al instanceof String) {
                String str = (String) al;
                if (str.indexOf(46) >= 0) {
                    return Double.valueOf(Double.parseDouble(str));
                }
                return Long.valueOf(Long.parseLong(str));
            } else if (al == null) {
                return null;
            } else {
                throw new IllegalStateException("Internal error: entry should be a Number, but is of type " + al.getClass().getName());
            }
        }

        /* renamed from: c */
        private final boolean m52554c(Number number) {
            return (number instanceof Short) || (number instanceof Byte);
        }

        /* renamed from: d */
        private final boolean m52553d(Number number) {
            return (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
        }

        /* renamed from: a */
        protected int m52565a(Number number) throws IOException {
            if (number instanceof Long) {
                long longValue = number.longValue();
                int i = (int) longValue;
                if (i != longValue) {
                    m54745aE();
                }
                return i;
            }
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (f14018ak.compareTo(bigInteger) > 0 || f14019al.compareTo(bigInteger) < 0) {
                    m54745aE();
                }
            } else if ((number instanceof Double) || (number instanceof Float)) {
                double doubleValue = number.doubleValue();
                if (doubleValue < -2.147483648E9d || doubleValue > 2.147483647E9d) {
                    m54745aE();
                }
                return (int) doubleValue;
            } else if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                if (f14024aq.compareTo(bigDecimal) > 0 || f14025ar.compareTo(bigDecimal) < 0) {
                    m54745aE();
                }
            } else {
                m54741aI();
            }
            return number.intValue();
        }

        /* renamed from: b */
        protected long m52556b(Number number) throws IOException {
            if (number instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) number;
                if (f14020am.compareTo(bigInteger) > 0 || f14021an.compareTo(bigInteger) < 0) {
                    m54744aF();
                }
            } else if ((number instanceof Double) || (number instanceof Float)) {
                double doubleValue = number.doubleValue();
                if (doubleValue < -9.223372036854776E18d || doubleValue > 9.223372036854776E18d) {
                    m54744aF();
                }
                return (long) doubleValue;
            } else if (number instanceof BigDecimal) {
                BigDecimal bigDecimal = (BigDecimal) number;
                if (f14022ao.compareTo(bigDecimal) > 0 || f14023ap.compareTo(bigDecimal) < 0) {
                    m54744aF();
                }
            } else {
                m54741aI();
            }
            return number.longValue();
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: W */
        public Object mo52571W() {
            if (this.f14034az == JsonToken.VALUE_EMBEDDED_OBJECT) {
                return m52559al();
            }
            return null;
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c, com.fasterxml.jackson.core.JsonParser
        /* renamed from: a */
        public byte[] mo52569a(Base64Variant base64Variant) throws IOException, JsonParseException {
            if (this.f14034az == JsonToken.VALUE_EMBEDDED_OBJECT) {
                Object al = m52559al();
                if (al instanceof byte[]) {
                    return (byte[]) al;
                }
            }
            if (this.f14034az == JsonToken.VALUE_STRING) {
                String G = mo52584G();
                if (G == null) {
                    return null;
                }
                C4832c cVar = this.f15128k;
                if (cVar == null) {
                    cVar = new C4832c(100);
                    this.f15128k = cVar;
                } else {
                    cVar.m54017a();
                }
                m54750a(G, cVar, base64Variant);
                return cVar.m54011d();
            }
            throw m54795d("Current token (" + this.f14034az + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: a */
        public int mo52568a(Base64Variant base64Variant, OutputStream outputStream) throws IOException {
            byte[] a = mo52569a(base64Variant);
            if (a == null) {
                return 0;
            }
            outputStream.write(a, 0, a.length);
            return a.length;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: ad */
        public boolean mo52564ad() {
            return this.f15122e;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: ae */
        public boolean mo52563ae() {
            return this.f15121d;
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: ag */
        public Object mo52561ag() {
            return this.f15124g.m52529e(this.f15125h);
        }

        @Override // com.fasterxml.jackson.core.JsonParser
        /* renamed from: af */
        public Object mo52562af() {
            return this.f15124g.m52530d(this.f15125h);
        }

        /* renamed from: al */
        protected final Object m52559al() {
            return this.f15124g.m52531c(this.f15125h);
        }

        /* renamed from: am */
        protected final void m52558am() throws JsonParseException {
            if (this.f14034az == null || !this.f14034az.isNumeric()) {
                throw m54795d("Current token (" + this.f14034az + ") not numeric, cannot use numeric value accessors");
            }
        }

        @Override // com.fasterxml.jackson.core.p163b.AbstractC4774c
        /* renamed from: aq */
        protected void mo52557aq() throws JsonParseException {
            m54741aI();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: com.fasterxml.jackson.databind.util.t$b */
    /* loaded from: classes3.dex */
    public static final class C5125b {

        /* renamed from: a */
        public static final int f15130a = 16;

        /* renamed from: f */
        private static final JsonToken[] f15131f = new JsonToken[16];

        /* renamed from: b */
        protected C5125b f15132b;

        /* renamed from: c */
        protected long f15133c;

        /* renamed from: d */
        protected final Object[] f15134d = new Object[16];

        /* renamed from: e */
        protected TreeMap<Integer, Object> f15135e;

        /* renamed from: f */
        private final int m52528f(int i) {
            return i + i;
        }

        /* renamed from: g */
        private final int m52527g(int i) {
            return i + i + 1;
        }

        static {
            JsonToken[] values = JsonToken.values();
            System.arraycopy(values, 1, f15131f, 1, Math.min(15, values.length - 1));
        }

        /* renamed from: a */
        public JsonToken m52545a(int i) {
            long j = this.f15133c;
            if (i > 0) {
                j >>= i << 2;
            }
            return f15131f[((int) j) & 15];
        }

        /* renamed from: b */
        public int m52537b(int i) {
            long j = this.f15133c;
            if (i > 0) {
                j >>= i << 2;
            }
            return ((int) j) & 15;
        }

        /* renamed from: c */
        public Object m52531c(int i) {
            return this.f15134d[i];
        }

        /* renamed from: a */
        public C5125b m52546a() {
            return this.f15132b;
        }

        /* renamed from: b */
        public boolean m52538b() {
            return this.f15135e != null;
        }

        /* renamed from: a */
        public C5125b m52544a(int i, JsonToken jsonToken) {
            if (i < 16) {
                m52536b(i, jsonToken);
                return null;
            }
            this.f15132b = new C5125b();
            this.f15132b.m52536b(0, jsonToken);
            return this.f15132b;
        }

        /* renamed from: a */
        public C5125b m52542a(int i, JsonToken jsonToken, Object obj, Object obj2) {
            if (i < 16) {
                m52534b(i, jsonToken, obj, obj2);
                return null;
            }
            this.f15132b = new C5125b();
            this.f15132b.m52534b(0, jsonToken, obj, obj2);
            return this.f15132b;
        }

        /* renamed from: a */
        public C5125b m52543a(int i, JsonToken jsonToken, Object obj) {
            if (i < 16) {
                m52535b(i, jsonToken, obj);
                return null;
            }
            this.f15132b = new C5125b();
            this.f15132b.m52535b(0, jsonToken, obj);
            return this.f15132b;
        }

        /* renamed from: a */
        public C5125b m52541a(int i, JsonToken jsonToken, Object obj, Object obj2, Object obj3) {
            if (i < 16) {
                m52533b(i, jsonToken, obj, obj2, obj3);
                return null;
            }
            this.f15132b = new C5125b();
            this.f15132b.m52533b(0, jsonToken, obj, obj2, obj3);
            return this.f15132b;
        }

        /* renamed from: b */
        private void m52536b(int i, JsonToken jsonToken) {
            long ordinal = jsonToken.ordinal();
            if (i > 0) {
                ordinal <<= i << 2;
            }
            this.f15133c |= ordinal;
        }

        /* renamed from: b */
        private void m52534b(int i, JsonToken jsonToken, Object obj, Object obj2) {
            long ordinal = jsonToken.ordinal();
            if (i > 0) {
                ordinal <<= i << 2;
            }
            this.f15133c = ordinal | this.f15133c;
            m52540a(i, obj, obj2);
        }

        /* renamed from: b */
        private void m52535b(int i, JsonToken jsonToken, Object obj) {
            this.f15134d[i] = obj;
            long ordinal = jsonToken.ordinal();
            if (i > 0) {
                ordinal <<= i << 2;
            }
            this.f15133c = ordinal | this.f15133c;
        }

        /* renamed from: b */
        private void m52533b(int i, JsonToken jsonToken, Object obj, Object obj2, Object obj3) {
            this.f15134d[i] = obj;
            long ordinal = jsonToken.ordinal();
            if (i > 0) {
                ordinal <<= i << 2;
            }
            this.f15133c = ordinal | this.f15133c;
            m52540a(i, obj2, obj3);
        }

        /* renamed from: a */
        private final void m52540a(int i, Object obj, Object obj2) {
            if (this.f15135e == null) {
                this.f15135e = new TreeMap<>();
            }
            if (obj != null) {
                this.f15135e.put(Integer.valueOf(m52527g(i)), obj);
            }
            if (obj2 != null) {
                this.f15135e.put(Integer.valueOf(m52528f(i)), obj2);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: d */
        public Object m52530d(int i) {
            TreeMap<Integer, Object> treeMap = this.f15135e;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m52527g(i)));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: e */
        public Object m52529e(int i) {
            TreeMap<Integer, Object> treeMap = this.f15135e;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(m52528f(i)));
        }
    }
}
