package com.one.tomato.mvp.ui.cinema.view;

import android.content.Context;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.one.tomato.R$id;
import com.one.tomato.adapter.GameDialogAdapter;
import com.one.tomato.dialog.GamePlayDialog;
import com.one.tomato.entity.Ad;
import com.one.tomato.entity.PostList;
import com.one.tomato.entity.db.SubGamesBean;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseFragment;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.cinema.adapter.CinemaDetailHotAdapter;
import com.one.tomato.mvp.ui.cinema.view.CinemaDetailActivity;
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
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: CinemaDetailInfoFragment.kt */
/* loaded from: classes3.dex */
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

    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment, com.trello.rxlifecycle2.components.support.RxFragment, android.support.v4.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* compiled from: CinemaDetailInfoFragment.kt */
    /* loaded from: classes3.dex */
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.one.tomato.mvp.base.view.MvpBaseFragment
    public void onLazyLoad() {
        super.onLazyLoad();
        requestHotVideo();
    }

    private final void setViewData() {
        String str;
        int indexOf$default;
        String str2;
        int indexOf$default2;
        PostList postList = this.postList;
        if (postList == null || (str = postList.getTitle()) == null) {
            str = "";
        }
        indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "</", 0, false, 6, (Object) null);
        if (indexOf$default != -1) {
            RichText.fromHtml(str).into((TextView) _$_findCachedViewById(R$id.text_detail_title));
        } else {
            TextView textView = (TextView) _$_findCachedViewById(R$id.text_detail_title);
            if (textView != null) {
                textView.setText(str);
            }
        }
        PostList postList2 = this.postList;
        if (postList2 == null || (str2 = postList2.getDescription()) == null) {
            str2 = "";
        }
        if (TextUtils.isEmpty(str2)) {
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_detail_desc);
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        } else {
            indexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str2, "</", 0, false, 6, (Object) null);
            if (indexOf$default2 != -1) {
                RichText.fromHtml(str2).into((TextView) _$_findCachedViewById(R$id.text_detail_desc));
            } else {
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_detail_desc);
                if (textView3 != null) {
                    textView3.setText(str2);
                }
            }
        }
        PostList postList3 = this.postList;
        Integer num = null;
        String formatTime = FormatUtil.formatTime(FormatUtil.formatTimeToDate("yyyy-MM-dd HH:mm:ss", postList3 != null ? postList3.getCreateTime() : null), new Date());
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
            PostList postList4 = this.postList;
            if (postList4 != null) {
                num = Integer.valueOf(postList4.getViewCount());
            }
            sb.append(num);
            sb.append(AppUtil.getString(R.string.cinema_video_play_count));
            textView5.setText(sb.toString());
        }
        checkTextLine();
    }

    private final void addGame() {
        final GameDialogAdapter gameDialogAdapter = new GameDialogAdapter();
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
        ArrayList<SubGamesBean> postGameBean = DBUtil.getPostGameBean(Ad.TYPE_ARTICLE_REC);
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
        gameDialogAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$addGame$1
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                Context mContext;
                mContext = CinemaDetailInfoFragment.this.getMContext();
                if (mContext != null) {
                    GamePlayDialog gamePlayDialog = new GamePlayDialog(mContext);
                    List<SubGamesBean> data = gameDialogAdapter.getData();
                    if (data != null) {
                        gamePlayDialog.showGame((ArrayList) data, i);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<com.one.tomato.entity.db.SubGamesBean> /* = java.util.ArrayList<com.one.tomato.entity.db.SubGamesBean> */");
                }
                Intrinsics.throwNpe();
                throw null;
            }
        });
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
            cinemaDetailHotAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$addRecycler$1
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    Context mContext;
                    PostList postList = (PostList) (baseQuickAdapter != null ? baseQuickAdapter.getItem(i) : null);
                    CinemaDetailActivity.Companion companion = CinemaDetailActivity.Companion;
                    mContext = CinemaDetailInfoFragment.this.getMContext();
                    companion.startAct(mContext, postList != null ? postList.getId() : 0);
                }
            });
        }
    }

    public final void setPostData(PostList postList) {
        this.postList = postList;
        setViewData();
    }

    private final void requestHotVideo() {
        ApiImplService.Companion.getApiImplService().requestCinemaDetailHotPost().compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxFragment) this)).subscribe(new ApiDisposableObserver<ArrayList<PostList>>() { // from class: com.one.tomato.mvp.ui.cinema.view.CinemaDetailInfoFragment$requestHotVideo$1
            public void onResult(ArrayList<PostList> arrayList) {
                CinemaDetailHotAdapter cinemaDetailHotAdapter;
                CinemaDetailHotAdapter cinemaDetailHotAdapter2;
                if (arrayList == null || arrayList.isEmpty()) {
                    RelativeLayout relativeLayout = (RelativeLayout) CinemaDetailInfoFragment.this._$_findCachedViewById(R$id.relate_hot_video);
                    if (relativeLayout != null) {
                        relativeLayout.setVisibility(8);
                        return;
                    }
                    return;
                }
                cinemaDetailHotAdapter = CinemaDetailInfoFragment.this.hotVideoAdapter;
                if (cinemaDetailHotAdapter != null) {
                    cinemaDetailHotAdapter.setNewData(arrayList);
                }
                cinemaDetailHotAdapter2 = CinemaDetailInfoFragment.this.hotVideoAdapter;
                if (cinemaDetailHotAdapter2 != null) {
                    cinemaDetailHotAdapter2.setEnableLoadMore(false);
                }
                RelativeLayout relativeLayout2 = (RelativeLayout) CinemaDetailInfoFragment.this._$_findCachedViewById(R$id.relate_hot_video);
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                RelativeLayout relativeLayout = (RelativeLayout) CinemaDetailInfoFragment.this._$_findCachedViewById(R$id.relate_hot_video);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(8);
                }
            }
        });
    }
}
