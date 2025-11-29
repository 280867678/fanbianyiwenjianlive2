package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6463av;
import com.umeng.analytics.pro.AbstractC6475bc;
import com.umeng.analytics.pro.AbstractC6501bu;
import com.umeng.analytics.pro.AbstractC6511cc;
import com.umeng.analytics.pro.AbstractC6512cd;
import com.umeng.analytics.pro.AbstractC6513ce;
import com.umeng.analytics.pro.AbstractC6514cf;
import com.umeng.analytics.pro.C6448am;
import com.umeng.analytics.pro.C6460as;
import com.umeng.analytics.pro.C6474bb;
import com.umeng.analytics.pro.C6485bh;
import com.umeng.analytics.pro.C6486bi;
import com.umeng.analytics.pro.C6490bm;
import com.umeng.analytics.pro.C6493bo;
import com.umeng.analytics.pro.C6496bp;
import com.umeng.analytics.pro.C6502bv;
import com.umeng.analytics.pro.C6504bx;
import com.umeng.analytics.pro.C6506bz;
import com.umeng.analytics.pro.C6508ca;
import com.umeng.analytics.pro.C6515cg;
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

/* loaded from: classes.dex */
public class Response implements AbstractC6463av<Response, EnumC6736e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC6736e, C6485bh> metaDataMap;
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C6758d imprint;
    public String msg;
    private EnumC6736e[] optionals;
    public int resp_code;
    private static final C6506bz STRUCT_DESC = new C6506bz("Response");
    private static final C6496bp RESP_CODE_FIELD_DESC = new C6496bp("resp_code", (byte) 8, 1);
    private static final C6496bp MSG_FIELD_DESC = new C6496bp("msg", (byte) 11, 2);
    private static final C6496bp IMPRINT_FIELD_DESC = new C6496bp(C6448am.f23968X, (byte) 12, 3);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes.dex */
    public static class C6732a extends AbstractC6513ce<Response> {
        private C6732a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, Response response) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    break;
                }
                short s = mo23708l.f24230c;
                if (s == 1) {
                    if (b == 8) {
                        response.resp_code = abstractC6501bu.mo23719w();
                        response.setResp_codeIsSet(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 2) {
                    if (s == 3 && b == 12) {
                        C6758d c6758d = new C6758d();
                        response.imprint = c6758d;
                        c6758d.read(abstractC6501bu);
                        response.setImprintIsSet(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 11) {
                        response.msg = abstractC6501bu.mo23722z();
                        response.setMsgIsSet(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
            abstractC6501bu.mo23707k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new C6502bv("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, Response response) {
            response.validate();
            abstractC6501bu.mo23690a(Response.STRUCT_DESC);
            abstractC6501bu.mo23685a(Response.RESP_CODE_FIELD_DESC);
            abstractC6501bu.mo23683a(response.resp_code);
            abstractC6501bu.mo23697c();
            if (response.msg != null && response.isSetMsg()) {
                abstractC6501bu.mo23685a(Response.MSG_FIELD_DESC);
                abstractC6501bu.mo23691a(response.msg);
                abstractC6501bu.mo23697c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                abstractC6501bu.mo23685a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(abstractC6501bu);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes.dex */
    private static class C6733b implements AbstractC6512cd {
        private C6733b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6732a mo23590b() {
            return new C6732a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes.dex */
    public static class C6734c extends AbstractC6514cf<Response> {
        private C6734c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, Response response) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            c6508ca.mo23683a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            c6508ca.mo23737a(bitSet, 2);
            if (response.isSetMsg()) {
                c6508ca.mo23691a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(c6508ca);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, Response response) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            response.resp_code = c6508ca.mo23719w();
            response.setResp_codeIsSet(true);
            BitSet mo23738b = c6508ca.mo23738b(2);
            if (mo23738b.get(0)) {
                response.msg = c6508ca.mo23722z();
                response.setMsgIsSet(true);
            }
            if (mo23738b.get(1)) {
                C6758d c6758d = new C6758d();
                response.imprint = c6758d;
                c6758d.read(c6508ca);
                response.setImprintIsSet(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes.dex */
    private static class C6735d implements AbstractC6512cd {
        private C6735d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6734c mo23590b() {
            return new C6734c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes.dex */
    public enum EnumC6736e implements AbstractC6475bc {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C6448am.f23968X);
        

        /* renamed from: d */
        private static final Map<String, EnumC6736e> f25227d = new HashMap();

        /* renamed from: e */
        private final short f25229e;

        /* renamed from: f */
        private final String f25230f;

        static {
            Iterator it = EnumSet.allOf(EnumC6736e.class).iterator();
            while (it.hasNext()) {
                EnumC6736e enumC6736e = (EnumC6736e) it.next();
                f25227d.put(enumC6736e.mo23595b(), enumC6736e);
            }
        }

        EnumC6736e(short s, String str) {
            this.f25229e = s;
            this.f25230f = str;
        }

        /* renamed from: a */
        public static EnumC6736e m29280a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return MSG;
                }
                if (i == 3) {
                    return IMPRINT;
                }
                return null;
            }
            return RESP_CODE;
        }

        /* renamed from: a */
        public static EnumC6736e m29281a(String str) {
            return f25227d.get(str);
        }

        /* renamed from: b */
        public static EnumC6736e m29282b(int i) {
            EnumC6736e m29280a = m29280a(i);
            if (m29280a != null) {
                return m29280a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25229e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25230f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        schemes = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6733b());
        hashMap.put(AbstractC6514cf.class, new C6735d());
        EnumMap enumMap = new EnumMap(EnumC6736e.class);
        enumMap.put((EnumMap) EnumC6736e.RESP_CODE, (EnumC6736e) new C6485bh("resp_code", (byte) 1, new C6486bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6736e.MSG, (EnumC6736e) new C6485bh("msg", (byte) 2, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6736e.IMPRINT, (EnumC6736e) new C6485bh(C6448am.f23968X, (byte) 2, new C6490bm((byte) 12, C6758d.class)));
        Map<EnumC6736e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = unmodifiableMap;
        C6485bh.m28349a(Response.class, unmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC6736e[]{EnumC6736e.MSG, EnumC6736e.IMPRINT};
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC6736e[]{EnumC6736e.MSG, EnumC6736e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C6758d(response.imprint);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public AbstractC6463av<Response, EnumC6736e> deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public EnumC6736e fieldForId(int i) {
        return EnumC6736e.m29280a(i);
    }

    public C6758d getImprint() {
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
        return C6460as.m28247a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        schemes.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public Response setImprint(C6758d c6758d) {
        this.imprint = c6758d;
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
        this.__isset_bitfield = C6460as.m28239a(this.__isset_bitfield, 0, z);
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
            C6758d c6758d = this.imprint;
            if (c6758d == null) {
                sb.append("null");
            } else {
                sb.append(c6758d);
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
        this.__isset_bitfield = C6460as.m28251b(this.__isset_bitfield, 0);
    }

    public void validate() {
        C6758d c6758d = this.imprint;
        if (c6758d != null) {
            c6758d.mo24238l();
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        schemes.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
