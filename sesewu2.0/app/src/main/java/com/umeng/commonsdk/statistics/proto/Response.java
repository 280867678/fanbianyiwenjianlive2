package com.umeng.commonsdk.statistics.proto;

import com.umeng.commonsdk.proguard.EncodingUtils;
import com.umeng.commonsdk.proguard.FieldMetaData;
import com.umeng.commonsdk.proguard.FieldValueMetaData;
import com.umeng.commonsdk.proguard.IScheme;
import com.umeng.commonsdk.proguard.SchemeFactory;
import com.umeng.commonsdk.proguard.StandardScheme;
import com.umeng.commonsdk.proguard.StructMetaData;
import com.umeng.commonsdk.proguard.TBase;
import com.umeng.commonsdk.proguard.TCompactProtocol;
import com.umeng.commonsdk.proguard.TException;
import com.umeng.commonsdk.proguard.TField;
import com.umeng.commonsdk.proguard.TFieldIdEnum;
import com.umeng.commonsdk.proguard.TIOStreamTransport;
import com.umeng.commonsdk.proguard.TProtocol;
import com.umeng.commonsdk.proguard.TProtocolException;
import com.umeng.commonsdk.proguard.TProtocolUtil;
import com.umeng.commonsdk.proguard.TStruct;
import com.umeng.commonsdk.proguard.TTupleProtocol;
import com.umeng.commonsdk.proguard.TupleScheme;
import com.umeng.commonsdk.proguard.UMCommonContent;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import tencent.p583s1.outline;

