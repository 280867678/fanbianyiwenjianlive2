package com.slzhibo.library.ui.activity.mylive;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.ui.adapter.DedicateTopAdapter;
import com.slzhibo.library.ui.presenter.DedicateTopPresenter;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.iview.IDedicateTopView;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.SmartRefreshLayout;
import com.slzhibo.library.ui.view.widget.smartrefreshlayout.layout.api.RefreshLayout;
import java.util.ArrayList;
import java.util.List;

public class DedicateTopActivity extends BaseActivity<DedicateTopPresenter> implements IDedicateTopView {
    private static final int ALL_TOP_VALUE = 2;
    private static final int DAY_TOP_VALUE = 1;
    private static final int MONTH_TOP_VALUE = 4;
    private static final int WEEK_TOP_VALUE = 3;
    private final int CHARM_All_KEY = 13;
    private final int CHARM_DAY_KEY = 11;
    private final int CHARM_MONTH_KEY = 14;
    private final int CHARM_WEEK_KEY = 12;
    private int dayTagValue = 1;
    private SparseArray<List<AnchorEntity>> listMap = new SparseArray();
    private DedicateTopAdapter mAdapter;
    private RecyclerView mRecyclerView;
    private SmartRefreshLayout mSmartRefreshLayout;
    private TextView tvAllTop;
    private TextView tvDayTop;
    private TextView tvMonthTop;
    private TextView tvWeekTop;

    public boolean isAutoRefreshDataEnable() {
        return true;
    }

    public void onResultError(int i) {
    }

