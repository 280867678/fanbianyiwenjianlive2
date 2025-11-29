package com.seven.movie.home.mvp.ui.adapter;

import android.content.Context;
import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundRelativeLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.R;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "isEdit", "", "type", "", "convert", "", "holder", "data", "setStatus", "setType", "Companion", "module_home_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ChannelAdapter extends HLWBaseAdapter<PlateColumn, HLWBaseViewHolder> {
    public static final int CHANNEL = 1;
    public static final int CHANNEL_MORE = 2;
    public static final ChannelAdapter$Companion Companion = new ChannelAdapter$Companion(null);
    private boolean isEdit;
    private int type = 1;

    public ChannelAdapter() {
        super(R.layout.item_channel);
    }

    protected void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable PlateColumn plateColumn) {
        RoundRelativeLayout roundRelativeLayout = hLWBaseViewHolder != null ? (RoundRelativeLayout) hLWBaseViewHolder.getView(R.id.rl_layout) : null;
        int i = this.type;
        if (i == 1) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.rl_sub, this.isEdit);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.rl_add, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.tv_new, false);
            }
            if (roundRelativeLayout != null) {
                RoundViewDelegate delegate = roundRelativeLayout.getDelegate();
                if (delegate != null) {
                    Context context = this.mContext;
                    int i2 = (!this.isEdit || plateColumn == null || plateColumn.isPersonalityFlag()) ? R.color.public_white : R.color.color_bg;
                    delegate.setBackgroundColor(ContextCompat.getColor(context, i2));
                }
            }
            if (hLWBaseViewHolder != null) {
                int i3 = R.id.rl_img;
                boolean z = plateColumn != null && plateColumn.isPersonalityFlag();
                hLWBaseViewHolder.setVisible(i3, z);
            }
        } else if (i == 2) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.rl_sub, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.rl_add, this.isEdit);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.tv_new, plateColumn != null ? plateColumn.isNew() : false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(R.id.rl_img, true);
            }
        }
        if (hLWBaseViewHolder != null) {
            i3 = R.id.tv_reduction;
            if (plateColumn != null) {
                plateColumn = plateColumn.getPlateName();
                if (plateColumn != null) {
                    hLWBaseViewHolder.setText(i3, plateColumn);
                }
            }
            plateColumn = "";
            hLWBaseViewHolder.setText(i3, plateColumn);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(new int[]{R.id.rl_layout});
        }
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setStatus(boolean z) {
        this.isEdit = z;
    }

    public final boolean isEdit() {
        return this.isEdit;
    }
}
