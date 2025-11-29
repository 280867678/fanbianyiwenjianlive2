package com.slzhibo.library.ui.view.widget.indexablerv;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.support.v4.content.ContextCompat;
import android.support.v4.view.GravityCompat;
import android.support.v4.view.ViewCompat;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.slzhibo.library.R;
import com.slzhibo.library.ui.view.widget.indexablerv.database.DataObserver;
import com.slzhibo.library.ui.view.widget.indexablerv.database.HeaderFooterDataObserver;
import com.slzhibo.library.ui.view.widget.indexablerv.database.IndexBarDataObserver;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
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
    private RecyclerView.LayoutManager mLayoutManager;
    private TextView mMDOverlay;
    private RealAdapter mRealAdapter;
    private RecyclerView mRecy;
    private boolean mShowAllLetter;
    private String mStickyTitle;
    private RecyclerView.ViewHolder mStickyViewHolder;
    private boolean mSticyEnable;

    @Retention(RetentionPolicy.SOURCE)
    @interface CompareMode {
    }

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
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass1 */

            @Override // com.slzhibo.library.ui.view.widget.indexablerv.database.HeaderFooterDataObserver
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
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass2 */

            @Override // com.slzhibo.library.ui.view.widget.indexablerv.database.IndexBarDataObserver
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
                /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass3 */

                @Override // com.slzhibo.library.ui.view.widget.indexablerv.database.DataObserver
                public void onInited() {
                    onSetListener(0);
                    IndexableLayout.this.onDataChanged();
                }

                @Override // com.slzhibo.library.ui.view.widget.indexablerv.database.DataObserver
                public void onChanged() {
                    if (IndexableLayout.this.mRealAdapter != null) {
                        IndexableLayout.this.mRealAdapter.notifyDataSetChanged();
                    }
                }

                @Override // com.slzhibo.library.ui.view.widget.indexablerv.database.DataObserver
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
                    if ((i == 4 || i == 0) && indexableAdapter.getOnItemContentLongClickListener() != null) {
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

    public <T> void removeHeaderAdapter(IndexableHeaderAdapter<T> indexableHeaderAdapter) {
        try {
            indexableHeaderAdapter.unregisterDataSetObserver(this.mHeaderFooterDataSetObserver);
            indexableHeaderAdapter.unregisterIndexBarDataSetObserver(this.mIndexBarDataSetObserver);
            this.mRealAdapter.removeIndexableHeaderAdapter(indexableHeaderAdapter);
        } catch (Exception unused) {
        }
    }

    public <T> void addFooterAdapter(IndexableFooterAdapter<T> indexableFooterAdapter) {
        indexableFooterAdapter.registerDataSetObserver(this.mHeaderFooterDataSetObserver);
        indexableFooterAdapter.registerIndexBarDataSetObserver(this.mIndexBarDataSetObserver);
        this.mRealAdapter.addIndexableFooterAdapter(indexableFooterAdapter);
    }

    public <T> void removeFooterAdapter(IndexableFooterAdapter<T> indexableFooterAdapter) {
        try {
            indexableFooterAdapter.unregisterDataSetObserver(this.mHeaderFooterDataSetObserver);
            indexableFooterAdapter.unregisterIndexBarDataSetObserver(this.mIndexBarDataSetObserver);
            this.mRealAdapter.removeIndexableFooterAdapter(indexableFooterAdapter);
        } catch (Exception unused) {
        }
    }

    @Deprecated
    public void setFastCompare(boolean z) {
        setCompareMode(!z ? 1 : 0);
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
        TextView textView = this.mMDOverlay;
        if (textView == null) {
            initMDOverlay(i);
        } else {
            ViewCompat.setBackgroundTintList(textView, ColorStateList.valueOf(i));
        }
        this.mCenterOverlay = null;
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
        this.mIndexBar.setVisibility(z ? 0 : 8);
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mContext = context;
        this.mExecutorService = Executors.newSingleThreadExecutor();
        PADDING_RIGHT_OVERLAY = (int) TypedValue.applyDimension(1, 80.0f, getResources().getDisplayMetrics());
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.fq_IndexableRecyclerView);
            this.mBarTextColor = obtainStyledAttributes.getColor(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textColor, ContextCompat.getColor(context, R.color.fq_default_indexBar_textColor));
            this.mBarTextSize = obtainStyledAttributes.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textSize, getResources().getDimension(R.dimen.default_indexBar_textSize));
            this.mBarFocusTextColor = obtainStyledAttributes.getColor(R.styleable.fq_IndexableRecyclerView_fq_indexBar_selectedTextColor, ContextCompat.getColor(context, R.color.fq_default_indexBar_selectedTextColor));
            this.mBarTextSpace = obtainStyledAttributes.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_textSpace, getResources().getDimension(R.dimen.default_indexBar_textSpace));
            this.mBarBg = obtainStyledAttributes.getDrawable(R.styleable.fq_IndexableRecyclerView_fq_indexBar_background);
            this.mBarWidth = obtainStyledAttributes.getDimension(R.styleable.fq_IndexableRecyclerView_fq_indexBar_layout_width, getResources().getDimension(R.dimen.default_indexBar_layout_width));
            obtainStyledAttributes.recycle();
        }
        Context context2 = this.mContext;
        if (context2 instanceof Activity) {
            ((Activity) context2).getWindow().setSoftInputMode(32);
        }
        this.mRecy = new RecyclerView(context);
        this.mRecy.setVerticalScrollBarEnabled(false);
        this.mRecy.setOverScrollMode(2);
        addView(this.mRecy, new FrameLayout.LayoutParams(-1, -1));
        this.mIndexBar = new IndexBar(context);
        this.mIndexBar.init(this.mBarBg, this.mBarTextColor, this.mBarFocusTextColor, this.mBarTextSize, this.mBarTextSpace);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.mBarWidth, -2);
        layoutParams.gravity = 8388629;
        addView(this.mIndexBar, layoutParams);
        this.mRealAdapter = new RealAdapter();
        this.mRecy.setHasFixedSize(true);
        this.mRecy.setAdapter(this.mRealAdapter);
        initListener();
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager != null) {
            this.mLayoutManager = layoutManager;
            if (layoutManager instanceof GridLayoutManager) {
                final GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() {
                    /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass4 */

                    @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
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
        this.mRecy.addOnScrollListener(new RecyclerView.OnScrollListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass5 */

            @Override // android.support.v7.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                super.onScrolled(recyclerView, i, i2);
                IndexableLayout.this.processScrollListener();
            }
        });
        this.mIndexBar.setOnTouchListener(new View.OnTouchListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass6 */

            /* JADX WARNING: Code restructure failed: missing block: B:12:0x0031, code lost:
                if (r2 != 3) goto L_0x008b;
             */
            public boolean onTouch(View view, MotionEvent motionEvent) {
                int positionForPointY = IndexableLayout.this.mIndexBar.getPositionForPointY(motionEvent.getY());
                if (positionForPointY < 0 || !(IndexableLayout.this.mLayoutManager instanceof LinearLayoutManager)) {
                    return true;
                }
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) IndexableLayout.this.mLayoutManager;
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action != 1) {
                        if (action != 2) {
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
                IndexableLayout.this.showOverlayView(motionEvent.getY(), positionForPointY);
                if (positionForPointY != IndexableLayout.this.mIndexBar.getSelectionPosition()) {
                    IndexableLayout.this.mIndexBar.setSelectionPosition(positionForPointY);
                    if (positionForPointY == 0) {
                        linearLayoutManager.scrollToPositionWithOffset(0, 0);
                    } else {
                        linearLayoutManager.scrollToPositionWithOffset(IndexableLayout.this.mIndexBar.getFirstRecyclerViewPositionBySelection(), 0);
                    }
                }
                return true;
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void processScrollListener() {
        LinearLayoutManager linearLayoutManager;
        int findFirstVisibleItemPosition;
        RecyclerView.LayoutManager layoutManager = this.mLayoutManager;
        if ((layoutManager instanceof LinearLayoutManager) && (findFirstVisibleItemPosition = (linearLayoutManager = (LinearLayoutManager) layoutManager).findFirstVisibleItemPosition()) != -1) {
            this.mIndexBar.setSelection(findFirstVisibleItemPosition);
            if (this.mSticyEnable) {
                ArrayList<EntityWrapper> items = this.mRealAdapter.getItems();
                if (this.mStickyViewHolder != null && items.size() > findFirstVisibleItemPosition) {
                    EntityWrapper entityWrapper = items.get(findFirstVisibleItemPosition);
                    String indexTitle = entityWrapper.getIndexTitle();
                    if (2147483646 == entityWrapper.getItemType()) {
                        View view = this.mLastInvisibleRecyclerViewItemView;
                        if (view != null && view.getVisibility() == 4) {
                            this.mLastInvisibleRecyclerViewItemView.setVisibility(0);
                            this.mLastInvisibleRecyclerViewItemView = null;
                        }
                        this.mLastInvisibleRecyclerViewItemView = linearLayoutManager.findViewByPosition(findFirstVisibleItemPosition);
                        View view2 = this.mLastInvisibleRecyclerViewItemView;
                        if (view2 != null) {
                            view2.setVisibility(4);
                        }
                    }
                    if (indexTitle == null && this.mStickyViewHolder.itemView.getVisibility() == 0) {
                        this.mStickyTitle = null;
                        this.mStickyViewHolder.itemView.setVisibility(4);
                    } else {
                        stickyNewViewHolder(indexTitle);
                    }
                    RecyclerView.LayoutManager layoutManager2 = this.mLayoutManager;
                    if (layoutManager2 instanceof GridLayoutManager) {
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager2;
                        if (gridLayoutManager.getSpanCount() + findFirstVisibleItemPosition < items.size()) {
                            for (int i = findFirstVisibleItemPosition + 1; i <= gridLayoutManager.getSpanCount() + findFirstVisibleItemPosition; i++) {
                                processScroll(linearLayoutManager, items, i, indexTitle);
                            }
                            return;
                        }
                        return;
                    }
                    int i2 = findFirstVisibleItemPosition + 1;
                    if (i2 < items.size()) {
                        processScroll(linearLayoutManager, items, i2, indexTitle);
                    }
                }
            }
        }
    }

    private void processScroll(LinearLayoutManager linearLayoutManager, ArrayList<EntityWrapper> arrayList, int i, String str) {
        EntityWrapper entityWrapper = arrayList.get(i);
        View findViewByPosition = linearLayoutManager.findViewByPosition(i);
        if (findViewByPosition != null) {
            if (entityWrapper.getItemType() == 2147483646) {
                if (findViewByPosition.getTop() <= this.mStickyViewHolder.itemView.getHeight() && str != null) {
                    this.mStickyViewHolder.itemView.setTranslationY((float) (findViewByPosition.getTop() - this.mStickyViewHolder.itemView.getHeight()));
                }
                if (4 == findViewByPosition.getVisibility()) {
                    findViewByPosition.setVisibility(0);
                }
            } else if (this.mStickyViewHolder.itemView.getTranslationY() != 0.0f) {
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
        this.mStickyViewHolder.itemView.setOnClickListener(new View.OnClickListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass7 */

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
        this.mStickyViewHolder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass8 */

            public boolean onLongClick(View view) {
                if (indexableAdapter.getOnItemTitleLongClickListener() == null) {
                    return false;
                }
                int firstRecyclerViewPositionBySelection = IndexableLayout.this.mIndexBar.getFirstRecyclerViewPositionBySelection();
                ArrayList items = IndexableLayout.this.mRealAdapter.getItems();
                if (items.size() <= firstRecyclerViewPositionBySelection || firstRecyclerViewPositionBySelection < 0) {
                    return false;
                }
                return indexableAdapter.getOnItemTitleLongClickListener().onItemLongClick(view, firstRecyclerViewPositionBySelection, ((EntityWrapper) items.get(firstRecyclerViewPositionBySelection)).getIndexTitle());
            }
        });
        for (int i = 0; i < getChildCount(); i++) {
            if (getChildAt(i) == this.mRecy) {
                this.mStickyViewHolder.itemView.setVisibility(4);
                addView(this.mStickyViewHolder.itemView, i + 1);
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0090  */
    private void showOverlayView(float f, int i) {
        String str;
        int height;
        if (this.mIndexBar.getIndexList().size() > i) {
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
                        height = this.mIndexBar.getHeight();
                    }
                    this.mMDOverlay.setY((((float) this.mIndexBar.getTop()) + f) - ((float) PADDING_RIGHT_OVERLAY));
                    str = this.mIndexBar.getIndexList().get(i);
                    if (!this.mMDOverlay.getText().equals(str)) {
                        if (str.length() > 1) {
                            this.mMDOverlay.setTextSize(30.0f);
                        }
                        this.mMDOverlay.setText(str);
                    }
                } else {
                    height = PADDING_RIGHT_OVERLAY - this.mIndexBar.getTop();
                }
                f = (float) height;
                this.mMDOverlay.setY((((float) this.mIndexBar.getTop()) + f) - ((float) PADDING_RIGHT_OVERLAY));
                str = this.mIndexBar.getIndexList().get(i);
                if (!this.mMDOverlay.getText().equals(str)) {
                }
            }
            TextView textView2 = this.mCenterOverlay;
            if (textView2 != null) {
                if (textView2.getVisibility() != 0) {
                    this.mCenterOverlay.setVisibility(0);
                }
                String str2 = this.mIndexBar.getIndexList().get(i);
                if (!this.mCenterOverlay.getText().equals(str2)) {
                    if (str2.length() > 1) {
                        this.mCenterOverlay.setTextSize(32.0f);
                    }
                    this.mCenterOverlay.setText(str2);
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
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(applyDimension, applyDimension);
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
        int applyDimension = (int) TypedValue.applyDimension(1, 72.0f, getResources().getDisplayMetrics());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(applyDimension, applyDimension);
        layoutParams.rightMargin = (int) TypedValue.applyDimension(1, 33.0f, getResources().getDisplayMetrics());
        layoutParams.gravity = GravityCompat.END;
        this.mMDOverlay.setLayoutParams(layoutParams);
        this.mMDOverlay.setVisibility(4);
        addView(this.mMDOverlay);
    }

    /* access modifiers changed from: package-private */
    public void onDataChanged() {
        Future future = this.mFuture;
        if (future != null) {
            future.cancel(true);
        }
        this.mFuture = this.mExecutorService.submit(new Runnable() {
            /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass9 */

            public void run() {
                IndexableLayout indexableLayout = IndexableLayout.this;
                final ArrayList transform = indexableLayout.transform(indexableLayout.mIndexableAdapter.getItems());
                if (transform != null) {
                    IndexableLayout.this.getSafeHandler().post(new Runnable() {
                        /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass9.AnonymousClass1 */

                        public void run() {
                            IndexableLayout.this.mRealAdapter.setDatas(transform);
                            IndexableLayout.this.mIndexBar.setDatas(IndexableLayout.this.mShowAllLetter, IndexableLayout.this.mRealAdapter.getItems());
                            if (IndexableLayout.this.mIndexableAdapter.getIndexCallback() != null) {
                                IndexableLayout.this.mIndexableAdapter.getIndexCallback().onFinished(transform);
                            }
                            IndexableLayout.this.processScrollListener();
                        }
                    });
                }
            }
        });
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private <T extends IndexableEntity> ArrayList<EntityWrapper<T>> transform(List<T> list) {
        List list2;
        try {
            TreeMap treeMap = new TreeMap(new Comparator<String>() {
                /* class com.slzhibo.library.ui.view.widget.indexablerv.IndexableLayout.AnonymousClass10 */

                public int compare(String str, String str2) {
                    if (str.equals(IndexableLayout.INDEX_SIGN)) {
                        return !str2.equals(IndexableLayout.INDEX_SIGN);
                    }
                    if (str2.equals(IndexableLayout.INDEX_SIGN)) {
                        return -1;
                    }
                    return str.compareTo(str2);
                }
            });
            for (int i = 0; i < list.size(); i++) {
                EntityWrapper entityWrapper = new EntityWrapper();
                T t = list.get(i);
                String fieldIndexBy = t.getFieldIndexBy();
                String pingYin = PinyinUtil.getPingYin(fieldIndexBy);
                entityWrapper.setPinyin(pingYin);
                if (PinyinUtil.matchingLetter(pingYin)) {
                    entityWrapper.setIndex(pingYin.substring(0, 1).toUpperCase());
                    entityWrapper.setIndexByField(t.getFieldIndexBy());
                } else if (PinyinUtil.matchingPolyphone(pingYin)) {
                    entityWrapper.setIndex(PinyinUtil.gePolyphoneInitial(pingYin).toUpperCase());
                    entityWrapper.setPinyin(PinyinUtil.getPolyphoneRealPinyin(pingYin));
                    String polyphoneRealHanzi = PinyinUtil.getPolyphoneRealHanzi(fieldIndexBy);
                    entityWrapper.setIndexByField(polyphoneRealHanzi);
                    t.setFieldIndexBy(polyphoneRealHanzi);
                } else {
                    entityWrapper.setIndex(INDEX_SIGN);
                    entityWrapper.setIndexByField(t.getFieldIndexBy());
                }
                entityWrapper.setIndexTitle(entityWrapper.getIndex());
                entityWrapper.setData(t);
                entityWrapper.setOriginalPosition(i);
                t.setFieldPinyinIndexBy(entityWrapper.getPinyin());
                String index = entityWrapper.getIndex();
                if (!treeMap.containsKey(index)) {
                    list2 = new ArrayList();
                    list2.add(new EntityWrapper(entityWrapper.getIndex(), 2147483646));
                    treeMap.put(index, list2);
                } else {
                    list2 = (List) treeMap.get(index);
                }
                list2.add(entityWrapper);
            }
            ArrayList<EntityWrapper<T>> arrayList = new ArrayList<>();
            for (List list3 : treeMap.values()) {
                if (this.mComparator != null) {
                    Collections.sort(list3, this.mComparator);
                } else if (this.mCompareMode == 0) {
                    Collections.sort(list3, new InitialComparator());
                } else if (this.mCompareMode == 1) {
                    Collections.sort(list3, new PinyinComparator());
                }
                arrayList.addAll(list3);
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private Handler getSafeHandler() {
        if (this.mHandler == null) {
            this.mHandler = new Handler(Looper.getMainLooper());
        }
        return this.mHandler;
    }
}
