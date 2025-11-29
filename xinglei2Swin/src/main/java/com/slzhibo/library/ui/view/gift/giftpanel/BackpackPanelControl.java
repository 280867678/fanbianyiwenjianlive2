package com.slzhibo.library.ui.view.gift.giftpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.Adapter;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.blankj.utilcode.util.ConvertUtils;
import com.slzhibo.library.R;
import com.slzhibo.library.model.BackpackItemEntity;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public class BackpackPanelControl {
    private int columns = 4;
    private GiftClickListener giftClickListener;
    private boolean isClearStatus = true;
    private boolean isScrolling = false;
    private int lastValue = -1;
    private int mAdapterSelectPosition = -1;
    private Context mContext;
    private List<BackpackItemEntity> mDatas = new ArrayList();
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private int rows = 2;

    public interface GiftClickListener {
        void onClick(int[] iArr, BackpackItemEntity backpackItemEntity);
    }

    private class PageChangeListener implements OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (BackpackPanelControl.this.isScrolling != 0) {
                if (BackpackPanelControl.this.lastValue > i2) {
                    this.right = true;
                    this.left = false;
                } else if (BackpackPanelControl.this.lastValue < i2) {
                    this.right = false;
                    this.left = true;
                } else if (BackpackPanelControl.this.lastValue == i2) {
                    this.left = false;
                    this.right = false;
                }
            }
            BackpackPanelControl.this.lastValue = i2;
        }

        public void onPageSelected(int i) {
            BackpackPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < BackpackPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                BackpackPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            BackpackPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        public void onPageScrollStateChanged(int i) {
            BackpackPanelControl backpackPanelControl = BackpackPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            backpackPanelControl.isScrolling = z;
            if (i == 2) {
                this.left = false;
                this.right = false;
            }
        }
    }

    public BackpackPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout) {
        this.mContext = context;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        initPortraitBackpack();
    }

    public void updateBackpackList(List<BackpackItemEntity> list) {
        this.mDatas = formatBackpackList(list);
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitBackpack();
    }

    public boolean isCountEnabled() {
        List list = this.mDatas;
        return list != null && list.size() > 0;
    }

    private void initPortraitBackpack() {
        int pagerCount = getPagerCount(this.mDatas.size(), this.columns, this.rows);
        if (this.mViews == null) {
            this.mViews = new ArrayList();
        }
        this.mViews.clear();
        int i = 8;
        if (pagerCount != 0) {
            for (int i2 = 0; i2 < pagerCount; i2++) {
                this.mViews.add(viewPagerItem(this.mContext, i2, this.mDatas, this.columns, this.rows));
                LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.dp2px(6.0f), ConvertUtils.dp2px(6.0f));
                layoutParams.setMargins(8, 0, 8, 0);
                if (pagerCount > 1) {
                    this.mDotsLayout.addView(dotsItem(i2), layoutParams);
                }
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
        if (pagerCount > 1) {
            i = 0;
        }
        linearLayout.setVisibility(i);
    }

    @SuppressLint({"InflateParams"})
    private ImageView dotsItem(int i) {
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.fq_dot_image, null).findViewById(R.id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    public void isClearStatus(boolean z) {
        this.isClearStatus = z;
    }

    private View viewPagerItem(Context context, int i, List<BackpackItemEntity> list, int i2, int i3) {
        ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R.color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        i2 *= i3;
        i3 = i * i2;
        i2 *= i + 1;
        if (i2 > list.size()) {
            i2 = list.size();
        }
        i = new BackpackAdapter(new ArrayList(list.subList(i3, i2)));
        recyclerView.setAdapter(i);
        i.bindToRecyclerView(recyclerView);
        i.setOnItemClickListener(new -$$Lambda$BackpackPanelControl$vq9ULIWnwUMswu4o3a-7NmznIow(this, i));
        return recyclerView;
    }

    public /* synthetic */ void lambda$viewPagerItem$0$BackpackPanelControl(BackpackAdapter backpackAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseQuickAdapter.getItem(i);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (backpackItemEntity != null && backpackItemEntity.isStayTuned == null) {
            clearSelectedPosition();
            this.mAdapterSelectPosition = i;
            backpackAdapter.setSelectedPosition(i);
            backpackAdapter = this.giftClickListener;
            if (backpackAdapter != null) {
                backpackAdapter.onClick(iArr, backpackItemEntity);
            }
        }
    }

    private int getPagerCount(int i, int i2, int i3) {
        i2 *= i3;
        i3 = i % i2;
        i /= i2;
        return i3 == 0 ? i : i + 1;
    }

    private List<BackpackItemEntity> formatBackpackList(List<BackpackItemEntity> list) {
        List<BackpackItemEntity> arrayList = new ArrayList(list);
        if (arrayList.size() == null) {
            return arrayList;
        }
        list = arrayList.size() % 8;
        if (list <= null) {
            return arrayList;
        }
        list = 8 - list;
        for (int i = 0; i < list; i++) {
            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
            backpackItemEntity.isStayTuned = true;
            arrayList.add(backpackItemEntity);
        }
        return arrayList;
    }

    private void clearSelectedPosition() {
        for (View view : this.mViews) {
            if (view instanceof RecyclerView) {
                Adapter adapter = ((RecyclerView) view).getAdapter();
                if ((adapter instanceof BackpackAdapter) && this.isClearStatus) {
                    ((BackpackAdapter) adapter).clearSelectedPosition();
                }
            }
        }
    }

    public boolean updateSelectedItemCount() {
        int i = 0;
        if (this.mViews.size() == 0) {
            return false;
        }
        View view = (View) this.mViews.get(this.mViewpagerPosition);
        if (view instanceof RecyclerView) {
            Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof BackpackAdapter) {
                BackpackAdapter backpackAdapter = (BackpackAdapter) adapter;
                int i2 = this.mAdapterSelectPosition;
                if (i2 >= 0) {
                    BackpackItemEntity backpackItemEntity = (BackpackItemEntity) backpackAdapter.getItem(i2);
                    if (!backpackItemEntity.isNobilityTrumpetBoolean()) {
                        if (!backpackItemEntity.isPropFragmentBoolean()) {
                            AtomicInteger atomicInteger = new AtomicInteger(NumberUtils.string2int(backpackItemEntity.count));
                            atomicInteger.decrementAndGet();
                            if (atomicInteger.get() == 0) {
                                backpackAdapter.setSelectedPosition(-1);
                                backpackAdapter.remove(this.mAdapterSelectPosition);
                                this.mAdapterSelectPosition = -1;
                                GiftClickListener giftClickListener = this.giftClickListener;
                                if (giftClickListener != null) {
                                    giftClickListener.onClick(null, null);
                                }
                                backpackItemEntity = new BackpackItemEntity();
                                backpackItemEntity.isStayTuned = true;
                                backpackAdapter.addData(7, backpackItemEntity);
                                if (isClearSelectedView(backpackAdapter)) {
                                    ((View) this.mViews.get(this.mViewpagerPosition)).setVisibility(8);
                                    this.mViews.remove(this.mViewpagerPosition);
                                    this.mViewPagerAdapter.notifyDataSetChanged();
                                    LinearLayout linearLayout = this.mDotsLayout;
                                    if (this.mViews.size() <= 1) {
                                        i = 8;
                                    }
                                    linearLayout.setVisibility(i);
                                }
                                return true;
                            }
                            backpackItemEntity.count = String.valueOf(atomicInteger.get());
                            backpackAdapter.setData(this.mAdapterSelectPosition, backpackItemEntity);
                        }
                    }
                }
            }
        }
        return false;
    }

    private boolean isClearSelectedView(BackpackAdapter backpackAdapter) {
        List arrayList = new ArrayList();
        for (BackpackItemEntity backpackItemEntity : backpackAdapter.getData()) {
            boolean z = backpackItemEntity.isStayTuned;
            if (z) {
                arrayList.add(Boolean.valueOf(z));
            }
        }
        return arrayList.size() == 8 ? true : null;
    }

    public boolean isEmpty() {
        return this.mViews.size() == 0;
    }

    public void setGiftClickListener(GiftClickListener giftClickListener) {
        this.giftClickListener = giftClickListener;
    }

    public void onDestroy() {
        setGiftClickListener(null);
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
