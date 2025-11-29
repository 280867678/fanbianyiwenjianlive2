package com.niming.weipa.ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.FeedbackType;
import com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: FeedbackTypeAdapter.java */
/* loaded from: classes2.dex */
public class c extends com.niming.baseadapter.a<FeedbackType> {
    private int o0 = 3;
    b p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedbackTypeAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements FeedbackTypeItemView.a {
        a() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.FeedbackTypeItemView.a
        public void a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType) {
            c.this.a(feedbackTypeItemView, feedbackType);
        }
    }

    /* compiled from: FeedbackTypeAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(List<FeedbackType> list);
    }

    public c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new FeedbackTypeItemView(context);
    }

    public int d() {
        return this.o0;
    }

    public List<FeedbackType> e() {
        ArrayList arrayList = new ArrayList();
        for (FeedbackType feedbackType : getData()) {
            if (feedbackType.isSelect()) {
                arrayList.add(feedbackType);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, FeedbackType feedbackType) {
        if (view instanceof FeedbackTypeItemView) {
            FeedbackTypeItemView feedbackTypeItemView = (FeedbackTypeItemView) view;
            feedbackTypeItemView.setFeedbackTypeItemViewListener(new a());
            feedbackTypeItemView.setData(feedbackType);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(FeedbackTypeItemView feedbackTypeItemView, FeedbackType feedbackType) {
        if (feedbackType.isSelect()) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        } else if (e().size() < this.o0) {
            feedbackType.setSelect(!feedbackType.isSelect());
            feedbackTypeItemView.getTvTag().setSelected(feedbackType.isSelect());
        }
        b bVar = this.p0;
        if (bVar != null) {
            bVar.a(e());
        }
    }

    public void a(b bVar) {
        this.p0 = bVar;
    }
}
