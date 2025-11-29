package com.seven.movie.actress.mvp.p059ui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.base.BaseFragment;
import com.jess.arms.p047di.component.AppComponent;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.p052v4.FragmentPagerItems;
import com.seven.movie.actress.C3635R;
import com.seven.movie.actress.mvp.contract.ActressInfoContract;
import com.seven.movie.actress.mvp.model.entity.ActressWorkEvent;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import com.seven.movie.actress.p058di.component.DaggerActressInfoComponent;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.C4054R;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import org.simple.eventbus.EventBus;

@Route(path = RouterHub.ACTRESS_ACTRESS_INFO)
/* renamed from: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment */
/* loaded from: classes8.dex */
public class ActressInfoFragment extends HLWBaseFragment<ActressInfoPresenter> implements ActressInfoContract.View {
    private FragmentPagerItemAdapter adapter;
    private HImageConfig hImageConfig;
    @BindView(2131427690)
    ImageView ivHead;
    Fragment mLatestFragment;
    private Fragment mMostPlayFragment;
    @BindView(2131428015)
    RoundFrameLayout rflCollectAvatar;
    @BindView(2131428274)
    TextView tvBirth;
    @BindView(2131428271)
    TextView tvCollect;
    @BindView(2131428290)
    TextView tvCup;
    @BindView(2131428344)
    TextView tvLatest;
    @BindView(2131428359)
    TextView tvMostPlay;
    @BindView(2131428363)
    TextView tvName;
    @BindView(2131428465)
    TextView tvWorks;
    @BindView(2131428480)
    View vUnderline1;
    @BindView(2131428481)
    View vUnderline2;
    @BindView(2131428499)
    ViewPager viewpager;

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean asActivity() {
        return true;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setData(@Nullable Object obj) {
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment
    protected boolean useEnterNewPage() {
        return true;
    }

    public static ActressInfoFragment newInstance() {
        ActressInfoFragment actressInfoFragment = new ActressInfoFragment();
        actressInfoFragment.setArguments(new Bundle());
        return actressInfoFragment;
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.jess.arms.base.delegate.IFragment
    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(C3635R.C3642layout.fragment_actress_info, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseFragment
    public void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(Values.getInstance().getActressInfo());
    }

    @Override // com.seven.movie.common.base.HLWBaseFragment, com.jess.arms.base.BaseFragment, com.jess.arms.base.delegate.IFragment
    public void initWidget() {
        this.hImageConfig = new HImageConfig(getContext());
        this.hImageConfig.providerPlaceholderAvatar();
        this.rflCollectAvatar.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ((ActressInfoPresenter) ((BaseFragment) ActressInfoFragment.this).mPresenter).collectActress();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void initAVList(PActress pActress) {
        if (this.mMostPlayFragment == null || this.mLatestFragment == null) {
            this.mMostPlayFragment = (Fragment) ARouter.getInstance().build(RouterHub.ACTRESS_MOST_PLAY).navigation();
            this.mLatestFragment = (Fragment) ARouter.getInstance().build(RouterHub.ACTRESS_MOST_PLAY).navigation();
            Bundle bundle = new Bundle();
            bundle.putInt(MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID, pActress.getId());
            bundle.putInt(MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE, 1);
            Bundle bundle2 = new Bundle();
            bundle2.putInt(MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID, pActress.getId());
            bundle2.putInt(MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE, 2);
            this.adapter = new FragmentPagerItemAdapter(getChildFragmentManager(), FragmentPagerItems.with(getContext()).add((CharSequence) "最多播放", (Class<? extends Fragment>) this.mMostPlayFragment.getClass(), bundle).add((CharSequence) "最新更新", (Class<? extends Fragment>) this.mLatestFragment.getClass(), bundle2).create());
            this.viewpager.setAdapter(this.adapter);
            this.viewpager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.actress.mvp.ui.fragment.ActressInfoFragment.2
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    if (i == 0) {
                        ActressInfoFragment.this.selectedPage1(true);
                        ActressInfoFragment.this.selectedPage2(false);
                        return;
                    }
                    ActressInfoFragment.this.selectedPage1(false);
                    ActressInfoFragment.this.selectedPage2(true);
                }
            });
            this.tvMostPlay.setSelected(true);
            this.tvLatest.setSelected(false);
            return;
        }
        ActressWorkEvent actressWorkEvent = new ActressWorkEvent();
        actressWorkEvent.setActressId(pActress.getId());
        actressWorkEvent.setWorkType(1);
        EventBus.getDefault().post(actressWorkEvent, EventBusHub.ACTRESS.REFRESH_INTRO_LIST);
        ActressWorkEvent actressWorkEvent2 = new ActressWorkEvent();
        actressWorkEvent2.setActressId(pActress.getId());
        actressWorkEvent2.setWorkType(2);
        EventBus.getDefault().post(actressWorkEvent2, EventBusHub.ACTRESS.REFRESH_INTRO_LIST);
        this.tvMostPlay.setSelected(true);
        this.tvLatest.setSelected(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectedPage1(boolean z) {
        if (z) {
            this.tvMostPlay.setSelected(true);
            this.vUnderline1.setVisibility(0);
            return;
        }
        this.tvMostPlay.setSelected(false);
        this.vUnderline1.setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectedPage2(boolean z) {
        if (z) {
            this.tvLatest.setSelected(true);
            this.vUnderline2.setVisibility(0);
            return;
        }
        this.tvLatest.setSelected(false);
        this.vUnderline2.setVisibility(4);
    }

    @OnClick({2131428359, 2131428344})
    public void onClick(View view) {
        int id = view.getId();
        if (id == C3635R.C3640id.tv_most_play) {
            this.viewpager.setCurrentItem(0);
        } else if (id == C3635R.C3640id.tv_latest) {
            this.viewpager.setCurrentItem(1);
        }
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoContract.View
    public void showAVIntro(PActress pActress) {
        if (pActress != null) {
            this.hImageConfig.loadImg(this.ivHead, pActress.getHeadImg(), true);
            TextView textView = this.tvWorks;
            textView.setText("所有作品(" + pActress.getVodNum() + ")");
            this.tvName.setText(StringUtils.valueOrEmpty(pActress.getName()));
            TextView textView2 = this.tvBirth;
            textView2.setText("出身年份：" + StringUtils.valueOrEmpty(pActress.getYearBirth()));
            TextView textView3 = this.tvCup;
            textView3.setText("罩杯：" + StringUtils.valueOrEmpty(pActress.getCup()));
            setCollect(pActress.isIsLike());
            initAVList(pActress);
        }
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoContract.View
    public void collected() {
        this.rflCollectAvatar.setCornerBackgroundColor(getResources().getColor(C4054R.C4057color.theme));
        this.tvCollect.setTextColor(getResources().getColor(C4054R.C4057color.public_white));
        this.tvCollect.setText("已收藏");
    }

    @Override // com.seven.movie.actress.mvp.contract.ActressInfoContract.View
    public void cancelCollect() {
        this.rflCollectAvatar.setCornerBackgroundColor(0);
        this.tvCollect.setTextColor(getResources().getColor(C4054R.C4057color.theme));
        this.tvCollect.setText("收藏");
    }

    public void setCollect(boolean z) {
        if (z) {
            collected();
        } else {
            cancelCollect();
        }
    }
}
