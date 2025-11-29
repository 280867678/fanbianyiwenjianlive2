package com.seven.movie.commonres.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.seven.movie.commonres.R$drawable;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonservice.lvideo.bean.SearchTypep;
import java.util.List;

public class FilterClassificationAdapter extends GVPAdapter<SearchTypep> {
    public FilterClassificationAdapter(int i) {
        super(i);
    }

    public FilterClassificationAdapter(int i, List<SearchTypep> list) {
        super(i, list);
    }

    public void bind(View view, int i, SearchTypep searchTypep) {
        ImageView imageView = (ImageView) view.findViewById(R$id.iv_select);
        TextView textView = (TextView) view.findViewById(R$id.tv_classification);
        textView.setText(searchTypep.getName());
        imageView.setVisibility(searchTypep.isSelect() ? 0 : 8);
        textView.setBackgroundResource(searchTypep.isSelect() != 0 ? R$drawable.btn_classification_yellow_bg : R$drawable.btn_classification_grey_bg);
    }

    public void setData(List<SearchTypep> list) {
        setDataList(list);
    }

    public List<SearchTypep> getDatas() {
        return getDataList();
    }
}
