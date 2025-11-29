package com.gen.p060mh.webapp_extensions.views.player.custom;

import android.support.annotation.NonNull;
import android.support.p005v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.gen.p060mh.webapps.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomResolutionAdapter */
public class CustomResolutionAdapter extends RecyclerView.Adapter<CustomResolutionViewHolder> {
    boolean isNeedSizeShow = false;
    int layoutResId;
    List<ResourceEntity> list = new ArrayList();
    int position = 0;
    ResolutionClickListener resolutionClickListener;

    /* renamed from: com.gen.mh.webapp_extensions.views.player.custom.CustomResolutionAdapter$ResolutionClickListener */
    public interface ResolutionClickListener {
        void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity);
    }

    public CustomResolutionAdapter(int i) {
        this.layoutResId = i;
    }

    public void setResolutionClickListener(ResolutionClickListener resolutionClickListener2) {
        this.resolutionClickListener = resolutionClickListener2;
    }

    public void refreshData(List<ResourceEntity> list2, int i) {
        this.list.clear();
        this.list.addAll(list2);
        Logger.m1712i("refreshData", list2.toString());
        this.position = i;
        notifyDataSetChanged();
    }

    public void setChoicePosition(int i) {
        this.position = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p005v7.widget.RecyclerView.Adapter
    @NonNull
    public CustomResolutionViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i) {
        return new CustomResolutionViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(this.layoutResId, viewGroup, false));
    }

    public void onBindViewHolder(@NonNull CustomResolutionViewHolder customResolutionViewHolder, int i) {
        String str;
        Logger.m1712i("onBindViewHolder", this.list.toString());
        final ResourceEntity resourceEntity = this.list.get(i);
        TextView textView = customResolutionViewHolder.textView;
        if (this.isNeedSizeShow) {
            str = resourceEntity.getName() + "(" + (resourceEntity.getSize() / 1024) + "MB)";
        } else {
            str = resourceEntity.getName();
        }
        textView.setText(str);
        if (!this.isNeedSizeShow) {
            customResolutionViewHolder.imageView.setVisibility(resourceEntity.getResolution() == 4 ? 0 : 8);
        }
        final int layoutPosition = customResolutionViewHolder.getLayoutPosition();
        if (this.position == resourceEntity.getResolution()) {
            customResolutionViewHolder.textView.setSelected(true);
        } else {
            customResolutionViewHolder.textView.setSelected(false);
        }
        customResolutionViewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            /* class com.gen.p060mh.webapp_extensions.views.player.custom.CustomResolutionAdapter.View$OnClickListenerC17381 */

            public void onClick(View view) {
                CustomResolutionAdapter customResolutionAdapter = CustomResolutionAdapter.this;
                ResolutionClickListener resolutionClickListener = customResolutionAdapter.resolutionClickListener;
                if (resolutionClickListener != null) {
                    resolutionClickListener.onResolutionItemClick(customResolutionAdapter.position == resourceEntity.getResolution(), layoutPosition, resourceEntity);
                }
                CustomResolutionAdapter.this.setChoicePosition(resourceEntity.getResolution());
            }
        });
    }

    @Override // android.support.p005v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.list.size();
    }
}
