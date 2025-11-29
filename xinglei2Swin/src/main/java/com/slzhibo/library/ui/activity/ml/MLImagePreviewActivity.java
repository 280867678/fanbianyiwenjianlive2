package com.slzhibo.library.ui.activity.ml;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager.widget.ViewPager.OnPageChangeListener;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.base.BaseFragment;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.model.HJProductContentEntity;
import com.slzhibo.library.ui.adapter.MLPreviewPagerAdapter;
import com.slzhibo.library.ui.fragment.ml.MLImagePreviewFragment;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar;
import com.slzhibo.library.ui.view.widget.titlebar.BGATitleBar.Delegate;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MLImagePreviewActivity extends BaseActivity {
    private ArrayList<HJProductContentEntity> mItems = new ArrayList();
    private MLPreviewPagerAdapter previewPagerAdapter;
    private int selectedIndex = 0;
    private BGATitleBar titleBar;
    private ViewPager viewPager;

    protected BasePresenter createPresenter() {
        return null;
    }

    public void initImmersionBar() {
        super.initImmersionBar();
        this.mImmersionBar.statusBarDarkFont(false).init();
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_image_preview;
    }

    public void initView(Bundle bundle) {
        this.mItems = getIntent().getParcelableArrayListExtra(ConstantUtils.RESULT_ITEM);
        this.selectedIndex = getIntent().getIntExtra(ConstantUtils.RESULT_FLAG, 0);
        this.titleBar = (BGATitleBar) findViewById(R.id.tb_prepare_title_bar);
        this.viewPager = (ViewPager) findViewById(R.id.pager);
        this.titleBar.setLeftDrawable(R.drawable.fq_ic_title_back_white);
        findViewById(R.id.tv_index).setVisibility(4);
        if (this.mItems != null) {
            this.previewPagerAdapter = new MLPreviewPagerAdapter(getFragmentList(), getSupportFragmentManager());
            this.viewPager.setAdapter(this.previewPagerAdapter);
            this.viewPager.setOffscreenPageLimit(this.mItems.size());
            this.viewPager.setCurrentItem(this.selectedIndex, false);
            this.titleBar.setTitleText(getPreviewTitle(this.selectedIndex));
        }
    }

    public void initListener() {
        super.initListener();
        this.titleBar.setDelegate(new Delegate() {
            public void onClickRightCtv() {
            }

            public void onClickRightSecondaryCtv() {
            }

            public void onClickTitleCtv() {
            }

            public void onClickLeftCtv() {
                MLImagePreviewActivity.this.onBackPressed();
            }
        });
        this.viewPager.addOnPageChangeListener(new OnPageChangeListener() {
            public void onPageScrollStateChanged(int i) {
            }

            public void onPageScrolled(int i, float f, int i2) {
            }

            public void onPageSelected(int i) {
                MLImagePreviewActivity.this.titleBar.setTitleText(MLImagePreviewActivity.this.getPreviewTitle(i));
            }
        });
    }

    private List<BaseFragment> getFragmentList() {
        List<BaseFragment> arrayList = new ArrayList();
        ArrayList arrayList2 = this.mItems;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(MLImagePreviewFragment.newInstance((HJProductContentEntity) it.next()));
            }
        }
        return arrayList;
    }

    private String getPreviewTitle(int i) {
        i++;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(i);
        stringBuilder.append("/");
        stringBuilder.append(getFragmentList().size());
        return stringBuilder.toString();
    }
}
