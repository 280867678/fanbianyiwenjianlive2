package com.niming.weipa.p274ui.feedback.p277a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.Feedback;
import com.niming.weipa.p274ui.feedback.widget.MyFeedbackItemView;
import com.niming.weipa.p274ui.hot_video.dialog_fragment.CommentEmptyItemView;

/* renamed from: com.niming.weipa.ui.feedback.a.b */
/* loaded from: classes2.dex */
public class MyFeedbackAdapter extends BaseEmptyAdapter<Feedback> {

    /* renamed from: c */
    AbstractC4946a f27325c;

    /* compiled from: MyFeedbackAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.a.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4946a {
        /* renamed from: a */
        void mo8554a(Feedback feedback, int i);
    }

    public MyFeedbackAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6654a(Context context, int i, ViewGroup viewGroup) {
        return new MyFeedbackItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6651b(Context context, int i, ViewGroup viewGroup) {
        return new CommentEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, Feedback feedback) {
        if (view instanceof MyFeedbackItemView) {
            MyFeedbackItemView myFeedbackItemView = (MyFeedbackItemView) view;
            myFeedbackItemView.setMyFeedbackItemViewListener(new MyFeedbackItemView.AbstractC4952a() { // from class: com.niming.weipa.ui.feedback.a.b.1
                @Override // com.niming.weipa.p274ui.feedback.widget.MyFeedbackItemView.AbstractC4952a
                /* renamed from: a */
                public void mo8547a(Feedback feedback2) {
                    if (MyFeedbackAdapter.this.f27325c != null) {
                        MyFeedbackAdapter.this.f27325c.mo8554a(feedback2, i);
                    }
                }
            });
            myFeedbackItemView.setData(feedback);
        } else if (view instanceof CommentEmptyItemView) {
            ((CommentEmptyItemView) view).setData("没有反馈记录～");
        }
    }

    /* renamed from: a */
    public void m8555a(AbstractC4946a aVar) {
        this.f27325c = aVar;
    }
}
