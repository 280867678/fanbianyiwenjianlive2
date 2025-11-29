package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.niming.baseadapter.BaseAdapter;
import com.niming.weipa.p274ui.feedback.widget.FeedbackImagePickItemView;

/* renamed from: com.niming.weipa.ui.feedback.widget.b */
/* loaded from: classes2.dex */
public class FeedbackImagePickAdapter extends BaseAdapter<BaseMedia> {

    /* renamed from: a */
    AbstractC4954a f27364a;

    /* renamed from: b */
    private int f27365b = 3;

    /* compiled from: FeedbackImagePickAdapter.java */
    /* renamed from: com.niming.weipa.ui.feedback.widget.b$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4954a {
        /* renamed from: a */
        void m8538a();

        /* renamed from: a */
        void m8537a(BaseMedia baseMedia, int i);
    }

    /* renamed from: a */
    public int m8545a() {
        return this.f27365b;
    }

    /* renamed from: a */
    public void m8544a(int i) {
        this.f27365b = i;
    }

    public FeedbackImagePickAdapter(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.baseadapter.RecyclerSupportAdapter
    public View createItemView(Context context, int i, ViewGroup viewGroup) {
        return new FeedbackImagePickItemView(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onBindView(View view, final int i, BaseMedia baseMedia) {
        if (view instanceof FeedbackImagePickItemView) {
            FeedbackImagePickItemView feedbackImagePickItemView = (FeedbackImagePickItemView) view;
            feedbackImagePickItemView.setFeedbackImagePickItemViewListener(new FeedbackImagePickItemView.AbstractC4947a() { // from class: com.niming.weipa.ui.feedback.widget.b.1
                @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackImagePickItemView.AbstractC4947a
                /* renamed from: a */
                public void mo8541a(BaseMedia baseMedia2) {
                    if (FeedbackImagePickAdapter.this.f27364a != null) {
                        FeedbackImagePickAdapter.this.f27364a.m8538a();
                    }
                }

                @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackImagePickItemView.AbstractC4947a
                /* renamed from: b */
                public void mo8540b(BaseMedia baseMedia2) {
                    if (FeedbackImagePickAdapter.this.f27364a != null) {
                        FeedbackImagePickAdapter.this.f27364a.m8537a(baseMedia2, i);
                    }
                }

                @Override // com.niming.weipa.p274ui.feedback.widget.FeedbackImagePickItemView.AbstractC4947a
                /* renamed from: c */
                public void mo8539c(BaseMedia baseMedia2) {
                    FeedbackImagePickAdapter.this.remove((FeedbackImagePickAdapter) baseMedia2);
                }
            });
            if (i >= getData().size()) {
                feedbackImagePickItemView.setType(2);
                feedbackImagePickItemView.setData(null);
                return;
            }
            feedbackImagePickItemView.setType(1);
            feedbackImagePickItemView.setData(baseMedia);
        }
    }

    /* renamed from: a */
    public void m8542a(AbstractC4954a aVar) {
        this.f27364a = aVar;
    }

    @Override // com.niming.baseadapter.RecyclerSupportAdapter, androidx.recyclerview.widget.RecyclerView.AbstractC0805a
    public int getItemCount() {
        return super.getItemCount() == this.f27365b ? super.getItemCount() : super.getItemCount() + 1;
    }
}
