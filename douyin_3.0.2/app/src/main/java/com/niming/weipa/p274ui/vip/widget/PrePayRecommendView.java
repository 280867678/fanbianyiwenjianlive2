package com.niming.weipa.p274ui.vip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C4800R;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p268a.AbstractC4806a;
import com.niming.weipa.p274ui.vip.p285a.PrePayRecommendViewAdapter;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.SpaceViewItemLine;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendView */
/* loaded from: classes2.dex */
public class PrePayRecommendView extends RelativeLayout {

    /* renamed from: a */
    AbstractC5441a f28894a;

    /* renamed from: b */
    private Context f28895b;

    /* renamed from: c */
    private RecyclerView f28896c;

    /* renamed from: d */
    private PrePayRecommendViewAdapter f28897d;

    /* renamed from: e */
    private MarqueeTextView f28898e;

    /* renamed from: f */
    private boolean f28899f;

    /* renamed from: g */
    private List<VipListsModel> f28900g;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5441a {
        /* renamed from: a */
        void m6675a(VipListsModel vipListsModel);
    }

    public PrePayRecommendView(Context context) {
        this(context, null);
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f28899f = true;
        this.f28895b = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4800R.styleable.PrePayRecommendView);
        this.f28899f = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        m6677a();
    }

    /* renamed from: a */
    private void m6677a() {
        LayoutInflater.from(this.f28895b).inflate(R.layout.view_pre_pay_recommend, this);
        this.f28896c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f28898e = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.f28896c.setLayoutManager(new LinearLayoutManager(this.f28895b, 0, false));
        SpaceViewItemLine cVar = new SpaceViewItemLine(ConvertUtils.m26054a(10.5f));
        cVar.m6141a(false);
        cVar.m6140b(false);
        this.f28896c.m32970a(cVar);
        this.f28897d = new PrePayRecommendViewAdapter(this.f28895b, this.f28899f);
        this.f28897d.m6704a(new PrePayRecommendViewAdapter.AbstractC5428a() { // from class: com.niming.weipa.ui.vip.widget.PrePayRecommendView.1
            @Override // com.niming.weipa.p274ui.vip.p285a.PrePayRecommendViewAdapter.AbstractC5428a
            /* renamed from: a */
            public void mo6676a(VipListsModel vipListsModel) {
                if (PrePayRecommendView.this.f28894a != null) {
                    PrePayRecommendView.this.f28894a.m6675a(vipListsModel);
                }
            }
        });
        this.f28898e.setText(((AuthLoginDeviceModel) ConfigUtil.m9667a().m9665a(AbstractC4806a.f26853i, (Class<Object>) AuthLoginDeviceModel.class)).getConfig().getRule().getVip_intro());
        this.f28896c.setAdapter(this.f28897d);
    }

    public void setDatas(List<VipListsModel> list) {
        this.f28900g = list;
        this.f28897d.replaceAll(list);
        AbstractC5441a aVar = this.f28894a;
        if (aVar != null) {
            aVar.m6675a(this.f28897d.m6706a());
        }
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f28898e.setText(str);
        }
    }

    public void setListener(AbstractC5441a aVar) {
        this.f28894a = aVar;
    }
}
