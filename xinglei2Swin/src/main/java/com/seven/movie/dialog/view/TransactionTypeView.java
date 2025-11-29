package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonservice.dialog.service.TransactionTypeListener;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.dialog.R;
import com.seven.movie.dialog.mvp.adapter.TransactionTypeAdapter;
import java.util.List;

public class TransactionTypeView extends BottomPopupView {
    private LayoutManager mLayoutManager;
    private RecyclerView mRvList;
    private TransactionTypeAdapter mTransactionTypeAdapter;
    private TransactionTypeListener mTransactionTypeListener;
    private List<TransactionTypep> transactionTypeps;
    private TextView tvCancel;

    public TransactionTypeView(@NonNull Context context, List<TransactionTypep> list) {
        super(context);
        this.transactionTypeps = list;
    }

    protected int getImplLayoutId() {
        return R.layout.m_transaction_type_list;
    }

    protected void init() {
        super.init();
        this.mRvList = (RecyclerView) findViewById(R.id.rv_list);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        initRecyclerView();
        this.tvCancel.setOnClickListener(new -$$Lambda$TransactionTypeView$hvax9pATR9grfD5VLQmx4uZFqFg(this));
    }

    public /* synthetic */ void lambda$init$0$TransactionTypeView(View view) {
        dismiss();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new GridLayoutManager(getContext(), 3) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvList.setLayoutManager(this.mLayoutManager);
        this.mTransactionTypeAdapter = new TransactionTypeAdapter();
        this.mRvList.setAdapter(this.mTransactionTypeAdapter);
        this.mTransactionTypeAdapter.setNewData(this.transactionTypeps);
        this.mTransactionTypeAdapter.setOnItemClickListener(new -$$Lambda$TransactionTypeView$LkjvvSLZdEcXdVRDgtm-p5t-CqY());
    }

    public /* synthetic */ void lambda$initRecyclerView$1$TransactionTypeView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        baseQuickAdapter = this.mTransactionTypeListener;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setTransactionPostion((TransactionTypep) this.mTransactionTypeAdapter.getData().get(i), i);
        }
        dismiss();
    }

    public void setListener(TransactionTypeListener transactionTypeListener) {
        this.mTransactionTypeListener = transactionTypeListener;
    }
}
