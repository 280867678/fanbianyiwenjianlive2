package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Intent;
import android.support.p002v4.app.Fragment;
import android.view.View;
import android.widget.TextView;
import com.luck.picture.lib.widget.PreviewViewPager;
import com.one.tomato.R$id;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.papa.adapter.PaPaTabAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.PagerSlidingTabUtil;
import com.one.tomato.widget.PagerSlidingTabStrip;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralActivity */
/* compiled from: PeripheralActivity.kt */
public final class PeripheralActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    private HashMap _$_findViewCache;
    private PaPaTabAdapter fragmentAdapter;
    private PeripheralHomeFragment hotFragment;
    private PeripheralHomeFragment newFragment;
    private List<Fragment> tabFragment = new ArrayList();
    private final List<String> tabString = CollectionsKt__CollectionsKt.mutableListOf(AppUtil.getString(R.string.post_comment_last), AppUtil.getString(R.string.post_comment_hot));

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_peripheral;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setText(AppUtil.getString(R.string.my_collect_title));
        }
        TextView rightTV2 = getRightTV();
        if (rightTV2 != null) {
            rightTV2.setVisibility(0);
        }
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(AppUtil.getString(R.string.post_home_peri));
        }
        TextView rightTV3 = getRightTV();
        if (rightTV3 != null) {
            rightTV3.setOnClickListener(new PeripheralActivity$initView$1(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_choose_area);
        if (textView != null) {
            textView.setOnClickListener(new PeripheralActivity$initView$2(this));
        }
        this.newFragment = PeripheralHomeFragment.Companion.getInstance("peri_new");
        this.hotFragment = PeripheralHomeFragment.Companion.getInstance("peri_hot");
        List<Fragment> list = this.tabFragment;
        PeripheralHomeFragment peripheralHomeFragment = this.newFragment;
        if (peripheralHomeFragment != null) {
            list.add(peripheralHomeFragment);
            List<Fragment> list2 = this.tabFragment;
            PeripheralHomeFragment peripheralHomeFragment2 = this.hotFragment;
            if (peripheralHomeFragment2 != null) {
                list2.add(peripheralHomeFragment2);
                this.fragmentAdapter = new PaPaTabAdapter(getSupportFragmentManager(), this.tabFragment, this.tabString);
                PreviewViewPager previewViewPager = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(previewViewPager, "viewpager");
                previewViewPager.setAdapter(this.fragmentAdapter);
                PreviewViewPager previewViewPager2 = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(previewViewPager2, "viewpager");
                previewViewPager2.setOffscreenPageLimit(this.tabFragment.size());
                PreviewViewPager previewViewPager3 = (PreviewViewPager) _$_findCachedViewById(R$id.viewpager);
                Intrinsics.checkExpressionValueIsNotNull(previewViewPager3, "viewpager");
                previewViewPager3.setCurrentItem(0);
                ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setViewPager((PreviewViewPager) _$_findCachedViewById(R$id.viewpager));
                PagerSlidingTabUtil.setAllTabsValue(getMContext(), (PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout), false, true);
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 111 && intent != null) {
            String stringExtra = intent.getStringExtra("city_name");
            intent.getStringExtra("city_code");
            if (stringExtra != null) {
                TextView textView = (TextView) _$_findCachedViewById(R$id.text_choose_area);
                if (textView != null) {
                    textView.setText(stringExtra);
                }
                PeripheralHomeFragment peripheralHomeFragment = this.newFragment;
                if (peripheralHomeFragment != null) {
                    peripheralHomeFragment.updateCity(stringExtra);
                }
                PeripheralHomeFragment peripheralHomeFragment2 = this.hotFragment;
                if (peripheralHomeFragment2 != null) {
                    peripheralHomeFragment2.updateCity(stringExtra);
                }
            }
        }
    }
}
