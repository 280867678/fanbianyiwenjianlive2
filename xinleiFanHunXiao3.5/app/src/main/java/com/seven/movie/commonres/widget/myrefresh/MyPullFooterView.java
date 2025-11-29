package com.seven.movie.commonres.widget.myrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.content.ContextCompat;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.C4053R;

/* loaded from: classes10.dex */
public class MyPullFooterView extends InternalAbstract implements RefreshFooter {
    private ImageView imageView;

    @Override // com.scwang.smartrefresh.layout.api.RefreshFooter
    public boolean setNoMoreData(boolean z) {
        return false;
    }

    public MyPullFooterView(Context context) {
        this(context, null);
    }

    public MyPullFooterView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyPullFooterView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.imageView = new ImageView(getContext());
        this.imageView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        addView(this.imageView);
        setImageView(C4053R.C4056color.public_white);
    }

    public void setImageView(int i) {
        this.imageView.setBackgroundColor(ContextCompat.getColor(getContext(), i));
    }
}
