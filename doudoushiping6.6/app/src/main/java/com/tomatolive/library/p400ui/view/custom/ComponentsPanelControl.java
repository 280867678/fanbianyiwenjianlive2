package com.tomatolive.library.p400ui.view.custom;

import android.annotation.SuppressLint;
import android.content.Context;
import android.support.p019v4.view.ViewPager;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.blankj.utilcode.util.C3697q;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.model.ComponentsEntity;
import com.tomatolive.library.p400ui.view.dialog.ComponentsDialog;
import com.tomatolive.library.p400ui.view.gift.giftpanel.ViewPagerAdapter;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.StringUtils;
import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.view.custom.ComponentsPanelControl */
/* loaded from: classes5.dex */
public class ComponentsPanelControl {
    private Context mContext;
    private List<ComponentsEntity> mDatas;
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private ComponentsDialog.OnGameItemClickListener onItemClickListener;
    private int columns = 4;
    private int rows = 2;
    private List<View> mViews = new ArrayList();
    private boolean isScrolling = false;
    private int lastValue = -1;
    private int mViewpagerPosition = 0;

    public ComponentsPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<ComponentsEntity> list) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        if (list != null && !list.isEmpty()) {
            initPortraitGift();
        }
    }

    public void updateDataList(List<ComponentsEntity> list) {
        this.mDatas = list;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
    }

    public void notifyDataAdapter(final boolean z) {
        List<View> list = this.mViews;
        if (list != null && !list.isEmpty()) {
            AbstractC18590z.m15187e((Iterable) this.mViews).m15097o(new AbstractC17774h<View, AbstractC17740ae<RecyclerView.Adapter>>() { // from class: com.tomatolive.library.ui.view.custom.ComponentsPanelControl.2
                public AbstractC17740ae<RecyclerView.Adapter> apply(View view) throws Exception {
                    RecyclerView.Adapter adapter = ((RecyclerView) view).getAdapter();
                    if (adapter instanceof GameAdapter) {
                        for (ComponentsEntity componentsEntity : ((GameAdapter) adapter).getData()) {
                            if (componentsEntity.isCacheLotteryComponents()) {
                                componentsEntity.isRedDot = z;
                            } else {
                                componentsEntity.isRedDot = false;
                            }
                        }
                    }
                    return AbstractC18590z.m15369a(adapter);
                }
            }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15126j((AbstractC17773g) new AbstractC17773g<RecyclerView.Adapter>() { // from class: com.tomatolive.library.ui.view.custom.ComponentsPanelControl.1
                public void accept(RecyclerView.Adapter adapter) throws Exception {
                    adapter.notifyDataSetChanged();
                }
            });
        }
    }

    public void setOnItemClickListener(ComponentsDialog.OnGameItemClickListener onGameItemClickListener) {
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
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C3697q.m58303a(6.0f), C3697q.m58303a(6.0f));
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
        ImageView imageView = (ImageView) this.mInflater.inflate(C14375R.C14379layout.fq_dot_image, (ViewGroup) null).findViewById(C14375R.C14378id.face_dot);
        imageView.setId(i);
        return imageView;
    }

    private View viewPagerItem(Context context, int i, List<ComponentsEntity> list, int i2, int i3) {
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(C14375R.C14379layout.fq_face_gridview, (ViewGroup) null).findViewById(C14375R.C14378id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        int i4 = i2 * i3;
        int i5 = i * i4;
        int i6 = i4 * (i + 1);
        if (i6 > list.size()) {
            i6 = list.size();
        }
        GameAdapter gameAdapter = new GameAdapter(new ArrayList(list.subList(i5, i6)));
        recyclerView.setAdapter(gameAdapter);
        gameAdapter.bindToRecyclerView(recyclerView);
        gameAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.tomatolive.library.ui.view.custom.ComponentsPanelControl.3
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i7) {
                ComponentsEntity componentsEntity = (ComponentsEntity) baseQuickAdapter.getItem(i7);
                if (ComponentsPanelControl.this.onItemClickListener != null) {
                    ComponentsPanelControl.this.onItemClickListener.onItemClick(i7, componentsEntity);
                }
            }
        });
        return recyclerView;
    }

    private int getPagerCount(int i, int i2, int i3) {
        int i4 = i2 * i3;
        return i % i4 == 0 ? i / i4 : (i / i4) + 1;
    }

    public void onDestroy() {
        List<ComponentsEntity> list = this.mDatas;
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

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.custom.ComponentsPanelControl$PageChangeListener */
    /* loaded from: classes5.dex */
    public class PageChangeListener implements ViewPager.OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (ComponentsPanelControl.this.isScrolling) {
                if (ComponentsPanelControl.this.lastValue > i2) {
                    this.right = true;
                    this.left = false;
                } else if (ComponentsPanelControl.this.lastValue < i2) {
                    this.right = false;
                    this.left = true;
                } else if (ComponentsPanelControl.this.lastValue == i2) {
                    this.left = false;
                    this.right = false;
                }
            }
            ComponentsPanelControl.this.lastValue = i2;
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            ComponentsPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < ComponentsPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                ComponentsPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            ComponentsPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        @Override // android.support.p019v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            ComponentsPanelControl componentsPanelControl = ComponentsPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            componentsPanelControl.isScrolling = z;
            if (i == 2) {
                this.left = false;
                this.right = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tomatolive.library.ui.view.custom.ComponentsPanelControl$GameAdapter */
    /* loaded from: classes5.dex */
    public class GameAdapter extends BaseQuickAdapter<ComponentsEntity, BaseViewHolder> {
        public GameAdapter(List<ComponentsEntity> list) {
            super(C14375R.C14379layout.fq_item_grid_game_view, list);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        public void convert(BaseViewHolder baseViewHolder, ComponentsEntity componentsEntity) {
            baseViewHolder.setText(C14375R.C14378id.tv_name, StringUtils.formatStrLen(componentsEntity.name, 7));
            ImageView imageView = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_img);
            ImageView imageView2 = (ImageView) baseViewHolder.getView(C14375R.C14378id.iv_dot);
            int i = 4;
            if (!componentsEntity.isCacheLotteryComponents() || !TextUtils.equals(componentsEntity.name, this.mContext.getString(C14375R.string.fq_lottery_menu))) {
                imageView2.setVisibility(4);
                GlideUtils.loadImage(this.mContext, imageView, componentsEntity.imgUrl, C14375R.C14377drawable.fq_ic_live_game_placeholder);
                return;
            }
            GlideUtils.loadTargetToImage(this.mContext, imageView, C14375R.C14377drawable.fq_ic_lottery);
            if (componentsEntity.isRedDot) {
                i = 0;
            }
            imageView2.setVisibility(i);
        }
    }
}
