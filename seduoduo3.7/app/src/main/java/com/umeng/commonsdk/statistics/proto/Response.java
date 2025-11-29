package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.StructMetaData;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TupleScheme;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes2.dex */
public class Response implements TBase<Response, EnumC5077e>, Serializable, Cloneable {

    /* renamed from: a */
    public static final TStruct f34891a = new TStruct("Response");

    /* renamed from: b */
    public static final TField f34892b = new TField("resp_code", (byte) 8, 1);

    /* renamed from: c */
    public static final TField f34893c = new TField("msg", (byte) 11, 2);

    /* renamed from: d */
    public static final TField f34894d = new TField("imprint", (byte) 12, 3);

    /* renamed from: e */
    public static final Map<Class<? extends IScheme>, SchemeFactory> f34895e = new HashMap();

    /* renamed from: f */
    public static final Map<EnumC5077e, FieldMetaData> f34896f;

    /* renamed from: g */
    public int f34897g;

    /* renamed from: h */
    public String f34898h;

    /* renamed from: i */
    public Imprint f34899i;

    /* renamed from: j */
    public byte f34900j = 0;

    /* renamed from: k */
    public EnumC5077e[] f34901k = {EnumC5077e.MSG, EnumC5077e.IMPRINT};

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes2.dex */
    public static class C5073a extends StandardScheme<Response> {
        public C5073a() {
        }

