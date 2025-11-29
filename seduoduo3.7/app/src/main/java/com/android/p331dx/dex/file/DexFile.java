package com.android.p331dx.dex.file;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.file.MixedItemSection;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstEnumRef;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;
import java.io.IOException;
import java.io.Writer;
import java.security.DigestException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.Adler32;

/* renamed from: com.android.dx.dex.file.DexFile */
/* loaded from: classes.dex */
public final class DexFile {

    /* renamed from: a */
    public final DexOptions f10045a;

    /* renamed from: m */
    public final CallSiteIdsSection f10057m;

    /* renamed from: n */
    public final MethodHandlesSection f10058n;

    /* renamed from: q */
    public final Section[] f10061q;

    /* renamed from: r */
    public int f10062r;

    /* renamed from: s */
    public int f10063s;

    /* renamed from: p */
    public final HeaderSection f10060p = new HeaderSection(this);

    /* renamed from: c */
    public final MixedItemSection f10047c = new MixedItemSection(null, this, 4, MixedItemSection.SortType.NONE);

    /* renamed from: b */
    public final MixedItemSection f10046b = new MixedItemSection("word_data", this, 4, MixedItemSection.SortType.TYPE);

    /* renamed from: e */
    public final MixedItemSection f10049e = new MixedItemSection("string_data", this, 1, MixedItemSection.SortType.INSTANCE);

    /* renamed from: l */
    public final MixedItemSection f10056l = new MixedItemSection(null, this, 1, MixedItemSection.SortType.NONE);

    /* renamed from: o */
    public final MixedItemSection f10059o = new MixedItemSection("byte_data", this, 1, MixedItemSection.SortType.TYPE);

    /* renamed from: f */
    public final StringIdsSection f10050f = new StringIdsSection(this);

    /* renamed from: g */
    public final TypeIdsSection f10051g = new TypeIdsSection(this);

    /* renamed from: h */
    public final ProtoIdsSection f10052h = new ProtoIdsSection(this);

    /* renamed from: i */
    public final FieldIdsSection f10053i = new FieldIdsSection(this);

    /* renamed from: j */
    public final MethodIdsSection f10054j = new MethodIdsSection(this);

    /* renamed from: k */
    public final ClassDefsSection f10055k = new ClassDefsSection(this);

    /* renamed from: d */
    public final MixedItemSection f10048d = new MixedItemSection("map", this, 4, MixedItemSection.SortType.NONE);

    /* renamed from: com.android.dx.dex.file.DexFile$Storage */
    /* loaded from: classes.dex */
    public static final class Storage {

        /* renamed from: a */
        public byte[] f10064a;

        /* renamed from: a */
        public byte[] m34220a(int i) {
            if (this.f10064a.length < i) {
                Logger anonymousLogger = Logger.getAnonymousLogger();
                Level level = Level.FINER;
                anonymousLogger.log(level, "DexFile storage too small  " + this.f10064a.length + " vs " + i);
                this.f10064a = new byte[i];
            }
            return this.f10064a;
        }
    }

    public DexFile(DexOptions dexOptions) {
        this.f10045a = dexOptions;
        if (dexOptions.m34598a(26)) {
            this.f10057m = new CallSiteIdsSection(this);
            this.f10058n = new MethodHandlesSection(this);
            this.f10061q = new Section[]{this.f10060p, this.f10050f, this.f10051g, this.f10052h, this.f10053i, this.f10054j, this.f10055k, this.f10057m, this.f10058n, this.f10046b, this.f10047c, this.f10049e, this.f10059o, this.f10056l, this.f10048d};
        } else {
            this.f10057m = null;
            this.f10058n = null;
            this.f10061q = new Section[]{this.f10060p, this.f10050f, this.f10051g, this.f10052h, this.f10053i, this.f10054j, this.f10055k, this.f10046b, this.f10047c, this.f10049e, this.f10059o, this.f10056l, this.f10048d};
        }
        this.f10062r = -1;
        this.f10063s = 79;
    }

    /* renamed from: a */
    public void m34246a(ClassDefItem classDefItem) {
        this.f10055k.m34287a(classDefItem);
    }

    /* renamed from: b */
    public CallSiteIdsSection m34240b() {
        return this.f10057m;
    }

    /* renamed from: c */
    public MixedItemSection m34237c() {
        return this.f10056l;
    }

