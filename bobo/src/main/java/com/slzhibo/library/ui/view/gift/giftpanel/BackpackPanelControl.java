package com.slzhibo.library.ui.view.gift.giftpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.v4.view.ViewPager;
import android.support.v7.widget.DefaultItemAnimator;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
        List<BackpackItemEntity> list = this.mDatas;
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
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ConvertUtils.dp2px(6.0f), ConvertUtils.dp2px(6.0f));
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
        ImageView imageView = (ImageView) this.mInflater.inflate(R.layout.fq_dot_image, (ViewGroup) null).findViewById(R.id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    public void isClearStatus(boolean z) {
        this.isClearStatus = z;
    }

    private View viewPagerItem(Context context, int i, List<BackpackItemEntity> list, int i2, int i3) {
        RecyclerView.ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R.color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, (ViewGroup) null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(false);
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        BackpackAdapter backpackAdapter = new BackpackAdapter(new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(backpackAdapter);
        backpackAdapter.bindToRecyclerView(recyclerView);
        backpackAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener(backpackAdapter) {
            /* class com.slzhibo.library.ui.view.gift.giftpanel.$$Lambda$BackpackPanelControl$vq9ULIWnwUMswu4o3a7NmznIow */
            private final /* synthetic */ BackpackAdapter f$1;

            {
                this.f$1 = r2;
            }

            @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                BackpackPanelControl.this.lambda$viewPagerItem$0$BackpackPanelControl(this.f$1, baseQuickAdapter, view, i);
            }
        });
        return recyclerView;
    }

    public /* synthetic */ void lambda$viewPagerItem$0$BackpackPanelControl(BackpackAdapter backpackAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        BackpackItemEntity backpackItemEntity = (BackpackItemEntity) baseQuickAdapter.getItem(i);
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        if (backpackItemEntity != null && !backpackItemEntity.isStayTuned) {
            clearSelectedPosition();
            this.mAdapterSelectPosition = i;
            backpackAdapter.setSelectedPosition(i);
            GiftClickListener giftClickListener2 = this.giftClickListener;
            if (giftClickListener2 != null) {
                giftClickListener2.onClick(iArr, backpackItemEntity);
            }
        }
    }

    private int getPagerCount(int i, int i2, int i3) {
        int i4 = i2 * i3;
        return i % i4 == 0 ? i / i4 : (i / i4) + 1;
    }

    private List<BackpackItemEntity> formatBackpackList(List<BackpackItemEntity> list) {
        int size;
        ArrayList arrayList = new ArrayList(list);
        if (arrayList.size() == 0 || (size = arrayList.size() % 8) <= 0) {
            return arrayList;
        }
        int i = 8 - size;
        for (int i2 = 0; i2 < i; i2++) {
            BackpackItemEntity backpackItemEntity = new BackpackItemEntity();
            backpackItemEntity.isStayTuned = true;
            arrayList.add(backpackItemEntity);
        }
        return arrayList;
    }

    private void clearSelectedPosition() {
        for (View view : this.mViews) {
            if (view instanceof RecyclerView) {
                RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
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
        View view = this.mViews.get(this.mViewpagerPosition);
        if (view instanceof RecyclerView) {
            RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
            if (adapter instanceof BackpackAdapter) {
                BackpackAdapter backpackAdapter = (BackpackAdapter) adapter;
                int i2 = this.mAdapterSelectPosition;
                if (i2 >= 0) {
                    BackpackItemEntity backpackItemEntity = (BackpackItemEntity) backpackAdapter.getItem(i2);
                    if (!backpackItemEntity.isNobilityTrumpetBoolean() && !backpackItemEntity.isPropFragmentBoolean()) {
                        AtomicInteger atomicInteger = new AtomicInteger(NumberUtils.string2int(backpackItemEntity.count));
                        atomicInteger.decrementAndGet();
                        if (atomicInteger.get() == 0) {
                            backpackAdapter.setSelectedPosition(-1);
                            backpackAdapter.remove(this.mAdapterSelectPosition);
                            this.mAdapterSelectPosition = -1;
                            GiftClickListener giftClickListener2 = this.giftClickListener;
                            if (giftClickListener2 != null) {
                                giftClickListener2.onClick(null, null);
                            }
                            BackpackItemEntity backpackItemEntity2 = new BackpackItemEntity();
                            backpackItemEntity2.isStayTuned = true;
                            backpackAdapter.addData(7, backpackItemEntity2);
                            if (isClearSelectedView(backpackAdapter)) {
                                this.mViews.get(this.mViewpagerPosition).setVisibility(8);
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
        return false;
    }

    private boolean isClearSelectedView(BackpackAdapter backpackAdapter) {
        ArrayList arrayList = new ArrayList();
        for (BackpackItemEntity backpackItemEntity : backpackAdapter.getData()) {
            if (backpackItemEntity.isStayTuned) {
                arrayList.add(Boolean.valueOf(backpackItemEntity.isStayTuned));
            }
        }
        return arrayList.size() == 8;
    }

    public boolean isEmpty() {
        return this.mViews.size() == 0;
    }

    public void setGiftClickListener(GiftClickListener giftClickListener2) {
        this.giftClickListener = giftClickListener2;
    }

    public void onDestroy() {
        setGiftClickListener(null);
        List<BackpackItemEntity> list = this.mDatas;
        if (list != null) {
            list.clear();
        }
        List<View> list2 = this.mViews;
        if (list2 != null) {
            list2.clear();
        }
        ViewPagerAdapter viewPagerAdapter = this.mViewPagerAdapter;
        if (viewPagerAdapter != null) {
            viewPagerAdapter.notifyDataSetChanged();
        }
        if (this.mContext != null) {
            this.mContext = null;
        }
    }

    /* access modifiers changed from: private */
    public class PageChangeListener implements ViewPager.OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (BackpackPanelControl.this.isScrolling) {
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

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            BackpackPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < BackpackPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                BackpackPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            BackpackPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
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
}
