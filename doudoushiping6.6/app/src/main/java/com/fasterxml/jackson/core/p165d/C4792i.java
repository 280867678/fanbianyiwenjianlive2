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
import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import com.umeng.commonsdk.proguard.C16075n;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.math.BigDecimal;
import java.math.BigInteger;

/* renamed from: com.fasterxml.jackson.core.d.i */
/* loaded from: classes3.dex */
public class C4792i extends AbstractC4786c {

    /* renamed from: K */
    private static final byte f14202K = 48;

    /* renamed from: L */
    private static final byte f14203L = 91;

    /* renamed from: M */
    private static final byte f14204M = 93;

    /* renamed from: N */
    private static final byte f14205N = 123;

    /* renamed from: O */
    private static final byte f14206O = 125;

    /* renamed from: P */
    private static final byte f14207P = 92;

    /* renamed from: Q */
    private static final byte f14208Q = 44;

    /* renamed from: R */
    private static final byte f14209R = 58;

    /* renamed from: S */
    private static final int f14210S = 512;

    /* renamed from: A */
    protected byte f14215A;

    /* renamed from: B */
    protected byte[] f14216B;

    /* renamed from: C */
    protected int f14217C;

    /* renamed from: D */
    protected final int f14218D;

    /* renamed from: E */
    protected final int f14219E;

    /* renamed from: F */
    protected char[] f14220F;

    /* renamed from: G */
    protected final int f14221G;

    /* renamed from: H */
    protected byte[] f14222H;

    /* renamed from: I */
    protected boolean f14223I;

    /* renamed from: z */
    protected final OutputStream f14224z;

    /* renamed from: T */
    private static final byte[] f14211T = C4814a.m54120i();

    /* renamed from: J */
    private static final byte f14201J = 117;

    /* renamed from: U */
    private static final byte[] f14212U = {110, f14201J, 108, 108};

    /* renamed from: V */
    private static final byte[] f14213V = {116, 114, f14201J, 101};

    /* renamed from: W */
    private static final byte[] f14214W = {102, 97, 108, 115, 101};

    public C4792i(C4816c cVar, int i, AbstractC4811g gVar, OutputStream outputStream) {
        super(cVar, i, gVar);
        this.f14215A = (byte) 34;
        this.f14224z = outputStream;
        this.f14223I = true;
        this.f14216B = cVar.m54098f();
        this.f14218D = this.f14216B.length;
        this.f14219E = this.f14218D >> 3;
        this.f14220F = cVar.m54095i();
        this.f14221G = this.f14220F.length;
        if (mo52614c(JsonGenerator.Feature.ESCAPE_NON_ASCII)) {
            mo53991b(127);
        }
    }

