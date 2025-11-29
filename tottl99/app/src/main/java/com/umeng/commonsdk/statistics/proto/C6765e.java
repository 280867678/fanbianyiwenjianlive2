package com.umeng.commonsdk.statistics.proto;

import com.umeng.analytics.pro.AbstractC6463av;
import com.umeng.analytics.pro.AbstractC6475bc;
import com.umeng.analytics.pro.AbstractC6501bu;
import com.umeng.analytics.pro.AbstractC6511cc;
import com.umeng.analytics.pro.AbstractC6512cd;
import com.umeng.analytics.pro.AbstractC6513ce;
import com.umeng.analytics.pro.AbstractC6514cf;
import com.umeng.analytics.pro.C6460as;
import com.umeng.analytics.pro.C6474bb;
import com.umeng.analytics.pro.C6485bh;
import com.umeng.analytics.pro.C6486bi;
import com.umeng.analytics.pro.C6493bo;
import com.umeng.analytics.pro.C6496bp;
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

/* renamed from: com.umeng.commonsdk.statistics.proto.e */
/* loaded from: classes.dex */
public class C6765e implements AbstractC6463av<C6765e, EnumC6771e>, Serializable, Cloneable {

    /* renamed from: d */
    public static final Map<EnumC6771e, C6485bh> f25311d;

    /* renamed from: e */
    private static final long f25312e = 7501688097813630241L;

    /* renamed from: f */
    private static final C6506bz f25313f = new C6506bz("ImprintValue");

    /* renamed from: g */
    private static final C6496bp f25314g = new C6496bp("value", (byte) 11, 1);

    /* renamed from: h */
    private static final C6496bp f25315h = new C6496bp("ts", (byte) 10, 2);

    /* renamed from: i */
    private static final C6496bp f25316i = new C6496bp("guid", (byte) 11, 3);

    /* renamed from: j */
    private static final Map<Class<? extends AbstractC6511cc>, AbstractC6512cd> f25317j;

    /* renamed from: k */
    private static final int f25318k = 0;

    /* renamed from: a */
    public String f25319a;

    /* renamed from: b */
    public long f25320b;

    /* renamed from: c */
    public String f25321c;

    /* renamed from: l */
    private byte f25322l;