    protected DedicateTopPresenter createPresenter() {
        return new DedicateTopPresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_activity_dedicate_top;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live_dedicate);
        this.tvDayTop = (TextView) findViewById(R.id.tv_day_top);
        this.tvWeekTop = (TextView) findViewById(R.id.tv_week_top);
        this.tvMonthTop = (TextView) findViewById(R.id.tv_month_top);
        this.tvAllTop = (TextView) findViewById(R.id.tv_all_top);
        this.mRecyclerView = (RecyclerView) findViewById(R.id.recycler_view);
        this.mSmartRefreshLayout = (SmartRefreshLayout) findViewById(R.id.refreshLayout);
        initAdapter();
        hideTopTagView(1, true, true);
    }

    private void initAdapter() {
        ((DefaultItemAnimator) this.mRecyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        this.mRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.mAdapter = new DedicateTopAdapter(R.layout.fq_item_list_dedicate_top);
        this.mRecyclerView.setAdapter(this.mAdapter);
        this.mAdapter.bindToRecyclerView(this.mRecyclerView);
        this.mAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 33));
    }

    public void initListener() {
        super.initListener();
        this.tvDayTop.setOnClickListener(new -$$Lambda$DedicateTopActivity$PteHjTskdAN8qFc0JfKYSLB9ASk());
        this.tvMonthTop.setOnClickListener(new -$$Lambda$DedicateTopActivity$h-u9BTC6euxQ-uvsx6vPd04XLq0());
        this.tvWeekTop.setOnClickListener(new -$$Lambda$DedicateTopActivity$CeI3sYvYU3nmzRRUStiJxNcvu4U());
        this.tvAllTop.setOnClickListener(new -$$Lambda$DedicateTopActivity$dhfQ62Kjdk79OWs9yb-y8HYFA5Y());
        this.mStateView.setOnRetryClickListener(new -$$Lambda$DedicateTopActivity$FvXAdPbWWj8lXETscCeUiAh6HjM());
        this.mSmartRefreshLayout.setOnRefreshListener(new -$$Lambda$DedicateTopActivity$wQqtQOLc1Yv1dDY5zcoV68x-01s());
    }

    public /* synthetic */ void lambda$initListener$0$DedicateTopActivity(View view) {
        hideTopTagView(1, true, true);
    }

    public /* synthetic */ void lambda$initListener$1$DedicateTopActivity(View view) {
        hideTopTagView(4, true, true);
    }

    public /* synthetic */ void lambda$initListener$2$DedicateTopActivity(View view) {
        hideTopTagView(3, true, true);
    }

    public /* synthetic */ void lambda$initListener$3$DedicateTopActivity(View view) {
        hideTopTagView(2, true, true);
    }

    public /* synthetic */ void lambda$initListener$4$DedicateTopActivity() {
        this.listMap.clear();
        this.pageNum = 1;
        sendRequest(true, true);
    }

    public /* synthetic */ void lambda$initListener$5$DedicateTopActivity(RefreshLayout refreshLayout) {
        removeData();
        this.pageNum = 1;
        sendRequest(false, true);
        this.mSmartRefreshLayout.finishRefresh();
    }

    private void hideTopTagView(int i, boolean z, boolean z2) {
        this.dayTagValue = i;
        boolean z3 = false;
        this.tvDayTop.setSelected(i == 1);
        this.tvWeekTop.setSelected(i == 3);
        this.tvMonthTop.setSelected(i == 4);
        TextView textView = this.tvAllTop;
        if (i == 2) {
            z3 = true;
        }
        textView.setSelected(z3);
        setTextViewDrawable(i);
        sendRequest(z, z2);
    }

    private void setTextViewDrawable(int i) {
        Drawable drawable = getResources().getDrawable(R.drawable.fq_shape_top_tag_red_divider);
        this.tvDayTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 1 ? drawable : null);
        this.tvMonthTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 4 ? drawable : null);
        this.tvWeekTop.setCompoundDrawablesWithIntrinsicBounds(null, null, null, i == 3 ? drawable : null);
        TextView textView = this.tvAllTop;
        if (i != 2) {
            drawable = null;
        }
        textView.setCompoundDrawablesWithIntrinsicBounds(null, null, null, drawable);
    }

    private void sendRequest(boolean z, boolean z2) {
        List charmDataList = getCharmDataList(this.dayTagValue);
        if (charmDataList != null) {
            this.mAdapter.setNewData(charmDataList);
        } else {
            ((DedicateTopPresenter) this.mPresenter).getDataList(this.mStateView, getDateType(), this.pageNum, z, z2);
        }
    }

    private String getDateType() {
        int i = this.dayTagValue;
        String str = "day";
        if (i == 1) {
            return str;
        }
        if (i == 2) {
            return "all";
        }
        if (i != 3) {
            return i != 4 ? str : "month";
        } else {
            return "week";
        }
    }

    public void onDataListSuccess(List<AnchorEntity> list, boolean z, boolean z2) {
        putCharmDataList(list, this.dayTagValue);
        this.mAdapter.setNewData(list);
    }

    private void putCharmDataList(List<AnchorEntity> list, int i) {
        if (this.listMap == null) {
            this.listMap = new SparseArray();
        }
        if (i == 1) {
            this.listMap.put(11, formatList(list));
        } else if (i == 2) {
            this.listMap.put(13, formatList(list));
        } else if (i == 3) {
            this.listMap.put(12, formatList(list));
        } else if (i == 4) {
            this.listMap.put(14, formatList(list));
        }
    }

    private List<AnchorEntity> formatList(List<AnchorEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        if (list.isEmpty()) {
            list = new ArrayList();
        }
        return list;
    }

    private List<AnchorEntity> getCharmDataList(int i) {
        SparseArray sparseArray = this.listMap;
        if (sparseArray == null) {
            return 0;
        }
        if (i == 1) {
            return (List) sparseArray.get(11);
        }
        if (i == 2) {
            return (List) sparseArray.get(13);
        }
        if (i == 3) {
            return (List) sparseArray.get(12);
        }
        if (i != 4) {
            return new ArrayList();
        }
        return (List) sparseArray.get(14);
    }

    private void removeData() {
        SparseArray sparseArray = this.listMap;
        if (sparseArray != null) {
            int i = this.dayTagValue;
            if (i == 1) {
                sparseArray.remove(11);
            } else if (i == 2) {
                sparseArray.remove(13);
            } else if (i == 3) {
                sparseArray.remove(12);
            } else if (i == 4) {
                sparseArray.remove(14);
            }
        }
    }

    public void onAutoRefreshData() {
        super.onAutoRefreshData();
        removeData();
        this.pageNum = 1;
        sendRequest(false, true);
    }

    public void onDestroy() {
        super.onDestroy();
        SparseArray sparseArray = this.listMap;
        if (sparseArray != null) {
            sparseArray.clear();
            this.listMap = null;
        }
    }
}
