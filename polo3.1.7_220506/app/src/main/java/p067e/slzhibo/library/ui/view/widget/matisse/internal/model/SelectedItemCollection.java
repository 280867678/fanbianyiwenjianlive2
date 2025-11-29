package p067e.slzhibo.library.ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.C5919c;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils;

/* renamed from: e.t.a.h.f.k.w.e.b.a */
/* loaded from: classes2.dex */
public class SelectedItemCollection {

    /* renamed from: a */
    public final Context f19729a;

    /* renamed from: b */
    public Set<Item> f19730b;

    /* renamed from: c */
    public int f19731c = 0;

    public SelectedItemCollection(Context context) {
        this.f19729a = context;
    }

    /* renamed from: a */
    public void m2021a(Bundle bundle) {
        if (bundle == null) {
            this.f19730b = new LinkedHashSet();
            return;
        }
        this.f19730b = new LinkedHashSet(bundle.getParcelableArrayList("state_selection"));
        this.f19731c = bundle.getInt("state_collection_type", 0);
    }

    /* renamed from: b */
    public void m2017b(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f19730b));
        bundle.putInt("state_collection_type", this.f19731c);
    }

    /* renamed from: c */
    public List<Uri> m2015c() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f19730b) {
            arrayList.add(item.m13796n());
        }
        return arrayList;
    }

    /* renamed from: d */
    public boolean m2012d(Item item) {
        return this.f19730b.contains(item);
    }

    /* renamed from: e */
    public boolean m2010e(Item item) {
        boolean remove = this.f19730b.remove(item);
        if (remove) {
            if (this.f19730b.size() == 0) {
                this.f19731c = 0;
            } else if (this.f19731c == 3) {
                m2006h();
            }
        }
        return remove;
    }

    /* renamed from: f */
    public Bundle m2009f() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f19730b));
        bundle.putInt("state_collection_type", this.f19731c);
        return bundle;
    }

    /* renamed from: g */
    public boolean m2007g() {
        return this.f19730b.size() == m2011e();
    }

    /* renamed from: h */
    public final void m2006h() {
        boolean z = false;
        boolean z2 = false;
        for (Item item : this.f19730b) {
            if (item.m13793q() && !z) {
                z = true;
            }
            if (item.m13792r() && !z2) {
                z2 = true;
            }
        }
        if (z && z2) {
            this.f19731c = 3;
        } else if (z) {
            this.f19731c = 1;
        } else if (z2) {
            this.f19731c = 2;
        }
    }

    /* renamed from: d */
    public int m2013d() {
        return this.f19730b.size();
    }

    /* renamed from: b */
    public List<String> m2018b() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f19730b) {
            arrayList.add(C5919c.m1989a(this.f19729a, item.m13796n()));
        }
        return arrayList;
    }

    /* renamed from: c */
    public IncapableCause m2014c(Item item) {
        String str;
        if (m2007g()) {
            int e = m2011e();
            try {
                str = this.f19729a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e));
            } catch (Resources.NotFoundException unused) {
                str = this.f19729a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e));
            } catch (NoClassDefFoundError unused2) {
                str = this.f19729a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e));
            }
            return new IncapableCause(str);
        } else if (m2008f(item)) {
            return new IncapableCause(this.f19729a.getString(R$string.fq_matisse_error_type_conflict));
        } else {
            return PhotoMetadataUtils.m1982a(this.f19729a, item);
        }
    }

    /* renamed from: f */
    public boolean m2008f(Item item) {
        int i;
        int i2;
        if (SelectionSpec.m2024g().f19707b) {
            if (item.m13793q() && ((i2 = this.f19731c) == 2 || i2 == 3)) {
                return true;
            }
            if (item.m13792r() && ((i = this.f19731c) == 1 || i == 3)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public boolean m2020a(Item item) {
        if (!m2008f(item)) {
            boolean add = this.f19730b.add(item);
            if (add) {
                int i = this.f19731c;
                if (i == 0) {
                    if (item.m13793q()) {
                        this.f19731c = 1;
                    } else if (item.m13792r()) {
                        this.f19731c = 2;
                    }
                } else if (i == 1) {
                    if (item.m13792r()) {
                        this.f19731c = 3;
                    }
                } else if (i == 2 && item.m13793q()) {
                    this.f19731c = 3;
                }
            }
            return add;
        }
        throw new IllegalArgumentException("Can't select images and videos at the same time.");
    }

    /* renamed from: b */
    public int m2016b(Item item) {
        int indexOf = new ArrayList(this.f19730b).indexOf(item);
        if (indexOf == -1) {
            return Integer.MIN_VALUE;
        }
        return indexOf + 1;
    }

    /* renamed from: e */
    public final int m2011e() {
        SelectionSpec g = SelectionSpec.m2024g();
        int i = g.f19712g;
        if (i > 0) {
            return i;
        }
        int i2 = this.f19731c;
        if (i2 == 1) {
            return g.f19713h;
        }
        return i2 == 2 ? g.f19714i : i;
    }

    /* renamed from: a */
    public void m2019a(ArrayList<Item> arrayList, int i) {
        if (arrayList.size() == 0) {
            this.f19731c = 0;
        } else {
            this.f19731c = i;
        }
        this.f19730b.clear();
        this.f19730b.addAll(arrayList);
    }

    /* renamed from: a */
    public List<Item> m2022a() {
        return new ArrayList(this.f19730b);
    }
}
