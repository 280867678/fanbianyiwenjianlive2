package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.model.CoinPackage;
import com.niming.weipa.p298ui.vip.p313a.PrePayRecommendCoinViewAdapter;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView */
/* loaded from: classes2.dex */
public class PrePayRecommendCoinView extends RelativeLayout {

    /* renamed from: a */
    AbstractC6473a f32364a;

    /* renamed from: b */
    private Context f32365b;

    /* renamed from: c */
    private RecyclerView f32366c;

    /* renamed from: d */
    private PrePayRecommendCoinViewAdapter f32367d;

    /* renamed from: e */
    private MarqueeTextView f32368e;

    /* renamed from: f */
    private List<CoinPackage> f32369f;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6473a {
        /* renamed from: a */
        void m6859a(CoinPackage coinPackage);
    }

    public PrePayRecommendCoinView(Context context) {
        this(context, null);
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32365b = context;
        m6861a();
    }

    /* renamed from: a */
    private void m6861a() {
        LayoutInflater.from(this.f32365b).inflate(R.layout.view_pre_pay_recommend, this);
        this.f32366c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f32368e = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.f32366c.setLayoutManager(new LinearLayoutManager(this.f32365b, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.5f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.f32366c.addItemDecoration(fVar);
        this.f32367d = new PrePayRecommendCoinViewAdapter(this.f32365b);
        this.f32367d.m6899a(new PrePayRecommendCoinViewAdapter.AbstractC6459a() { // from class: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView.1
            @Override // com.niming.weipa.p298ui.vip.p313a.PrePayRecommendCoinViewAdapter.AbstractC6459a
            /* renamed from: a */
            public void mo6860a(CoinPackage coinPackage) {
                if (PrePayRecommendCoinView.this.f32364a != null) {
                    PrePayRecommendCoinView.this.f32364a.m6859a(coinPackage);
                }
            }
        });
        this.f32366c.setAdapter(this.f32367d);
    }

    public void setDatas(List<CoinPackage> list) {
        this.f32369f = list;
        this.f32367d.replaceAll(list);
        AbstractC6473a aVar = this.f32364a;
        if (aVar != null) {
            aVar.m6859a(this.f32367d.m6901a());
        }
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f32368e.setText(str);
        }
    }

    public void setListener(AbstractC6473a aVar) {
        this.f32364a = aVar;
    }
}
