package com.niming.weipa.ui.feedback.a;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.niming.weipa.model.Feedback;
import com.niming.weipa.ui.feedback.widget.MyFeedbackItemView;
import com.niming.weipa.ui.hot_video.dialog_fragment.CommentEmptyItemView;

/* compiled from: MyFeedbackAdapter.java */
/* loaded from: classes2.dex */
public class d extends com.niming.baseadapter.b<Feedback> {
    b q0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MyFeedbackAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements MyFeedbackItemView.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8540a;

        a(int i) {
            this.f8540a = i;
        }

        @Override // com.niming.weipa.ui.feedback.widget.MyFeedbackItemView.a
        public void a(Feedback feedback) {
            b bVar = d.this.q0;
            if (bVar != null) {
                bVar.a(feedback, this.f8540a);
            }
        }
    }

    /* compiled from: MyFeedbackAdapter.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a(Feedback feedback, int i);
    }

    public d(Context context) {
        super(context);
    }

    @Override // com.niming.baseadapter.b
    protected View a(Context context, int i, ViewGroup viewGroup) {
        return new MyFeedbackItemView(context);
    }

    @Override // com.niming.baseadapter.b
    protected View b(Context context, int i, ViewGroup viewGroup) {
        return new CommentEmptyItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, Feedback feedback) {
        if (view instanceof MyFeedbackItemView) {
            MyFeedbackItemView myFeedbackItemView = (MyFeedbackItemView) view;
            myFeedbackItemView.setMyFeedbackItemViewListener(new a(i));
            myFeedbackItemView.setData(feedback);
        } else if (view instanceof CommentEmptyItemView) {
            ((CommentEmptyItemView) view).setData("没有反馈记录～");
        }
    }

    public void a(b bVar) {
        this.q0 = bVar;
    }
}
