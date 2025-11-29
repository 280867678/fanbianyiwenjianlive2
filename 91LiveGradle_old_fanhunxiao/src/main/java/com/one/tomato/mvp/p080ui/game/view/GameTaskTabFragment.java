package com.one.tomato.mvp.p080ui.game.view;

import android.support.p002v4.view.ViewPager;
import android.view.View;
import android.widget.LinearLayout;
import com.one.tomato.R$id;
import com.one.tomato.adapter.TabFragmentAdapter;
import com.one.tomato.entity.GameTaskItem;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.PagerSlidingTabUtil;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.widget.PagerSlidingTabStrip;
import com.totfq.liverr.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.one.tomato.mvp.ui.game.view.GameTaskTabFragment */
/* compiled from: GameTaskTabFragment.kt */
public final class GameTaskTabFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private static final String TAB_CAIPIAO = TAB_CAIPIAO;
    private static final String TAB_DIANYOU = TAB_DIANYOU;
    private static final String TAB_QIPAI = TAB_QIPAI;
    private HashMap _$_findViewCache;
    private GameTaskItemFragment caipiaoFragment;
    private GameTaskItemFragment dianyouFragment;
    private GameTaskItemFragment qipaiFragment;

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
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
        View view2 = getView();
        if (view2 == null) {
            return null;
        }
        View findViewById = view2.findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public int createLayoutID() {
        return R.layout.fragment_tab_game_task;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, android.support.p002v4.app.Fragment, com.trello.rxlifecycle2.components.support.RxFragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* renamed from: com.one.tomato.mvp.ui.game.view.GameTaskTabFragment$Companion */
    /* compiled from: GameTaskTabFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAB_QIPAI() {
            return GameTaskTabFragment.TAB_QIPAI;
        }

        public final String getTAB_CAIPIAO() {
            return GameTaskTabFragment.TAB_CAIPIAO;
        }

        public final String getTAB_DIANYOU() {
            return GameTaskTabFragment.TAB_DIANYOU;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        ((LinearLayout) _$_findCachedViewById(R$id.ll_empty)).setOnClickListener(new GameTaskTabFragment$initView$1(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        requestList();
    }

    public final void requestList() {
        showWaitingDialog();
        ApiImplService.Companion.getApiImplService().requestGameTaskList(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new GameTaskTabFragment$requestList$1(this));
    }

    /* access modifiers changed from: private */
    public final void initTab(GameTaskItem gameTaskItem) {
        ArrayList<GameTaskItem.Task> arrayList;
        ArrayList<GameTaskItem.Task> arrayList2 = new ArrayList<>();
        ArrayList<GameTaskItem.Task> arrayList3 = new ArrayList<>();
        ArrayList<GameTaskItem.Task> arrayList4 = new ArrayList<>();
        if (!(gameTaskItem == null || (arrayList = gameTaskItem.list) == null)) {
            for (T t : arrayList) {
                String str = t.taskType;
                if (str != null) {
                    switch (str.hashCode()) {
                        case 49:
                            if (str.equals("1")) {
                                arrayList2.add(t);
                                break;
                            } else {
                                continue;
                            }
                        case 50:
                            if (str.equals("2")) {
                                arrayList3.add(t);
                                break;
                            } else {
                                continue;
                            }
                        case 51:
                            if (str.equals("3")) {
                                arrayList4.add(t);
                                break;
                            } else {
                                continue;
                            }
                    }
                }
            }
        }
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        if (!arrayList2.isEmpty()) {
            this.qipaiFragment = GameTaskItemFragment.Companion.getInstance(TAB_QIPAI);
            arrayList5.add(AppUtil.getString(R.string.game_task_title_qipai));
            GameTaskItemFragment gameTaskItemFragment = this.qipaiFragment;
            if (gameTaskItemFragment != null) {
                arrayList6.add(gameTaskItemFragment);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("qipaiFragment");
                throw null;
            }
        }
        if (!arrayList3.isEmpty()) {
            this.caipiaoFragment = GameTaskItemFragment.Companion.getInstance(TAB_CAIPIAO);
            arrayList5.add(AppUtil.getString(R.string.game_task_title_caipiao));
            GameTaskItemFragment gameTaskItemFragment2 = this.caipiaoFragment;
            if (gameTaskItemFragment2 != null) {
                arrayList6.add(gameTaskItemFragment2);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("caipiaoFragment");
                throw null;
            }
        }
        if (!arrayList4.isEmpty()) {
            this.dianyouFragment = GameTaskItemFragment.Companion.getInstance(TAB_DIANYOU);
            arrayList5.add(AppUtil.getString(R.string.game_task_title_dianyou));
            GameTaskItemFragment gameTaskItemFragment3 = this.dianyouFragment;
            if (gameTaskItemFragment3 != null) {
                arrayList6.add(gameTaskItemFragment3);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("dianyouFragment");
                throw null;
            }
        }
        ((ViewPager) _$_findCachedViewById(R$id.viewpager)).setAdapter(new TabFragmentAdapter(getChildFragmentManager(), arrayList6, arrayList5));
        ((PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout)).setViewPager((ViewPager) _$_findCachedViewById(R$id.viewpager));
        ViewPager viewPager = (ViewPager) _$_findCachedViewById(R$id.viewpager);
        Intrinsics.checkExpressionValueIsNotNull(viewPager, "viewpager");
        viewPager.setOffscreenPageLimit(arrayList6.size());
        PagerSlidingTabUtil.setExpandTabsValue(getMContext(), (PagerSlidingTabStrip) _$_findCachedViewById(R$id.tab_layout));
        if (!arrayList2.isEmpty()) {
            GameTaskItemFragment gameTaskItemFragment4 = this.qipaiFragment;
            if (gameTaskItemFragment4 != null) {
                gameTaskItemFragment4.setData(arrayList2);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("qipaiFragment");
                throw null;
            }
        }
        if (!arrayList3.isEmpty()) {
            GameTaskItemFragment gameTaskItemFragment5 = this.caipiaoFragment;
            if (gameTaskItemFragment5 != null) {
                gameTaskItemFragment5.setData(arrayList3);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("caipiaoFragment");
                throw null;
            }
        }
        if (!arrayList4.isEmpty()) {
            GameTaskItemFragment gameTaskItemFragment6 = this.dianyouFragment;
            if (gameTaskItemFragment6 != null) {
                gameTaskItemFragment6.setData(arrayList4);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("dianyouFragment");
                throw null;
            }
        }
    }
}
