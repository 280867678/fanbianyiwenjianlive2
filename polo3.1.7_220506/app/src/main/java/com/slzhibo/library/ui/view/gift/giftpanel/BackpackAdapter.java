package com.slzhibo.library.ui.view.gift.giftpanel;

import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$string;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.ui.view.widget.marqueen.SimpleMarqueeView;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.slzhibo.library.utils.picker.ImageSet;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.ui.view.widget.marqueen.SimpleMF;
import p067e.slzhibo.library.utils.C5991i;

/* renamed from: com.slzhibo.library.ui.view.gift.giftpanel.BackpackAdapter */
/* loaded from: classes2.dex */
public class BackpackAdapter extends BaseQuickAdapter<BackpackItemEntity, BaseViewHolder> {

    /* renamed from: a */
    public int f7798a = -1;

    /* renamed from: b */
    public SimpleMF<String> f7799b;

    public BackpackAdapter(@Nullable List<BackpackItemEntity> list) {
        super(R$layout.fq_item_grid_bag, list);
    }

    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, BackpackItemEntity backpackItemEntity) {
        int i = 0;
        boolean z = this.f7798a == baseViewHolder.getAdapterPosition();
        baseViewHolder.setText(R$id.tv_item_title, backpackItemEntity.name).setText(R$id.tv_item_desc, m14566c(backpackItemEntity)).setText(R$id.tv_count, m14569a(backpackItemEntity.count)).setVisible(R$id.tv_item_title, !backpackItemEntity.isStayTuned).setVisible(R$id.tv_count, !backpackItemEntity.isStayTuned).setVisible(R$id.iv_item_logo, true ^ backpackItemEntity.isStayTuned).setVisible(R$id.iv_lock_icon, false).getView(R$id.ll_item_layout).setSelected(z);
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_item_logo);
        if (!backpackItemEntity.isStayTuned) {
            GlideUtils.loadImage(this.mContext, imageView, backpackItemEntity.coverUrl, R$drawable.fq_ic_gift_default);
        }
        TextView textView = (TextView) baseViewHolder.getView(R$id.tv_item_desc);
        SimpleMarqueeView simpleMarqueeView = (SimpleMarqueeView) baseViewHolder.getView(R$id.marqueeView);
        if (backpackItemEntity.isNobilityTrumpetBoolean()) {
            baseViewHolder.setText(R$id.tv_item_title, this.mContext.getString(R$string.fq_trumpet_tip));
            imageView.setImageResource(R$drawable.fq_img_trumpet);
            baseViewHolder.setVisible(R$id.iv_lock_icon, backpackItemEntity.isFreeze());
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
        } else if (TextUtils.equals(backpackItemEntity.remainTime, ImageSet.ID_ALL_MEDIA)) {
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
            this.f7799b = new SimpleMF<>(this.mContext);
            this.f7799b.m2057a((List) (backpackItemEntity.isPropFragmentBoolean() ? m14567b(backpackItemEntity) : m14571a(backpackItemEntity)));
            simpleMarqueeView.setMarqueeFactory(this.f7799b);
            simpleMarqueeView.startFlipping();
        }
    }

    /* renamed from: b */
    public void m14568b(int i) {
        this.f7798a = i;
        notifyDataSetChanged();
    }

    /* renamed from: c */
    public final String m14566c(BackpackItemEntity backpackItemEntity) {
        if (!TextUtils.equals(backpackItemEntity.remainTime, ImageSet.ID_ALL_MEDIA)) {
            return C5991i.m1497a(NumberUtils.string2long(backpackItemEntity.remainTime));
        }
        String str = backpackItemEntity.exp;
        return str != null ? this.mContext.getString(R$string.fq_props_add_exp, str) : "";
    }

    /* renamed from: b */
    public final List<String> m14567b(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C5991i.m1497a(NumberUtils.string2long(backpackItemEntity.remainTime)));
        arrayList.add(backpackItemEntity.count + "/50");
        return arrayList;
    }

    /* renamed from: a */
    public void m14573a() {
        View viewByPosition;
        if (m14572a(this.f7798a) && (viewByPosition = getViewByPosition(this.f7798a, R$id.ll_item_layout)) != null) {
            viewByPosition.setSelected(false);
        }
    }

    /* renamed from: a */
    public final List<String> m14571a(BackpackItemEntity backpackItemEntity) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(m14566c(backpackItemEntity));
        String str = backpackItemEntity.exp;
        if (str != null) {
            arrayList.add(this.mContext.getString(R$string.fq_props_add_exp, str));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final String m14569a(String str) {
        return NumberUtils.string2int(str) > 99 ? "99+" : str;
    }

    /* renamed from: a */
    public final boolean m14572a(int i) {
        return i >= 0 && i < getData().size();
    }
}
