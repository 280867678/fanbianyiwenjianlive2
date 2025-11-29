package com.seven.movie.actress.mvp.ui.fragment;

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
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import butterknife.BindView;
import butterknife.OnClick;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundFrameLayout;
import com.jess.arms.di.component.AppComponent;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItemAdapter;
import com.ogaclejapan.smarttablayout.utils.v4.FragmentPagerItems;
import com.seven.movie.actress.R;
import com.seven.movie.actress.di.component.DaggerActressInfoComponent;
import com.seven.movie.actress.mvp.contract.ActressInfoContract$View;
import com.seven.movie.actress.mvp.model.entity.ActressWorkEvent;
import com.seven.movie.actress.mvp.presenter.ActressInfoPresenter;
import com.seven.movie.actress.mvp.presenter.MostPlayPresenter;
import com.seven.movie.common.base.HLWBaseFragment;
import com.seven.movie.commonres.R$color;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.EventBusHub.ACTRESS;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.actress.bean.PActress;
import org.simple.eventbus.EventBus;

@Route(path = "/actress/ActressInfoFragment")
public class ActressInfoFragment extends HLWBaseFragment<ActressInfoPresenter> implements ActressInfoContract$View {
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

    protected boolean asActivity() {
        return true;
    }

    public void setData(@Nullable Object obj) {
    }

    protected boolean useEnterNewPage() {
        return true;
    }

    public static ActressInfoFragment newInstance() {
        Fragment actressInfoFragment = new ActressInfoFragment();
        actressInfoFragment.setArguments(new Bundle());
        return actressInfoFragment;
    }

    public void setupFragmentComponent(@NonNull AppComponent appComponent) {
        DaggerActressInfoComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    public View initView(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_actress_info, viewGroup, false);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(Values.getInstance().getActressInfo());
    }

    public void initWidget() {
        this.hImageConfig = new HImageConfig(getContext());
        this.hImageConfig.providerPlaceholderAvatar();
        this.rflCollectAvatar.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                ((ActressInfoPresenter) ActressInfoFragment.this.mPresenter).collectActress();
            }
        });
    }

    private void initAVList(PActress pActress) {
        if (this.mMostPlayFragment == null || this.mLatestFragment == null) {
            ARouter instance = ARouter.getInstance();
            String str = RouterHub.ACTRESS_MOST_PLAY;
            this.mMostPlayFragment = (Fragment) instance.build(str).navigation();
            this.mLatestFragment = (Fragment) ARouter.getInstance().build(str).navigation();
            Bundle bundle = new Bundle();
            int id = pActress.getId();
            String str2 = MostPlayPresenter.ARGS_ACTRESS_FEMALE_ID;
            bundle.putInt(str2, id);
            str = MostPlayPresenter.ARGS_ACTRESS_QUERY_TYPE;
            bundle.putInt(str, 1);
            Bundle bundle2 = new Bundle();
            bundle2.putInt(str2, pActress.getId());
            bundle2.putInt(str, 2);
            CharSequence charSequence = "最新更新";
            this.adapter = new FragmentPagerItemAdapter(getChildFragmentManager(), FragmentPagerItems.with(getContext()).add("最多播放", this.mMostPlayFragment.getClass(), bundle).add(charSequence, this.mLatestFragment.getClass(), bundle2).create());
            this.viewpager.setAdapter(this.adapter);
            this.viewpager.addOnPageChangeListener(new OnPageChangeListener() {
                public void onPageScrollStateChanged(int i) {
                }

                public void onPageScrolled(int i, float f, int i2) {
                }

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
        EventBus eventBus = EventBus.getDefault();
        str2 = ACTRESS.REFRESH_INTRO_LIST;
        eventBus.post(actressWorkEvent, str2);
        actressWorkEvent = new ActressWorkEvent();
        actressWorkEvent.setActressId(pActress.getId());
        actressWorkEvent.setWorkType(2);
        EventBus.getDefault().post(actressWorkEvent, str2);
        this.tvMostPlay.setSelected(true);
        this.tvLatest.setSelected(false);
    }

    private void selectedPage1(boolean z) {
        if (z) {
            this.tvMostPlay.setSelected(true);
            this.vUnderline1.setVisibility(0);
            return;
        }
        this.tvMostPlay.setSelected(false);
        this.vUnderline1.setVisibility(4);
    }

    private void selectedPage2(boolean z) {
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
        view = view.getId();
        if (view == R.id.tv_most_play) {
            this.viewpager.setCurrentItem(0);
        } else if (view == R.id.tv_latest) {
            this.viewpager.setCurrentItem(1);
        }
    }

    public void showAVIntro(PActress pActress) {
        if (pActress != null) {
            this.hImageConfig.loadImg(this.ivHead, pActress.getHeadImg(), true);
            TextView textView = this.tvWorks;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("所有作品(");
            stringBuilder.append(pActress.getVodNum());
            stringBuilder.append(")");
            textView.setText(stringBuilder.toString());
            this.tvName.setText(StringUtils.valueOrEmpty(pActress.getName()));
            textView = this.tvBirth;
            stringBuilder = new StringBuilder();
            stringBuilder.append("出身年份：");
            stringBuilder.append(StringUtils.valueOrEmpty(pActress.getYearBirth()));
            textView.setText(stringBuilder.toString());
            textView = this.tvCup;
            stringBuilder = new StringBuilder();
            stringBuilder.append("罩杯：");
            stringBuilder.append(StringUtils.valueOrEmpty(pActress.getCup()));
            textView.setText(stringBuilder.toString());
            setCollect(pActress.isIsLike());
            initAVList(pActress);
        }
    }

    public void collected() {
        this.rflCollectAvatar.setCornerBackgroundColor(getResources().getColor(R$color.theme));
        this.tvCollect.setTextColor(getResources().getColor(R$color.public_white));
        this.tvCollect.setText("已收藏");
    }

    public void cancelCollect() {
        this.rflCollectAvatar.setCornerBackgroundColor(0);
        this.tvCollect.setTextColor(getResources().getColor(R$color.theme));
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
