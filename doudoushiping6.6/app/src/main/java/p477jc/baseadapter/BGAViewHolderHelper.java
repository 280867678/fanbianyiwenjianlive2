package p477jc.baseadapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0239m;
import android.support.annotation.AbstractC0242p;
import android.support.annotation.AbstractC0248v;
import android.support.p019v4.util.SparseArrayCompat;
import android.support.p022v7.widget.RecyclerView;
import android.text.Html;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Checkable;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;

/* renamed from: jc.baseadapter.BGAViewHolderHelper */
/* loaded from: classes.dex */
public class BGAViewHolderHelper implements View.OnLongClickListener, View.OnTouchListener, CompoundButton.OnCheckedChangeListener {
    protected AdapterView mAdapterView;
    protected Context mContext;
    protected View mConvertView;
    protected Object mObj;
    protected BGAOnItemChildCheckedChangeListener mOnItemChildCheckedChangeListener;
    protected BGAOnItemChildClickListener mOnItemChildClickListener;
    protected BGAOnItemChildLongClickListener mOnItemChildLongClickListener;
    protected BGAOnRVItemChildTouchListener mOnRVItemChildTouchListener;
    protected int mPosition;
    protected RecyclerView mRecyclerView;
    protected BGARecyclerViewHolder mRecyclerViewHolder;
    protected final SparseArrayCompat<View> mViews = new SparseArrayCompat<>();

    public BGAViewHolderHelper(ViewGroup viewGroup, View view) {
        this.mAdapterView = (AdapterView) viewGroup;
        this.mConvertView = view;
        this.mContext = view.getContext();
    }

    public BGAViewHolderHelper(RecyclerView recyclerView, BGARecyclerViewHolder bGARecyclerViewHolder) {
        this.mRecyclerView = recyclerView;
        this.mRecyclerViewHolder = bGARecyclerViewHolder;
        this.mConvertView = this.mRecyclerViewHolder.itemView;
        this.mContext = this.mConvertView.getContext();
    }

    public BGARecyclerViewHolder getRecyclerViewHolder() {
        return this.mRecyclerViewHolder;
    }

    public void setPosition(int i) {
        this.mPosition = i;
    }

    public int getPosition() {
        BGARecyclerViewHolder bGARecyclerViewHolder = this.mRecyclerViewHolder;
        if (bGARecyclerViewHolder != null) {
            return bGARecyclerViewHolder.getAdapterPositionWrapper();
        }
        return this.mPosition;
    }

    public void setOnItemChildClickListener(BGAOnItemChildClickListener bGAOnItemChildClickListener) {
        this.mOnItemChildClickListener = bGAOnItemChildClickListener;
    }

    public void setItemChildClickListener(@AbstractC0248v int i) {
        View view = getView(i);
        if (view != null) {
            view.setOnClickListener(new BGAOnNoDoubleClickListener() { // from class: jc.baseadapter.BGAViewHolderHelper.1
                @Override // p477jc.baseadapter.BGAOnNoDoubleClickListener
                public void onNoDoubleClick(View view2) {
                    if (BGAViewHolderHelper.this.mOnItemChildClickListener == null) {
                        return;
                    }
                    if (BGAViewHolderHelper.this.mRecyclerView != null) {
                        BGAViewHolderHelper.this.mOnItemChildClickListener.onItemChildClick(BGAViewHolderHelper.this.mRecyclerView, view2, BGAViewHolderHelper.this.getPosition());
                    } else if (BGAViewHolderHelper.this.mAdapterView != null) {
                        BGAViewHolderHelper.this.mOnItemChildClickListener.onItemChildClick(BGAViewHolderHelper.this.mAdapterView, view2, BGAViewHolderHelper.this.getPosition());
                    }
                }
            });
        }
    }

    public void setOnItemChildLongClickListener(BGAOnItemChildLongClickListener bGAOnItemChildLongClickListener) {
        this.mOnItemChildLongClickListener = bGAOnItemChildLongClickListener;
    }

    public void setItemChildLongClickListener(@AbstractC0248v int i) {
        View view = getView(i);
        if (view != null) {
            view.setOnLongClickListener(this);
        }
    }

    public void setOnRVItemChildTouchListener(BGAOnRVItemChildTouchListener bGAOnRVItemChildTouchListener) {
        this.mOnRVItemChildTouchListener = bGAOnRVItemChildTouchListener;
    }

    public void setRVItemChildTouchListener(@AbstractC0248v int i) {
        View view = getView(i);
        if (view != null) {
            view.setOnTouchListener(this);
        }
    }

    public void setOnItemChildCheckedChangeListener(BGAOnItemChildCheckedChangeListener bGAOnItemChildCheckedChangeListener) {
        this.mOnItemChildCheckedChangeListener = bGAOnItemChildCheckedChangeListener;
    }

