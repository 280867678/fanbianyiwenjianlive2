package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.p274ui.feedback.widget.FeedbackTypeAdapter;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackTypeView */
/* loaded from: classes2.dex */
public class FeedbackTypeView extends RelativeLayout {

    /* renamed from: a */
    private Context f27355a;

    /* renamed from: b */
    private TextView f27356b;

    /* renamed from: c */
    private RecyclerView f27357c;

    /* renamed from: d */
    private ChipsLayoutManager f27358d;

    /* renamed from: e */
    private FeedbackTypeAdapter f27359e;

    public FeedbackTypeView(Context context) {
        this(context, null);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27355a = context;
        m8550a();
    }

    /* renamed from: a */
    private void m8550a() {
        LayoutInflater.from(this.f27355a).inflate(R.layout.view_feed_back_type, this);
        this.f27356b = (TextView) findViewById(R.id.tv_type_title);
        this.f27357c = (RecyclerView) findViewById(R.id.recycler_view);
        this.f27358d = ChipsLayoutManager.m28460a(getContext()).m28419a();
        this.f27357c.setLayoutManager(this.f27358d);
        this.f27357c.m32970a(new SpacingItemDecoration(ConvertUtils.m26054a(9.0f), ConvertUtils.m26054a(11.0f)));
        this.f27359e = new FeedbackTypeAdapter(this.f27355a);
        this.f27359e.m8533a(new FeedbackTypeAdapter.AbstractC4956a() { // from class: com.niming.weipa.ui.feedback.widget.FeedbackTypeView.1
            @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackTypeAdapter.AbstractC4956a
            /* renamed from: a */
            public void mo8529a(List<FeedbackType> list) {
                FeedbackTypeView.this.f27356b.setText(String.format("请选择问题出现场景 %1$d/%2$d（必选）", Integer.valueOf(list.size()), Integer.valueOf(FeedbackTypeView.this.f27359e.m8536a())));
            }
        });
        this.f27357c.setAdapter(this.f27359e);
    }

    public void setData(List<FeedbackType> list) {
        List<FeedbackType> b = this.f27359e.m8531b();
        for (FeedbackType feedbackType : list) {
            if (b.contains(feedbackType)) {
                feedbackType.setSelect(true);
            }
        }
        this.f27359e.replaceAll(list);
    }

    public List<String> getSelectedKeys() {
        List<FeedbackType> b = this.f27359e.m8531b();
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : b) {
            arrayList.add(feedbackType.getKey());
        }
        return arrayList;
    }
}
