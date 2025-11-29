package tencent.p215g5;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import tencent.p120d5.DummyTrackOutput;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.g5.d */
/* loaded from: classes.dex */
public final class ScriptTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public long f9637b = -9223372036854775807L;

    /* renamed from: c */
    public long[] f9638c = new long[0];

    /* renamed from: d */
    public long[] f9639d = new long[0];

    public ScriptTagPayloadReader() {
        super(new DummyTrackOutput());
    }

    /* renamed from: d */
    public static Object m8488d(ParsableByteArray b0Var, int i) {
        if (i == 0) {
            return Double.valueOf(Double.longBitsToDouble(b0Var.m718m()));
        }
        boolean z = false;
        if (i == 1) {
            if (b0Var.m711t() == 1) {
                z = true;
            }
            return Boolean.valueOf(z);
        } else if (i == 2) {
            return m8486f(b0Var);
        } else {
            if (i == 3) {
                HashMap hashMap = new HashMap();
                while (true) {
                    String f = m8486f(b0Var);
                    int t = b0Var.m711t();
                    if (t == 9) {
                        return hashMap;
                    }
                    Object d = m8488d(b0Var, t);
                    if (d != null) {
                        hashMap.put(f, d);
                    }
                }
            } else if (i == 8) {
                return m8487e(b0Var);
            } else {
                if (i == 10) {
                    int w = b0Var.m708w();
                    ArrayList arrayList = new ArrayList(w);
                    for (int i2 = 0; i2 < w; i2++) {
                        Object d2 = m8488d(b0Var, b0Var.m711t());
                        if (d2 != null) {
                            arrayList.add(d2);
                        }
                    }
                    return arrayList;
                } else if (i != 11) {
                    return null;
                } else {
                    Date date = new Date((long) Double.valueOf(Double.longBitsToDouble(b0Var.m718m())).doubleValue());
                    b0Var.m731F(2);
                    return date;
                }
            }
        }
    }

    /* renamed from: e */
    public static HashMap<String, Object> m8487e(ParsableByteArray b0Var) {
        int w = b0Var.m708w();
        HashMap<String, Object> hashMap = new HashMap<>(w);
        for (int i = 0; i < w; i++) {
            String f = m8486f(b0Var);
            Object d = m8488d(b0Var, b0Var.m711t());
            if (d != null) {
                hashMap.put(f, d);
            }
        }
        return hashMap;
    }

    /* renamed from: f */
    public static String m8486f(ParsableByteArray b0Var) {
        int y = b0Var.m706y();
        int i = b0Var.f26284b;
        b0Var.m731F(y);
        return new String(b0Var.f26283a, i, y);
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: b */
    public boolean mo8484b(ParsableByteArray b0Var) {
        return true;
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: c */
    public boolean mo8483c(ParsableByteArray b0Var, long j) {
        if (!(b0Var.m711t() == 2 && "onMetaData".equals(m8486f(b0Var)) && b0Var.m711t() == 8)) {
            return false;
        }
        HashMap<String, Object> e = m8487e(b0Var);
        Object obj = e.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f9637b = (long) (doubleValue * 1000000.0d);
            }
        }
        Object obj2 = e.get("keyframes");
        if (obj2 instanceof Map) {
            Map map = (Map) obj2;
            Object obj3 = map.get("filepositions");
            Object obj4 = map.get("times");
            if ((obj3 instanceof List) && (obj4 instanceof List)) {
                List list = (List) obj3;
                List list2 = (List) obj4;
                int size = list2.size();
                this.f9638c = new long[size];
                this.f9639d = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f9638c = new long[0];
                        this.f9639d = new long[0];
                        break;
                    }
                    this.f9638c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f9639d[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }
}
