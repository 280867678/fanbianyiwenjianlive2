package com.tomatolive.library.base;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.AbstractC0203aa;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.support.annotation.AbstractC0220ap;
import android.support.annotation.AbstractC0224at;
import android.support.p022v7.widget.GridLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.blankj.utilcode.util.C3654ba;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.gyf.barlibrary.C7506e;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.model.event.BaseEvent;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.LogEventUtils;
import com.trello.rxlifecycle2.LifecycleProvider;
import com.trello.rxlifecycle2.android.FragmentEvent;
import com.trello.rxlifecycle2.components.support.RxFragment;
import io.reactivex.AbstractC18590z;
import io.reactivex.disposables.C17788a;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17773g;
import java.util.concurrent.TimeUnit;
import org.greenrobot.eventbus.AbstractC21111l;
import org.greenrobot.eventbus.C21094c;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes3.dex */
public abstract class BaseFragment<T extends C14432a> extends RxFragment {
    protected String TAG;
    private C17788a compositeDisposable;
    private boolean isLazyLoaded;
    protected boolean isLoadingMore;
    protected boolean isNoMoreData;
    private boolean isPrepared;
    protected Activity mActivity;
    protected Context mContext;
    protected View mFragmentRootView;
    protected C7506e mImmersionBar;
    protected T mPresenter;
    protected StateView mStateView;
    protected String pageStayTimer;
    protected int pageNum = 1;
    protected boolean isDownRefresh = false;

    protected abstract T createPresenter();

    public void getBundle(Bundle bundle) {
    }

    @AbstractC0203aa
    public abstract int getLayoutId();

    public View getLayoutView() {
        return null;
    }

    public LifecycleProvider<FragmentEvent> getLifecycleProvider() {
        return this;
    }

    public void initListener(View view) {
    }

    public abstract void initView(View view, @AbstractC0209ag Bundle bundle);

    protected View injectStateView(View view) {
        return null;
    }

    public boolean isAutoRefreshDataEnable() {
        return false;
    }

    public boolean isEnablePageStayReport() {
        return false;
    }

    public boolean isLazyLoad() {
        return false;
    }

    public void onAutoRefreshData() {
    }

    @AbstractC21111l
    public void onEventMainThread(BaseEvent baseEvent) {
    }

    @AbstractC21111l(m2848a = ThreadMode.MAIN, m2847b = true)
    public void onEventMainThreadSticky(BaseEvent baseEvent) {
    }

    public void onFragmentVisible(boolean z) {
    }

    @AbstractC0224at
    public void onLazyLoad() {
    }

    @Override // android.support.p019v4.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        onAttachToContext(context);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        if (Build.VERSION.SDK_INT < 23) {
            onAttachToContext(activity);
        }
    }

    public void onAttachToContext(Context context) {
        this.mContext = context;
        this.mActivity = getActivity() == null ? (Activity) context : getActivity();
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.TAG = getClass().getSimpleName();
        this.mPresenter = createPresenter();
        getBundle(getArguments());
        C21094c.m2907a().m2905a(this);
    }

    @Override // android.support.p019v4.app.Fragment
    public View onCreateView(@AbstractC0208af LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (getLayoutView() != null) {
            return getLayoutView();
        }
        this.mFragmentRootView = layoutInflater.inflate(getLayoutId(), viewGroup, false);
        return this.mFragmentRootView;
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onViewCreated(View view, @AbstractC0209ag Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (injectStateView(view) != null) {
            this.mStateView = StateView.inject(injectStateView(view));
        }
        initView(view, bundle);
        initListener(view);
    }

    @Override // android.support.p019v4.app.Fragment
    public void onActivityCreated(@AbstractC0209ag Bundle bundle) {
        super.onActivityCreated(bundle);
        if (isLazyLoad()) {
            this.isPrepared = true;
            lazyLoad();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onStart() {
        try {
            super.onStart();
        } catch (Exception unused) {
        }
    }

    @Override // android.support.p019v4.app.Fragment
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (isEnablePageStayReport()) {
            if (z) {
                this.pageStayTimer = LogEventUtils.startLiveListDuration();
            } else if (isAdded()) {
                LogEventUtils.uploadLiveListDuration(this.pageStayTimer, getPageStayTimerType());
            }
        }
        if (isLazyLoad()) {
            lazyLoad();
        }
        if (this.isLazyLoaded) {
            onFragmentVisible(z);
        }
    }

    private void lazyLoad() {
        if (getUserVisibleHint() && this.isPrepared && !this.isLazyLoaded) {
            onLazyLoad();
            this.isLazyLoaded = true;
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onResume() {
        super.onResume();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (isAutoRefreshDataEnable()) {
            onReleaseDisposable();
            if (this.compositeDisposable == null) {
                this.compositeDisposable = new C17788a();
            }
            this.compositeDisposable.mo16997a(AbstractC18590z.m15486a(300L, 300L, TimeUnit.SECONDS).m15425a(C17730a.m17310a()).m15126j(new AbstractC17773g<Long>() { // from class: com.tomatolive.library.base.BaseFragment.1
                /* renamed from: a */
                public void accept(Long l) throws Exception {
                    if (BaseFragment.this.getUserVisibleHint()) {
                        BaseFragment.this.onAutoRefreshData();
                    }
                }
            }));
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C21094c.m2907a().m2889c(this);
        onReleaseDisposable();
        C7506e eVar = this.mImmersionBar;
        if (eVar != null) {
            eVar.m44949g();
        }
        T t = this.mPresenter;
        if (t != null) {
            t.detachView();
        }
    }

    public String getPageStayTimerType() {
        return getString(C14375R.string.fq_hot_list);
    }

    private void onReleaseDisposable() {
        C17788a aVar = this.compositeDisposable;
        if (aVar != null) {
            aVar.m17132a();
            this.compositeDisposable = null;
        }
    }

    public boolean isLoginUser() {
        return AppUtils.isLogin(this.mContext);
    }

    public boolean isConsumptionPermissionUser() {
        return AppUtils.isConsumptionPermissionUser();
    }

    public boolean isConsumptionPermissionUserToLogin() {
        return AppUtils.isConsumptionPermissionUser(this.mContext);
    }

    public boolean isAutoPreLoadingMore(RecyclerView recyclerView) {
        if (!this.isLoadingMore && !this.isNoMoreData) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            BaseQuickAdapter baseQuickAdapter = (BaseQuickAdapter) recyclerView.getAdapter();
            int itemCount = baseQuickAdapter.getItemCount();
            int findLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition();
            int childCount = recyclerView.getChildCount();
            int headerLayoutCount = baseQuickAdapter.getHeaderLayoutCount();
            int spanCount = gridLayoutManager.getSpanCount();
            int i = (itemCount - headerLayoutCount) % spanCount;
            if (i != 0) {
                spanCount = i;
            }
            int i2 = itemCount - 1;
            int i3 = i2 - spanCount;
            if ((findLastVisibleItemPosition == i3 || findLastVisibleItemPosition == i3 - 2 || findLastVisibleItemPosition == i2) && childCount > 0) {
                return true;
            }
        }
        return false;
    }

    public void startActivity(Class<? extends Activity> cls) {
        startActivity(new Intent(this.mContext, cls));
    }

    public void startActivity(Class<? extends Activity> cls, String str, int i) {
        Intent intent = new Intent(this.mContext, cls);
        intent.putExtra(str, i);
        startActivity(intent);
    }

    public void showToast(String str) {
        C3654ba.m58857a(str);
    }

    public void showToast(@AbstractC0220ap int i) {
        showToast(getString(i));
    }
}
