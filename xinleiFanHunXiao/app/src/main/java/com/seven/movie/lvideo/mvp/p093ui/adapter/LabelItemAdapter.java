package com.seven.movie.lvideo.mvp.p093ui.adapter;

import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.C4721R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.lvideo.mvp.ui.adapter.LabelItemAdapter */
/* loaded from: classes14.dex */
public class LabelItemAdapter extends HLWBaseAdapter<TagBean, HLWBaseViewHolder> {
    private List<TagBean> sList = new ArrayList();

    public LabelItemAdapter() {
        super(C4721R.C4728layout.adapter_label_item);
    }

    public void setsList(List<TagBean> list) {
        this.sList = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, TagBean tagBean) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(C4721R.C4726id.tv_label);
        TextView textView2 = (TextView) hLWBaseViewHolder.getView(C4721R.C4726id.tv_new_label);
        if (tagBean.getId() > 0) {
            textView2.setVisibility(8);
            textView.setVisibility(0);
            textView.setText("# " + tagBean.getName());
            textView.setSelected(isSelect(tagBean.getName()));
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(0);
            textView2.setText("点击添加“" + tagBean.getName() + "”此标签");
        }
        hLWBaseViewHolder.addOnClickListener(C4721R.C4726id.ll_label);
        hLWBaseViewHolder.addOnClickListener(C4721R.C4726id.tv_new_label);
    }

    public boolean isSelect(String str) {
        for (TagBean tagBean : this.sList) {
            if (str.equals(tagBean.getName())) {
                return true;
            }
        }
        return false;
    }
}
