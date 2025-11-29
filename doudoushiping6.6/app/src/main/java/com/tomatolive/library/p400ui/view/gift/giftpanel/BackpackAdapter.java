package com.tomatolive.library.p400ui.view.gift.giftpanel;

import android.support.annotation.AbstractC0209ag;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.BackpackItemEntity;
import com.tomatolive.library.p400ui.view.widget.marqueen.SimpleMF;
import com.tomatolive.library.p400ui.view.widget.marqueen.SimpleMarqueeView;
import com.tomatolive.library.utils.DateUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.NumberUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.gift.giftpanel.BackpackAdapter */
/* loaded from: classes5.dex */
public class BackpackAdapter extends BaseQuickAdapter<BackpackItemEntity, BaseViewHolder> {
    private SimpleMF<String> marqueeFactory;
    private int selectedPosition = -1;

    public BackpackAdapter(@AbstractC0209ag List<BackpackItemEntity> list) {
        super(C14375R.C14379layout.fq_item_grid_bag, list);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, BackpackItemEntity backpackItemEntity) {
        int i = 0;
        boolean z = this.selectedPosition == baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(C14375R.C14378id.tv_item_title, backpackItemEntity.name).setText(C14375R.C14378id.tv_item_desc, getRemainTime(backpackItemEntity)).setText(C14375R.C14378id.tv_count, formatCount(backpackItemEntity.count)).setVisible(C14375R.C14378id.tv_item_title, !backpackItemEntity.isStayTuned).setVisible(C14375R.C14378id.tv_count, !backpackItemEntity.isStayTuned).setVisible(C14375R.C14378id.iv_item_logo, true ^ backpackItemEntity.isStayTuned).setVisible(C14375R.C14378id.iv_lock_icon, false).getView(C14375R.C14378id.ll_item_layout).setSelected(z);
        ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_item_logo);
        if (!backpackItemEntity.isStayTuned) {
            GlideUtils.loadImage(this.mContext, imageView, backpackItemEntity.coverUrl, C14375R.C14377drawable.fq_ic_gift_default);
        }
        TextView textView = (TextView) baseViewHolder.getView(C14375R.C14378id.tv_item_desc);
        SimpleMarqueeView simpleMarqueeView = (SimpleMarqueeView) baseViewHolder.getView(C14375R.C14378id.marqueeView);
        if (backpackItemEntity.isNobilityTrumpetBoolean()) {
            baseViewHolder.setText(C14375R.C14378id.tv_item_title, this.mContext.getString(C14375R.string.fq_trumpet_tip));
            imageView.setImageResource(C14375R.C14377drawable.fq_img_trumpet);
            baseViewHolder.setVisible(C14375R.C14378id.iv_lock_icon, backpackItemEntity.isFreeze());
            textView.setVisibility(4);
            simpleMarqueeView.setVisibility(4);
        } else if (!z) {
            simpleMarqueeView.setVisibility(4);
            if (simpleMarqueeView.isFlipping()) {
                simpleMarqueeView.stopFlipping();
            }
            if (backpackItemEntity.isStayTuned) {
                i = 4;
            }
            textView.setVisibility(i);
        } else if (TextUtils.equals(backpackItemEntity.remainTime, "-1")) {
            textView.setVisibility(0);
            simpleMarqueeView.setVisibility(4);
            if (simpleMarqueeView.isFlipping()) {
                simpleMarqueeView.stopFlipping();
            }
        } else {
            textView.setVisibility(4);
            if (backpackItemEntity.isStayTuned) {
                i = 4;
            }
            simpleMarqueeView.setVisibility(i);
            this.marqueeFactory = new SimpleMF<>(this.mContext);
            this.marqueeFactory.setData(backpackItemEntity.isPropFragmentBoolean() ? getPropMarqueeData(backpackItemEntity) : getMarqueeData(backpackItemEntity));
            simpleMarqueeView.setMarqueeFactory(this.marqueeFactory);
            simpleMarqueeView.startFlipping();
        }
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
        notifyDataSetChanged();
    }

    public void clearSelectedPosition() {
        View viewByPosition;
        if (isPosition(this.selectedPosition) && (viewByPosition = getViewByPosition(this.selectedPosition, C14375R.C14378id.ll_item_layout)) != null) {
            viewByPosition.setSelected(false);
        }
    }

    public int getSelectedPosition() {
        return this.selectedPosition;
    }

    public BackpackItemEntity getSelectedItem() {
        int i = this.selectedPosition;
        if (i <= 0) {
            return null;
        }
        return getItem(i);
    }

    private String getRemainTime(BackpackItemEntity backpackItemEntity) {
        if (TextUtils.equals(backpackItemEntity.remainTime, "-1")) {
            return backpackItemEntity.exp != null ? this.mContext.getString(C14375R.string.fq_props_add_exp, backpackItemEntity.exp) : "";
        }
        return DateUtils.getLaveMinuteTimeSpan(NumberUtils.string2long(backpackItemEntity.remainTime));
    }

    private List<String> getMarqueeData(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(getRemainTime(backpackItemEntity));
        if (backpackItemEntity.exp != null) {
            arrayList.add(this.mContext.getString(C14375R.string.fq_props_add_exp, backpackItemEntity.exp));
        }
        return arrayList;
    }

    private List<String> getPropMarqueeData(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(DateUtils.getLaveMinuteTimeSpan(NumberUtils.string2long(backpackItemEntity.remainTime)));
        arrayList.add(backpackItemEntity.count + "/50");
        return arrayList;
    }

    private String formatCount(String str) {
        return NumberUtils.string2int(str) > 99 ? "99+" : str;
    }

    private boolean isPosition(int i) {
        return i >= 0 && i < getData().size();
    }
}
