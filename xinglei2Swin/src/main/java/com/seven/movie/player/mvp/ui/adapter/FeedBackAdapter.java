package com.seven.movie.player.mvp.ui.adapter;

import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.model.FeedBackModel;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

public class FeedBackAdapter extends HLWBaseAdapter<FeedBackModel, HLWBaseViewHolder> {
    List<String> select = new ArrayList();

    public List<String> getSelect() {
        return this.select;
    }

    public String getSelectList() {
        CharSequence charSequence = "";
        return this.select.toString().replace("[", charSequence).replace("]", charSequence).replace(ConstantUtils.PLACEHOLDER_STR_ONE, charSequence);
    }

    public FeedBackAdapter(int i) {
        super(i);
    }

    public void refreshData(List<FeedBackModel> list, int i) {
        setNewData(list);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, FeedBackModel feedBackModel) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_player_resolution);
        hLWBaseViewHolder.setText(R.id.tv_player_resolution, feedBackModel.getName());
        if (this.select.contains(feedBackModel.getId())) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        hLWBaseViewHolder.itemView.setOnClickListener(new -$$Lambda$FeedBackAdapter$QpfNrsXFv26IzKxgabQiNG0qH1Y(this, feedBackModel));
    }

    public /* synthetic */ void lambda$convert$0$FeedBackAdapter(FeedBackModel feedBackModel, View view) {
        setChoicePosition(feedBackModel.getId());
    }

    public void setChoicePosition(String str) {
        if (this.select.contains(str)) {
            this.select.remove(str);
        } else {
            this.select.add(str);
        }
        notifyDataSetChanged();
    }

    public void clearState() {
        this.select.clear();
        notifyDataSetChanged();
    }
}
