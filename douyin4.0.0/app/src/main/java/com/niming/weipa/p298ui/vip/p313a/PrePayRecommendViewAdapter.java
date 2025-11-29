package com.niming.weipa.p298ui.vip.p313a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p298ui.vip.widget.PrePayRecommendItemView;

/* renamed from: com.niming.weipa.ui.vip.a.g */
/* loaded from: classes2.dex */
public class PrePayRecommendViewAdapter extends BaseAdapter<VipListsModel> {

    /* renamed from: a */
    AbstractC6461a f32290a;

    /* compiled from: PrePayRecommendViewAdapter.java */
    /* renamed from: com.niming.weipa.ui.vip.a.g$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6461a {
        /* renamed from: a */
        void mo6854a(VipListsModel vipListsModel);
    }

    public PrePayRecommendViewAdapter(Context context, boolean z) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PrePayRecommendItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel vipListsModel) {
        if (view instanceof PrePayRecommendItemView) {
            PrePayRecommendItemView prePayRecommendItemView = (PrePayRecommendItemView) view;
            prePayRecommendItemView.setRecommendItemViewListener(new PrePayRecommendItemView.AbstractC6475a() { // from class: com.niming.weipa.ui.vip.a.g.1
                @Override // com.niming.weipa.p298ui.vip.widget.PrePayRecommendItemView.AbstractC6475a
                /* renamed from: a */
                public void mo6856a(PrePayRecommendItemView prePayRecommendItemView2, VipListsModel vipListsModel2) {
                    PrePayRecommendViewAdapter.this.m6892a(prePayRecommendItemView2, vipListsModel2);
                }
            });
            prePayRecommendItemView.setData(vipListsModel);
        }
    }

    /* renamed from: a */
    public void m6894a(AbstractC6461a aVar) {
        this.f32290a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6892a(PrePayRecommendItemView prePayRecommendItemView, VipListsModel vipListsModel) {
        for (VipListsModel vipListsModel2 : getData()) {
            if (vipListsModel2.getId() == vipListsModel.getId()) {
                vipListsModel2.setSelected(true);
            } else {
                vipListsModel2.setSelected(false);
            }
        }
        notifyDataSetHasChanged();
        AbstractC6461a aVar = this.f32290a;
        if (aVar != null) {
            aVar.mo6854a(m6896a());
        }
    }

    /* renamed from: a */
    public VipListsModel m6896a() {
        for (VipListsModel vipListsModel : getData()) {
            if (vipListsModel.isSelected()) {
                return vipListsModel;
            }
        }
        return null;
    }
}
