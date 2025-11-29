package com.seven.movie.home.mvp.p080ui.adapter;

import androidx.core.content.ContextCompat;
import com.flyco.roundview.RoundRelativeLayout;
import com.flyco.roundview.RoundViewDelegate;
import com.seven.movie.commondata.entity.rep.PlateColumn;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.commonres.recyclerview.HLWBaseViewHolder;
import com.seven.movie.home.C4541R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u000f2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0004J\u001c\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0002H\u0014J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\bR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseAdapter;", "Lcom/seven/movie/commondata/entity/rep/PlateColumn;", "Lcom/seven/movie/commonres/recyclerview/HLWBaseViewHolder;", "()V", "isEdit", "", "type", "", "convert", "", "holder", "data", "setStatus", "setType", "Companion", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.home.mvp.ui.adapter.ChannelAdapter */
/* loaded from: classes12.dex */
public final class ChannelAdapter extends HLWBaseAdapter<PlateColumn, HLWBaseViewHolder> {
    public static final int CHANNEL = 1;
    public static final int CHANNEL_MORE = 2;
    public static final Companion Companion = new Companion(null);
    private boolean isEdit;
    private int type = 1;

    public ChannelAdapter() {
        super(C4541R.C4548layout.item_channel);
    }

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/home/mvp/ui/adapter/ChannelAdapter$Companion;", "", "()V", "CHANNEL", "", "CHANNEL_MORE", "module_home_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.home.mvp.ui.adapter.ChannelAdapter$Companion */
    /* loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(@Nullable HLWBaseViewHolder hLWBaseViewHolder, @Nullable PlateColumn plateColumn) {
        String str;
        RoundViewDelegate delegate;
        RoundRelativeLayout roundRelativeLayout = hLWBaseViewHolder != null ? (RoundRelativeLayout) hLWBaseViewHolder.getView(C4541R.C4546id.rl_layout) : null;
        int i = this.type;
        if (i == 1) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_sub, this.isEdit);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_add, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.tv_new, false);
            }
            if (!(roundRelativeLayout == null || (delegate = roundRelativeLayout.getDelegate()) == null)) {
                delegate.setBackgroundColor(ContextCompat.getColor(this.mContext, (!this.isEdit || plateColumn == null || plateColumn.isPersonalityFlag()) ? C4541R.C4544color.public_white : C4541R.C4544color.color_bg));
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_img, plateColumn != null && plateColumn.isPersonalityFlag());
            }
        } else if (i == 2) {
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_sub, false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_add, this.isEdit);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.tv_new, plateColumn != null ? plateColumn.isNew() : false);
            }
            if (hLWBaseViewHolder != null) {
                hLWBaseViewHolder.setVisible(C4541R.C4546id.rl_img, true);
            }
        }
        if (hLWBaseViewHolder != null) {
            int i2 = C4541R.C4546id.tv_reduction;
            if (plateColumn == null || (str = plateColumn.getPlateName()) == null) {
                str = "";
            }
            hLWBaseViewHolder.setText(i2, str);
        }
        if (hLWBaseViewHolder != null) {
            hLWBaseViewHolder.addOnClickListener(C4541R.C4546id.rl_layout);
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
