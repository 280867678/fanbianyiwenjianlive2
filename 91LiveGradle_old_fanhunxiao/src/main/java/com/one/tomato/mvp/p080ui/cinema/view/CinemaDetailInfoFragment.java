package com.one.tomato.mvp.p080ui.cinema.view;

import android.os.Bundle;
import android.support.p005v7.widget.LinearLayoutManager;
import android.support.p005v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.R$id;
import com.one.tomato.adapter.GameDialogAdapter;
import com.one.tomato.entity.C2388Ad;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.p079db.SubGamesBean;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.cinema.adapter.CinemaDetailHotAdapter;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.FormatUtil;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxFragment;
import com.zzhoujay.richtext.RichText;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment */
/* compiled from: CinemaDetailInfoFragment.kt */
public final class CinemaDetailInfoFragment extends MvpBaseFragment<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private CinemaDetailHotAdapter hotVideoAdapter;
    private PostList postList;

    private final void checkTextLine() {
    }

    private final void onClickView() {
    }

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
        return R.layout.cinema_detail_info_fragment;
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

    /* renamed from: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$Companion */
    /* compiled from: CinemaDetailInfoFragment.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CinemaDetailInfoFragment getInstance(int i) {
            CinemaDetailInfoFragment cinemaDetailInfoFragment = new CinemaDetailInfoFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(DatabaseFieldConfigLoader.FIELD_NAME_ID, i);
            cinemaDetailInfoFragment.setArguments(bundle);
            return cinemaDetailInfoFragment;
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void initView() {
        addGame();
        addRecycler();
        onClickView();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void inintData() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getInt(DatabaseFieldConfigLoader.FIELD_NAME_ID);
        }
        setUserVisibleHint(true);
    }

    /* access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        requestHotVideo();
    }

    private final void setViewData() {
        String str;
        String str2;
        PostList postList2 = this.postList;
        if (postList2 == null || (str = postList2.getTitle()) == null) {
            str = "";
        }
        if (StringsKt.indexOf$default((CharSequence) str, "</", 0, false, 6, (Object) null) != -1) {
            RichText.fromHtml(str).into((TextView) _$_findCachedViewById(R$id.text_detail_title));
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R$id.text_detail_title);
            if (textView != null) {
                textView.setText(str);
            }
        }
        PostList postList3 = this.postList;
        if (postList3 == null || (str2 = postList3.getDescription()) == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_detail_desc);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else if (StringsKt.indexOf$default((CharSequence) str2, "</", 0, false, 6, (Object) null) != -1) {
            RichText.fromHtml(str2).into((TextView) _$_findCachedViewById(R$id.text_detail_desc));
        } else {
            TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_detail_desc);
            if (textView3 != null) {
                textView3.setText(str2);
            }
        }
        PostList postList4 = this.postList;
        Integer num = null;
        String formatTime = FormatUtil.formatTime(FormatUtil.formatTimeToDate("yyyy-MM-dd HH:mm:ss", postList4 != null ? postList4.getCreateTime() : null), new Date());
        TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_detail_time);
        if (textView4 != null) {
            if (formatTime == null) {
                formatTime = "";
            }
            textView4.setText(formatTime);
        }
        TextView textView5 = (TextView) _$_findCachedViewById(R$id.text_detail_video_time);
        if (textView5 != null) {
            StringBuilder sb = new StringBuilder();
            PostList postList5 = this.postList;
            if (postList5 != null) {
                num = Integer.valueOf(postList5.getViewCount());
            }
            sb.append(num);
            sb.append(AppUtil.getString(R.string.cinema_video_play_count));
            textView5.setText(sb.toString());
        }
        checkTextLine();
    }

    private final void addGame() {
        GameDialogAdapter gameDialogAdapter = new GameDialogAdapter();
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.game_recycler);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.game_recycler);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(gameDialogAdapter);
        }
        boolean z = true;
        gameDialogAdapter.setGameType(1);
        ArrayList<SubGamesBean> postGameBean = DBUtil.getPostGameBean(C2388Ad.TYPE_ARTICLE_REC);
        if (postGameBean != null && !postGameBean.isEmpty()) {
            z = false;
        }
        if (z && postGameBean.size() == 0) {
            RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.liner_game);
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
            }
        } else if (postGameBean instanceof ArrayList) {
            RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.liner_game);
            if (relativeLayout2 != null) {
                relativeLayout2.setVisibility(0);
            }
            gameDialogAdapter.setNewData(postGameBean);
            gameDialogAdapter.setEnableLoadMore(false);
        }
        gameDialogAdapter.setOnItemClickListener(new CinemaDetailInfoFragment$addGame$1(this, gameDialogAdapter));
    }

    private final void addRecycler() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recycler_hot_video);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getMContext(), 1, false));
        }
        this.hotVideoAdapter = new CinemaDetailHotAdapter(getMContext(), (RecyclerView) _$_findCachedViewById(R$id.recycler_hot_video));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recycler_hot_video);
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.hotVideoAdapter);
        }
        CinemaDetailHotAdapter cinemaDetailHotAdapter = this.hotVideoAdapter;
        if (cinemaDetailHotAdapter != null) {
            cinemaDetailHotAdapter.setOnItemClickListener(new CinemaDetailInfoFragment$addRecycler$1(this));
        }
    }

    public final void setPostData(PostList postList2) {
        this.postList = postList2;
        setViewData();
    }

    private final void requestHotVideo() {
        ApiImplService.Companion.getApiImplService().requestCinemaDetailHotPost().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new CinemaDetailInfoFragment$requestHotVideo$1(this));
    }
}
