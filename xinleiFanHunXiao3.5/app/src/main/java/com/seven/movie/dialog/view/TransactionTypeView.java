package com.seven.movie.dialog.view;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonservice.dialog.service.TransactionTypeListener;
import com.seven.movie.commonservice.pay.bean.rep.TransactionTypep;
import com.seven.movie.dialog.C4417R;
import com.seven.movie.dialog.mvp.adapter.TransactionTypeAdapter;
import java.util.List;

/* loaded from: classes11.dex */
public class TransactionTypeView extends BottomPopupView {
    private RecyclerView.LayoutManager mLayoutManager;
    private RecyclerView mRvList;
    private TransactionTypeAdapter mTransactionTypeAdapter;
    private TransactionTypeListener mTransactionTypeListener;
    private List<TransactionTypep> transactionTypeps;
    private TextView tvCancel;

    public TransactionTypeView(@NonNull Context context, List<TransactionTypep> list) {
        super(context);
        this.transactionTypeps = list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C4417R.C4424layout.m_transaction_type_list;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        this.mRvList = (RecyclerView) findViewById(C4417R.C4422id.rv_list);
        this.tvCancel = (TextView) findViewById(C4417R.C4422id.tv_cancel);
        initRecyclerView();
        this.tvCancel.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$TransactionTypeView$hvax9pATR9grfD5VLQmx4uZFqFg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TransactionTypeView.this.lambda$init$0$TransactionTypeView(view);
            }
        });
    }

    public /* synthetic */ void lambda$init$0$TransactionTypeView(View view) {
        dismiss();
    }

    public void initRecyclerView() {
        this.mLayoutManager = new GridLayoutManager(getContext(), 3) { // from class: com.seven.movie.dialog.view.TransactionTypeView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mRvList.setLayoutManager(this.mLayoutManager);
        this.mTransactionTypeAdapter = new TransactionTypeAdapter();
        this.mRvList.setAdapter(this.mTransactionTypeAdapter);
        this.mTransactionTypeAdapter.setNewData(this.transactionTypeps);
        this.mTransactionTypeAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.dialog.view.-$$Lambda$TransactionTypeView$LkjvvSLZdEcXdVRDgtm-p5t-CqY
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                TransactionTypeView.this.lambda$initRecyclerView$1$TransactionTypeView(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initRecyclerView$1$TransactionTypeView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        TransactionTypeListener transactionTypeListener = this.mTransactionTypeListener;
        if (transactionTypeListener != null) {
            transactionTypeListener.setTransactionPostion(this.mTransactionTypeAdapter.getData().get(i), i);
        }
        dismiss();
    }

    public void setListener(TransactionTypeListener transactionTypeListener) {
        this.mTransactionTypeListener = transactionTypeListener;
    }
}
