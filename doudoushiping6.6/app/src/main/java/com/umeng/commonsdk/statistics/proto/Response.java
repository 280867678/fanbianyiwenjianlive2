package com.umeng.commonsdk.statistics.proto;

import com.amazonaws.services.p092s3.internal.Constants;
import com.umeng.commonsdk.proguard.AbstractC16053ax;
import com.umeng.commonsdk.proguard.AbstractC16062g;
import com.umeng.commonsdk.proguard.AbstractC16073l;
import com.umeng.commonsdk.proguard.AbstractC16076o;
import com.umeng.commonsdk.proguard.AbstractC16077p;
import com.umeng.commonsdk.proguard.AbstractC16078q;
import com.umeng.commonsdk.proguard.AbstractC16080s;
import com.umeng.commonsdk.proguard.C16023ac;
import com.umeng.commonsdk.proguard.C16026ae;
import com.umeng.commonsdk.proguard.C16038al;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.proguard.C16042ap;
import com.umeng.commonsdk.proguard.C16043aq;
import com.umeng.commonsdk.proguard.C16056b;
import com.umeng.commonsdk.proguard.C16070i;
import com.umeng.commonsdk.proguard.C16074m;
import com.umeng.commonsdk.proguard.C16079r;
import com.umeng.commonsdk.proguard.C16081t;
import com.umeng.commonsdk.proguard.C16090x;
import com.umeng.commonsdk.proguard.C16091y;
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

/* loaded from: classes3.dex */
public class Response implements AbstractC16073l<Response, EnumC16190e>, Serializable, Cloneable {

    /* renamed from: a */
    private static final C16074m f50389a = new C16074m("Response");

    /* renamed from: b */
    private static final C16056b f50390b = new C16056b("resp_code", (byte) 8, 1);

    /* renamed from: c */
    private static final C16056b f50391c = new C16056b("msg", (byte) 11, 2);

    /* renamed from: d */
    private static final C16056b f50392d = new C16056b(C16041ao.f49841U, (byte) 12, 3);

    /* renamed from: e */
    private static final Map<Class<? extends AbstractC16076o>, AbstractC16077p> f50393e = new HashMap();

    /* renamed from: f */
    private static final int f50394f = 0;
    public static final Map<EnumC16190e, C16090x> metaDataMap;
    private static final long serialVersionUID = -4549277923241195391L;
    private byte __isset_bitfield;
    public C16212d imprint;
    public String msg;
    private EnumC16190e[] optionals;
    public int resp_code;

