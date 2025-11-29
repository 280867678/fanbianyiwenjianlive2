package com.slzhibo.library.p115ui.adapter;

import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorRes;
import androidx.core.content.ContextCompat;
import com.slzhibo.library.C6134R;
import com.slzhibo.library.model.HJProductEntity;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.slzhibo.library.ui.adapter.HJProductConfigAdapter */
/* loaded from: classes6.dex */
public class HJProductConfigAdapter extends BaseQuickAdapter<HJProductEntity, BaseViewHolder> {
    private boolean isEdit;
    private List<HJProductEntity> selectedProductList = new ArrayList();

    public HJProductConfigAdapter(int i, boolean z) {
        super(i);
        this.isEdit = z;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void convert(BaseViewHolder baseViewHolder, HJProductEntity hJProductEntity) {
        int i = 0;
        baseViewHolder.setText(C6134R.C6139id.tv_product_name, hJProductEntity.formatProductNameStr()).setText(C6134R.C6139id.tv_price, AppUtils.formatDisplayPrice(hJProductEntity.getPurchasedPrice(), false)).setGone(C6134R.C6139id.tv_rebate, hJProductEntity.isPromotionFlag()).setVisible(C6134R.C6139id.tv_promotion, hJProductEntity.isPromotionFlag()).setVisible(C6134R.C6139id.iv_more, !this.isEdit).setGone(C6134R.C6139id.iv_sort_choose, this.isEdit).addOnClickListener(C6134R.C6139id.iv_sort_choose).addOnClickListener(C6134R.C6139id.iv_more);
        TextView textView = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_rebate_price);
        TextView textView2 = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_product_status);
        TextView textView3 = (TextView) baseViewHolder.getView(C6134R.C6139id.tv_tag);
        ImageView imageView = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_sort_choose);
        ImageView imageView2 = (ImageView) baseViewHolder.getView(C6134R.C6139id.iv_cover);
        textView.getPaint().setAntiAlias(true);
        textView.getPaint().setFlags(17);
        textView.setText(AppUtils.formatMoneyUnitStr(this.mContext, hJProductEntity.getOriginalPrice(), false));
        textView.setVisibility(hJProductEntity.isPromotionFlag() ? 0 : 4);
        imageView.setSelected(isSelectProduct(hJProductEntity));
        textView2.setText(getActionText(hJProductEntity));
        textView2.setTextColor(ContextCompat.getColor(this.mContext, getActionTextColor(hJProductEntity)));
        GlideUtils.loadRoundCornersImage(this.mContext, imageView2, hJProductEntity.image, 6, C6134R.C6138drawable.fq_ic_hj_cover_default);
        if (TextUtils.isEmpty(hJProductEntity.tag)) {
            i = 4;
        }
        textView3.setVisibility(i);
        textView3.setText(hJProductEntity.tag);
    }

    public void addSelectProduct(HJProductEntity hJProductEntity) {
        if (this.selectedProductList == null) {
            this.selectedProductList = new ArrayList();
        }
        if (this.selectedProductList.contains(hJProductEntity)) {
            this.selectedProductList.remove(hJProductEntity);
        } else {
            this.selectedProductList.add(hJProductEntity);
        }
        notifyDataSetChanged();
    }

    public boolean isSelectProduct(HJProductEntity hJProductEntity) {
        return this.selectedProductList.contains(hJProductEntity);
    }

    public int getSelectProductNum() {
        return this.selectedProductList.size();
    }

    public void clearSelectProductList() {
        this.selectedProductList.clear();
    }

    public List<HJProductEntity> getSelectedProductList() {
        return this.selectedProductList;
    }

    public void switchAllSelectProductList(boolean z) {
        if (z) {
            this.selectedProductList = new ArrayList(getData());
            notifyDataSetChanged();
            return;
        }
        clearSelectProductList();
        notifyDataSetChanged();
    }

    public List<String> getSelectProductIDList() {
        ArrayList arrayList = new ArrayList();
        for (HJProductEntity hJProductEntity : this.selectedProductList) {
            arrayList.add(hJProductEntity.f3094id);
        }
        return arrayList;
    }

    public void setEdit(boolean z) {
        this.isEdit = z;
        notifyDataSetChanged();
    }

    public boolean isEdit() {
        return this.isEdit;
    }

    private String getActionText(HJProductEntity hJProductEntity) {
        if (hJProductEntity.isForbiddenFlag()) {
            return this.mContext.getString(C6134R.string.fq_hj_shelf_status_freeze);
        }
        return this.mContext.getString(hJProductEntity.isPutAwayFlag() ? C6134R.string.fq_hj_shelf_status_up : C6134R.string.fq_hj_shelf_status_down);
    }

    @ColorRes
    private int getActionTextColor(HJProductEntity hJProductEntity) {
        return hJProductEntity.isPutAwayFlag() ? C6134R.C6137color.fq_hj_status_green : C6134R.C6137color.fq_hj_status_yellow;
    }
}
