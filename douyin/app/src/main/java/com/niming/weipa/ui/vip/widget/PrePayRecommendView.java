package com.niming.weipa.ui.vip.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.t;
import com.niming.framework.basedb.h;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.model.VipListsModel;
import com.niming.weipa.ui.vip.b.g;
import com.niming.weipa.widget.MarqueeTextView;
import com.niming.weipa.widget.f;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.List;

/* loaded from: classes2.dex */
public class PrePayRecommendView extends RelativeLayout {
    private Context o0;
    private RecyclerView p0;
    private g q0;
    private MarqueeTextView r0;
    private boolean s0;
    private List<VipListsModel> t0;
    b u0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements g.b {
        a() {
        }

        @Override // com.niming.weipa.ui.vip.b.g.b
        public void a(VipListsModel vipListsModel) {
            b bVar = PrePayRecommendView.this.u0;
            if (bVar != null) {
                bVar.a(vipListsModel);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(VipListsModel vipListsModel);
    }

    public PrePayRecommendView(Context context) {
        this(context, null);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_pre_pay_recommend, this);
        this.p0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.r0 = (MarqueeTextView) findViewById(R.id.tv_marquee);
        this.p0.setLayoutManager(new LinearLayoutManager(this.o0, 0, false));
        f fVar = new f(t.a(10.5f));
        fVar.b(false);
        fVar.d(false);
        this.p0.addItemDecoration(fVar);
        this.q0 = new g(this.o0, this.s0);
        this.q0.a(new a());
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel != null) {
            String vip_intro = authLoginDeviceModel.getConfig().getRule().getVip_intro();
            if (TextUtils.isEmpty(vip_intro)) {
                this.r0.setVisibility(8);
            } else {
                this.r0.setVisibility(0);
                this.r0.setText(vip_intro);
            }
        }
        this.p0.setAdapter(this.q0);
    }

    public void setDatas(List<VipListsModel> list) {
        this.t0 = list;
        this.q0.replaceAll(list);
        b bVar = this.u0;
        if (bVar != null) {
            bVar.a(this.q0.d());
        }
    }

    public void setListener(b bVar) {
        this.u0 = bVar;
    }

    public void setMarqueemsg(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.r0.setText(str);
        }
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PrePayRecommendView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.s0 = true;
        this.o0 = context;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.niming.weipa.R.styleable.PrePayRecommendView);
        this.s0 = obtainStyledAttributes.getBoolean(0, true);
        obtainStyledAttributes.recycle();
        a();
    }
}
