package tencent.p187f8;

import java.util.LinkedHashSet;
import tencent.p768y0.Fragment;

/* renamed from: tencent.f8.x */
/* loaded from: classes.dex */
public abstract class PickerFragment<S> extends Fragment {

    /* renamed from: e0 */
    public final LinkedHashSet<OnSelectionChangedListener<S>> f9137e0 = new LinkedHashSet<>();

    /* renamed from: Y0 */
    public boolean mo8609Y0(OnSelectionChangedListener<S> wVar) {
        return this.f9137e0.add(wVar);
    }
}
