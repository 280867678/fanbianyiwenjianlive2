package com.seven.movie.cachemovie.mvp.ui.activity;

import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import butterknife.BindView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.ArmsUtils;
import com.seven.movie.cachemovie.R;
import com.seven.movie.cachemovie.di.component.DaggerMyCacheComponent;
import com.seven.movie.cachemovie.di.module.MyCacheModule;
import com.seven.movie.cachemovie.mvp.contract.MyCacheContract$View;
import com.seven.movie.cachemovie.mvp.presenter.MyCachePresenter;
import com.seven.movie.cachemovie.mvp.ui.adapter.MyCacheFragmentAdapter;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadedFragment;
import com.seven.movie.cachemovie.mvp.ui.fragment.DownloadingFragment;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.common.utils.ShowToast;
import com.seven.movie.commonres.widget.TitleTheme;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import java.util.ArrayList;
import org.simple.eventbus.Subscriber;

@Route(path = "/cache/MyCacheActivity")
public class MyCacheActivity extends HLWBaseActivity<MyCachePresenter> implements MyCacheContract$View {
    private DownloadedFragment downloadedFragment;
    private DownloadingFragment downloadingFragment;
    private boolean isEdit = false;
    private boolean isInitFragment = false;
    private ArrayList<Fragment> mFragments = new ArrayList();
    public int position = 0;
    @BindView(2131428095)
    SmartTabLayout slUserCache;
    private String[] titles = new String[]{"正在缓存", "已缓存"};
    @BindView(2131428353)
    TextView tvSpaceText;
    @BindView(2131428430)
    ViewPager vpUserCache;

    protected int providerPageId() {
        return 9;
    }

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
        DaggerMyCacheComponent.builder().appComponent(appComponent).myCacheModule(new MyCacheModule(this)).build().inject(this);
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt(ArmsUtils.getString(this, R.string.user_my_cache), "编辑");
        this.mTitleBarView.chooseWhiteTheme();
        ShowToast.disableShowTip();
    }

    public void initWidget() {
        super.initWidget();
    }

    protected int getLayoutId() {
        return R.layout.activity_my_cache;
    }

    public void initCacheView(boolean z) {
        this.isInitFragment = true;
        this.downloadingFragment = new DownloadingFragment();
        this.downloadedFragment = new DownloadedFragment();
        this.mFragments.add(this.downloadingFragment);
        this.mFragments.add(this.downloadedFragment);
        getViewPager().setAdapter(new MyCacheFragmentAdapter(getSupportFragmentManager(), this.mFragments, this.titles));
        getTabLayout().setViewPager(getViewPager());
        setTable();
        setCurrentPage(z);
    }

    public void onRightTitleClick() {
        if (this.isInitFragment && !initNodataStatus()) {
            this.isEdit ^= 1;
            setStatus(this.isEdit);
        }
    }

    public void setTable() {
        getTabLayout().setOnPageChangeListener(new MyCacheActivity$1(this));
    }

    public void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            getTitleBar().updateRightTxt("取消");
        } else {
            getTitleBar().updateRightTxt("编辑");
        }
        if (this.position) {
            this.downloadedFragment.setData(Boolean.valueOf(this.isEdit));
        } else {
            this.downloadingFragment.setData(Boolean.valueOf(this.isEdit));
        }
    }

    public boolean initNodataStatus() {
        DownloadedFragment downloadedFragment = this.downloadedFragment;
        if (downloadedFragment != null) {
            DownloadingFragment downloadingFragment = this.downloadingFragment;
            if (downloadingFragment != null) {
                if (this.position == 0) {
                    if (downloadingFragment.getDataSize() == 0) {
                        return true;
                    }
                } else if (downloadedFragment.getDataSize() == 0) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public SmartTabLayout getTabLayout() {
        return this.slUserCache;
    }

    public ViewPager getViewPager() {
        return this.vpUserCache;
    }

    public TitleTheme getTitleBar() {
        return this.mTitleBarView;
    }

    public void setCurrentPage(int i) {
        this.vpUserCache.setCurrentItem(i);
    }

    public void showSDCardSpace(String str, String str2) {
        if (str.equals("-1")) {
            this.tvSpaceText.setText("正在计算缓存使用量...");
            return;
        }
        if (this.tvSpaceText != null) {
            if (StringUtils.isNotEmpty(str2)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("缓存占用 ");
                stringBuilder.append(str);
                stringBuilder.append("/ 系统剩余空间 ");
                stringBuilder.append(str2);
                str = stringBuilder.toString();
            }
            this.tvSpaceText.setText(str);
        }
    }

    @Subscriber(tag = "title_edit_change")
    public void setTitleEditState(int i) {
        if (this.position == i) {
            if (initNodataStatus() != 0) {
                setStatus(0);
            }
            this.mTitleBarView.updateRightTxtColor(initNodataStatus() ? R.color.text_9f : R.color.black);
        }
    }

    protected void onDestroy() {
        super.onDestroy();
        ShowToast.enableShowTip();
    }
}
