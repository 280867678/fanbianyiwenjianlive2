package com.liulishuo.okdownload.p380a.p381a;

import android.util.SparseArray;
import com.liulishuo.okdownload.DownloadTask;
import java.util.HashMap;

/* renamed from: com.liulishuo.okdownload.a.a.f */
/* loaded from: classes.dex */
public class KeyToIdMap {

    /* renamed from: a */
    private final HashMap<String, Integer> f16714a;

    /* renamed from: b */
    private final SparseArray<String> f16715b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public KeyToIdMap() {
        this(new HashMap(), new SparseArray());
    }

    KeyToIdMap(HashMap<String, Integer> hashMap, SparseArray<String> sparseArray) {
        this.f16714a = hashMap;
        this.f16715b = sparseArray;
    }

    /* renamed from: a */
    public Integer m7281a(DownloadTask cVar) {
        Integer num = this.f16714a.get(m7279b(cVar));
        if (num != null) {
            return num;
        }
        return null;
    }

    /* renamed from: a */
    public void m7282a(int i) {
        String str = this.f16715b.get(i);
        if (str != null) {
            this.f16714a.remove(str);
            this.f16715b.remove(i);
        }
    }

    /* renamed from: a */
    public void m7280a(DownloadTask cVar, int i) {
        String b = m7279b(cVar);
        this.f16714a.put(b, Integer.valueOf(i));
        this.f16715b.put(i, b);
    }

    /* renamed from: b */
    String m7279b(DownloadTask cVar) {
        return cVar.mo7035i() + cVar.m7054h() + cVar.mo7036d();
    }
}
