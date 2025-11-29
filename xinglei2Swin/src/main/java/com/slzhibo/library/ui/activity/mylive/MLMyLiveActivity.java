package com.slzhibo.library.ui.activity.mylive;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.base.BaseActivity;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.MLSettingInfoEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.model.event.BaseEvent;
import com.slzhibo.library.model.event.LoginEvent;
import com.slzhibo.library.model.event.NobilityOpenEvent;
import com.slzhibo.library.ui.activity.home.AnchorAuthActivity;
import com.slzhibo.library.ui.activity.home.AnchorAuthResultActivity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.activity.ml.MLSetupActivity;
import com.slzhibo.library.ui.activity.noble.NobilityOpenActivity;
import com.slzhibo.library.ui.activity.noble.NobilityPrivilegeActivity;
import com.slzhibo.library.ui.activity.shelf.HJApplyOpenActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductBuyActivity;
import com.slzhibo.library.ui.activity.shelf.HJProductConfigActivity;
import com.slzhibo.library.ui.adapter.MLMyLiveAdapter;
import com.slzhibo.library.ui.adapter.MLMyLiveBigAdapter;
import com.slzhibo.library.ui.presenter.MyLivePresenter;
import com.slzhibo.library.ui.view.dialog.alert.WarnDialog;
import com.slzhibo.library.ui.view.iview.IMyLiveView;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.SysConfigInfoManager;
import com.slzhibo.library.utils.UserInfoManager;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

public class MLMyLiveActivity extends BaseActivity<MyLivePresenter> implements IMyLiveView {
    private final int ADAPTER_DEF_POS = -1;
    private MLMyLiveAdapter anchorAdapter;
    private MLSettingInfoEntity authStatusEntity;
    private MLMyLiveAdapter baseInfoAdapter;
    private CheckBox cbBackgroundPlay;
    private CheckBox cbDisturb;
    private MLMyLiveAdapter interactiveAdapter;
    private boolean isAuthAnchor = false;
    private boolean isOpenLiveShelf = false;
    private View llAnchorBg;
    private RecyclerView rvAnchor;
    private RecyclerView rvBaseInfo;
    private RecyclerView rvInteractive;
    private RecyclerView rvTypeTag;
    private TextView tvInteractiveTitle;
    private MLMyLiveBigAdapter typeTagAdapter;

    public void onLiveHelperAppConfigFail() {
    }

    public void onResultError(int i) {
    }

    public void onUserGradeSuccess(UserEntity userEntity) {
    }

    protected MyLivePresenter createPresenter() {
        return new MyLivePresenter(this.mContext, this);
    }

    protected int getLayoutId() {
        return R.layout.fq_ml_activity_my_live;
    }

    protected View injectStateView() {
        return findViewById(R.id.fl_content_view);
    }

    public void initView(Bundle bundle) {
        setActivityTitle(R.string.fq_my_live);
        this.rvTypeTag = (RecyclerView) findViewById(R.id.rv_type_tag);
        this.rvBaseInfo = (RecyclerView) findViewById(R.id.rv_base_info);
        this.rvInteractive = (RecyclerView) findViewById(R.id.rv_interactive);
        this.rvAnchor = (RecyclerView) findViewById(R.id.rv_anchor);
        this.cbBackgroundPlay = (CheckBox) findViewById(R.id.cb_background_play);
        this.cbDisturb = (CheckBox) findViewById(R.id.cb_no_disturb);
        this.llAnchorBg = findViewById(R.id.ll_anchor_bg);
        this.tvInteractiveTitle = (TextView) findViewById(R.id.tv_interactive_title);
        this.cbBackgroundPlay.setChecked(SysConfigInfoManager.getInstance().isEnableBackgroundPlay());
        initTypeTagAdapter();
        initBaseInfoAdapter();
        initInteractiveAdapter();
        initAnchorAdapter();
        sendRequest();
    }

