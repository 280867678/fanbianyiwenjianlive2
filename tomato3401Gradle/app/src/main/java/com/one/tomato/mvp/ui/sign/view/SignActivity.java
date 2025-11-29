package com.one.tomato.mvp.ui.sign.view;

import android.content.Context;
import android.content.Intent;
import android.support.v4.view.ViewPager;
import android.view.View;
import android.widget.ImageView;
import com.broccoli.bh.R;
import com.one.tomato.R$id;
import com.one.tomato.adapter.TabFragmentAdapter;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.ImmersionBarUtil;
import com.one.tomato.utils.PreferencesUtil;
import com.one.tomato.widget.PagerSlidingTabStrip;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SignActivity.kt */
/* loaded from: classes3.dex */
public final class SignActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private SignUpFragment upFragment;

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
        return R.layout.activity_sign;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
    }

    /* compiled from: SignActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context, int i) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, SignActivity.class);
            intent.putExtra("position", i);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        ImmersionBarUtil.init(this, (int) R.id.cl_title);
        Intent intent = getIntent();
        Intrinsics.checkExpressionValueIsNotNull(intent, "intent");
        int i = intent.getExtras().getInt("position");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        TabFragmentAdapter tabFragmentAdapter = new TabFragmentAdapter(getSupportFragmentManager(), arrayList2, arrayList);
        ((ViewPager) _$_findCachedViewById(R$id.viewpager)).setAdapter(tabFragmentAdapter);
        arrayList.add(AppUtil.getString(R.string.post_home_qiandao));
        arrayList2.add(SignDayFragment.Companion.getInstance(i == 0));
        if (PreferencesUtil.getInstance().getBoolean("sing_up")) {
            arrayList.add(AppUtil.getString(R.string.sign_up));
            this.upFragment = SignUpFragment.Companion.getInstance(i == 1);
            SignUpFragment signUpFragment = this.upFragment;
            if (signUpFragment != null) {
                arrayList2.add(signUpFragment);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
        tabFragmentAdapter.notifyDataSetChanged();
        ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setViewPager((ViewPager) _$_findCachedViewById(R$id.viewpager));
        ((ViewPager) _$_findCachedViewById(R$id.viewpager)).setOffscreenPageLimit(arrayList2.size());
        ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setTextColor(getResources().getColor(R.color.white));
        ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setSelectedTextColor(getResources().getColor(R.color.white));
        if (PreferencesUtil.getInstance().getBoolean("sing_up")) {
            PagerSlidingTabStrip tab_layout = (PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout);
            Intrinsics.checkExpressionValueIsNotNull(tab_layout, "tab_layout");
            tab_layout.setIndicatorColor(getResources().getColor(R.color.white));
            ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setCustomIndicatorWith(true, 20);
        } else {
            PagerSlidingTabStrip tab_layout2 = (PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout);
            Intrinsics.checkExpressionValueIsNotNull(tab_layout2, "tab_layout");
            tab_layout2.setIndicatorColor(getResources().getColor(R.color.transparent));
        }
        ((ViewPager) _$_findCachedViewById(R$id.viewpager)).setCurrentItem(i, false);
        ((ImageView) _$_findCachedViewById(R$id.back)).setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.sign.view.SignActivity$initView$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SignActivity.this.onBackPressed();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        SignUpFragment signUpFragment = this.upFragment;
        if (signUpFragment == null) {
            return;
        }
        if (signUpFragment == null) {
            Intrinsics.throwNpe();
            throw null;
        } else if (signUpFragment.isVisible()) {
            SignUpFragment signUpFragment2 = this.upFragment;
            if (signUpFragment2 != null) {
                signUpFragment2.onActivityResult(i, i2, intent);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        }
    }
}
