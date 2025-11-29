package e.t.a.h.f.k.w.e.b;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.slzhibo.library.R$string;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import e.t.a.h.f.k.w.e.a.b;
import e.t.a.h.f.k.w.e.d.c;
import e.t.a.h.f.k.w.e.d.d;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* compiled from: SelectedItemCollection.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final Context f13648a;

    /* renamed from: b  reason: collision with root package name */
    public Set<Item> f13649b;

    /* renamed from: c  reason: collision with root package name */
    public int f13650c = 0;

    public a(Context context) {
        this.f13648a = context;
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            this.f13649b = new LinkedHashSet();
            return;
        }
        this.f13649b = new LinkedHashSet(bundle.getParcelableArrayList("state_selection"));
        this.f13650c = bundle.getInt("state_collection_type", 0);
    }

    public void b(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f13649b));
        bundle.putInt("state_collection_type", this.f13650c);
    }

    public List<Uri> c() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f13649b) {
            arrayList.add(item.n());
        }
        return arrayList;
    }

    public boolean d(Item item) {
        return this.f13649b.contains(item);
    }

    public boolean e(Item item) {
        boolean remove = this.f13649b.remove(item);
        if (remove) {
            if (this.f13649b.size() == 0) {
                this.f13650c = 0;
            } else if (this.f13650c == 3) {
                h();
            }
        }
        return remove;
    }

    public Bundle f() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList<>(this.f13649b));
        bundle.putInt("state_collection_type", this.f13650c);
        return bundle;
    }

    public boolean g() {
        return this.f13649b.size() == e();
    }

    public final void h() {
        boolean z = false;
        boolean z2 = false;
        for (Item item : this.f13649b) {
            if (item.q() && !z) {
                z = true;
            }
            if (item.r() && !z2) {
                z2 = true;
            }
        }
        if (z && z2) {
            this.f13650c = 3;
        } else if (z) {
            this.f13650c = 1;
        } else if (z2) {
            this.f13650c = 2;
        }
    }

    public int d() {
        return this.f13649b.size();
    }

    public List<String> b() {
        ArrayList arrayList = new ArrayList();
        for (Item item : this.f13649b) {
            arrayList.add(c.a(this.f13648a, item.n()));
        }
        return arrayList;
    }

    public b c(Item item) {
        String str;
        if (g()) {
            int e2 = e();
            try {
                str = this.f13648a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e2));
            } catch (Resources.NotFoundException unused) {
                str = this.f13648a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e2));
            } catch (NoClassDefFoundError unused2) {
                str = this.f13648a.getString(R$string.fq_matisse_error_over_count, Integer.valueOf(e2));
            }
            return new b(str);
        } else if (f(item)) {
            return new b(this.f13648a.getString(R$string.fq_matisse_error_type_conflict));
        } else {
            return d.a(this.f13648a, item);
        }
    }

    public boolean f(Item item) {
        int i2;
        int i3;
        if (e.t.a.h.f.k.w.e.a.c.g().f13639b) {
            if (item.q() && ((i3 = this.f13650c) == 2 || i3 == 3)) {
                return true;
            }
            if (item.r() && ((i2 = this.f13650c) == 1 || i2 == 3)) {
                return true;
            }
        }
        return false;
    }

    public boolean a(Item item) {
        if (!f(item)) {
            boolean add = this.f13649b.add(item);
            if (add) {
                int i2 = this.f13650c;
                if (i2 == 0) {
                    if (item.q()) {
                        this.f13650c = 1;
                    } else if (item.r()) {
                        this.f13650c = 2;
                    }
                } else if (i2 == 1) {
                    if (item.r()) {
                        this.f13650c = 3;
                    }
                } else if (i2 == 2 && item.q()) {
                    this.f13650c = 3;
                }
            }
            return add;
        }
        throw new IllegalArgumentException("Can't select images and videos at the same time.");
    }

    public int b(Item item) {
        int indexOf = new ArrayList(this.f13649b).indexOf(item);
        if (indexOf == -1) {
            return Integer.MIN_VALUE;
        }
        return indexOf + 1;
    }

    public final int e() {
        e.t.a.h.f.k.w.e.a.c g2 = e.t.a.h.f.k.w.e.a.c.g();
        int i2 = g2.f13644g;
        if (i2 > 0) {
            return i2;
        }
        int i3 = this.f13650c;
        if (i3 == 1) {
            return g2.f13645h;
        }
        return i3 == 2 ? g2.f13646i : i2;
    }

    public void a(ArrayList<Item> arrayList, int i2) {
        if (arrayList.size() == 0) {
            this.f13650c = 0;
        } else {
            this.f13650c = i2;
        }
        this.f13649b.clear();
        this.f13649b.addAll(arrayList);
    }

    public List<Item> a() {
        return new ArrayList(this.f13649b);
    }
}
