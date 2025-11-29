package com.chad.library.adapter.base;

import com.google.android.exoplayer2.util.C1728ow;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.oOO0OO;
import com.google.android.exoplayer2.util.oOO0OO0O;
import com.google.android.exoplayer2.util.oOO0OOO;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class BaseNodeAdapter extends BaseProviderMultiAdapter<oOO0OO> {
    public final HashSet<Integer> OooOoo0;

    public BaseNodeAdapter() {
        this(null, 1, null);
    }

    public /* synthetic */ BaseNodeAdapter(List list, int i, C1728ow owVar) {
        this((i & 1) != 0 ? null : list);
    }

    public static /* synthetic */ List o00ooo(BaseNodeAdapter baseNodeAdapter, Collection collection, Boolean bool, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                bool = null;
            }
            return baseNodeAdapter.o00o0O(collection, bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: flatData");
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OooO0Oo(Collection<? extends oOO0OO> collection) {
        C1907tw.OooO0o(collection, "newData");
        super.OooO0Oo(o00ooo(this, collection, null, 2, null));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public boolean Oooo0oO(int i) {
        return super.Oooo0oO(i) || this.OooOoo0.contains(Integer.valueOf(i));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    public void OoooOoo(Collection<? extends oOO0OO> collection) {
        if (collection == null) {
            collection = new ArrayList<>();
        }
        super.OoooOoo(o00ooo(this, collection, null, 2, null));
    }

    public final List<oOO0OO> o00o0O(Collection<? extends oOO0OO> collection, Boolean bool) {
        oOO0OO OooO00o;
        ArrayList arrayList = new ArrayList();
        for (oOO0OO ooo0oo : collection) {
            arrayList.add(ooo0oo);
            boolean z = false;
            if (ooo0oo instanceof oOO0OO0O) {
                if (C1907tw.OooO00o(bool, Boolean.TRUE) || ((oOO0OO0O) ooo0oo).OooO0O0()) {
                    List<oOO0OO> OooO00o2 = ooo0oo.OooO00o();
                    if (OooO00o2 == null || OooO00o2.isEmpty()) {
                        z = true;
                    }
                    if (!z) {
                        arrayList.addAll(o00o0O(OooO00o2, bool));
                    }
                }
                if (bool != null) {
                    ((oOO0OO0O) ooo0oo).OooO0OO(bool.booleanValue());
                }
            } else {
                List<oOO0OO> OooO00o3 = ooo0oo.OooO00o();
                if (OooO00o3 == null || OooO00o3.isEmpty()) {
                    z = true;
                }
                if (!z) {
                    arrayList.addAll(o00o0O(OooO00o3, bool));
                }
            }
            if ((ooo0oo instanceof oOO0OOO) && (OooO00o = ((oOO0OOO) ooo0oo).OooO00o()) != null) {
                arrayList.add(OooO00o);
            }
        }
        return arrayList;
    }

    public BaseNodeAdapter(List<oOO0OO> list) {
        super(null);
        this.OooOoo0 = new HashSet<>();
        if (!(list == null || list.isEmpty())) {
            OooOOoo().addAll(o00ooo(this, list, null, 2, null));
        }
    }
}
