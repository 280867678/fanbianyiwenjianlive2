package com.google.android.exoplayer2.extractor.flv;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class ScriptTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public long f15186b = -9223372036854775807L;

    /* renamed from: c */
    public long[] f15187c = new long[0];

    /* renamed from: d */
    public long[] f15188d = new long[0];

    public ScriptTagPayloadReader() {
        super(new DummyTrackOutput());
    }

    /* renamed from: d */
    public static Double m29257d(ParsableByteArray parsableByteArray) {
        return Double.valueOf(Double.longBitsToDouble(parsableByteArray.m25485s()));
    }

    /* renamed from: e */
    public static HashMap<String, Object> m29256e(ParsableByteArray parsableByteArray) {
        int A = parsableByteArray.m25520A();
        HashMap<String, Object> hashMap = new HashMap<>(A);
        for (int i = 0; i < A; i++) {
            String h = m29253h(parsableByteArray);
            Object a = m29262a(parsableByteArray, m29252i(parsableByteArray));
            if (a != null) {
                hashMap.put(h, a);
            }
        }
        return hashMap;
    }

    /* renamed from: f */
    public static HashMap<String, Object> m29255f(ParsableByteArray parsableByteArray) {
        HashMap<String, Object> hashMap = new HashMap<>();
        while (true) {
            String h = m29253h(parsableByteArray);
            int i = m29252i(parsableByteArray);
            if (i == 9) {
                return hashMap;
            }
            Object a = m29262a(parsableByteArray, i);
            if (a != null) {
                hashMap.put(h, a);
            }
        }
    }

    /* renamed from: g */
    public static ArrayList<Object> m29254g(ParsableByteArray parsableByteArray) {
        int A = parsableByteArray.m25520A();
        ArrayList<Object> arrayList = new ArrayList<>(A);
        for (int i = 0; i < A; i++) {
            Object a = m29262a(parsableByteArray, m29252i(parsableByteArray));
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public static String m29253h(ParsableByteArray parsableByteArray) {
        int C = parsableByteArray.m25518C();
        int d = parsableByteArray.m25504d();
        parsableByteArray.m25497g(C);
        return new String(parsableByteArray.m25506c(), d, C);
    }

    /* renamed from: i */
    public static int m29252i(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m25481w();
    }

    /* renamed from: a */
    public long m29263a() {
        return this.f15186b;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: a */
    public boolean mo29250a(ParsableByteArray parsableByteArray) {
        return true;
    }

    /* renamed from: b */
    public long[] m29261b() {
        return this.f15188d;
    }

    /* renamed from: c */
    public long[] m29259c() {
        return this.f15187c;
    }

    @Nullable
    /* renamed from: a */
    public static Object m29262a(ParsableByteArray parsableByteArray, int i) {
        if (i == 0) {
            return m29257d(parsableByteArray);
        }
        if (i == 1) {
            return m29260b(parsableByteArray);
        }
        if (i == 2) {
            return m29253h(parsableByteArray);
        }
        if (i == 3) {
            return m29255f(parsableByteArray);
        }
        if (i == 8) {
            return m29256e(parsableByteArray);
        }
        if (i == 10) {
            return m29254g(parsableByteArray);
        }
        if (i != 11) {
            return null;
        }
        return m29258c(parsableByteArray);
    }

    /* renamed from: c */
    public static Date m29258c(ParsableByteArray parsableByteArray) {
        Date date = new Date((long) m29257d(parsableByteArray).doubleValue());
        parsableByteArray.m25497g(2);
        return date;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    /* renamed from: b */
    public boolean mo29249b(ParsableByteArray parsableByteArray, long j) {
        if (!(m29252i(parsableByteArray) == 2 && "onMetaData".equals(m29253h(parsableByteArray)) && m29252i(parsableByteArray) == 8)) {
            return false;
        }
        HashMap<String, Object> e = m29256e(parsableByteArray);
        Object obj = e.get("duration");
        if (obj instanceof Double) {
            double doubleValue = ((Double) obj).doubleValue();
            if (doubleValue > 0.0d) {
                this.f15186b = (long) (doubleValue * 1000000.0d);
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
                this.f15187c = new long[size];
                this.f15188d = new long[size];
                for (int i = 0; i < size; i++) {
                    Object obj5 = list.get(i);
                    Object obj6 = list2.get(i);
                    if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                        this.f15187c = new long[0];
                        this.f15188d = new long[0];
                        break;
                    }
                    this.f15187c[i] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                    this.f15188d[i] = ((Double) obj5).longValue();
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static Boolean m29260b(ParsableByteArray parsableByteArray) {
        boolean z = true;
        if (parsableByteArray.m25481w() != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
