package com.seven.movie.commonres.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.StringUtils;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.adapter.MyListAdapter;
import com.seven.movie.commonres.entity.MyListBean;
import java.util.List;

/* loaded from: classes10.dex */
public class PersonalNewView extends LinearLayout {
    private LinearLayout line;
    private LinearLayout llLayout;
    private RecyclerView.LayoutManager mLayoutManager;
    private MyListAdapter mMyListAdapter;
    private OnCeatorListener mOnCeatorListener;
    private OnFeedBackListener mOnFeedBackListener;
    private TextView mTvTitle;
    private OnPersonItemListener onPersonItemListener;
    private RecyclerView rvList;
    private int status;
    private long time;

    /* loaded from: classes10.dex */
    public interface OnCeatorListener {
        void onMostFans();

        void onMostLocalTycoon();

        void onMostMakeMoney();

        void onMostPopuLarity();
    }

    /* loaded from: classes10.dex */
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

    /* loaded from: classes.dex */
    public interface OnPersonItemListener {
        void onApplyMovie();

        void onBuy();

        void onCache();

        void onCreator();

        void onDriver();

        void onGame();

        void onIdentifyCard();

        void onLike();

        void onLive();

        void onLouFeng();

        void onMakeMoney();

        void onPromotion();

        void onProxy();

        void onRecordHistory();

        void onWorks();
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
        TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C4053R.styleable.PersonalNewView);
        this.status = obtainStyledAttributes.getInteger(C4053R.styleable.PersonalNewView_pnv_status, 2);
        obtainStyledAttributes.recycle();
        View inflate = LayoutInflater.from(getContext()).inflate(C4053R.C4060layout.widget_personal_new_view, (ViewGroup) null, false);
        inflate.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        addView(inflate);
        this.mTvTitle = (TextView) inflate.findViewById(C4053R.C4058id.tv_person_title);
        this.rvList = (RecyclerView) inflate.findViewById(C4053R.C4058id.rv_list);
        this.line = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_creator_line);
        this.llLayout = (LinearLayout) inflate.findViewById(C4053R.C4058id.ll_layout);
        initRecyclerView();
    }

    public void setTvTitle(String str) {
        this.mTvTitle.setText(StringUtils.emptyString(str));
    }

    public void showLine(boolean z) {
        this.line.setVisibility(z ? 0 : 8);
    }

    public void showTitle(boolean z) {
        this.mTvTitle.setVisibility(z ? 0 : 8);
    }

    public void setLayoutBackground(int i) {
        this.llLayout.setBackgroundColor(ContextCompat.getColor(getContext(), i));
    }

    public void setCreatorTitleView() {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.mTvTitle.getLayoutParams();
        layoutParams.height = (int) DeviceUtils.dpToPixel(getContext(), 46.0f);
        layoutParams.setMargins((int) DeviceUtils.dpToPixel(getContext(), 4.0f), 0, 0, 0);
        this.mTvTitle.setTextSize(2, 16.0f);
    }

    public void initRecyclerView() {
        this.mMyListAdapter = new MyListAdapter(this.status);
        this.mLayoutManager = new GridLayoutManager(getContext(), 4) { // from class: com.seven.movie.commonres.widget.PersonalNewView.1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.rvList.setLayoutManager(this.mLayoutManager);
        this.rvList.setAdapter(this.mMyListAdapter);
        this.mMyListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.commonres.widget.-$$Lambda$PersonalNewView$cltQ7m31v-4GmJ4ykQUnYGv4J90
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PersonalNewView.this.lambda$initRecyclerView$0$PersonalNewView(baseQuickAdapter, view, i);
            }
        });
    }

    public /* synthetic */ void lambda$initRecyclerView$0$PersonalNewView(BaseQuickAdapter baseQuickAdapter, View view, int i) {
        if (System.currentTimeMillis() - this.time >= 1000) {
            this.time = System.currentTimeMillis();
            if (this.onPersonItemListener != null || this.mOnCeatorListener != null || this.mOnFeedBackListener != null) {
                MyListBean myListBean = this.mMyListAdapter.getData().get(i);
                int type = this.mMyListAdapter.getData().get(i).getType();
                if (type == 0) {
                    this.onPersonItemListener.onCache();
                } else if (type == 1) {
                    this.onPersonItemListener.onRecordHistory();
                } else if (type == 2) {
                    this.onPersonItemListener.onLike();
                } else if (type == 3) {
                    this.onPersonItemListener.onBuy();
                } else if (type == 4) {
                    this.onPersonItemListener.onWorks();
                } else if (type == 5) {
                    this.onPersonItemListener.onApplyMovie();
                } else if (type == 6) {
                    this.onPersonItemListener.onCreator();
                } else if (type == 7) {
                    this.onPersonItemListener.onDriver();
                } else if (type == 100) {
                    this.onPersonItemListener.onGame();
                } else if (type == 101) {
                    this.onPersonItemListener.onPromotion();
                } else if (type == 102) {
                    this.onPersonItemListener.onProxy();
                } else if (type == 103) {
                    this.onPersonItemListener.onLive();
                } else if (type == 104) {
                    this.onPersonItemListener.onLouFeng();
                } else if (type == 105) {
                    this.onPersonItemListener.onMakeMoney();
                } else if (type == 106) {
                    this.onPersonItemListener.onIdentifyCard();
                } else if (type == 201) {
                    this.mOnCeatorListener.onMostMakeMoney();
                } else if (type == 202) {
                    this.mOnCeatorListener.onMostLocalTycoon();
                } else if (type == 203) {
                    this.mOnCeatorListener.onMostFans();
                } else if (type == 204) {
                    this.mOnCeatorListener.onMostPopuLarity();
                } else if (type == 204) {
                    this.mOnCeatorListener.onMostPopuLarity();
                } else if (type == 300) {
                    this.mOnFeedBackListener.onFeedBackRecharge(myListBean.getName());
                } else if (type == 301) {
                    this.mOnFeedBackListener.onFeedBackMovie(myListBean.getName());
                } else if (type == 302) {
                    this.mOnFeedBackListener.onFeedBackUpload(myListBean.getName());
                } else if (type == 303) {
                    this.mOnFeedBackListener.onFeedBackPromotion(myListBean.getName());
                } else if (type == 304) {
                    this.mOnFeedBackListener.onFeedBackWithDraw(myListBean.getName());
                } else if (type == 305) {
                    this.mOnFeedBackListener.onFeedBackLive(myListBean.getName());
                } else if (type == 306) {
                    this.mOnFeedBackListener.onFeedBackGame(myListBean.getName());
                } else if (type == 307) {
                    this.mOnFeedBackListener.onFeedBackOther(myListBean.getName());
                }
            }
        }
    }

    public void setData(List<MyListBean> list) {
        this.mMyListAdapter.setNewData(list);
    }

    public void setListener(OnPersonItemListener onPersonItemListener) {
        this.onPersonItemListener = onPersonItemListener;
    }

    public void setOnCreatorListener(OnCeatorListener onCeatorListener) {
        this.mOnCeatorListener = onCeatorListener;
    }

    public void setOnFeedBackListener(OnFeedBackListener onFeedBackListener) {
        this.mOnFeedBackListener = onFeedBackListener;
    }
}
