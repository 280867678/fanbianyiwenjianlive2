package com.limit.cache.adapter;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.chad.library.adapter.base.BaseMultiItemQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p340h.C5534k;
import com.p481cw.p482x173d658.R;
import java.util.List;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class ExpandableItemAdapter extends BaseMultiItemQuickAdapter<MultiItemEntity, BaseViewHolder> {

    /* renamed from: a */
    public static final C5298a f22695a = new C5298a(null);

    /* renamed from: com.limit.cache.adapter.ExpandableItemAdapter$a */
    /* loaded from: classes.dex */
    public static final class C5298a {
        private C5298a() {
        }

        public /* synthetic */ C5298a(C7256g c7256g) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandableItemAdapter(List<? extends MoviesTag> list) {
        super(list);
        C7261l.m1863e(list, "dataList");
        addItemType(0, R.layout.item_title_tag);
        addItemType(1, R.layout.item_sub_tag);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m7830b(BaseViewHolder baseViewHolder, MoviesTag moviesTag, ExpandableItemAdapter expandableItemAdapter, View view) {
        C7261l.m1863e(baseViewHolder, "$holder");
        C7261l.m1863e(moviesTag, "$titleData");
        C7261l.m1863e(expandableItemAdapter, "this$0");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (moviesTag.isExpanded()) {
            expandableItemAdapter.collapse(adapterPosition);
        } else {
            expandableItemAdapter.expand(adapterPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [android.text.SpannableString, android.text.Spannable] */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(final BaseViewHolder baseViewHolder, MultiItemEntity multiItemEntity) {
        String str;
        String str2;
        ForegroundColorSpan foregroundColorSpan;
        int i;
        C7261l.m1863e(baseViewHolder, "holder");
        C7261l.m1863e(multiItemEntity, "item");
        int itemViewType = baseViewHolder.getItemViewType();
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                return;
            }
            VideoTag videoTag = (VideoTag) multiItemEntity;
            baseViewHolder.setText(R.id.cbTag, videoTag.getTitle());
            if (videoTag.isSelected()) {
                baseViewHolder.setChecked(R.id.cbTag, true);
            } else {
                baseViewHolder.setChecked(R.id.cbTag, false);
            }
            baseViewHolder.addOnClickListener(R.id.cbTag);
            return;
        }
        final MoviesTag moviesTag = (MoviesTag) multiItemEntity;
        if (moviesTag.getSelectedCount() > 0) {
            ?? spannableString = new SpannableString("(已选中" + moviesTag.getSelectedCount() + "项内容)");
            if (moviesTag.getSelectedCount() < 10) {
                foregroundColorSpan = new ForegroundColorSpan(C5534k.m6985f(this.mContext, R.color.colorAccent));
                i = 5;
            } else {
                foregroundColorSpan = new ForegroundColorSpan(C5534k.m6985f(this.mContext, R.color.colorAccent));
                i = 6;
            }
            spannableString.setSpan(foregroundColorSpan, 4, i, 33);
            str = spannableString;
        } else {
            str = "";
        }
        baseViewHolder.setText(R.id.tvSelectCount, str);
        baseViewHolder.setText(R.id.tvTitleTag, moviesTag.getTitle());
        if (moviesTag.isExpanded()) {
            baseViewHolder.setImageResource(R.id.imgToggle, R.drawable.arrow_up);
            str2 = "收起";
        } else {
            baseViewHolder.setImageResource(R.id.imgToggle, R.drawable.arrow_down);
            str2 = "展开";
        }
        baseViewHolder.setText(R.id.tvToggle, str2);
        baseViewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.adapter.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExpandableItemAdapter.m7830b(BaseViewHolder.this, moviesTag, this, view);
            }
        });
    }
}
