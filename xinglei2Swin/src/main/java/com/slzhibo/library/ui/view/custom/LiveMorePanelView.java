package com.slzhibo.library.ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.ui.view.dialog.LiveMoreDialog.OnMenuItemClickListener;
import com.slzhibo.library.ui.view.gift.giftpanel.ViewPagerAdapter;
import com.slzhibo.library.utils.DBUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class LiveMorePanelView {
    private int columns = 4;
    private boolean isScrolling = false;
    private int lastValue = -1;
    private Context mContext;
    private List<MenuEntity> mDatas;
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private OnMenuItemClickListener onItemClickListener;
    private int rows = 2;

    private class MoreAdapter extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {
        public MoreAdapter(@Nullable List<MenuEntity> list) {
            super(R.layout.fq_item_grid_live_more_view, list);
        }

        protected void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            baseViewHolder.setText(R.id.tv_name, menuEntity.getMenuTitle());
            ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(R.id.iv_dot);
            int i = 0;
            if (menuEntity.getMenuType() == 274) {
                if (!DBUtils.isUnReadBoolean()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else if (menuEntity.getMenuType() == 275) {
                if (!SysConfigInfoManager.getInstance().isEnableQMInteractRedDot()) {
                    i = 4;
                }
                imageView2.setVisibility(i);
            } else {
                imageView2.setVisibility(4);
            }
            if (menuEntity.getMenuType() == 273) {
                imageView.setImageResource(menuEntity.isSelected != null ? R.drawable.fq_ic_live_more_translate_selected : R.drawable.fq_ic_live_more_translate_def);
            } else {
                imageView.setImageResource(menuEntity.getMenuIcon());
            }
        }
    }

    private class PageChangeListener implements OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (LiveMorePanelView.this.isScrolling != 0) {
                if (LiveMorePanelView.this.lastValue > i2) {
                    this.right = true;
                    this.left = false;
                } else if (LiveMorePanelView.this.lastValue < i2) {
                    this.right = false;
                    this.left = true;
                } else if (LiveMorePanelView.this.lastValue == i2) {
                    this.left = false;
                    this.right = false;
                }
            }
            LiveMorePanelView.this.lastValue = i2;
        }

        public void onPageSelected(int i) {
            LiveMorePanelView.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < LiveMorePanelView.this.mDotsLayout.getChildCount(); i2++) {
                LiveMorePanelView.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            LiveMorePanelView.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        public void onPageScrollStateChanged(int i) {
            LiveMorePanelView liveMorePanelView = LiveMorePanelView.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            liveMorePanelView.isScrolling = z;
            if (i == 2) {
                this.left = false;
                this.right = false;
            }
        }
    }

    public LiveMorePanelView(Context context, ViewPager viewPager, LinearLayout linearLayout, List<MenuEntity> list) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        initPortraitGift();
    }

    public void updateDataList(List<MenuEntity> list) {
        this.mDatas = list;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

    public void setOnItemClickListener(OnMenuItemClickListener onMenuItemClickListener) {
        this.onItemClickListener = onMenuItemClickListener;
    }

    public void notifyDataAdapterByTranOpen(final boolean z) {
        List list = this.mViews;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<Adapter>>() {
                public ObservableSource<Adapter> apply(View view) throws Exception {
                    view = ((RecyclerView) view).getAdapter();
                    if (view instanceof MoreAdapter) {
                        for (MenuEntity menuEntity : ((MoreAdapter) view).getData()) {
                            if (menuEntity.getMenuType() == 273) {
                                menuEntity.isSelected = z;
                            }
                        }
                    }
                    return Observable.just(view);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Adapter>() {
                public void accept(Adapter adapter) throws Exception {
                    adapter.notifyDataSetChanged();
                }
            });
        }
    }

    public void notifyDataAdapterByPrivateMsgRedDot() {
        List list = this.mViews;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<Adapter>>() {
                public ObservableSource<Adapter> apply(View view) throws Exception {
                    return Observable.just(((RecyclerView) view).getAdapter());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Adapter>() {
                public void accept(Adapter adapter) throws Exception {
                    adapter.notifyDataSetChanged();
                }
            });
        }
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
        this.mViewpager.addOnPageChangeListener(new PageChangeListener());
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

    private View viewPagerItem(Context context, int i, List<MenuEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        i2 *= i3;
        i3 = i * i2;
        i2 *= i + 1;
        if (i2 > list.size()) {
            i2 = list.size();
        }
        i = new MoreAdapter(new ArrayList(list.subList(i3, i2)));
        recyclerView.setAdapter(i);
        i.bindToRecyclerView(recyclerView);
        i.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (LiveMorePanelView.this.onItemClickListener != null) {
                    LiveMorePanelView.this.onItemClickListener.onItemClick(i, menuEntity);
                }
            }
        });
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