    static {
        f50393e.put(AbstractC16078q.class, new C16187b());
        f50393e.put(AbstractC16080s.class, new C16189d());
        EnumMap enumMap = new EnumMap(EnumC16190e.class);
        enumMap.put((EnumMap) EnumC16190e.RESP_CODE, (EnumC16190e) new C16090x("resp_code", (byte) 1, new C16091y((byte) 8)));
        enumMap.put((EnumMap) EnumC16190e.MSG, (EnumC16190e) new C16090x("msg", (byte) 2, new C16091y((byte) 11)));
        enumMap.put((EnumMap) EnumC16190e.IMPRINT, (EnumC16190e) new C16090x(C16041ao.f49841U, (byte) 2, new C16023ac((byte) 12, C16212d.class)));
        metaDataMap = Collections.unmodifiableMap(enumMap);
        C16090x.m24169a(Response.class, metaDataMap);
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$e */
    /* loaded from: classes3.dex */
    public enum EnumC16190e implements AbstractC16053ax {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, C16041ao.f49841U);
        

        /* renamed from: d */
        private static final Map<String, EnumC16190e> f50398d = new HashMap();

        /* renamed from: e */
        private final short f50400e;

        /* renamed from: f */
        private final String f50401f;

        static {
            Iterator it2 = EnumSet.allOf(EnumC16190e.class).iterator();
            while (it2.hasNext()) {
                EnumC16190e eVar = (EnumC16190e) it2.next();
                f50398d.put(eVar.mo23534b(), eVar);
            }
        }

        /* renamed from: a */
        public static EnumC16190e m23718a(int i) {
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
        public static EnumC16190e m23716b(int i) {
            EnumC16190e a = m23718a(i);
            if (a != null) {
                return a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        /* renamed from: a */
        public static EnumC16190e m23717a(String str) {
            return f50398d.get(str);
        }

        EnumC16190e(short s, String str) {
            this.f50400e = s;
            this.f50401f = str;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: a */
        public short mo23537a() {
            return this.f50400e;
        }

        @Override // com.umeng.commonsdk.proguard.AbstractC16053ax
        /* renamed from: b */
        public String mo23534b() {
            return this.f50401f;
        }
    }

    public Response() {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC16190e[]{EnumC16190e.MSG, EnumC16190e.IMPRINT};
    }

    public Response(int i) {
        this();
        this.resp_code = i;
        setResp_codeIsSet(true);
    }

    public Response(Response response) {
        this.__isset_bitfield = (byte) 0;
        this.optionals = new EnumC16190e[]{EnumC16190e.MSG, EnumC16190e.IMPRINT};
        this.__isset_bitfield = response.__isset_bitfield;
        this.resp_code = response.resp_code;
        if (response.isSetMsg()) {
            this.msg = response.msg;
        }
        if (response.isSetImprint()) {
            this.imprint = new C16212d(response.imprint);
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public AbstractC16073l<Response, EnumC16190e> deepCopy() {
        return new Response(this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void clear() {
        setResp_codeIsSet(false);
        this.resp_code = 0;
        this.msg = null;
        this.imprint = null;
    }

    public int getResp_code() {
        return this.resp_code;
    }

    public Response setResp_code(int i) {
        this.resp_code = i;
        setResp_codeIsSet(true);
        return this;
    }

    public void unsetResp_code() {
        this.__isset_bitfield = C16042ap.m24397b(this.__isset_bitfield, 0);
    }

    public boolean isSetResp_code() {
        return C16042ap.m24409a(this.__isset_bitfield, 0);
    }

    public void setResp_codeIsSet(boolean z) {
        this.__isset_bitfield = C16042ap.m24408a(this.__isset_bitfield, 0, z);
    }

    public String getMsg() {
        return this.msg;
    }

    public Response setMsg(String str) {
        this.msg = str;
        return this;
    }

    public void unsetMsg() {
        this.msg = null;
    }

    public boolean isSetMsg() {
        return this.msg != null;
    }

    public void setMsgIsSet(boolean z) {
        if (!z) {
            this.msg = null;
        }
    }

    public C16212d getImprint() {
        return this.imprint;
    }

    public Response setImprint(C16212d dVar) {
        this.imprint = dVar;
        return this;
    }

    public void unsetImprint() {
        this.imprint = null;
    }

    public boolean isSetImprint() {
        return this.imprint != null;
    }

    public void setImprintIsSet(boolean z) {
        if (!z) {
            this.imprint = null;
        }
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public EnumC16190e fieldForId(int i) {
        return EnumC16190e.m23718a(i);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void read(AbstractC16062g gVar) throws C16079r {
        f50393e.get(gVar.mo24335D()).mo23539a().mo23543a(gVar, this);
    }

    @Override // com.umeng.commonsdk.proguard.AbstractC16073l
    public void write(AbstractC16062g gVar) throws C16079r {
        f50393e.get(gVar.mo24335D()).mo23539a().mo23541b(gVar, this);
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
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
        }
        if (isSetImprint()) {
            sb.append(", ");
            sb.append("imprint:");
            C16212d dVar = this.imprint;
            if (dVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(dVar);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    public void validate() throws C16079r {
        C16212d dVar = this.imprint;
        if (dVar != null) {
            dVar.m23584l();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            write(new C16026ae(new C16081t(objectOutputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.__isset_bitfield = (byte) 0;
            read(new C16026ae(new C16081t(objectInputStream)));
        } catch (C16079r e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$b */
    /* loaded from: classes3.dex */
    private static class C16187b implements AbstractC16077p {
        private C16187b() {
        }

        /* renamed from: b */
        public C16186a mo23539a() {
            return new C16186a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$a */
    /* loaded from: classes3.dex */
    public static class C16186a extends AbstractC16078q<Response> {
        private C16186a() {
        }

        /* renamed from: a */
        public void mo23543a(AbstractC16062g gVar, Response response) throws C16079r {
            gVar.mo24311j();
            while (true) {
                C16056b l = gVar.mo24309l();
                if (l.f49915b == 0) {
                    break;
                }
                short s = l.f49916c;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            C16070i.m24216a(gVar, l.f49915b);
                        } else if (l.f49915b == 12) {
                            response.imprint = new C16212d();
                            response.imprint.read(gVar);
                            response.setImprintIsSet(true);
                        } else {
                            C16070i.m24216a(gVar, l.f49915b);
                        }
                    } else if (l.f49915b == 11) {
                        response.msg = gVar.mo24295z();
                        response.setMsgIsSet(true);
                    } else {
                        C16070i.m24216a(gVar, l.f49915b);
                    }
                } else if (l.f49915b == 8) {
                    response.resp_code = gVar.mo24298w();
                    response.setResp_codeIsSet(true);
                } else {
                    C16070i.m24216a(gVar, l.f49915b);
                }
                gVar.mo24308m();
            }
            gVar.mo24310k();
            if (response.isSetResp_code()) {
                response.validate();
                return;
            }
            throw new C16038al("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
        }

        /* renamed from: b */
        public void mo23541b(AbstractC16062g gVar, Response response) throws C16079r {
            response.validate();
            gVar.mo24324a(Response.f50389a);
            gVar.mo24329a(Response.f50390b);
            gVar.mo24331a(response.resp_code);
            gVar.mo24318c();
            if (response.msg != null && response.isSetMsg()) {
                gVar.mo24329a(Response.f50391c);
                gVar.mo24323a(response.msg);
                gVar.mo24318c();
            }
            if (response.imprint != null && response.isSetImprint()) {
                gVar.mo24329a(Response.f50392d);
                response.imprint.write(gVar);
                gVar.mo24318c();
            }
            gVar.mo24317d();
            gVar.mo24319b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$d */
    /* loaded from: classes3.dex */
    private static class C16189d implements AbstractC16077p {
        private C16189d() {
        }

        /* renamed from: b */
        public C16188c mo23539a() {
            return new C16188c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.Response$c */
    /* loaded from: classes3.dex */
    public static class C16188c extends AbstractC16080s<Response> {
        private C16188c() {
        }

        /* renamed from: a */
        public void mo23541b(AbstractC16062g gVar, Response response) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            aqVar.mo24331a(response.resp_code);
            BitSet bitSet = new BitSet();
            if (response.isSetMsg()) {
                bitSet.set(0);
            }
            if (response.isSetImprint()) {
                bitSet.set(1);
            }
            aqVar.m24393a(bitSet, 2);
            if (response.isSetMsg()) {
                aqVar.mo24323a(response.msg);
            }
            if (response.isSetImprint()) {
                response.imprint.write(aqVar);
            }
        }

        /* renamed from: b */
        public void mo23543a(AbstractC16062g gVar, Response response) throws C16079r {
            C16043aq aqVar = (C16043aq) gVar;
            response.resp_code = aqVar.mo24298w();
            response.setResp_codeIsSet(true);
            BitSet b = aqVar.m24391b(2);
            if (b.get(0)) {
                response.msg = aqVar.mo24295z();
                response.setMsgIsSet(true);
            }
            if (b.get(1)) {
                response.imprint = new C16212d();
                response.imprint.read(aqVar);
                response.setImprintIsSet(true);
            }
        }
    }
}
