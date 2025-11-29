package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.widget.CheckBox;
import androidx.core.content.C0453b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p348dc.TagList;
import com.p486fq.p000x2d5a7ca1.R;
import p423f.p437x.p439c.C7234l;

/* loaded from: classes.dex */
public final class TagListAdapter extends BaseQuickAdapter<TagList, BaseViewHolder> {
    public TagListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TagList tagList) {
        C7234l.m30617e(baseViewHolder, "helper");
        C7234l.m30617e(tagList, "item");
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(R.id.cb);
        baseViewHolder.setText(R.id.cb, tagList.getTitle());
        checkBox.setText(tagList.getTitle());
        if (tagList.isSelect()) {
            checkBox.setChecked(true);
            checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0453b.m2468d(this.mContext, R.drawable.ic_check), (Drawable) null);
            return;
        }
        checkBox.setChecked(false);
        checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