        /* renamed from: a */
        public void mo6347b(TProtocol ahVar, Response response) throws TException {
            ahVar.mo6918i();
            while (true) {
                TField k = ahVar.mo6916k();
                byte b = k.f34532b;
                if (b == 0) {
                    break;
                }
                short s = k.f34533c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m6901a(ahVar, b);
                        } else if (b == 12) {
                            response.f34899i = new Imprint();
                            response.f34899i.mo6367a(ahVar);
                            response.m6476a(true);
                        } else {
                            TProtocolUtil.m6901a(ahVar, b);
                        }
                    } else if (b == 11) {
                        response.f34898h = ahVar.mo6902y();
                        response.m6475b(true);
                    } else {
                        TProtocolUtil.m6901a(ahVar, b);
                    }
                } else if (b == 8) {
                    response.f34897g = ahVar.mo6905v();
                    response.m6473c(true);
                } else {
                    TProtocolUtil.m6901a(ahVar, b);
                }
                ahVar.mo6915l();
            }
            ahVar.mo6917j();
            if (response.m6465l()) {
                response.m6464m();
                return;
            }
            throw new TProtocolException("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo6349a(TProtocol ahVar, Response response) throws TException {
            response.m6464m();
            ahVar.mo6928a(Response.f34891a);
            ahVar.mo6931a(Response.f34892b);
            ahVar.mo6933a(response.f34897g);
            ahVar.mo6922e();
            if (response.f34898h != null && response.m6466j()) {
                ahVar.mo6931a(Response.f34893c);
                ahVar.mo6927a(response.f34898h);
                ahVar.mo6922e();
            }
            if (response.f34899i != null && response.m6467i()) {
                ahVar.mo6931a(Response.f34894d);
                response.f34899i.mo6365b(ahVar);
                ahVar.mo6922e();
            }
            ahVar.mo6921f();
            ahVar.mo6923d();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes2.dex */
    private static class C5074b implements SchemeFactory {
        public C5074b() {
        }

        /* renamed from: a */
        public C5073a mo6344b() {
            return new C5073a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes2.dex */
    public static class C5075c extends TupleScheme<Response> {
        public C5075c() {
        }

        /* renamed from: a */
        public void mo6349a(TProtocol ahVar, Response response) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo6933a(response.f34897g);
            BitSet bitSet = new BitSet();
            if (response.m6466j()) {
                bitSet.set(0);
            }
            if (response.m6467i()) {
                bitSet.set(1);
            }
            anVar.m6899a(bitSet, 2);
            if (response.m6466j()) {
                anVar.mo6927a(response.f34898h);
            }
            if (response.m6467i()) {
                response.f34899i.mo6365b(anVar);
            }
        }

        /* renamed from: b */
        public void mo6347b(TProtocol ahVar, Response response) throws TException {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            response.f34897g = anVar.mo6905v();
            response.m6473c(true);
            BitSet b = anVar.mo6897b(2);
            if (b.get(0)) {
                response.f34898h = anVar.mo6902y();
                response.m6475b(true);
            }
            if (b.get(1)) {
                response.f34899i = new Imprint();
                response.f34899i.mo6367a(anVar);
                response.m6476a(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes2.dex */
    private static class C5076d implements SchemeFactory {
        public C5076d() {
        }

        /* renamed from: a */
        public C5075c mo6344b() {
            return new C5075c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes2.dex */
    public enum EnumC5077e implements TFieldIdEnum {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, "imprint");
        

        /* renamed from: d */
        public static final Map<String, EnumC5077e> f34905d = new HashMap();

        /* renamed from: f */
        public final short f34907f;

        /* renamed from: g */
        public final String f34908g;

        static {
            Iterator it = EnumSet.allOf(EnumC5077e.class).iterator();
            while (it.hasNext()) {
                EnumC5077e eVar = (EnumC5077e) it.next();
                f34905d.put(eVar.m6457c(), eVar);
            }
        }

        EnumC5077e(short s, String str) {
            this.f34907f = s;
            this.f34908g = str;
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo6343a() {
            return this.f34907f;
        }

        /* renamed from: c */
        public String m6457c() {
            return this.f34908g;
        }
    }

    static {
        f34895e.put(StandardScheme.class, new C5074b());
        f34895e.put(TupleScheme.class, new C5076d());
        EnumMap enumMap = new EnumMap(EnumC5077e.class);
        enumMap.put((EnumMap) EnumC5077e.RESP_CODE, (EnumC5077e) new FieldMetaData("resp_code", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC5077e.MSG, (EnumC5077e) new FieldMetaData("msg", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC5077e.IMPRINT, (EnumC5077e) new FieldMetaData("imprint", (byte) 2, new StructMetaData((byte) 12, Imprint.class)));
        f34896f = Collections.unmodifiableMap(enumMap);
        FieldMetaData.m6798a(Response.class, f34896f);
    }

    /* renamed from: a */
    public void m6476a(boolean z) {
        if (!z) {
            this.f34899i = null;
        }
    }

    /* renamed from: b */
    public void m6475b(boolean z) {
        if (!z) {
            this.f34898h = null;
        }
    }

    /* renamed from: g */
    public Imprint m6469g() {
        return this.f34899i;
    }

    /* renamed from: h */
    public String m6468h() {
        return this.f34898h;
    }

    /* renamed from: i */
    public boolean m6467i() {
        return this.f34899i != null;
    }

    /* renamed from: j */
    public boolean m6466j() {
        return this.f34898h != null;
    }

    /* renamed from: l */
    public boolean m6465l() {
        return EncodingUtils.m6833a(this.f34900j, 0);
    }

    /* renamed from: m */
    public void m6464m() throws TException {
        Imprint dVar = this.f34899i;
        if (dVar != null) {
            dVar.m6379h();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Response(");
        sb.append("resp_code:");
        sb.append(this.f34897g);
        if (m6466j()) {
            sb.append(", ");
            sb.append("msg:");
            String str = this.f34898h;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (m6467i()) {
            sb.append(", ");
            sb.append("imprint:");
            Imprint dVar = this.f34899i;
            if (dVar == null) {
                sb.append("null");
            } else {
                sb.append(dVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: a */
    public void mo6367a(TProtocol ahVar) throws TException {
        f34895e.get(ahVar.mo6895c()).mo6344b().mo6347b(ahVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    /* renamed from: b */
    public void mo6365b(TProtocol ahVar) throws TException {
        f34895e.get(ahVar.mo6895c()).mo6344b().mo6349a(ahVar, this);
    }

    /* renamed from: c */
    public void m6473c(boolean z) {
        this.f34900j = EncodingUtils.m6832a(this.f34900j, 0, z);
    }
}
