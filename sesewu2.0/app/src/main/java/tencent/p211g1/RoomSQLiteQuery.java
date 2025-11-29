package tencent.p211g1;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import tencent.p335k1.SupportSQLiteProgram;
import tencent.p335k1.SupportSQLiteQuery;

/* renamed from: tencent.g1.j */
/* loaded from: classes.dex */
public class RoomSQLiteQuery implements SupportSQLiteQuery, SupportSQLiteProgram {

    /* renamed from: i */
    public static final TreeMap<Integer, RoomSQLiteQuery> f9560i = new TreeMap<>();

    /* renamed from: a */
    public volatile String f9561a;

    /* renamed from: b */
    public final long[] f9562b;

    /* renamed from: c */
    public final double[] f9563c;

    /* renamed from: d */
    public final String[] f9564d;

    /* renamed from: e */
    public final byte[][] f9565e;

    /* renamed from: f */
    public final int[] f9566f;

    /* renamed from: g */
    public final int f9567g;

    /* renamed from: h */
    public int f9568h;

    public RoomSQLiteQuery(int i) {
        this.f9567g = i;
        int i2 = i + 1;
        this.f9566f = new int[i2];
        this.f9562b = new long[i2];
        this.f9563c = new double[i2];
        this.f9564d = new String[i2];
        this.f9565e = new byte[i2];
    }

    /* renamed from: s */
    public static RoomSQLiteQuery m8501s(String str, int i) {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = f9560i;
        synchronized (treeMap) {
            Map.Entry<Integer, RoomSQLiteQuery> ceilingEntry = treeMap.ceilingEntry(Integer.valueOf(i));
            if (ceilingEntry != null) {
                treeMap.remove(ceilingEntry.getKey());
                RoomSQLiteQuery value = ceilingEntry.getValue();
                value.f9561a = str;
                value.f9568h = i;
                return value;
            }
            RoomSQLiteQuery jVar = new RoomSQLiteQuery(i);
            jVar.f9561a = str;
            jVar.f9568h = i;
            return jVar;
        }
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: O */
    public void mo7261O(int i, long j) {
        this.f9566f[i] = 2;
        this.f9562b[i] = j;
    }

    /* renamed from: Q */
    public void m8502Q() {
        TreeMap<Integer, RoomSQLiteQuery> treeMap = f9560i;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f9567g), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator<Integer> it = treeMap.descendingKeySet().iterator();
                while (true) {
                    size--;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                }
            }
        }
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: X */
    public void mo7260X(int i, byte[] bArr) {
        this.f9566f[i] = 5;
        this.f9565e[i] = bArr;
    }

    @Override // tencent.p335k1.SupportSQLiteQuery
    /* renamed from: b */
    public String mo7552b() {
        return this.f9561a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: o */
    public void mo7259o(int i, String str) {
        this.f9566f[i] = 4;
        this.f9564d[i] = str;
    }

    @Override // tencent.p335k1.SupportSQLiteQuery
    /* renamed from: q */
    public void mo7551q(SupportSQLiteProgram dVar) {
        for (int i = 1; i <= this.f9568h; i++) {
            int i2 = this.f9566f[i];
            if (i2 == 1) {
                dVar.mo7258t(i);
            } else if (i2 == 2) {
                dVar.mo7261O(i, this.f9562b[i]);
            } else if (i2 == 3) {
                dVar.mo7257v(i, this.f9563c[i]);
            } else if (i2 == 4) {
                dVar.mo7259o(i, this.f9564d[i]);
            } else if (i2 == 5) {
                dVar.mo7260X(i, this.f9565e[i]);
            }
        }
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: t */
    public void mo7258t(int i) {
        this.f9566f[i] = 1;
    }

    @Override // tencent.p335k1.SupportSQLiteProgram
    /* renamed from: v */
    public void mo7257v(int i, double d) {
        this.f9566f[i] = 3;
        this.f9563c[i] = d;
    }
}
