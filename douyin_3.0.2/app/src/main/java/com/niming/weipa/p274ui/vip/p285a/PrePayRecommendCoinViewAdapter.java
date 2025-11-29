package com.niming.weipa.p274ui.vip.p285a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.CoinPackage;
import com.niming.weipa.p274ui.vip.widget.PrePayRecommendCoinItemView;

/* renamed from: com.niming.weipa.ui.vip.a.e */
/* loaded from: classes2.dex */
public class PrePayRecommendCoinViewAdapter extends BaseAdapter<CoinPackage> {

    /* renamed from: a */
    AbstractC5426a f28814a;

    /* compiled from: PrePayRecommendCoinViewAdapter.java */
    /* renamed from: com.niming.weipa.ui.vip.a.e$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5426a {
        /* renamed from: a */
        void mo6680a(CoinPackage coinPackage);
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
            prePayRecommendCoinItemView.setRecommendItemViewListener(new PrePayRecommendCoinItemView.AbstractC5436a() { // from class: com.niming.weipa.ui.vip.a.e.1
                @Override // com.niming.weipa.p274ui.vip.widget.PrePayRecommendCoinItemView.AbstractC5436a
                /* renamed from: a */
                public void mo6682a(PrePayRecommendCoinItemView prePayRecommendCoinItemView2, CoinPackage coinPackage2) {
                    PrePayRecommendCoinViewAdapter.this.m6707a(prePayRecommendCoinItemView2, coinPackage2);
                }
            });
            prePayRecommendCoinItemView.setData(coinPackage);
        }
    }

    /* renamed from: a */
    public void m6709a(AbstractC5426a aVar) {
        this.f28814a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6707a(PrePayRecommendCoinItemView prePayRecommendCoinItemView, CoinPackage coinPackage) {
        for (CoinPackage coinPackage2 : getData()) {
            if (coinPackage2.getId() == coinPackage.getId()) {
                coinPackage2.setSelected(true);
            } else {
                coinPackage2.setSelected(false);
            }
        }
        notifyDataSetHasChanged();
        AbstractC5426a aVar = this.f28814a;
        if (aVar != null) {
            aVar.mo6680a(m6711a());
        }
    }

    /* renamed from: a */
    public CoinPackage m6711a() {
        for (CoinPackage coinPackage : getData()) {
            if (coinPackage.isSelected()) {
                return coinPackage;
            }
        }
        return null;
    }
}
