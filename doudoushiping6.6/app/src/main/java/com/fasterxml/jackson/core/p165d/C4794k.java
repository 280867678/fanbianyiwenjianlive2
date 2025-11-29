package com.fasterxml.jackson.core.p165d;

import com.fasterxml.jackson.core.AbstractC4795e;
import com.fasterxml.jackson.core.AbstractC4811g;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.p168io.C4814a;
import com.fasterxml.jackson.core.p168io.C4816c;
import com.fasterxml.jackson.core.p168io.C4820g;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import kotlin.text.C19749ac;

/* renamed from: com.fasterxml.jackson.core.d.k */
/* loaded from: classes3.dex */
public class C4794k extends AbstractC4786c {

    /* renamed from: A */
    protected static final char[] f14240A = C4814a.m54121h();

    /* renamed from: z */
    protected static final int f14241z = 32;

    /* renamed from: B */
    protected final Writer f14242B;

    /* renamed from: C */
    protected char f14243C = C19749ac.f60351a;

    /* renamed from: D */
    protected char[] f14244D;

    /* renamed from: E */
    protected int f14245E;

    /* renamed from: F */
    protected int f14246F;

    /* renamed from: G */
    protected int f14247G;

    /* renamed from: H */
    protected char[] f14248H;

    /* renamed from: I */
    protected AbstractC4813i f14249I;

    /* renamed from: J */
    protected char[] f14250J;

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: p */
    public boolean mo54248p() {
        return true;
    }

