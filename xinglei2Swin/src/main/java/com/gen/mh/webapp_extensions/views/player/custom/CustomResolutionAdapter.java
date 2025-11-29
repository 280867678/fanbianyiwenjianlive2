package com.gen.mh.webapp_extensions.views.player.custom;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import com.gen.mh.webapps.utils.Logger;
import java.util.ArrayList;
import java.util.List;

public class CustomResolutionAdapter extends Adapter<CustomResolutionViewHolder> {
    boolean isNeedSizeShow = false;
    int layoutResId;
    List<ResourceEntity> list = new ArrayList();
    int position = 0;
    CustomResolutionAdapter$ResolutionClickListener resolutionClickListener;

    public CustomResolutionAdapter(int i) {
        this.layoutResId = i;
    }

    public void setResolutionClickListener(CustomResolutionAdapter$ResolutionClickListener customResolutionAdapter$ResolutionClickListener) {
        this.resolutionClickListener = customResolutionAdapter$ResolutionClickListener;
    }

    public void refreshData(List<ResourceEntity> list, int i) {
        this.list.clear();
        this.list.addAll(list);
        Logger.i("refreshData", list.toString());
        this.position = i;
        notifyDataSetChanged();
    }

    public void setChoicePosition(int i) {
        this.position = i;
        notifyDataSetChanged();
    }

    @NonNull
    public CustomResolutionViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new CustomResolutionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(this.layoutResId, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull CustomResolutionViewHolder customResolutionViewHolder, int i) {
        CharSequence stringBuilder;
        Logger.i("onBindViewHolder", this.list.toString());
        ResourceEntity resourceEntity = (ResourceEntity) this.list.get(i);
        TextView textView = customResolutionViewHolder.textView;
        if (this.isNeedSizeShow) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(resourceEntity.getName());
            stringBuilder2.append("(");
            stringBuilder2.append(resourceEntity.getSize() / 1024);
            stringBuilder2.append("MB)");
            stringBuilder = stringBuilder2.toString();
        } else {
            stringBuilder = resourceEntity.getName();
        }
        textView.setText(stringBuilder);
        if (!this.isNeedSizeShow) {
            customResolutionViewHolder.imageView.setVisibility(resourceEntity.getResolution() == 4 ? 0 : 8);
        }
        int layoutPosition = customResolutionViewHolder.getLayoutPosition();
        if (this.position == resourceEntity.getResolution()) {
            customResolutionViewHolder.textView.setSelected(true);
        } else {
            customResolutionViewHolder.textView.setSelected(false);
        }
        customResolutionViewHolder.itemView.setOnClickListener(new CustomResolutionAdapter$1(this, resourceEntity, layoutPosition));
    }

    public int getItemCount() {
        return this.list.size();
    }
}