    public void initListener() {
        super.initListener();
        this.typeTagAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    baseQuickAdapter = menuEntity.menuType;
                    if (baseQuickAdapter != 1) {
                        if (baseQuickAdapter != 2) {
                            if (baseQuickAdapter == 3) {
                                if (AppUtils.isConsumptionPermissionUser(MLMyLiveActivity.this.mContext) != null) {
                                    MLMyLiveActivity.this.startActivityByRestrictionUserLogin(HJProductBuyActivity.class);
                                }
                            }
                        } else if (AppUtils.isConsumptionPermissionUser(MLMyLiveActivity.this.mContext) != null) {
                            baseQuickAdapter = new Intent(MLMyLiveActivity.this.mContext, CarMallActivity.class);
                            baseQuickAdapter.putExtra(ConstantUtils.RESULT_FLAG, false);
                            MLMyLiveActivity.this.startActivity(baseQuickAdapter);
                        }
                    } else if (AppUtils.isConsumptionPermissionUser(MLMyLiveActivity.this.mContext) != null) {
                        if (SysConfigInfoManager.getInstance().isEnableNobilityGuide() != null) {
                            SysConfigInfoManager.getInstance().setEnableNobilityGuide(false);
                            MLMyLiveActivity.this.clearNobilityDot();
                        }
                        if (AppUtils.isNobilityUser() != null) {
                            MLMyLiveActivity.this.startActivity(NobilityPrivilegeActivity.class);
                        } else {
                            MLMyLiveActivity.this.startActivity(NobilityOpenActivity.class);
                        }
                    }
                }
            }
        });
        this.baseInfoAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    baseQuickAdapter = menuEntity.menuType;
                    if (baseQuickAdapter == 4) {
                        MLMyLiveActivity.this.startActivityByRestrictionUserLogin(UserGradeActivity.class);
                    } else if (baseQuickAdapter != 5) {
                        if (baseQuickAdapter == 6) {
                            MLMyLiveActivity.this.startActivityByRestrictionUserLogin(WatchRecordActivity.class);
                        } else if (baseQuickAdapter == 7) {
                            if (AppUtils.isConsumptionPermissionUser(MLMyLiveActivity.this.mContext) != null) {
                                baseQuickAdapter = new Intent(MLMyLiveActivity.this.mContext, MyAccountActivity.class);
                                baseQuickAdapter.putExtra(ConstantUtils.IS_AUTH, MLMyLiveActivity.this.isAuthAnchor);
                                MLMyLiveActivity.this.startActivity(baseQuickAdapter);
                            }
                        }
                    } else if (AppUtils.isLogin(MLMyLiveActivity.this.mContext) != null) {
                        ((MyLivePresenter) MLMyLiveActivity.this.mPresenter).onAnchorAuth();
                    }
                }
            }
        });
        this.interactiveAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    switch (menuEntity.menuType) {
                        case 8:
                            MLMyLiveActivity.this.startActivityByLogin(MyTicketActivity.class);
                            break;
                        case 9:
                            baseQuickAdapter = MLMyLiveActivity.this;
                            baseQuickAdapter.updateAdapterDot(baseQuickAdapter.interactiveAdapter, 9, false);
                            baseQuickAdapter = new Intent(MLMyLiveActivity.this.mContext, AwardHistoryActivity.class);
                            baseQuickAdapter.putExtra(ConstantUtils.RESULT_FLAG, true);
                            MLMyLiveActivity.this.startActivity(baseQuickAdapter);
                            break;
                        case 10:
                            MLMyLiveActivity.this.startActivityByRestrictionUserLogin(WearCenterActivity.class);
                            break;
                        default:
                            break;
                    }
                }
            }
        });
        this.anchorAdapter.setOnItemClickListener(new OnItemClickListener() {
            public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MenuEntity menuEntity = (MenuEntity) baseQuickAdapter.getItem(i);
                if (menuEntity != null) {
                    baseQuickAdapter = menuEntity.menuType;
                    view = ConstantUtils.RESULT_FLAG;
                    i = "title";
                    String str = "url";
                    switch (baseQuickAdapter) {
                        case 11:
                            baseQuickAdapter = new Intent(MLMyLiveActivity.this.mContext, WebViewActivity.class);
                            baseQuickAdapter.putExtra(str, AppUtils.getAnchorAcademyH5Url());
                            baseQuickAdapter.putExtra(i, MLMyLiveActivity.this.getString(R.string.fq_anchor_college));
                            MLMyLiveActivity.this.startActivity(baseQuickAdapter);
                            break;
                        case 12:
                            MLMyLiveActivity.this.startActivityByLogin(AnchorGradeActivity.class);
                            break;
                        case 13:
                            if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                                SLLiveSDK.getSingleton().sdkCallbackListener.onIncomeWithdrawalListener(MLMyLiveActivity.this.mContext);
                                break;
                            }
                            break;
                        case 14:
                            MLMyLiveActivity.this.startActivityByLogin(DedicateTopActivity.class);
                            break;
                        case 15:
                            MLMyLiveActivity.this.startActivityByLogin(HouseSettingActivity.class);
                            break;
                        case 16:
                            MLMyLiveActivity.this.startActivityByLogin(BannedSettingActivity.class);
                            break;
                        case 17:
                            MLMyLiveActivity.this.startActivityByLogin(LivePreNoticeActivity.class);
                            break;
                        case 18:
                            if (MLMyLiveActivity.this.isOpenLiveShelf == null) {
                                ((MyLivePresenter) MLMyLiveActivity.this.mPresenter).onSendLiveShelfInfo(new ResultCallBack<HJShopEntity>() {
                                    public void onError(int i, String str) {
                                    }

                                    public void onSuccess(HJShopEntity hJShopEntity) {
                                        if (!(hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId))) {
                                            if (TextUtils.isEmpty(hJShopEntity.shopId) == null) {
                                                MLMyLiveActivity.this.updateLiveShelfStatus(true);
                                                MLMyLiveActivity.this.startActivityByLogin(HJProductConfigActivity.class);
                                                return;
                                            }
                                        }
                                        MLMyLiveActivity.this.updateLiveShelfStatus(false);
                                        MLMyLiveActivity.this.startActivityByLogin(HJApplyOpenActivity.class);
                                    }
                                }, 1);
                                break;
                            } else {
                                MLMyLiveActivity.this.startActivityByLogin(HJProductConfigActivity.class);
                                break;
                            }
                        case 19:
                            baseQuickAdapter = MLMyLiveActivity.this;
                            baseQuickAdapter.updateAdapterDot(baseQuickAdapter.anchorAdapter, 19, false);
                            baseQuickAdapter = new Intent(MLMyLiveActivity.this.mContext, AwardHistoryActivity.class);
                            baseQuickAdapter.putExtra(view, false);
                            MLMyLiveActivity.this.startActivity(baseQuickAdapter);
                            break;
                        case 20:
                            MLMyLiveActivity.this.toBusinessIncomeActivity();
                            break;
                        case 21:
                            MLMyLiveActivity.this.startActivityByLogin(MyClanActivity.class);
                            break;
                        case 22:
                            if (MLMyLiveActivity.this.authStatusEntity != null) {
                                if (MLMyLiveActivity.this.authStatusEntity.isVideoCallIsFrozen() == null) {
                                    baseQuickAdapter = NumberUtils.string2int(MLMyLiveActivity.this.authStatusEntity.auditStatus);
                                    if (baseQuickAdapter != 2) {
                                        i = new Intent(MLMyLiveActivity.this.mContext, MLSetupActivity.class);
                                        i.putExtra(view, baseQuickAdapter);
                                        if (baseQuickAdapter == 3) {
                                            i.putExtra(ConstantUtils.RESULT_ITEM, MLMyLiveActivity.this.authStatusEntity.rejectReason);
                                        }
                                        MLMyLiveActivity.this.startActivity(i);
                                        break;
                                    }
                                    ((MyLivePresenter) MLMyLiveActivity.this.mPresenter).getLiveHelperAppConfig();
                                    return;
                                }
                                MLMyLiveActivity.this.showToast(R.string.fq_ml_permissions_frozen_tips);
                                return;
                            }
                            MLMyLiveActivity.this.showToast(R.string.fq_ml_permissions_frozen_tips);
                            return;
                        case 23:
                            baseQuickAdapter = SysConfigInfoManager.getInstance().getAnchorDataCenterUrl();
                            view = new Intent(MLMyLiveActivity.this.mContext, WebViewActivity.class);
                            view.putExtra(str, baseQuickAdapter);
                            view.putExtra(i, MLMyLiveActivity.this.getString(R.string.fq_sj_live_data));
                            MLMyLiveActivity.this.startActivity(view);
                            break;
                        default:
                            break;
                    }
                }
            }
        });
        this.cbBackgroundPlay.setOnCheckedChangeListener(new OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                SysConfigInfoManager.getInstance().setEnableBackgroundPlay(z);
            }
        });
    }

    public void onDataSuccess(MyLiveEntity myLiveEntity) {
        if (myLiveEntity != null) {
            SysConfigInfoManager.getInstance().setEnableCar(myLiveEntity.openCar);
            UserInfoManager.getInstance().setNobilityType(myLiveEntity.nobilityType);
            UserInfoManager.getInstance().setExpGrade(myLiveEntity.expGrade);
            this.isAuthAnchor = TextUtils.equals("1", myLiveEntity.role);
            this.typeTagAdapter.setNewData(getTypeTagList(myLiveEntity.openCar));
            this.baseInfoAdapter.setNewData(getBaseInfoList(myLiveEntity.expGrade));
            this.interactiveAdapter.setNewData(getInteractiveList());
            ((MyLivePresenter) this.mPresenter).getUnReadFlag(true, new ResultCallBack<MessageDetailEntity>() {
                public void onError(int i, String str) {
                }

                public void onSuccess(MessageDetailEntity messageDetailEntity) {
                    if (!(messageDetailEntity == null || messageDetailEntity.isUnReadFlag() == null)) {
                        messageDetailEntity = MLMyLiveActivity.this;
                        messageDetailEntity.updateAdapterDot(messageDetailEntity.interactiveAdapter, 9, true);
                    }
                }
            });
            if (this.isAuthAnchor) {
                this.llAnchorBg.setVisibility(0);
                this.anchorAdapter.setNewData(getAnchorList());
                ((MyLivePresenter) this.mPresenter).getAnchorGradeData();
                ((MyLivePresenter) this.mPresenter).sendMLAuthStatusRequest();
                ((MyLivePresenter) this.mPresenter).getUnReadFlag(false, new ResultCallBack<MessageDetailEntity>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(MessageDetailEntity messageDetailEntity) {
                        if (!(messageDetailEntity == null || messageDetailEntity.isUnReadFlag() == null)) {
                            messageDetailEntity = MLMyLiveActivity.this;
                            messageDetailEntity.updateAdapterDot(messageDetailEntity.anchorAdapter, 19, true);
                        }
                    }
                });
                ((MyLivePresenter) this.mPresenter).onSendLiveShelfInfo(new ResultCallBack<HJShopEntity>() {
                    public void onError(int i, String str) {
                    }

                    public void onSuccess(HJShopEntity hJShopEntity) {
                        if (!(hJShopEntity == null || TextUtils.isEmpty(hJShopEntity.shelfId))) {
                            if (TextUtils.isEmpty(hJShopEntity.shopId) == null) {
                                MLMyLiveActivity.this.updateLiveShelfStatus(true);
                                return;
                            }
                        }
                        MLMyLiveActivity.this.updateLiveShelfStatus(false);
                    }
                }, false);
            } else {
                this.llAnchorBg.setVisibility(8);
                if (TextUtils.equals(myLiveEntity.role, "4") != null) {
                    this.tvInteractiveTitle.setText(R.string.fq_ml_family_management);
                    this.llAnchorBg.setVisibility(0);
                    this.anchorAdapter.setNewData(getMyClanList());
                }
            }
        }
    }

    public void onAnchorAuthSuccess(AnchorEntity anchorEntity) {
        if (anchorEntity != null) {
            int i = anchorEntity.isChecked;
            String str = ConstantUtils.AUTH_TYPE;
            Intent intent;
            if (i == -2) {
                intent = new Intent(this.mContext, AnchorAuthActivity.class);
                intent.putExtra(str, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i == -1 || i == 0) {
                intent = new Intent(this.mContext, AnchorAuthResultActivity.class);
                intent.putExtra(str, anchorEntity.isChecked);
                startActivity(intent);
            } else if (i == 1) {
                if (anchorEntity.isFrozenFlag() != null) {
                    WarnDialog.newInstance(WarnDialog.FROZEN_TIP).show(getSupportFragmentManager());
                } else {
                    ((MyLivePresenter) this.mPresenter).getLiveHelperAppConfig();
                }
            }
        }
    }

    public void onAnchorGradeSuccess(AnchorEntity anchorEntity) {
        updateAnchorGrade(anchorEntity.expGrade);
    }

    public void onLiveHelperAppConfigSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
        if (liveHelperAppConfigEntity == null) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else if (TextUtils.isEmpty(liveHelperAppConfigEntity.androidPackageName)) {
            showToast(R.string.fq_start_live_helper_error_tips);
        } else {
            AppUtils.toLiveHelperApp(this.mContext, liveHelperAppConfigEntity.androidPackageName, liveHelperAppConfigEntity.startLiveAppDownloadUrl, getSupportFragmentManager());
        }
    }

    public void onMLAuthStatusSuccess(MLSettingInfoEntity mLSettingInfoEntity) {
        this.authStatusEntity = mLSettingInfoEntity;
        if (mLSettingInfoEntity.isAuthSuccess() != null) {
            updateMLAuthStatus(true);
        }
    }

    public void onMLDisturbStatusSuccess(MyLiveEntity myLiveEntity) {
        if (myLiveEntity != null) {
            this.cbDisturb.setChecked(myLiveEntity.isRefuseCall());
            this.cbDisturb.setOnCheckedChangeListener(new OnCheckedChangeListener() {
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ((MyLivePresenter) MLMyLiveActivity.this.mPresenter).sendChangeDisturbStatusRequest(z);
                }
            });
        }
    }

    public void onEventMainThread(BaseEvent baseEvent) {
        super.onEventMainThread(baseEvent);
        if (baseEvent instanceof LoginEvent) {
            sendRequest();
            return;
        }
        if (baseEvent instanceof NobilityOpenEvent) {
            NobilityOpenEvent nobilityOpenEvent = (NobilityOpenEvent) baseEvent;
            if (nobilityOpenEvent.isOpenSuccess) {
                showToast(nobilityOpenEvent.toastTips);
            }
            updateNobilityBadge();
        }
    }

    private void sendRequest() {
        ((MyLivePresenter) this.mPresenter).sendInitDataRequest(this.mStateView, true);
        ((MyLivePresenter) this.mPresenter).sendDisturbStatusRequest();
    }

    private void initTypeTagAdapter() {
        this.typeTagAdapter = new MLMyLiveBigAdapter(R.layout.fq_ml_item_grid_my_live_view);
        this.rvTypeTag.setHasFixedSize(true);
        this.rvTypeTag.setNestedScrollingEnabled(false);
        this.rvTypeTag.setAdapter(this.typeTagAdapter);
        this.rvTypeTag.setLayoutManager(new GridLayoutManager(this.mContext, 3));
        this.typeTagAdapter.bindToRecyclerView(this.rvTypeTag);
    }

    private void initBaseInfoAdapter() {
        this.baseInfoAdapter = new MLMyLiveAdapter(R.layout.fq_ml_item_grid_my_live_view_2);
        this.rvBaseInfo.setHasFixedSize(true);
        this.rvBaseInfo.setNestedScrollingEnabled(false);
        this.rvBaseInfo.setAdapter(this.baseInfoAdapter);
        this.rvBaseInfo.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.baseInfoAdapter.bindToRecyclerView(this.rvBaseInfo);
    }

    private void initInteractiveAdapter() {
        this.interactiveAdapter = new MLMyLiveAdapter(R.layout.fq_ml_item_grid_my_live_view_2);
        this.rvInteractive.setHasFixedSize(true);
        this.rvInteractive.setNestedScrollingEnabled(false);
        this.rvInteractive.setAdapter(this.interactiveAdapter);
        this.rvInteractive.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.interactiveAdapter.bindToRecyclerView(this.rvInteractive);
    }

    private void initAnchorAdapter() {
        this.anchorAdapter = new MLMyLiveAdapter(R.layout.fq_ml_item_grid_my_live_view_2);
        this.rvAnchor.setHasFixedSize(true);
        this.rvAnchor.setNestedScrollingEnabled(false);
        this.rvAnchor.setAdapter(this.anchorAdapter);
        this.rvAnchor.setLayoutManager(new GridLayoutManager(this.mContext, 4));
        this.anchorAdapter.bindToRecyclerView(this.rvAnchor);
    }

    private List<MenuEntity> getTypeTagList(boolean z) {
        List<MenuEntity> arrayList = new ArrayList();
        if (AppUtils.isEnableNobility()) {
            int nobilityType = UserInfoManager.getInstance().getNobilityType();
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuType = 1;
            if (AppUtils.isNobilityUser()) {
                menuEntity.menuTitle = getString(R.string.fq_nobility_my);
            } else {
                menuEntity.menuTitle = getString(R.string.fq_text_live_nobility);
            }
            boolean isEnableNobilityGuide = SysConfigInfoManager.getInstance().isEnableNobilityGuide();
            if (isEnableNobilityGuide || !AppUtils.isNobilityUser(nobilityType)) {
                menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_nobility;
            } else {
                menuEntity.menuIcon = AppUtils.getNobilityBadgeDrawableRes(nobilityType);
            }
            menuEntity.isSelected = isEnableNobilityGuide;
            arrayList.add(menuEntity);
        }
        if (z) {
            z = new MenuEntity();
            z.menuType = 2;
            z.menuTitle = getString(R.string.fq_my_live_my_car);
            z.menuIcon = R.drawable.fq_ic_ml_my_live_vehicle;
            arrayList.add(z);
        }
        z = new MenuEntity();
        z.menuType = 3;
        z.menuTitle = getString(R.string.fq_hj_buy_product_title);
        z.menuIcon = R.drawable.fq_ic_ml_my_live_commodity;
        arrayList.add(z);
        return arrayList;
    }

    private List<MenuEntity> getBaseInfoList(String str) {
        List<MenuEntity> arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuType = 4;
        menuEntity.menuTitle = getString(R.string.fq_my_live_grade);
        menuEntity.menuDesc = str;
        arrayList.add(menuEntity);
        str = new MenuEntity();
        str.menuType = 5;
        str.menuTitle = getString(R.string.fq_anchor_identy);
        if (this.isAuthAnchor) {
            str.menuIcon = R.drawable.fq_ic_ml_my_live_verified;
        } else {
            str.menuIcon = R.drawable.fq_ic_ml_my_live_unverified;
        }
        arrayList.add(str);
        str = new MenuEntity();
        str.menuType = 6;
        str.menuTitle = getString(R.string.fq_my_live_watch_record);
        str.menuIcon = R.drawable.fq_ic_ml_my_live_watch;
        arrayList.add(str);
        str = new MenuEntity();
        str.menuType = 7;
        str.menuTitle = getString(R.string.fq_my_account);
        str.menuIcon = R.drawable.fq_ic_ml_my_live_record;
        arrayList.add(str);
        return arrayList;
    }

    private List<MenuEntity> getInteractiveList() {
        List<MenuEntity> arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuType = 8;
        menuEntity.menuTitle = getString(R.string.fq_lottery_my_ticket);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_ticket;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 9;
        menuEntity.menuTitle = getString(R.string.fq_hd_awards_history);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_awards;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 10;
        menuEntity.menuTitle = getString(R.string.fq_my_live_my_title);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_title;
        arrayList.add(menuEntity);
        return arrayList;
    }

    private List<MenuEntity> getAnchorList() {
        List<MenuEntity> arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuType = 12;
        menuEntity.menuTitle = getString(R.string.fq_my_live_anchor_grade);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_ticket;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 13;
        menuEntity.menuTitle = getString(R.string.fq_my_live_my_income);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_income;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 14;
        menuEntity.menuTitle = getString(R.string.fq_my_live_dedicate);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_rankinglist;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 15;
        menuEntity.menuTitle = getString(R.string.fq_my_live_house_setting);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_set;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 16;
        menuEntity.menuTitle = getString(R.string.fq_my_live_banned_setting);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_forbid;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 17;
        menuEntity.menuTitle = getString(R.string.fq_my_live_pre_notice);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_notice;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 18;
        menuEntity.menuTitle = getString(R.string.fq_hj_live_shelf_title);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_buy_off;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 19;
        menuEntity.menuTitle = getString(R.string.fq_my_live_give_awards);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_give;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 22;
        menuEntity.menuTitle = getString(R.string.fq_ml_setup);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_chat_off;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 11;
        menuEntity.menuTitle = getString(R.string.fq_anchor_college);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_school;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 20;
        menuEntity.menuTitle = getString(R.string.fq_yx_business_activity_income);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_business;
        arrayList.add(menuEntity);
        if (SysConfigInfoManager.getInstance().isEnableAnchorDataCenter()) {
            menuEntity = new MenuEntity();
            menuEntity.menuType = 23;
            menuEntity.menuTitle = getString(R.string.fq_sj_live_data);
            menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_data;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }

    private List<MenuEntity> getMyClanList() {
        List<MenuEntity> arrayList = new ArrayList();
        MenuEntity menuEntity = new MenuEntity();
        menuEntity.menuType = 21;
        menuEntity.menuTitle = getString(R.string.fq_my_clan);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_family;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 13;
        menuEntity.menuTitle = getString(R.string.fq_my_live_my_income);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_income;
        arrayList.add(menuEntity);
        menuEntity = new MenuEntity();
        menuEntity.menuType = 20;
        menuEntity.menuTitle = getString(R.string.fq_yx_business_activity_income);
        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_business;
        arrayList.add(menuEntity);
        return arrayList;
    }

    private void toBusinessIncomeActivity() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(AppUtils.getImgDownloadURl());
        stringBuilder.append("build/");
        stringBuilder.append("business-activity.html");
        String stringBuilder2 = stringBuilder.toString();
        Intent intent = new Intent(this.mContext, WebViewActivity.class);
        intent.putExtra("url", stringBuilder2);
        intent.putExtra("title", getString(R.string.fq_yx_business_activity_income));
        startActivity(intent);
    }

    private void updateNobilityBadge() {
        Observable.just(this.typeTagAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == 1) {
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
                if (num > -1) {
                    int nobilityType = UserInfoManager.getInstance().getNobilityType();
                    MenuEntity menuEntity = (MenuEntity) MLMyLiveActivity.this.typeTagAdapter.getData().get(num);
                    if (AppUtils.isNobilityUser(nobilityType)) {
                        menuEntity.menuTitle = MLMyLiveActivity.this.getString(R.string.fq_nobility_my);
                        menuEntity.menuIcon = AppUtils.getNobilityBadgeDrawableRes(nobilityType);
                    } else {
                        menuEntity.menuIcon = R.drawable.fq_ic_ml_my_live_nobility;
                        menuEntity.menuTitle = MLMyLiveActivity.this.getString(R.string.fq_text_live_nobility);
                    }
                    MLMyLiveActivity.this.typeTagAdapter.setData(num, menuEntity);
                }
            }
        });
    }

    private void clearNobilityDot() {
        Observable.just(this.typeTagAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == 1) {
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
                if (num > -1) {
                    MenuEntity menuEntity = (MenuEntity) MLMyLiveActivity.this.typeTagAdapter.getData().get(num);
                    menuEntity.isSelected = false;
                    MLMyLiveActivity.this.typeTagAdapter.setData(num, menuEntity);
                }
            }
        });
    }

    private void updateAdapterDot(final MLMyLiveAdapter mLMyLiveAdapter, final int i, final boolean z) {
        Observable.just(mLMyLiveAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == i) {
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
                if (num > -1) {
                    MenuEntity menuEntity = (MenuEntity) mLMyLiveAdapter.getData().get(num);
                    menuEntity.isSelected = z;
                    mLMyLiveAdapter.setData(num, menuEntity);
                }
            }
        });
    }

    private void updateLiveShelfStatus(final boolean z) {
        this.isOpenLiveShelf = z;
        Observable.just(this.anchorAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == 18) {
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
                if (num > -1) {
                    MenuEntity menuEntity = (MenuEntity) MLMyLiveActivity.this.anchorAdapter.getData().get(num);
                    menuEntity.menuIcon = z ? R.drawable.fq_ic_ml_my_live_buy_on : R.drawable.fq_ic_ml_my_live_buy_off;
                    MLMyLiveActivity.this.anchorAdapter.setData(num, menuEntity);
                }
            }
        });
    }

    private void updateAnchorGrade(final String str) {
        Observable.just(this.anchorAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == 12) {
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
                if (num > -1) {
                    MenuEntity menuEntity = (MenuEntity) MLMyLiveActivity.this.anchorAdapter.getData().get(num);
                    menuEntity.menuDesc = str;
                    MLMyLiveActivity.this.anchorAdapter.setData(num, menuEntity);
                }
            }
        });
    }

    private void updateMLAuthStatus(final boolean z) {
        Observable.just(this.anchorAdapter.getData()).flatMap(new Function<List<MenuEntity>, ObservableSource<Integer>>() {
            public ObservableSource<Integer> apply(List<MenuEntity> list) throws Exception {
                int i = 0;
                while (i < list.size()) {
                    if (((MenuEntity) list.get(i)).menuType == 22) {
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
                if (num > -1) {
                    MenuEntity menuEntity = (MenuEntity) MLMyLiveActivity.this.anchorAdapter.getData().get(num);
                    menuEntity.menuIcon = z ? R.drawable.fq_ic_ml_my_live_chat_on : R.drawable.fq_ic_ml_my_live_chat_off;
                    MLMyLiveActivity.this.anchorAdapter.setData(num, menuEntity);
                }
            }
        });
    }
}
