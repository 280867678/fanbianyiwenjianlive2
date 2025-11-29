package com.slzhibo.library.ui.view.headview;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.ConvertUtils;
import com.luck.picture.lib.config.PictureConfig;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.ApiService;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.BaseUserEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LabelEntity;
import com.slzhibo.library.model.LiveEntity;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.ml.MLTypeTagActivity;
import com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.ui.adapter.MLTypeTagAdapter;
import com.slzhibo.library.ui.view.dialog.MLTypeTagDialog;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow;
import com.slzhibo.library.ui.view.widget.pop.basepopup.BasePopupWindow$OnDismissListener;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class MLHomeHotHeadView extends LinearLayout {
    private List<LabelEntity> dataList;
    private boolean isAuthAnchor = false;
    protected ApiService mApiService;
    private Context mContext;
    private RecyclerView rvTypeTag;
    private MLTypeTagAdapter typeTagAdapter;
    private MLTypeTagDialog typeTagDialog = null;

    public MLHomeHotHeadView(Context context) {
        super(context);
        initView(context);
    }

    public MLHomeHotHeadView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    private void initView(Context context) {
        LinearLayout.inflate(context, R.layout.fq_ml_layout_head_view_hot, this);
        this.mContext = context;
        this.mApiService = ApiRetrofit.getInstance().getApiService();
        this.rvTypeTag = (RecyclerView) findViewById(R.id.rv_type_tag);
        initTypeTagAdapter();
        initTypeTagDialog();
        setVisibility(8);
    }

    public void initTypeTagDataList(List<LabelEntity> list) {
        if (list != null) {
            if (!list.isEmpty()) {
                setVisibility(0);
                this.dataList = list;
                this.typeTagDialog.updateDataList(getTypeTagDataList(list, true));
                this.typeTagAdapter.setNewData(getTypeTagDataList(list, false));
                return;
            }
        }
        setVisibility(8);
    }

    public void typeTagDialogDismiss() {
        BasePopupWindow basePopupWindow = this.typeTagDialog;
        if (basePopupWindow != null && basePopupWindow.isShowing()) {
            this.typeTagDialog.dismiss();
        }
    }

    private void initTypeTagAdapter() {
        this.typeTagAdapter = new MLTypeTagAdapter(R.layout.fq_ml_item_grid_tag_view);
        this.rvTypeTag.setLayoutManager(new GridLayoutManager(this.mContext, 5));
        this.rvTypeTag.setHasFixedSize(true);
        this.rvTypeTag.setNestedScrollingEnabled(false);
        this.rvTypeTag.setAdapter(this.typeTagAdapter);
        this.typeTagAdapter.bindToRecyclerView(this.rvTypeTag);
        this.typeTagAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LabelEntity labelEntity = (LabelEntity) baseQuickAdapter.getItem(i);
                if (labelEntity != null) {
                    if (labelEntity.isMoreTypeTag()) {
                        labelEntity.isSelected ^= 1;
                        baseQuickAdapter.setData(i, labelEntity);
                        baseQuickAdapter = labelEntity.isSelected;
                        if (MLHomeHotHeadView.this.typeTagDialog != null) {
                            if (baseQuickAdapter != null) {
                                MLHomeHotHeadView.this.typeTagDialog.showPopupWindow(MLHomeHotHeadView.this.rvTypeTag);
                            } else {
                                MLHomeHotHeadView.this.typeTagDialog.dismiss();
                            }
                        }
                    } else {
                        MLHomeHotHeadView.this.toSecondTypeTagActivity(labelEntity);
                    }
                }
            }
        });
    }

    private void initTypeTagDialog() {
        this.typeTagDialog = new MLTypeTagDialog(this.mContext);
        this.typeTagDialog.setOnDismissListener(new BasePopupWindow$OnDismissListener() {
            public void onDismiss() {
                Observable.just(MLHomeHotHeadView.this.typeTagAdapter.getData()).flatMap(new Function<List<LabelEntity>, ObservableSource<Integer>>() {
                    public ObservableSource<Integer> apply(List<LabelEntity> list) throws Exception {
                        int i = 0;
                        while (i < list.size()) {
                            if (((LabelEntity) list.get(i)).isMoreTypeTag()) {
                                break;
                            }
                            i++;
                        }
                        i = -1;
                        return Observable.just(Integer.valueOf(i));
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SimpleRxObserver<Integer>() {
                    public void accept(Integer num) {
                        num = num.intValue();
                        if (num != -1) {
                            LabelEntity labelEntity = (LabelEntity) MLHomeHotHeadView.this.typeTagAdapter.getItem(num);
                            labelEntity.isSelected = false;
                            MLHomeHotHeadView.this.typeTagAdapter.setData(num, labelEntity);
                        }
                    }
                });
            }
        });
        this.typeTagDialog.setAdapterItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                LabelEntity labelEntity = (LabelEntity) baseQuickAdapter.getItem(i);
                if (labelEntity != null) {
                    MLHomeHotHeadView.this.typeTagDialogDismiss();
                    MLHomeHotHeadView.this.toSecondTypeTagActivity(labelEntity);
                }
            }
        });
    }

    public void setTypeTagDialogOffsetY(int i) {
        BasePopupWindow basePopupWindow = this.typeTagDialog;
        if (basePopupWindow != null && basePopupWindow.isShowing()) {
            if (i <= 0) {
                if ((-i) <= this.rvTypeTag.getHeight() + ConvertUtils.dp2px(10.0f)) {
                    this.typeTagDialog.update(0, (this.rvTypeTag.getHeight() + this.rvTypeTag.getHeight()) + i);
                    return;
                }
            }
            typeTagDialogDismiss();
        }
    }

    public List<LabelEntity> getTypeTagDataList(List<LabelEntity> list, boolean z) {
        if (list != null) {
            if (!list.isEmpty()) {
                if (list.size() <= 4) {
                    return list;
                }
                if (z) {
                    list = list.subList(5, list.size());
                } else {
                    list = list.subList(false, 5);
                }
                return list;
            }
        }
        return new ArrayList();
    }

    private void toSecondTypeTagActivity(LabelEntity labelEntity) {
        if (!AppUtils.isApiDomainError(this.mContext)) {
            if (labelEntity.isSecondLevelMenuFlag()) {
                Intent intent = new Intent(this.mContext, MLTypeTagActivity.class);
                intent.putParcelableArrayListExtra(ConstantUtils.RESULT_ITEM, getTypeTagList());
                intent.putExtra(ConstantUtils.RESULT_FLAG, getTypeTagIndex(labelEntity.url));
                this.mContext.startActivity(intent);
            } else if (labelEntity.isExternalCoordinateFlag()) {
                if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                    SLLiveSDK.getSingleton().sdkCallbackListener.onSDKCommonCallbackListener(this.mContext, 276, labelEntity.url);
                }
            } else {
                labelEntity = labelEntity.url;
                if (!TextUtils.isEmpty(labelEntity)) {
                    if (labelEntity.startsWith("live://open")) {
                        labelEntity = Uri.parse(labelEntity);
                        String queryParameter = labelEntity.getQueryParameter("type");
                        String queryParameter2 = labelEntity.getQueryParameter("url");
                        if (!TextUtils.isEmpty(queryParameter)) {
                            if (!TextUtils.isEmpty(queryParameter2)) {
                                int i = -1;
                                int hashCode = queryParameter.hashCode();
                                if (hashCode != -1699764744) {
                                    if (hashCode != 3277) {
                                        if (hashCode != 3322092) {
                                            if (hashCode == 3433103) {
                                                if (queryParameter.equals(PictureConfig.EXTRA_PAGE)) {
                                                    i = 0;
                                                }
                                            }
                                        } else if (queryParameter.equals("live")) {
                                            i = 1;
                                        }
                                    } else if (queryParameter.equals("h5")) {
                                        i = 2;
                                    }
                                } else if (queryParameter.equals("externalH5")) {
                                    i = 3;
                                }
                                if (i == 0) {
                                    startActivity(queryParameter2);
                                } else if (i == 1) {
                                    BaseUserEntity liveEntity = new LiveEntity();
                                    liveEntity.liveId = queryParameter2;
                                    labelEntity = this.mContext;
                                    AppUtils.startSLLiveActivity(labelEntity, liveEntity, "2", labelEntity.getString(R.string.fq_hot_list));
                                } else if (i == 2) {
                                    startWebActivity(queryParameter2);
                                } else if (i == 3) {
                                    AppUtils.onSysWebView(this.mContext, queryParameter2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private ArrayList<LabelEntity> getTypeTagList() {
        ArrayList<LabelEntity> arrayList = new ArrayList();
        List<LabelEntity> list = this.dataList;
        if (list == null) {
            return arrayList;
        }
        for (LabelEntity labelEntity : list) {
            if (labelEntity.isSecondLevelMenuFlag()) {
                arrayList.add(labelEntity);
            }
        }
        return arrayList;
    }

    private int getTypeTagIndex(String str) {
        ArrayList typeTagList = getTypeTagList();
        for (int i = 0; i < typeTagList.size(); i++) {
            if (TextUtils.equals(((LabelEntity) typeTagList.get(i)).url, str)) {
                return i;
            }
        }
        return 0;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.Class<? extends com.slzhibo.library.base.BaseActivity> getPageCls(java.lang.String r2) {
        /*
        r1 = this;
        r0 = r2.hashCode();
        switch(r0) {
            case -1810889523: goto L_0x00dc;
            case -1196465104: goto L_0x00d1;
            case -1060275016: goto L_0x00c7;
            case -971181281: goto L_0x00bc;
            case -850620411: goto L_0x00b1;
            case -788049734: goto L_0x00a6;
            case -739475259: goto L_0x009c;
            case 3365974: goto L_0x0092;
            case 20642480: goto L_0x0087;
            case 104336008: goto L_0x007d;
            case 104658994: goto L_0x0071;
            case 553436394: goto L_0x0066;
            case 631598701: goto L_0x005a;
            case 640776100: goto L_0x004e;
            case 689860215: goto L_0x0042;
            case 723112676: goto L_0x0036;
            case 978111542: goto L_0x002b;
            case 1469946593: goto L_0x0020;
            case 1530483664: goto L_0x0015;
            case 2139417906: goto L_0x0009;
            default: goto L_0x0007;
        };
    L_0x0007:
        goto L_0x00e7;
    L_0x0009:
        r0 = "awardDistributionRecord";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0011:
        r2 = 14;
        goto L_0x00e8;
    L_0x0015:
        r0 = "openNoble";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x001d:
        r2 = 2;
        goto L_0x00e8;
    L_0x0020:
        r0 = "myAccount";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0028:
        r2 = 5;
        goto L_0x00e8;
    L_0x002b:
        r0 = "ranking";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0033:
        r2 = 0;
        goto L_0x00e8;
    L_0x0036:
        r0 = "liveNotice";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x003e:
        r2 = 19;
        goto L_0x00e8;
    L_0x0042:
        r0 = "anchorAcademy";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x004a:
        r2 = 12;
        goto L_0x00e8;
    L_0x004e:
        r0 = "awardWinningRecord";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0056:
        r2 = 13;
        goto L_0x00e8;
    L_0x005a:
        r0 = "contribute";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0062:
        r2 = 9;
        goto L_0x00e8;
    L_0x0066:
        r0 = "carShop";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x006e:
        r2 = 3;
        goto L_0x00e8;
    L_0x0071:
        r0 = "goodsShelves";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0079:
        r2 = 16;
        goto L_0x00e8;
    L_0x007d:
        r0 = "myCar";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x0085:
        r2 = 4;
        goto L_0x00e8;
    L_0x0087:
        r0 = "shelfCertification";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x008f:
        r2 = 17;
        goto L_0x00e8;
    L_0x0092:
        r0 = "myLv";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x009a:
        r2 = 6;
        goto L_0x00e8;
    L_0x009c:
        r0 = "watchHistory";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00a4:
        r2 = 7;
        goto L_0x00e8;
    L_0x00a6:
        r0 = "myTittle";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00ae:
        r2 = 10;
        goto L_0x00e8;
    L_0x00b1:
        r0 = "anchorCertification";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00b9:
        r2 = 18;
        goto L_0x00e8;
    L_0x00bc:
        r0 = "anchorLv";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00c4:
        r2 = 8;
        goto L_0x00e8;
    L_0x00c7:
        r0 = "myLive";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00cf:
        r2 = 1;
        goto L_0x00e8;
    L_0x00d1:
        r0 = "myFamily";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00d9:
        r2 = 11;
        goto L_0x00e8;
    L_0x00dc:
        r0 = "goodsPurchased";
        r2 = r2.equals(r0);
        if (r2 == 0) goto L_0x00e7;
    L_0x00e4:
        r2 = 15;
        goto L_0x00e8;
    L_0x00e7:
        r2 = -1;
    L_0x00e8:
        switch(r2) {
            case 0: goto L_0x0123;
            case 1: goto L_0x0120;
            case 2: goto L_0x011d;
            case 3: goto L_0x011a;
            case 4: goto L_0x0117;
            case 5: goto L_0x0114;
            case 6: goto L_0x0111;
            case 7: goto L_0x010e;
            case 8: goto L_0x010b;
            case 9: goto L_0x0108;
            case 10: goto L_0x0105;
            case 11: goto L_0x0102;
            case 12: goto L_0x00ff;
            case 13: goto L_0x00fc;
            case 14: goto L_0x00fc;
            case 15: goto L_0x00f9;
            case 16: goto L_0x00f6;
            case 17: goto L_0x00f3;
            case 18: goto L_0x00f0;
            case 19: goto L_0x00ed;
            default: goto L_0x00eb;
        };
    L_0x00eb:
        r2 = 0;
        return r2;
    L_0x00ed:
        r2 = com.slzhibo.library.ui.activity.mylive.LivePreNoticeActivity.class;
        return r2;
    L_0x00f0:
        r2 = com.slzhibo.library.ui.activity.home.AnchorAuthActivity.class;
        return r2;
    L_0x00f3:
        r2 = com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity.class;
        return r2;
    L_0x00f6:
        r2 = com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity.class;
        return r2;
    L_0x00f9:
        r2 = com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity.class;
        return r2;
    L_0x00fc:
        r2 = com.slzhibo.library.ui.activity.mylive.AwardHistoryActivity.class;
        return r2;
    L_0x00ff:
        r2 = com.slzhibo.library.ui.activity.home.WebViewActivity.class;
        return r2;
    L_0x0102:
        r2 = com.slzhibo.library.ui.activity.mylive.MyClanActivity.class;
        return r2;
    L_0x0105:
        r2 = com.slzhibo.library.ui.activity.mylive.WearCenterActivity.class;
        return r2;
    L_0x0108:
        r2 = com.slzhibo.library.ui.activity.mylive.DedicateTopActivity.class;
        return r2;
    L_0x010b:
        r2 = com.slzhibo.library.ui.activity.mylive.AnchorGradeActivity.class;
        return r2;
    L_0x010e:
        r2 = com.slzhibo.library.ui.activity.mylive.WatchRecordActivity.class;
        return r2;
    L_0x0111:
        r2 = com.slzhibo.library.ui.activity.mylive.UserGradeActivity.class;
        return r2;
    L_0x0114:
        r2 = com.slzhibo.library.ui.activity.mylive.MyAccountActivity.class;
        return r2;
    L_0x0117:
        r2 = com.slzhibo.library.ui.activity.mylive.MyCarActivity.class;
        return r2;
    L_0x011a:
        r2 = com.slzhibo.library.ui.activity.mylive.CarMallActivity.class;
        return r2;
    L_0x011d:
        r2 = com.slzhibo.library.ui.activity.noble.NobilityOpenActivity.class;
        return r2;
    L_0x0120:
        r2 = com.slzhibo.library.ui.activity.mylive.MLMyLiveActivity.class;
        return r2;
    L_0x0123:
        r2 = com.slzhibo.library.ui.activity.home.RankingNewActivity.class;
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.headview.MLHomeHotHeadView.getPageCls(java.lang.String):java.lang.Class<? extends com.slzhibo.library.base.BaseActivity>");
    }

    private void startActivity(String str) {
        if (TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_RANKING)) {
            SLLiveSDK.getSingleton().toRankingActivity(this.mContext, 0);
        } else if (AppUtils.isLogin(this.mContext)) {
            this.isAuthAnchor = TextUtils.equals("1", UserInfoManager.getInstance().getUserRole());
            if (isAnchorLogin(str) && !this.isAuthAnchor) {
                sendAnchorAuthRequest();
            } else if (TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_ANCHOR_CERTIFICATION)) {
                sendAnchorAuthRequest();
            } else if (TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_GOODS_SHELVES)) {
                sendLiveShelfInfoRequest();
            } else {
                Class pageCls = getPageCls(str);
                if (pageCls != null) {
                    Intent intent = new Intent(this.mContext, pageCls);
                    boolean equals = TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_AWARD_WINNING_RECORD);
                    String str2 = ConstantUtils.RESULT_FLAG;
                    if (equals) {
                        intent.putExtra(str2, true);
                    } else if (TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_AWARD_DISTRIBUTION_RECORD)) {
                        intent.putExtra(str2, false);
                    } else if (TextUtils.equals(str, ConstantUtils.HOME_LABEL_TYPE_MY_ANCHOR_ACADEMY) != null) {
                        intent.putExtra("url", AppUtils.getAnchorAcademyH5Url());
                        intent.putExtra("title", this.mContext.getString(R.string.fq_anchor_college));
                    }
                    this.mContext.startActivity(intent);
                }
            }
        }
    }

    private void startWebActivity(String str) {
        Intent intent = new Intent(this.mContext, WebViewActivity.class);
        intent.putExtra("url", str);
        intent.putExtra("title", ConstantUtils.PLACEHOLDER_STR_ONE);
        this.mContext.startActivity(intent);
    }

    private void startActivity(Class<? extends BaseActivity> cls) {
        this.mContext.startActivity(new Intent(this.mContext, cls));
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean isAnchorLogin(java.lang.String r4) {
        /*
        r3 = this;
        r0 = r4.hashCode();
        r1 = 1;
        r2 = 0;
        switch(r0) {
            case -971181281: goto L_0x0046;
            case -850620411: goto L_0x003c;
            case 20642480: goto L_0x0032;
            case 104658994: goto L_0x0028;
            case 631598701: goto L_0x001e;
            case 689860215: goto L_0x0014;
            case 2139417906: goto L_0x000a;
            default: goto L_0x0009;
        };
    L_0x0009:
        goto L_0x0050;
    L_0x000a:
        r0 = "awardDistributionRecord";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x0012:
        r4 = 3;
        goto L_0x0051;
    L_0x0014:
        r0 = "anchorAcademy";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x001c:
        r4 = 2;
        goto L_0x0051;
    L_0x001e:
        r0 = "contribute";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x0026:
        r4 = 1;
        goto L_0x0051;
    L_0x0028:
        r0 = "goodsShelves";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x0030:
        r4 = 4;
        goto L_0x0051;
    L_0x0032:
        r0 = "shelfCertification";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x003a:
        r4 = 5;
        goto L_0x0051;
    L_0x003c:
        r0 = "anchorCertification";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x0044:
        r4 = 6;
        goto L_0x0051;
    L_0x0046:
        r0 = "anchorLv";
        r4 = r4.equals(r0);
        if (r4 == 0) goto L_0x0050;
    L_0x004e:
        r4 = 0;
        goto L_0x0051;
    L_0x0050:
        r4 = -1;
    L_0x0051:
        switch(r4) {
            case 0: goto L_0x0055;
            case 1: goto L_0x0055;
            case 2: goto L_0x0055;
            case 3: goto L_0x0055;
            case 4: goto L_0x0055;
            case 5: goto L_0x0055;
            case 6: goto L_0x0055;
            default: goto L_0x0054;
        };
    L_0x0054:
        return r2;
    L_0x0055:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.headview.MLHomeHotHeadView.isAnchorLogin(java.lang.String):boolean");
    }

    private boolean isApiService() {
        return this.mApiService != null;
    }

    private void sendAnchorAuthRequest() {
        if (isApiService()) {
            this.mApiService.getAnchorAuthService(new RequestParams().getUserIdParams()).map(new ServerResultFunction<AnchorEntity>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBackImpl<AnchorEntity>() {
                public void onSubscribeCallBack(Disposable disposable) {
                    super.onSubscribeCallBack(disposable);
                }

                public void onSuccess(AnchorEntity anchorEntity) {
                    if (anchorEntity != null) {
                        int i = anchorEntity.isChecked;
                        String str = ConstantUtils.AUTH_TYPE;
                        Intent intent;
                        if (i == -2) {
                            intent = new Intent(MLHomeHotHeadView.this.mContext, AnchorAuthActivity.class);
                            intent.putExtra(str, anchorEntity.isChecked);
                            MLHomeHotHeadView.this.mContext.startActivity(intent);
                        } else if (i == -1 || i == 0) {
                            intent = new Intent(MLHomeHotHeadView.this.mContext, AnchorAuthResultActivity.class);
                            intent.putExtra(str, anchorEntity.isChecked);
                            MLHomeHotHeadView.this.mContext.startActivity(intent);
                        } else if (i == 1) {
                            MLHomeHotHeadView.this.isAuthAnchor = true;
                        }
                    }
                }

                public void onError(int i, String str) {
                    super.onError(i, str);
                }
            }, true));
        }
    }

    private void sendLiveShelfInfoRequest() {
        if (isApiService()) {
            this.mApiService.isOpenShopService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<HJShopEntity>() {
            }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBackImpl<HJShopEntity>() {
                public void onSubscribeCallBack(Disposable disposable) {
                    super.onSubscribeCallBack(disposable);
                }

                public void onSuccess(HJShopEntity hJShopEntity) {
                    if (!(hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId))) {
                        if (TextUtils.isEmpty(hJShopEntity.shopId) == null) {
                            MLHomeHotHeadView.this.startActivity(HJProductConfigActivity.class);
                            return;
                        }
                    }
                    MLHomeHotHeadView.this.startActivity(HJApplyOpenActivity.class);
                }

                public void onError(int i, String str) {
                    super.onError(i, str);
                }
            }, true));
        }
    }
}
