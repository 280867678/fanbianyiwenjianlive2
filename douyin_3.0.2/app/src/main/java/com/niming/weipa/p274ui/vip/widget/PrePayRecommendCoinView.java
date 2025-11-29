package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.model.CoinPackage;
import com.niming.weipa.p274ui.vip.p285a.PrePayRecommendCoinViewAdapter;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView */
/* loaded from: classes2.dex */
public class PrePayRecommendCoinView extends RelativeLayout {

    /* renamed from: a */
    AbstractC5438a f28880a;

    /* renamed from: b */
    private Context f28881b;

    /* renamed from: c */
    private RecyclerView f28882c;

    /* renamed from: d */
    private PrePayRecommendCoinViewAdapter f28883d;

    /* renamed from: e */
    private MarqueeTextView f28884e;

    /* renamed from: f */
    private List<CoinPackage> f28885f;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5438a {
        /* renamed from: a */
        void m6679a(CoinPackage coinPackage);
    }

    public PrePayRecommendCoinView(Context context) {
        this(context, null);
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28881b = context;
        m6681a();
    }

    /* renamed from: a */
    private void m6681a() {
        LayoutInflater.from(this.f28881b).inflate(R.layout.view_pre_pay_recommend, this);
        this.f28882c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f28884e = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.f28882c.setLayoutManager(new LinearLayoutManager(this.f28881b, 0, false));
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.5f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.f28882c.m32970a(cVar);
        this.f28883d = new PrePayRecommendCoinViewAdapter(this.f28881b);
        this.f28883d.m6709a(new PrePayRecommendCoinViewAdapter.AbstractC5426a() { // from class: com.niming.weipa.ui.vip.widget.PrePayRecommendCoinView.1
            @Override // com.niming.weipa.p274ui.vip.p285a.PrePayRecommendCoinViewAdapter.AbstractC5426a
            /* renamed from: a */
            public void mo6680a(CoinPackage coinPackage) {
                if (PrePayRecommendCoinView.this.f28880a != null) {
                    PrePayRecommendCoinView.this.f28880a.m6679a(coinPackage);
                }
            }
        });
        this.f28882c.setAdapter(this.f28883d);
    }

    public void setDatas(List<CoinPackage> list) {
        this.f28885f = list;
        this.f28883d.replaceAll(list);
        AbstractC5438a aVar = this.f28880a;
        if (aVar != null) {
            aVar.m6679a(this.f28883d.m6711a());
        }
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f28884e.setText(str);
        }
    }

    public void setListener(AbstractC5438a aVar) {
        this.f28880a = aVar;
    }
}
