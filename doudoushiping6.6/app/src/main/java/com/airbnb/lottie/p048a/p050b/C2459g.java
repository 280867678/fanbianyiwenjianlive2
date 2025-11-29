package com.airbnb.lottie.p048a.p050b;

import android.graphics.Path;
import com.airbnb.lottie.model.content.C2585h;
import com.airbnb.lottie.model.content.Mask;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.a.b.g */
/* loaded from: classes2.dex */
public class C2459g {

    /* renamed from: a */
    private final List<AbstractC2452a<C2585h, Path>> f4728a;

    /* renamed from: b */
    private final List<AbstractC2452a<Integer, Integer>> f4729b;

    /* renamed from: c */
    private final List<Mask> f4730c;

    public C2459g(List<Mask> list) {
        this.f4730c = list;
        this.f4728a = new ArrayList(list.size());
        this.f4729b = new ArrayList(list.size());
        for (int i = 0; i < list.size(); i++) {
            this.f4728a.add(list.get(i).m67352b().mo67358a());
            this.f4729b.add(list.get(i).m67351c().mo67358a());
        }
    }

    /* renamed from: a */
    public List<Mask> m67686a() {
        return this.f4730c;
    }

    /* renamed from: b */
    public List<AbstractC2452a<C2585h, Path>> m67685b() {
        return this.f4728a;
    }

    /* renamed from: c */
    public List<AbstractC2452a<Integer, Integer>> m67684c() {
        return this.f4729b;
    }
}
