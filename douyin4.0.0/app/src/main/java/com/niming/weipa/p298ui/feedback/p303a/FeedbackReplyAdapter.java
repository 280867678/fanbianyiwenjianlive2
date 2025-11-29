package com.niming.weipa.p298ui.feedback.p303a;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.niming.baseadapter.BaseAdapter;
import com.niming.baseadapter.IMulItemViewType;
import com.niming.weipa.model.FeedBackModel;
import com.niming.weipa.model.FeedbackReplyBotModel;
import com.niming.weipa.p298ui.feedback.widget.BaseFeedbackChatItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener;
import com.niming.weipa.p298ui.feedback.widget.FeedbackReceiveBootItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackReceiveImageItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackReceiveItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackSendImageItemView;
import com.niming.weipa.p298ui.feedback.widget.FeedbackSendItemView;

/* renamed from: com.niming.weipa.ui.feedback.a.c */
/* loaded from: classes2.dex */
public class FeedbackReplyAdapter extends BaseAdapter<FeedBackModel.DataBean> {

    /* renamed from: c */
    private static final int f29696c = 916;

    /* renamed from: d */
    private static final int f29697d = 917;

    /* renamed from: e */
    private static final int f29698e = 918;

    /* renamed from: f */
    private static final int f29699f = 919;

    /* renamed from: g */
    private static final int f29700g = 920;

    /* renamed from: h */
    private static final int f29701h = 921;

    /* renamed from: a */
    FeedbackChatItemListener f29702a;

    /* renamed from: b */
    private AbstractC5427a f29703b;

    /* compiled from: FeedbackReplyAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.a.c$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5427a {
        /* renamed from: a */
        void mo10721a(FeedbackReplyBotModel feedbackReplyBotModel);
    }

    public FeedbackReplyAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        if (i == f29696c) {
            return new FeedbackSendItemView(context);
        }
        if (i == f29697d) {
            return new FeedbackReceiveItemView(context, false);
        }
        if (i == f29698e) {
            return new FeedbackSendImageItemView(context);
        }
        if (i == f29699f) {
            return new FeedbackReceiveImageItemView(context);
        }
        if (i == f29700g) {
            return new FeedbackReceiveBootItemView(context);
        }
        if (i == f29701h) {
            return new FeedbackReceiveItemView(context, true);
        }
        return new View(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, FeedBackModel.DataBean dataBean) {
        ((BaseFeedbackChatItemView) view).setFeedbackChatItemListener(new FeedbackChatItemListener() { // from class: com.niming.weipa.ui.feedback.a.c.1
            @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackChatItemListener
            /* renamed from: a */
            public void mo10696a(View view2, String str, int i2) {
                if (FeedbackReplyAdapter.this.f29702a != null) {
                    FeedbackReplyAdapter.this.f29702a.mo10696a(view2, str, i);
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
        } else if (view instanceof FeedbackReceiveBootItemView) {
            FeedbackReceiveBootItemView feedbackReceiveBootItemView = (FeedbackReceiveBootItemView) view;
            feedbackReceiveBootItemView.setData(dataBean.getBootModel());
            feedbackReceiveBootItemView.setOnItemClickListener(new FeedbackReceiveBootItemView.AbstractC5435a() { // from class: com.niming.weipa.ui.feedback.a.c.2
                @Override // com.niming.weipa.p298ui.feedback.widget.FeedbackReceiveBootItemView.AbstractC5435a
                /* renamed from: a */
                public void mo10703a(FeedbackReplyBotModel feedbackReplyBotModel) {
                    if (FeedbackReplyAdapter.this.f29703b != null) {
                        FeedbackReplyAdapter.this.f29703b.mo10721a(feedbackReplyBotModel);
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public void m10723a(FeedbackChatItemListener aVar) {
        this.f29702a = aVar;
    }

    /* renamed from: a */
    public void m10725a(AbstractC5427a aVar) {
        this.f29703b = aVar;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    protected IMulItemViewType<FeedBackModel.DataBean> offerMultiItemViewType() {
        return new IMulItemViewType<FeedBackModel.DataBean>() { // from class: com.niming.weipa.ui.feedback.a.c.3
            @Override // com.niming.baseadapter.IMulItemViewType
            public View getItemView(int i) {
                return null;
            }

            @Override // com.niming.baseadapter.IMulItemViewType
            public int getViewTypeCount() {
                return 5;
            }

            /* renamed from: a */
            public int getItemViewType(int i, FeedBackModel.DataBean dataBean) {
                return TextUtils.isEmpty(dataBean.getRid()) ^ true ? dataBean.getType() == 1 ? FeedbackReplyAdapter.f29697d : dataBean.getType() == 4 ? FeedbackReplyAdapter.f29701h : FeedbackReplyAdapter.f29699f : dataBean.getType() == 1 ? FeedbackReplyAdapter.f29696c : dataBean.getType() == 3 ? FeedbackReplyAdapter.f29700g : FeedbackReplyAdapter.f29698e;
            }
        };
    }
}
