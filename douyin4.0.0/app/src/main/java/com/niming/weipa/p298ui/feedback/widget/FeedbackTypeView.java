package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ConvertUtils;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.p298ui.feedback.widget.FeedbackTypeAdapter;
import com.wechat.gogogo_0423.R;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeView */
/* loaded from: classes2.dex */
public class FeedbackTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f29759a;

    /* renamed from: b */
    private TextView f29760b;

    /* renamed from: c */
    private RecyclerView f29761c;

    /* renamed from: d */
    private ChipsLayoutManager f29762d;

    /* renamed from: e */
    private FeedbackTypeAdapter f29763e;

    public FeedbackTypeView(Context context) {
        this(context, null);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f29759a = context;
        m10700a();
    }

    /* renamed from: a */
    private void m10700a() {
        LayoutInflater.from(this.f29759a).inflate(R.layout.view_feed_back_type, this);
        this.f29760b = (TextView) findViewById(R.id.tv_type_title);
        this.f29761c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f29762d = ChipsLayoutManager.m32304a(getContext()).m32267a();
        this.f29761c.setLayoutManager(this.f29762d);
        this.f29761c.addItemDecoration(new SpacingItemDecoration(ConvertUtils.m29091a(9.0f), ConvertUtils.m29091a(11.0f)));
        this.f29763e = new FeedbackTypeAdapter(this.f29759a);
        this.f29763e.m10681a(new FeedbackTypeAdapter.AbstractC5444a() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackTypeView.1
            @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackTypeAdapter.AbstractC5444a
            /* renamed from: a */
            public void mo10677a(List<FeedbackType> list) {
                FeedbackTypeView.this.f29760b.setText(String.format("请选择问题出现场景 %1$d/%2$d（必选）", Integer.valueOf(list.size()), Integer.valueOf(FeedbackTypeView.this.f29763e.m10684a())));
            }
        });
        this.f29761c.setAdapter(this.f29763e);
    }

    public void setData(List<FeedbackType> list) {
        List<FeedbackType> b = this.f29763e.m10679b();
        for (FeedbackType feedbackType : list) {
            if (b.contains(feedbackType)) {
                feedbackType.setSelect(true);
            }
        }
        this.f29763e.replaceAll(list);
    }

    public List<String> getSelectedKeys() {
        List<FeedbackType> b = this.f29763e.m10679b();
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : b) {
            arrayList.add(feedbackType.getKey());
        }
        return arrayList;
    }
}
