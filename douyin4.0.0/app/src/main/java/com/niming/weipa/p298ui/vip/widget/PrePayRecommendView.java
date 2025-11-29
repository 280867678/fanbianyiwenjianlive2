package com.niming.weipa.p298ui.vip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.weipa.C5205R;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.p298ui.vip.p313a.PrePayRecommendViewAdapter;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.SpaceViewItemLine;
import com.wechat.gogogo_0423.R;
import java.util.List;

/* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendView */
/* loaded from: classes2.dex */
public class PrePayRecommendView extends RelativeLayout {

    /* renamed from: a */
    AbstractC6477a f32381a;

    /* renamed from: b */
    private Context f32382b;

    /* renamed from: c */
    private RecyclerView f32383c;

    /* renamed from: d */
    private PrePayRecommendViewAdapter f32384d;

    /* renamed from: e */
    private MarqueeTextView f32385e;

    /* renamed from: f */
    private boolean f32386f;

    /* renamed from: g */
    private List<VipListsModel> f32387g;

    /* renamed from: com.niming.weipa.ui.vip.widget.PrePayRecommendView$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6477a {
        /* renamed from: a */
        void mo6853a(VipListsModel vipListsModel);
    }

    public PrePayRecommendView(Context context) {
        this(context, null);
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f32386f = true;
        this.f32382b = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5205R.styleable.PrePayRecommendView);
        this.f32386f = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        m6855a();
    }

    /* renamed from: a */
    private void m6855a() {
        LayoutInflater.from(this.f32382b).inflate(R.layout.view_pre_pay_recommend, this);
        this.f32383c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f32385e = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.f32383c.setLayoutManager(new LinearLayoutManager(this.f32382b, 0, false));
        SpaceViewItemLine fVar = new SpaceViewItemLine(ConvertUtils.m29091a(10.5f));
        fVar.m6066a(false);
        fVar.m6065b(false);
        this.f32383c.addItemDecoration(fVar);
        this.f32384d = new PrePayRecommendViewAdapter(this.f32382b, this.f32386f);
        this.f32384d.m6894a(new PrePayRecommendViewAdapter.AbstractC6461a() { // from class: com.niming.weipa.ui.vip.widget.PrePayRecommendView.1
            @Override // com.niming.weipa.p298ui.vip.p313a.PrePayRecommendViewAdapter.AbstractC6461a
            /* renamed from: a */
            public void mo6854a(VipListsModel vipListsModel) {
                if (PrePayRecommendView.this.f32381a != null) {
                    PrePayRecommendView.this.f32381a.mo6853a(vipListsModel);
                }
            }
        });
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            String vip_intro = authLoginDeviceModel.getConfig().getRule().getVip_intro();
            if (TextUtils.isEmpty(vip_intro)) {
                this.f32385e.setVisibility(8);
            } else {
                this.f32385e.setVisibility(0);
                this.f32385e.setText(vip_intro);
            }
        }
        this.f32383c.setAdapter(this.f32384d);
    }

    public void setDatas(List<VipListsModel> list) {
        this.f32387g = list;
        this.f32384d.replaceAll(list);
        AbstractC6477a aVar = this.f32381a;
        if (aVar != null) {
            aVar.mo6853a(this.f32384d.m6896a());
        }
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f32385e.setText(str);
        }
    }

    public void setListener(AbstractC6477a aVar) {
        this.f32381a = aVar;
    }
}
