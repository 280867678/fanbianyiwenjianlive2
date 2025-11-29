package com.niming.weipa.ui.feedback.a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.j;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.ui.feedback.widget.BaseFeedbackChatItemView;
import com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootItemView;
import com.niming.weipa.ui.feedback.widget.FeedbackReceiveImageItemView;
import com.niming.weipa.ui.feedback.widget.FeedbackReceiveItemView;
import com.niming.weipa.ui.feedback.widget.FeedbackSendImageItemView;
import com.niming.weipa.ui.feedback.widget.FeedbackSendItemView;

/* compiled from: FeedbackReplyAdapter.java */
/* loaded from: classes2.dex */
public class c extends com.niming.baseadapter.a<FeedBackModel.DataBean> {
    private static final int q0 = 916;
    private static final int r0 = 917;
    private static final int s0 = 918;
    private static final int t0 = 919;
    private static final int u0 = 920;
    private static final int v0 = 921;
    com.niming.weipa.ui.feedback.widget.a o0;
    private d p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedbackReplyAdapter.java */
    /* loaded from: classes2.dex */
    public class a implements com.niming.weipa.ui.feedback.widget.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f8536a;

        a(int i) {
            this.f8536a = i;
        }

        @Override // com.niming.weipa.ui.feedback.widget.a
        public void a(View view, String str, int i) {
            com.niming.weipa.ui.feedback.widget.a aVar = c.this.o0;
            if (aVar != null) {
                aVar.a(view, str, this.f8536a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FeedbackReplyAdapter.java */
    /* loaded from: classes2.dex */
    public class b implements FeedbackReceiveBootItemView.b {
        b() {
        }

        @Override // com.niming.weipa.ui.feedback.widget.FeedbackReceiveBootItemView.b
        public void a(FeedbackReplyBotModel feedbackReplyBotModel) {
            if (c.this.p0 != null) {
                c.this.p0.a(feedbackReplyBotModel);
            }
        }
    }

    /* compiled from: FeedbackReplyAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.a.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0302c implements j<FeedBackModel.DataBean> {
        C0302c() {
        }

        /* renamed from: a */
        public int getItemViewType(int i, FeedBackModel.DataBean dataBean) {
            return TextUtils.isEmpty(dataBean.getRid()) ^ true ? dataBean.getType() == 1 ? c.r0 : dataBean.getType() == 4 ? c.v0 : c.t0 : dataBean.getType() == 1 ? c.q0 : dataBean.getType() == 3 ? c.u0 : c.s0;
        }

        @Override // com.niming.baseadapter.j
        public View getItemView(int i) {
            return null;
        }

        @Override // com.niming.baseadapter.j
        public int getViewTypeCount() {
            return 5;
        }
    }

    /* compiled from: FeedbackReplyAdapter.java */
    /* loaded from: classes2.dex */
    public interface d {
        void a(FeedbackReplyBotModel feedbackReplyBotModel);
    }

    public c(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.p
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == q0) {
            return new FeedbackSendItemView(context);
        }
        if (i == r0) {
            return new FeedbackReceiveItemView(context, false);
        }
        if (i == s0) {
            return new FeedbackSendImageItemView(context);
        }
        if (i == t0) {
            return new FeedbackReceiveImageItemView(context);
        }
        if (i == u0) {
            return new FeedbackReceiveBootItemView(context);
        }
        if (i == v0) {
            return new FeedbackReceiveItemView(context, true);
        }
        return new View(context);
    }

    @Override // com.niming.baseadapter.p
    protected j<FeedBackModel.DataBean> offerMultiItemViewType() {
        return new C0302c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, int i, FeedBackModel.DataBean dataBean) {
        ((BaseFeedbackChatItemView) view).setFeedbackChatItemListener(new a(i));
        if (view instanceof FeedbackSendItemView) {
            ((FeedbackSendItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackReceiveItemView) {
            ((FeedbackReceiveItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackSendImageItemView) {
            ((FeedbackSendImageItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackReceiveImageItemView) {
            ((FeedbackReceiveImageItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackReceiveBootItemView) {
            FeedbackReceiveBootItemView feedbackReceiveBootItemView = (FeedbackReceiveBootItemView) view;
            feedbackReceiveBootItemView.setData(dataBean.getBootModel());
            feedbackReceiveBootItemView.setOnItemClickListener(new b());
        }
    }

    public void a(com.niming.weipa.ui.feedback.widget.a aVar) {
        this.o0 = aVar;
    }

    public void a(d dVar) {
        this.p0 = dVar;
    }
}
