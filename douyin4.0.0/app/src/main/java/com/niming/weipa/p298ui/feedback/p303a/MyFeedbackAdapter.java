package com.niming.weipa.p298ui.feedback.p303a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseEmptyAdapter;
import com.niming.weipa.model.Feedback;
import com.niming.weipa.p298ui.feedback.widget.MyFeedbackItemView;
import com.niming.weipa.p298ui.hot_video.dialog_fragment.CommentEmptyItemView;

/* renamed from: com.niming.weipa.ui.feedback.a.d */
/* loaded from: classes2.dex */
public class MyFeedbackAdapter extends BaseEmptyAdapter<Feedback> {

    /* renamed from: c */
    AbstractC5429a f29708c;

    /* compiled from: MyFeedbackAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.a.d$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5429a {
        /* renamed from: a */
        void m10718a(Feedback feedback, int i);
    }

    public MyFeedbackAdapter(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: a */
    protected View mo6830a(Context context, int i, ViewGroup viewGroup) {
        return new MyFeedbackItemView(context);
    }

    @Override // com.niming.baseadapter.BaseEmptyAdapter
    /* renamed from: b */
    protected View mo6827b(Context context, int i, ViewGroup viewGroup) {
        return new CommentEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, Feedback feedback) {
        if (view instanceof MyFeedbackItemView) {
            MyFeedbackItemView myFeedbackItemView = (MyFeedbackItemView) view;
            myFeedbackItemView.setMyFeedbackItemViewListener(new MyFeedbackItemView.AbstractC5440a() { // from class: com.niming.weipa.ui.feedback.a.d.1
                @Override // com.niming.weipa.p298ui.feedback.widget.MyFeedbackItemView.AbstractC5440a
                /* renamed from: a */
                public void mo10697a(Feedback feedback2) {
                    if (MyFeedbackAdapter.this.f29708c != null) {
                        MyFeedbackAdapter.this.f29708c.m10718a(feedback2, i);
                    }
                }
            });
            myFeedbackItemView.setData(feedback);
        } else if (view instanceof CommentEmptyItemView) {
            ((CommentEmptyItemView) view).setData("没有反馈记录～");
        }
    }

    /* renamed from: a */
    public void m10719a(AbstractC5429a aVar) {
        this.f29708c = aVar;
    }
}
