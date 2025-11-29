package com.slzhibo.library.utils.live.vod.widget;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

/* loaded from: classes2.dex */
public class LayoutQuery {
    public Activity activity;
    public Context context;
    public View rootView;
    public View view;

    public LayoutQuery(Context context, View view) {
        this.context = context;
        this.rootView = view;
    }

    private void size(boolean z, int i, boolean z2) {
        View view = this.view;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (i > 0 && z2) {
                i = dip2pixel(this.context, i);
            }
            if (z) {
                layoutParams.width = i;
            } else {
                layoutParams.height = i;
            }
            this.view.setLayoutParams(layoutParams);
        }
    }

    public LayoutQuery clicked(View.OnClickListener onClickListener) {
        View view = this.view;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        return this;
    }

    public int dip2pixel(Context context, float f) {
        return (int) TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
    }

    public LayoutQuery gone() {
        View view = this.view;
        if (view != null) {
            view.setVisibility(8);
        }
        return this;
    }

    public void height(int i, boolean z) {
        size(false, i, z);
    }

    /* renamed from: id */
    public LayoutQuery m13128id(int i) {
        View view = this.rootView;
        if (view == null) {
            this.view = this.activity.findViewById(i);
        } else {
            this.view = view.findViewById(i);
        }
        return this;
    }

    public LayoutQuery image(int i) {
        View view = this.view;
        if (view instanceof ImageView) {
            ((ImageView) view).setImageResource(i);
        }
        return this;
    }

    public LayoutQuery invisible() {
        View view = this.view;
        if (view != null) {
            view.setVisibility(4);
        }
        return this;
    }

    public float pixel2dip(Context context, float f) {
        return f / (context.getResources().getDisplayMetrics().densityDpi / 160.0f);
    }

    public LayoutQuery text(CharSequence charSequence) {
        View view = this.view;
        if (view != null && (view instanceof TextView)) {
            ((TextView) view).setText(charSequence);
        }
        return this;
    }

    public LayoutQuery visibility(int i) {
        View view = this.view;
        if (view != null) {
            view.setVisibility(i);
        }
        return this;
    }

    public LayoutQuery visible() {
        View view = this.view;
        if (view != null) {
            view.setVisibility(0);
        }
        return this;
    }

    public LayoutQuery(Activity activity) {
        this.context = activity;
        this.activity = activity;
    }
}
