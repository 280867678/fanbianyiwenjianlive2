package com.seven.movie.lvideo.mvp.ui.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.seven.movie.commonres.widget.flowlayout.TagAdapter;
import com.seven.movie.commonres.widget.flowlayout.TagFlowLayout;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class VideoTagView extends LinearLayout {
    private static final int MAX_NUM = 5;
    private TagFlowLayout flList;
    private TagAdapter<TagBean> mTagAdapter;
    private OnClickListener onClickListener;
    private OnClickListener onMoreClickListener;
    private Set<Integer> selectInter;
    private ArrayList<TagBean> selectTags;
    private SelectTagsListener selectTagsListener;
    private List<TagBean> tags;
    private TextView tvLastTag;
    private TextView tvMoreTag;
    private int type;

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
        this.selectTags = new ArrayList();
        this.selectInter = new HashSet();
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_tag_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.flList = (TagFlowLayout) inflate.findViewById(R.id.flList);
        this.tvLastTag = (TextView) inflate.findViewById(R.id.tv_last_tag);
        this.tvMoreTag = (TextView) inflate.findViewById(R.id.tv_tag_more);
        this.tvLastTag.setOnClickListener(new -$$Lambda$VideoTagView$Xjr0Jv_E3T2J_cfX0uxa0gybv8U());
        this.tvMoreTag.setOnClickListener(new -$$Lambda$VideoTagView$hmU-0_xF-1RB19qJpBYFLwLHyDg());
        initFlowListener();
    }

    public /* synthetic */ void lambda$initView$0$VideoTagView(View view) {
        OnClickListener onClickListener = this.onClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
    }

    public /* synthetic */ void lambda$initView$1$VideoTagView(View view) {
        OnClickListener onClickListener = this.onMoreClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        this.tvMoreTag.setVisibility(8);
    }

    public void initFlowListener() {
        this.flList.setOnSelectListener(new -$$Lambda$VideoTagView$82q1H2AITcaZfAEWy2qmRh_K2XI(this));
        this.flList.setOnTagTipMessageListener(-$$Lambda$VideoTagView$TuElzlt9m9tm-7VUvM8HGi3CqCs.INSTANCE);
    }

    public /* synthetic */ void lambda$initFlowListener$2$VideoTagView(Set set) {
        this.selectInter = set;
        this.selectTags.clear();
        for (Integer intValue : set) {
            this.selectTags.add(this.tags.get(intValue.intValue()));
        }
        set = this.selectTagsListener;
        if (set != null) {
            set.selectTagsData(this.selectTags);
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
        TagAdapter videoTagView$1 = new VideoTagView$1(this, list);
        this.mTagAdapter = videoTagView$1;
        tagFlowLayout.setAdapter(videoTagView$1);
    }

    public void setOnClickListener(OnClickListener onClickListener) {
        this.onClickListener = onClickListener;
    }

    public void setOnMoreClickListener(OnClickListener onClickListener) {
        this.onMoreClickListener = onClickListener;
    }

    public void setNewData(String str) {
        if (!TextUtils.isEmpty(str)) {
            TagBean tagBean = new TagBean();
            tagBean.setName(str);
            this.tags.add(tagBean);
            setAddData(this.tags);
            if (this.selectInter.isEmpty() == null) {
                this.mTagAdapter.setSelectedList(this.selectInter);
            }
        }
    }

    public void addData(List<TagBean> list) {
        if (list == null) {
            return;
        }
        if (list.size() != 0) {
            this.tags.addAll(list);
            setAddData(this.tags);
            if (this.selectInter.isEmpty() == null) {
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
