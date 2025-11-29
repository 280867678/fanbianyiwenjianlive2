package com.seven.movie.user.mvp.p113ui.activity;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.base.BaseActivity;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.provider.PayTabProvider;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.user.C5749R;
import com.seven.movie.user.mvp.contract.MessageNewContract;
import com.seven.movie.user.mvp.p113ui.fragment.FeedBackFragment;
import com.seven.movie.user.mvp.p113ui.fragment.SystemMessageFragment;
import com.seven.movie.user.mvp.p113ui.fragment.UserMessageFrament;
import com.seven.movie.user.mvp.presenter.MessageNewPresenter;
import com.seven.movie.user.p112di.component.DaggerMessageNewComponent;
import java.util.ArrayList;
import java.util.List;

@Route(path = RouterHub.USER_MESSAGE)
/* renamed from: com.seven.movie.user.mvp.ui.activity.MessageNewActivity */
/* loaded from: classes6.dex */
public class MessageNewActivity extends HLWBaseActivity<MessageNewPresenter> implements MessageNewContract.View {
    public static final int FEEDBACK_MESSAGE = 2;
    public static final int SYSTEM_MESSAGE = 1;
    public static final int USER_MESSAGE = 0;
    private FeedBackFragment mFeedBackFragment;
    private List<Fragment> mFragmentList;
    private SystemMessageFragment mSystemMessageFragment;
    private UserMessageFrament mUserMessageFrament;
    private String[] titles = {"用户消息", "系统消息", "客户反馈"};
    @BindView(2131428926)
    ViewPager viewpagerCollection;
    @BindView(2131428927)
    SmartTabLayout viewpagertab;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMessageNewComponent.builder().appComponent(appComponent).view(this).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C5749R.C5756layout.activity_message_new;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("我的消息", "");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        StartActivityUtils.feedbackDetail();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        initView();
    }

    public void initView() {
        this.mUserMessageFrament = new UserMessageFrament();
        this.mSystemMessageFragment = new SystemMessageFragment();
        this.mFeedBackFragment = new FeedBackFragment();
        this.mFragmentList = new ArrayList();
        this.mFragmentList.add(this.mUserMessageFrament);
        this.mFragmentList.add(this.mSystemMessageFragment);
        this.mFragmentList.add(this.mFeedBackFragment);
        this.viewpagertab.setCustomTabView(new PayTabProvider());
        this.viewpagerCollection.setAdapter(new HistoryFragmentAdapter(getSupportFragmentManager(), this.mFragmentList, this.titles));
        this.viewpagerCollection.setOffscreenPageLimit(3);
        this.viewpagertab.setViewPager(this.viewpagerCollection);
        this.viewpagertab.setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.user.mvp.ui.activity.MessageNewActivity.1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                ((MessageNewPresenter) ((BaseActivity) MessageNewActivity.this).mPresenter).updateRightTitle(i);
                ((MessageNewPresenter) ((BaseActivity) MessageNewActivity.this).mPresenter).initFragmentRequst(i);
            }
        });
        int i = 0;
        this.viewpagertab.getTabAt(0).findViewById(C5749R.C5754id.v_point).setVisibility(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(6).getCount() > 0 ? 0 : 8);
        this.viewpagertab.getTabAt(1).findViewById(C5749R.C5754id.v_point).setVisibility(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(4).getCount() > 0 ? 0 : 8);
        View findViewById = this.viewpagertab.getTabAt(2).findViewById(C5749R.C5754id.v_point);
        if (((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(5).getCount() <= 0) {
            i = 8;
        }
        findViewById.setVisibility(i);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void showUserMessagePoint(boolean z) {
        int i = 0;
        View findViewById = this.viewpagertab.getTabAt(0).findViewById(C5749R.C5754id.v_point);
        if (!z) {
            i = 8;
        }
        findViewById.setVisibility(i);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void updateRightTitle(String str) {
        this.mTitleBarView.updateRightTxt(str);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void systemMessageRequest() {
        this.mSystemMessageFragment.firstRequest();
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void feedBackRequest() {
        this.mFeedBackFragment.firstRequest();
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void showSystemMessagePoint(boolean z) {
        this.viewpagertab.getTabAt(1).findViewById(C5749R.C5754id.v_point).setVisibility(z ? 0 : 8);
    }

    @Override // com.seven.movie.user.mvp.contract.MessageNewContract.View
    public void showFeedBackMessagePoint(boolean z) {
        this.viewpagertab.getTabAt(2).findViewById(C5749R.C5754id.v_point).setVisibility(z ? 0 : 8);
    }
}
