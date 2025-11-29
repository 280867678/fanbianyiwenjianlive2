package com.niming.weipa.p274ui.feedback.p277a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.p274ui.feedback.widget.BaseFeedbackChatItemView;
import com.niming.weipa.p274ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.p274ui.feedback.widget.FeedbackReceiveImageItemView;
import com.niming.weipa.p274ui.feedback.widget.FeedbackReceiveItemView;
import com.niming.weipa.p274ui.feedback.widget.FeedbackSendImageItemView;
import com.niming.weipa.p274ui.feedback.widget.FeedbackSendItemView;

/* renamed from: com.niming.weipa.ui.feedback.a.a */
/* loaded from: classes2.dex */
public class FeedbackReplyAdapter extends BaseAdapter<FeedBackModel.DataBean> {

    /* renamed from: b */
    private static final int f27317b = 916;

    /* renamed from: c */
    private static final int f27318c = 917;

    /* renamed from: d */
    private static final int f27319d = 918;

    /* renamed from: e */
    private static final int f27320e = 919;

    /* renamed from: a */
    FeedbackChatItemListener f27321a;

    public FeedbackReplyAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == f27317b) {
            return new FeedbackSendItemView(context);
        }
        if (i == f27318c) {
            return new FeedbackReceiveItemView(context);
        }
        if (i == f27319d) {
            return new FeedbackSendImageItemView(context);
        }
        if (i == f27320e) {
            return new FeedbackReceiveImageItemView(context);
        }
        return new View(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, FeedBackModel.DataBean dataBean) {
        ((BaseFeedbackChatItemView) view).setFeedbackChatItemListener(new FeedbackChatItemListener() { // from class: com.niming.weipa.ui.feedback.a.a.1
            @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackChatItemListener
            /* renamed from: a */
            public void mo8546a(View view2, String str, int i2) {
                if (FeedbackReplyAdapter.this.f27321a != null) {
                    FeedbackReplyAdapter.this.f27321a.mo8546a(view2, str, i);
                }
            }
        });
        if (view instanceof FeedbackSendItemView) {
            ((FeedbackSendItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackReceiveItemView) {
            ((FeedbackReceiveItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackSendImageItemView) {
            ((FeedbackSendImageItemView) view).setData(dataBean);
        } else if (view instanceof FeedbackReceiveImageItemView) {
            ((FeedbackReceiveImageItemView) view).setData(dataBean);
        }
    }

    /* renamed from: a */
    public void m8558a(FeedbackChatItemListener aVar) {
        this.f27321a = aVar;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    protected IMulItemViewType<FeedBackModel.DataBean> offerMultiItemViewType() {
        return new IMulItemViewType<FeedBackModel.DataBean>() { // from class: com.niming.weipa.ui.feedback.a.a.2
            @Override // com.niming.baseadapter.IMulItemViewType
            public View getItemView(int i) {
                return null;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getViewTypeCount() {
                return 4;
            }

            /* renamed from: a */
            public int getItemViewType(int i, FeedBackModel.DataBean dataBean) {
                return TextUtils.isEmpty(dataBean.getRid()) ^ true ? dataBean.getType() == 1 ? FeedbackReplyAdapter.f27318c : FeedbackReplyAdapter.f27320e : dataBean.getType() == 1 ? FeedbackReplyAdapter.f27317b : FeedbackReplyAdapter.f27319d;
            }
        };
    }
}
