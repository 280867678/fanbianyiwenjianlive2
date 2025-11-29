package com.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.view.dialog.ComponentsDialog.OnGameItemClickListener;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class ComponentsPanelControl {
    private int columns = 4;
    private boolean isScrolling = false;
    private int lastValue = -1;
    private Context mContext;
    private List<ComponentsEntity> mDatas;
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private OnGameItemClickListener onItemClickListener;
    private int rows = 2;

    public ComponentsPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<ComponentsEntity> list) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        if (list != null && list.isEmpty() == null) {
            initPortraitGift();
        }
    }

    public void updateDataList(List<ComponentsEntity> list) {
        this.mDatas = list;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

    public void notifyDataAdapter(boolean z) {
        List list = this.mViews;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new ComponentsPanelControl$2(this, z)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new ComponentsPanelControl$1(this));
        }
    }

    public void setOnItemClickListener(OnGameItemClickListener onGameItemClickListener) {
        this.onItemClickListener = onGameItemClickListener;
    }

    private void initPortraitGift() {
        if (this.mDatas == null) {
            this.mDatas = new ArrayList();
        }
        int pagerCount = getPagerCount(this.mDatas.size(), this.columns, this.rows);
        if (this.mViews == null) {
            this.mViews = new ArrayList();
        }
        this.mViews.clear();
        int i = 0;
        for (int i2 = 0; i2 < pagerCount; i2++) {
            this.mViews.add(viewPagerItem(this.mContext, i2, this.mDatas, this.columns, this.rows));
            LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.dp2px(6.0f), ConvertUtils.dp2px(6.0f));
            layoutParams.setMargins(8, 0, 8, 0);
            if (pagerCount > 1) {
                this.mDotsLayout.addView(dotsItem(i2), layoutParams);
            }
        }
        this.mViewPagerAdapter = new ViewPagerAdapter(this.mViews);
        this.mViewpager.setAdapter(this.mViewPagerAdapter);
        this.mViewpager.addOnPageChangeListener(new ComponentsPanelControl$PageChangeListener(this, null));
        this.mViewpager.setCurrentItem(this.mViewpagerPosition);
        if (pagerCount > 1) {
            this.mDotsLayout.getChildAt(this.mViewpagerPosition).setSelected(true);
        }
        LinearLayout linearLayout = this.mDotsLayout;
        if (pagerCount <= 1) {
            i = 8;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"InflateParams"})
    private ImageView dotsItem(int i) {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.fq_dot_image, null).findViewById(R.id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    private View viewPagerItem(Context context, int i, List<ComponentsEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        i2 *= i3;
        i3 = i * i2;
        i2 *= i + 1;
        if (i2 > list.size()) {
            i2 = list.size();
        }
        i = new ComponentsPanelControl$GameAdapter(this, new ArrayList(list.subList(i3, i2)));
        recyclerView.setAdapter(i);
        i.bindToRecyclerView(recyclerView);
        i.setOnItemClickListener(new ComponentsPanelControl$3(this));
        return recyclerView;
    }

    private int getPagerCount(int i, int i2, int i3) {
        i2 *= i3;
        i3 = i % i2;
        i /= i2;
        return i3 == 0 ? i : i + 1;
    }

    public void onDestroy() {
        List list = this.mDatas;
        if (list != null) {
            list.clear();
        }
        list = this.mViews;
        if (list != null) {
            list.clear();
        }
        PagerAdapter pagerAdapter = this.mViewPagerAdapter;
        if (pagerAdapter != null) {
            pagerAdapter.notifyDataSetChanged();
        }
        if (this.mContext != null) {
            this.mContext = null;
        }
    }
}
