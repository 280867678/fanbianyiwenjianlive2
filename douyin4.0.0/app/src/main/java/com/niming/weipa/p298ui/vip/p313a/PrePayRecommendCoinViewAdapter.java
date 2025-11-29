package com.niming.weipa.p298ui.vip.p313a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.CoinPackage;
import com.niming.weipa.p298ui.vip.widget.PrePayRecommendCoinItemView;

/* renamed from: com.niming.weipa.ui.vip.a.f */
/* loaded from: classes2.dex */
public class PrePayRecommendCoinViewAdapter extends BaseAdapter<CoinPackage> {

    /* renamed from: a */
    AbstractC6459a f32288a;

    /* compiled from: PrePayRecommendCoinViewAdapter.java */
    /* renamed from: com.niming.weipa.ui.vip.a.f$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6459a {
        /* renamed from: a */
        void mo6860a(CoinPackage coinPackage);
    }

    public PrePayRecommendCoinViewAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new PrePayRecommendCoinItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, CoinPackage coinPackage) {
        if (view instanceof PrePayRecommendCoinItemView) {
            PrePayRecommendCoinItemView prePayRecommendCoinItemView = (PrePayRecommendCoinItemView) view;
            prePayRecommendCoinItemView.setRecommendItemViewListener(new PrePayRecommendCoinItemView.AbstractC6471a() { // from class: com.niming.weipa.ui.vip.a.f.1
                @Override // com.niming.weipa.p298ui.vip.widget.PrePayRecommendCoinItemView.AbstractC6471a
                /* renamed from: a */
                public void mo6862a(PrePayRecommendCoinItemView prePayRecommendCoinItemView2, CoinPackage coinPackage2) {
                    PrePayRecommendCoinViewAdapter.this.m6897a(prePayRecommendCoinItemView2, coinPackage2);
                }
            });
            prePayRecommendCoinItemView.setData(coinPackage);
        }
    }

    /* renamed from: a */
    public void m6899a(AbstractC6459a aVar) {
        this.f32288a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6897a(PrePayRecommendCoinItemView prePayRecommendCoinItemView, CoinPackage coinPackage) {
        for (CoinPackage coinPackage2 : getData()) {
            if (coinPackage2.getId() == coinPackage.getId()) {
                coinPackage2.setSelected(true);
            } else {
                coinPackage2.setSelected(false);
            }
        }
        notifyDataSetHasChanged();
        AbstractC6459a aVar = this.f32288a;
        if (aVar != null) {
            aVar.mo6860a(m6901a());
        }
    }

    /* renamed from: a */
    public CoinPackage m6901a() {
        for (CoinPackage coinPackage : getData()) {
            if (coinPackage.isSelected()) {
                return coinPackage;
            }
        }
        return null;
    }
}
