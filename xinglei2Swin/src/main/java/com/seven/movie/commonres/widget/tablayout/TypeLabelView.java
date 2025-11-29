package com.seven.movie.commonres.widget.tablayout;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.List;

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
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.TypeLabelView);
        this.rectPadding.left = attributeSet.getDimensionPixelOffset(R$styleable.TypeLabelView_padding_left, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.right = attributeSet.getDimensionPixelOffset(R$styleable.TypeLabelView_padding_right, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.top = attributeSet.getDimensionPixelOffset(R$styleable.TypeLabelView_padding_top, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        this.rectPadding.bottom = attributeSet.getDimensionPixelOffset(R$styleable.TypeLabelView_padding_bottom, (int) DeviceUtils.dpToPixel(getContext(), 5.0f));
        attributeSet.recycle();
    }

    private void initView() {
        if (this.rectPadding == null) {
            int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 5.0f);
            this.rectPadding = new Rect(dpToPixel, dpToPixel, dpToPixel, dpToPixel);
        }
    }

    protected void onMeasure(int i, int i2) {
        measureView(i, i2);
    }

    public void measureView(int i, int i2) {
        i = MeasureSpec.getSize(i);
        this.rect = new Rect();
        i2 = getChildCount();
        Rect rect = this.rect;
        rect.left = 0;
        rect.right = 0;
        rect.top = 5;
        rect.bottom = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i3 < i2) {
            View childAt = getChildAt(i3);
            childAt.measure(0, 0);
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            i4 += measuredWidth;
            Rect rect2 = new Rect();
            this.rect.left = getPosition(i3 - i5, i3);
            Rect rect3 = this.rect;
            rect3.right = rect3.left + childAt.getMeasuredWidth();
            if (i4 >= i) {
                i6 += measuredHeight;
                Rect rect4 = this.rect;
                rect4.left = 0;
                rect4.right = rect4.left + childAt.getMeasuredWidth();
                this.rect.top = i6 + this.offset;
                i5 = i3;
                i4 = measuredWidth;
            }
            Rect rect5 = this.rect;
            rect5.bottom = rect5.top + childAt.getMeasuredHeight();
            rect5 = this.rect;
            measuredWidth = rect5.top;
            rect2.left = rect5.left;
            rect2.top = this.offset + measuredWidth;
            rect2.right = rect5.right;
            rect2.bottom = rect5.bottom;
            this.map.put(childAt, rect2);
            i3++;
            i6 = measuredWidth;
        }
        setMeasuredDimension(i, this.rect.bottom);
    }

    protected LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(0, 0);
    }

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
        i2--;
        return (getPosition(i - 1, i2) + getChildAt(i2).getMeasuredWidth()) + this.offset;
    }

    public int getItemLayout() {
        int i = this.mItemLayout;
        return i == 0 ? R$layout.item_type_label : i;
    }

    public void setItemLayout(int i) {
        this.mItemLayout = i;
    }

    public void setDataList(List<String> list) {
        setupView(list);
    }

    public void setLabelColor(Color... colorArr) {
        Arrays.asList(colorArr);
    }

    private void setupView(List<String> list) {
        removeAllViews();
        for (int i = 0; i < list.size(); i++) {
            ViewGroup viewGroup = (ViewGroup) LinearLayout.inflate(getContext(), getItemLayout(), null);
            setText((TextView) viewGroup.getChildAt(0), (String) list.get(i));
            Rect rect = this.rectPadding;
            viewGroup.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            addView(viewGroup);
            viewGroup.setOnClickListener(new -$$Lambda$TypeLabelView$4bT_MCpDNRFrWaLyfffFc6Qkqmw(this, i));
        }
    }

    public /* synthetic */ void lambda$setupView$0$TypeLabelView(int i, View view) {
        view = this.typeLabelClickListener;
        if (view != null) {
            view.onLabelClick(i);
        }
    }

    public void setText(TextView textView, String str) {
        textView.setText(str);
    }
}
