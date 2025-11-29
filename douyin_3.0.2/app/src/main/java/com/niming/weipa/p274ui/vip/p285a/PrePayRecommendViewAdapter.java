package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p274ui.vip.widget.PrePayRecommendItemView;

/* renamed from: com.niming.weipa.ui.vip.a.f */
/* loaded from: classes2.dex */
public class PrePayRecommendViewAdapter extends BaseAdapter<VipListsModel> {

    /* renamed from: a */
    AbstractC5428a f28816a;

    /* renamed from: b */
    private boolean f28817b;

    /* compiled from: PrePayRecommendViewAdapter.java */
    /* renamed from: com.niming.weipa.ui.vip.a.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5428a {
        /* renamed from: a */
        void mo6676a(VipListsModel vipListsModel);
    }

    public PrePayRecommendViewAdapter(Context context, boolean z) {
        super(context);
        this.f28817b = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PrePayRecommendItemView(context, this.f28817b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, VipListsModel vipListsModel) {
        if (view instanceof PrePayRecommendItemView) {
            PrePayRecommendItemView prePayRecommendItemView = (PrePayRecommendItemView) view;
            prePayRecommendItemView.setRecommendItemViewListener(new PrePayRecommendItemView.AbstractC5439a() { // from class: com.niming.weipa.ui.vip.a.f.1
                @Override // com.niming.weipa.p274ui.vip.widget.PrePayRecommendItemView.AbstractC5439a
                /* renamed from: a */
                public void mo6678a(PrePayRecommendItemView prePayRecommendItemView2, VipListsModel vipListsModel2) {
                    PrePayRecommendViewAdapter.this.m6702a(prePayRecommendItemView2, vipListsModel2);
                }
            });
            prePayRecommendItemView.setData(vipListsModel);
        }
    }

    /* renamed from: a */
    public void m6704a(AbstractC5428a aVar) {
        this.f28816a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6702a(PrePayRecommendItemView prePayRecommendItemView, VipListsModel vipListsModel) {
        for (VipListsModel vipListsModel2 : getData()) {
            if (vipListsModel2.getId() == vipListsModel.getId()) {
                vipListsModel2.setSelected(true);
            } else {
                vipListsModel2.setSelected(false);
            }
        }
        notifyDataSetHasChanged();
        AbstractC5428a aVar = this.f28816a;
        if (aVar != null) {
            aVar.mo6676a(m6706a());
        }
    }

    /* renamed from: a */
    public VipListsModel m6706a() {
        for (VipListsModel vipListsModel : getData()) {
            if (vipListsModel.isSelected()) {
                return vipListsModel;
            }
        }
        return null;
    }
}