    public void setItemChildCheckedChangeListener(@AbstractC0248v int i) {
        View view = getView(i);
        if (view != null && (view instanceof CompoundButton)) {
            ((CompoundButton) view).setOnCheckedChangeListener(this);
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        BGAOnRVItemChildTouchListener bGAOnRVItemChildTouchListener = this.mOnRVItemChildTouchListener;
        if (bGAOnRVItemChildTouchListener == null || this.mRecyclerView == null) {
            return false;
        }
        return bGAOnRVItemChildTouchListener.onRvItemChildTouch(this.mRecyclerViewHolder, view, motionEvent);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        BGAOnItemChildLongClickListener bGAOnItemChildLongClickListener = this.mOnItemChildLongClickListener;
        if (bGAOnItemChildLongClickListener == null) {
            return false;
        }
        RecyclerView recyclerView = this.mRecyclerView;
        if (recyclerView != null) {
            return bGAOnItemChildLongClickListener.onItemChildLongClick(recyclerView, view, getPosition());
        }
        AdapterView adapterView = this.mAdapterView;
        if (adapterView != null) {
            return bGAOnItemChildLongClickListener.onItemChildLongClick(adapterView, view, getPosition());
        }
        return false;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        BGARecyclerViewAdapter bGARecyclerViewAdapter;
        if (this.mOnItemChildCheckedChangeListener != null) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter instanceof BGAHeaderAndFooterAdapter) {
                    bGARecyclerViewAdapter = (BGARecyclerViewAdapter) ((BGAHeaderAndFooterAdapter) adapter).getInnerAdapter();
                } else {
                    bGARecyclerViewAdapter = (BGARecyclerViewAdapter) adapter;
                }
                if (!bGARecyclerViewAdapter.isIgnoreCheckedChanged()) {
                    this.mOnItemChildCheckedChangeListener.onItemChildCheckedChanged(this.mRecyclerView, compoundButton, getPosition(), z);
                    return;
                }
                return;
            }
            AdapterView adapterView = this.mAdapterView;
            if (adapterView != null && !((BGAAdapterViewAdapter) adapterView.getAdapter()).isIgnoreCheckedChanged()) {
                this.mOnItemChildCheckedChangeListener.onItemChildCheckedChanged(this.mAdapterView, compoundButton, getPosition(), z);
            }
        }
    }

    public <T extends View> T getView(@AbstractC0248v int i) {
        T t = (T) this.mViews.get(i);
        if (t != null) {
            return t;
        }
        T t2 = (T) this.mConvertView.findViewById(i);
        this.mViews.put(i, t2);
        return t2;
    }

    public ImageView getImageView(@AbstractC0248v int i) {
        return (ImageView) getView(i);
    }

    public TextView getTextView(@AbstractC0248v int i) {
        return (TextView) getView(i);
    }

    public View getConvertView() {
        return this.mConvertView;
    }

    public void setObj(Object obj) {
        this.mObj = obj;
    }

    public Object getObj() {
        return this.mObj;
    }

    public BGAViewHolderHelper setText(@AbstractC0248v int i, CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        getTextView(i).setText(charSequence);
        return this;
    }

    public BGAViewHolderHelper setText(@AbstractC0248v int i, @AbstractC0220ap int i2) {
        getTextView(i).setText(i2);
        return this;
    }

    public BGAViewHolderHelper setTextSizeSp(@AbstractC0248v int i, float f) {
        getTextView(i).setTextSize(2, f);
        return this;
    }

    public BGAViewHolderHelper setIsBold(@AbstractC0248v int i, boolean z) {
        getTextView(i).getPaint().setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        return this;
    }

    public BGAViewHolderHelper setHtml(@AbstractC0248v int i, String str) {
        if (str == null) {
            str = "";
        }
        getTextView(i).setText(Html.fromHtml(str));
        return this;
    }

    public BGAViewHolderHelper setChecked(@AbstractC0248v int i, boolean z) {
        ((Checkable) getView(i)).setChecked(z);
        return this;
    }

    public BGAViewHolderHelper setTag(@AbstractC0248v int i, Object obj) {
        getView(i).setTag(obj);
        return this;
    }

    public BGAViewHolderHelper setTag(@AbstractC0248v int i, int i2, Object obj) {
        getView(i).setTag(i2, obj);
        return this;
    }

    public BGAViewHolderHelper setVisibility(@AbstractC0248v int i, int i2) {
        getView(i).setVisibility(i2);
        return this;
    }

    public BGAViewHolderHelper setImageBitmap(@AbstractC0248v int i, Bitmap bitmap) {
        ((ImageView) getView(i)).setImageBitmap(bitmap);
        return this;
    }

    public BGAViewHolderHelper setImageDrawable(@AbstractC0248v int i, Drawable drawable) {
        ((ImageView) getView(i)).setImageDrawable(drawable);
        return this;
    }

    public BGAViewHolderHelper setTextColorRes(@AbstractC0248v int i, @AbstractC0239m int i2) {
        getTextView(i).setTextColor(this.mContext.getResources().getColor(i2));
        return this;
    }

    public BGAViewHolderHelper setTextColor(@AbstractC0248v int i, int i2) {
        getTextView(i).setTextColor(i2);
        return this;
    }

    public BGAViewHolderHelper setBackgroundRes(@AbstractC0248v int i, int i2) {
        getView(i).setBackgroundResource(i2);
        return this;
    }

    public BGAViewHolderHelper setBackgroundColor(@AbstractC0248v int i, int i2) {
        getView(i).setBackgroundColor(i2);
        return this;
    }

    public BGAViewHolderHelper setBackgroundColorRes(@AbstractC0248v int i, @AbstractC0239m int i2) {
        getView(i).setBackgroundColor(this.mContext.getResources().getColor(i2));
        return this;
    }

    public BGAViewHolderHelper setImageResource(@AbstractC0248v int i, @AbstractC0242p int i2) {
        ((ImageView) getView(i)).setImageResource(i2);
        return this;
    }

    public BGAViewHolderHelper setBold(@AbstractC0248v int i, boolean z) {
        getTextView(i).getPaint().setTypeface(z ? Typeface.DEFAULT_BOLD : Typeface.DEFAULT);
        return this;
    }
}
