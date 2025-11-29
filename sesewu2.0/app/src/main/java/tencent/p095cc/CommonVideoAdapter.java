package tencent.p095cc;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import tencent.p182f3.BaseQuickAdapter;

/* renamed from: tencent.cc.a */
/* loaded from: classes.dex */
public abstract class CommonVideoAdapter<T, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonVideoAdapter(int i, List list, int i2) {
        super(i, null);
        int i3 = i2 & 2;
        this.f8759h = new CommonVideoGridSpanSizeLookup();
    }
}
