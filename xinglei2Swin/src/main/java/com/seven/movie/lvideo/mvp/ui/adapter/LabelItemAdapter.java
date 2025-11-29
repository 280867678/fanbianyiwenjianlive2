package com.seven.movie.lvideo.mvp.ui.adapter;

import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.ArrayList;
import java.util.List;

public class LabelItemAdapter extends HLWBaseAdapter<TagBean, HLWBaseViewHolder> {
    private List<TagBean> sList = new ArrayList();

    public LabelItemAdapter() {
        super(R.layout.adapter_label_item);
    }

    public void setsList(List<TagBean> list) {
        this.sList = list;
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, TagBean tagBean) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_label);
        TextView textView2 = (TextView) hLWBaseViewHolder.getView(R.id.tv_new_label);
        if (tagBean.getId() > 0) {
            textView2.setVisibility(8);
            textView.setVisibility(0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("# ");
            stringBuilder.append(tagBean.getName());
            textView.setText(stringBuilder.toString());
            textView.setSelected(isSelect(tagBean.getName()));
        } else {
            textView.setVisibility(8);
            textView2.setVisibility(0);
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("点击添加“");
            stringBuilder2.append(tagBean.getName());
            stringBuilder2.append("”此标签");
            textView2.setText(stringBuilder2.toString());
        }
        hLWBaseViewHolder.addOnClickListener(new int[]{R.id.ll_label});
        hLWBaseViewHolder.addOnClickListener(new int[]{R.id.tv_new_label});
    }

    public boolean isSelect(String str) {
        for (TagBean name : this.sList) {
            if (str.equals(name.getName())) {
                return true;
            }
        }
        return null;
    }
}
