package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.delayclick.HOnClickListener;
import com.seven.movie.commonservice.pay.bean.rep.Payp;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.ui.adapter.SelectPayAdapter;
import java.util.List;

public class SelectPayView extends LinearLayout {
    private FrameLayout flRecord;
    private ImageView ivRed;
    private LayoutManager mLayoutManager;
    private OnSelectListener mOnSelectListener;
    private SelectPayAdapter mSelectPayAdapter;
    private RecyclerView rvList;
    private TextView tvNodata;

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
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_select_pay_view, null, false);
        inflate.setLayoutParams(new LayoutParams(-1, -1));
        addView(inflate);
        this.rvList = (RecyclerView) inflate.findViewById(R.id.rv_list);
        this.tvNodata = (TextView) inflate.findViewById(R.id.tv_nodata);
        this.flRecord = (FrameLayout) inflate.findViewById(R.id.fl_record);
        this.ivRed = (ImageView) inflate.findViewById(R.id.iv_red_point);
        this.mLayoutManager = new LinearLayoutManager(getContext()) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mSelectPayAdapter = new SelectPayAdapter();
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mSelectPayAdapter);
        this.mSelectPayAdapter.setOnItemClickListener(new -$$Lambda$SelectPayView$Pik7eXxZFOa_juC9rJPQ225F4JY());
        this.flRecord.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                if (SelectPayView.this.mOnSelectListener != null) {
                    SelectPayView.this.mOnSelectListener.onRecordListOnClick();
                }
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$SelectPayView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (((Payp) this.mSelectPayAdapter.getData().get(i)).isEnable() != null) {
            setSelectPayData(i);
            this.mSelectPayAdapter.notifyDataSetChanged();
            baseQuickAdapter = this.mOnSelectListener;
            if (baseQuickAdapter != null) {
                baseQuickAdapter.onPayment((Payp) this.mSelectPayAdapter.getData().get(i));
            }
        }
    }

    public void showRed(boolean z) {
        this.ivRed.setVisibility(z ? false : true);
    }

    public void showRedView(boolean z) {
        this.flRecord.setVisibility(z ? false : true);
    }

    public void setSelectPayData(int i) {
        for (int i2 = 0; i2 < this.mSelectPayAdapter.getData().size(); i2++) {
            if (i == i2) {
                ((Payp) this.mSelectPayAdapter.getData().get(i2)).setSelect(true);
            } else {
                ((Payp) this.mSelectPayAdapter.getData().get(i2)).setSelect(false);
            }
        }
    }

    public void setData(List<Payp> list) {
        if (list != null) {
            if (list.size() != 0) {
                this.tvNodata.setVisibility(8);
                this.rvList.setVisibility(0);
                this.mSelectPayAdapter.setNewData(list);
            }
        }
        this.tvNodata.setVisibility(0);
        this.rvList.setVisibility(8);
        this.mSelectPayAdapter.setNewData(list);
    }

    public Payp getSelectPay() {
        if (this.mSelectPayAdapter != null) {
            for (int i = 0; i < this.mSelectPayAdapter.getData().size(); i++) {
                if (((Payp) this.mSelectPayAdapter.getData().get(i)).isSelect()) {
                    return (Payp) this.mSelectPayAdapter.getData().get(i);
                }
            }
        }
        return new Payp();
    }

    public void setListener(OnSelectListener onSelectListener) {
        this.mOnSelectListener = onSelectListener;
    }
}