/* loaded from: classes.dex */
public class Response implements TBase<Response, EnumC0742e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC0742e, FieldMetaData> metaDataMap;
    private static final Map<Class<? extends IScheme>, SchemeFactory> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public Imprint imprint;
    public String msg;
    private EnumC0742e[] optionals;
    public int resp_code;
    private static final TStruct STRUCT_DESC = new TStruct("Response");
    private static final TField RESP_CODE_FIELD_DESC = new TField("resp_code", (byte) 8, 1);
    private static final TField MSG_FIELD_DESC = new TField("msg", (byte) 11, 2);
    private static final TField IMPRINT_FIELD_DESC = new TField(UMCommonContent.f4329U, (byte) 12, 3);

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes.dex */
    public static class C0738a extends StandardScheme<Response> {
        private C0738a() {
        }

        /* renamed from: a */
        public void mo10018b(TProtocol ahVar, Response response) {
            ahVar.mo10724j();
            while (true) {
                TField l = ahVar.mo10722l();
                byte b = l.f4246b;
                if (b == 0) {
                    break;
                }
                short s = l.f4247c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            TProtocolUtil.m10705a(ahVar, b);
                        } else if (b == 12) {
                            Imprint dVar = new Imprint();
                            response.imprint = dVar;
                            dVar.read(ahVar);
                            response.setImprintIsSet(true);
                        } else {
                            TProtocolUtil.m10705a(ahVar, b);
                        }
                    } else if (b == 11) {
                        response.msg = ahVar.mo10708z();
                        response.setMsgIsSet(true);
                    } else {
                        TProtocolUtil.m10705a(ahVar, b);
                    }
                } else if (b == 8) {
                    response.resp_code = ahVar.mo10711w();
                    response.setResp_codeIsSet(true);
                } else {
                    TProtocolUtil.m10705a(ahVar, b);
                }
                ahVar.mo10721m();
            }
            ahVar.mo10723k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            StringBuilder T = outline.m3646T("Required field 'resp_code' was not found in serialized data! Struct: ");
            T.append(toString());
            throw new TProtocolException(T.toString());
        }

        /* renamed from: b */
        public void mo10020a(TProtocol ahVar, Response response) {
            response.validate();
            ahVar.mo10737a(Response.STRUCT_DESC);
            ahVar.mo10742a(Response.RESP_CODE_FIELD_DESC);
            ahVar.mo10744a(response.resp_code);
            ahVar.mo10731c();
            if (response.msg != null && response.isSetMsg()) {
                ahVar.mo10742a(Response.MSG_FIELD_DESC);
                ahVar.mo10736a(response.msg);
                ahVar.mo10731c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                ahVar.mo10742a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(ahVar);
                ahVar.mo10731c();
            }
            ahVar.mo10730d();
            ahVar.mo10732b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes.dex */
    public static class C0739b implements SchemeFactory {
        private C0739b() {
        }

        /* renamed from: a */
        public C0738a mo10015b() {
            return new C0738a();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes.dex */
    public static class C0740c extends TupleScheme<Response> {
        private C0740c() {
        }

        /* renamed from: a */
        public void mo10020a(TProtocol ahVar, Response response) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            anVar.mo10744a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            anVar.m10701a(bitSet, 2);
            if (response.isSetMsg()) {
                anVar.mo10736a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(anVar);
            }
        }

        /* renamed from: b */
        public void mo10018b(TProtocol ahVar, Response response) {
            TTupleProtocol anVar = (TTupleProtocol) ahVar;
            response.resp_code = anVar.mo10711w();
            response.setResp_codeIsSet(true);
            BitSet b = anVar.m10699b(2);
            if (b.get(0)) {
                response.msg = anVar.mo10708z();
                response.setMsgIsSet(true);
            }
            if (b.get(1)) {
                Imprint dVar = new Imprint();
                response.imprint = dVar;
                dVar.read(anVar);
                response.setImprintIsSet(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes.dex */
    public static class C0741d implements SchemeFactory {
        private C0741d() {
        }

        /* renamed from: a */
        public C0740c mo10015b() {
            return new C0740c();
        }
    }

    static {
        HashMap hashMap = new HashMap();
        schemes = hashMap;
        hashMap.put(StandardScheme.class, new C0739b());
        hashMap.put(TupleScheme.class, new C0741d());
        EnumMap enumMap = new EnumMap(EnumC0742e.class);
        enumMap.put((EnumMap) EnumC0742e.RESP_CODE, (EnumC0742e) new FieldMetaData("resp_code", (byte) 1, new FieldValueMetaData((byte) 8)));
        enumMap.put((EnumMap) EnumC0742e.MSG, (EnumC0742e) new FieldMetaData("msg", (byte) 2, new FieldValueMetaData((byte) 11)));
        enumMap.put((EnumMap) EnumC0742e.IMPRINT, (EnumC0742e) new FieldMetaData(UMCommonContent.f4329U, (byte) 2, new StructMetaData((byte) 12, Imprint.class)));
        Map<EnumC0742e, FieldMetaData> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = unmodifiableMap;
        FieldMetaData.m10501a(Response.class, unmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC0742e[]{EnumC0742e.MSG, EnumC0742e.IMPRINT};
    }

    private void readObject(ObjectInputStream objectInputStream) {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new TCompactProtocol(new TIOStreamTransport(objectInputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        try {
            write(new TCompactProtocol(new TIOStreamTransport(objectOutputStream)));
        } catch (TException e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    public Imprint getImprint() {
        return this.imprint;
    }

    public String getMsg() {
        return this.msg;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public boolean isSetResp_code() {
        return EncodingUtils.m10595a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void read(TProtocol ahVar) {
        schemes.get(ahVar.mo10702D()).mo10015b().mo10018b(ahVar, this);
    }

    public Response setImprint(Imprint dVar) {
        this.imprint = dVar;
        return this;
    }

    public void setImprintIsSet(boolean z) {
        if (!z) {
            this.imprint = null;
        }
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void setMsgIsSet(boolean z) {
        if (!z) {
            this.msg = null;
        }
    }

    public Response setResp_code(int i) {
        this.resp_code = i;
        setResp_codeIsSet(true);
        return this;
    }

    public void setResp_codeIsSet(boolean z) {
        this.__isset_bitfield = EncodingUtils.m10594a(this.__isset_bitfield, 0, z);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Response(");
        sb.append("resp_code:");
        sb.append(this.resp_code);
        if (isSetMsg()) {
            sb.append(", ");
            sb.append("msg:");
            String str = this.msg;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
        }
        if (isSetImprint()) {
            sb.append(", ");
            sb.append("imprint:");
            Imprint dVar = this.imprint;
            if (dVar == null) {
                sb.append("null");
            } else {
                sb.append(dVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = EncodingUtils.m10583b(this.__isset_bitfield, 0);
    }

    public void validate() {
        Imprint dVar = this.imprint;
        if (dVar != null) {
            dVar.m10061l();
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public void write(TProtocol ahVar) {
        schemes.get(ahVar.mo10702D()).mo10015b().mo10020a(ahVar, this);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes.dex */
    public enum EnumC0742e implements TFieldIdEnum {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, UMCommonContent.f4329U);
        

        /* renamed from: d */
        private static final Map<String, EnumC0742e> f4707d = new HashMap();

        /* renamed from: e */
        private final short f4709e;

        /* renamed from: f */
        private final String f4710f;

        static {
            Iterator it = EnumSet.allOf(EnumC0742e.class).iterator();
            while (it.hasNext()) {
                EnumC0742e eVar = (EnumC0742e) it.next();
                f4707d.put(eVar.mo10011b(), eVar);
            }
        }

        EnumC0742e(short s, String str) {
            this.f4709e = s;
            this.f4710f = str;
        }

        /* renamed from: a */
        public static EnumC0742e m10195a(int i) {
            if (i == 1) {
                return RESP_CODE;
            }
            if (i == 2) {
                return MSG;
            }
            if (i != 3) {
                return null;
            }
            return IMPRINT;
        }

        /* renamed from: b */
        public static EnumC0742e m10193b(int i) {
            EnumC0742e a = m10195a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException(outline.m3591y("Field ", i, " doesn't exist!"));
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: b */
        public String mo10011b() {
            return this.f4710f;
        }

        /* renamed from: a */
        public static EnumC0742e m10194a(String str) {
            return f4707d.get(str);
        }

        @Override // com.umeng.commonsdk.proguard.TFieldIdEnum
        /* renamed from: a */
        public short mo10014a() {
            return this.f4709e;
        }
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public TBase<Response, EnumC0742e> deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.commonsdk.proguard.TBase
    public EnumC0742e fieldForId(int i) {
        return EnumC0742e.m10195a(i);
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC0742e[]{EnumC0742e.MSG, EnumC0742e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new Imprint(response.imprint);
        }
    }
}
