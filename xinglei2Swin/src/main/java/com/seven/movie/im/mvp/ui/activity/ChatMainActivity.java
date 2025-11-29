package com.seven.movie.im.mvp.ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.im.R;
import com.seven.movie.im.di.component.DaggerChatMainComponent;
import com.seven.movie.im.di.module.ChatMainModule;
import com.seven.movie.im.mvp.contract.ChatMainContract$View;
import com.seven.movie.im.mvp.presenter.ChatMainPresenter;
import com.seven.movie.im.mvp.ui.fragment.ChatListFragment;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.Subscriber;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001d\u001a\u00020\u001bH\u0014J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020\u001bJ\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u000fH\u0007J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006("}, d2 = {"Lcom/seven/movie/im/mvp/ui/activity/ChatMainActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatMainPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatMainContract$View;", "()V", "isEdit", "", "isLf", "()Z", "setLf", "(Z)V", "mFragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "titles", "", "", "[Ljava/lang/String;", "getLayoutId", "initNodataStatus", "initTitleBarView", "", "initWidget", "onRightTitleClick", "refreshHistory", "setRefresh", "setStatus", "isEdit1", "setTable", "setTitleEditState", "type", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_im_hlwRelease"}, k = 1, mv = {1, 4, 0})
@Route(path = "/chat/ChatMainActivity")
public final class ChatMainActivity extends HLWBaseActivity<ChatMainPresenter> implements ChatMainContract$View {
    private HashMap _$_findViewCache;
    private boolean isEdit;
    private boolean isLf;
    private final ArrayList<Fragment> mFragmentList = new ArrayList();
    private int position;
    private final String[] titles = new String[]{"用户", "楼凤"};

    public void _$_clearFindViewByIdCache() {
        HashMap hashMap = this._$_findViewCache;
        if (hashMap != null) {
            hashMap.clear();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new HashMap();
        }
        View view = (View) this._$_findViewCache.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public final int getPosition() {
        return this.position;
    }

    public final void setPosition(int i) {
        this.position = i;
    }

    public final boolean isLf() {
        return this.isLf;
    }

    public final void setLf(boolean z) {
        this.isLf = z;
    }

    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerChatMainComponent.builder().appComponent(appComponent).chatMainModule(new ChatMainModule(this)).build().inject(this);
    }

    protected int getLayoutId() {
        return R.layout.activity_chat_main;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("聊天信息", "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    protected void initWidget() {
        super.initWidget();
        Intent intent = getIntent();
        String str = ApiConstant.IS_LOUFENG;
        this.isLf = intent.getBooleanExtra(str, false);
        Fragment chatListFragment = new ChatListFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, false);
        chatListFragment.setArguments(bundle);
        this.mFragmentList.add(chatListFragment);
        chatListFragment = new ChatListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(str, true);
        chatListFragment.setArguments(bundle2);
        this.mFragmentList.add(chatListFragment);
        PagerAdapter historyFragmentAdapter = new HistoryFragmentAdapter(getSupportFragmentManager(), this.mFragmentList, this.titles);
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R.id.view_pager);
        Intrinsics.checkNotNullExpressionValue(viewPager, "view_pager");
        viewPager.setAdapter(historyFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(R.id.viewpagertab)).setViewPager((ViewPager) _$_findCachedViewById(R.id.view_pager));
        if (this.isLf) {
            ((ViewPager) _$_findCachedViewById(R.id.view_pager)).setCurrentItem(1);
        }
        setTable();
    }

    public final void setTable() {
        ((SmartTabLayout) _$_findCachedViewById(R.id.viewpagertab)).setOnPageChangeListener(new ChatMainActivity$setTable$1(this));
    }

    public final void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            this.mTitleBarView.updateRightTxt("取消");
        } else {
            this.mTitleBarView.updateRightTxt("编辑");
        }
        z = this.mFragmentList.get(this.position);
        Intrinsics.checkNotNullExpressionValue(z, "mFragmentList[position]");
        Fragment fragment = (Fragment) z;
        if (fragment instanceof ChatListFragment) {
            ((ChatListFragment) fragment).setData(Boolean.valueOf(this.isEdit));
        }
    }

    protected void onRightTitleClick() {
        super.onRightTitleClick();
        if (!initNodataStatus()) {
            this.isEdit ^= 1;
            setStatus(this.isEdit);
        }
    }

    private final boolean initNodataStatus() {
        Object obj = this.mFragmentList.get(this.position);
        Intrinsics.checkNotNullExpressionValue(obj, "mFragmentList[position]");
        Fragment fragment = (Fragment) obj;
        if ((fragment instanceof ChatListFragment) && ((ChatListFragment) fragment).getDataSize() == 0) {
            return true;
        }
        return false;
    }

    public final void setRefresh(int i) {
        this.position = i;
        setStatus(0);
    }

    @Subscriber(tag = "history_refresh")
    public final void refreshHistory(int i) {
        setStatus(0);
    }

    @Subscriber(tag = "title_edit_change")
    public final void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus() != 0) {
            setStatus(0);
        }
    }
}