    /* renamed from: d */
    public ClassDefsSection m34236d() {
        return this.f10055k;
    }

    /* renamed from: e */
    public DexOptions m34235e() {
        return this.f10045a;
    }

    /* renamed from: f */
    public FieldIdsSection m34234f() {
        return this.f10053i;
    }

    /* renamed from: g */
    public int m34233g() {
        int i = this.f10062r;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("file size not yet known");
    }

    /* renamed from: h */
    public Section m34232h() {
        return this.f10046b;
    }

    /* renamed from: i */
    public Section m34231i() {
        return this.f10048d;
    }

    /* renamed from: j */
    public MixedItemSection m34230j() {
        return this.f10048d;
    }

    /* renamed from: k */
    public MethodHandlesSection m34229k() {
        return this.f10058n;
    }

    /* renamed from: l */
    public MethodIdsSection m34228l() {
        return this.f10054j;
    }

    /* renamed from: m */
    public ProtoIdsSection m34227m() {
        return this.f10052h;
    }

    /* renamed from: n */
    public Statistics m34226n() {
        Statistics statistics = new Statistics();
        for (Section section : this.f10061q) {
            statistics.m34138a(section);
        }
        return statistics;
    }

    /* renamed from: o */
    public MixedItemSection m34225o() {
        return this.f10049e;
    }

    /* renamed from: p */
    public StringIdsSection m34224p() {
        return this.f10050f;
    }

    /* renamed from: q */
    public TypeIdsSection m34223q() {
        return this.f10051g;
    }

    /* renamed from: r */
    public MixedItemSection m34222r() {
        return this.f10047c;
    }

    /* renamed from: s */
    public MixedItemSection m34221s() {
        return this.f10046b;
    }

    /* renamed from: a */
    public ClassDefItem m34243a(String str) {
        try {
            return (ClassDefItem) this.f10055k.m34286a(new CstType(Type.m33725b(str)));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public void m34239b(Constant constant) {
        if (constant == null) {
            throw new NullPointerException("cst == null");
        } else if (constant instanceof CstString) {
            this.f10050f.m34127b((CstString) constant);
        } else if (constant instanceof CstType) {
            this.f10051g.m34120b((CstType) constant);
        } else if (constant instanceof CstBaseMethodRef) {
            this.f10054j.m34176b((CstBaseMethodRef) constant);
        } else if (constant instanceof CstFieldRef) {
            this.f10053i.m34203b((CstFieldRef) constant);
        } else if (constant instanceof CstEnumRef) {
            this.f10053i.m34203b(((CstEnumRef) constant).m33820k());
        } else if (constant instanceof CstProtoRef) {
            this.f10052h.m34153b(((CstProtoRef) constant).m33780i());
        } else if (constant instanceof CstMethodHandle) {
            this.f10058n.m34182b((CstMethodHandle) constant);
        }
    }

    /* renamed from: a */
    public byte[] m34244a(Writer writer, boolean z) throws IOException {
        boolean z2 = writer != null;
        ByteArrayAnnotatedOutput a = m34242a(z2, z, null);
        if (z2) {
            a.m33340a(writer);
        }
        return a.m33330g();
    }

    /* renamed from: a */
    public void m34247a(int i) {
        if (i >= 40) {
            this.f10063s = i;
            return;
        }
        throw new IllegalArgumentException("dumpWidth < 40");
    }

    /* renamed from: a */
    public MixedItemSection m34248a() {
        return this.f10059o;
    }

    /* renamed from: a */
    public IndexedItem m34245a(Constant constant) {
        if (constant instanceof CstString) {
            return this.f10050f.m34129a(constant);
        }
        if (constant instanceof CstType) {
            return this.f10051g.m34123a(constant);
        }
        if (constant instanceof CstBaseMethodRef) {
            return this.f10054j.m34178a(constant);
        }
        if (constant instanceof CstFieldRef) {
            return this.f10053i.m34205a(constant);
        }
        if (constant instanceof CstEnumRef) {
            return this.f10053i.m34203b(((CstEnumRef) constant).m33820k());
        }
        if (constant instanceof CstProtoRef) {
            return this.f10052h.m34155a(constant);
        }
        if (constant instanceof CstMethodHandle) {
            return this.f10058n.m34184a(constant);
        }
        if (constant instanceof CstCallSiteRef) {
            return this.f10057m.m34326a(constant);
        }
        return null;
    }

    /* renamed from: b */
    public static void m34238b(byte[] bArr, int i) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.update(bArr, 32, i - 32);
            try {
                int digest = messageDigest.digest(bArr, 12, 20);
                if (digest != 20) {
                    throw new RuntimeException("unexpected digest write: " + digest + " bytes");
                }
            } catch (DigestException e) {
                throw new RuntimeException(e);
            }
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(e2);
        }
    }

