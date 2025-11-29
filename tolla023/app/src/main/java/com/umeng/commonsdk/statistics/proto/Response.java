package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6832av;
import com.umeng.analytics.pro.AbstractC6844bc;
import com.umeng.analytics.pro.AbstractC6870bu;
import com.umeng.analytics.pro.AbstractC6880cc;
import com.umeng.analytics.pro.AbstractC6881cd;
import com.umeng.analytics.pro.AbstractC6882ce;
import com.umeng.analytics.pro.AbstractC6883cf;
import com.umeng.analytics.pro.C6817am;
import com.umeng.analytics.pro.C6829as;
import com.umeng.analytics.pro.C6843bb;
import com.umeng.analytics.pro.C6854bh;
import com.umeng.analytics.pro.C6855bi;
import com.umeng.analytics.pro.C6859bm;
import com.umeng.analytics.pro.C6862bo;
import com.umeng.analytics.pro.C6865bp;
import com.umeng.analytics.pro.C6871bv;
import com.umeng.analytics.pro.C6873bx;
import com.umeng.analytics.pro.C6875bz;
import com.umeng.analytics.pro.C6877ca;
import com.umeng.analytics.pro.C6884cg;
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

/* loaded from: classes2.dex */
public class Response implements AbstractC6832av<Response, EnumC7105e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC7105e, C6854bh> metaDataMap;
    private static final Map<Class<? extends AbstractC6880cc>, AbstractC6881cd> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C7127d imprint;
    public String msg;
    private EnumC7105e[] optionals;
    public int resp_code;
    private static final C6875bz STRUCT_DESC = new C6875bz("Response");
    private static final C6865bp RESP_CODE_FIELD_DESC = new C6865bp("resp_code", (byte) 8, 1);
    private static final C6865bp MSG_FIELD_DESC = new C6865bp("msg", (byte) 11, 2);
    private static final C6865bp IMPRINT_FIELD_DESC = new C6865bp(C6817am.f26887X, (byte) 12, 3);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes2.dex */
    public static class C7101a extends AbstractC6882ce<Response> {
        private C7101a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2952b(AbstractC6870bu abstractC6870bu, Response response) {
            abstractC6870bu.mo3873j();
            while (true) {
                C6865bp mo3871l = abstractC6870bu.mo3871l();
                byte b = mo3871l.f27148b;
                if (b == 0) {
                    break;
                }
                short s = mo3871l.f27149c;
                if (s == 1) {
                    if (b == 8) {
                        response.resp_code = abstractC6870bu.mo3860w();
                        response.setResp_codeIsSet(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else if (s != 2) {
                    if (s == 3 && b == 12) {
                        C7127d c7127d = new C7127d();
                        response.imprint = c7127d;
                        c7127d.read(abstractC6870bu);
                        response.setImprintIsSet(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                } else {
                    if (b == 11) {
                        response.msg = abstractC6870bu.mo3857z();
                        response.setMsgIsSet(true);
                        abstractC6870bu.mo3870m();
                    }
                    C6873bx.m3854a(abstractC6870bu, b);
                    abstractC6870bu.mo3870m();
                }
            }
            abstractC6870bu.mo3872k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new C6871bv("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2954a(AbstractC6870bu abstractC6870bu, Response response) {
            response.validate();
            abstractC6870bu.mo3886a(Response.STRUCT_DESC);
            abstractC6870bu.mo3891a(Response.RESP_CODE_FIELD_DESC);
            abstractC6870bu.mo3893a(response.resp_code);
            abstractC6870bu.mo3880c();
            if (response.msg != null && response.isSetMsg()) {
                abstractC6870bu.mo3891a(Response.MSG_FIELD_DESC);
                abstractC6870bu.mo3885a(response.msg);
                abstractC6870bu.mo3880c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                abstractC6870bu.mo3891a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(abstractC6870bu);
                abstractC6870bu.mo3880c();
            }
            abstractC6870bu.mo3879d();
            abstractC6870bu.mo3881b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes2.dex */
    private static class C7102b implements AbstractC6881cd {
        private C7102b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7101a mo2949b() {
            return new C7101a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes2.dex */
    public static class C7103c extends AbstractC6883cf<Response> {
        private C7103c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: a */
        public void mo2954a(AbstractC6870bu abstractC6870bu, Response response) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            c6877ca.mo3893a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            c6877ca.m3850a(bitSet, 2);
            if (response.isSetMsg()) {
                c6877ca.mo3885a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(c6877ca);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6880cc
        /* renamed from: b */
        public void mo2952b(AbstractC6870bu abstractC6870bu, Response response) {
            C6877ca c6877ca = (C6877ca) abstractC6870bu;
            response.resp_code = c6877ca.mo3860w();
            response.setResp_codeIsSet(true);
            BitSet m3848b = c6877ca.m3848b(2);
            if (m3848b.get(0)) {
                response.msg = c6877ca.mo3857z();
                response.setMsgIsSet(true);
            }
            if (m3848b.get(1)) {
                C7127d c7127d = new C7127d();
                response.imprint = c7127d;
                c7127d.read(c6877ca);
                response.setImprintIsSet(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes2.dex */
    private static class C7104d implements AbstractC6881cd {
        private C7104d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6881cd
        /* renamed from: a */
        public C7103c mo2949b() {
            return new C7103c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes2.dex */
    public enum EnumC7105e implements AbstractC6844bc {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C6817am.f26887X);
        

        /* renamed from: d */
        private static final Map<String, EnumC7105e> f28834d = new HashMap();

        /* renamed from: e */
        private final short f28836e;

        /* renamed from: f */
        private final String f28837f;

        static {
            Iterator it = EnumSet.allOf(EnumC7105e.class).iterator();
            while (it.hasNext()) {
                EnumC7105e enumC7105e = (EnumC7105e) it.next();
                f28834d.put(enumC7105e.mo2945b(), enumC7105e);
            }
        }

        EnumC7105e(short s, String str) {
            this.f28836e = s;
            this.f28837f = str;
        }

        /* renamed from: a */
        public static EnumC7105e m3129a(int i) {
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
        public static EnumC7105e m3128a(String str) {
            return f28834d.get(str);
        }

        /* renamed from: b */
        public static EnumC7105e m3127b(int i) {
            EnumC7105e m3129a = m3129a(i);
            if (m3129a != null) {
                return m3129a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: a */
        public short mo2948a() {
            return this.f28836e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6844bc
        /* renamed from: b */
        public String mo2945b() {
            return this.f28837f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        schemes = hashMap;
        hashMap.put(AbstractC6882ce.class, new C7102b());
        hashMap.put(AbstractC6883cf.class, new C7104d());
        EnumMap enumMap = new EnumMap(EnumC7105e.class);
        enumMap.put((EnumMap) EnumC7105e.RESP_CODE, (EnumC7105e) new C6854bh("resp_code", (byte) 1, new C6855bi((byte) 8)));
        enumMap.put((EnumMap) EnumC7105e.MSG, (EnumC7105e) new C6854bh("msg", (byte) 2, new C6855bi((byte) 11)));
        enumMap.put((EnumMap) EnumC7105e.IMPRINT, (EnumC7105e) new C6854bh(C6817am.f26887X, (byte) 2, new C6859bm((byte) 12, C7127d.class)));
        Map<EnumC7105e, C6854bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = unmodifiableMap;
        C6854bh.m3931a(Response.class, unmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC7105e[]{EnumC7105e.MSG, EnumC7105e.IMPRINT};
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC7105e[]{EnumC7105e.MSG, EnumC7105e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C7127d(response.imprint);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C6862bo(new C6884cg(objectInputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6862bo(new C6884cg(objectOutputStream)));
        } catch (C6843bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public AbstractC6832av<Response, EnumC7105e> deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public EnumC7105e fieldForId(int i) {
        return EnumC7105e.m3129a(i);
    }

    public C7127d getImprint() {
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
        return C6829as.m4030a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void read(AbstractC6870bu abstractC6870bu) {
        schemes.get(abstractC6870bu.mo3851D()).mo2949b().mo2952b(abstractC6870bu, this);
    }

    public Response setImprint(C7127d c7127d) {
        this.imprint = c7127d;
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
        this.__isset_bitfield = C6829as.m4029a(this.__isset_bitfield, 0, z);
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
            C7127d c7127d = this.imprint;
            if (c7127d == null) {
                sb.append("null");
            } else {
                sb.append(c7127d);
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
        this.__isset_bitfield = C6829as.m4018b(this.__isset_bitfield, 0);
    }

    public void validate() {
        C7127d c7127d = this.imprint;
        if (c7127d != null) {
            c7127d.m2995l();
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6832av
    public void write(AbstractC6870bu abstractC6870bu) {
        schemes.get(abstractC6870bu.mo3851D()).mo2949b().mo2954a(abstractC6870bu, this);
    }
}
