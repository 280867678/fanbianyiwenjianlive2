package com.niming.weipa.p274ui.feedback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.beloo.widget.chipslayoutmanager.ChipsLayoutManager;
import com.beloo.widget.chipslayoutmanager.SpacingItemDecoration;
import com.bilibili.boxing.model.entity.BaseMedia;
import com.blankj.utilcode.util.ConvertUtils;
import com.lili.dwalulu.R;
import com.niming.weipa.p274ui.feedback.widget.FeedbackImagePickAdapter;
import java.util.List;

/* renamed from: com.niming.weipa.ui.feedback.widget.FeedbackImagePickView */
/* loaded from: classes2.dex */
public class FeedbackImagePickView extends RelativeLayout {

    /* renamed from: a */
    private Context f27335a;

    /* renamed from: b */
    private RecyclerView f27336b;

    /* renamed from: c */
    private ChipsLayoutManager f27337c;

    /* renamed from: d */
    private FeedbackImagePickAdapter f27338d;

    public FeedbackImagePickView(Context context) {
        this(context, null);
    }

    public FeedbackImagePickView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FeedbackImagePickView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f27335a = context;
        m8553a(context);
    }

    /* renamed from: a */
    private void m8553a(Context context) {
        LayoutInflater.from(context).inflate(R.layout.view_feed_back_image_pick, this);
        this.f27336b = (RecyclerView) findViewById(R.id.recycler_view);
        this.f27337c = ChipsLayoutManager.m28460a(getContext()).m28419a();
        this.f27336b.setLayoutManager(this.f27337c);
        this.f27336b.m32970a(new SpacingItemDecoration(ConvertUtils.m26054a(9.0f), ConvertUtils.m26054a(11.0f)));
        this.f27338d = new FeedbackImagePickAdapter(context);
        this.f27336b.setAdapter(this.f27338d);
    }

    public void setMaxCount(int i) {
        this.f27338d.m8544a(i);
    }

    public void setFeedbackImagePickAdapterListener(FeedbackImagePickAdapter.AbstractC4954a aVar) {
        this.f27338d.m8542a(aVar);
    }

    public void setData(List<BaseMedia> list) {
        this.f27338d.addAll(list);
    }

    public FeedbackImagePickAdapter getAdapter() {
        return this.f27338d;
    }
}
