package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.weipa.model.CoinPackage;
import com.niming.weipa.ui.vip.b.f;
import com.niming.weipa.widget.MarqueeTextView;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class PrePayRecommendCoinView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private f q0;
    private MarqueeTextView r0;
    private List<CoinPackage> s0;
    b t0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements f.b {
        a() {
        }

        @Override // com.niming.weipa.ui.vip.b.f.b
        public void a(CoinPackage coinPackage) {
            b bVar = PrePayRecommendCoinView.this.t0;
            if (bVar != null) {
                bVar.a(coinPackage);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(CoinPackage coinPackage);
    }

    public PrePayRecommendCoinView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_pre_pay_recommend, this);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.r0 = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.p0.setLayoutManager(new LinearLayoutManager(this.o0, 0, false));
        com.niming.weipa.widget.f fVar = new com.niming.weipa.widget.f(t.a(10.5f));
        fVar.b(false);
        fVar.d(false);
        this.p0.addItemDecoration(fVar);
        this.q0 = new f(this.o0);
        this.q0.a(new a());
        this.p0.setAdapter(this.q0);
    }

    public void setDatas(List<CoinPackage> list) {
        this.s0 = list;
        this.q0.replaceAll(list);
        b bVar = this.t0;
        if (bVar != null) {
            bVar.a(this.q0.d());
        }
    }

    public void setListener(b bVar) {
        this.t0 = bVar;
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.r0.setText(str);
        }
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendCoinView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
