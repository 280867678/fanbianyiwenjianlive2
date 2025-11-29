package com.slzhibo.library.ui.view.gift.giftpanel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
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
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.ui.view.divider.RVDividerGiftAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemLongClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class GiftPanelControl {
    private int columns = 4;
    private GiftClickListener giftClickListener;
    private volatile boolean isBluetoothConnection;
    private boolean isScrolling = false;
    private boolean isVideoCallMode;
    private int lastValue = -1;
    private Context mContext;
    private List<GiftDownloadItemEntity> mDatas;
    private LinearLayout mDotsLayout;
    private LayoutInflater mInflater;
    private ViewPagerAdapter mViewPagerAdapter;
    private ViewPager mViewpager;
    private int mViewpagerPosition = 0;
    private List<View> mViews = new ArrayList();
    private int rows = 2;

    public interface GiftClickListener {
        void onClick(int[] iArr, GiftDownloadItemEntity giftDownloadItemEntity);

        void onItemLongClick(GiftDownloadItemEntity giftDownloadItemEntity);

        void onThermometerBombCallback();
    }

    private class PageChangeListener implements OnPageChangeListener {
        private boolean left;
        private boolean right;

        private PageChangeListener() {
            this.left = false;
            this.right = false;
        }

        public void onPageScrolled(int i, float f, int i2) {
            if (GiftPanelControl.this.isScrolling != 0) {
                if (GiftPanelControl.this.lastValue > i2) {
                    this.right = true;
                    this.left = false;
                } else if (GiftPanelControl.this.lastValue < i2) {
                    this.right = false;
                    this.left = true;
                } else if (GiftPanelControl.this.lastValue == i2) {
                    this.left = false;
                    this.right = false;
                }
            }
            GiftPanelControl.this.lastValue = i2;
        }

        public void onPageSelected(int i) {
            GiftPanelControl.this.mViewpagerPosition = i;
            for (int i2 = 0; i2 < GiftPanelControl.this.mDotsLayout.getChildCount(); i2++) {
                GiftPanelControl.this.mDotsLayout.getChildAt(i2).setSelected(false);
            }
            GiftPanelControl.this.mDotsLayout.getChildAt(i).setSelected(true);
        }

        public void onPageScrollStateChanged(int i) {
            GiftPanelControl giftPanelControl = GiftPanelControl.this;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            giftPanelControl.isScrolling = z;
            if (i == 2) {
                this.left = false;
                this.right = false;
            }
        }
    }

    public GiftPanelControl(Context context, ViewPager viewPager, LinearLayout linearLayout, List<GiftDownloadItemEntity> list, boolean z, boolean z2) {
        this.mContext = context;
        this.mDatas = list;
        this.mInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.mViewpager = viewPager;
        this.mDotsLayout = linearLayout;
        this.isBluetoothConnection = z;
        this.isVideoCallMode = z2;
        initPortraitGift();
    }

    public void updateGiftList(List<GiftDownloadItemEntity> list, boolean z) {
        this.mDatas = list;
        this.isBluetoothConnection = z;
        this.mDotsLayout.removeAllViews();
        this.mViewpager.removeAllViews();
        initPortraitGift();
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

    private View viewPagerItem(Context context, int i, List<GiftDownloadItemEntity> list, int i2, int i3) {
        ItemDecoration rVDividerGiftAdapter = new RVDividerGiftAdapter(context, R.color.fq_view_divider_color66);
        RecyclerView recyclerView = (RecyclerView) ((LayoutInflater) context.getSystemService("layout_inflater")).inflate(R.layout.fq_face_gridview, null).findViewById(R.id.chart_face_gv);
        recyclerView.setLayoutManager(new GridLayoutManager(context, i2));
        recyclerView.addItemDecoration(rVDividerGiftAdapter);
        i2 *= i3;
        i3 = i * i2;
        i2 *= i + 1;
        if (i2 > list.size()) {
            i2 = list.size();
        }
        context = new ArrayList(list.subList(i3, i2));
        ((DefaultItemAnimator) recyclerView.getItemAnimator()).setSupportsChangeAnimations(null);
        i = new GiftAdapter(context, this.isBluetoothConnection, this.isVideoCallMode);
        recyclerView.setAdapter(i);
        i.bindToRecyclerView(recyclerView);
        i.setOnItemClickListener(new -$$Lambda$GiftPanelControl$IJhtFi6NZxbAl5nsuCmfBYC6-CY(this, i));
        i.setOnItemLongClickListener(new OnItemLongClickListener() {
            public boolean onItemLongClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
                if (giftDownloadItemEntity == null || giftDownloadItemEntity.isStayTuned != 0) {
                    return true;
                }
                if (GiftPanelControl.this.giftClickListener == 0) {
                    return null;
                }
                GiftPanelControl.this.giftClickListener.onItemLongClick(giftDownloadItemEntity);
                return true;
            }
        });
        return recyclerView;
    }

    public /* synthetic */ void lambda$viewPagerItem$0$GiftPanelControl(GiftAdapter giftAdapter, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) baseQuickAdapter.getItem(i);
        if (giftDownloadItemEntity != null && giftDownloadItemEntity.isStayTuned == null) {
            clearSelectedPosition();
            giftAdapter.setSelectedPosition(i);
            giftAdapter = this.giftClickListener;
            if (giftAdapter != null) {
                giftAdapter.onClick(iArr, giftDownloadItemEntity);
            }
        }
    }

    public void updateThermometerScale(java.lang.String r4, boolean r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r4 = r3.findGiftEntityById(r4);	 Catch:{ Exception -> 0x0040 }
        if (r4 == 0) goto L_0x0040;	 Catch:{ Exception -> 0x0040 }
    L_0x0006:
        if (r5 != 0) goto L_0x000c;	 Catch:{ Exception -> 0x0040 }
    L_0x0008:
        r0 = "0";	 Catch:{ Exception -> 0x0040 }
        r4.currentSendTotalNum = r0;	 Catch:{ Exception -> 0x0040 }
    L_0x000c:
        r4.showThermometer = r5;	 Catch:{ Exception -> 0x0040 }
        r5 = r4.boomModeNum;	 Catch:{ Exception -> 0x0040 }
        r0 = 0;	 Catch:{ Exception -> 0x0040 }
        r5 = com.slzhibo.library.utils.NumberUtils.string2int(r5, r0);	 Catch:{ Exception -> 0x0040 }
        r1 = r4.currentSendTotalNum;	 Catch:{ Exception -> 0x0040 }
        r0 = com.slzhibo.library.utils.NumberUtils.string2int(r1, r0);	 Catch:{ Exception -> 0x0040 }
        r1 = 1;	 Catch:{ Exception -> 0x0040 }
        r0 = r0 + r1;	 Catch:{ Exception -> 0x0040 }
        r2 = java.lang.String.valueOf(r0);	 Catch:{ Exception -> 0x0040 }
        r4.currentSendTotalNum = r2;	 Catch:{ Exception -> 0x0040 }
        if (r0 < r5) goto L_0x003d;	 Catch:{ Exception -> 0x0040 }
    L_0x0025:
        if (r0 != r5) goto L_0x0039;	 Catch:{ Exception -> 0x0040 }
    L_0x0027:
        r5 = java.lang.String.valueOf(r5);	 Catch:{ Exception -> 0x0040 }
        r4.currentSendTotalNum = r5;	 Catch:{ Exception -> 0x0040 }
        r5 = r3.giftClickListener;	 Catch:{ Exception -> 0x0040 }
        if (r5 == 0) goto L_0x003d;	 Catch:{ Exception -> 0x0040 }
    L_0x0031:
        r4.isBoom = r1;	 Catch:{ Exception -> 0x0040 }
        r5 = r3.giftClickListener;	 Catch:{ Exception -> 0x0040 }
        r5.onThermometerBombCallback();	 Catch:{ Exception -> 0x0040 }
        goto L_0x003d;	 Catch:{ Exception -> 0x0040 }
    L_0x0039:
        r5 = "1";	 Catch:{ Exception -> 0x0040 }
        r4.currentSendTotalNum = r5;	 Catch:{ Exception -> 0x0040 }
    L_0x003d:
        r3.notifySingleGift(r4);	 Catch:{ Exception -> 0x0040 }
    L_0x0040:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.gift.giftpanel.GiftPanelControl.updateThermometerScale(java.lang.String, boolean):void");
    }

    public void updateBluetoothConnectionStatus(final boolean z) {
        this.isBluetoothConnection = z;
        List list = this.mViews;
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Observable.fromIterable(this.mViews).flatMap(new Function<View, ObservableSource<GiftAdapter>>() {
                public ObservableSource<GiftAdapter> apply(View view) throws Exception {
                    if (!(view instanceof RecyclerView)) {
                        return null;
                    }
                    GiftAdapter giftAdapter = (GiftAdapter) ((RecyclerView) view).getAdapter();
                    giftAdapter.setBluetoothConnection(z);
                    return Observable.just(giftAdapter);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<GiftAdapter>() {
                public void accept(GiftAdapter giftAdapter) {
                    if (giftAdapter != null) {
                        giftAdapter.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    private int getPagerCount(int i, int i2, int i3) {
        i2 *= i3;
        i3 = i % i2;
        i /= i2;
        return i3 == 0 ? i : i + 1;
    }

    public void setGiftClickListener(GiftClickListener giftClickListener) {
        this.giftClickListener = giftClickListener;
    }

    private void clearSelectedPosition() {
        for (View view : this.mViews) {
            if (view instanceof RecyclerView) {
                Adapter adapter = ((RecyclerView) view).getAdapter();
                if (adapter instanceof GiftAdapter) {
                    ((GiftAdapter) adapter).clearSelectedPosition();
                }
            }
        }
    }

    public GiftDownloadItemEntity findGiftEntityById(String str) {
        List<GiftDownloadItemEntity> list = this.mDatas;
        if (list != null) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                if (TextUtils.equals(giftDownloadItemEntity.markId, str)) {
                    return giftDownloadItemEntity;
                }
            }
        }
        return null;
    }

    public void notifySingleGift(GiftDownloadItemEntity giftDownloadItemEntity) {
        List<View> list = this.mViews;
        if (list != null) {
            for (View view : list) {
                if (view instanceof RecyclerView) {
                    Adapter adapter = ((RecyclerView) view).getAdapter();
                    if (adapter instanceof GiftAdapter) {
                        GiftAdapter giftAdapter = (GiftAdapter) adapter;
                        int indexOf = giftAdapter.getData().indexOf(giftDownloadItemEntity);
                        if (indexOf > -1) {
                            giftAdapter.setData(indexOf, giftDownloadItemEntity);
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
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
