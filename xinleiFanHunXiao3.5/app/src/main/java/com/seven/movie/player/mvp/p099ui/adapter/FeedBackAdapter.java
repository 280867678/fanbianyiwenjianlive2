package com.seven.movie.player.mvp.p099ui.adapter;

import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.model.FeedBackModel;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.adapter.FeedBackAdapter */
/* loaded from: classes3.dex */
public class FeedBackAdapter extends HLWBaseAdapter<FeedBackModel, HLWBaseViewHolder> {
    List<String> select = new ArrayList();

    public List<String> getSelect() {
        return this.select;
    }

    public String getSelectList() {
        return this.select.toString().replace("[", "").replace("]", "").replace(ConstantUtils.PLACEHOLDER_STR_ONE, "");
    }

    public FeedBackAdapter(int i) {
        super(i);
    }

    public void refreshData(List<FeedBackModel> list, int i) {
        setNewData(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final FeedBackModel feedBackModel) {
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5255R.C5260id.tv_player_resolution);
        hLWBaseViewHolder.setText(C5255R.C5260id.tv_player_resolution, feedBackModel.getName());
        if (this.select.contains(feedBackModel.getId())) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.adapter.-$$Lambda$FeedBackAdapter$QpfNrsXFv26IzKxgabQiNG0qH1Y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FeedBackAdapter.this.lambda$convert$0$FeedBackAdapter(feedBackModel, view);
            }
        });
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
