package com.fasterxml.jackson.core.p163b;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4812h;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.AbstractC4825k;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p165d.C4785b;
import com.fasterxml.jackson.core.p165d.C4788e;
import com.fasterxml.jackson.core.p165d.C4789f;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;

/* renamed from: com.fasterxml.jackson.core.b.a */
/* loaded from: classes3.dex */
public abstract class AbstractC4772a extends JsonGenerator {

    /* renamed from: b */
    public static final int f13941b = 55296;

    /* renamed from: c */
    public static final int f13942c = 56319;

    /* renamed from: d */
    public static final int f13943d = 56320;

    /* renamed from: e */
    public static final int f13944e = 57343;

    /* renamed from: f */
    protected static final int f13945f = (JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.getMask() | JsonGenerator.Feature.ESCAPE_NON_ASCII.getMask()) | JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.getMask();

    /* renamed from: g */
    protected static final String f13946g = "write a binary value";

    /* renamed from: h */
    protected static final String f13947h = "write a boolean value";

    /* renamed from: i */
    protected static final String f13948i = "write a null";

    /* renamed from: j */
    protected static final String f13949j = "write a number";

    /* renamed from: k */
    protected static final String f13950k = "write a raw (unencoded) value";

    /* renamed from: l */
    protected static final String f13951l = "write a string";

    /* renamed from: m */
    protected static final int f13952m = 9999;

    /* renamed from: n */
    protected AbstractC4811g f13953n;

    /* renamed from: o */
    protected int f13954o;

    /* renamed from: p */
    protected boolean f13955p;

    /* renamed from: q */
    protected C4788e f13956q;

    /* renamed from: r */
    protected boolean f13957r;

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public abstract void flush() throws IOException;

    /* renamed from: k */
    protected abstract void mo54252k(String str) throws IOException;

    /* renamed from: z */
    protected abstract void mo54246z();

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC4772a(int i, AbstractC4811g gVar) {
        this.f13954o = i;
        this.f13953n = gVar;
        this.f13956q = C4788e.m54521b(JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i) ? C4785b.m54547a(this) : null);
        this.f13955p = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.enabledIn(i);
    }

    protected AbstractC4772a(int i, AbstractC4811g gVar, C4788e eVar) {
        this.f13954o = i;
        this.f13953n = gVar;
        this.f13956q = eVar;
        this.f13955p = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.enabledIn(i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4789f.f14178a;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: k */
    public Object mo53979k() {
        return this.f13956q.mo52520m();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53995a(Object obj) {
        this.f13956q.mo52524a(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public final boolean mo52614c(JsonGenerator.Feature feature) {
        return (feature.getMask() & this.f13954o) != 0;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public int mo52628b() {
        return this.f13954o;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52647a(JsonGenerator.Feature feature) {
        int mask = feature.getMask();
        this.f13954o |= mask;
        if ((mask & f13945f) != 0) {
            if (feature == JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS) {
                this.f13955p = true;
            } else if (feature == JsonGenerator.Feature.ESCAPE_NON_ASCII) {
                mo53991b(127);
            } else if (feature == JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION && this.f13956q.m54515t() == null) {
                this.f13956q = this.f13956q.m54524a(C4785b.m54547a(this));
            }
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo52626b(JsonGenerator.Feature feature) {
        int mask = feature.getMask();
        this.f13954o &= mask ^ (-1);
        if ((mask & f13945f) != 0) {
            if (feature == JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS) {
                this.f13955p = false;
            } else if (feature == JsonGenerator.Feature.ESCAPE_NON_ASCII) {
                mo53991b(0);
            } else if (feature == JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION) {
                this.f13956q = this.f13956q.m54524a((C4785b) null);
            }
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    @Deprecated
    /* renamed from: a */
    public JsonGenerator mo52651a(int i) {
        int i2 = this.f13954o ^ i;
        this.f13954o = i;
        if (i2 != 0) {
            mo54539c(i, i2);
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52650a(int i, int i2) {
        int i3 = this.f13954o;
        int i4 = (i & i2) | ((i2 ^ (-1)) & i3);
        int i5 = i3 ^ i4;
        if (i5 != 0) {
            this.f13954o = i4;
            mo54539c(i4, i5);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public void mo54539c(int i, int i2) {
        if ((f13945f & i2) != 0) {
            this.f13955p = JsonGenerator.Feature.WRITE_NUMBERS_AS_STRINGS.enabledIn(i);
            if (JsonGenerator.Feature.ESCAPE_NON_ASCII.enabledIn(i2)) {
                if (JsonGenerator.Feature.ESCAPE_NON_ASCII.enabledIn(i)) {
                    mo53991b(127);
                } else {
                    mo53991b(0);
                }
            }
            if (!JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i2)) {
                return;
            }
            if (!JsonGenerator.Feature.STRICT_DUPLICATE_DETECTION.enabledIn(i)) {
                this.f13956q = this.f13956q.m54524a((C4785b) null);
            } else if (this.f13956q.m54515t() == null) {
                this.f13956q = this.f13956q.m54524a(C4785b.m54547a(this));
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: f */
    public JsonGenerator mo52601f() {
        return mo53986e() != null ? this : mo53999a(m54786A());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52640a(AbstractC4811g gVar) {
        this.f13953n = gVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public AbstractC4811g mo52655a() {
        return this.f13953n;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: v */
    public AbstractC4795e mo52590v() {
        return this.f13956q;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        mo52593s();
        C4788e eVar = this.f13956q;
        if (!(eVar == null || obj == null)) {
            eVar.mo52524a(obj);
        }
        mo53995a(obj);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        mo52637a(iVar.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52612c(AbstractC4813i iVar) throws IOException {
        mo52619b(iVar.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52604d(String str) throws IOException {
        mo54252k("write raw value");
        mo52610c(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52618b(String str, int i, int i2) throws IOException {
        mo54252k("write raw value");
        mo52636a(str, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52609c(char[] cArr, int i, int i2) throws IOException {
        mo54252k("write raw value");
        mo52615b(cArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo54385e(AbstractC4813i iVar) throws IOException {
        mo54252k("write raw value");
        mo52606d(iVar);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException {
        mo52588y();
        return 0;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: g */
    public void mo52599g(Object obj) throws IOException {
        if (obj == null) {
            mo52591u();
            return;
        }
        AbstractC4811g gVar = this.f13953n;
        if (gVar != null) {
            gVar.writeValue(this, obj);
        } else {
            m54814h(obj);
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52639a(AbstractC4825k kVar) throws IOException {
        if (kVar == null) {
            mo52591u();
            return;
        }
        AbstractC4811g gVar = this.f13953n;
        if (gVar != null) {
            gVar.writeValue(this, kVar);
            return;
        }
        throw new IllegalStateException("No ObjectCodec defined");
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f13957r = true;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: w */
    public boolean mo52589w() {
        return this.f13957r;
    }

    /* renamed from: A */
    protected AbstractC4812h m54786A() {
        return new DefaultPrettyPrinter();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public String m54785b(BigDecimal bigDecimal) throws IOException {
        if (!JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN.enabledIn(this.f13954o)) {
            return bigDecimal.toString();
        }
        int scale = bigDecimal.scale();
        if (scale < -9999 || scale > 9999) {
            m54812j(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(scale), 9999, 9999));
        }
        return bigDecimal.toPlainString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final int m54784d(int i, int i2) throws IOException {
        if (i2 < 56320 || i2 > 57343) {
            m54812j("Incomplete surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2));
        }
        return ((i - f13941b) << 10) + 65536 + (i2 - f13943d);
    }
}
