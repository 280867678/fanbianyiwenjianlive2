package com.one.tomato.mvp.p080ui.peripheral.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.support.p002v4.content.ContextCompat;
import android.support.p005v7.widget.AppCompatRatingBar;
import android.support.p005v7.widget.PagerSnapHelper;
import android.support.p005v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.tomato.R$id;
import com.one.tomato.entity.PeriDetailBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.mvp.p080ui.peripheral.adapter.NewPostImageItemAdapter;
import com.one.tomato.thirdpart.domain.DomainServer;
import com.one.tomato.thirdpart.recyclerview.BaseLinearLayoutManager;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DisplayMetricsUtils;
import com.one.tomato.utils.PostUtils;
import com.one.tomato.utils.RxUtils;
import com.totfq.liverr.R;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity */
/* compiled from: PeripheralDetailActivity.kt */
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

    /* renamed from: com.one.tomato.mvp.ui.peripheral.view.PeripheralDetailActivity$Companion */
    /* compiled from: PeripheralDetailActivity.kt */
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
            rightTV2.setText("举报");
        }
        TextView rightTV3 = getRightTV();
        if (rightTV3 != null) {
            rightTV3.setOnClickListener(new PeripheralDetailActivity$initView$1(this));
        }
        RelativeLayout relativeLayout = (RelativeLayout) _$_findCachedViewById(R$id.relate_open);
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new PeripheralDetailActivity$initView$2(this));
        }
        TextView textView = (TextView) _$_findCachedViewById(R$id.text_collect);
        if (textView != null) {
            textView.setOnClickListener(new PeripheralDetailActivity$initView$3(this));
        }
        String string = AppUtil.getString(R.string.peri_tiishi);
        if (string instanceof String) {
            SpannableString spannableString = new SpannableString(string);
            spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#5B92E1")), StringsKt__StringsKt.indexOf$default((CharSequence) string, "》", 0, false, 6, (Object) null) + 1, string.length(), 18);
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
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "image_recycle");
        this.adapter = new NewPostImageItemAdapter(this, recyclerView);
        NewPostImageItemAdapter newPostImageItemAdapter = this.adapter;
        if (newPostImageItemAdapter != null) {
            newPostImageItemAdapter.setLoadImageType(1);
        }
        BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(this, 0, false);
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(baseLinearLayoutManager);
        }
        this.pageSnapHelper = new PagerSnapHelper();
        PagerSnapHelper pagerSnapHelper = this.pageSnapHelper;
        if (pagerSnapHelper != null) {
            pagerSnapHelper.attachToRecyclerView((RecyclerView) _$_findCachedViewById(R$id.image_recycle));
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView3 != null) {
            recyclerView3.setHasFixedSize(true);
        }
        baseLinearLayoutManager.setItemPrefetchEnabled(true);
        baseLinearLayoutManager.setInitialPrefetchItemCount(2);
        RecyclerView recyclerView4 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView4 != null) {
            recyclerView4.setAdapter(this.adapter);
        }
        RecyclerView recyclerView5 = (RecyclerView) _$_findCachedViewById(R$id.image_recycle);
        if (recyclerView5 != null) {
            recyclerView5.addOnScrollListener(new PeripheralDetailActivity$initRecycler$1(this, baseLinearLayoutManager));
        }
        NewPostImageItemAdapter newPostImageItemAdapter2 = this.adapter;
        if (newPostImageItemAdapter2 != null) {
            newPostImageItemAdapter2.setOnItemClickListener(new PeripheralDetailActivity$initRecycler$2(this));
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        Intent intent = getIntent();
        this.uid = intent != null ? intent.getStringExtra("uid") : null;
        request();
    }

    /* access modifiers changed from: private */
    public final void updateData(PeriDetailBean periDetailBean2) {
        if (periDetailBean2 != null) {
            this.periDetailBean = periDetailBean2;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(PostUtils.INSTANCE.createImageBeanList(periDetailBean2.getImgUrl()));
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
            int i = DBUtil.getSystemParam().buildingGirlThreshold;
            if (i == 0) {
                i = 4;
            }
            if (transferVip() < i || i == 5) {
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
                    textView3.setText(periDetailBean2.getProvince() + periDetailBean2.getCity() + periDetailBean2.getAddress());
                }
                TextView textView4 = (TextView) _$_findCachedViewById(R$id.text_tel);
                if (textView4 != null) {
                    String contact = periDetailBean2.getContact();
                    if (contact == null) {
                        contact = "";
                    }
                    textView4.setText(contact);
                }
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R$id.text_peri_price);
            if (textView5 != null) {
                textView5.setText(AppUtil.getString(R.string.peri_price) + periDetailBean2.getPrice());
            }
            TextView textView6 = (TextView) _$_findCachedViewById(R$id.text_service);
            if (textView6 != null) {
                String service = periDetailBean2.getService();
                if (service == null) {
                    service = "";
                }
                textView6.setText(service);
            }
            AppCompatRatingBar appCompatRatingBar = (AppCompatRatingBar) _$_findCachedViewById(R$id.rating_bar);
            if (appCompatRatingBar != null) {
                appCompatRatingBar.setRating((float) periDetailBean2.getStarNum());
            }
            TextView textView7 = (TextView) _$_findCachedViewById(R$id.text_peri_appropriate);
            if (textView7 != null) {
                textView7.setText(AppUtil.getString(R.string.peri_appro) + periDetailBean2.getAddress());
            }
            TextView textView8 = (TextView) _$_findCachedViewById(R$id.text_detail);
            if (textView8 != null) {
                String verifyDetail = periDetailBean2.getVerifyDetail();
                if (verifyDetail == null) {
                    verifyDetail = "";
                }
                textView8.setText(verifyDetail);
            }
            TextView textView9 = (TextView) _$_findCachedViewById(R$id.text_choose_area);
            if (textView9 != null) {
                String city = periDetailBean2.getCity();
                if (city == null) {
                    city = "";
                }
                textView9.setText(city);
            }
            TextView textView10 = (TextView) _$_findCachedViewById(R$id.text_title);
            if (textView10 != null) {
                String title = periDetailBean2.getTitle();
                if (title == null) {
                    title = "";
                }
                textView10.setText(title);
            }
            TextView textView11 = (TextView) _$_findCachedViewById(R$id.text_comment);
            if (textView11 != null) {
                String niceInfo = periDetailBean2.getNiceInfo();
                if (niceInfo == null) {
                    niceInfo = "";
                }
                textView11.setText(niceInfo);
            }
            TextView textView12 = (TextView) _$_findCachedViewById(R$id.text_peri_appropriate);
            if (textView12 != null) {
                textView12.setText(AppUtil.getString(R.string.peri_appro) + periDetailBean2.getEnvironment());
            }
            updateCollect();
        }
    }

    /* access modifiers changed from: private */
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

    /* access modifiers changed from: private */
    public final void updateCollect() {
        PeriDetailBean periDetailBean2 = this.periDetailBean;
        if (periDetailBean2 == null || !periDetailBean2.isFavorFlag()) {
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
        ApiImplService.Companion.getApiImplService().requestPeriDetail(this.uid, DBUtil.getMemberId()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).compose(RxUtils.schedulersTransformer()).doOnSubscribe(new PeripheralDetailActivity$request$1(this)).subscribe(new PeripheralDetailActivity$request$2(this));
    }

    /* access modifiers changed from: private */
    public final void requestCollect() {
        PeriDetailBean periDetailBean2 = this.periDetailBean;
        String str = (periDetailBean2 == null || !periDetailBean2.isFavorFlag()) ? "/app/lf/addFavor" : "/app/lf/cancelFavor";
        ApiImplService apiImplService = ApiImplService.Companion.getApiImplService();
        StringBuilder sb = new StringBuilder();
        DomainServer instance = DomainServer.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "DomainServer.getInstance()");
        sb.append(instance.getServerUrl());
        sb.append(str);
        apiImplService.requestPeriCollect(sb.toString(), DBUtil.getMemberId(), this.uid).compose(RxUtils.schedulersTransformer()).compose(RxUtils.bindToLifecycler((RxAppCompatActivity) this)).doOnSubscribe(new PeripheralDetailActivity$requestCollect$1(this)).subscribe(new PeripheralDetailActivity$requestCollect$2(this));
    }
}
