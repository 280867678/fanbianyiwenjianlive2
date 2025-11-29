package com.slzhibo.library.p018ui.view.headview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.p017db.SearchKeywordEntity;
import com.slzhibo.library.p018ui.view.widget.tagview.TagContainerLayout;
import com.slzhibo.library.p018ui.view.widget.tagview.TagView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.view.headview.SearchHistoryHeadView */
/* loaded from: classes2.dex */
public class SearchHistoryHeadView extends LinearLayout {

    /* renamed from: b */
    public TagContainerLayout f7968b;

    /* renamed from: c */
    public TagContainerLayout f7969c;

    public SearchHistoryHeadView(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public final void m14471a() {
        LinearLayout.inflate(getContext(), R$layout.fq_layout_head_view_search_history, this);
        this.f7968b = (TagContainerLayout) findViewById(R$id.tag_hot);
        this.f7969c = (TagContainerLayout) findViewById(R$id.tag_history);
    }

    /* renamed from: b */
    public void m14469b(List<LabelEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (LabelEntity labelEntity : list) {
                arrayList.add(labelEntity.keyword);
            }
            this.f7968b.setTags(arrayList);
        }
    }

    public void setOnTagClickListener(TagView.AbstractC3066c cVar, TagView.AbstractC3066c cVar2) {
        if (cVar != null) {
            this.f7968b.setOnTagClickListener(cVar);
        }
        if (cVar2 != null) {
            this.f7969c.setOnTagClickListener(cVar2);
        }
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SearchHistoryHeadView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m14471a();
    }

    /* renamed from: a */
    public void m14470a(List<SearchKeywordEntity> list) {
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (SearchKeywordEntity searchKeywordEntity : list) {
                arrayList.add(searchKeywordEntity.getKeyword());
            }
            this.f7969c.setTags(arrayList);
        }
    }
}
