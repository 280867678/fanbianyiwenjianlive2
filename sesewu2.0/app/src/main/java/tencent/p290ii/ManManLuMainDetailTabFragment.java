package tencent.p290ii;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.qq.ssw.v2.nidongde.manmanlu.api.model.response.ManManLuComic;
import java.util.List;
import java.util.Objects;
import tencent.p259hi.ManManLuComicsFragment;
import tencent.p686vb.GsonUtil;
import tencent.p703vs.C5964j;
import tencent.p768y0.Fragment;

/* renamed from: tencent.ii.n */
/* loaded from: classes.dex */
public final class ManManLuMainDetailTabFragment extends FragmentStateAdapter {
    public final /* synthetic */ C2453p this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ManManLuMainDetailTabFragment(C2453p pVar) {
        super(pVar);
        this.this$0 = pVar;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public Fragment createFragment(int i) {
        if (i == 1) {
            C2453p pVar = this.this$0;
            int i2 = pVar.f10910k0;
            String c = GsonUtil.m2229c(pVar.f10913n0);
            C5964j.m2154d(c, "toJson(similarComics)");
            return ManManLuComicsFragment.m8248p1(i2, "REQUEST_DATA_ACTION_FROM_DETAIL_SIMILAR", c);
        }
        C2453p pVar2 = this.this$0;
        int i3 = pVar2.f10910k0;
        List<ManManLuComic> list = pVar2.f10912m0;
        C5964j.m2153e(list, "param");
        C2451l lVar = new C2451l();
        Bundle bundle = new Bundle();
        bundle.putInt("key_activity_param_1", i3);
        Object[] array = list.toArray(new ManManLuComic[0]);
        Objects.requireNonNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        bundle.putParcelableArray("key_activity_param_2", (Parcelable[]) array);
        lVar.m936R0(bundle);
        return lVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC0158g
    public int getItemCount() {
        return this.this$0.f10909j0.size();
    }
}
