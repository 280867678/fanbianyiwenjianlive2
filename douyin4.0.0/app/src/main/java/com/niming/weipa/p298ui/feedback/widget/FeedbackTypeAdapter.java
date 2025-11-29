package com.niming.weipa.p298ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.p298ui.feedback.widget.FeedbackTypeItemView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.c */
/* loaded from: classes2.dex */
public class FeedbackTypeAdapter extends BaseAdapter<FeedbackType> {

    /* renamed from: a */
    AbstractC5444a f29773a;

    /* renamed from: b */
    private int f29774b = 3;

    /* compiled from: FeedbackTypeAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.widget.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5444a {
        /* renamed from: a */
        void mo10677a(List<FeedbackType> list);
    }

    /* renamed from: a */
    public int m10684a() {
        return this.f29774b;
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
            feedbackTypeItemView.setFeedbackTypeItemViewListener(new FeedbackTypeItemView.AbstractC5438a() { // from class: com.niming.weipa.ui.feedback.widget.c.1
                @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackTypeItemView.AbstractC5438a
                /* renamed from: a */
                public void mo10678a(FeedbackTypeItemView feedbackTypeItemView2, FeedbackType feedbackType2) {
                    FeedbackTypeAdapter.this.m10682a(feedbackTypeItemView2, feedbackType2);
                }
            });
            feedbackTypeItemView.setData(feedbackType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m10682a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType) {
        if (feedbackType.isSelect()) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        } else if (m10679b().size() < this.f29774b) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        }
        AbstractC5444a aVar = this.f29773a;
        if (aVar != null) {
            aVar.mo10677a(m10679b());
        }
    }

    /* renamed from: b */
    public List<FeedbackType> m10679b() {
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : getData()) {
            if (feedbackType.isSelect()) {
                arrayList.add(feedbackType);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m10681a(AbstractC5444a aVar) {
        this.f29773a = aVar;
    }
}