    public C4794k(C4816c cVar, int i, AbstractC4811g gVar, Writer writer) {
        super(cVar, i, gVar);
        this.f14242B = writer;
        this.f14244D = cVar.m54095i();
        this.f14247G = this.f14244D.length;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: i */
    public Object mo53982i() {
        return this.f14242B;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: j */
    public int mo53980j() {
        return Math.max(0, this.f14246F - this.f14245E);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52637a(String str) throws IOException {
        int a = this.f13956q.m54522a(str);
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        boolean z = true;
        if (a != 1) {
            z = false;
        }
        m54265b(str, z);
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        int a = this.f13956q.m54522a(iVar.getValue());
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        boolean z = true;
        if (a != 1) {
            z = false;
        }
        m54272a(iVar, z);
    }

    /* renamed from: b */
    protected final void m54265b(String str, boolean z) throws IOException {
        if (this.f13918a != null) {
            m54262c(str, z);
            return;
        }
        if (this.f14246F + 1 >= this.f14247G) {
            m54279B();
        }
        if (z) {
            char[] cArr = this.f14244D;
            int i = this.f14246F;
            this.f14246F = i + 1;
            cArr[i] = ',';
        }
        if (this.f14158y) {
            m54249o(str);
            return;
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
        m54249o(str);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr3 = this.f14244D;
        int i3 = this.f14246F;
        this.f14246F = i3 + 1;
        cArr3[i3] = this.f14243C;
    }

    /* renamed from: a */
    protected final void m54272a(AbstractC4813i iVar, boolean z) throws IOException {
        if (this.f13918a != null) {
            m54266b(iVar, z);
            return;
        }
        if (this.f14246F + 1 >= this.f14247G) {
            m54279B();
        }
        if (z) {
            char[] cArr = this.f14244D;
            int i = this.f14246F;
            this.f14246F = i + 1;
            cArr[i] = ',';
        }
        char[] asQuotedChars = iVar.asQuotedChars();
        if (this.f14158y) {
            mo52615b(asQuotedChars, 0, asQuotedChars.length);
            return;
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
        int length = asQuotedChars.length;
        int i3 = this.f14246F;
        if (i3 + length + 1 >= this.f14247G) {
            mo52615b(asQuotedChars, 0, length);
            if (this.f14246F >= this.f14247G) {
                m54279B();
            }
            char[] cArr3 = this.f14244D;
            int i4 = this.f14246F;
            this.f14246F = i4 + 1;
            cArr3[i4] = this.f14243C;
            return;
        }
        System.arraycopy(asQuotedChars, 0, cArr2, i3, length);
        this.f14246F += length;
        char[] cArr4 = this.f14244D;
        int i5 = this.f14246F;
        this.f14246F = i5 + 1;
        cArr4[i5] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: q */
    public void mo52595q() throws IOException {
        mo54252k("start an array");
        this.f13956q = this.f13956q.m54519p();
        if (this.f13918a != null) {
            this.f13918a.writeStartArray(this);
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = '[';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: r */
    public void mo52594r() throws IOException {
        if (!this.f13956q.m54244b()) {
            m54812j("Current context not Array but " + this.f13956q.m54239f());
        }
        if (this.f13918a != null) {
            this.f13918a.writeEndArray(this, this.f13956q.m54238g());
        } else {
            if (this.f14246F >= this.f14247G) {
                m54279B();
            }
            char[] cArr = this.f14244D;
            int i = this.f14246F;
            this.f14246F = i + 1;
            cArr[i] = ']';
        }
        this.f13956q = this.f13956q.m54516s();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52620b(Object obj) throws IOException {
        mo54252k("start an object");
        C4788e q = this.f13956q.m54518q();
        this.f13956q = q;
        if (obj != null) {
            q.mo52524a(obj);
        }
        if (this.f13918a != null) {
            this.f13918a.writeStartObject(this);
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = '{';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: s */
    public void mo52593s() throws IOException {
        mo54252k("start an object");
        this.f13956q = this.f13956q.m54518q();
        if (this.f13918a != null) {
            this.f13918a.writeStartObject(this);
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = '{';
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: t */
    public void mo52592t() throws IOException {
        if (!this.f13956q.m54241d()) {
            m54812j("Current context not Object but " + this.f13956q.m54239f());
        }
        if (this.f13918a != null) {
            this.f13918a.writeEndObject(this, this.f13956q.m54238g());
        } else {
            if (this.f14246F >= this.f14247G) {
                m54279B();
            }
            char[] cArr = this.f14244D;
            int i = this.f14246F;
            this.f14246F = i + 1;
            cArr[i] = '}';
        }
        this.f13956q = this.f13956q.m54516s();
    }

    /* renamed from: c */
    protected final void m54262c(String str, boolean z) throws IOException {
        if (z) {
            this.f13918a.writeObjectEntrySeparator(this);
        } else {
            this.f13918a.beforeObjectEntries(this);
        }
        if (this.f14158y) {
            m54249o(str);
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        m54249o(str);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    /* renamed from: b */
    protected final void m54266b(AbstractC4813i iVar, boolean z) throws IOException {
        if (z) {
            this.f13918a.writeObjectEntrySeparator(this);
        } else {
            this.f13918a.beforeObjectEntries(this);
        }
        char[] asQuotedChars = iVar.asQuotedChars();
        if (this.f14158y) {
            mo52615b(asQuotedChars, 0, asQuotedChars.length);
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        mo52615b(asQuotedChars, 0, asQuotedChars.length);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52619b(String str) throws IOException {
        mo54252k("write a string");
        if (str == null) {
            m54278C();
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        m54249o(str);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53996a(Reader reader, int i) throws IOException {
        mo54252k("write a string");
        if (reader == null) {
            m54812j("null reader");
        }
        int i2 = i >= 0 ? i : Integer.MAX_VALUE;
        char[] E = m54276E();
        if (this.f14246F + i >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i3 = this.f14246F;
        this.f14246F = i3 + 1;
        cArr[i3] = this.f14243C;
        while (i2 > 0) {
            int read = reader.read(E, 0, Math.min(i2, E.length));
            if (read <= 0) {
                break;
            }
            if (this.f14246F + i >= this.f14247G) {
                m54279B();
            }
            m54261d(E, 0, read);
            i2 -= read;
        }
        if (this.f14246F + i >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i4 = this.f14246F;
        this.f14246F = i4 + 1;
        cArr2[i4] = this.f14243C;
        if (i2 > 0 && i >= 0) {
            m54812j("Didn't read enough from reader");
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52629a(char[] cArr, int i, int i2) throws IOException {
        mo54252k("write a string");
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i3 = this.f14246F;
        this.f14246F = i3 + 1;
        cArr2[i3] = this.f14243C;
        m54261d(cArr, i, i2);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr3 = this.f14244D;
        int i4 = this.f14246F;
        this.f14246F = i4 + 1;
        cArr3[i4] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52612c(AbstractC4813i iVar) throws IOException {
        mo54252k("write a string");
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        char[] asQuotedChars = iVar.asQuotedChars();
        int length = asQuotedChars.length;
        if (length < 32) {
            if (length > this.f14247G - this.f14246F) {
                m54279B();
            }
            System.arraycopy(asQuotedChars, 0, this.f14244D, this.f14246F, length);
            this.f14246F += length;
        } else {
            m54279B();
            this.f14242B.write(asQuotedChars, 0, length);
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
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
        int length = str.length();
        int i = this.f14247G - this.f14246F;
        if (i == 0) {
            m54279B();
            i = this.f14247G - this.f14246F;
        }
        if (i >= length) {
            str.getChars(0, length, this.f14244D, this.f14246F);
            this.f14246F += length;
            return;
        }
        m54251m(str);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52636a(String str, int i, int i2) throws IOException {
        int i3 = this.f14247G - this.f14246F;
        if (i3 < i2) {
            m54279B();
            i3 = this.f14247G - this.f14246F;
        }
        if (i3 >= i2) {
            str.getChars(i, i + i2, this.f14244D, this.f14246F);
            this.f14246F += i2;
            return;
        }
        m54251m(str.substring(i, i2 + i));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        mo52610c(iVar.getValue());
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52615b(char[] cArr, int i, int i2) throws IOException {
        if (i2 < 32) {
            if (i2 > this.f14247G - this.f14246F) {
                m54279B();
            }
            System.arraycopy(cArr, i, this.f14244D, this.f14246F, i2);
            this.f14246F += i2;
            return;
        }
        m54279B();
        this.f14242B.write(cArr, i, i2);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52654a(char c) throws IOException {
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = c;
    }

    /* renamed from: m */
    private void m54251m(String str) throws IOException {
        int i = this.f14247G;
        int i2 = this.f14246F;
        int i3 = i - i2;
        str.getChars(0, i3, this.f14244D, i2);
        this.f14246F += i3;
        m54279B();
        int length = str.length() - i3;
        while (true) {
            int i4 = this.f14247G;
            if (length > i4) {
                int i5 = i3 + i4;
                str.getChars(i3, i5, this.f14244D, 0);
                this.f14245E = 0;
                this.f14246F = i4;
                m54279B();
                length -= i4;
                i3 = i5;
            } else {
                str.getChars(i3, i3 + length, this.f14244D, 0);
                this.f14245E = 0;
                this.f14246F = length;
                return;
            }
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        mo54252k("write a binary value");
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i3 = this.f14246F;
        this.f14246F = i3 + 1;
        cArr[i3] = this.f14243C;
        m54267b(base64Variant, bArr, i, i2 + i);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i4 = this.f14246F;
        this.f14246F = i4 + 1;
        cArr2[i4] = this.f14243C;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException, JsonGenerationException {
        mo54252k("write a binary value");
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr[i2] = this.f14243C;
        byte[] g = this.f14153t.m54097g();
        try {
            if (i < 0) {
                i = m54274a(base64Variant, inputStream, g);
            } else {
                int a = m54273a(base64Variant, inputStream, g, i);
                if (a > 0) {
                    m54812j("Too few bytes available: missing " + a + " bytes (out of " + i + ")");
                }
            }
            this.f14153t.m54104c(g);
            if (this.f14246F >= this.f14247G) {
                m54279B();
            }
            char[] cArr2 = this.f14244D;
            int i3 = this.f14246F;
            this.f14246F = i3 + 1;
            cArr2[i3] = this.f14243C;
            return i;
        } catch (Throwable th) {
            this.f14153t.m54104c(g);
            throw th;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52632a(short s) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54264b(s);
            return;
        }
        if (this.f14246F + 6 >= this.f14247G) {
            m54279B();
        }
        this.f14246F = C4820g.m54064a((int) s, this.f14244D, this.f14246F);
    }

    /* renamed from: b */
    private void m54264b(short s) throws IOException {
        if (this.f14246F + 8 >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        this.f14246F = C4820g.m54064a((int) s, cArr, this.f14246F);
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52608d(int i) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54260e(i);
            return;
        }
        if (this.f14246F + 11 >= this.f14247G) {
            m54279B();
        }
        this.f14246F = C4820g.m54064a(i, this.f14244D, this.f14246F);
    }

    /* renamed from: e */
    private void m54260e(int i) throws IOException {
        if (this.f14246F + 13 >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr[i2] = this.f14243C;
        this.f14246F = C4820g.m54064a(i, cArr, this.f14246F);
        char[] cArr2 = this.f14244D;
        int i3 = this.f14246F;
        this.f14246F = i3 + 1;
        cArr2[i3] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52627b(long j) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54263c(j);
            return;
        }
        if (this.f14246F + 21 >= this.f14247G) {
            m54279B();
        }
        this.f14246F = C4820g.m54061a(j, this.f14244D, this.f14246F);
    }

    /* renamed from: c */
    private void m54263c(long j) throws IOException {
        if (this.f14246F + 23 >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        this.f14246F = C4820g.m54061a(j, cArr, this.f14246F);
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52633a(BigInteger bigInteger) throws IOException {
        mo54252k("write a number");
        if (bigInteger == null) {
            m54278C();
        } else if (this.f13955p) {
            m54250n(bigInteger.toString());
        } else {
            mo52610c(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52653a(double d) throws IOException {
        if (this.f13955p || (mo52614c(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS) && (Double.isNaN(d) || Double.isInfinite(d)))) {
            mo52619b(String.valueOf(d));
            return;
        }
        mo54252k("write a number");
        mo52610c(String.valueOf(d));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52652a(float f) throws IOException {
        if (this.f13955p || (mo52614c(JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS) && (Float.isNaN(f) || Float.isInfinite(f)))) {
            mo52619b(String.valueOf(f));
            return;
        }
        mo54252k("write a number");
        mo52610c(String.valueOf(f));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52634a(BigDecimal bigDecimal) throws IOException {
        mo54252k("write a number");
        if (bigDecimal == null) {
            m54278C();
        } else if (this.f13955p) {
            m54250n(m54785b(bigDecimal));
        } else {
            mo52610c(m54785b(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo52602e(String str) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54250n(str);
        } else {
            mo52610c(str);
        }
    }

    /* renamed from: n */
    private void m54250n(String str) throws IOException {
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = this.f14243C;
        mo52610c(str);
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr2 = this.f14244D;
        int i2 = this.f14246F;
        this.f14246F = i2 + 1;
        cArr2[i2] = this.f14243C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52631a(boolean z) throws IOException {
        int i;
        mo54252k("write a boolean value");
        if (this.f14246F + 5 >= this.f14247G) {
            m54279B();
        }
        int i2 = this.f14246F;
        char[] cArr = this.f14244D;
        if (z) {
            cArr[i2] = 't';
            int i3 = i2 + 1;
            cArr[i3] = 'r';
            int i4 = i3 + 1;
            cArr[i4] = 'u';
            i = i4 + 1;
            cArr[i] = 'e';
        } else {
            cArr[i2] = 'f';
            int i5 = i2 + 1;
            cArr[i5] = 'a';
            int i6 = i5 + 1;
            cArr[i6] = 'l';
            int i7 = i6 + 1;
            cArr[i7] = 's';
            i = i7 + 1;
            cArr[i] = 'e';
        }
        this.f14246F = i + 1;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: u */
    public void mo52591u() throws IOException {
        mo54252k("write a null");
        m54278C();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a
    /* renamed from: k */
    protected final void mo54252k(String str) throws IOException {
        char c;
        int u = this.f13956q.m54514u();
        if (this.f13918a != null) {
            m54540b(str, u);
            return;
        }
        if (u == 1) {
            c = ',';
        } else if (u == 2) {
            c = ':';
        } else if (u != 3) {
            if (u == 5) {
                m54538l(str);
                return;
            }
            return;
        } else if (this.f14157x != null) {
            mo52610c(this.f14157x.getValue());
            return;
        } else {
            return;
        }
        if (this.f14246F >= this.f14247G) {
            m54279B();
        }
        char[] cArr = this.f14244D;
        int i = this.f14246F;
        this.f14246F = i + 1;
        cArr[i] = c;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        m54279B();
        if (this.f14242B != null && mo52614c(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            this.f14242B.flush();
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f14244D != null && mo52614c(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
            while (true) {
                AbstractC4795e v = mo52590v();
                if (!v.m54244b()) {
                    if (!v.m54241d()) {
                        break;
                    }
                    mo52592t();
                } else {
                    mo52594r();
                }
            }
        }
        m54279B();
        this.f14245E = 0;
        this.f14246F = 0;
        if (this.f14242B != null) {
            if (this.f14153t.m54106c() || mo52614c(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this.f14242B.close();
            } else if (mo52614c(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this.f14242B.flush();
            }
        }
        mo54246z();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a
    /* renamed from: z */
    protected void mo54246z() {
        char[] cArr = this.f14244D;
        if (cArr != null) {
            this.f14244D = null;
            this.f14153t.m54107b(cArr);
        }
        char[] cArr2 = this.f14250J;
        if (cArr2 != null) {
            this.f14250J = null;
            this.f14153t.m54103c(cArr2);
        }
    }

    /* renamed from: o */
    private void m54249o(String str) throws IOException {
        int length = str.length();
        int i = this.f14247G;
        if (length > i) {
            m54247p(str);
            return;
        }
        if (this.f14246F + length > i) {
            m54279B();
        }
        str.getChars(0, length, this.f14244D, this.f14246F);
        if (this.f14156w != null) {
            m54254h(length);
        } else if (this.f14155v != 0) {
            m54259e(length, this.f14155v);
        } else {
            m54257f(length);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0019, code lost:
        if (r3 <= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
        r6.f14242B.write(r2, r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        r2 = r6.f14244D;
        r3 = r6.f14246F;
        r6.f14246F = r3 + 1;
        r2 = r2[r3];
        m54275a(r2, r7[r2]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
        r4 = r6.f14245E;
        r3 = r3 - r4;
     */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54257f(int r7) throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6.f14246F
            int r0 = r0 + r7
            int[] r7 = r6.f14154u
            int r1 = r7.length
        L6:
            int r2 = r6.f14246F
            if (r2 >= r0) goto L38
        La:
            char[] r2 = r6.f14244D
            int r3 = r6.f14246F
            char r4 = r2[r3]
            if (r4 >= r1) goto L30
            r4 = r7[r4]
            if (r4 == 0) goto L30
            int r4 = r6.f14245E
            int r3 = r3 - r4
            if (r3 <= 0) goto L20
            java.io.Writer r5 = r6.f14242B
            r5.write(r2, r4, r3)
        L20:
            char[] r2 = r6.f14244D
            int r3 = r6.f14246F
            int r4 = r3 + 1
            r6.f14246F = r4
            char r2 = r2[r3]
            r3 = r7[r2]
            r6.m54275a(r2, r3)
            goto L6
        L30:
            int r2 = r6.f14246F
            int r2 = r2 + 1
            r6.f14246F = r2
            if (r2 < r0) goto La
        L38:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54257f(int):void");
    }

    /* renamed from: p */
    private void m54247p(String str) throws IOException {
        m54279B();
        int length = str.length();
        int i = 0;
        while (true) {
            int i2 = this.f14247G;
            if (i + i2 > length) {
                i2 = length - i;
            }
            int i3 = i + i2;
            str.getChars(i, i3, this.f14244D, 0);
            if (this.f14156w != null) {
                m54253i(i2);
            } else if (this.f14155v != 0) {
                m54256f(i2, this.f14155v);
            } else {
                m54255g(i2);
            }
            if (i3 < length) {
                i = i3;
            } else {
                return;
            }
        }
    }

    /* renamed from: g */
    private void m54255g(int i) throws IOException {
        char c;
        int[] iArr = this.f14154u;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            do {
                c = this.f14244D[i2];
                if (c < length && iArr[c] != 0) {
                    break;
                }
                i2++;
            } while (i2 < i);
            int i4 = i2 - i3;
            if (i4 > 0) {
                this.f14242B.write(this.f14244D, i3, i4);
                if (i2 >= i) {
                    return;
                }
            }
            i2++;
            i3 = m54270a(this.f14244D, i2, i, c, iArr[c]);
        }
    }

    /* renamed from: d */
    private void m54261d(char[] cArr, int i, int i2) throws IOException {
        if (this.f14156w != null) {
            m54258e(cArr, i, i2);
        } else if (this.f14155v != 0) {
            m54269a(cArr, i, i2, this.f14155v);
        } else {
            int i3 = i2 + i;
            int[] iArr = this.f14154u;
            int length = iArr.length;
            while (i < i3) {
                int i4 = i;
                do {
                    char c = cArr[i4];
                    if (c < length && iArr[c] != 0) {
                        break;
                    }
                    i4++;
                } while (i4 < i3);
                int i5 = i4 - i;
                if (i5 < 32) {
                    if (this.f14246F + i5 > this.f14247G) {
                        m54279B();
                    }
                    if (i5 > 0) {
                        System.arraycopy(cArr, i, this.f14244D, this.f14246F, i5);
                        this.f14246F += i5;
                    }
                } else {
                    m54279B();
                    this.f14242B.write(cArr, i, i5);
                }
                if (i4 < i3) {
                    i = i4 + 1;
                    char c2 = cArr[i4];
                    m54268b(c2, iArr[c2]);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        r4 = r8.f14246F;
        r5 = r8.f14245E;
        r4 = r4 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        if (r4 <= 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
        r8.f14242B.write(r8.f14244D, r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        r8.f14246F++;
        m54275a(r2, r3);
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040 A[SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54259e(int r9, int r10) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r8 = this;
            int r0 = r8.f14246F
            int r0 = r0 + r9
            int[] r9 = r8.f14154u
            int r1 = r9.length
            int r2 = r10 + 1
            int r1 = java.lang.Math.min(r1, r2)
        Lc:
            int r2 = r8.f14246F
            if (r2 >= r0) goto L40
        L10:
            char[] r2 = r8.f14244D
            int r3 = r8.f14246F
            char r2 = r2[r3]
            if (r2 >= r1) goto L1d
            r3 = r9[r2]
            if (r3 == 0) goto L38
            goto L20
        L1d:
            if (r2 <= r10) goto L38
            r3 = -1
        L20:
            int r4 = r8.f14246F
            int r5 = r8.f14245E
            int r4 = r4 - r5
            if (r4 <= 0) goto L2e
            java.io.Writer r6 = r8.f14242B
            char[] r7 = r8.f14244D
            r6.write(r7, r5, r4)
        L2e:
            int r4 = r8.f14246F
            int r4 = r4 + 1
            r8.f14246F = r4
            r8.m54275a(r2, r3)
            goto Lc
        L38:
            int r2 = r8.f14246F
            int r2 = r2 + 1
            r8.f14246F = r2
            if (r2 < r0) goto L10
        L40:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54259e(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0021 A[EDGE_INSN: B:24:0x0021->B:12:0x0021 ?: BREAK  , SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54256f(int r13, int r14) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r12 = this;
            int[] r0 = r12.f14154u
            int r1 = r0.length
            int r2 = r14 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
            r3 = 0
            r4 = 0
        Lc:
            if (r2 >= r13) goto L3c
        Le:
            char[] r5 = r12.f14244D
            char r10 = r5[r2]
            if (r10 >= r1) goto L19
            r4 = r0[r10]
            if (r4 == 0) goto L1d
            goto L21
        L19:
            if (r10 <= r14) goto L1d
            r4 = -1
            goto L21
        L1d:
            int r2 = r2 + 1
            if (r2 < r13) goto Le
        L21:
            int r5 = r2 - r3
            if (r5 <= 0) goto L2f
            java.io.Writer r6 = r12.f14242B
            char[] r7 = r12.f14244D
            r6.write(r7, r3, r5)
            if (r2 < r13) goto L2f
            goto L3c
        L2f:
            int r2 = r2 + 1
            char[] r7 = r12.f14244D
            r6 = r12
            r8 = r2
            r9 = r13
            r11 = r4
            int r3 = r6.m54270a(r7, r8, r9, r10, r11)
            goto Lc
        L3c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54256f(int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0020 A[EDGE_INSN: B:28:0x0020->B:13:0x0020 ?: BREAK  , SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54269a(char[] r9, int r10, int r11, int r12) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r8 = this;
            int r11 = r11 + r10
            int[] r0 = r8.f14154u
            int r1 = r0.length
            int r2 = r12 + 1
            int r1 = java.lang.Math.min(r1, r2)
            r2 = 0
        Lb:
            if (r10 >= r11) goto L51
            r3 = r2
            r2 = r10
        Lf:
            char r4 = r9[r2]
            if (r4 >= r1) goto L18
            r3 = r0[r4]
            if (r3 == 0) goto L1c
            goto L20
        L18:
            if (r4 <= r12) goto L1c
            r3 = -1
            goto L20
        L1c:
            int r2 = r2 + 1
            if (r2 < r11) goto Lf
        L20:
            int r5 = r2 - r10
            r6 = 32
            if (r5 >= r6) goto L3f
            int r6 = r8.f14246F
            int r6 = r6 + r5
            int r7 = r8.f14247G
            if (r6 <= r7) goto L30
            r8.m54279B()
        L30:
            if (r5 <= 0) goto L47
            char[] r6 = r8.f14244D
            int r7 = r8.f14246F
            java.lang.System.arraycopy(r9, r10, r6, r7, r5)
            int r10 = r8.f14246F
            int r10 = r10 + r5
            r8.f14246F = r10
            goto L47
        L3f:
            r8.m54279B()
            java.io.Writer r6 = r8.f14242B
            r6.write(r9, r10, r5)
        L47:
            if (r2 < r11) goto L4a
            goto L51
        L4a:
            int r10 = r2 + 1
            r8.m54268b(r4, r3)
            r2 = r3
            goto Lb
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54269a(char[], int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055 A[SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54254h(int r12) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r11 = this;
            int r0 = r11.f14246F
            int r0 = r0 + r12
            int[] r12 = r11.f14154u
            int r1 = r11.f14155v
            r2 = 1
            if (r1 >= r2) goto Le
            r1 = 65535(0xffff, float:9.1834E-41)
            goto L10
        Le:
            int r1 = r11.f14155v
        L10:
            int r3 = r12.length
            int r4 = r1 + 1
            int r3 = java.lang.Math.min(r3, r4)
            com.fasterxml.jackson.core.io.CharacterEscapes r4 = r11.f14156w
        L19:
            int r5 = r11.f14246F
            if (r5 >= r0) goto L55
        L1d:
            char[] r5 = r11.f14244D
            int r6 = r11.f14246F
            char r5 = r5[r6]
            if (r5 >= r3) goto L2a
            r6 = r12[r5]
            if (r6 == 0) goto L4e
            goto L37
        L2a:
            if (r5 <= r1) goto L2e
            r6 = -1
            goto L37
        L2e:
            com.fasterxml.jackson.core.i r6 = r4.getEscapeSequence(r5)
            r11.f14249I = r6
            if (r6 == 0) goto L4e
            r6 = -2
        L37:
            int r7 = r11.f14246F
            int r8 = r11.f14245E
            int r7 = r7 - r8
            if (r7 <= 0) goto L45
            java.io.Writer r9 = r11.f14242B
            char[] r10 = r11.f14244D
            r9.write(r10, r8, r7)
        L45:
            int r7 = r11.f14246F
            int r7 = r7 + r2
            r11.f14246F = r7
            r11.m54275a(r5, r6)
            goto L19
        L4e:
            int r5 = r11.f14246F
            int r5 = r5 + r2
            r11.f14246F = r5
            if (r5 < r0) goto L1d
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54254h(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0038 A[EDGE_INSN: B:31:0x0038->B:19:0x0038 ?: BREAK  , SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54253i(int r15) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r14 = this;
            int[] r0 = r14.f14154u
            int r1 = r14.f14155v
            r2 = 1
            if (r1 >= r2) goto Lb
            r1 = 65535(0xffff, float:9.1834E-41)
            goto Ld
        Lb:
            int r1 = r14.f14155v
        Ld:
            int r2 = r0.length
            int r3 = r1 + 1
            int r2 = java.lang.Math.min(r2, r3)
            com.fasterxml.jackson.core.io.CharacterEscapes r3 = r14.f14156w
            r4 = 0
            r5 = 0
            r6 = 0
        L19:
            if (r4 >= r15) goto L53
        L1b:
            char[] r7 = r14.f14244D
            char r12 = r7[r4]
            if (r12 >= r2) goto L26
            r6 = r0[r12]
            if (r6 == 0) goto L34
            goto L38
        L26:
            if (r12 <= r1) goto L2a
            r6 = -1
            goto L38
        L2a:
            com.fasterxml.jackson.core.i r7 = r3.getEscapeSequence(r12)
            r14.f14249I = r7
            if (r7 == 0) goto L34
            r6 = -2
            goto L38
        L34:
            int r4 = r4 + 1
            if (r4 < r15) goto L1b
        L38:
            int r7 = r4 - r5
            if (r7 <= 0) goto L46
            java.io.Writer r8 = r14.f14242B
            char[] r9 = r14.f14244D
            r8.write(r9, r5, r7)
            if (r4 < r15) goto L46
            goto L53
        L46:
            int r4 = r4 + 1
            char[] r9 = r14.f14244D
            r8 = r14
            r10 = r4
            r11 = r15
            r13 = r6
            int r5 = r8.m54270a(r9, r10, r11, r12, r13)
            goto L19
        L53:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54253i(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0037 A[EDGE_INSN: B:34:0x0037->B:20:0x0037 ?: BREAK  , SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54258e(char[] r11, int r12, int r13) throws java.io.IOException, com.fasterxml.jackson.core.JsonGenerationException {
        /*
            r10 = this;
            int r13 = r13 + r12
            int[] r0 = r10.f14154u
            int r1 = r10.f14155v
            r2 = 1
            if (r1 >= r2) goto Lc
            r1 = 65535(0xffff, float:9.1834E-41)
            goto Le
        Lc:
            int r1 = r10.f14155v
        Le:
            int r2 = r0.length
            int r3 = r1 + 1
            int r2 = java.lang.Math.min(r2, r3)
            com.fasterxml.jackson.core.io.CharacterEscapes r3 = r10.f14156w
            r4 = 0
        L18:
            if (r12 >= r13) goto L68
            r5 = r4
            r4 = r12
        L1c:
            char r6 = r11[r4]
            if (r6 >= r2) goto L25
            r5 = r0[r6]
            if (r5 == 0) goto L33
            goto L37
        L25:
            if (r6 <= r1) goto L29
            r5 = -1
            goto L37
        L29:
            com.fasterxml.jackson.core.i r7 = r3.getEscapeSequence(r6)
            r10.f14249I = r7
            if (r7 == 0) goto L33
            r5 = -2
            goto L37
        L33:
            int r4 = r4 + 1
            if (r4 < r13) goto L1c
        L37:
            int r7 = r4 - r12
            r8 = 32
            if (r7 >= r8) goto L56
            int r8 = r10.f14246F
            int r8 = r8 + r7
            int r9 = r10.f14247G
            if (r8 <= r9) goto L47
            r10.m54279B()
        L47:
            if (r7 <= 0) goto L5e
            char[] r8 = r10.f14244D
            int r9 = r10.f14246F
            java.lang.System.arraycopy(r11, r12, r8, r9, r7)
            int r12 = r10.f14246F
            int r12 = r12 + r7
            r10.f14246F = r12
            goto L5e
        L56:
            r10.m54279B()
            java.io.Writer r8 = r10.f14242B
            r8.write(r11, r12, r7)
        L5e:
            if (r4 < r13) goto L61
            goto L68
        L61:
            int r12 = r4 + 1
            r10.m54268b(r6, r5)
            r4 = r5
            goto L18
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4794k.m54258e(char[], int, int):void");
    }

    /* renamed from: b */
    protected final void m54267b(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        int i3 = i2 - 3;
        int i4 = this.f14247G - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        while (i <= i3) {
            if (this.f14246F > i4) {
                m54279B();
            }
            int i5 = i + 1;
            int i6 = i5 + 1;
            int i7 = ((bArr[i] << 8) | (bArr[i5] & 255)) << 8;
            i = i6 + 1;
            this.f14246F = base64Variant.encodeBase64Chunk(i7 | (bArr[i6] & 255), this.f14244D, this.f14246F);
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this.f14244D;
                int i8 = this.f14246F;
                this.f14246F = i8 + 1;
                cArr[i8] = '\\';
                int i9 = this.f14246F;
                this.f14246F = i9 + 1;
                cArr[i9] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        int i10 = i2 - i;
        if (i10 > 0) {
            if (this.f14246F > i4) {
                m54279B();
            }
            int i11 = i + 1;
            int i12 = bArr[i] << C16075n.f50007n;
            if (i10 == 2) {
                i12 |= (bArr[i11] & 255) << 8;
            }
            this.f14246F = base64Variant.encodeBase64Partial(i12, i10, this.f14244D, this.f14246F);
        }
    }

    /* renamed from: a */
    protected final int m54273a(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i) throws IOException, JsonGenerationException {
        int a;
        int i2 = this.f14247G - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i3 = -3;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i <= 2) {
                break;
            }
            if (i4 > i3) {
                int a2 = m54271a(inputStream, bArr, i4, i5, i);
                if (a2 < 3) {
                    i5 = a2;
                    i4 = 0;
                    break;
                }
                i3 = a2 - 3;
                i5 = a2;
                i4 = 0;
            }
            if (this.f14246F > i2) {
                m54279B();
            }
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            i -= 3;
            this.f14246F = base64Variant.encodeBase64Chunk((((bArr[i6] & 255) | (bArr[i4] << 8)) << 8) | (bArr[i7] & 255), this.f14244D, this.f14246F);
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this.f14244D;
                int i8 = this.f14246F;
                this.f14246F = i8 + 1;
                cArr[i8] = '\\';
                int i9 = this.f14246F;
                this.f14246F = i9 + 1;
                cArr[i9] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i <= 0 || (a = m54271a(inputStream, bArr, i4, i5, i)) <= 0) {
            return i;
        }
        if (this.f14246F > i2) {
            m54279B();
        }
        int i10 = bArr[0] << C16075n.f50007n;
        int i11 = 1;
        if (1 < a) {
            i10 |= (bArr[1] & 255) << 8;
            i11 = 2;
        }
        this.f14246F = base64Variant.encodeBase64Partial(i10, i11, this.f14244D, this.f14246F);
        return i - i11;
    }

    /* renamed from: a */
    protected final int m54274a(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException, JsonGenerationException {
        int a;
        int i = this.f14247G - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i2 = -3;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 > i2) {
                a = m54271a(inputStream, bArr, i4, i5, bArr.length);
                if (a < 3) {
                    break;
                }
                i2 = a - 3;
                i5 = a;
                i4 = 0;
            }
            if (this.f14246F > i) {
                m54279B();
            }
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            i3 += 3;
            this.f14246F = base64Variant.encodeBase64Chunk((((bArr[i6] & 255) | (bArr[i4] << 8)) << 8) | (bArr[i7] & 255), this.f14244D, this.f14246F);
            maxLineLength--;
            if (maxLineLength <= 0) {
                char[] cArr = this.f14244D;
                int i8 = this.f14246F;
                this.f14246F = i8 + 1;
                cArr[i8] = '\\';
                int i9 = this.f14246F;
                this.f14246F = i9 + 1;
                cArr[i9] = 'n';
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (a <= 0) {
            return i3;
        }
        if (this.f14246F > i) {
            m54279B();
        }
        int i10 = bArr[0] << C16075n.f50007n;
        int i11 = 1;
        if (1 < a) {
            i10 |= (bArr[1] & 255) << 8;
            i11 = 2;
        }
        int i12 = i3 + i11;
        this.f14246F = base64Variant.encodeBase64Partial(i10, i11, this.f14244D, this.f14246F);
        return i12;
    }

    /* renamed from: a */
    private int m54271a(InputStream inputStream, byte[] bArr, int i, int i2, int i3) throws IOException {
        int i4 = 0;
        while (i < i2) {
            i4++;
            i++;
            bArr[i4] = bArr[i];
        }
        int min = Math.min(i3, bArr.length);
        do {
            int i5 = min - i4;
            if (i5 == 0) {
                break;
            }
            int read = inputStream.read(bArr, i4, i5);
            if (read < 0) {
                return i4;
            }
            i4 += read;
        } while (i4 < 3);
        return i4;
    }

    /* renamed from: C */
    private final void m54278C() throws IOException {
        if (this.f14246F + 4 >= this.f14247G) {
            m54279B();
        }
        int i = this.f14246F;
        char[] cArr = this.f14244D;
        cArr[i] = 'n';
        int i2 = i + 1;
        cArr[i2] = 'u';
        int i3 = i2 + 1;
        cArr[i3] = 'l';
        int i4 = i3 + 1;
        cArr[i4] = 'l';
        this.f14246F = i4 + 1;
    }

    /* renamed from: a */
    private void m54275a(char c, int i) throws IOException, JsonGenerationException {
        String str;
        int i2;
        if (i >= 0) {
            int i3 = this.f14246F;
            if (i3 >= 2) {
                int i4 = i3 - 2;
                this.f14245E = i4;
                char[] cArr = this.f14244D;
                cArr[i4] = '\\';
                cArr[i4 + 1] = (char) i;
                return;
            }
            char[] cArr2 = this.f14248H;
            if (cArr2 == null) {
                cArr2 = m54277D();
            }
            this.f14245E = this.f14246F;
            cArr2[1] = (char) i;
            this.f14242B.write(cArr2, 0, 2);
        } else if (i != -2) {
            int i5 = this.f14246F;
            if (i5 >= 6) {
                char[] cArr3 = this.f14244D;
                int i6 = i5 - 6;
                this.f14245E = i6;
                cArr3[i6] = '\\';
                int i7 = i6 + 1;
                cArr3[i7] = 'u';
                if (c > 255) {
                    int i8 = (c >> '\b') & 255;
                    int i9 = i7 + 1;
                    char[] cArr4 = f14240A;
                    cArr3[i9] = cArr4[i8 >> 4];
                    i2 = i9 + 1;
                    cArr3[i2] = cArr4[i8 & 15];
                    c = (char) (c & 255);
                } else {
                    int i10 = i7 + 1;
                    cArr3[i10] = '0';
                    i2 = i10 + 1;
                    cArr3[i2] = '0';
                }
                int i11 = i2 + 1;
                char[] cArr5 = f14240A;
                cArr3[i11] = cArr5[c >> 4];
                cArr3[i11 + 1] = cArr5[c & 15];
                return;
            }
            char[] cArr6 = this.f14248H;
            if (cArr6 == null) {
                cArr6 = m54277D();
            }
            this.f14245E = this.f14246F;
            if (c > 255) {
                int i12 = (c >> '\b') & 255;
                int i13 = c & 255;
                char[] cArr7 = f14240A;
                cArr6[10] = cArr7[i12 >> 4];
                cArr6[11] = cArr7[i12 & 15];
                cArr6[12] = cArr7[i13 >> 4];
                cArr6[13] = cArr7[i13 & 15];
                this.f14242B.write(cArr6, 8, 6);
                return;
            }
            char[] cArr8 = f14240A;
            cArr6[6] = cArr8[c >> 4];
            cArr6[7] = cArr8[c & 15];
            this.f14242B.write(cArr6, 2, 6);
        } else {
            AbstractC4813i iVar = this.f14249I;
            if (iVar == null) {
                str = this.f14156w.getEscapeSequence(c).getValue();
            } else {
                str = iVar.getValue();
                this.f14249I = null;
            }
            int length = str.length();
            int i14 = this.f14246F;
            if (i14 >= length) {
                int i15 = i14 - length;
                this.f14245E = i15;
                str.getChars(0, length, this.f14244D, i15);
                return;
            }
            this.f14245E = i14;
            this.f14242B.write(str);
        }
    }

    /* renamed from: a */
    private int m54270a(char[] cArr, int i, int i2, char c, int i3) throws IOException, JsonGenerationException {
        String str;
        int i4;
        if (i3 >= 0) {
            if (i <= 1 || i >= i2) {
                char[] cArr2 = this.f14248H;
                if (cArr2 == null) {
                    cArr2 = m54277D();
                }
                cArr2[1] = (char) i3;
                this.f14242B.write(cArr2, 0, 2);
                return i;
            }
            int i5 = i - 2;
            cArr[i5] = '\\';
            cArr[i5 + 1] = (char) i3;
            return i5;
        } else if (i3 == -2) {
            AbstractC4813i iVar = this.f14249I;
            if (iVar == null) {
                str = this.f14156w.getEscapeSequence(c).getValue();
            } else {
                str = iVar.getValue();
                this.f14249I = null;
            }
            int length = str.length();
            if (i < length || i >= i2) {
                this.f14242B.write(str);
                return i;
            }
            int i6 = i - length;
            str.getChars(0, length, cArr, i6);
            return i6;
        } else if (i <= 5 || i >= i2) {
            char[] cArr3 = this.f14248H;
            if (cArr3 == null) {
                cArr3 = m54277D();
            }
            this.f14245E = this.f14246F;
            if (c > 255) {
                int i7 = (c >> '\b') & 255;
                int i8 = c & 255;
                char[] cArr4 = f14240A;
                cArr3[10] = cArr4[i7 >> 4];
                cArr3[11] = cArr4[i7 & 15];
                cArr3[12] = cArr4[i8 >> 4];
                cArr3[13] = cArr4[i8 & 15];
                this.f14242B.write(cArr3, 8, 6);
                return i;
            }
            char[] cArr5 = f14240A;
            cArr3[6] = cArr5[c >> 4];
            cArr3[7] = cArr5[c & 15];
            this.f14242B.write(cArr3, 2, 6);
            return i;
        } else {
            int i9 = i - 6;
            int i10 = i9 + 1;
            cArr[i9] = '\\';
            int i11 = i10 + 1;
            cArr[i10] = 'u';
            if (c > 255) {
                int i12 = (c >> '\b') & 255;
                int i13 = i11 + 1;
                char[] cArr6 = f14240A;
                cArr[i11] = cArr6[i12 >> 4];
                i4 = i13 + 1;
                cArr[i13] = cArr6[i12 & 15];
                c = (char) (c & 255);
            } else {
                int i14 = i11 + 1;
                cArr[i11] = '0';
                i4 = i14 + 1;
                cArr[i14] = '0';
            }
            int i15 = i4 + 1;
            char[] cArr7 = f14240A;
            cArr[i4] = cArr7[c >> 4];
            cArr[i15] = cArr7[c & 15];
            return i15 - 5;
        }
    }

    /* renamed from: b */
    private void m54268b(char c, int i) throws IOException, JsonGenerationException {
        String str;
        int i2;
        if (i >= 0) {
            if (this.f14246F + 2 > this.f14247G) {
                m54279B();
            }
            char[] cArr = this.f14244D;
            int i3 = this.f14246F;
            this.f14246F = i3 + 1;
            cArr[i3] = '\\';
            int i4 = this.f14246F;
            this.f14246F = i4 + 1;
            cArr[i4] = (char) i;
        } else if (i != -2) {
            if (this.f14246F + 5 >= this.f14247G) {
                m54279B();
            }
            int i5 = this.f14246F;
            char[] cArr2 = this.f14244D;
            int i6 = i5 + 1;
            cArr2[i5] = '\\';
            int i7 = i6 + 1;
            cArr2[i6] = 'u';
            if (c > 255) {
                int i8 = 255 & (c >> '\b');
                int i9 = i7 + 1;
                char[] cArr3 = f14240A;
                cArr2[i7] = cArr3[i8 >> 4];
                i2 = i9 + 1;
                cArr2[i9] = cArr3[i8 & 15];
                c = (char) (c & 255);
            } else {
                int i10 = i7 + 1;
                cArr2[i7] = '0';
                i2 = i10 + 1;
                cArr2[i10] = '0';
            }
            int i11 = i2 + 1;
            char[] cArr4 = f14240A;
            cArr2[i2] = cArr4[c >> 4];
            cArr2[i11] = cArr4[c & 15];
            this.f14246F = i11 + 1;
        } else {
            AbstractC4813i iVar = this.f14249I;
            if (iVar == null) {
                str = this.f14156w.getEscapeSequence(c).getValue();
            } else {
                str = iVar.getValue();
                this.f14249I = null;
            }
            int length = str.length();
            if (this.f14246F + length > this.f14247G) {
                m54279B();
                if (length > this.f14247G) {
                    this.f14242B.write(str);
                    return;
                }
            }
            str.getChars(0, length, this.f14244D, this.f14246F);
            this.f14246F += length;
        }
    }

    /* renamed from: D */
    private char[] m54277D() {
        char[] cArr = {'\\', 0, '\\', 'u', '0', '0', 0, 0, '\\', 'u'};
        this.f14248H = cArr;
        return cArr;
    }

    /* renamed from: E */
    private char[] m54276E() {
        if (this.f14250J == null) {
            this.f14250J = this.f14153t.m54099e(2000);
        }
        return this.f14250J;
    }

    /* renamed from: B */
    protected void m54279B() throws IOException {
        int i = this.f14246F;
        int i2 = this.f14245E;
        int i3 = i - i2;
        if (i3 > 0) {
            this.f14245E = 0;
            this.f14246F = 0;
            this.f14242B.write(this.f14244D, i2, i3);
        }
    }
}
