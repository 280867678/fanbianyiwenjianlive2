package com.seven.movie.player.mvp.ui.adapter;

import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.ad.bean.ResourceEntity;
import com.seven.movie.player.R;
import java.util.List;

public class ResolutionAdapter extends HLWBaseAdapter<ResourceEntity, HLWBaseViewHolder> {
    boolean isNeedSizeShow = false;
    int position = 0;
    ResolutionClickListener resolutionClickListener;

    public interface ResolutionClickListener {
        void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity);
    }

    public ResolutionAdapter(int i, boolean z) {
        super(i);
        this.isNeedSizeShow = z;
    }

    public int getPosition() {
        for (int i = 0; i < getData().size(); i++) {
            if (this.position == ((ResourceEntity) getData().get(i)).getResolution()) {
                return i;
            }
        }
        return 0;
    }

    public void setResolutionClickListener(ResolutionClickListener resolutionClickListener) {
        this.resolutionClickListener = resolutionClickListener;
    }

    public ResolutionAdapter(int i) {
        super(i);
    }

    public void refreshData(List<ResourceEntity> list, int i) {
        this.position = i;
        setNewData(list);
    }

    protected void convert(HLWBaseViewHolder hLWBaseViewHolder, ResourceEntity resourceEntity) {
        CharSequence stringBuilder;
        TextView textView = (TextView) hLWBaseViewHolder.getView(R.id.tv_player_resolution);
        int i = R.id.tv_player_resolution;
        if (this.isNeedSizeShow) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(resourceEntity.getName());
            stringBuilder2.append("(");
            stringBuilder2.append(Formatter.formatShortFileSize(this.mContext, resourceEntity.getSize() * 1024));
            stringBuilder2.append(")");
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder = resourceEntity.getName();
        }
        hLWBaseViewHolder.setText(i, stringBuilder);
        i = hLWBaseViewHolder.getLayoutPosition();
        if (this.position == resourceEntity.getResolution()) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        hLWBaseViewHolder.itemView.setOnClickListener(new -$$Lambda$ResolutionAdapter$g30jRam2rWPN0ZMWEtAhF2lEZIY(this, resourceEntity, i));
    }

    public /* synthetic */ void lambda$convert$0$ResolutionAdapter(ResourceEntity resourceEntity, int i, View view) {
        view = this.resolutionClickListener;
        if (view != null) {
            view.onResolutionItemClick(this.position == resourceEntity.getResolution(), i, resourceEntity);
        }
        setChoicePosition(resourceEntity.getResolution());
    }

    public void setChoicePosition(int i) {
        this.position = i;
        notifyDataSetChanged();
    }
}
