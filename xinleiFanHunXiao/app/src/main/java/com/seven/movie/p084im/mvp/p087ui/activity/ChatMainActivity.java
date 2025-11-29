package com.seven.movie.p084im.mvp.p087ui.activity;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.viewpager.widget.ViewPager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.jess.arms.p047di.component.AppComponent;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.adapter.HistoryFragmentAdapter;
import com.seven.movie.commonres.widget.tablayout.SmartTabLayout;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.p084im.C4617R;
import com.seven.movie.p084im.mvp.contract.ChatMainContract;
import com.seven.movie.p084im.mvp.p087ui.fragment.ChatListFragment;
import com.seven.movie.p084im.mvp.presenter.ChatMainPresenter;
import com.seven.movie.p084im.p085di.component.DaggerChatMainComponent;
import com.seven.movie.p084im.p085di.module.ChatMainModule;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.Subscriber;

@Route(path = RouterHub.ChatComponent.CHAT_LIST_ACTIVITY)
@Metadata(m233bv = {1, 0, 3}, m232d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u000fH\u0014J\b\u0010\u0019\u001a\u00020\u0006H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u001bH\u0014J\b\u0010\u001d\u001a\u00020\u001bH\u0014J\u0010\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u000e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u0006J\u0006\u0010\"\u001a\u00020\u001bJ\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u000fH\u0007J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017¨\u0006("}, m231d2 = {"Lcom/seven/movie/im/mvp/ui/activity/ChatMainActivity;", "Lcom/seven/movie/common/base/HLWBaseActivity;", "Lcom/seven/movie/im/mvp/presenter/ChatMainPresenter;", "Lcom/seven/movie/im/mvp/contract/ChatMainContract$View;", "()V", "isEdit", "", "isLf", "()Z", "setLf", "(Z)V", "mFragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "position", "", "getPosition", "()I", "setPosition", "(I)V", "titles", "", "", "[Ljava/lang/String;", "getLayoutId", "initNodataStatus", "initTitleBarView", "", "initWidget", "onRightTitleClick", "refreshHistory", "setRefresh", "setStatus", "isEdit1", "setTable", "setTitleEditState", "type", "setupActivityComponent", "appComponent", "Lcom/jess/arms/di/component/AppComponent;", "module_im_hlwRelease"}, m230k = 1, m229mv = {1, 4, 0})
/* renamed from: com.seven.movie.im.mvp.ui.activity.ChatMainActivity */
/* loaded from: classes2.dex */
public final class ChatMainActivity extends HLWBaseActivity<ChatMainPresenter> implements ChatMainContract.View {
    private HashMap _$_findViewCache;
    private boolean isEdit;
    private boolean isLf;
    private int position;
    private final ArrayList<Fragment> mFragmentList = new ArrayList<>();
    private final String[] titles = {"用户", "楼凤"};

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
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

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        DaggerChatMainComponent.builder().appComponent(appComponent).chatMainModule(new ChatMainModule(this)).build().inject(this);
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C4617R.C4624layout.activity_chat_main;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitleAndRTxt("聊天信息", "编辑");
        this.mTitleBarView.chooseWhiteTheme();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        this.isLf = getIntent().getBooleanExtra(ApiConstant.IS_LOUFENG, false);
        ChatListFragment chatListFragment = new ChatListFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean(ApiConstant.IS_LOUFENG, false);
        chatListFragment.setArguments(bundle);
        this.mFragmentList.add(chatListFragment);
        ChatListFragment chatListFragment2 = new ChatListFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean(ApiConstant.IS_LOUFENG, true);
        chatListFragment2.setArguments(bundle2);
        this.mFragmentList.add(chatListFragment2);
        HistoryFragmentAdapter historyFragmentAdapter = new HistoryFragmentAdapter(getSupportFragmentManager(), this.mFragmentList, this.titles);
        ViewPager view_pager = (ViewPager) _$_findCachedViewById(C4617R.C4622id.view_pager);
        Intrinsics.checkNotNullExpressionValue(view_pager, "view_pager");
        view_pager.setAdapter(historyFragmentAdapter);
        ((SmartTabLayout) _$_findCachedViewById(C4617R.C4622id.viewpagertab)).setViewPager((ViewPager) _$_findCachedViewById(C4617R.C4622id.view_pager));
        if (this.isLf) {
            ((ViewPager) _$_findCachedViewById(C4617R.C4622id.view_pager)).setCurrentItem(1);
        }
        setTable();
    }

    public final void setTable() {
        ((SmartTabLayout) _$_findCachedViewById(C4617R.C4622id.viewpagertab)).setOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.im.mvp.ui.activity.ChatMainActivity$setTable$1
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public void onPageSelected(int i) {
                ChatMainActivity.this.setPosition(i);
                ChatMainActivity.this.setStatus(false);
            }
        });
    }

    public final void setStatus(boolean z) {
        this.isEdit = z;
        if (this.isEdit) {
            this.mTitleBarView.updateRightTxt("取消");
        } else {
            this.mTitleBarView.updateRightTxt("编辑");
        }
        Fragment fragment = this.mFragmentList.get(this.position);
        Intrinsics.checkNotNullExpressionValue(fragment, "mFragmentList[position]");
        Fragment fragment2 = fragment;
        if (fragment2 instanceof ChatListFragment) {
            ((ChatListFragment) fragment2).setData(Boolean.valueOf(this.isEdit));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void onRightTitleClick() {
        super.onRightTitleClick();
        if (!initNodataStatus()) {
            this.isEdit = !this.isEdit;
            setStatus(this.isEdit);
        }
    }

    private final boolean initNodataStatus() {
        Fragment fragment = this.mFragmentList.get(this.position);
        Intrinsics.checkNotNullExpressionValue(fragment, "mFragmentList[position]");
        Fragment fragment2 = fragment;
        return (fragment2 instanceof ChatListFragment) && ((ChatListFragment) fragment2).getDataSize() == 0;
    }

    public final void setRefresh(int i) {
        this.position = i;
        setStatus(false);
    }

    @Subscriber(tag = EventBusHub.HISTORY_REFRESH)
    public final void refreshHistory(int i) {
        setStatus(false);
    }

    @Subscriber(tag = EventBusHub.TITLE_EDIT_CHANGE)
    public final void setTitleEditState(int i) {
        if (this.position == i && initNodataStatus()) {
            setStatus(false);
        }
    }
}
