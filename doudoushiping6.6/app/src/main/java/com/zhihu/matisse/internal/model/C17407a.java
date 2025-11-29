package com.zhihu.matisse.internal.model;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.C17400b;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.p455a.C17390d;
import com.zhihu.matisse.internal.p455a.C17391e;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: com.zhihu.matisse.internal.model.a */
/* loaded from: classes5.dex */
public class C17407a {

    /* renamed from: a */
    public static final String f55309a = "state_selection";

    /* renamed from: b */
    public static final String f55310b = "state_collection_type";

    /* renamed from: c */
    public static final int f55311c = 0;

    /* renamed from: d */
    public static final int f55312d = 1;

    /* renamed from: e */
    public static final int f55313e = 2;

    /* renamed from: f */
    public static final int f55314f = 3;

    /* renamed from: g */
    private final Context f55315g;

    /* renamed from: h */
    private Set<Item> f55316h;

    /* renamed from: i */
    private int f55317i = 0;

    public C17407a(Context context) {
        this.f55315g = context;
    }

    /* renamed from: a */
    public void m18392a(Bundle bundle) {
        if (bundle == null) {
            this.f55316h = new LinkedHashSet();
            return;
        }
        this.f55316h = new LinkedHashSet(bundle.getParcelableArrayList("state_selection"));
        this.f55317i = bundle.getInt("state_collection_type", 0);
    }

    /* renamed from: a */
    public void m18389a(List<Item> list) {
        this.f55316h.addAll(list);
    }

    /* renamed from: b */
    public void m18387b(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f55316h));
        bundle.putInt("state_collection_type", this.f55317i);
    }

    /* renamed from: a */
    public Bundle m18393a() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f55316h));
        bundle.putInt("state_collection_type", this.f55317i);
        return bundle;
    }

    /* renamed from: a */
    public boolean m18391a(Item item) {
        if (!m18380e(item)) {
            boolean add = this.f55316h.add(item);
            if (add) {
                int i = this.f55317i;
                if (i == 0) {
                    if (item.m18426c()) {
                        this.f55317i = 1;
                    } else if (item.m18424e()) {
                        this.f55317i = 2;
                    }
                } else if (i == 1) {
                    if (item.m18424e()) {
                        this.f55317i = 3;
                    }
                } else if (i == 2 && item.m18426c()) {
                    this.f55317i = 3;
                }
            }
            return add;
        }
        throw new IllegalArgumentException("Can't select images and videos at the same time.");
    }

    /* renamed from: b */
    public boolean m18386b(Item item) {
        boolean remove = this.f55316h.remove(item);
        if (remove) {
            if (this.f55316h.size() == 0) {
                this.f55317i = 0;
            } else if (this.f55317i == 3) {
                m18373k();
            }
        }
        return remove;
    }

    /* renamed from: b */
    public void m18388b() {
        this.f55316h.clear();
        if (this.f55316h.size() == 0) {
            this.f55317i = 0;
        } else if (this.f55317i == 3) {
            m18373k();
        }
    }

    /* renamed from: a */
    public void m18390a(ArrayList<Item> arrayList, int i) {
        if (arrayList.size() == 0) {
            this.f55317i = 0;
        } else {
            this.f55317i = i;
        }
        this.f55316h.clear();
        this.f55316h.addAll(arrayList);
    }

    /* renamed from: c */
    public List<Item> m18385c() {
        return new ArrayList(this.f55316h);
    }

    /* renamed from: d */
    public List<Uri> m18383d() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f55316h) {
            arrayList.add(item.m18429a());
        }
        return arrayList;
    }

    /* renamed from: e */
    public List<String> m18381e() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f55316h) {
            arrayList.add(C17390d.m18488a(this.f55315g, item.m18429a()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public boolean m18379f() {
        Set<Item> set = this.f55316h;
        return set == null || set.isEmpty();
    }

    /* renamed from: c */
    public boolean m18384c(Item item) {
        return this.f55316h.contains(item);
    }

    /* renamed from: d */
    public C17400b m18382d(Item item) {
        String str;
        if (m18377g()) {
            int j = m18374j();
            try {
                str = this.f55315g.getString(C17369R.string.error_over_count, Integer.valueOf(j));
            } catch (Resources.NotFoundException unused) {
                str = this.f55315g.getString(C17369R.string.error_over_count, Integer.valueOf(j));
            }
            return new C17400b(str);
        } else if (m18380e(item)) {
            return new C17400b(this.f55315g.getString(C17369R.string.error_type_conflict));
        } else {
            return C17391e.m18481a(this.f55315g, item);
        }
    }

    /* renamed from: g */
    public boolean m18377g() {
        return this.f55316h.size() == C17402c.m18420a().f55259g;
    }

    /* renamed from: j */
    private int m18374j() {
        C17402c a = C17402c.m18420a();
        if (a.f55259g > 0) {
            return a.f55259g;
        }
        int i = this.f55317i;
        if (i == 1) {
            return a.f55260h;
        }
        if (i == 2) {
            return a.f55261i;
        }
        return a.f55259g;
    }

    /* renamed from: h */
    public int m18376h() {
        return this.f55317i;
    }

    /* renamed from: k */
    private void m18373k() {
        boolean z = false;
        boolean z2 = false;
        for (Item item : this.f55316h) {
            if (item.m18426c() && !z) {
                z = true;
            }
            if (item.m18424e() && !z2) {
                z2 = true;
            }
        }
        if (z && z2) {
            this.f55317i = 3;
        } else if (z) {
            this.f55317i = 1;
        } else if (z2) {
            this.f55317i = 2;
        }
    }

    /* renamed from: e */
    public boolean m18380e(Item item) {
        int i;
        int i2;
        if (C17402c.m18420a().f55254b) {
            if (item.m18426c() && ((i2 = this.f55317i) == 2 || i2 == 3)) {
                return true;
            }
            if (item.m18424e() && ((i = this.f55317i) == 1 || i == 3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public int m18375i() {
        return this.f55316h.size();
    }

    /* renamed from: f */
    public int m18378f(Item item) {
        int indexOf = new ArrayList(this.f55316h).indexOf(item);
        if (indexOf == -1) {
            return Integer.MIN_VALUE;
        }
        return indexOf + 1;
    }
}
