package com.seven.movie.commonres.widget.myrefresh;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout.LayoutParams;
import androidx.core.content.ContextCompat;
import com.scwang.smartrefresh.layout.api.RefreshFooter;
import com.scwang.smartrefresh.layout.internal.InternalAbstract;
import com.seven.movie.commonres.R$color;

public class MyPullFooterView extends InternalAbstract implements RefreshFooter {
    private ImageView imageView;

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
        this.imageView.setLayoutParams(new LayoutParams(-1, -2));
        addView(this.imageView);
        setImageView(R$color.public_white);
    }

    public void setImageView(int i) {
        this.imageView.setBackgroundColor(ContextCompat.getColor(getContext(), i));
    }
}
