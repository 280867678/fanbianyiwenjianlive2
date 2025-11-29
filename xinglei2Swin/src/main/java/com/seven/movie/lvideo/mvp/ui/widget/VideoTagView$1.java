package com.seven.movie.lvideo.mvp.ui.widget;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.widget.flowlayout.FlowLayout;
import com.seven.movie.commonres.widget.flowlayout.TagAdapter;
import com.seven.movie.lvideo.R;
import com.seven.movie.lvideo.mvp.model.entity.TagBean;
import java.util.List;

class VideoTagView$1 extends TagAdapter<TagBean> {
    final /* synthetic */ VideoTagView this$0;

    VideoTagView$1(VideoTagView videoTagView, List list) {
        this.this$0 = videoTagView;
        super(list);
    }

    public View getView(FlowLayout flowLayout, int i, TagBean tagBean) {
        TextView textView = (TextView) LayoutInflater.from(this.this$0.getContext()).inflate(R.layout.item_tag, flowLayout, false);
        i = new StringBuilder();
        i.append("# ");
        i.append(tagBean.getName());
        textView.setText(i.toString());
        return textView;
    }
}
