package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6490av;
import com.umeng.analytics.pro.AbstractC6502bc;
import com.umeng.analytics.pro.AbstractC6528bu;
import com.umeng.analytics.pro.AbstractC6538cc;
import com.umeng.analytics.pro.AbstractC6539cd;
import com.umeng.analytics.pro.AbstractC6540ce;
import com.umeng.analytics.pro.AbstractC6541cf;
import com.umeng.analytics.pro.C6475am;
import com.umeng.analytics.pro.C6487as;
import com.umeng.analytics.pro.C6501bb;
import com.umeng.analytics.pro.C6512bh;
import com.umeng.analytics.pro.C6513bi;
import com.umeng.analytics.pro.C6517bm;
import com.umeng.analytics.pro.C6520bo;
import com.umeng.analytics.pro.C6523bp;
import com.umeng.analytics.pro.C6529bv;
import com.umeng.analytics.pro.C6531bx;
import com.umeng.analytics.pro.C6533bz;
import com.umeng.analytics.pro.C6535ca;
import com.umeng.analytics.pro.C6542cg;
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
public class Response implements AbstractC6490av<Response, EnumC6763e>, Serializable, Cloneable {
    private static final int __RESP_CODE_ISSET_ID = 0;
    public static final Map<EnumC6763e, C6512bh> metaDataMap;
    private static final Map<Class<? extends AbstractC6538cc>, AbstractC6539cd> schemes;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C6785d imprint;
    public String msg;
    private EnumC6763e[] optionals;
    public int resp_code;
    private static final C6533bz STRUCT_DESC = new C6533bz("Response");
    private static final C6523bp RESP_CODE_FIELD_DESC = new C6523bp("resp_code", (byte) 8, 1);
    private static final C6523bp MSG_FIELD_DESC = new C6523bp("msg", (byte) 11, 2);
    private static final C6523bp IMPRINT_FIELD_DESC = new C6523bp(C6475am.f26129X, (byte) 12, 3);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes.dex */
    public static class C6759a extends AbstractC6540ce<Response> {
        private C6759a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2823b(AbstractC6528bu abstractC6528bu, Response response) {
            abstractC6528bu.mo3744j();
            while (true) {
                C6523bp mo3742l = abstractC6528bu.mo3742l();
                byte b = mo3742l.f26390b;
                if (b == 0) {
                    break;
                }
                short s = mo3742l.f26391c;
                if (s == 1) {
                    if (b == 8) {
                        response.resp_code = abstractC6528bu.mo3731w();
                        response.setResp_codeIsSet(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else if (s != 2) {
                    if (s == 3 && b == 12) {
                        C6785d c6785d = new C6785d();
                        response.imprint = c6785d;
                        c6785d.read(abstractC6528bu);
                        response.setImprintIsSet(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                } else {
                    if (b == 11) {
                        response.msg = abstractC6528bu.mo3728z();
                        response.setMsgIsSet(true);
                        abstractC6528bu.mo3741m();
                    }
                    C6531bx.m3725a(abstractC6528bu, b);
                    abstractC6528bu.mo3741m();
                }
            }
            abstractC6528bu.mo3743k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new C6529bv("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2825a(AbstractC6528bu abstractC6528bu, Response response) {
            response.validate();
            abstractC6528bu.mo3757a(Response.STRUCT_DESC);
            abstractC6528bu.mo3762a(Response.RESP_CODE_FIELD_DESC);
            abstractC6528bu.mo3764a(response.resp_code);
            abstractC6528bu.mo3751c();
            if (response.msg != null && response.isSetMsg()) {
                abstractC6528bu.mo3762a(Response.MSG_FIELD_DESC);
                abstractC6528bu.mo3756a(response.msg);
                abstractC6528bu.mo3751c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                abstractC6528bu.mo3762a(Response.IMPRINT_FIELD_DESC);
                response.imprint.write(abstractC6528bu);
                abstractC6528bu.mo3751c();
            }
            abstractC6528bu.mo3750d();
            abstractC6528bu.mo3752b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes.dex */
    private static class C6760b implements AbstractC6539cd {
        private C6760b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6759a mo2820b() {
            return new C6759a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes.dex */
    public static class C6761c extends AbstractC6541cf<Response> {
        private C6761c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: a */
        public void mo2825a(AbstractC6528bu abstractC6528bu, Response response) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            c6535ca.mo3764a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            c6535ca.m3721a(bitSet, 2);
            if (response.isSetMsg()) {
                c6535ca.mo3756a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(c6535ca);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6538cc
        /* renamed from: b */
        public void mo2823b(AbstractC6528bu abstractC6528bu, Response response) {
            C6535ca c6535ca = (C6535ca) abstractC6528bu;
            response.resp_code = c6535ca.mo3731w();
            response.setResp_codeIsSet(true);
            BitSet m3719b = c6535ca.m3719b(2);
            if (m3719b.get(0)) {
                response.msg = c6535ca.mo3728z();
                response.setMsgIsSet(true);
            }
            if (m3719b.get(1)) {
                C6785d c6785d = new C6785d();
                response.imprint = c6785d;
                c6785d.read(c6535ca);
                response.setImprintIsSet(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes.dex */
    private static class C6762d implements AbstractC6539cd {
        private C6762d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6539cd
        /* renamed from: a */
        public C6761c mo2820b() {
            return new C6761c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes.dex */
    public enum EnumC6763e implements AbstractC6502bc {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C6475am.f26129X);
        

        /* renamed from: d */
        private static final Map<String, EnumC6763e> f28076d = new HashMap();

        /* renamed from: e */
        private final short f28078e;

        /* renamed from: f */
        private final String f28079f;

        static {
            Iterator it = EnumSet.allOf(EnumC6763e.class).iterator();
            while (it.hasNext()) {
                EnumC6763e enumC6763e = (EnumC6763e) it.next();
                f28076d.put(enumC6763e.mo2816b(), enumC6763e);
            }
        }

        EnumC6763e(short s, String str) {
            this.f28078e = s;
            this.f28079f = str;
        }

        /* renamed from: a */
        public static EnumC6763e m3000a(int i) {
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
        public static EnumC6763e m2999a(String str) {
            return f28076d.get(str);
        }

        /* renamed from: b */
        public static EnumC6763e m2998b(int i) {
            EnumC6763e m3000a = m3000a(i);
            if (m3000a != null) {
                return m3000a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: a */
        public short mo2819a() {
            return this.f28078e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6502bc
        /* renamed from: b */
        public String mo2816b() {
            return this.f28079f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        schemes = hashMap;
        hashMap.put(AbstractC6540ce.class, new C6760b());
        hashMap.put(AbstractC6541cf.class, new C6762d());
        EnumMap enumMap = new EnumMap(EnumC6763e.class);
        enumMap.put((EnumMap) EnumC6763e.RESP_CODE, (EnumC6763e) new C6512bh("resp_code", (byte) 1, new C6513bi((byte) 8)));
        enumMap.put((EnumMap) EnumC6763e.MSG, (EnumC6763e) new C6512bh("msg", (byte) 2, new C6513bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6763e.IMPRINT, (EnumC6763e) new C6512bh(C6475am.f26129X, (byte) 2, new C6517bm((byte) 12, C6785d.class)));
        Map<EnumC6763e, C6512bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        metaDataMap = unmodifiableMap;
        C6512bh.m3802a(Response.class, unmodifiableMap);
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC6763e[]{EnumC6763e.MSG, EnumC6763e.IMPRINT};
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC6763e[]{EnumC6763e.MSG, EnumC6763e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C6785d(response.imprint);
        }
    }

    private void readObject(ObjectInputStream objectInputStream) {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C6520bo(new C6542cg(objectInputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6520bo(new C6542cg(objectOutputStream)));
        } catch (C6501bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public AbstractC6490av<Response, EnumC6763e> deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public EnumC6763e fieldForId(int i) {
        return EnumC6763e.m3000a(i);
    }

    public C6785d getImprint() {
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
        return C6487as.m3901a(this.__isset_bitfield, 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void read(AbstractC6528bu abstractC6528bu) {
        schemes.get(abstractC6528bu.mo3722D()).mo2820b().mo2823b(abstractC6528bu, this);
    }

    public Response setImprint(C6785d c6785d) {
        this.imprint = c6785d;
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
        this.__isset_bitfield = C6487as.m3900a(this.__isset_bitfield, 0, z);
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
            C6785d c6785d = this.imprint;
            if (c6785d == null) {
                sb.append("null");
            } else {
                sb.append(c6785d);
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
        this.__isset_bitfield = C6487as.m3889b(this.__isset_bitfield, 0);
    }

    public void validate() {
        C6785d c6785d = this.imprint;
        if (c6785d != null) {
            c6785d.m2866l();
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6490av
    public void write(AbstractC6528bu abstractC6528bu) {
        schemes.get(abstractC6528bu.mo3722D()).mo2820b().mo2825a(abstractC6528bu, this);
    }
}
