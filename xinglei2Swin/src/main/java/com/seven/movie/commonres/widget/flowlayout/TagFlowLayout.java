package com.seven.movie.commonres.widget.flowlayout;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import com.seven.movie.commonres.R$styleable;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

public class TagFlowLayout extends FlowLayout implements OnDataChangedListener {
    private static final String KEY_CHOOSE_POS = "key_choose_pos";
    private static final String KEY_DEFAULT = "key_default";
    private static final String TAG = "TagFlowLayout";
    private OnSelectListener mOnSelectListener;
    private OnTagClickListener mOnTagClickListener;
    private onTagTipMessageListener mOnTagTipMessageListener;
    private int mSelectedMax;
    private Set<Integer> mSelectedView;
    private TagAdapter mTagAdapter;

    public interface OnSelectListener {
        void onSelected(Set<Integer> set);
    }

    public interface OnTagClickListener {
        boolean onTagClick(View view, int i, FlowLayout flowLayout);
    }

    public interface onTagTipMessageListener {
        void setMessage();
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSelectedMax = -1;
        this.mSelectedView = new HashSet();
        context = context.obtainStyledAttributes(attributeSet, R$styleable.TagFlowLayout);
        this.mSelectedMax = context.getInt(R$styleable.TagFlowLayout_max_select, -1);
        context.recycle();
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }

    protected void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            TagView tagView = (TagView) getChildAt(i3);
            if (tagView.getVisibility() != 8) {
                if (tagView.getTagView().getVisibility() == 8) {
                    tagView.setVisibility(8);
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public void setOnSelectListener(OnSelectListener onSelectListener) {
        this.mOnSelectListener = onSelectListener;
    }

    public void setOnTagClickListener(OnTagClickListener onTagClickListener) {
        this.mOnTagClickListener = onTagClickListener;
    }

    public void setAdapter(TagAdapter tagAdapter) {
        this.mTagAdapter = tagAdapter;
        this.mTagAdapter.setOnDataChangedListener(this);
        this.mSelectedView.clear();
        changeAdapter();
    }

    private void changeAdapter() {
        removeAllViews();
        TagAdapter tagAdapter = this.mTagAdapter;
        Collection preCheckedList = tagAdapter.getPreCheckedList();
        for (int i = 0; i < tagAdapter.getCount(); i++) {
            View view = tagAdapter.getView(this, i, tagAdapter.getItem(i));
            final View tagView = new TagView(getContext());
            view.setDuplicateParentStateEnabled(true);
            if (view.getLayoutParams() != null) {
                tagView.setLayoutParams(view.getLayoutParams());
            } else {
                LayoutParams marginLayoutParams = new MarginLayoutParams(-2, -2);
                marginLayoutParams.setMargins(dip2px(getContext(), 5.0f), dip2px(getContext(), 5.0f), dip2px(getContext(), 5.0f), dip2px(getContext(), 5.0f));
                tagView.setLayoutParams(marginLayoutParams);
            }
            view.setLayoutParams(new LayoutParams(-1, -1));
            tagView.addView(view);
            addView(tagView);
            if (preCheckedList.contains(Integer.valueOf(i))) {
                setChildChecked(i, tagView);
            }
            if (this.mTagAdapter.setSelected(i, tagAdapter.getItem(i))) {
                setChildChecked(i, tagView);
            }
            view.setClickable(false);
            tagView.setOnClickListener(new OnClickListener() {
                public void onClick(View view) {
                    TagFlowLayout.this.doSelect(tagView, i);
                    if (TagFlowLayout.this.mOnTagClickListener != null) {
                        TagFlowLayout.this.mOnTagClickListener.onTagClick(tagView, i, TagFlowLayout.this);
                    }
                }
            });
        }
        this.mSelectedView.addAll(preCheckedList);
    }

    public void setMaxSelectCount(int i) {
        if (this.mSelectedView.size() > i) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("you has already select more than ");
            stringBuilder.append(i);
            stringBuilder.append(" views , so it will be clear .");
            Log.w(TAG, stringBuilder.toString());
            this.mSelectedView.clear();
        }
        this.mSelectedMax = i;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.mSelectedView);
    }

    private void setChildChecked(int i, TagView tagView) {
        tagView.setChecked(true);
        this.mSelectedView.add(Integer.valueOf(i));
        this.mTagAdapter.onSelected(i, tagView.getTagView());
    }

    private void setChildUnChecked(int i, TagView tagView) {
        tagView.setChecked(false);
        this.mTagAdapter.unSelected(i, tagView.getTagView());
    }

    private void doSelect(TagView tagView, int i) {
        if (tagView.isChecked()) {
            setChildUnChecked(i, tagView);
            this.mSelectedView.remove(Integer.valueOf(i));
        } else if (this.mSelectedMax == 1 && this.mSelectedView.size() == 1) {
            Integer num = (Integer) this.mSelectedView.iterator().next();
            setChildUnChecked(num.intValue(), (TagView) getChildAt(num.intValue()));
            setChildChecked(i, tagView);
            this.mSelectedView.remove(num);
            this.mSelectedView.add(Integer.valueOf(i));
        } else if (this.mSelectedMax <= 0 || this.mSelectedView.size() < this.mSelectedMax) {
            setChildChecked(i, tagView);
            this.mSelectedView.add(Integer.valueOf(i));
        } else {
            tagView = this.mOnTagTipMessageListener;
            if (tagView != null) {
                tagView.setMessage();
            }
            return;
        }
        tagView = this.mOnSelectListener;
        if (tagView != null) {
            tagView.onSelected(new HashSet(this.mSelectedView));
        }
    }

    public TagAdapter getAdapter() {
        return this.mTagAdapter;
    }

    protected Parcelable onSaveInstanceState() {
        Parcelable bundle = new Bundle();
        bundle.putParcelable(KEY_DEFAULT, super.onSaveInstanceState());
        String str = "";
        if (this.mSelectedView.size() > 0) {
            for (Integer intValue : this.mSelectedView) {
                int intValue2 = intValue.intValue();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(intValue2);
                stringBuilder.append("|");
                str = stringBuilder.toString();
            }
            str = str.substring(0, str.length() - 1);
        }
        bundle.putString(KEY_CHOOSE_POS, str);
        return bundle;
    }

    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            Object string = bundle.getString(KEY_CHOOSE_POS);
            if (!TextUtils.isEmpty(string)) {
                for (String parseInt : string.split("\\|")) {
                    int parseInt2 = Integer.parseInt(parseInt);
                    this.mSelectedView.add(Integer.valueOf(parseInt2));
                    TagView tagView = (TagView) getChildAt(parseInt2);
                    if (tagView != null) {
                        setChildChecked(parseInt2, tagView);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable(KEY_DEFAULT));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public void onChanged() {
        this.mSelectedView.clear();
        changeAdapter();
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public void setOnTagTipMessageListener(onTagTipMessageListener ontagtipmessagelistener) {
        this.mOnTagTipMessageListener = ontagtipmessagelistener;
    }
}
