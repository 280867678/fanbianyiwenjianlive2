package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.p274ui.feedback.widget.FeedbackTypeItemView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.c */
/* loaded from: classes2.dex */
public class FeedbackTypeAdapter extends BaseAdapter<FeedbackType> {

    /* renamed from: a */
    AbstractC4956a f27368a;

    /* renamed from: b */
    private int f27369b = 3;

    /* compiled from: FeedbackTypeAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.widget.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4956a {
        /* renamed from: a */
        void mo8529a(List<FeedbackType> list);
    }

    /* renamed from: a */
    public int m8536a() {
        return this.f27369b;
    }

    public FeedbackTypeAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new FeedbackTypeItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, FeedbackType feedbackType) {
        if (view instanceof FeedbackTypeItemView) {
            FeedbackTypeItemView feedbackTypeItemView = (FeedbackTypeItemView) view;
            feedbackTypeItemView.setFeedbackTypeItemViewListener(new FeedbackTypeItemView.AbstractC4950a() { // from class: com.niming.weipa.ui.feedback.widget.c.1
                @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackTypeItemView.AbstractC4950a
                /* renamed from: a */
                public void mo8530a(FeedbackTypeItemView feedbackTypeItemView2, FeedbackType feedbackType2) {
                    FeedbackTypeAdapter.this.m8534a(feedbackTypeItemView2, feedbackType2);
                }
            });
            feedbackTypeItemView.setData(feedbackType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8534a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType) {
        if (feedbackType.isSelect()) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        } else if (m8531b().size() < this.f27369b) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        }
        AbstractC4956a aVar = this.f27368a;
        if (aVar != null) {
            aVar.mo8529a(m8531b());
        }
    }

    /* renamed from: b */
    public List<FeedbackType> m8531b() {
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : getData()) {
            if (feedbackType.isSelect()) {
                arrayList.add(feedbackType);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m8533a(AbstractC4956a aVar) {
        this.f27368a = aVar;
    }
}