    /* renamed from: a */
    public final ByteArrayAnnotatedOutput m34242a(boolean z, boolean z2, Storage storage) {
        ExceptionWithContext exceptionWithContext;
        this.f10055k.m34143e();
        this.f10056l.m34143e();
        this.f10046b.m34143e();
        if (this.f10045a.m34598a(26)) {
            this.f10057m.m34143e();
        }
        this.f10059o.m34143e();
        if (this.f10045a.m34598a(26)) {
            this.f10058n.m34143e();
        }
        this.f10054j.m34143e();
        this.f10053i.m34143e();
        this.f10052h.m34143e();
        this.f10047c.m34143e();
        this.f10051g.m34143e();
        this.f10050f.m34143e();
        this.f10049e.m34143e();
        this.f10060p.m34143e();
        int length = this.f10061q.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            Section section = this.f10061q[i2];
            if ((section != this.f10057m && section != this.f10058n) || !section.mo34118d().isEmpty()) {
                int b = section.m34147b(i);
                if (b >= i) {
                    try {
                        if (section == this.f10048d) {
                            MapItem.m34193a(this.f10061q, this.f10048d);
                            this.f10048d.m34143e();
                        }
                        if (section instanceof MixedItemSection) {
                            ((MixedItemSection) section).m34171j();
                        }
                        i = b + section.mo34111i();
                    } catch (RuntimeException e) {
                        throw ExceptionWithContext.m35147a(e, "...while writing section " + i2);
                    }
                } else {
                    throw new RuntimeException("bogus placement for section " + i2);
                }
            }
        }
        this.f10062r = i;
        byte[] a = storage == null ? new byte[this.f10062r] : storage.m34220a(this.f10062r);
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput(a);
        if (z) {
            byteArrayAnnotatedOutput.m33341a(this.f10063s, z2);
        }
        for (int i3 = 0; i3 < length; i3++) {
            try {
                Section section2 = this.f10061q[i3];
                if ((section2 != this.f10057m && section2 != this.f10058n) || !section2.mo34118d().isEmpty()) {
                    int c = section2.m34145c() - byteArrayAnnotatedOutput.mo33270a();
                    if (c >= 0) {
                        byteArrayAnnotatedOutput.mo33269a(c);
                        section2.m34146b(byteArrayAnnotatedOutput);
                    } else {
                        throw new ExceptionWithContext("excess write of " + (-c));
                    }
                }
            } catch (RuntimeException e2) {
                if (e2 instanceof ExceptionWithContext) {
                    exceptionWithContext = (ExceptionWithContext) e2;
                } else {
                    exceptionWithContext = new ExceptionWithContext(e2);
                }
                exceptionWithContext.m35148a("...while writing section " + i3);
                throw exceptionWithContext;
            }
        }
        if (byteArrayAnnotatedOutput.mo33270a() == this.f10062r) {
            m34238b(a, byteArrayAnnotatedOutput.mo33270a());
            m34241a(a, byteArrayAnnotatedOutput.mo33270a());
            if (z) {
                this.f10046b.m34173a(byteArrayAnnotatedOutput, ItemType.TYPE_CODE_ITEM, "\nmethod code index:\n\n");
                m34226n().m34137a(byteArrayAnnotatedOutput);
                byteArrayAnnotatedOutput.m33332f();
            }
            return byteArrayAnnotatedOutput;
        }
        throw new RuntimeException("foreshortened write");
    }

    /* renamed from: a */
    public static void m34241a(byte[] bArr, int i) {
        Adler32 adler32 = new Adler32();
        adler32.update(bArr, 12, i - 12);
        int value = (int) adler32.getValue();
        bArr[8] = (byte) value;
        bArr[9] = (byte) (value >> 8);
        bArr[10] = (byte) (value >> 16);
        bArr[11] = (byte) (value >> 24);
    }
}
