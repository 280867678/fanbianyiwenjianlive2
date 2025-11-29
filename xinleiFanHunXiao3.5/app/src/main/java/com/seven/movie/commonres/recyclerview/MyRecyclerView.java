package com.seven.movie.commonres.recyclerview;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.loading.LoadingView;
import com.seven.movie.commonres.widget.HLWLoadMoreView;
import java.util.Collection;
import java.util.List;

/* loaded from: classes10.dex */
public class MyRecyclerView extends FrameLayout {
    public static final int STATUS_EMPTY = 2;
    public static final int STATUS_ERROR = 3;
    public static final int STATUS_LOADING = 1;
    private BaseQuickAdapter adapter;
    private OnRefreshListener listener;
    private RecyclerView listview;
    private int mEmptyId;
    private String mEmptyText;
    private View mEmptyView;
    private int mErrorId;
    private String mErrorText;
    private View mErrorView;
    private FrameLayout mFlHeadView;
    private ImageView mImgEmpty;
    private int mImgEmptyId;
    private ImageView mImgError;
    private int mImgErrorId;
    private int mImgLoadingId;
    private RecyclerView.LayoutManager mLayoutManager;
    private int mLoadingId;
    private String mLoadingText;
    private View mLoadingView;
    private LoadingView mNewLoadingView;
    private TextView mTvBtnEmpty;
    private TextView mTvBtnError;
    private TextView mTvEmpty;
    private TextView mTvError;
    private int pageNum;
    private PullRefreshView pullRefreshView;
    private SmartRefreshLayout refresh;

    /* loaded from: classes10.dex */
    public interface OnRefreshListener {
        void onLoadMoreData();

        void onRefreshData();

        void onRefreshErrorData();

        void onRefreshNoData();
    }

    public MyRecyclerView(@NonNull Context context) {
        this(context, null);
    }

