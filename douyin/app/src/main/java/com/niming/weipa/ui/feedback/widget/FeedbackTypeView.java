package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.m;
import com.blankj.utilcode.util.t;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.ui.feedback.widget.c;
import com.wechat.zeroone_twenty_five_0125.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public class FeedbackTypeView extends RelativeLayout {
    private Context o0;
    private TextView p0;
    private RecyclerView q0;
    private ChipsLayoutManager r0;
    private c s0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class a implements c.b {
        a() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.c.b
        public void a(List<FeedbackType> list) {
            FeedbackTypeView.this.p0.setText(String.format("请选择问题出现场景 %1$d/%2$d（必选）", Integer.valueOf(list.size()), Integer.valueOf(FeedbackTypeView.this.s0.d())));
        }
    }

    public FeedbackTypeView(Context context) {
        this(context, null);
    }

    public List<String> getSelectedKeys() {
        List<FeedbackType> e = this.s0.e();
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : e) {
            arrayList.add(feedbackType.getKey());
        }
        return arrayList;
    }

    public void setData(List<FeedbackType> list) {
        List<FeedbackType> e = this.s0.e();
        for (FeedbackType feedbackType : list) {
            if (e.contains(feedbackType)) {
                feedbackType.setSelect(true);
            }
        }
        this.s0.replaceAll(list);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a() {
        LayoutInflater.from(this.o0).inflate(R.layout.view_feed_back_type, this);
        this.p0 = (TextView) findViewById(R.id.tv_type_title);
        this.q0 = (RecyclerView) findViewById(R.id.recycler_view);
        this.r0 = ChipsLayoutManager.a(getContext()).a();
        this.q0.setLayoutManager(this.r0);
        this.q0.addItemDecoration(new m(t.a(9.0f), t.a(11.0f)));
        this.s0 = new c(this.o0);
        this.s0.a(new a());
        this.q0.setAdapter(this.s0);
    }

    public FeedbackTypeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o0 = context;
        a();
    }
}
