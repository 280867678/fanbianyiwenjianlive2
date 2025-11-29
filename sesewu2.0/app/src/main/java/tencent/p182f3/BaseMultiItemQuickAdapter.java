package tencent.p182f3;

import android.util.SparseIntArray;
import android.view.ViewGroup;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import java.util.List;
import tencent.p213g3.MultiItemEntity;
import tencent.p455ns.AbstractC3560e;
import tencent.p455ns.C3564n;
import tencent.p583s1.outline;
import tencent.p672us.Functions;
import tencent.p676v1.C5708a;
import tencent.p703vs.C5964j;
import tencent.p703vs.Lambda;

/* renamed from: tencent.f3.a */
/* loaded from: classes.dex */
public abstract class BaseMultiItemQuickAdapter<T extends MultiItemEntity, VH extends BaseViewHolder> extends BaseQuickAdapter<T, VH> {

    /* renamed from: q */
    public final AbstractC3560e f8750q;

    /* compiled from: BaseMultiItemQuickAdapter.kt */
    /* renamed from: tencent.f3.a$a */
    /* loaded from: classes.dex */
    public static final class C1828a extends Lambda implements Functions<SparseIntArray> {

        /* renamed from: a */
        public static final C1828a f8751a = new C1828a();

        public C1828a() {
            super(0);
        }

        @Override // tencent.p672us.Functions
        /* renamed from: b */
        public SparseIntArray mo62b() {
            return new SparseIntArray();
        }
    }

    public BaseMultiItemQuickAdapter(List<T> list) {
        super(0, list);
        C1828a aVar = C1828a.f8751a;
        C5964j.m2153e(aVar, "initializer");
        this.f8750q = new C3564n(aVar);
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: f */
    public int mo8744f(int i) {
        return ((MultiItemEntity) this.f8752a.get(i)).getItemType();
    }

    @Override // tencent.p182f3.BaseQuickAdapter
    /* renamed from: o */
    public VH mo8738o(ViewGroup viewGroup, int i) {
        C5964j.m2152f(viewGroup, "parent");
        int i2 = ((SparseIntArray) this.f8750q.getValue()).get(i);
        if (i2 != 0) {
            C5964j.m2152f(viewGroup, "parent");
            return m8746d(C5708a.m2913U(viewGroup, i2));
        }
        throw new IllegalArgumentException(outline.m3591y("ViewType: ", i, " found layoutResId，please use addItemType() first!").toString());
    }

    /* renamed from: s */
    public final void m8749s(int i, int i2) {
        ((SparseIntArray) this.f8750q.getValue()).put(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMultiItemQuickAdapter(List list, int i) {
        super(0, null);
        int i2 = i & 1;
        C1828a aVar = C1828a.f8751a;
        C5964j.m2153e(aVar, "initializer");
        this.f8750q = new C3564n(aVar);
    }
}
