package com.liulishuo.okdownload.p380a.p381a;

import android.util.SparseArray;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.p380a.IdentifiedTask;
import com.liulishuo.okdownload.p380a.p382b.EndCause;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.liulishuo.okdownload.a.a.d */
/* loaded from: classes.dex */
public class BreakpointStoreOnCache implements DownloadStore {

    /* renamed from: a */
    private final SparseArray<BreakpointInfo> f16708a;

    /* renamed from: b */
    private final HashMap<String, String> f16709b;

    /* renamed from: c */
    private final KeyToIdMap f16710c;

    /* renamed from: d */
    private final SparseArray<IdentifiedTask> f16711d;

    /* renamed from: e */
    private final List<Integer> f16712e;

    /* renamed from: f */
    private final List<Integer> f16713f;

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public boolean mo7298a() {
        return true;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: d */
    public void mo7286d(int i) {
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: e */
    public BreakpointInfo mo7285e(int i) {
        return null;
    }

    public BreakpointStoreOnCache() {
        this(new SparseArray(), new ArrayList(), new HashMap());
    }

    public BreakpointStoreOnCache(SparseArray<BreakpointInfo> sparseArray, List<Integer> list, HashMap<String, String> hashMap) {
        this.f16711d = new SparseArray<>();
        this.f16708a = sparseArray;
        this.f16713f = list;
        this.f16709b = hashMap;
        this.f16710c = new KeyToIdMap();
        int size = sparseArray.size();
        this.f16712e = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            this.f16712e.add(Integer.valueOf(sparseArray.valueAt(i).f16699a));
        }
        Collections.sort(this.f16712e);
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public BreakpointInfo mo7297a(int i) {
        return this.f16708a.get(i);
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public BreakpointInfo mo7295a(DownloadTask cVar) {
        int c = cVar.mo7037c();
        BreakpointInfo bVar = new BreakpointInfo(c, cVar.mo7035i(), cVar.mo7033l(), cVar.mo7036d());
        synchronized (this) {
            this.f16708a.put(c, bVar);
            this.f16711d.remove(c);
        }
        return bVar;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: a */
    public void mo7287a(BreakpointInfo bVar, int i, long j) throws IOException {
        BreakpointInfo bVar2 = this.f16708a.get(bVar.f16699a);
        if (bVar == bVar2) {
            bVar2.m7316a(i).m7323a(j);
            return;
        }
        throw new IOException("Info not on store!");
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public boolean mo7296a(BreakpointInfo bVar) {
        String j = bVar.m7302j();
        if (bVar.m7309c() && j != null) {
            this.f16709b.put(bVar.m7303i(), j);
        }
        BreakpointInfo bVar2 = this.f16708a.get(bVar.f16699a);
        if (bVar2 == null) {
            return false;
        }
        if (bVar2 == bVar) {
            return true;
        }
        synchronized (this) {
            this.f16708a.put(bVar.f16699a, bVar.m7299m());
        }
        return true;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: a */
    public void mo7288a(int i, EndCause aVar, Exception exc) {
        if (aVar == EndCause.COMPLETED) {
            mo7291b(i);
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: f */
    public boolean mo7284f(int i) {
        if (this.f16713f.contains(Integer.valueOf(i))) {
            return false;
        }
        synchronized (this.f16713f) {
            if (this.f16713f.contains(Integer.valueOf(i))) {
                return false;
            }
            this.f16713f.add(Integer.valueOf(i));
            return true;
        }
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.DownloadStore
    /* renamed from: g */
    public boolean mo7283g(int i) {
        boolean remove;
        synchronized (this.f16713f) {
            remove = this.f16713f.remove(Integer.valueOf(i));
        }
        return remove;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: b */
    public synchronized void mo7291b(int i) {
        this.f16708a.remove(i);
        if (this.f16711d.get(i) == null) {
            this.f16712e.remove(Integer.valueOf(i));
        }
        this.f16710c.m7282a(i);
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: b */
    public synchronized int mo7290b(DownloadTask cVar) {
        Integer a = this.f16710c.m7281a(cVar);
        if (a != null) {
            return a.intValue();
        }
        int size = this.f16708a.size();
        for (int i = 0; i < size; i++) {
            BreakpointInfo valueAt = this.f16708a.valueAt(i);
            if (valueAt != null && valueAt.m7313a(cVar)) {
                return valueAt.f16699a;
            }
        }
        int size2 = this.f16711d.size();
        for (int i2 = 0; i2 < size2; i2++) {
            IdentifiedTask valueAt2 = this.f16711d.valueAt(i2);
            if (valueAt2 != null && valueAt2.m7325a(cVar)) {
                return valueAt2.mo7037c();
            }
        }
        int b = m7292b();
        this.f16711d.put(b, cVar.m7066a(b));
        this.f16710c.m7280a(cVar, b);
        return b;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public BreakpointInfo mo7294a(DownloadTask cVar, BreakpointInfo bVar) {
        SparseArray<BreakpointInfo> clone;
        synchronized (this) {
            clone = this.f16708a.clone();
        }
        int size = clone.size();
        for (int i = 0; i < size; i++) {
            BreakpointInfo valueAt = clone.valueAt(i);
            if (valueAt != bVar && valueAt.m7313a(cVar)) {
                return valueAt;
            }
        }
        return null;
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: c */
    public boolean mo7289c(int i) {
        return this.f16713f.contains(Integer.valueOf(i));
    }

    @Override // com.liulishuo.okdownload.p380a.p381a.BreakpointStore
    /* renamed from: a */
    public String mo7293a(String str) {
        return this.f16709b.get(str);
    }

    /* renamed from: b */
    synchronized int m7292b() {
        int i;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i3 >= this.f16712e.size()) {
                i3 = 0;
                break;
            }
            Integer num = this.f16712e.get(i3);
            if (num == null) {
                i2 = i4 + 1;
                break;
            }
            int intValue = num.intValue();
            if (i4 != 0) {
                int i5 = i4 + 1;
                if (intValue != i5) {
                    i2 = i5;
                    break;
                }
                i3++;
                i4 = intValue;
            } else if (intValue != 1) {
                i2 = 1;
                i3 = 0;
                break;
            } else {
                i3++;
                i4 = intValue;
            }
        }
        if (i2 != 0) {
            i = i2;
        } else if (!this.f16712e.isEmpty()) {
            i = 1 + this.f16712e.get(this.f16712e.size() - 1).intValue();
            i3 = this.f16712e.size();
        }
        this.f16712e.add(i3, Integer.valueOf(i));
        return i;
    }
}
