package com.one.cucumber.adapter.square.child;

import android.support.annotation.AbstractC0208af;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.TopicBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.recycler.QuickListRecyclerAdapter;
import com.one.cucumber.recycler.RecyclerViewHolder;

/* loaded from: classes4.dex */
public class TopicChildAdapter extends QuickListRecyclerAdapter<TopicBean> {
    public TopicChildAdapter() {
        super(C8607R.C8611layout.item_square_topic_child);
    }

    @Override // com.one.cucumber.recycler.QuickListRecyclerAdapter
    @AbstractC0208af
    /* renamed from: a */
    public RecyclerViewHolder onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        RecyclerViewHolder a = super.onCreateViewHolder(viewGroup, i);
        ImageView imageView = (ImageView) a.m40604d(C8607R.C8610id.iv_image);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = (int) (a.m40607a().getDisplayMetrics().widthPixels * 0.32f);
        imageView.setLayoutParams(layoutParams);
        return a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo38040a(@AbstractC0208af RecyclerViewHolder recyclerViewHolder, int i, TopicBean topicBean) {
        C8930b.m41336b((ImageView) recyclerViewHolder.m40604d(C8607R.C8610id.iv_image), topicBean.getCover());
        ((TextView) recyclerViewHolder.m40604d(C8607R.C8610id.tv_topic_name)).setText(topicBean.getTopicName());
    }
}
