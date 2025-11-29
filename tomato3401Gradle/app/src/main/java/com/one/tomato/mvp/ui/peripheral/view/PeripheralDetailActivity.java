package com.one.tomato.mvp.ui.peripheral.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.AppCompatRatingBar;
import android.support.v7.widget.PagerSnapHelper;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.broccoli.bh.R;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.one.tomato.R$id;
import com.one.tomato.dialog.PeriLookDialog;
import com.one.tomato.dialog.PeriReportDialog;
import com.one.tomato.entity.ImageBean;
import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.entity.db.SystemParam;
import com.one.tomato.entity.db.UserInfo;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.ui.post.adapter.NewPostImageItemAdapter;
import com.one.tomato.mvp.ui.post.utils.PostUtils;
import com.one.tomato.mvp.ui.post.view.PostAndMemberReportActivity;
import com.one.tomato.mvp.ui.showimage.ImageShowActivity;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.RxUtils;
import com.one.tomato.utils.ToastUtil;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: PeripheralDetailActivity.kt */
/* loaded from: classes3.dex */
public final class PeripheralDetailActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private NewPostImageItemAdapter adapter;
    private PagerSnapHelper pageSnapHelper;
    private PeriDetailBean periDetailBean;
    private String uid;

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
        return R.layout.activity_peripheral_detail;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    /* compiled from: PeripheralDetailActivity.kt */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startAct(Context context, String str) {
            Intent intent = new Intent(context, PeripheralDetailActivity.class);
            intent.putExtra("uid", str);
            if (context != null) {
                context.startActivity(intent);
            }
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        int indexOf$default;
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(AppUtil.getString(R.string.peri_detail_title));
        }
        TextView rightTV = getRightTV();
        if (rightTV != null) {
            rightTV.setVisibility(0);
        }
        TextView rightTV2 = getRightTV();
        if (rightTV2 != null) {
            rightTV2.setText(AppUtil.getString(R.string.post_report));
        }
        TextView rightTV3 = getRightTV();
        if (rightTV3 != null) {
            rightTV3.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initView$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int transferVip;
                    Context mContext;
                    Context mContext2;
                    PeriDetailBean periDetailBean;
                    String str;
                    SystemParam systemParam = DBUtil.getSystemParam();
                    Intrinsics.checkExpressionValueIsNotNull(systemParam, "DBUtil.getSystemParam()");
                    int buildingGirlThreshold = systemParam.getBuildingGirlThreshold();
                    if (buildingGirlThreshold == 5) {
                        ToastUtil.showCenterToast("楼凤功能已暂时关闭");
                        return;
                    }
                    transferVip = PeripheralDetailActivity.this.transferVip();
                    if (transferVip >= buildingGirlThreshold) {
                        mContext2 = PeripheralDetailActivity.this.getMContext();
                        periDetailBean = PeripheralDetailActivity.this.periDetailBean;
                        if (periDetailBean == null || (str = periDetailBean.getUid()) == null) {
                            str = "";
                        }
                        PostAndMemberReportActivity.startActivity(mContext2, "peri", str);
                        return;
                    }
                    mContext = PeripheralDetailActivity.this.getMContext();
                    if (mContext != null) {
                        new PeriReportDialog(mContext);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_open);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initView$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Context mContext;
                    SystemParam systemParam = DBUtil.getSystemParam();
                    Intrinsics.checkExpressionValueIsNotNull(systemParam, "DBUtil.getSystemParam()");
                    if (systemParam.getBuildingGirlThreshold() == 5) {
                        ToastUtil.showCenterToast("楼凤功能已暂时关闭");
                        return;
                    }
                    mContext = PeripheralDetailActivity.this.getMContext();
                    if (mContext != null) {
                        new PeriLookDialog(mContext);
                    } else {
                        Intrinsics.throwNpe();
                        throw null;
                    }
                }
            });
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_collect);
        if (textView != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initView$3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PeripheralDetailActivity.this.requestCollect();
                }
            });
        }
        String string = AppUtil.getString(R.string.peri_tiishi);
        if (string instanceof String) {
            SpannableString spannableString = new SpannableString(string);
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(Color.parseColor("#5B92E1"));
            indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "》", 0, false, 6, (Object) null);
            spannableString.setSpan(foregroundColorSpan, indexOf$default + 1, string.length(), 18);
            TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_tishi);
            if (textView2 != null) {
                textView2.setText(spannableString);
            }
        }
        TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_tishi);
        if (textView3 != null) {
            textView3.setOnClickListener(PeripheralDetailActivity$initView$4.INSTANCE);
        }
        initRecycler();
    }

    private final void initRecycler() {
        int width = (int) DisplayMetricsUtils.getWidth();
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_pic);
        if (relativeLayout != null) {
            relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, width));
        }
        RecyclerView image_recycle = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        Intrinsics.checkExpressionValueIsNotNull(image_recycle, "image_recycle");
        this.adapter = new NewPostImageItemAdapter(this, image_recycle);
        NewPostImageItemAdapter newPostImageItemAdapter = this.adapter;
        if (newPostImageItemAdapter != null) {
            newPostImageItemAdapter.setLoadImageType(1);
        }
        final BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(this, 0, false);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView != null) {
            recyclerView.setLayoutManager(baseLinearLayoutManager);
        }
        this.pageSnapHelper = new PagerSnapHelper();
        PagerSnapHelper pagerSnapHelper = this.pageSnapHelper;
        if (pagerSnapHelper != null) {
            pagerSnapHelper.attachToRecyclerView((RecyclerView) _$_findCachedViewById(R$id.image_recycle));
        }
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView2 != null) {
            recyclerView2.setHasFixedSize(true);
        }
        baseLinearLayoutManager.setItemPrefetchEnabled(true);
        baseLinearLayoutManager.setInitialPrefetchItemCount(2);
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(this.adapter);
        }
        RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initRecycler$1
                @Override // android.support.v7.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView5, int i) {
                    NewPostImageItemAdapter newPostImageItemAdapter2;
                    List<ImageBean> data;
                    Intrinsics.checkParameterIsNotNull(recyclerView5, "recyclerView");
                    super.onScrollStateChanged(recyclerView5, i);
                    if (i == 0) {
                        int findFirstCompletelyVisibleItemPosition = baseLinearLayoutManager.findFirstCompletelyVisibleItemPosition();
                        TextView textView = (TextView) PeripheralDetailActivity.this._$_findCachedViewById(R$id.text_show_index);
                        if (textView != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(findFirstCompletelyVisibleItemPosition + 1);
                            sb.append('/');
                            newPostImageItemAdapter2 = PeripheralDetailActivity.this.adapter;
                            sb.append((newPostImageItemAdapter2 == null || (data = newPostImageItemAdapter2.getData()) == null) ? null : Integer.valueOf(data.size()));
                            textView.setText(sb.toString());
                        }
                    }
                }
            });
        }
        NewPostImageItemAdapter newPostImageItemAdapter2 = this.adapter;
        if (newPostImageItemAdapter2 != null) {
            newPostImageItemAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$initRecycler$2
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    ImageShowActivity.Companion companion = ImageShowActivity.Companion;
                    PeripheralDetailActivity peripheralDetailActivity = PeripheralDetailActivity.this;
                    List<Object> data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
                    if (data != null) {
                        companion.startActivity(peripheralDetailActivity, (ArrayList) data, i);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type java.util.ArrayList<com.one.tomato.entity.ImageBean>");
                }
            });
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        Intent intent = getIntent();
        this.uid = intent != null ? intent.getStringExtra("uid") : null;
        request();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateData(PeriDetailBean periDetailBean) {
        if (periDetailBean != null) {
            this.periDetailBean = periDetailBean;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(PostUtils.INSTANCE.createImageBeanList(periDetailBean.getImgUrl()));
            NewPostImageItemAdapter newPostImageItemAdapter = this.adapter;
            if (newPostImageItemAdapter != null) {
                newPostImageItemAdapter.setNewData(arrayList);
            }
            NewPostImageItemAdapter newPostImageItemAdapter2 = this.adapter;
            if (newPostImageItemAdapter2 != null) {
                newPostImageItemAdapter2.setEnableLoadMore(false);
            }
            if (arrayList.size() > 1) {
                TextView textView = (TextView) _$_findCachedViewById(R$id.text_show_index);
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_show_index);
                if (textView2 != null) {
                    textView2.setText("1/" + arrayList.size());
                }
            }
            SystemParam systemParam = DBUtil.getSystemParam();
            Intrinsics.checkExpressionValueIsNotNull(systemParam, "DBUtil.getSystemParam()");
            int buildingGirlThreshold = systemParam.getBuildingGirlThreshold();
            if (buildingGirlThreshold == 0) {
                buildingGirlThreshold = 4;
            }
            if (transferVip() < buildingGirlThreshold || buildingGirlThreshold == 5) {
                RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_open);
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                }
            } else {
                RelativeLayout relativeLayout2 = (RelativeLayout) _$_findCachedViewById(R$id.relate_location);
                if (relativeLayout2 != null) {
                    relativeLayout2.setVisibility(0);
                }
                TextView textView3 = (TextView) _$_findCachedViewById(R$id.text_location);
                if (textView3 != null) {
                    textView3.setText(periDetailBean.getProvince() + periDetailBean.getCity() + periDetailBean.getAddress());
                }
                TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_tel);
                if (textView4 != null) {
                    String contact = periDetailBean.getContact();
                    if (contact == null) {
                        contact = "";
                    }
                    textView4.setText(contact);
                }
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.text_peri_price);
            if (textView5 != null) {
                textView5.setText(AppUtil.getString(R.string.peri_price) + periDetailBean.getPrice());
            }
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.text_service);
            if (textView6 != null) {
                String service = periDetailBean.getService();
                if (service == null) {
                    service = "";
                }
                textView6.setText(service);
            }
            AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) _$_findCachedViewById(R$id.rating_bar);
            if (appCompatRatingBar != null) {
                appCompatRatingBar.setRating(periDetailBean.getStarNum());
            }
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.text_peri_appropriate);
            if (textView7 != null) {
                textView7.setText(AppUtil.getString(R.string.peri_appro) + periDetailBean.getAddress());
            }
            TextView textView8 = (TextView) _$_findCachedViewById(R$id.text_detail);
            if (textView8 != null) {
                String verifyDetail = periDetailBean.getVerifyDetail();
                if (verifyDetail == null) {
                    verifyDetail = "";
                }
                textView8.setText(verifyDetail);
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R$id.text_choose_area);
            if (textView9 != null) {
                String city = periDetailBean.getCity();
                if (city == null) {
                    city = "";
                }
                textView9.setText(city);
            }
            TextView textView10 = (TextView) _$_findCachedViewById(R$id.text_title);
            if (textView10 != null) {
                String title = periDetailBean.getTitle();
                if (title == null) {
                    title = "";
                }
                textView10.setText(title);
            }
            TextView textView11 = (TextView) _$_findCachedViewById(R$id.text_comment);
            if (textView11 != null) {
                String niceInfo = periDetailBean.getNiceInfo();
                if (niceInfo == null) {
                    niceInfo = "";
                }
                textView11.setText(niceInfo);
            }
            TextView textView12 = (TextView) _$_findCachedViewById(R$id.text_peri_appropriate);
            if (textView12 != null) {
                textView12.setText(AppUtil.getString(R.string.peri_appro) + periDetailBean.getEnvironment());
            }
            updateCollect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int transferVip() {
        UserInfo userInfo = DBUtil.getUserInfo();
        Intrinsics.checkExpressionValueIsNotNull(userInfo, "DBUtil.getUserInfo()");
        int vipType = userInfo.getVipType();
        if (vipType == 2) {
            return 1;
        }
        if (vipType == 3) {
            return 2;
        }
        if (vipType == 5) {
            return 3;
        }
        if (vipType == 4 || vipType == 1) {
            return 4;
        }
        return vipType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateCollect() {
        PeriDetailBean periDetailBean = this.periDetailBean;
        if (periDetailBean == null || !periDetailBean.isFavorFlag()) {
            Drawable drawable = ContextCompat.getDrawable(this, R.drawable.peri_collect_no);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            TextView textView = (TextView) _$_findCachedViewById(R$id.text_collect);
            if (textView != null) {
                textView.setCompoundDrawables(drawable, null, null, null);
                return;
            }
            return;
        }
        Drawable drawable2 = ContextCompat.getDrawable(this, R.drawable.peri_collect_yes);
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, drawable2.getMinimumWidth(), drawable2.getMinimumHeight());
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R$id.text_collect);
        if (textView2 != null) {
            textView2.setCompoundDrawables(drawable2, null, null, null);
        }
    }

    private final void request() {
        ApiImplService.Companion.getApiImplService().requestPeriDetail(this.uid, DBUtil.getMemberId()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$request$1
            public final void accept(Disposable disposable) {
                PeripheralDetailActivity.this.showWaitingDialog();
            }
        }).subscribe(new ApiDisposableObserver<PeriDetailBean>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$request$2
            public void onResult(PeriDetailBean periDetailBean) {
                PeripheralDetailActivity.this.hideWaitingDialog();
                PeripheralDetailActivity.this.updateData(periDetailBean);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                PeripheralDetailActivity.this.hideWaitingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void requestCollect() {
        PeriDetailBean periDetailBean = this.periDetailBean;
        String str = (periDetailBean == null || !periDetailBean.isFavorFlag()) ? "/app/lf/addFavor" : "/app/lf/cancelFavor";
        ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
        StringBuilder sb = new StringBuilder();
        DomainServer domainServer = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(domainServer, "DomainServer.getInstance()");
        sb.append(domainServer.getServerUrl());
        sb.append(str);
        apiImplService.requestPeriCollect(sb.toString(), DBUtil.getMemberId(), this.uid).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new Consumer<Disposable>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$requestCollect$1
            public final void accept(Disposable disposable) {
                PeripheralDetailActivity.this.showWaitingDialog();
            }
        }).subscribe(new ApiDisposableObserver<Object>() { // from class: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$requestCollect$2
            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResult(Object obj) {
                PeriDetailBean periDetailBean2;
                PeriDetailBean periDetailBean3;
                PeripheralDetailActivity.this.hideWaitingDialog();
                periDetailBean2 = PeripheralDetailActivity.this.periDetailBean;
                if (periDetailBean2 != null) {
                    periDetailBean3 = PeripheralDetailActivity.this.periDetailBean;
                    boolean z = true;
                    if (periDetailBean3 != null && periDetailBean3.isFavorFlag()) {
                        z = false;
                    }
                    periDetailBean2.setFavorFlag(z);
                }
                PeripheralDetailActivity.this.updateCollect();
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                PeripheralDetailActivity.this.hideWaitingDialog();
            }
        });
    }
}