    /* renamed from: m */
    private EnumC6771e[] f25323m;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$a */
    /* loaded from: classes.dex */
    public static class C6767a extends AbstractC6513ce<C6765e> {
        private C6767a() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6765e c6765e) {
            abstractC6501bu.mo23706j();
            while (true) {
                C6496bp mo23708l = abstractC6501bu.mo23708l();
                byte b = mo23708l.f24229b;
                if (b == 0) {
                    abstractC6501bu.mo23707k();
                    c6765e.mo24263k();
                    return;
                }
                short s = mo23708l.f24230c;
                if (s == 1) {
                    if (b == 11) {
                        c6765e.f25319a = abstractC6501bu.mo23722z();
                        c6765e.mo24250a(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else if (s != 2) {
                    if (s == 3 && b == 11) {
                        c6765e.f25321c = abstractC6501bu.mo23722z();
                        c6765e.mo24255c(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                } else {
                    if (b == 10) {
                        c6765e.f25320b = abstractC6501bu.mo23720x();
                        c6765e.mo24253b(true);
                        abstractC6501bu.mo23709m();
                    }
                    C6504bx.m28514a(abstractC6501bu, b);
                    abstractC6501bu.mo23709m();
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6765e c6765e) {
            c6765e.mo24263k();
            abstractC6501bu.mo23690a(C6765e.f25313f);
            if (c6765e.f25319a != null && c6765e.mo24256d()) {
                abstractC6501bu.mo23685a(C6765e.f25314g);
                abstractC6501bu.mo23691a(c6765e.f25319a);
                abstractC6501bu.mo23697c();
            }
            if (c6765e.mo24259g()) {
                abstractC6501bu.mo23685a(C6765e.f25315h);
                abstractC6501bu.mo23684a(c6765e.f25320b);
                abstractC6501bu.mo23697c();
            }
            if (c6765e.f25321c != null && c6765e.mo24262j()) {
                abstractC6501bu.mo23685a(C6765e.f25316i);
                abstractC6501bu.mo23691a(c6765e.f25321c);
                abstractC6501bu.mo23697c();
            }
            abstractC6501bu.mo23699d();
            abstractC6501bu.mo23696b();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$b */
    /* loaded from: classes.dex */
    private static class C6768b implements AbstractC6512cd {
        private C6768b() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6767a mo23590b() {
            return new C6767a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.umeng.commonsdk.statistics.proto.e$c */
    /* loaded from: classes.dex */
    public static class C6769c extends AbstractC6514cf<C6765e> {
        private C6769c() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: a */
        public void mo23586a(AbstractC6501bu abstractC6501bu, C6765e c6765e) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            BitSet bitSet = new BitSet();
            if (c6765e.mo24256d()) {
                bitSet.set(0);
            }
            if (c6765e.mo24259g()) {
                bitSet.set(1);
            }
            if (c6765e.mo24262j()) {
                bitSet.set(2);
            }
            c6508ca.mo23737a(bitSet, 3);
            if (c6765e.mo24256d()) {
                c6508ca.mo23691a(c6765e.f25319a);
            }
            if (c6765e.mo24259g()) {
                c6508ca.mo23684a(c6765e.f25320b);
            }
            if (c6765e.mo24262j()) {
                c6508ca.mo23691a(c6765e.f25321c);
            }
        }

        @Override // com.umeng.analytics.pro.AbstractC6511cc
        /* renamed from: b */
        public void mo23588b(AbstractC6501bu abstractC6501bu, C6765e c6765e) {
            C6508ca c6508ca = (C6508ca) abstractC6501bu;
            BitSet mo23738b = c6508ca.mo23738b(3);
            if (mo23738b.get(0)) {
                c6765e.f25319a = c6508ca.mo23722z();
                c6765e.mo24250a(true);
            }
            if (mo23738b.get(1)) {
                c6765e.f25320b = c6508ca.mo23720x();
                c6765e.mo24253b(true);
            }
            if (mo23738b.get(2)) {
                c6765e.f25321c = c6508ca.mo23722z();
                c6765e.mo24255c(true);
            }
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$d */
    /* loaded from: classes.dex */
    private static class C6770d implements AbstractC6512cd {
        private C6770d() {
        }

        @Override // com.umeng.analytics.pro.AbstractC6512cd
        /* renamed from: a */
        public C6769c mo23590b() {
            return new C6769c();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.proto.e$e */
    /* loaded from: classes.dex */
    public enum EnumC6771e implements AbstractC6475bc {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");
        

        /* renamed from: d */
        private static final Map<String, EnumC6771e> f25327d = new HashMap();

        /* renamed from: e */
        private final short f25329e;

        /* renamed from: f */
        private final String f25330f;

        static {
            Iterator it = EnumSet.allOf(EnumC6771e.class).iterator();
            while (it.hasNext()) {
                EnumC6771e enumC6771e = (EnumC6771e) it.next();
                f25327d.put(enumC6771e.mo23595b(), enumC6771e);
            }
        }

        EnumC6771e(short s, String str) {
            this.f25329e = s;
            this.f25330f = str;
        }

        /* renamed from: a */
        public static EnumC6771e m29498a(int i) {
            if (i != 1) {
                if (i == 2) {
                    return TS;
                }
                if (i == 3) {
                    return GUID;
                }
                return null;
            }
            return VALUE;
        }

        /* renamed from: a */
        public static EnumC6771e m29499a(String str) {
            return f25327d.get(str);
        }

        /* renamed from: b */
        public static EnumC6771e m29500b(int i) {
            EnumC6771e m29498a = m29498a(i);
            if (m29498a != null) {
                return m29498a;
            }
            throw new IllegalArgumentException("Field " + i + " doesn't exist!");
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: a */
        public short mo23594a() {
            return this.f25329e;
        }

        @Override // com.umeng.analytics.pro.AbstractC6475bc
        /* renamed from: b */
        public String mo23595b() {
            return this.f25330f;
        }
    }

    static {
        HashMap hashMap = new HashMap();
        f25317j = hashMap;
        hashMap.put(AbstractC6513ce.class, new C6768b());
        hashMap.put(AbstractC6514cf.class, new C6770d());
        EnumMap enumMap = new EnumMap(EnumC6771e.class);
        enumMap.put((EnumMap) EnumC6771e.VALUE, (EnumC6771e) new C6485bh("value", (byte) 2, new C6486bi((byte) 11)));
        enumMap.put((EnumMap) EnumC6771e.TS, (EnumC6771e) new C6485bh("ts", (byte) 2, new C6486bi((byte) 10)));
        enumMap.put((EnumMap) EnumC6771e.GUID, (EnumC6771e) new C6485bh("guid", (byte) 2, new C6486bi((byte) 11)));
        Map<EnumC6771e, C6485bh> unmodifiableMap = Collections.unmodifiableMap(enumMap);
        f25311d = unmodifiableMap;
        C6485bh.m28349a(C6765e.class, unmodifiableMap);
    }

    public C6765e() {
        this.f25322l = (byte) 0;
        this.f25323m = new EnumC6771e[]{EnumC6771e.VALUE, EnumC6771e.TS, EnumC6771e.GUID};
    }

    public C6765e(long j, String str) {
        this();
        this.f25320b = j;
        mo24253b(true);
        this.f25321c = str;
    }

    public C6765e(C6765e c6765e) {
        this.f25322l = (byte) 0;
        this.f25323m = new EnumC6771e[]{EnumC6771e.VALUE, EnumC6771e.TS, EnumC6771e.GUID};
        this.f25322l = c6765e.f25322l;
        if (c6765e.mo24256d()) {
            this.f25319a = c6765e.f25319a;
        }
        this.f25320b = c6765e.f25320b;
        if (c6765e.mo24262j()) {
            this.f25321c = c6765e.f25321c;
        }
    }

    /* renamed from: a */
    private void m29462a(ObjectInputStream objectInputStream) {
        try {
            this.f25322l = (byte) 0;
            read(new C6493bo(new C6515cg(objectInputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    /* renamed from: a */
    private void m29463a(ObjectOutputStream objectOutputStream) {
        try {
            write(new C6493bo(new C6515cg(objectOutputStream)));
        } catch (C6474bb e) {
            throw new IOException(e.getMessage());
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public EnumC6771e fieldForId(int i) {
        return EnumC6771e.m29498a(i);
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    /* renamed from: a */
    public C6765e deepCopy() {
        return new C6765e(this);
    }

    /* renamed from: a */
    public C6765e mo24248a(long j) {
        this.f25320b = j;
        mo24253b(true);
        return this;
    }

    /* renamed from: a */
    public C6765e mo24249a(String str) {
        this.f25319a = str;
        return this;
    }

    /* renamed from: a */
    public void mo24250a(boolean z) {
        if (!z) {
            this.f25319a = null;
        }
    }

    /* renamed from: b */
    public C6765e mo24251b(String str) {
        this.f25321c = str;
        return this;
    }

    /* renamed from: b */
    public String mo24252b() {
        return this.f25319a;
    }

    /* renamed from: b */
    public void mo24253b(boolean z) {
        this.f25322l = C6460as.m28239a(this.f25322l, 0, z);
    }

    /* renamed from: c */
    public void mo24254c() {
        this.f25319a = null;
    }

    /* renamed from: c */
    public void mo24255c(boolean z) {
        if (!z) {
            this.f25321c = null;
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void clear() {
        this.f25319a = null;
        mo24253b(false);
        this.f25320b = 0L;
        this.f25321c = null;
    }

    /* renamed from: d */
    public boolean mo24256d() {
        return this.f25319a != null;
    }

    /* renamed from: e */
    public long mo24257e() {
        return this.f25320b;
    }

    /* renamed from: f */
    public void mo24258f() {
        this.f25322l = C6460as.m28251b(this.f25322l, 0);
    }

    /* renamed from: g */
    public boolean mo24259g() {
        return C6460as.m28247a(this.f25322l, 0);
    }

    /* renamed from: h */
    public String mo24260h() {
        return this.f25321c;
    }

    /* renamed from: i */
    public void mo24261i() {
        this.f25321c = null;
    }

    /* renamed from: j */
    public boolean mo24262j() {
        return this.f25321c != null;
    }

    /* renamed from: k */
    public void mo24263k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void read(AbstractC6501bu abstractC6501bu) {
        f25317j.get(abstractC6501bu.mo23732D()).mo23590b().mo23588b(abstractC6501bu, this);
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("ImprintValue(");
        if (mo24256d()) {
            sb.append("value:");
            String str = this.f25319a;
            if (str == null) {
                sb.append("null");
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f25320b);
        sb.append(", ");
        sb.append("guid:");
        String str2 = this.f25321c;
        if (str2 == null) {
            sb.append("null");
        } else {
            sb.append(str2);
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // com.umeng.analytics.pro.AbstractC6463av
    public void write(AbstractC6501bu abstractC6501bu) {
        f25317j.get(abstractC6501bu.mo23732D()).mo23590b().mo23586a(abstractC6501bu, this);
    }
}
