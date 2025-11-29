package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.p163b.AbstractC4772a;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import com.fasterxml.jackson.core.util.C4840j;
import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.core.d.c */
/* loaded from: classes3.dex */
public abstract class AbstractC4786c extends AbstractC4772a {

    /* renamed from: s */
    protected static final int[] f14152s = C4814a.m54122g();

    /* renamed from: t */
    protected final C4816c f14153t;

    /* renamed from: v */
    protected int f14155v;

    /* renamed from: w */
    protected CharacterEscapes f14156w;

    /* renamed from: y */
    protected boolean f14158y;

    /* renamed from: u */
    protected int[] f14154u = f14152s;

    /* renamed from: x */
    protected AbstractC4813i f14157x = DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;

    public AbstractC4786c(C4816c cVar, int i, AbstractC4811g gVar) {
        super(i, gVar);
        this.f14153t = cVar;
        if (JsonGenerator.Feature.ESCAPE_NON_ASCII.enabledIn(i)) {
            this.f14155v = 127;
        }
        this.f14158y = !JsonGenerator.Feature.QUOTE_FIELD_NAMES.enabledIn(i);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator, com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4840j.m53887a(getClass());
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo52647a(JsonGenerator.Feature feature) {
        super.mo52647a(feature);
        if (feature == JsonGenerator.Feature.QUOTE_FIELD_NAMES) {
            this.f14158y = false;
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo52626b(JsonGenerator.Feature feature) {
        super.mo52626b(feature);
        if (feature == JsonGenerator.Feature.QUOTE_FIELD_NAMES) {
            this.f14158y = true;
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a
    /* renamed from: c */
    protected void mo54539c(int i, int i2) {
        super.mo54539c(i, i2);
        this.f14158y = !JsonGenerator.Feature.QUOTE_FIELD_NAMES.enabledIn(i);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public JsonGenerator mo53991b(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f14155v = i;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: g */
    public int mo53984g() {
        return this.f14155v;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo53997a(CharacterEscapes characterEscapes) {
        this.f14156w = characterEscapes;
        if (characterEscapes == null) {
            this.f14154u = f14152s;
        } else {
            this.f14154u = characterEscapes.getEscapeCodesForAscii();
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: h */
    public CharacterEscapes mo53983h() {
        return this.f14156w;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public JsonGenerator mo53998a(AbstractC4813i iVar) {
        this.f14157x = iVar;
        return this;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public final void mo54541a(String str, String str2) throws IOException {
        mo52637a(str);
        mo52619b(str2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public void m54540b(String str, int i) throws IOException {
        if (i != 0) {
            if (i == 1) {
                this.f13918a.writeArrayValueSeparator(this);
            } else if (i == 2) {
                this.f13918a.writeObjectFieldValueSeparator(this);
            } else if (i == 3) {
                this.f13918a.writeRootValueSeparator(this);
            } else if (i != 5) {
                m54811x();
            } else {
                m54538l(str);
            }
        } else if (this.f13956q.m54244b()) {
            this.f13918a.beforeArrayValues(this);
        } else if (this.f13956q.m54241d()) {
            this.f13918a.beforeObjectEntries(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: l */
    public void m54538l(String str) throws IOException {
        m54812j(String.format("Can not %s, expecting field name (context: %s)", str, this.f13956q.m54239f()));
    }
}
