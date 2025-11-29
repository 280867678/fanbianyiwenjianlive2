package com.slzhibo.library.p115ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.p114db.SearchKeywordEntity;
import com.slzhibo.library.p115ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.p115ui.view.widget.tagview.TagView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.SearchHistoryHeadView */
/* loaded from: classes6.dex */
public class SearchHistoryHeadView extends LinearLayout {
    private TagContainerLayout tagHistory;
    private TagContainerLayout tagHot;

    public SearchHistoryHeadView(Context context) {
        this(context, null);
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        LinearLayout.inflate(getContext(), C6134R.C6141layout.fq_layout_head_view_search_history, this);
        this.tagHot = (TagContainerLayout) findViewById(C6134R.C6139id.tag_hot);
        this.tagHistory = (TagContainerLayout) findViewById(C6134R.C6139id.tag_history);
    }

    public void setOnTagClickListener(TagView.OnTagClickListener onTagClickListener, TagView.OnTagClickListener onTagClickListener2) {
        if (onTagClickListener != null) {
            this.tagHot.setOnTagClickListener(onTagClickListener);
        }
        if (onTagClickListener2 != null) {
            this.tagHistory.setOnTagClickListener(onTagClickListener2);
        }
    }

    public void initHotTagList(List<LabelEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (LabelEntity labelEntity : list) {
                arrayList.add(labelEntity.keyword);
            }
            this.tagHot.setTags(arrayList);
        }
    }

    public void initHistoryTagList(List<SearchKeywordEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (SearchKeywordEntity searchKeywordEntity : list) {
                arrayList.add(searchKeywordEntity.getKeyword());
            }
            this.tagHistory.setTags(arrayList);
        }
    }
}
