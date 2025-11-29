package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.widget.CheckBox;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p352dc.TagList;
import com.p490wr.p491xf0493707.R;
import p426f.p440x.p442c.C7603l;

/* loaded from: classes.dex */
public final class TagListAdapter extends BaseQuickAdapter<TagList, BaseViewHolder> {
    public TagListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TagList tagList) {
        C7603l.m1980e(baseViewHolder, "helper");
        C7603l.m1980e(tagList, "item");
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(R.id.cb);
        baseViewHolder.setText(R.id.cb, tagList.getTitle());
        checkBox.setText(tagList.getTitle());
        if (tagList.isSelect()) {
            checkBox.setChecked(true);
            checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0464b.m25680d(this.mContext, R.drawable.ic_check), (Drawable) null);
            return;
        }
        checkBox.setChecked(false);
        checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