    public C4792i(C4816c cVar, int i, AbstractC4811g gVar, OutputStream outputStream, byte[] bArr, int i2, boolean z) {
        super(cVar, i, gVar);
        this.f14215A = (byte) 34;
        this.f14224z = outputStream;
        this.f14223I = z;
        this.f14217C = i2;
        this.f14216B = bArr;
        this.f14218D = this.f14216B.length;
        this.f14219E = this.f14218D >> 3;
        this.f14220F = cVar.m54095i();
        this.f14221G = this.f14220F.length;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: i */
    public Object mo53982i() {
        return this.f14224z;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: j */
    public int mo53980j() {
        return this.f14217C;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52637a(String str) throws IOException {
        if (this.f13918a != null) {
            m54368m(str);
            return;
        }
        int a = this.f13956q.m54522a(str);
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        if (a == 1) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = f14208Q;
        }
        if (this.f14158y) {
            m54395b(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f14221G) {
            m54395b(str, true);
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
        if (length <= this.f14219E) {
            if (this.f14217C + length > this.f14218D) {
                m54404B();
            }
            m54390d(str, 0, length);
        } else {
            m54391c(str, 0, length);
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr3 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr3[i3] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52621b(AbstractC4813i iVar) throws IOException {
        if (this.f13918a != null) {
            m54380f(iVar);
            return;
        }
        int a = this.f13956q.m54522a(iVar.getValue());
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        if (a == 1) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = f14208Q;
        }
        if (this.f14158y) {
            m54375g(iVar);
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
        int appendQuotedUTF8 = iVar.appendQuotedUTF8(bArr2, this.f14217C);
        if (appendQuotedUTF8 < 0) {
            m54393b(iVar.asQuotedUTF8());
        } else {
            this.f14217C += appendQuotedUTF8;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr3 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr3[i3] = this.f14215A;
    }

    /* renamed from: g */
    private final void m54375g(AbstractC4813i iVar) throws IOException {
        int appendQuotedUTF8 = iVar.appendQuotedUTF8(this.f14216B, this.f14217C);
        if (appendQuotedUTF8 < 0) {
            m54393b(iVar.asQuotedUTF8());
        } else {
            this.f14217C += appendQuotedUTF8;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: q */
    public final void mo52595q() throws IOException {
        mo54252k("start an array");
        this.f13956q = this.f13956q.m54519p();
        if (this.f13918a != null) {
            this.f13918a.writeStartArray(this);
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = f14203L;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: r */
    public final void mo52594r() throws IOException {
        if (!this.f13956q.m54244b()) {
            m54812j("Current context not Array but " + this.f13956q.m54239f());
        }
        if (this.f13918a != null) {
            this.f13918a.writeEndArray(this, this.f13956q.m54238g());
        } else {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = f14204M;
        }
        this.f13956q = this.f13956q.m54516s();
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: s */
    public final void mo52593s() throws IOException {
        mo54252k("start an object");
        this.f13956q = this.f13956q.m54518q();
        if (this.f13918a != null) {
            this.f13918a.writeStartObject(this);
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = f14205N;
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
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = f14205N;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: t */
    public final void mo52592t() throws IOException {
        if (!this.f13956q.m54241d()) {
            m54812j("Current context not Object but " + this.f13956q.m54239f());
        }
        if (this.f13918a != null) {
            this.f13918a.writeEndObject(this, this.f13956q.m54238g());
        } else {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = f14206O;
        }
        this.f13956q = this.f13956q.m54516s();
    }

    /* renamed from: m */
    protected final void m54368m(String str) throws IOException {
        int a = this.f13956q.m54522a(str);
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        if (a == 1) {
            this.f13918a.writeObjectEntrySeparator(this);
        } else {
            this.f13918a.beforeObjectEntries(this);
        }
        if (this.f14158y) {
            m54395b(str, false);
            return;
        }
        int length = str.length();
        if (length > this.f14221G) {
            m54395b(str, true);
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        str.getChars(0, length, this.f14220F, 0);
        if (length <= this.f14219E) {
            if (this.f14217C + length > this.f14218D) {
                m54404B();
            }
            m54372g(this.f14220F, 0, length);
        } else {
            m54377f(this.f14220F, 0, length);
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    /* renamed from: f */
    protected final void m54380f(AbstractC4813i iVar) throws IOException {
        int a = this.f13956q.m54522a(iVar.getValue());
        if (a == 4) {
            m54812j("Can not write a field name, expecting a value");
        }
        if (a == 1) {
            this.f13918a.writeObjectEntrySeparator(this);
        } else {
            this.f13918a.beforeObjectEntries(this);
        }
        boolean z = !this.f14158y;
        if (z) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = this.f14215A;
        }
        m54393b(iVar.asQuotedUTF8());
        if (z) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr2 = this.f14216B;
            int i2 = this.f14217C;
            this.f14217C = i2 + 1;
            bArr2[i2] = this.f14215A;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52619b(String str) throws IOException {
        mo54252k("write a string");
        if (str == null) {
            m54403C();
            return;
        }
        int length = str.length();
        if (length > this.f14219E) {
            m54395b(str, true);
            return;
        }
        if (this.f14217C + length >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        m54390d(str, 0, length);
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo53996a(Reader reader, int i) throws IOException {
        mo54252k("write a string");
        if (reader == null) {
            m54812j("null reader");
        }
        int i2 = i >= 0 ? i : Integer.MAX_VALUE;
        char[] cArr = this.f14220F;
        if (this.f14217C + i >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr[i3] = this.f14215A;
        while (i2 > 0) {
            int read = reader.read(cArr, 0, Math.min(i2, cArr.length));
            if (read <= 0) {
                break;
            }
            if (this.f14217C + i >= this.f14218D) {
                m54404B();
            }
            m54377f(cArr, 0, read);
            i2 -= read;
        }
        if (this.f14217C + i >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr2[i4] = this.f14215A;
        if (i2 > 0 && i >= 0) {
            m54812j("Didn't read enough from reader");
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52629a(char[] cArr, int i, int i2) throws IOException {
        mo54252k("write a string");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr[i3] = this.f14215A;
        if (i2 <= this.f14219E) {
            if (this.f14217C + i2 > this.f14218D) {
                m54404B();
            }
            m54372g(cArr, i, i2);
        } else {
            m54377f(cArr, i, i2);
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr2[i4] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public final void mo52612c(AbstractC4813i iVar) throws IOException {
        mo54252k("write a string");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        int appendQuotedUTF8 = iVar.appendQuotedUTF8(bArr, this.f14217C);
        if (appendQuotedUTF8 < 0) {
            m54393b(iVar.asQuotedUTF8());
        } else {
            this.f14217C += appendQuotedUTF8;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52630a(byte[] bArr, int i, int i2) throws IOException {
        mo54252k("write a string");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr2[i3] = this.f14215A;
        m54389d(bArr, i, i2);
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr3 = this.f14216B;
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr3[i4] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52616b(byte[] bArr, int i, int i2) throws IOException {
        mo54252k("write a string");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr2[i3] = this.f14215A;
        if (i2 <= this.f14219E) {
            m54378f(bArr, i, i2);
        } else {
            m54383e(bArr, i, i2);
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr3 = this.f14216B;
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr3[i4] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: c */
    public void mo52610c(String str) throws IOException {
        int length = str.length();
        char[] cArr = this.f14220F;
        if (length <= cArr.length) {
            str.getChars(0, length, cArr, 0);
            mo52615b(cArr, 0, length);
            return;
        }
        mo52636a(str, 0, length);
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52636a(String str, int i, int i2) throws IOException {
        char c;
        char[] cArr = this.f14220F;
        int length = cArr.length;
        if (i2 <= length) {
            str.getChars(i, i + i2, cArr, 0);
            mo52615b(cArr, 0, i2);
            return;
        }
        int i3 = this.f14218D;
        int min = Math.min(length, (i3 >> 2) + (i3 >> 4));
        int i4 = min * 3;
        while (i2 > 0) {
            int min2 = Math.min(min, i2);
            str.getChars(i, i + min2, cArr, 0);
            if (this.f14217C + i4 > this.f14218D) {
                m54404B();
            }
            if (min2 > 1 && (c = cArr[min2 - 1]) >= 55296 && c <= 56319) {
                min2--;
            }
            m54382e(cArr, 0, min2);
            i += min2;
            i2 -= min2;
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52606d(AbstractC4813i iVar) throws IOException {
        byte[] asUnquotedUTF8 = iVar.asUnquotedUTF8();
        if (asUnquotedUTF8.length > 0) {
            m54393b(asUnquotedUTF8);
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo54385e(AbstractC4813i iVar) throws IOException {
        mo54252k("write a raw (unencoded) value");
        byte[] asUnquotedUTF8 = iVar.asUnquotedUTF8();
        if (asUnquotedUTF8.length > 0) {
            m54393b(asUnquotedUTF8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
        r0 = r6 + 1;
        r6 = r5[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0022, code lost:
        if (r6 >= 2048) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
        r1 = r4.f14216B;
        r2 = r4.f14217C;
        r4.f14217C = r2 + 1;
        r1[r2] = (byte) ((r6 >> 6) | 192);
        r2 = r4.f14217C;
        r4.f14217C = r2 + 1;
        r1[r2] = (byte) ((r6 & '?') | 128);
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
        r6 = m54402a(r6, r5, r0, r7);
     */
    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo52615b(char[] r5, int r6, int r7) throws java.io.IOException {
        /*
            r4 = this;
            int r0 = r7 + r7
            int r0 = r0 + r7
            int r1 = r4.f14217C
            int r1 = r1 + r0
            int r2 = r4.f14218D
            if (r1 <= r2) goto L13
            if (r2 >= r0) goto L10
            r4.m54388d(r5, r6, r7)
            return
        L10:
            r4.m54404B()
        L13:
            int r7 = r7 + r6
        L14:
            if (r6 >= r7) goto L56
        L16:
            char r0 = r5[r6]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L47
            int r0 = r6 + 1
            char r6 = r5[r6]
            r1 = 2048(0x800, float:2.87E-42)
            if (r6 >= r1) goto L42
            byte[] r1 = r4.f14216B
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            int r3 = r6 >> 6
            r3 = r3 | 192(0xc0, float:2.69E-43)
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            r6 = r6 & 63
            r6 = r6 | 128(0x80, float:1.794E-43)
            byte r6 = (byte) r6
            r1[r2] = r6
            r6 = r0
            goto L14
        L42:
            int r6 = r4.m54402a(r6, r5, r0, r7)
            goto L14
        L47:
            byte[] r1 = r4.f14216B
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            byte r0 = (byte) r0
            r1[r2] = r0
            int r6 = r6 + 1
            if (r6 < r7) goto L16
        L56:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4792i.mo52615b(char[], int, int):void");
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52654a(char c) throws IOException {
        if (this.f14217C + 3 >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        if (c <= 127) {
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = (byte) c;
        } else if (c < 2048) {
            int i2 = this.f14217C;
            this.f14217C = i2 + 1;
            bArr[i2] = (byte) ((c >> 6) | 192);
            int i3 = this.f14217C;
            this.f14217C = i3 + 1;
            bArr[i3] = (byte) ((c & '?') | 128);
        } else {
            m54402a(c, (char[]) null, 0, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001e, code lost:
        if (r8 >= 2048) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        r4 = r6.f14217C;
        r6.f14217C = r4 + 1;
        r1[r4] = (byte) ((r8 >> 6) | 192);
        r4 = r6.f14217C;
        r6.f14217C = r4 + 1;
        r1[r4] = (byte) ((r8 & '?') | 128);
        r8 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
        r8 = m54402a(r8, r7, r2, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
        if ((r6.f14217C + 3) < r6.f14218D) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
        m54404B();
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0018, code lost:
        r2 = r8 + 1;
        r8 = r7[r8];
     */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void m54388d(char[] r7, int r8, int r9) throws java.io.IOException {
        /*
            r6 = this;
            int r0 = r6.f14218D
            byte[] r1 = r6.f14216B
            int r9 = r9 + r8
        L5:
            if (r8 >= r9) goto L54
        L7:
            char r2 = r7[r8]
            r3 = 128(0x80, float:1.794E-43)
            if (r2 < r3) goto L40
            int r2 = r6.f14217C
            int r2 = r2 + 3
            int r4 = r6.f14218D
            if (r2 < r4) goto L18
            r6.m54404B()
        L18:
            int r2 = r8 + 1
            char r8 = r7[r8]
            r4 = 2048(0x800, float:2.87E-42)
            if (r8 >= r4) goto L3b
            int r4 = r6.f14217C
            int r5 = r4 + 1
            r6.f14217C = r5
            int r5 = r8 >> 6
            r5 = r5 | 192(0xc0, float:2.69E-43)
            byte r5 = (byte) r5
            r1[r4] = r5
            int r4 = r6.f14217C
            int r5 = r4 + 1
            r6.f14217C = r5
            r8 = r8 & 63
            r8 = r8 | r3
            byte r8 = (byte) r8
            r1[r4] = r8
            r8 = r2
            goto L5
        L3b:
            int r8 = r6.m54402a(r8, r7, r2, r9)
            goto L5
        L40:
            int r3 = r6.f14217C
            if (r3 < r0) goto L47
            r6.m54404B()
        L47:
            int r3 = r6.f14217C
            int r4 = r3 + 1
            r6.f14217C = r4
            byte r2 = (byte) r2
            r1[r3] = r2
            int r8 = r8 + 1
            if (r8 < r9) goto L7
        L54:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4792i.m54388d(char[], int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0008, code lost:
        r0 = r6 + 1;
        r6 = r5[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x000e, code lost:
        if (r6 >= 2048) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
        r1 = r4.f14216B;
        r2 = r4.f14217C;
        r4.f14217C = r2 + 1;
        r1[r2] = (byte) ((r6 >> 6) | 192);
        r2 = r4.f14217C;
        r4.f14217C = r2 + 1;
        r1[r2] = (byte) ((r6 & '?') | 128);
        r6 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002e, code lost:
        r6 = m54402a(r6, r5, r0, r7);
     */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m54382e(char[] r5, int r6, int r7) throws java.io.IOException {
        /*
            r4 = this;
        L0:
            if (r6 >= r7) goto L42
        L2:
            char r0 = r5[r6]
            r1 = 127(0x7f, float:1.78E-43)
            if (r0 <= r1) goto L33
            int r0 = r6 + 1
            char r6 = r5[r6]
            r1 = 2048(0x800, float:2.87E-42)
            if (r6 >= r1) goto L2e
            byte[] r1 = r4.f14216B
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            int r3 = r6 >> 6
            r3 = r3 | 192(0xc0, float:2.69E-43)
            byte r3 = (byte) r3
            r1[r2] = r3
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            r6 = r6 & 63
            r6 = r6 | 128(0x80, float:1.794E-43)
            byte r6 = (byte) r6
            r1[r2] = r6
            r6 = r0
            goto L0
        L2e:
            int r6 = r4.m54402a(r6, r5, r0, r7)
            goto L0
        L33:
            byte[] r1 = r4.f14216B
            int r2 = r4.f14217C
            int r3 = r2 + 1
            r4.f14217C = r3
            byte r0 = (byte) r0
            r1[r2] = r0
            int r6 = r6 + 1
            if (r6 < r7) goto L2
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.core.p165d.C4792i.m54382e(char[], int, int):void");
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52648a(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        mo54252k("write a binary value");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr2[i3] = this.f14215A;
        m54396b(base64Variant, bArr, i, i2 + i);
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr3 = this.f14216B;
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr3[i4] = this.f14215A;
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public int mo52649a(Base64Variant base64Variant, InputStream inputStream, int i) throws IOException, JsonGenerationException {
        mo54252k("write a binary value");
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr[i2] = this.f14215A;
        byte[] g = this.f14153t.m54097g();
        try {
            if (i < 0) {
                i = m54401a(base64Variant, inputStream, g);
            } else {
                int a = m54400a(base64Variant, inputStream, g, i);
                if (a > 0) {
                    m54812j("Too few bytes available: missing " + a + " bytes (out of " + i + ")");
                }
            }
            this.f14153t.m54104c(g);
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr2 = this.f14216B;
            int i3 = this.f14217C;
            this.f14217C = i3 + 1;
            bArr2[i3] = this.f14215A;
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
        if (this.f14217C + 6 >= this.f14218D) {
            m54404B();
        }
        if (this.f13955p) {
            m54394b(s);
        } else {
            this.f14217C = C4820g.m54065a((int) s, this.f14216B, this.f14217C);
        }
    }

    /* renamed from: b */
    private final void m54394b(short s) throws IOException {
        if (this.f14217C + 8 >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        this.f14217C = C4820g.m54065a((int) s, bArr, this.f14217C);
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: d */
    public void mo52608d(int i) throws IOException {
        mo54252k("write a number");
        if (this.f14217C + 11 >= this.f14218D) {
            m54404B();
        }
        if (this.f13955p) {
            m54387e(i);
        } else {
            this.f14217C = C4820g.m54065a(i, this.f14216B, this.f14217C);
        }
    }

    /* renamed from: e */
    private final void m54387e(int i) throws IOException {
        if (this.f14217C + 13 >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr[i2] = this.f14215A;
        this.f14217C = C4820g.m54065a(i, bArr, this.f14217C);
        byte[] bArr2 = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr2[i3] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: b */
    public void mo52627b(long j) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54392c(j);
            return;
        }
        if (this.f14217C + 21 >= this.f14218D) {
            m54404B();
        }
        this.f14217C = C4820g.m54062a(j, this.f14216B, this.f14217C);
    }

    /* renamed from: c */
    private final void m54392c(long j) throws IOException {
        if (this.f14217C + 23 >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        this.f14217C = C4820g.m54062a(j, bArr, this.f14217C);
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52633a(BigInteger bigInteger) throws IOException {
        mo54252k("write a number");
        if (bigInteger == null) {
            m54403C();
        } else if (this.f13955p) {
            m54367n(bigInteger.toString());
        } else {
            mo52610c(bigInteger.toString());
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52653a(double d) throws IOException {
        if (this.f13955p || ((Double.isNaN(d) || Double.isInfinite(d)) && JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f13954o))) {
            mo52619b(String.valueOf(d));
            return;
        }
        mo54252k("write a number");
        mo52610c(String.valueOf(d));
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52652a(float f) throws IOException {
        if (this.f13955p || ((Float.isNaN(f) || Float.isInfinite(f)) && JsonGenerator.Feature.QUOTE_NON_NUMERIC_NUMBERS.enabledIn(this.f13954o))) {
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
            m54403C();
        } else if (this.f13955p) {
            m54367n(m54785b(bigDecimal));
        } else {
            mo52610c(m54785b(bigDecimal));
        }
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: e */
    public void mo52602e(String str) throws IOException {
        mo54252k("write a number");
        if (this.f13955p) {
            m54367n(str);
        } else {
            mo52610c(str);
        }
    }

    /* renamed from: n */
    private final void m54367n(String str) throws IOException {
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = this.f14215A;
        mo52610c(str);
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr2 = this.f14216B;
        int i2 = this.f14217C;
        this.f14217C = i2 + 1;
        bArr2[i2] = this.f14215A;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: a */
    public void mo52631a(boolean z) throws IOException {
        mo54252k("write a boolean value");
        if (this.f14217C + 5 >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = z ? f14213V : f14214W;
        int length = bArr.length;
        System.arraycopy(bArr, 0, this.f14216B, this.f14217C, length);
        this.f14217C += length;
    }

    @Override // com.fasterxml.jackson.core.JsonGenerator
    /* renamed from: u */
    public void mo52591u() throws IOException {
        mo54252k("write a null");
        m54403C();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a
    /* renamed from: k */
    protected final void mo54252k(String str) throws IOException {
        byte b;
        int u = this.f13956q.m54514u();
        if (this.f13918a != null) {
            m54540b(str, u);
            return;
        }
        if (u == 1) {
            b = f14208Q;
        } else if (u == 2) {
            b = 58;
        } else if (u != 3) {
            if (u == 5) {
                m54538l(str);
                return;
            }
            return;
        } else if (this.f14157x != null) {
            byte[] asUnquotedUTF8 = this.f14157x.asUnquotedUTF8();
            if (asUnquotedUTF8.length > 0) {
                m54393b(asUnquotedUTF8);
                return;
            }
            return;
        } else {
            return;
        }
        if (this.f14217C >= this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i = this.f14217C;
        this.f14217C = i + 1;
        bArr[i] = b;
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator, java.io.Flushable
    public void flush() throws IOException {
        m54404B();
        if (this.f14224z != null && mo52614c(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
            this.f14224z.flush();
        }
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a, com.fasterxml.jackson.core.JsonGenerator, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        if (this.f14216B != null && mo52614c(JsonGenerator.Feature.AUTO_CLOSE_JSON_CONTENT)) {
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
        m54404B();
        this.f14217C = 0;
        if (this.f14224z != null) {
            if (this.f14153t.m54106c() || mo52614c(JsonGenerator.Feature.AUTO_CLOSE_TARGET)) {
                this.f14224z.close();
            } else if (mo52614c(JsonGenerator.Feature.FLUSH_PASSED_TO_STREAM)) {
                this.f14224z.flush();
            }
        }
        mo54246z();
    }

    @Override // com.fasterxml.jackson.core.p163b.AbstractC4772a
    /* renamed from: z */
    protected void mo54246z() {
        byte[] bArr = this.f14216B;
        if (bArr != null && this.f14223I) {
            this.f14216B = null;
            this.f14153t.m54108b(bArr);
        }
        char[] cArr = this.f14220F;
        if (cArr != null) {
            this.f14220F = null;
            this.f14153t.m54107b(cArr);
        }
    }

    /* renamed from: b */
    private final void m54393b(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.f14217C + length > this.f14218D) {
            m54404B();
            if (length > 512) {
                this.f14224z.write(bArr, 0, length);
                return;
            }
        }
        System.arraycopy(bArr, 0, this.f14216B, this.f14217C, length);
        this.f14217C += length;
    }

    /* renamed from: d */
    private final void m54389d(byte[] bArr, int i, int i2) throws IOException {
        if (this.f14217C + i2 > this.f14218D) {
            m54404B();
            if (i2 > 512) {
                this.f14224z.write(bArr, i, i2);
                return;
            }
        }
        System.arraycopy(bArr, i, this.f14216B, this.f14217C, i2);
        this.f14217C += i2;
    }

    /* renamed from: b */
    private final void m54395b(String str, boolean z) throws IOException {
        if (z) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr = this.f14216B;
            int i = this.f14217C;
            this.f14217C = i + 1;
            bArr[i] = this.f14215A;
        }
        int length = str.length();
        int i2 = 0;
        while (length > 0) {
            int min = Math.min(this.f14219E, length);
            if (this.f14217C + min > this.f14218D) {
                m54404B();
            }
            m54390d(str, i2, min);
            i2 += min;
            length -= min;
        }
        if (z) {
            if (this.f14217C >= this.f14218D) {
                m54404B();
            }
            byte[] bArr2 = this.f14216B;
            int i3 = this.f14217C;
            this.f14217C = i3 + 1;
            bArr2[i3] = this.f14215A;
        }
    }

    /* renamed from: f */
    private final void m54377f(char[] cArr, int i, int i2) throws IOException {
        do {
            int min = Math.min(this.f14219E, i2);
            if (this.f14217C + min > this.f14218D) {
                m54404B();
            }
            m54372g(cArr, i, min);
            i += min;
            i2 -= min;
        } while (i2 > 0);
    }

    /* renamed from: c */
    private final void m54391c(String str, int i, int i2) throws IOException {
        do {
            int min = Math.min(this.f14219E, i2);
            if (this.f14217C + min > this.f14218D) {
                m54404B();
            }
            m54390d(str, i, min);
            i += min;
            i2 -= min;
        } while (i2 > 0);
    }

    /* renamed from: g */
    private final void m54372g(char[] cArr, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        while (i < i3) {
            char c = cArr[i];
            if (c > 127 || iArr[c] != 0) {
                break;
            }
            i4++;
            bArr[i4] = (byte) c;
            i++;
        }
        this.f14217C = i4;
        if (i >= i3) {
            return;
        }
        if (this.f14156w != null) {
            m54369j(cArr, i, i3);
        } else if (this.f14155v == 0) {
            m54371h(cArr, i, i3);
        } else {
            m54370i(cArr, i, i3);
        }
    }

    /* renamed from: d */
    private final void m54390d(String str, int i, int i2) throws IOException {
        int i3 = i2 + i;
        int i4 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        while (i < i3) {
            char charAt = str.charAt(i);
            if (charAt > 127 || iArr[charAt] != 0) {
                break;
            }
            i4++;
            bArr[i4] = (byte) charAt;
            i++;
        }
        this.f14217C = i4;
        if (i >= i3) {
            return;
        }
        if (this.f14156w != null) {
            m54374g(str, i, i3);
        } else if (this.f14155v == 0) {
            m54384e(str, i, i3);
        } else {
            m54379f(str, i, i3);
        }
    }

    /* renamed from: h */
    private final void m54371h(char[] cArr, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        while (i < i2) {
            int i4 = i + 1;
            char c = cArr[i];
            if (c <= 127) {
                if (iArr[c] == 0) {
                    i3++;
                    bArr[i3] = (byte) c;
                    i = i4;
                } else {
                    int i5 = iArr[c];
                    if (i5 > 0) {
                        int i6 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i6 + 1;
                        bArr[i6] = (byte) i5;
                    } else {
                        i3 = m54376g(c, i3);
                    }
                }
            } else if (c <= 2047) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) ((c >> 6) | 192);
                i3 = i7 + 1;
                bArr[i7] = (byte) ((c & '?') | 128);
            } else {
                i3 = m54381f(c, i3);
            }
            i = i4;
        }
        this.f14217C = i3;
    }

    /* renamed from: e */
    private final void m54384e(String str, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        while (i < i2) {
            int i4 = i + 1;
            char charAt = str.charAt(i);
            if (charAt <= 127) {
                if (iArr[charAt] == 0) {
                    i3++;
                    bArr[i3] = (byte) charAt;
                    i = i4;
                } else {
                    int i5 = iArr[charAt];
                    if (i5 > 0) {
                        int i6 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i6 + 1;
                        bArr[i6] = (byte) i5;
                    } else {
                        i3 = m54376g(charAt, i3);
                    }
                }
            } else if (charAt <= 2047) {
                int i7 = i3 + 1;
                bArr[i3] = (byte) ((charAt >> 6) | 192);
                i3 = i7 + 1;
                bArr[i7] = (byte) ((charAt & '?') | 128);
            } else {
                i3 = m54381f(charAt, i3);
            }
            i = i4;
        }
        this.f14217C = i3;
    }

    /* renamed from: i */
    private final void m54370i(char[] cArr, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        int i4 = this.f14155v;
        while (i < i2) {
            int i5 = i + 1;
            char c = cArr[i];
            if (c <= 127) {
                if (iArr[c] == 0) {
                    i3++;
                    bArr[i3] = (byte) c;
                    i = i5;
                } else {
                    int i6 = iArr[c];
                    if (i6 > 0) {
                        int i7 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i7 + 1;
                        bArr[i7] = (byte) i6;
                    } else {
                        i3 = m54376g(c, i3);
                    }
                }
            } else if (c > i4) {
                i3 = m54376g(c, i3);
            } else if (c <= 2047) {
                int i8 = i3 + 1;
                bArr[i3] = (byte) ((c >> 6) | 192);
                i3 = i8 + 1;
                bArr[i8] = (byte) ((c & '?') | 128);
            } else {
                i3 = m54381f(c, i3);
            }
            i = i5;
        }
        this.f14217C = i3;
    }

    /* renamed from: f */
    private final void m54379f(String str, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        int i4 = this.f14155v;
        while (i < i2) {
            int i5 = i + 1;
            char charAt = str.charAt(i);
            if (charAt <= 127) {
                if (iArr[charAt] == 0) {
                    i3++;
                    bArr[i3] = (byte) charAt;
                    i = i5;
                } else {
                    int i6 = iArr[charAt];
                    if (i6 > 0) {
                        int i7 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i7 + 1;
                        bArr[i7] = (byte) i6;
                    } else {
                        i3 = m54376g(charAt, i3);
                    }
                }
            } else if (charAt > i4) {
                i3 = m54376g(charAt, i3);
            } else if (charAt <= 2047) {
                int i8 = i3 + 1;
                bArr[i3] = (byte) ((charAt >> 6) | 192);
                i3 = i8 + 1;
                bArr[i8] = (byte) ((charAt & '?') | 128);
            } else {
                i3 = m54381f(charAt, i3);
            }
            i = i5;
        }
        this.f14217C = i3;
    }

    /* renamed from: j */
    private final void m54369j(char[] cArr, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        int i4 = this.f14155v <= 0 ? 65535 : this.f14155v;
        CharacterEscapes characterEscapes = this.f14156w;
        while (i < i2) {
            int i5 = i + 1;
            char c = cArr[i];
            if (c <= 127) {
                if (iArr[c] == 0) {
                    i3++;
                    bArr[i3] = (byte) c;
                    i = i5;
                } else {
                    int i6 = iArr[c];
                    if (i6 > 0) {
                        int i7 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i7 + 1;
                        bArr[i7] = (byte) i6;
                    } else if (i6 == -2) {
                        AbstractC4813i escapeSequence = characterEscapes.getEscapeSequence(c);
                        if (escapeSequence == null) {
                            m54812j("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(c) + ", although was supposed to have one");
                        }
                        i3 = m54397a(bArr, i3, escapeSequence, i2 - i5);
                    } else {
                        i3 = m54376g(c, i3);
                    }
                }
            } else if (c > i4) {
                i3 = m54376g(c, i3);
            } else {
                AbstractC4813i escapeSequence2 = characterEscapes.getEscapeSequence(c);
                if (escapeSequence2 != null) {
                    i3 = m54397a(bArr, i3, escapeSequence2, i2 - i5);
                } else if (c <= 2047) {
                    int i8 = i3 + 1;
                    bArr[i3] = (byte) ((c >> 6) | 192);
                    i3 = i8 + 1;
                    bArr[i8] = (byte) ((c & '?') | 128);
                } else {
                    i3 = m54381f(c, i3);
                }
            }
            i = i5;
        }
        this.f14217C = i3;
    }

    /* renamed from: g */
    private final void m54374g(String str, int i, int i2) throws IOException {
        if (this.f14217C + ((i2 - i) * 6) > this.f14218D) {
            m54404B();
        }
        int i3 = this.f14217C;
        byte[] bArr = this.f14216B;
        int[] iArr = this.f14154u;
        int i4 = this.f14155v <= 0 ? 65535 : this.f14155v;
        CharacterEscapes characterEscapes = this.f14156w;
        while (i < i2) {
            int i5 = i + 1;
            char charAt = str.charAt(i);
            if (charAt <= 127) {
                if (iArr[charAt] == 0) {
                    i3++;
                    bArr[i3] = (byte) charAt;
                    i = i5;
                } else {
                    int i6 = iArr[charAt];
                    if (i6 > 0) {
                        int i7 = i3 + 1;
                        bArr[i3] = f14207P;
                        i3 = i7 + 1;
                        bArr[i7] = (byte) i6;
                    } else if (i6 == -2) {
                        AbstractC4813i escapeSequence = characterEscapes.getEscapeSequence(charAt);
                        if (escapeSequence == null) {
                            m54812j("Invalid custom escape definitions; custom escape not found for character code 0x" + Integer.toHexString(charAt) + ", although was supposed to have one");
                        }
                        i3 = m54397a(bArr, i3, escapeSequence, i2 - i5);
                    } else {
                        i3 = m54376g(charAt, i3);
                    }
                }
            } else if (charAt > i4) {
                i3 = m54376g(charAt, i3);
            } else {
                AbstractC4813i escapeSequence2 = characterEscapes.getEscapeSequence(charAt);
                if (escapeSequence2 != null) {
                    i3 = m54397a(bArr, i3, escapeSequence2, i2 - i5);
                } else if (charAt <= 2047) {
                    int i8 = i3 + 1;
                    bArr[i3] = (byte) ((charAt >> 6) | 192);
                    i3 = i8 + 1;
                    bArr[i8] = (byte) ((charAt & '?') | 128);
                } else {
                    i3 = m54381f(charAt, i3);
                }
            }
            i = i5;
        }
        this.f14217C = i3;
    }

    /* renamed from: a */
    private final int m54397a(byte[] bArr, int i, AbstractC4813i iVar, int i2) throws IOException, JsonGenerationException {
        byte[] asUnquotedUTF8 = iVar.asUnquotedUTF8();
        int length = asUnquotedUTF8.length;
        if (length > 6) {
            return m54398a(bArr, i, this.f14218D, asUnquotedUTF8, i2);
        }
        System.arraycopy(asUnquotedUTF8, 0, bArr, i, length);
        return i + length;
    }

    /* renamed from: a */
    private final int m54398a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) throws IOException, JsonGenerationException {
        int length = bArr2.length;
        if (i + length > i2) {
            this.f14217C = i;
            m54404B();
            int i4 = this.f14217C;
            if (length > bArr.length) {
                this.f14224z.write(bArr2, 0, length);
                return i4;
            }
            System.arraycopy(bArr2, 0, bArr, i4, length);
            i = i4 + length;
        }
        if ((i3 * 6) + i <= i2) {
            return i;
        }
        m54404B();
        return this.f14217C;
    }

    /* renamed from: e */
    private final void m54383e(byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        do {
            int min = Math.min(this.f14219E, i2);
            m54378f(bArr, i, min);
            i += min;
            i2 -= min;
        } while (i2 > 0);
    }

    /* renamed from: f */
    private final void m54378f(byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        int[] iArr = this.f14154u;
        int i3 = i + i2;
        int i4 = i;
        while (i4 < i3) {
            i4++;
            byte b = bArr[i4];
            if (b >= 0 && iArr[b] != 0) {
                m54373g(bArr, i, i2);
                return;
            }
        }
        if (this.f14217C + i2 > this.f14218D) {
            m54404B();
        }
        System.arraycopy(bArr, i, this.f14216B, this.f14217C, i2);
        this.f14217C += i2;
    }

    /* renamed from: g */
    private final void m54373g(byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        int i3 = this.f14217C;
        if ((i2 * 6) + i3 > this.f14218D) {
            m54404B();
            i3 = this.f14217C;
        }
        byte[] bArr2 = this.f14216B;
        int[] iArr = this.f14154u;
        int i4 = i2 + i;
        while (i < i4) {
            int i5 = i + 1;
            byte b = bArr[i];
            if (b < 0 || iArr[b] == 0) {
                i3++;
                bArr2[i3] = b;
                i = i5;
            } else {
                int i6 = iArr[b];
                if (i6 > 0) {
                    int i7 = i3 + 1;
                    bArr2[i3] = f14207P;
                    i3 = i7 + 1;
                    bArr2[i7] = (byte) i6;
                } else {
                    i3 = m54376g(b, i3);
                }
                i = i5;
            }
        }
        this.f14217C = i3;
    }

    /* renamed from: b */
    protected final void m54396b(Base64Variant base64Variant, byte[] bArr, int i, int i2) throws IOException, JsonGenerationException {
        int i3 = i2 - 3;
        int i4 = this.f14218D - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        while (i <= i3) {
            if (this.f14217C > i4) {
                m54404B();
            }
            int i5 = i + 1;
            int i6 = i5 + 1;
            int i7 = ((bArr[i] << 8) | (bArr[i5] & 255)) << 8;
            i = i6 + 1;
            this.f14217C = base64Variant.encodeBase64Chunk(i7 | (bArr[i6] & 255), this.f14216B, this.f14217C);
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this.f14216B;
                int i8 = this.f14217C;
                this.f14217C = i8 + 1;
                bArr2[i8] = f14207P;
                int i9 = this.f14217C;
                this.f14217C = i9 + 1;
                bArr2[i9] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        int i10 = i2 - i;
        if (i10 > 0) {
            if (this.f14217C > i4) {
                m54404B();
            }
            int i11 = i + 1;
            int i12 = bArr[i] << C16075n.f50007n;
            if (i10 == 2) {
                i12 |= (bArr[i11] & 255) << 8;
            }
            this.f14217C = base64Variant.encodeBase64Partial(i12, i10, this.f14216B, this.f14217C);
        }
    }

    /* renamed from: a */
    protected final int m54400a(Base64Variant base64Variant, InputStream inputStream, byte[] bArr, int i) throws IOException, JsonGenerationException {
        int a;
        int i2 = this.f14218D - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i3 = -3;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i <= 2) {
                break;
            }
            if (i4 > i3) {
                int a2 = m54399a(inputStream, bArr, i4, i5, i);
                if (a2 < 3) {
                    i5 = a2;
                    i4 = 0;
                    break;
                }
                i3 = a2 - 3;
                i5 = a2;
                i4 = 0;
            }
            if (this.f14217C > i2) {
                m54404B();
            }
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            i -= 3;
            this.f14217C = base64Variant.encodeBase64Chunk((((bArr[i6] & 255) | (bArr[i4] << 8)) << 8) | (bArr[i7] & 255), this.f14216B, this.f14217C);
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this.f14216B;
                int i8 = this.f14217C;
                this.f14217C = i8 + 1;
                bArr2[i8] = f14207P;
                int i9 = this.f14217C;
                this.f14217C = i9 + 1;
                bArr2[i9] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (i <= 0 || (a = m54399a(inputStream, bArr, i4, i5, i)) <= 0) {
            return i;
        }
        if (this.f14217C > i2) {
            m54404B();
        }
        int i10 = bArr[0] << C16075n.f50007n;
        int i11 = 1;
        if (1 < a) {
            i10 |= (bArr[1] & 255) << 8;
            i11 = 2;
        }
        this.f14217C = base64Variant.encodeBase64Partial(i10, i11, this.f14216B, this.f14217C);
        return i - i11;
    }

    /* renamed from: a */
    protected final int m54401a(Base64Variant base64Variant, InputStream inputStream, byte[] bArr) throws IOException, JsonGenerationException {
        int a;
        int i = this.f14218D - 6;
        int maxLineLength = base64Variant.getMaxLineLength() >> 2;
        int i2 = -3;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 > i2) {
                a = m54399a(inputStream, bArr, i4, i5, bArr.length);
                if (a < 3) {
                    break;
                }
                i2 = a - 3;
                i5 = a;
                i4 = 0;
            }
            if (this.f14217C > i) {
                m54404B();
            }
            int i6 = i4 + 1;
            int i7 = i6 + 1;
            i4 = i7 + 1;
            i3 += 3;
            this.f14217C = base64Variant.encodeBase64Chunk((((bArr[i6] & 255) | (bArr[i4] << 8)) << 8) | (bArr[i7] & 255), this.f14216B, this.f14217C);
            maxLineLength--;
            if (maxLineLength <= 0) {
                byte[] bArr2 = this.f14216B;
                int i8 = this.f14217C;
                this.f14217C = i8 + 1;
                bArr2[i8] = f14207P;
                int i9 = this.f14217C;
                this.f14217C = i9 + 1;
                bArr2[i9] = 110;
                maxLineLength = base64Variant.getMaxLineLength() >> 2;
            }
        }
        if (a <= 0) {
            return i3;
        }
        if (this.f14217C > i) {
            m54404B();
        }
        int i10 = bArr[0] << C16075n.f50007n;
        int i11 = 1;
        if (1 < a) {
            i10 |= (bArr[1] & 255) << 8;
            i11 = 2;
        }
        int i12 = i3 + i11;
        this.f14217C = base64Variant.encodeBase64Partial(i10, i11, this.f14216B, this.f14217C);
        return i12;
    }

    /* renamed from: a */
    private final int m54399a(InputStream inputStream, byte[] bArr, int i, int i2, int i3) throws IOException {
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

    /* renamed from: a */
    private final int m54402a(int i, char[] cArr, int i2, int i3) throws IOException {
        if (i < 55296 || i > 57343) {
            byte[] bArr = this.f14216B;
            int i4 = this.f14217C;
            this.f14217C = i4 + 1;
            bArr[i4] = (byte) ((i >> 12) | 224);
            int i5 = this.f14217C;
            this.f14217C = i5 + 1;
            bArr[i5] = (byte) (((i >> 6) & 63) | 128);
            int i6 = this.f14217C;
            this.f14217C = i6 + 1;
            bArr[i6] = (byte) ((i & 63) | 128);
            return i2;
        }
        if (i2 >= i3 || cArr == null) {
            m54812j(String.format("Split surrogate on writeRaw() input (last character): first character 0x%4x", Integer.valueOf(i)));
        }
        m54386e(i, cArr[i2]);
        return i2 + 1;
    }

    /* renamed from: e */
    protected final void m54386e(int i, int i2) throws IOException {
        int d = m54784d(i, i2);
        if (this.f14217C + 4 > this.f14218D) {
            m54404B();
        }
        byte[] bArr = this.f14216B;
        int i3 = this.f14217C;
        this.f14217C = i3 + 1;
        bArr[i3] = (byte) ((d >> 18) | 240);
        int i4 = this.f14217C;
        this.f14217C = i4 + 1;
        bArr[i4] = (byte) (((d >> 12) & 63) | 128);
        int i5 = this.f14217C;
        this.f14217C = i5 + 1;
        bArr[i5] = (byte) (((d >> 6) & 63) | 128);
        int i6 = this.f14217C;
        this.f14217C = i6 + 1;
        bArr[i6] = (byte) ((d & 63) | 128);
    }

    /* renamed from: f */
    private final int m54381f(int i, int i2) throws IOException {
        byte[] bArr = this.f14216B;
        if (i < 55296 || i > 57343) {
            int i3 = i2 + 1;
            bArr[i2] = (byte) ((i >> 12) | 224);
            int i4 = i3 + 1;
            bArr[i3] = (byte) (((i >> 6) & 63) | 128);
            int i5 = i4 + 1;
            bArr[i4] = (byte) ((i & 63) | 128);
            return i5;
        }
        int i6 = i2 + 1;
        bArr[i2] = f14207P;
        int i7 = i6 + 1;
        bArr[i6] = f14201J;
        int i8 = i7 + 1;
        byte[] bArr2 = f14211T;
        bArr[i7] = bArr2[(i >> 12) & 15];
        int i9 = i8 + 1;
        bArr[i8] = bArr2[(i >> 8) & 15];
        int i10 = i9 + 1;
        bArr[i9] = bArr2[(i >> 4) & 15];
        int i11 = i10 + 1;
        bArr[i10] = bArr2[i & 15];
        return i11;
    }

    /* renamed from: C */
    private final void m54403C() throws IOException {
        if (this.f14217C + 4 >= this.f14218D) {
            m54404B();
        }
        System.arraycopy(f14212U, 0, this.f14216B, this.f14217C, 4);
        this.f14217C += 4;
    }

    /* renamed from: g */
    private int m54376g(int i, int i2) throws IOException {
        int i3;
        byte[] bArr = this.f14216B;
        int i4 = i2 + 1;
        bArr[i2] = f14207P;
        int i5 = i4 + 1;
        bArr[i4] = f14201J;
        if (i > 255) {
            int i6 = 255 & (i >> 8);
            int i7 = i5 + 1;
            byte[] bArr2 = f14211T;
            bArr[i5] = bArr2[i6 >> 4];
            i3 = i7 + 1;
            bArr[i7] = bArr2[i6 & 15];
            i &= 255;
        } else {
            int i8 = i5 + 1;
            bArr[i5] = f14202K;
            i3 = i8 + 1;
            bArr[i8] = f14202K;
        }
        int i9 = i3 + 1;
        byte[] bArr3 = f14211T;
        bArr[i3] = bArr3[i >> 4];
        int i10 = i9 + 1;
        bArr[i9] = bArr3[i & 15];
        return i10;
    }

    /* renamed from: B */
    protected final void m54404B() throws IOException {
        int i = this.f14217C;
        if (i > 0) {
            this.f14217C = 0;
            this.f14224z.write(this.f14216B, 0, i);
        }
    }
}
