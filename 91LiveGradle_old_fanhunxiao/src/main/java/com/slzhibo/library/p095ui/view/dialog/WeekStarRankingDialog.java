package com.slzhibo.library.p095ui.view.dialog;

import android.content.Context;
import android.os.Bundle;
import android.support.p002v4.content.ContextCompat;
import android.support.p002v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$drawable;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.GiftDownloadItemEntity;
import com.slzhibo.library.model.GiftItemEntity;
import com.slzhibo.library.p095ui.adapter.GiftTagAdapter;
import com.slzhibo.library.p095ui.fragment.RankingWeekStarLiveFragment;
import com.slzhibo.library.p095ui.interfaces.OnUserCardCallback;
import com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment;
import com.slzhibo.library.p095ui.view.widget.magicindicator.MagicIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.ViewPagerHelper;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.CommonNavigator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerIndicator;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.IPagerTitleView;
import com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.StringUtils;
import java.util.ArrayList;
import java.util.List;
import p114io.reactivex.Observable;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.Observer;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.view.dialog.WeekStarRankingDialog */
public class WeekStarRankingDialog extends BaseBottomDialogFragment {
    private AnchorEntity anchorItemEntity;
    private CommonNavigator commonNavigator;
    private CommonNavigatorAdapter commonNavigatorAdapter;
    private List<BaseFragment> fragmentList = new ArrayList();
    private List<GiftDownloadItemEntity> labelList = new ArrayList();
    private ViewPager mViewPager;
    private MagicIndicator magicIndicator;
    private GiftTagAdapter menuTagAdapter;
    private OnUserCardCallback onUserCardCallback = null;

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return 0.56d;
    }

    public static WeekStarRankingDialog newInstance(AnchorEntity anchorEntity, OnUserCardCallback onUserCardCallback2) {
        Bundle bundle = new Bundle();
        WeekStarRankingDialog weekStarRankingDialog = new WeekStarRankingDialog();
        weekStarRankingDialog.setArguments(bundle);
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        weekStarRankingDialog.setOnUserCardCallback(onUserCardCallback2);
        return weekStarRankingDialog;
    }

    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseRxDialogFragment
    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorItemEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return R$layout.fq_dialog_week_star_ranking;
    }

    /* access modifiers changed from: protected */
    @Override // com.slzhibo.library.p095ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.magicIndicator = (MagicIndicator) view.findViewById(R$id.magic_indicator_rank);
        this.mViewPager = (ViewPager) view.findViewById(R$id.view_pager_rank);
        initViewPager(this.magicIndicator, this.mViewPager);
        sendRequest();
    }

    public void setOnUserCardCallback(OnUserCardCallback onUserCardCallback2) {
        this.onUserCardCallback = onUserCardCallback2;
    }

    private void sendRequest() {
        ApiRetrofit.getInstance().getApiService().getStarGifListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<GiftDownloadItemEntity>>(this) {
            /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39723 */
        }).flatMap(new Function<List<GiftDownloadItemEntity>, ObservableSource<List<GiftDownloadItemEntity>>>() {
            /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39712 */

            public ObservableSource<List<GiftDownloadItemEntity>> apply(List<GiftDownloadItemEntity> list) throws Exception {
                return Observable.just(AppUtils.formatWeekStarGiftList(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, list));
            }
        }).subscribeOn(Schedulers.m3306io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new Observer<List<GiftDownloadItemEntity>>() {
            /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39701 */

            @Override // p114io.reactivex.Observer
            public void onComplete() {
            }

            @Override // p114io.reactivex.Observer
            public void onError(Throwable th) {
            }

            @Override // p114io.reactivex.Observer
            public void onSubscribe(Disposable disposable) {
            }

            public void onNext(List<GiftDownloadItemEntity> list) {
                WeekStarRankingDialog.this.initFragmentLabelList(list);
                WeekStarRankingDialog.this.notifyDataSetChangedViewPager();
            }
        });
    }

    private void initViewPager(MagicIndicator magicIndicator2, final ViewPager viewPager) {
        this.menuTagAdapter = new GiftTagAdapter(this.fragmentList, this.labelList, getChildFragmentManager());
        this.commonNavigator = new CommonNavigator(this.mContext);
        this.commonNavigatorAdapter = new CommonNavigatorAdapter() {
            /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39734 */

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerIndicator getIndicator(Context context) {
                return null;
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public int getCount() {
                if (WeekStarRankingDialog.this.fragmentList == null) {
                    return 0;
                }
                return WeekStarRankingDialog.this.fragmentList.size();
            }

            @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.abs.CommonNavigatorAdapter
            public IPagerTitleView getTitleView(Context context, final int i) {
                GiftDownloadItemEntity giftDownloadItemEntity = (GiftDownloadItemEntity) WeekStarRankingDialog.this.labelList.get(i);
                if (giftDownloadItemEntity == null) {
                    return null;
                }
                CommonPagerTitleView commonPagerTitleView = new CommonPagerTitleView(context);
                final View inflate = LayoutInflater.from(context).inflate(R$layout.fq_layout_gift_tab_label_view, (ViewGroup) null);
                final TextView textView = (TextView) inflate.findViewById(R$id.tv_gift_name);
                textView.setText(StringUtils.formatStrLen(giftDownloadItemEntity.name, 3));
                GlideUtils.loadImage(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, (ImageView) inflate.findViewById(R$id.iv_gift_img), giftDownloadItemEntity.imgurl, R$drawable.fq_ic_gift_default);
                commonPagerTitleView.setContentView(inflate);
                commonPagerTitleView.setOnPagerTitleChangeListener(new CommonPagerTitleView.OnPagerTitleChangeListener() {
                    /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39734.C39741 */

                    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener
                    public void onEnter(int i, int i2, float f, boolean z) {
                    }

                    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener
                    public void onLeave(int i, int i2, float f, boolean z) {
                    }

                    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener
                    public void onSelected(int i, int i2) {
                        textView.setTextColor(ContextCompat.getColor(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, R$color.fq_tab_menu_text_select_color));
                        inflate.setBackgroundColor(ContextCompat.getColor(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, R$color.fq_week_star_gift_tab_selected));
                    }

                    @Override // com.slzhibo.library.p095ui.view.widget.magicindicator.buildins.commonnavigator.titles.CommonPagerTitleView.OnPagerTitleChangeListener
                    public void onDeselected(int i, int i2) {
                        textView.setTextColor(ContextCompat.getColor(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, R$color.fq_text_black));
                        inflate.setBackgroundColor(ContextCompat.getColor(((BaseRxDialogFragment) WeekStarRankingDialog.this).mContext, R$color.fq_week_star_gift_tab_normal));
                    }
                });
                commonPagerTitleView.setOnClickListener(new View.OnClickListener() {
                    /* class com.slzhibo.library.p095ui.view.dialog.WeekStarRankingDialog.C39734.View$OnClickListenerC39752 */

                    public void onClick(View view) {
                        viewPager.setCurrentItem(i);
                    }
                });
                return commonPagerTitleView;
            }
        };
        this.commonNavigator.setAdapter(this.commonNavigatorAdapter);
        magicIndicator2.setNavigator(this.commonNavigator);
        ViewPagerHelper.bind(magicIndicator2, viewPager);
        viewPager.setAdapter(this.menuTagAdapter);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void initFragmentLabelList(List<GiftDownloadItemEntity> list) {
        List<BaseFragment> list2 = this.fragmentList;
        if (list2 != null) {
            list2.clear();
        }
        List<GiftDownloadItemEntity> list3 = this.labelList;
        if (list3 != null) {
            list3.clear();
        }
        if (list != null && list.size() > 0) {
            for (GiftDownloadItemEntity giftDownloadItemEntity : list) {
                addFragment(RankingWeekStarLiveFragment.newInstance(this.anchorItemEntity, giftDownloadItemEntity.markId, this.onUserCardCallback), giftDownloadItemEntity.name, giftDownloadItemEntity.imgurl);
            }
        }
    }

    private void addFragment(BaseFragment baseFragment, String str, String str2) {
        if (this.fragmentList == null) {
            this.fragmentList = new ArrayList();
        }
        if (this.labelList == null) {
            this.labelList = new ArrayList();
        }
        if (baseFragment != null && !baseFragment.isAdded()) {
            this.fragmentList.add(baseFragment);
            GiftItemEntity giftItemEntity = new GiftItemEntity();
            giftItemEntity.name = str;
            giftItemEntity.imgurl = str2;
            this.labelList.add(giftItemEntity);
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private void notifyDataSetChangedViewPager() {
        this.commonNavigatorAdapter.notifyDataSetChanged();
        this.menuTagAdapter.notifyDataSetChanged();
        this.mViewPager.setOffscreenPageLimit(this.fragmentList.size());
        this.mViewPager.setCurrentItem(0, false);
    }
}
