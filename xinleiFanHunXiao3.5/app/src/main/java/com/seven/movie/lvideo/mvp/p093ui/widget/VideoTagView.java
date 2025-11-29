package com.seven.movie.lvideo.mvp.p093ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.widget.flowlayout.FlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagAdapter;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;
import com.seven.movie.lvideo.C4717R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: com.seven.movie.lvideo.mvp.ui.widget.VideoTagView */
/* loaded from: classes14.dex */
public class VideoTagView extends LinearLayout {
    private static final int MAX_NUM = 5;
    private TagFlowLayout flList;
    private TagAdapter<TagBean> mTagAdapter;
    private View.OnClickListener onClickListener;
    private View.OnClickListener onMoreClickListener;
    private Set<Integer> selectInter;
    private ArrayList<TagBean> selectTags;
    private SelectTagsListener selectTagsListener;
    private List<TagBean> tags;
    private TextView tvLastTag;
    private TextView tvMoreTag;
    private int type;

    /* renamed from: com.seven.movie.lvideo.mvp.ui.widget.VideoTagView$SelectTagsListener */
    /* loaded from: classes14.dex */
    public interface SelectTagsListener {
        void selectTagsData(List<TagBean> list);
    }

    public VideoTagView(Context context) {
        this(context, null);
    }

    public VideoTagView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VideoTagView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.tags = new ArrayList();
        this.selectTags = new ArrayList<>();
        this.selectInter = new HashSet();
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C4717R.C4724layout.widget_tag_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.flList = (TagFlowLayout) inflate.findViewById(C4717R.C4722id.flList);
        this.tvLastTag = (TextView) inflate.findViewById(C4717R.C4722id.tv_last_tag);
        this.tvMoreTag = (TextView) inflate.findViewById(C4717R.C4722id.tv_tag_more);
        this.tvLastTag.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$VideoTagView$Xjr0Jv_E3T2J_cfX0uxa0gybv8U
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTagView.this.lambda$initView$0$VideoTagView(view);
            }
        });
        this.tvMoreTag.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$VideoTagView$hmU-0_xF-1RB19qJpBYFLwLHyDg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoTagView.this.lambda$initView$1$VideoTagView(view);
            }
        });
        initFlowListener();
    }

    public /* synthetic */ void lambda$initView$0$VideoTagView(View view) {
        View.OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$VideoTagView(View view) {
        View.OnClickListener onClickListener = this.onMoreClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.tvMoreTag.setVisibility(8);
    }

    public void initFlowListener() {
        this.flList.setOnSelectListener(new TagFlowLayout.OnSelectListener() { // from class: com.seven.movie.lvideo.mvp.ui.widget.-$$Lambda$VideoTagView$82q1H2AITcaZfAEWy2qmRh_K2XI
            @Override // com.seven.movie.commonres.widget.flowlayout.TagFlowLayout.OnSelectListener
            public final void onSelected(Set set) {
                VideoTagView.this.lambda$initFlowListener$2$VideoTagView(set);
            }
        });
        this.flList.setOnTagTipMessageListener($$Lambda$VideoTagView$TuElzlt9m9tm7VUvM8HGi3CqCs.INSTANCE);
    }

    public /* synthetic */ void lambda$initFlowListener$2$VideoTagView(Set set) {
        this.selectInter = set;
        this.selectTags.clear();
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            this.selectTags.add(this.tags.get(((Integer) it2.next()).intValue()));
        }
        SelectTagsListener selectTagsListener = this.selectTagsListener;
        if (selectTagsListener != null) {
            selectTagsListener.selectTagsData(this.selectTags);
        }
    }

    public void setDatas(List<TagBean> list) {
        this.tags = list;
        setAddData(list);
    }

    private void setAddData(List<TagBean> list) {
        if (this.flList.getVisibility() == 8) {
            this.flList.setVisibility(0);
        }
        this.flList.setMaxSelectCount(5);
        TagFlowLayout tagFlowLayout = this.flList;
        TagAdapter<TagBean> tagAdapter = new TagAdapter<TagBean>(list) { // from class: com.seven.movie.lvideo.mvp.ui.widget.VideoTagView.1
            public View getView(FlowLayout flowLayout, int i, TagBean tagBean) {
                TextView textView = (TextView) LayoutInflater.from(VideoTagView.this.getContext()).inflate(C4717R.C4724layout.item_tag, (ViewGroup) flowLayout, false);
                textView.setText("# " + tagBean.getName());
                return textView;
            }
        };
        this.mTagAdapter = tagAdapter;
        tagFlowLayout.setAdapter(tagAdapter);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setOnMoreClickListener(View.OnClickListener onClickListener) {
        this.onMoreClickListener = onClickListener;
    }

    public void setNewData(String str) {
        if (!TextUtils.isEmpty(str)) {
            TagBean tagBean = new TagBean();
            tagBean.setName(str);
            this.tags.add(tagBean);
            setAddData(this.tags);
            if (!this.selectInter.isEmpty()) {
                this.mTagAdapter.setSelectedList(this.selectInter);
            }
        }
    }

    public void addData(List<TagBean> list) {
        if (list != null && list.size() != 0) {
            this.tags.addAll(list);
            setAddData(this.tags);
            if (!this.selectInter.isEmpty()) {
                this.mTagAdapter.setSelectedList(this.selectInter);
            }
        }
    }

    public void setType(int i, boolean z) {
        this.type = i;
        this.tvLastTag.setVisibility(i == 1 ? 8 : 0);
        if (i != 1) {
            return;
        }
        if (z) {
            this.tvMoreTag.setVisibility(0);
        } else {
            this.tvMoreTag.setVisibility(8);
        }
    }

    public ArrayList<TagBean> getSelectTags() {
        return this.selectTags;
    }

    public void setSelectTagsListener(SelectTagsListener selectTagsListener) {
        this.selectTagsListener = selectTagsListener;
    }
}
