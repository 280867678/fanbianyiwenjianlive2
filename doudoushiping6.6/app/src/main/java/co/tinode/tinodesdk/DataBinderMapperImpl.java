package co.tinode.tinodesdk;

import android.databinding.AbstractC0177j;
import android.databinding.DataBindingComponent;
import android.databinding.ViewDataBinding;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import co.tinode.tinodesdk.databinding.JccoreBgaBaseadapterItemDatabindingDummyBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC0177j {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(1);
    private static final int LAYOUT_JCCOREBGABASEADAPTERITEMDATABINDINGDUMMY = 1;

    static {
        INTERNAL_LAYOUT_ID_LOOKUP.put(C1908R.C1912layout.jccore_bga_baseadapter_item_databinding_dummy, 1);
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View view, int i) {
        int i2 = INTERNAL_LAYOUT_ID_LOOKUP.get(i);
        if (i2 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        } else if (i2 != 1) {
            return null;
        } else {
            if ("layout/jccore_bga_baseadapter_item_databinding_dummy_0".equals(tag)) {
                return new JccoreBgaBaseadapterItemDatabindingDummyBindingImpl(dataBindingComponent, view);
            }
            throw new IllegalArgumentException("The tag for jccore_bga_baseadapter_item_databinding_dummy is invalid. Received: " + tag);
        }
    }

    @Override // android.databinding.AbstractC0177j
    public ViewDataBinding getDataBinder(DataBindingComponent dataBindingComponent, View[] viewArr, int i) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // android.databinding.AbstractC0177j
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // android.databinding.AbstractC0177j
    public String convertBrIdToString(int i) {
        return InnerBrLookup.sKeys.get(i);
    }

    @Override // android.databinding.AbstractC0177j
    public List<AbstractC0177j> collectDependencies() {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.android.databinding.library.baseAdapters.DataBinderMapperImpl());
        return arrayList;
    }

    /* loaded from: classes2.dex */
    private static class InnerBrLookup {
        static final SparseArray<String> sKeys = new SparseArray<>(4);

        private InnerBrLookup() {
        }

        static {
            sKeys.put(0, "_all");
            sKeys.put(1, "itemEventHandler");
            sKeys.put(2, "model");
            sKeys.put(3, "viewHolder");
        }
    }

    /* loaded from: classes2.dex */
    private static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys = new HashMap<>(1);

        private InnerLayoutIdLookup() {
        }

        static {
            sKeys.put("layout/jccore_bga_baseadapter_item_databinding_dummy_0", Integer.valueOf(C1908R.C1912layout.jccore_bga_baseadapter_item_databinding_dummy));
        }
    }
}
