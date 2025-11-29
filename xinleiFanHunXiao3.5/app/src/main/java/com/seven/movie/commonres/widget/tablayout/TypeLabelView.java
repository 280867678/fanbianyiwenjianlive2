package com.seven.movie.commonres.widget.tablayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

/* loaded from: classes10.dex */
public class TypeLabelView extends LinearLayout implements TypeLabelDataSetHelper {
    int mItemLayout;
    Hashtable map;
    int offset;
    Rect rect;
    Rect rectPadding;
    TypeLabelClickListener typeLabelClickListener;

    public TypeLabelView(Context context) {
        this(context, null);
    }

    public TypeLabelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.map = new Hashtable();
        this.offset = 0;
        this.mItemLayout = 0;
        if (attributeSet != null) {
            initData(attributeSet);
        }
        initView();
    }

    private void initData(AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.TypeLabelView);
        this.rectPadding.left = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.TypeLabelView_padding_left, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.right = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.TypeLabelView_padding_right, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.top = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.TypeLabelView_padding_top, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.bottom = obtainStyledAttributes.getDimensionPixelOffset(C4053R.styleable.TypeLabelView_padding_bottom, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        obtainStyledAttributes.recycle();
    }

    private void initView() {
        if (this.rectPadding == null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 5.0f);
            this.rectPadding = new Rect(dpToPixel, dpToPixel, dpToPixel, dpToPixel);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        measureView(i, i2);
    }

    public void measureView(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.rect = new Rect();
        int childCount = getChildCount();
        Rect rect = this.rect;
        rect.left = 0;
        rect.right = 0;
        rect.top = 5;
        rect.bottom = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            childAt.measure(0, 0);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            i4 += measuredWidth;
            Rect rect2 = new Rect();
            this.rect.left = getPosition(i3 - i5, i3);
            Rect rect3 = this.rect;
            rect3.right = rect3.left + childAt.getMeasuredWidth();
            if (i4 >= size) {
                Rect rect4 = this.rect;
                rect4.left = 0;
                rect4.right = rect4.left + childAt.getMeasuredWidth();
                Rect rect5 = this.rect;
                rect5.top = i6 + measuredHeight + this.offset;
                i5 = i3;
                i4 = measuredWidth;
            }
            Rect rect6 = this.rect;
            rect6.bottom = rect6.top + childAt.getMeasuredHeight();
            Rect rect7 = this.rect;
            int i7 = rect7.top;
            rect2.left = rect7.left;
            rect2.top = this.offset + i7;
            rect2.right = rect7.right;
            rect2.bottom = rect7.bottom;
            this.map.put(childAt, rect2);
            i3++;
            i6 = i7;
        }
        setMeasuredDimension(size, this.rect.bottom);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new LinearLayout.LayoutParams(0, 0);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        layoutView();
    }

    public void layoutView() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            Rect rect = (Rect) this.map.get(childAt);
            if (rect != null) {
                childAt.layout(rect.left, rect.top, rect.right, rect.bottom);
            }
        }
    }

    public int getPosition(int i, int i2) {
        if (i <= 0) {
            return getPaddingLeft();
        }
        int i3 = i2 - 1;
        return getPosition(i - 1, i3) + getChildAt(i3).getMeasuredWidth() + this.offset;
    }

    @Override // com.seven.movie.commonres.widget.tablayout.TypeLabelDataSetHelper
    public int getItemLayout() {
        int i = this.mItemLayout;
        return i == 0 ? C4053R.C4060layout.item_type_label : i;
    }

    @Override // com.seven.movie.commonres.widget.tablayout.TypeLabelDataSetHelper
    public void setItemLayout(int i) {
        this.mItemLayout = i;
    }

    @Override // com.seven.movie.commonres.widget.tablayout.TypeLabelDataSetHelper
    public void setDataList(List<String> list) {
        setupView(list);
    }

    public void setLabelColor(Color... colorArr) {
        Arrays.asList(colorArr);
    }

    private void setupView(List<String> list) {
        removeAllViews();
        for (final int i = 0; i < list.size(); i++) {
            ViewGroup viewGroup = (ViewGroup) LinearLayout.inflate(getContext(), getItemLayout(), null);
            setText((TextView) viewGroup.getChildAt(0), list.get(i));
            Rect rect = this.rectPadding;
            viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            addView(viewGroup);
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.tablayout.-$$Lambda$TypeLabelView$4bT_MCpDNRFrWaLyfffFc6Qkqmw
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TypeLabelView.this.lambda$setupView$0$TypeLabelView(i, view);
                }
            });
        }
    }

    public /* synthetic */ void lambda$setupView$0$TypeLabelView(int i, View view) {
        TypeLabelClickListener typeLabelClickListener = this.typeLabelClickListener;
        if (typeLabelClickListener != null) {
            typeLabelClickListener.onLabelClick(i);
        }
    }

    public void setText(TextView textView, String str) {
        textView.setText(str);
    }
}
