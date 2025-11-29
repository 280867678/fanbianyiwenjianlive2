package com.slzhibo.library.ui.view.dialog;

import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.GiftWallEntity;
import com.slzhibo.library.model.GiftWallEntity.GiftWallGiftItemEntity;
import com.slzhibo.library.model.H5WebDataEntity;
import com.slzhibo.library.ui.adapter.GiftWallAdapter;
import com.slzhibo.library.ui.adapter.GiftWallAnchorRankingAdapter;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.divider.RVDividerLinear;
import com.slzhibo.library.ui.view.emptyview.RecyclerIncomeEmptyView;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class GiftWallDialog extends BaseBottomDialogFragment {
    private final int CONTENT_TYPE_1 = 1;
    private final int CONTENT_TYPE_2 = 2;
    private final int CONTENT_TYPE_3 = 3;
    private String anchorAppId;
    private AnchorEntity anchorEntity;
    private String anchorId;
    private GiftWallAnchorRankingAdapter anchorRankingAdapter;
    private int contentType = 1;
    private List<GiftWallGiftItemEntity> giftList = null;
    private GiftWallAdapter giftWallAdapter;
    private boolean isDimAmount = false;
    private ImageView ivAvatar;
    private ImageView ivClose;
    private ImageView ivHelp;
    private LinearLayout llGiftWallBg;
    private RecyclerView recyclerViewGift;
    private RecyclerView recyclerViewRanking;
    private TextView tvAnchorNickname;
    private TextView tvDialogTitle;
    private TextView tvLightCount;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private TextView tvRanking;
    private TextView tvRankingTop;
    private Html5WebView webViewDesc;

    protected double getHeightScale() {
        return 0.6d;
    }

    public static GiftWallDialog newInstance(AnchorEntity anchorEntity) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        anchorEntity = new GiftWallDialog();
        anchorEntity.setArguments(bundle);
        return anchorEntity;
    }

    public static GiftWallDialog newInstance(AnchorEntity anchorEntity, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable(ConstantUtils.RESULT_ITEM, anchorEntity);
        bundle.putBoolean(ConstantUtils.RESULT_FLAG, z);
        anchorEntity = new GiftWallDialog();
        anchorEntity.setArguments(bundle);
        return anchorEntity;
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_achieve_gift_wall_view;
    }

    public void getBundle(Bundle bundle) {
        super.getBundle(bundle);
        this.anchorEntity = (AnchorEntity) bundle.getParcelable(ConstantUtils.RESULT_ITEM);
        this.isDimAmount = bundle.getBoolean(ConstantUtils.RESULT_FLAG, false);
    }

    protected void initView(View view) {
        this.ivClose = (ImageView) view.findViewById(R.id.iv_close);
        this.ivHelp = (ImageView) view.findViewById(R.id.iv_help);
        this.ivAvatar = (ImageView) view.findViewById(R.id.iv_avatar);
        this.tvLoading = (TextView) view.findViewById(R.id.tv_loading);
        this.tvLoadingFail = (TextView) view.findViewById(R.id.tv_loading_fail);
        this.tvDialogTitle = (TextView) view.findViewById(R.id.tv_dialog_title);
        this.tvAnchorNickname = (TextView) view.findViewById(R.id.tv_anchor_nickname);
        this.tvLightCount = (TextView) view.findViewById(R.id.tv_light_count);
        this.tvRanking = (TextView) view.findViewById(R.id.tv_ranking);
        this.tvRankingTop = (TextView) view.findViewById(R.id.tv_ranking_top);
        this.llGiftWallBg = (LinearLayout) view.findViewById(R.id.ll_gift_wall_bg);
        this.recyclerViewGift = (RecyclerView) view.findViewById(R.id.recycler_view_gift);
        this.recyclerViewRanking = (RecyclerView) view.findViewById(R.id.recycler_view_ranking);
        this.webViewDesc = (Html5WebView) view.findViewById(R.id.web_view);
        this.webViewDesc.getSettings().setLoadWithOverviewMode(false);
        this.webViewDesc.getSettings().setUseWideViewPort(false);
        initGiftAdapter();
        initRankingAdapter();
    }

    public void onResume() {
        super.onResume();
        sendGiftRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.ivClose.setOnClickListener(new -$$Lambda$GiftWallDialog$tdOLXGgWenUo3slnc4MetZi-Zvg());
        this.tvRankingTop.setOnClickListener(new -$$Lambda$GiftWallDialog$nv-RHSq3RKkr2KQ2O_UcdX6iXMo());
        this.ivHelp.setOnClickListener(new -$$Lambda$GiftWallDialog$9AIbt-7JxB2OppgghCZ_zndrnds());
        this.tvLoadingFail.setOnClickListener(new -$$Lambda$GiftWallDialog$GaHigBEP_srMdqeQf_LfZV0vV3w());
    }

    public /* synthetic */ void lambda$initListener$0$GiftWallDialog(View view) {
        if (this.contentType == 1) {
            dismiss();
            return;
        }
        this.contentType = 1;
        showContentView();
    }

    public /* synthetic */ void lambda$initListener$1$GiftWallDialog(View view) {
        sendAnchorRankingRequest();
    }

    public /* synthetic */ void lambda$initListener$2$GiftWallDialog(View view) {
        sendDescRequest();
    }

    public /* synthetic */ void lambda$initListener$3$GiftWallDialog(View view) {
        view = this.contentType;
        if (view == 1) {
            sendGiftRequest();
        } else if (view == 2) {
            sendAnchorRankingRequest();
        } else if (view == 3) {
            sendDescRequest();
        }
    }

    public float getDimAmount() {
        return this.isDimAmount ? super.getDimAmount() : 0.0f;
    }

    private void initGiftAdapter() {
        this.giftWallAdapter = new GiftWallAdapter(R.layout.fq_item_grid_achieve_gift_wall_view);
        this.recyclerViewGift.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.recyclerViewGift.setHasFixedSize(true);
        this.recyclerViewGift.setAdapter(this.giftWallAdapter);
        this.giftWallAdapter.bindToRecyclerView(this.recyclerViewGift);
    }

    private void initRankingAdapter() {
        this.anchorRankingAdapter = new GiftWallAnchorRankingAdapter(R.layout.fq_item_list_achieve_anchor_ranking_view);
        this.recyclerViewRanking.setLayoutManager(new LinearLayoutManager(this.mContext));
        this.recyclerViewRanking.addItemDecoration(new RVDividerLinear(this.mContext, R.color.fq_color_transparent, 16.0f));
        this.recyclerViewRanking.setHasFixedSize(true);
        this.recyclerViewRanking.setAdapter(this.anchorRankingAdapter);
        this.anchorRankingAdapter.bindToRecyclerView(this.recyclerViewRanking);
        this.giftWallAdapter.setEmptyView(new RecyclerIncomeEmptyView(this.mContext, 100));
    }

    private void showContentView() {
        int i = 4;
        this.tvLoading.setVisibility(4);
        this.tvLoadingFail.setVisibility(4);
        this.llGiftWallBg.setVisibility(this.contentType == 1 ? 0 : 4);
        this.recyclerViewRanking.setVisibility(this.contentType == 2 ? 0 : 4);
        this.webViewDesc.setVisibility(this.contentType == 3 ? 0 : 4);
        this.ivClose.setImageResource(this.contentType == 1 ? R.drawable.fq_ic_achieve_close_black : R.drawable.fq_ic_achieve_back_black);
        this.tvDialogTitle.setText(getDialogTitle(this.contentType));
        ImageView imageView = this.ivHelp;
        if (this.contentType == 1) {
            i = 0;
        }
        imageView.setVisibility(i);
    }

    private void showLoading(int i) {
        this.contentType = i;
        int i2 = 0;
        this.tvLoading.setVisibility(0);
        this.tvLoadingFail.setVisibility(4);
        this.llGiftWallBg.setVisibility(4);
        this.recyclerViewRanking.setVisibility(4);
        this.webViewDesc.setVisibility(4);
        this.ivClose.setImageResource(i == 1 ? R.drawable.fq_ic_achieve_close_black : R.drawable.fq_ic_achieve_back_black);
        this.tvDialogTitle.setText(getDialogTitle(i));
        ImageView imageView = this.ivHelp;
        if (i != 1) {
            i2 = 4;
        }
        imageView.setVisibility(i2);
    }

    private void showFailView() {
        this.tvLoadingFail.setVisibility(0);
        this.tvLoading.setVisibility(4);
        this.llGiftWallBg.setVisibility(4);
        this.recyclerViewRanking.setVisibility(4);
        this.webViewDesc.setVisibility(4);
    }

    private void sendGiftRequest() {
        ObservableSource onErrorResumeNext;
        BaseUserEntity baseUserEntity = this.anchorEntity;
        String str = "";
        this.anchorId = baseUserEntity == null ? str : baseUserEntity.userId;
        baseUserEntity = this.anchorEntity;
        if (baseUserEntity != null) {
            str = baseUserEntity.appId;
        }
        this.anchorAppId = str;
        ApiService apiService = ApiRetrofit.getInstance().getApiService();
        List list = this.giftList;
        if (list == null) {
            onErrorResumeNext = apiService.getGiftWallListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<GiftWallGiftItemEntity>>() {
            }).onErrorResumeNext(new HttpResultFunction());
        } else {
            onErrorResumeNext = Observable.just(list);
        }
        Observable.zip(onErrorResumeNext, apiService.getGiftWallService(new RequestParams().getAnchorIdParams(this.anchorId)).map(new ServerResultFunction<GiftWallEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()), new BiFunction<List<GiftWallGiftItemEntity>, GiftWallEntity, GiftWallEntity>() {
            public GiftWallEntity apply(List<GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) throws Exception {
                return GiftWallDialog.this.getGiftWallEntity(list, giftWallEntity);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<GiftWallEntity>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(1);
            }

            public void accept(GiftWallEntity giftWallEntity) {
                if (giftWallEntity != null) {
                    GlideUtils.loadAvatar(GiftWallDialog.this.mContext, GiftWallDialog.this.ivAvatar, giftWallEntity.avatar);
                    GiftWallDialog.this.tvAnchorNickname.setText(giftWallEntity.name);
                    GiftWallDialog.this.tvRanking.setText(GiftWallDialog.this.getString(R.string.fq_achieve_ranking_num, new Object[]{giftWallEntity.getRankStr()}));
                    GiftWallDialog.this.tvLightCount.setText(Html.fromHtml(GiftWallDialog.this.getString(R.string.fq_achieve_gift_wall_light_color, new Object[]{String.valueOf(giftWallEntity.getGiftLightCount())})));
                    GiftWallDialog.this.giftWallAdapter.setNewData(giftWallEntity.giftList);
                    GiftWallDialog.this.showContentView();
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    private void sendAnchorRankingRequest() {
        ApiRetrofit.getInstance().getApiService().getGiftWallAnchorListService(new RequestParams().getAppIdParams(this.anchorAppId)).map(new ServerResultFunction<List<GiftWallEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<List<GiftWallEntity>>(this.mContext) {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(2);
            }

            public void accept(List<GiftWallEntity> list) {
                if (list == null) {
                    return;
                }
                if (!list.isEmpty()) {
                    GiftWallDialog.this.anchorRankingAdapter.setNewData(list);
                    GiftWallDialog.this.showContentView();
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    private void sendDescRequest() {
        ApiRetrofit.getInstance().getApiService().getAppParamConfigService(new RequestParams().getCodeParams(ConstantUtils.APP_PARAM_GIFT_WALL_RULE)).map(new ServerResultFunction<H5WebDataEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<H5WebDataEntity>() {
            public void onSubscribe(Disposable disposable) {
                super.onSubscribe(disposable);
                GiftWallDialog.this.showLoading(3);
            }

            public void accept(H5WebDataEntity h5WebDataEntity) {
                if (h5WebDataEntity != null) {
                    GiftWallDialog.this.showContentView();
                    GiftWallDialog.this.webViewDesc.loadDataWithUrl(h5WebDataEntity.value);
                }
            }

            public void onError(Throwable th) {
                super.onError(th);
                GiftWallDialog.this.showFailView();
            }
        });
    }

    private GiftWallEntity getGiftWallEntity(List<GiftWallGiftItemEntity> list, GiftWallEntity giftWallEntity) {
        this.giftList = list;
        String str = "0";
        String str2 = "";
        BaseUserEntity baseUserEntity;
        if (giftWallEntity == null) {
            giftWallEntity = new GiftWallEntity();
            baseUserEntity = this.anchorEntity;
            giftWallEntity.avatar = baseUserEntity == null ? str2 : baseUserEntity.avatar;
            baseUserEntity = this.anchorEntity;
            giftWallEntity.name = baseUserEntity == null ? str2 : baseUserEntity.nickname;
            giftWallEntity.markIds = str2;
            giftWallEntity.rank = 0;
            giftWallEntity.num = str;
            giftWallEntity.giftList = formatGiftWallListLight(list);
            return giftWallEntity;
        } else if (TextUtils.isEmpty(giftWallEntity.markIds)) {
            GiftWallEntity giftWallEntity2 = new GiftWallEntity();
            baseUserEntity = this.anchorEntity;
            giftWallEntity2.avatar = baseUserEntity == null ? str2 : baseUserEntity.avatar;
            baseUserEntity = this.anchorEntity;
            giftWallEntity2.name = baseUserEntity == null ? str2 : baseUserEntity.nickname;
            giftWallEntity2.markIds = str2;
            giftWallEntity2.num = str;
            giftWallEntity2.rank = giftWallEntity.rank;
            giftWallEntity2.giftList = formatGiftWallListLight(list);
            return giftWallEntity2;
        } else {
            GiftWallEntity giftWallEntity3 = new GiftWallEntity();
            BaseUserEntity baseUserEntity2 = this.anchorEntity;
            giftWallEntity3.avatar = baseUserEntity2 == null ? giftWallEntity.avatar : baseUserEntity2.avatar;
            baseUserEntity2 = this.anchorEntity;
            giftWallEntity3.name = baseUserEntity2 == null ? giftWallEntity.name : baseUserEntity2.nickname;
            giftWallEntity3.markIds = giftWallEntity.markIds;
            giftWallEntity3.rank = giftWallEntity.rank;
            giftWallEntity3.num = giftWallEntity.num;
            if (list != null) {
                if (list.isEmpty() == null) {
                    giftWallEntity = giftWallEntity3.markIds;
                    Collection arrayList = new ArrayList();
                    Collection arrayList2 = new ArrayList();
                    for (GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
                        CharSequence charSequence = giftWallGiftItemEntity.markId;
                        boolean z = true;
                        if (giftWallEntity.contains(giftWallEntity3.getUnitCommaStr())) {
                            boolean z2 = false;
                            for (CharSequence equals : TextUtils.split(giftWallEntity, giftWallEntity3.getUnitCommaStr())) {
                                if (TextUtils.equals(equals, charSequence)) {
                                    z2 = true;
                                }
                            }
                            z = z2;
                        } else if (!TextUtils.equals(giftWallEntity, charSequence)) {
                            z = false;
                        }
                        giftWallGiftItemEntity.isLight = z;
                    }
                    for (GiftWallGiftItemEntity giftWallGiftItemEntity2 : list) {
                        if (giftWallGiftItemEntity2.isLight) {
                            arrayList.add(giftWallGiftItemEntity2);
                        } else {
                            arrayList2.add(giftWallGiftItemEntity2);
                        }
                    }
                    list = new ArrayList();
                    list.addAll(arrayList);
                    list.addAll(arrayList2);
                    giftWallEntity3.giftList = list;
                    return giftWallEntity3;
                }
            }
            giftWallEntity3.giftList = new ArrayList();
            return giftWallEntity3;
        }
    }

    private List<GiftWallGiftItemEntity> formatGiftWallListLight(List<GiftWallGiftItemEntity> list) {
        if (list == null) {
            return new ArrayList();
        }
        for (GiftWallGiftItemEntity giftWallGiftItemEntity : list) {
            giftWallGiftItemEntity.isLight = false;
        }
        return list;
    }

    private String getDialogTitle(int i) {
        if (i == 2) {
            return getString(R.string.fq_achieve_top_50);
        }
        if (i != 3) {
            return getString(R.string.fq_achieve_he_gift_wall);
        }
        return getString(R.string.fq_achieve_gift_wall_desc);
    }

    public void setAnchorEntity(AnchorEntity anchorEntity) {
        this.anchorEntity = anchorEntity;
    }
}
