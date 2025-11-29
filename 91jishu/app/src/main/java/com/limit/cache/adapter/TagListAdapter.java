package com.limit.cache.adapter;

import android.graphics.drawable.Drawable;
import android.widget.CheckBox;
import androidx.core.content.C0464b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.limit.shortvideo.p347dc.TagList;
import com.p481cw.p482x173d658.R;
import p421f.p435x.p437c.C7261l;

/* loaded from: classes.dex */
public final class TagListAdapter extends BaseQuickAdapter<TagList, BaseViewHolder> {
    public TagListAdapter(int i) {
        super(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: a */
    public void convert(BaseViewHolder baseViewHolder, TagList tagList) {
        C7261l.m1863e(baseViewHolder, "helper");
        C7261l.m1863e(tagList, "item");
        CheckBox checkBox = (CheckBox) baseViewHolder.getView(R.id.cb);
        baseViewHolder.setText(R.id.cb, tagList.getTitle());
        checkBox.setText(tagList.getTitle());
        if (tagList.isSelect()) {
            checkBox.setChecked(true);
            checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, C0464b.m24645d(this.mContext, R.drawable.ic_check), (Drawable) null);
            return;
        }
        checkBox.setChecked(false);
        checkBox.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
    }
}
