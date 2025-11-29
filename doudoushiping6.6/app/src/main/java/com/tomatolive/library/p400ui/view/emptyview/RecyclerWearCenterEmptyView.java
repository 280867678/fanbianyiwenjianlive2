package com.tomatolive.library.p400ui.view.emptyview;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tomatolive.library.C14375R;

/* renamed from: com.tomatolive.library.ui.view.emptyview.RecyclerWearCenterEmptyView */
/* loaded from: classes5.dex */
public class RecyclerWearCenterEmptyView extends LinearLayout {
    private int emptyType;
    private Context mContext;
    private TextView tvText;

    public RecyclerWearCenterEmptyView(Context context) {
        this(context, null, 0);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0);
    }

    public RecyclerWearCenterEmptyView(Context context, int i) {
        this(context, null, i);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, 0, i);
    }

    public RecyclerWearCenterEmptyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i);
        this.mContext = context;
        this.emptyType = i2;
        initView();
    }

    private void initView() {
        inflate(getContext(), C14375R.C14379layout.fq_achieve_layout_empty_view_wear_center, this);
        this.tvText = (TextView) findViewById(C14375R.C14378id.tv_empty_text);
        this.tvText.setText(getEmptyText());
        this.tvText.setTextColor(ContextCompat.getColor(this.mContext, C14375R.color.fq_achieve_gray_878787));
        setDrawableTop();
    }

    private String getEmptyText() {
        int i = this.emptyType;
        if (i != 47) {
            return i != 48 ? "" : this.mContext.getString(C14375R.string.fq_achieve_no_speak_prefix);
        }
        return this.mContext.getString(C14375R.string.fq_achieve_no_speak_medal);
    }

    private void setDrawableTop() {
        Drawable drawable;
        int i = this.emptyType;
        if (i != 47) {
            drawable = i != 48 ? null : ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_ic_achieve_empty_speak_prefix);
        } else {
            drawable = ContextCompat.getDrawable(this.mContext, C14375R.C14377drawable.fq_ic_achieve_empty_speak_icon);
        }
        this.tvText.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
    }
}
