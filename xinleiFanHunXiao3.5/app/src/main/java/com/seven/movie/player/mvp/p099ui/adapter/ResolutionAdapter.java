package com.seven.movie.player.mvp.p099ui.adapter;

import android.text.format.Formatter;
import android.view.View;
import android.widget.TextView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.commonservice.p069ad.bean.ResourceEntity;
import com.seven.movie.player.C5255R;
import java.util.List;

/* renamed from: com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter */
/* loaded from: classes3.dex */
public class ResolutionAdapter extends HLWBaseAdapter<ResourceEntity, HLWBaseViewHolder> {
    boolean isNeedSizeShow;
    int position;
    ResolutionClickListener resolutionClickListener;

    /* renamed from: com.seven.movie.player.mvp.ui.adapter.ResolutionAdapter$ResolutionClickListener */
    /* loaded from: classes3.dex */
    public interface ResolutionClickListener {
        void onResolutionItemClick(boolean z, int i, ResourceEntity resourceEntity);
    }

    public ResolutionAdapter(int i, boolean z) {
        super(i);
        this.position = 0;
        this.isNeedSizeShow = false;
        this.isNeedSizeShow = z;
    }

    public int getPosition() {
        for (int i = 0; i < getData().size(); i++) {
            if (this.position == getData().get(i).getResolution()) {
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
        this.position = 0;
        this.isNeedSizeShow = false;
    }

    public void refreshData(List<ResourceEntity> list, int i) {
        this.position = i;
        setNewData(list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(HLWBaseViewHolder hLWBaseViewHolder, final ResourceEntity resourceEntity) {
        String str;
        TextView textView = (TextView) hLWBaseViewHolder.getView(C5255R.C5260id.tv_player_resolution);
        int i = C5255R.C5260id.tv_player_resolution;
        if (this.isNeedSizeShow) {
            str = resourceEntity.getName() + "(" + Formatter.formatShortFileSize(this.mContext, resourceEntity.getSize() * 1024) + ")";
        } else {
            str = resourceEntity.getName();
        }
        hLWBaseViewHolder.setText(i, str);
        final int layoutPosition = hLWBaseViewHolder.getLayoutPosition();
        if (this.position == resourceEntity.getResolution()) {
            textView.setSelected(true);
        } else {
            textView.setSelected(false);
        }
        hLWBaseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.player.mvp.ui.adapter.-$$Lambda$ResolutionAdapter$g30jRam2rWPN0ZMWEtAhF2lEZIY
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ResolutionAdapter.this.lambda$convert$0$ResolutionAdapter(resourceEntity, layoutPosition, view);
            }
        });
    }

    public /* synthetic */ void lambda$convert$0$ResolutionAdapter(ResourceEntity resourceEntity, int i, View view) {
        ResolutionClickListener resolutionClickListener = this.resolutionClickListener;
        if (resolutionClickListener != null) {
            resolutionClickListener.onResolutionItemClick(this.position == resourceEntity.getResolution(), i, resourceEntity);
        }
        setChoicePosition(resourceEntity.getResolution());
    }

    public void setChoicePosition(int i) {
        this.position = i;
        notifyDataSetChanged();
    }
}
