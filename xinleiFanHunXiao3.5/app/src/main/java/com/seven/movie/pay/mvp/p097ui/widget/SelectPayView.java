package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.p097ui.adapter.SelectPayAdapter;
import java.util.List;

/* renamed from: com.seven.movie.pay.mvp.ui.widget.SelectPayView */
/* loaded from: classes2.dex */
public class SelectPayView extends LinearLayout {
    private FrameLayout flRecord;
    private ImageView ivRed;
    private RecyclerView.LayoutManager mLayoutManager;
    private OnSelectListener mOnSelectListener;
    private SelectPayAdapter mSelectPayAdapter;
    private RecyclerView rvList;
    private TextView tvNodata;

    /* renamed from: com.seven.movie.pay.mvp.ui.widget.SelectPayView$OnSelectListener */
    /* loaded from: classes2.dex */
    public interface OnSelectListener {
        void onPayment(Payp payp);

        void onRecordListOnClick();
    }

    public SelectPayView(Context context) {
        this(context, null);
    }

    public SelectPayView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SelectPayView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    public void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_select_pay_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.rvList = (RecyclerView) inflate.findViewById(C5080R.C5085id.rv_list);
        this.tvNodata = (TextView) inflate.findViewById(C5080R.C5085id.tv_nodata);
        this.flRecord = (FrameLayout) inflate.findViewById(C5080R.C5085id.fl_record);
        this.ivRed = (ImageView) inflate.findViewById(C5080R.C5085id.iv_red_point);
        this.mLayoutManager = new LinearLayoutManager(getContext()) { // from class: com.seven.movie.pay.mvp.ui.widget.SelectPayView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mSelectPayAdapter = new SelectPayAdapter();
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mSelectPayAdapter);
        this.mSelectPayAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.-$$Lambda$SelectPayView$Pik7eXxZFOa_juC9rJPQ225F4JY
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                SelectPayView.this.lambda$initView$0$SelectPayView(baseQuickAdapter, view, i);
            }
        });
        this.flRecord.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.SelectPayView.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (SelectPayView.this.mOnSelectListener != null) {
                    SelectPayView.this.mOnSelectListener.onRecordListOnClick();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$SelectPayView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (this.mSelectPayAdapter.getData().get(i).isEnable()) {
            setSelectPayData(i);
            this.mSelectPayAdapter.notifyDataSetChanged();
            OnSelectListener onSelectListener = this.mOnSelectListener;
            if (onSelectListener != null) {
                onSelectListener.onPayment(this.mSelectPayAdapter.getData().get(i));
            }
        }
    }

    public void showRed(boolean z) {
        this.ivRed.setVisibility(z ? 0 : 8);
    }

    public void showRedView(boolean z) {
        this.flRecord.setVisibility(z ? 0 : 8);
    }

    public void setSelectPayData(int i) {
        for (int i2 = 0; i2 < this.mSelectPayAdapter.getData().size(); i2++) {
            if (i == i2) {
                this.mSelectPayAdapter.getData().get(i2).setSelect(true);
            } else {
                this.mSelectPayAdapter.getData().get(i2).setSelect(false);
            }
        }
    }

    public void setData(List<Payp> list) {
        if (list == null || list.size() == 0) {
            this.tvNodata.setVisibility(0);
            this.rvList.setVisibility(8);
        } else {
            this.tvNodata.setVisibility(8);
            this.rvList.setVisibility(0);
        }
        this.mSelectPayAdapter.setNewData(list);
    }

    public Payp getSelectPay() {
        if (this.mSelectPayAdapter != null) {
            for (int i = 0; i < this.mSelectPayAdapter.getData().size(); i++) {
                if (this.mSelectPayAdapter.getData().get(i).isSelect()) {
                    return this.mSelectPayAdapter.getData().get(i);
                }
            }
        }
        return new Payp();
    }

    public void setListener(OnSelectListener onSelectListener) {
        this.mOnSelectListener = onSelectListener;
    }
}