    public MyRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MyRecyclerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.pageNum = 10;
        initView(context, attributeSet);
    }

    public void initView(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.MyRecyclerView);
        this.mErrorId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_error_view, -1);
        this.mEmptyId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_empty_view, -1);
        this.mLoadingId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_loading_view, -1);
        this.mErrorText = obtainStyledAttributes.getString(C4053R.styleable.MyRecyclerView_rw_error_text);
        this.mEmptyText = obtainStyledAttributes.getString(C4053R.styleable.MyRecyclerView_rw_empty_text);
        this.mLoadingText = obtainStyledAttributes.getString(C4053R.styleable.MyRecyclerView_rw_loading_text);
        this.mImgErrorId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_error_img, -1);
        this.mImgEmptyId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_empty_img, -1);
        this.mImgLoadingId = obtainStyledAttributes.getResourceId(C4053R.styleable.MyRecyclerView_rw_loading_img, -1);
        this.pageNum = obtainStyledAttributes.getInteger(C4053R.styleable.MyRecyclerView_rw_page_num, this.pageNum);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(context).inflate(C4053R.C4060layout.view_recyerview, (ViewGroup) null);
        this.refresh = (SmartRefreshLayout) inflate.findViewById(C4053R.C4058id.refresh);
        this.listview = (RecyclerView) inflate.findViewById(C4053R.C4058id.listview);
        this.mFlHeadView = (FrameLayout) inflate.findViewById(C4053R.C4058id.fl_layout);
        addView(inflate);
        initEmptyView(context, this.mEmptyId);
        initErrorview(context, this.mErrorId);
        initLoadingView(context, this.mLoadingId);
        initRefresh();
    }

    public void addFlHeadView(View view) {
        this.mFlHeadView.setVisibility(0);
        this.mFlHeadView.addView(view);
    }

    public void setPageNum(int i) {
        this.pageNum = i;
    }

    public void initRefresh() {
        this.pullRefreshView = new PullRefreshView(getContext());
        this.refresh.setRefreshHeader(this.pullRefreshView);
        this.refresh.setHeaderHeight(85.0f);
    }

    public void setAdapter(BaseQuickAdapter baseQuickAdapter) {
        this.adapter = baseQuickAdapter;
        if (this.mLayoutManager != null) {
            initRecyerView();
        }
    }

    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        this.mLayoutManager = layoutManager;
        this.listview.setLayoutManager(layoutManager);
        if (this.adapter != null) {
            initRecyerView();
        }
    }

    public void initRecyerView() {
        this.listview.setAdapter(this.adapter);
        this.adapter.setLoadMoreView(new HLWLoadMoreView());
        this.adapter.setOnLoadMoreListener(new BaseQuickAdapter.RequestLoadMoreListener() { // from class: com.seven.movie.commonres.recyclerview.MyRecyclerView.1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.RequestLoadMoreListener
            public void onLoadMoreRequested() {
                if (MyRecyclerView.this.listener != null) {
                    MyRecyclerView.this.listener.onLoadMoreData();
                }
            }
        }, this.listview);
        this.refresh.setOnRefreshListener(new com.scwang.smartrefresh.layout.listener.OnRefreshListener() { // from class: com.seven.movie.commonres.recyclerview.MyRecyclerView.2
            @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
            public void onRefresh(@NonNull RefreshLayout refreshLayout) {
                if (MyRecyclerView.this.listener != null) {
                    MyRecyclerView.this.listener.onRefreshData();
                }
            }
        });
    }

    public RecyclerView getListview() {
        return this.listview;
    }

    public void setData(List list) {
        if (this.adapter != null) {
            if (list.size() == 0) {
                this.adapter.setNewData(list);
                showEmptyView(2);
            } else {
                this.adapter.setNewData(list);
                SmartRefreshLayout smartRefreshLayout = this.refresh;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.finishRefresh();
                }
                this.mNewLoadingView.releaseLoading();
            }
            if (this.pageNum > list.size()) {
                loadEnd(true);
            } else {
                loadMoreFinish();
            }
        } else {
            throw new NullPointerException("adapter is null");
        }
    }

    public void setData(List list, int i) {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            if (i == 0) {
                baseQuickAdapter.setNewData(list);
                showEmptyView(2);
            } else {
                baseQuickAdapter.setNewData(list);
                SmartRefreshLayout smartRefreshLayout = this.refresh;
                if (smartRefreshLayout != null) {
                    smartRefreshLayout.finishRefresh();
                }
                this.mNewLoadingView.releaseLoading();
            }
            if (this.pageNum > i) {
                loadEnd(true);
            } else {
                loadMoreFinish();
            }
        } else {
            throw new NullPointerException("adapter is null");
        }
    }

    public List getData() {
        return this.adapter.getData();
    }

    public void setMoreData(List list) {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addData((Collection) list);
            if (this.pageNum > list.size()) {
                loadEnd(false);
            } else {
                loadMoreFinish();
            }
            refreshFinish();
            return;
        }
        throw new NullPointerException("adapter is null");
    }

    public void setMoreData(List list, int i) {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addData((Collection) list);
            if (this.pageNum > i) {
                loadEnd(false);
            } else {
                loadMoreFinish();
            }
            refreshFinish();
            return;
        }
        throw new NullPointerException("adapter is null");
    }

    public void showEmptyView(int i) {
        if (i == 1) {
            this.adapter.setEmptyView(this.mLoadingView);
            this.mNewLoadingView.startLoading();
        } else if (i == 2) {
            this.adapter.setEmptyView(this.mEmptyView);
            SmartRefreshLayout smartRefreshLayout = this.refresh;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.finishRefresh();
            }
            this.mNewLoadingView.releaseLoading();
        } else if (i == 3) {
            this.adapter.setEmptyView(this.mErrorView);
            SmartRefreshLayout smartRefreshLayout2 = this.refresh;
            if (smartRefreshLayout2 != null) {
                smartRefreshLayout2.finishRefresh();
            }
            this.mNewLoadingView.releaseLoading();
        }
    }

    public void showEmptyView(View view, final int i) {
        this.adapter.setEmptyView(view);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.recyclerview.MyRecyclerView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (i == 3 && MyRecyclerView.this.listener != null) {
                    MyRecyclerView.this.listener.onRefreshData();
                }
            }
        });
    }

    public void initErrorview(Context context, int i) {
        if (i != -1) {
            this.mErrorView = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
        } else {
            this.mErrorView = LayoutInflater.from(context).inflate(C4053R.C4060layout.view_error, (ViewGroup) this.listview.getParent(), false);
        }
        this.mTvError = (TextView) this.mErrorView.findViewById(C4053R.C4058id.tv_error);
        this.mImgError = (ImageView) this.mErrorView.findViewById(C4053R.C4058id.img_error);
        this.mTvBtnError = (TextView) this.mErrorView.findViewById(C4053R.C4058id.tv_btn_error);
        this.mTvBtnError.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.recyclerview.MyRecyclerView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MyRecyclerView.this.listener != null) {
                    MyRecyclerView.this.listener.onRefreshErrorData();
                }
            }
        });
        setErrorText(this.mErrorText);
        int i2 = this.mImgErrorId;
        if (i2 != -1) {
            this.mImgError.setImageResource(i2);
        }
    }

    public void initEmptyView(Context context, int i) {
        if (i != -1) {
            this.mEmptyView = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
        } else {
            this.mEmptyView = LayoutInflater.from(context).inflate(C4053R.C4060layout.view_empty, (ViewGroup) null, false);
        }
        this.mTvEmpty = (TextView) this.mEmptyView.findViewById(C4053R.C4058id.tv_empty);
        this.mImgEmpty = (ImageView) this.mEmptyView.findViewById(C4053R.C4058id.img_empty);
        this.mTvBtnEmpty = (TextView) this.mEmptyView.findViewById(C4053R.C4058id.tv_btn_empty);
        this.mTvBtnEmpty.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.recyclerview.MyRecyclerView.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (MyRecyclerView.this.listener != null) {
                    MyRecyclerView.this.listener.onRefreshNoData();
                }
            }
        });
        setEmptyText(this.mEmptyText);
        int i2 = this.mImgEmptyId;
        if (i2 != -1) {
            this.mImgEmpty.setImageResource(i2);
        }
    }

    public void initLoadingView(Context context, int i) {
        if (i != -1) {
            this.mLoadingView = LayoutInflater.from(context).inflate(i, (ViewGroup) null, false);
        } else {
            this.mLoadingView = LayoutInflater.from(context).inflate(C4053R.C4060layout.view_loading, (ViewGroup) null, false);
        }
        this.mNewLoadingView = (LoadingView) this.mLoadingView.findViewById(C4053R.C4058id.lv_loading);
    }

    public View getEmptyView() {
        return this.mEmptyView;
    }

    public View getErrorView() {
        return this.mErrorView;
    }

    public View getLoadingView() {
        return this.mLoadingView;
    }

    public void setErrorText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mTvError.setText(str);
        }
    }

    public void setEmptyText(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mTvEmpty.setText(str);
        }
    }

    public void setErrorImg(int i) {
        this.mImgError.setImageResource(i);
    }

    public void setEmptyImg(int i) {
        this.mImgEmpty.setImageResource(i);
    }

    public void setBtnError(String str) {
        this.mTvBtnError.setText(str);
    }

    public void setBtnEmpty(String str) {
        this.mTvBtnEmpty.setText(str);
    }

    public void showBtnEmpty(boolean z) {
        this.mTvBtnEmpty.setVisibility(z ? 0 : 8);
    }

    public void showBtnError(boolean z) {
        this.mTvBtnError.setVisibility(z ? 0 : 8);
    }

    public void setListener(OnRefreshListener onRefreshListener) {
        this.listener = onRefreshListener;
    }

    public void refreshFinish() {
        SmartRefreshLayout smartRefreshLayout = this.refresh;
        if (smartRefreshLayout != null) {
            smartRefreshLayout.finishRefresh();
        }
    }

    public void loadMoreFinish() {
        this.adapter.loadMoreComplete();
    }

    public void loadEnd(boolean z) {
        this.adapter.loadMoreEnd(z);
    }

    public void setScrollMode(boolean z) {
        this.refresh.setEnableRefresh(false);
    }

    public void addHeader(View view) {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.addHeaderView(view);
        }
    }

    public void setHeaderAndEmpty(boolean z) {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setHeaderAndEmpty(z);
        }
    }

    public LinearLayout getHeadView() {
        BaseQuickAdapter baseQuickAdapter = this.adapter;
        if (baseQuickAdapter != null) {
            return baseQuickAdapter.getHeaderLayout();
        }
        return new LinearLayout(getContext());
    }

    public BaseQuickAdapter getAdapter() {
        return this.adapter;
    }
}
