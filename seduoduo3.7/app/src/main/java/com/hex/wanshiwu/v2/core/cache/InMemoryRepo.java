package com.hex.wanshiwu.v2.core.cache;

import com.hex.entity.Banner;
import com.hex.wanshiwu.v2.VideoADConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.core.cache.InMemoryRepo */
/* loaded from: classes2.dex */
public class InMemoryRepo {

    /* renamed from: a */
    public static InMemoryRepo f29011a;

    /* renamed from: b */
    public List<Banner> f29012b = new ArrayList();

    /* renamed from: c */
    public List<Banner> f29013c = new ArrayList();

    /* renamed from: d */
    public VideoADConfig f29014d = null;

    /* renamed from: e */
    public String f29015e = "";

    /* renamed from: f */
    public int f29016f = -1;

    /* renamed from: g */
    public String f29017g = "";

    /* renamed from: h */
    public String f29018h = "";

    /* renamed from: c */
    public static InMemoryRepo m14647c() {
        if (f29011a == null) {
            synchronized (InMemoryRepo.class) {
                if (f29011a == null) {
                    f29011a = new InMemoryRepo();
                }
            }
        }
        return f29011a;
    }

    /* renamed from: a */
    public void m14649a(List<Banner> list) {
        this.f29012b.clear();
        this.f29012b.addAll(list);
    }

    /* renamed from: b */
    public String m14648b() {
        return this.f29015e;
    }

    /* renamed from: d */
    public boolean m14646d() {
        return this.f29016f == 1 && !this.f29015e.isEmpty();
    }

    /* renamed from: a */
    public List<Banner> m14651a() {
        return new ArrayList(this.f29012b);
    }

    /* renamed from: a */
    public void m14650a(int i, String str) {
        this.f29015e = str;
        this.f29016f = i;
    }
}
