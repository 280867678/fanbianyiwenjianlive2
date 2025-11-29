package p477jc.mall.p483a;

import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p019v4.app.Fragment;
import android.support.p022v7.widget.LinearLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import co.tinode.tindroid.C1528R;
import co.tinode.tindroid.MallTabGoodAdapter;
import co.tinode.tindroid.bean.MallTypeModel;
import co.tinode.tindroid.listener.OnGoodsItemClickListener;
import co.tinode.tinodesdk.basic.recycler.LoadRecyclerView;

/* renamed from: jc.mall.a.c */
/* loaded from: classes.dex */
public class C18969c extends Fragment {

    /* renamed from: a */
    public LoadRecyclerView f59583a;

    /* renamed from: b */
    public MallTabGoodAdapter f59584b;

    /* renamed from: c */
    public MallTypeModel f59585c;

    /* renamed from: d */
    public OnGoodsItemClickListener f59586d;

    @Override // android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C1528R.C1532layout.ui_item_template2_tabpage, viewGroup, false);
        LoadRecyclerView loadRecyclerView = (LoadRecyclerView) inflate.findViewById(C1528R.C1531id.recycleVieworder);
        this.f59583a = loadRecyclerView;
        loadRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        if (getArguments() != null) {
            this.f59585c = (MallTypeModel) getArguments().getSerializable("mallTypeModel");
        }
        MallTabGoodAdapter mallTabGoodAdapter = new MallTabGoodAdapter(getContext(), this.f59586d);
        this.f59584b = mallTabGoodAdapter;
        this.f59583a.setAdapter(mallTabGoodAdapter);
        MallTabGoodAdapter mallTabGoodAdapter2 = this.f59584b;
        mallTabGoodAdapter2.f3698c.addAll(this.f59585c.getList());
        mallTabGoodAdapter2.notifyDataSetChanged();
        return inflate;
    }
}
