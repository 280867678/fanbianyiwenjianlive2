package com.seven.movie.commonres.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$styleable;
import com.seven.movie.commonres.adapter.MyListAdapter;
import com.seven.movie.commonres.entity.MyListBean;
import java.util.List;

public class PersonalNewView extends LinearLayout {
    private LinearLayout line;
    private LinearLayout llLayout;
    private LayoutManager mLayoutManager;
    private MyListAdapter mMyListAdapter;
    private OnCeatorListener mOnCeatorListener;
    private OnFeedBackListener mOnFeedBackListener;
    private TextView mTvTitle;
    private PersonalNewView$OnPersonItemListener onPersonItemListener;
    private RecyclerView rvList;
    private int status;
    private long time;

    public interface OnCeatorListener {
        void onMostFans();

        void onMostLocalTycoon();

        void onMostMakeMoney();

        void onMostPopuLarity();
    }

    public interface OnFeedBackListener {
        void onFeedBackGame(String str);

        void onFeedBackLive(String str);

        void onFeedBackMovie(String str);

        void onFeedBackOther(String str);

        void onFeedBackPromotion(String str);

        void onFeedBackRecharge(String str);

        void onFeedBackUpload(String str);

        void onFeedBackWithDraw(String str);
    }

    public PersonalNewView(Context context) {
        this(context, null);
    }

    public PersonalNewView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PersonalNewView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView(attributeSet);
    }

    public void initView(@Nullable AttributeSet attributeSet) {
        attributeSet = getContext().obtainStyledAttributes(attributeSet, R$styleable.PersonalNewView);
        this.status = attributeSet.getInteger(R$styleable.PersonalNewView_pnv_status, 2);
        attributeSet.recycle();
        attributeSet = LayoutInflater.from(getContext()).inflate(R$layout.widget_personal_new_view, null, false);
        attributeSet.setLayoutParams(new LayoutParams(-1, -1));
        addView(attributeSet);
        this.mTvTitle = (TextView) attributeSet.findViewById(R$id.tv_person_title);
        this.rvList = (RecyclerView) attributeSet.findViewById(R$id.rv_list);
        this.line = (LinearLayout) attributeSet.findViewById(R$id.ll_creator_line);
        this.llLayout = (LinearLayout) attributeSet.findViewById(R$id.ll_layout);
        initRecyclerView();
    }

    public void setTvTitle(String str) {
        this.mTvTitle.setText(StringUtils.emptyString(str));
    }

    public void showLine(boolean z) {
        this.line.setVisibility(z ? false : true);
    }

    public void showTitle(boolean z) {
        this.mTvTitle.setVisibility(z ? false : true);
    }

    public void setLayoutBackground(int i) {
        this.llLayout.setBackgroundColor(ContextCompat.getColor(getContext(), i));
    }

    public void setCreatorTitleView() {
        LayoutParams layoutParams = (LayoutParams) this.mTvTitle.getLayoutParams();
        layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 46.0f);
        layoutParams.setMargins((int) DeviceUtils.dpToPixel(getContext(), 4.0f), 0, 0, 0);
        this.mTvTitle.setTextSize(2, 16.0f);
    }

    public void initRecyclerView() {
        this.mMyListAdapter = new MyListAdapter(this.status);
        this.mLayoutManager = new GridLayoutManager(getContext(), 4) {
            public boolean canScrollHorizontally() {
                return false;
            }

            public boolean canScrollVertically() {
                return false;
            }
        };
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mMyListAdapter);
        this.mMyListAdapter.setOnItemClickListener(new -$$Lambda$PersonalNewView$cltQ7m31v-4GmJ4ykQUnYGv4J90());
    }

    public /* synthetic */ void lambda$initRecyclerView$0$PersonalNewView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (System.currentTimeMillis() - this.time >= 1000) {
            this.time = System.currentTimeMillis();
            if (this.onPersonItemListener != null || this.mOnCeatorListener != null || this.mOnFeedBackListener != null) {
                MyListBean myListBean = (MyListBean) this.mMyListAdapter.getData().get(i);
                view = ((MyListBean) this.mMyListAdapter.getData().get(i)).getType();
                if (view == null) {
                    this.onPersonItemListener.onCache();
                } else if (view == 1) {
                    this.onPersonItemListener.onRecordHistory();
                } else if (view == 2) {
                    this.onPersonItemListener.onLike();
                } else if (view == 3) {
                    this.onPersonItemListener.onBuy();
                } else if (view == 4) {
                    this.onPersonItemListener.onWorks();
                } else if (view == 5) {
                    this.onPersonItemListener.onApplyMovie();
                } else if (view == 6) {
                    this.onPersonItemListener.onCreator();
                } else if (view == 7) {
                    this.onPersonItemListener.onDriver();
                } else if (view == 100) {
                    this.onPersonItemListener.onGame();
                } else if (view == 101) {
                    this.onPersonItemListener.onPromotion();
                } else if (view == 102) {
                    this.onPersonItemListener.onProxy();
                } else if (view == 103) {
                    this.onPersonItemListener.onLive();
                } else if (view == 104) {
                    this.onPersonItemListener.onLouFeng();
                } else if (view == 105) {
                    this.onPersonItemListener.onMakeMoney();
                } else if (view == 106) {
                    this.onPersonItemListener.onIdentifyCard();
                } else if (view == 201) {
                    this.mOnCeatorListener.onMostMakeMoney();
                } else if (view == 202) {
                    this.mOnCeatorListener.onMostLocalTycoon();
                } else if (view == 203) {
                    this.mOnCeatorListener.onMostFans();
                } else if (view == 204) {
                    this.mOnCeatorListener.onMostPopuLarity();
                } else if (view == 204) {
                    this.mOnCeatorListener.onMostPopuLarity();
                } else if (view == 300) {
                    this.mOnFeedBackListener.onFeedBackRecharge(myListBean.getName());
                } else if (view == 301) {
                    this.mOnFeedBackListener.onFeedBackMovie(myListBean.getName());
                } else if (view == 302) {
                    this.mOnFeedBackListener.onFeedBackUpload(myListBean.getName());
                } else if (view == 303) {
                    this.mOnFeedBackListener.onFeedBackPromotion(myListBean.getName());
                } else if (view == 304) {
                    this.mOnFeedBackListener.onFeedBackWithDraw(myListBean.getName());
                } else if (view == 305) {
                    this.mOnFeedBackListener.onFeedBackLive(myListBean.getName());
                } else if (view == 306) {
                    this.mOnFeedBackListener.onFeedBackGame(myListBean.getName());
                } else if (view == 307) {
                    this.mOnFeedBackListener.onFeedBackOther(myListBean.getName());
                }
            }
        }
    }

    public void setData(List<MyListBean> list) {
        this.mMyListAdapter.setNewData(list);
    }

    public void setListener(PersonalNewView$OnPersonItemListener personalNewView$OnPersonItemListener) {
        this.onPersonItemListener = personalNewView$OnPersonItemListener;
    }

    public void setOnCreatorListener(OnCeatorListener onCeatorListener) {
        this.mOnCeatorListener = onCeatorListener;
    }

    public void setOnFeedBackListener(OnFeedBackListener onFeedBackListener) {
        this.mOnFeedBackListener = onFeedBackListener;
    }
}
