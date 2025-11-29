package com.slzhibo.library.ui.view.widget.indexablerv;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.FrameLayout.LayoutParams;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.indexablerv.database.DataObserver;
import com.slzhibo.library.ui.view.widget.indexablerv.database.HeaderFooterDataObserver;
import com.slzhibo.library.ui.view.widget.indexablerv.database.IndexBarDataObserver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.TreeMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class IndexableLayout extends FrameLayout {
    static final String INDEX_SIGN = "#";
    public static final int MODE_ALL_LETTERS = 1;
    public static final int MODE_FAST = 0;
    public static final int MODE_NONE = 2;
    private static int PADDING_RIGHT_OVERLAY;
    private Drawable mBarBg;
    private int mBarFocusTextColor;
    private int mBarTextColor;
    private float mBarTextSize;
    private float mBarTextSpace;
    private float mBarWidth;
    private TextView mCenterOverlay;
    private Comparator mComparator;
    private int mCompareMode;
    private Context mContext;
    private DataObserver mDataSetObserver;
    private ExecutorService mExecutorService;
    private Future mFuture;
    private Handler mHandler;
    private HeaderFooterDataObserver<EntityWrapper> mHeaderFooterDataSetObserver;
    private IndexBar mIndexBar;
    private IndexBarDataObserver mIndexBarDataSetObserver;
    private IndexableAdapter mIndexableAdapter;
    private View mLastInvisibleRecyclerViewItemView;
    private LayoutManager mLayoutManager;
    private TextView mMDOverlay;
    private RealAdapter mRealAdapter;
    private RecyclerView mRecy;
    private boolean mShowAllLetter;
    private String mStickyTitle;
    private ViewHolder mStickyViewHolder;
    private boolean mSticyEnable;

    public IndexableLayout(Context context) {
        this(context, null);
    }

    public IndexableLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public IndexableLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mShowAllLetter = true;
        this.mSticyEnable = true;
        this.mCompareMode = 0;
        this.mHeaderFooterDataSetObserver = new HeaderFooterDataObserver<EntityWrapper>() {
            public void onChanged() {
                if (IndexableLayout.this.mRealAdapter != null) {
                    IndexableLayout.this.mRealAdapter.notifyDataSetChanged();
                }
            }

            public void onAdd(boolean z, EntityWrapper entityWrapper, EntityWrapper entityWrapper2) {
                if (IndexableLayout.this.mRealAdapter != null) {
                    IndexableLayout.this.mRealAdapter.addHeaderFooterData(z, entityWrapper, entityWrapper2);
                }
            }

            public void onRemove(boolean z, EntityWrapper entityWrapper) {
                if (IndexableLayout.this.mRealAdapter != null) {
                    IndexableLayout.this.mRealAdapter.removeHeaderFooterData(z, entityWrapper);
                }
            }
        };
        this.mIndexBarDataSetObserver = new IndexBarDataObserver() {
            public void onChanged() {
                IndexableLayout.this.mIndexBar.setDatas(IndexableLayout.this.mShowAllLetter, IndexableLayout.this.mRealAdapter.getItems());
            }
        };
        init(context, attributeSet);
    }

    public <T extends IndexableEntity> void setAdapter(final IndexableAdapter<T> indexableAdapter) {
        if (this.mLayoutManager != null) {
            this.mIndexableAdapter = indexableAdapter;
            DataObserver dataObserver = this.mDataSetObserver;
            if (dataObserver != null) {
                indexableAdapter.unregisterDataSetObserver(dataObserver);
            }
            this.mDataSetObserver = new DataObserver() {
                public void onInited() {
                    onSetListener(0);
                    IndexableLayout.this.onDataChanged();
                }

                public void onChanged() {
                    if (IndexableLayout.this.mRealAdapter != null) {
                        IndexableLayout.this.mRealAdapter.notifyDataSetChanged();
                    }
                }

                public void onSetListener(int i) {
                    if ((i == 1 || i == 0) && indexableAdapter.getOnItemTitleClickListener() != null) {
                        IndexableLayout.this.mRealAdapter.setOnItemTitleClickListener(indexableAdapter.getOnItemTitleClickListener());
                    }
                    if ((i == 3 || i == 0) && indexableAdapter.getOnItemTitleLongClickListener() != null) {
                        IndexableLayout.this.mRealAdapter.setOnItemTitleLongClickListener(indexableAdapter.getOnItemTitleLongClickListener());
                    }
                    if ((i == 2 || i == 0) && indexableAdapter.getOnItemContentClickListener() != null) {
                        IndexableLayout.this.mRealAdapter.setOnItemContentClickListener(indexableAdapter.getOnItemContentClickListener());
                    }
                    if ((i == 4 || i == 0) && indexableAdapter.getOnItemContentLongClickListener() != 0) {
                        IndexableLayout.this.mRealAdapter.setOnItemContentLongClickListener(indexableAdapter.getOnItemContentLongClickListener());
                    }
                }
            };
            indexableAdapter.registerDataSetObserver(this.mDataSetObserver);
            this.mRealAdapter.setIndexableAdapter(indexableAdapter);
            if (this.mSticyEnable) {
                initStickyView(indexableAdapter);
                return;
            }
            return;
        }
        throw new NullPointerException("You must set the LayoutManager first");
    }

    public <T> void addHeaderAdapter(IndexableHeaderAdapter<T> indexableHeaderAdapter) {
        indexableHeaderAdapter.registerDataSetObserver(this.mHeaderFooterDataSetObserver);
        indexableHeaderAdapter.registerIndexBarDataSetObserver(this.mIndexBarDataSetObserver);
        this.mRealAdapter.addIndexableHeaderAdapter(indexableHeaderAdapter);
    }

    public <T> void removeHeaderAdapter(com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter<T> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.mHeaderFooterDataSetObserver;	 Catch:{ Exception -> 0x000f }
        r2.unregisterDataSetObserver(r0);	 Catch:{ Exception -> 0x000f }
        r0 = r1.mIndexBarDataSetObserver;	 Catch:{ Exception -> 0x000f }
        r2.unregisterIndexBarDataSetObserver(r0);	 Catch:{ Exception -> 0x000f }
        r0 = r1.mRealAdapter;	 Catch:{ Exception -> 0x000f }
        r0.removeIndexableHeaderAdapter(r2);	 Catch:{ Exception -> 0x000f }
    L_0x000f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.removeHeaderAdapter(com.slzhibo.library.ui.view.widget.indexablerv.IndexableHeaderAdapter):void");
    }

    public <T> void addFooterAdapter(IndexableFooterAdapter<T> indexableFooterAdapter) {
        indexableFooterAdapter.registerDataSetObserver(this.mHeaderFooterDataSetObserver);
        indexableFooterAdapter.registerIndexBarDataSetObserver(this.mIndexBarDataSetObserver);
        this.mRealAdapter.addIndexableFooterAdapter(indexableFooterAdapter);
    }

    public <T> void removeFooterAdapter(com.slzhibo.library.ui.view.widget.indexablerv.IndexableFooterAdapter<T> r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.mHeaderFooterDataSetObserver;	 Catch:{ Exception -> 0x000f }
        r2.unregisterDataSetObserver(r0);	 Catch:{ Exception -> 0x000f }
        r0 = r1.mIndexBarDataSetObserver;	 Catch:{ Exception -> 0x000f }
        r2.unregisterIndexBarDataSetObserver(r0);	 Catch:{ Exception -> 0x000f }
        r0 = r1.mRealAdapter;	 Catch:{ Exception -> 0x000f }
        r0.removeIndexableFooterAdapter(r2);	 Catch:{ Exception -> 0x000f }
    L_0x000f:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.removeFooterAdapter(com.slzhibo.library.ui.view.widget.indexablerv.IndexableFooterAdapter):void");
    }

    @Deprecated
    public void setFastCompare(boolean z) {
        setCompareMode(z ^ 1);
    }

    public void setCompareMode(int i) {
        this.mCompareMode = i;
    }

    public <T extends IndexableEntity> void setComparator(Comparator<EntityWrapper<T>> comparator) {
        this.mComparator = comparator;
    }

    public void setStickyEnable(boolean z) {
        this.mSticyEnable = z;
    }

    public void showAllLetter(boolean z) {
        this.mShowAllLetter = z;
    }

    public void setOverlayStyle_MaterialDesign(int i) {
        View view = this.mMDOverlay;
        if (view == null) {
            initMDOverlay(i);
        } else {
            ViewCompat.setBackgroundTintList(view, ColorStateList.valueOf(i));
        }
        this.mCenterOverlay = 0;
    }

    public void setOverlayStyle_Center() {
        if (this.mCenterOverlay == null) {
            initCenterOverlay();
        }
        this.mMDOverlay = null;
    }

    public TextView getOverlayView() {
        TextView textView = this.mMDOverlay;
        return textView != null ? textView : this.mCenterOverlay;
    }

    public RecyclerView getRecyclerView() {
        return this.mRecy;
    }

    public void setIndexBarVisibility(boolean z) {
        this.mIndexBar.setVisibility(z ? false : true);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        this.mExecutorService = Executors.newSingleThreadExecutor();
        PADDING_RIGHT_OVERLAY = (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            attributeSet = context.obtainStyledAttributes(attributeSet, R.styleable.fq_IndexableRecyclerView);
            this.mBarTextColor = attributeSet.getColor(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textColor, ContextCompat.getColor(context, R.color.fq_default_indexBar_textColor));
            this.mBarTextSize = attributeSet.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textSize, getResources().getDimension(R.dimen.default_indexBar_textSize));
            this.mBarFocusTextColor = attributeSet.getColor(R.styleable.fq_IndexableRecyclerView_fq_indexBar_selectedTextColor, ContextCompat.getColor(context, R.color.fq_default_indexBar_selectedTextColor));
            this.mBarTextSpace = attributeSet.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textSpace, getResources().getDimension(R.dimen.default_indexBar_textSpace));
            this.mBarBg = attributeSet.getDrawable(R.styleable.fq_IndexableRecyclerView_fq_indexBar_background);
            this.mBarWidth = attributeSet.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_layout_width, getResources().getDimension(R.dimen.default_indexBar_layout_width));
            attributeSet.recycle();
        }
        attributeSet = this.mContext;
        if (attributeSet instanceof Activity) {
            ((Activity) attributeSet).getWindow().setSoftInputMode(32);
        }
        this.mRecy = new RecyclerView(context);
        this.mRecy.setVerticalScrollBarEnabled(false);
        this.mRecy.setOverScrollMode(2);
        addView(this.mRecy, new LayoutParams(-1, -1));
        this.mIndexBar = new IndexBar(context);
        this.mIndexBar.init(this.mBarBg, this.mBarTextColor, this.mBarFocusTextColor, this.mBarTextSize, this.mBarTextSpace);
        context = new LayoutParams((int) this.mBarWidth, -2);
        context.gravity = 8388629;
        addView(this.mIndexBar, context);
        this.mRealAdapter = new RealAdapter();
        this.mRecy.setHasFixedSize(true);
        this.mRecy.setAdapter(this.mRealAdapter);
        initListener();
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        if (layoutManager != null) {
            this.mLayoutManager = layoutManager;
            if (layoutManager instanceof GridLayoutManager) {
                final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.setSpanSizeLookup(new SpanSizeLookup() {
                    public int getSpanSize(int i) {
                        if (IndexableLayout.this.mRealAdapter.getItemViewType(i) == 2147483646) {
                            return gridLayoutManager.getSpanCount();
                        }
                        return IndexableLayout.this.mRealAdapter.getItemViewType(i) == Integer.MAX_VALUE ? 1 : 0;
                    }
                });
            }
            this.mRecy.setLayoutManager(this.mLayoutManager);
            return;
        }
        throw new NullPointerException("LayoutManager == null");
    }

    private void initListener() {
        this.mRecy.addOnScrollListener(new OnScrollListener() {
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                IndexableLayout.this.processScrollListener();
            }
        });
        this.mIndexBar.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                view = IndexableLayout.this.mIndexBar.getPositionForPointY(motionEvent.getY());
                if (view < null || !(IndexableLayout.this.mLayoutManager instanceof LinearLayoutManager)) {
                    return true;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) IndexableLayout.this.mLayoutManager;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
                            if (action != 3) {
                                return true;
                            }
                        }
                    }
                    if (IndexableLayout.this.mCenterOverlay != null) {
                        IndexableLayout.this.mCenterOverlay.setVisibility(8);
                    }
                    if (IndexableLayout.this.mMDOverlay != null) {
                        IndexableLayout.this.mMDOverlay.setVisibility(8);
                    }
                    return true;
                }
                IndexableLayout.this.showOverlayView(motionEvent.getY(), view);
                if (view != IndexableLayout.this.mIndexBar.getSelectionPosition()) {
                    IndexableLayout.this.mIndexBar.setSelectionPosition(view);
                    if (view == null) {
                        linearLayoutManager.scrollToPositionWithOffset(0, 0);
                    } else {
                        linearLayoutManager.scrollToPositionWithOffset(IndexableLayout.this.mIndexBar.getFirstRecyclerViewPositionBySelection(), 0);
                    }
                }
                return true;
            }
        });
    }

    private void processScrollListener() {
        LayoutManager layoutManager = this.mLayoutManager;
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            if (findFirstVisibleItemPosition != -1) {
                this.mIndexBar.setSelection(findFirstVisibleItemPosition);
                if (this.mSticyEnable) {
                    ArrayList items = this.mRealAdapter.getItems();
                    if (this.mStickyViewHolder != null && items.size() > findFirstVisibleItemPosition) {
                        EntityWrapper entityWrapper = (EntityWrapper) items.get(findFirstVisibleItemPosition);
                        String indexTitle = entityWrapper.getIndexTitle();
                        if (2147483646 == entityWrapper.getItemType()) {
                            View view = this.mLastInvisibleRecyclerViewItemView;
                            if (view != null && view.getVisibility() == 4) {
                                this.mLastInvisibleRecyclerViewItemView.setVisibility(0);
                                this.mLastInvisibleRecyclerViewItemView = null;
                            }
                            this.mLastInvisibleRecyclerViewItemView = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                            view = this.mLastInvisibleRecyclerViewItemView;
                            if (view != null) {
                                view.setVisibility(4);
                            }
                        }
                        if (indexTitle == null && this.mStickyViewHolder.itemView.getVisibility() == 0) {
                            this.mStickyTitle = null;
                            this.mStickyViewHolder.itemView.setVisibility(4);
                        } else {
                            stickyNewViewHolder(indexTitle);
                        }
                        LayoutManager layoutManager2 = this.mLayoutManager;
                        if (layoutManager2 instanceof GridLayoutManager) {
                            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager2;
                            if (gridLayoutManager.getSpanCount() + findFirstVisibleItemPosition < items.size()) {
                                for (int i = findFirstVisibleItemPosition + 1; i <= gridLayoutManager.getSpanCount() + findFirstVisibleItemPosition; i++) {
                                    processScroll(linearLayoutManager, items, i, indexTitle);
                                }
                            }
                        } else {
                            findFirstVisibleItemPosition++;
                            if (findFirstVisibleItemPosition < items.size()) {
                                processScroll(linearLayoutManager, items, findFirstVisibleItemPosition, indexTitle);
                            }
                        }
                    }
                }
            }
        }
    }

    private void processScroll(LinearLayoutManager linearLayoutManager, ArrayList<EntityWrapper> arrayList, int i, String str) {
        EntityWrapper entityWrapper = (EntityWrapper) arrayList.get(i);
        linearLayoutManager = linearLayoutManager.findViewByPosition(i);
        if (linearLayoutManager != null) {
            if (entityWrapper.getItemType() == 2147483646) {
                if (linearLayoutManager.getTop() <= this.mStickyViewHolder.itemView.getHeight() && str != null) {
                    this.mStickyViewHolder.itemView.setTranslationY((float) (linearLayoutManager.getTop() - this.mStickyViewHolder.itemView.getHeight()));
                }
                if (4 == linearLayoutManager.getVisibility()) {
                    linearLayoutManager.setVisibility(null);
                }
                return;
            }
            if (this.mStickyViewHolder.itemView.getTranslationY() != null) {
                this.mStickyViewHolder.itemView.setTranslationY(0.0f);
            }
        }
    }

    private void stickyNewViewHolder(String str) {
        if (str != null && !str.equals(this.mStickyTitle)) {
            if (this.mStickyViewHolder.itemView.getVisibility() != 0) {
                this.mStickyViewHolder.itemView.setVisibility(0);
            }
            this.mStickyTitle = str;
            this.mIndexableAdapter.onBindTitleViewHolder(this.mStickyViewHolder, str);
        }
    }

    private <T extends IndexableEntity> void initStickyView(final IndexableAdapter<T> indexableAdapter) {
        this.mStickyViewHolder = indexableAdapter.onCreateTitleViewHolder(this.mRecy);
        this.mStickyViewHolder.itemView.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (indexableAdapter.getOnItemTitleClickListener() != null) {
                    int firstRecyclerViewPositionBySelection = IndexableLayout.this.mIndexBar.getFirstRecyclerViewPositionBySelection();
                    ArrayList items = IndexableLayout.this.mRealAdapter.getItems();
                    if (items.size() > firstRecyclerViewPositionBySelection && firstRecyclerViewPositionBySelection >= 0) {
                        indexableAdapter.getOnItemTitleClickListener().onItemClick(view, firstRecyclerViewPositionBySelection, ((EntityWrapper) items.get(firstRecyclerViewPositionBySelection)).getIndexTitle());
                    }
                }
            }
        });
        this.mStickyViewHolder.itemView.setOnLongClickListener(new OnLongClickListener() {
            public boolean onLongClick(View view) {
                if (indexableAdapter.getOnItemTitleLongClickListener() != null) {
                    int firstRecyclerViewPositionBySelection = IndexableLayout.this.mIndexBar.getFirstRecyclerViewPositionBySelection();
                    ArrayList items = IndexableLayout.this.mRealAdapter.getItems();
                    if (items.size() > firstRecyclerViewPositionBySelection && firstRecyclerViewPositionBySelection >= 0) {
                        return indexableAdapter.getOnItemTitleLongClickListener().onItemLongClick(view, firstRecyclerViewPositionBySelection, ((EntityWrapper) items.get(firstRecyclerViewPositionBySelection)).getIndexTitle());
                    }
                }
                return null;
            }
        });
        for (indexableAdapter = null; indexableAdapter < getChildCount(); indexableAdapter++) {
            if (getChildAt(indexableAdapter) == this.mRecy) {
                this.mStickyViewHolder.itemView.setVisibility(4);
                addView(this.mStickyViewHolder.itemView, indexableAdapter + 1);
                return;
            }
        }
    }

    private void showOverlayView(float f, int i) {
        if (this.mIndexBar.getIndexList().size() > i) {
            String str;
            TextView textView = this.mMDOverlay;
            if (textView != null) {
                if (textView.getVisibility() != 0) {
                    this.mMDOverlay.setVisibility(0);
                }
                if (f >= ((float) (PADDING_RIGHT_OVERLAY - this.mIndexBar.getTop())) || f < 0.0f) {
                    if (f < 0.0f) {
                        int top = this.mIndexBar.getTop();
                        int i2 = PADDING_RIGHT_OVERLAY;
                        if (top > i2) {
                            f = 0.0f;
                        } else {
                            f = (float) (i2 - this.mIndexBar.getTop());
                        }
                    } else if (f > ((float) this.mIndexBar.getHeight())) {
                        f = this.mIndexBar.getHeight();
                    }
                    this.mMDOverlay.setY((((float) this.mIndexBar.getTop()) + f) - ((float) PADDING_RIGHT_OVERLAY));
                    str = (String) this.mIndexBar.getIndexList().get(i);
                    if (!this.mMDOverlay.getText().equals(str)) {
                        if (str.length() > 1) {
                            this.mMDOverlay.setTextSize(30.0f);
                        }
                        this.mMDOverlay.setText(str);
                    }
                } else {
                    f = PADDING_RIGHT_OVERLAY - this.mIndexBar.getTop();
                }
                f = (float) f;
                this.mMDOverlay.setY((((float) this.mIndexBar.getTop()) + f) - ((float) PADDING_RIGHT_OVERLAY));
                str = (String) this.mIndexBar.getIndexList().get(i);
                if (this.mMDOverlay.getText().equals(str)) {
                    if (str.length() > 1) {
                        this.mMDOverlay.setTextSize(30.0f);
                    }
                    this.mMDOverlay.setText(str);
                }
            }
            f = this.mCenterOverlay;
            if (f != null) {
                if (f.getVisibility() != null) {
                    this.mCenterOverlay.setVisibility(0);
                }
                str = (String) this.mIndexBar.getIndexList().get(i);
                if (this.mCenterOverlay.getText().equals(str) == 0) {
                    if (str.length() > 1) {
                        this.mCenterOverlay.setTextSize(32.0f);
                    }
                    this.mCenterOverlay.setText(str);
                }
            }
        }
    }

    private void initCenterOverlay() {
        this.mCenterOverlay = new TextView(this.mContext);
        this.mCenterOverlay.setBackgroundResource(R.drawable.indexable_bg_center_overlay);
        this.mCenterOverlay.setTextColor(-1);
        this.mCenterOverlay.setTextSize(40.0f);
        this.mCenterOverlay.setGravity(17);
        int applyDimension = (int) TypedValue.applyDimension(1, 70.0f, getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams = new LayoutParams(applyDimension, applyDimension);
        layoutParams.gravity = 17;
        this.mCenterOverlay.setLayoutParams(layoutParams);
        this.mCenterOverlay.setVisibility(4);
        addView(this.mCenterOverlay);
    }

    @SuppressLint({"RestrictedApi"})
    private void initMDOverlay(int i) {
        this.mMDOverlay = new AppCompatTextView(this.mContext);
        this.mMDOverlay.setBackgroundResource(R.drawable.indexable_bg_md_overlay);
        ((AppCompatTextView) this.mMDOverlay).setSupportBackgroundTintList(ColorStateList.valueOf(i));
        this.mMDOverlay.setSingleLine();
        this.mMDOverlay.setTextColor(-1);
        this.mMDOverlay.setTextSize(38.0f);
        this.mMDOverlay.setGravity(17);
        i = (int) TypedValue.applyDimension(1, 72.0f, getResources().getDisplayMetrics());
        ViewGroup.LayoutParams layoutParams = new LayoutParams(i, i);
        layoutParams.rightMargin = (int) TypedValue.applyDimension(1, 33.0f, getResources().getDisplayMetrics());
        layoutParams.gravity = GravityCompat.END;
        this.mMDOverlay.setLayoutParams(layoutParams);
        this.mMDOverlay.setVisibility(4);
        addView(this.mMDOverlay);
    }

    void onDataChanged() {
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
        }
        this.mFuture = this.mExecutorService.submit(new Runnable() {
            public void run() {
                IndexableLayout indexableLayout = IndexableLayout.this;
                final ArrayList access$900 = indexableLayout.transform(indexableLayout.mIndexableAdapter.getItems());
                if (access$900 != null) {
                    IndexableLayout.this.getSafeHandler().post(new Runnable() {
                        public void run() {
                            IndexableLayout.this.mRealAdapter.setDatas(access$900);
                            IndexableLayout.this.mIndexBar.setDatas(IndexableLayout.this.mShowAllLetter, IndexableLayout.this.mRealAdapter.getItems());
                            if (IndexableLayout.this.mIndexableAdapter.getIndexCallback() != null) {
                                IndexableLayout.this.mIndexableAdapter.getIndexCallback().onFinished(access$900);
                            }
                            IndexableLayout.this.processScrollListener();
                        }
                    });
                }
            }
        });
    }

    private <T extends IndexableEntity> ArrayList<EntityWrapper<T>> transform(List<T> list) {
        try {
            TreeMap treeMap = new TreeMap(new Comparator<String>() {
                public int compare(String str, String str2) {
                    String str3 = IndexableLayout.INDEX_SIGN;
                    if (str.equals(str3)) {
                        return str2.equals(str3) ^ 1;
                    }
                    if (str2.equals(str3)) {
                        return -1;
                    }
                    return str.compareTo(str2);
                }
            });
            for (int i = 0; i < list.size(); i++) {
                String polyphoneRealHanzi;
                List list2;
                EntityWrapper entityWrapper = new EntityWrapper();
                IndexableEntity indexableEntity = (IndexableEntity) list.get(i);
                String fieldIndexBy = indexableEntity.getFieldIndexBy();
                String pingYin = PinyinUtil.getPingYin(fieldIndexBy);
                entityWrapper.setPinyin(pingYin);
                if (PinyinUtil.matchingLetter(pingYin)) {
                    entityWrapper.setIndex(pingYin.substring(0, 1).toUpperCase());
                    entityWrapper.setIndexByField(indexableEntity.getFieldIndexBy());
                } else if (PinyinUtil.matchingPolyphone(pingYin)) {
                    entityWrapper.setIndex(PinyinUtil.gePolyphoneInitial(pingYin).toUpperCase());
                    entityWrapper.setPinyin(PinyinUtil.getPolyphoneRealPinyin(pingYin));
                    polyphoneRealHanzi = PinyinUtil.getPolyphoneRealHanzi(fieldIndexBy);
                    entityWrapper.setIndexByField(polyphoneRealHanzi);
                    indexableEntity.setFieldIndexBy(polyphoneRealHanzi);
                } else {
                    entityWrapper.setIndex(INDEX_SIGN);
                    entityWrapper.setIndexByField(indexableEntity.getFieldIndexBy());
                }
                entityWrapper.setIndexTitle(entityWrapper.getIndex());
                entityWrapper.setData(indexableEntity);
                entityWrapper.setOriginalPosition(i);
                indexableEntity.setFieldPinyinIndexBy(entityWrapper.getPinyin());
                polyphoneRealHanzi = entityWrapper.getIndex();
                if (treeMap.containsKey(polyphoneRealHanzi)) {
                    list2 = (List) treeMap.get(polyphoneRealHanzi);
                } else {
                    list2 = new ArrayList();
                    list2.add(new EntityWrapper(entityWrapper.getIndex(), 2147483646));
                    treeMap.put(polyphoneRealHanzi, list2);
                }
                list2.add(entityWrapper);
            }
            list = new ArrayList();
            for (List list3 : treeMap.values()) {
                if (this.mComparator != null) {
                    Collections.sort(list3, this.mComparator);
                } else if (this.mCompareMode == 0) {
                    Collections.sort(list3, new InitialComparator());
                } else if (this.mCompareMode == 1) {
                    Collections.sort(list3, new PinyinComparator());
                }
                list.addAll(list3);
            }
            return list;
        } catch (List<T> list4) {
            list4.printStackTrace();
            return null;
        }
    }

    private Handler getSafeHandler() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        return this.mHandler;
    }
}
