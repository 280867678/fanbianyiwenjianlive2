package com.slzhibo.library.ui.view.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.fragment.app.Fragment;
import com.slzhibo.library.R;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.GuardItemEntity;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.ui.activity.home.WebViewActivity;
import com.slzhibo.library.ui.view.custom.GuardChangeTitleView;
import com.slzhibo.library.ui.view.dialog.base.BaseBottomDialogFragment;
import com.slzhibo.library.ui.view.widget.StateView;
import com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupBuilder;
import com.slzhibo.library.ui.view.widget.pop.basepopup.QuickPopupConfig;
import com.slzhibo.library.utils.AppUtils;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.GlideUtils;
import com.slzhibo.library.utils.LogEventUtils;
import com.slzhibo.library.utils.NumberUtils;
import com.slzhibo.library.utils.RxViewUtils;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import com.slzhibo.library.utils.transformations.RoundedCornersTransformation.CornerType;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;

public class GuardOpenContentDialog extends BaseBottomDialogFragment {
    private static final String ANCHORID_KEY = "anchorId_key";
    private static final String SER_ITEM = "serItem";
    private String anchorId = "";
    private QuickPopupBuilder chatBgPop;
    private String curType;
    private GuardItemEntity currentSelectGuardItem;
    private FrameLayout flAvatarBg;
    private QuickPopupBuilder giftPop;
    private GuardItemEntity guardItem;
    private QuickPopupBuilder identityPop;
    private boolean isOnOpenWeekGuard;
    private ImageView ivCover;
    private ImageView ivGuardType;
    private QuickPopupBuilder joinPop;
    private String liveCount;
    private StateView mStateView;
    private OnOpenGuardCallbackListener openGuardCallbackListener;
    private QuickPopupBuilder privilegePop;
    private TextView tvChatBg;
    private TextView tvGift;
    private TextView tvIdentity;
    private TextView tvJoin;
    private TextView tvMoney;
    private GuardChangeTitleView tvMonth;
    private TextView tvOpen;
    private TextView tvPrivilege;
    private GuardChangeTitleView tvWeek;
    private GuardChangeTitleView tvYear;
    private String userOver = "0";

    public interface OnOpenGuardCallbackListener {
        void OnOpenGuardFail();

        void OnOpenGuardSuccess(GuardItemEntity guardItemEntity);
    }

    public double getHeightScale() {
        return -2.0d;
    }

    public static GuardOpenContentDialog newInstance(GuardItemEntity guardItemEntity, OnOpenGuardCallbackListener onOpenGuardCallbackListener) {
        Bundle bundle = new Bundle();
        Fragment guardOpenContentDialog = new GuardOpenContentDialog();
        bundle.putParcelable(SER_ITEM, guardItemEntity);
        guardOpenContentDialog.setArguments(bundle);
        guardOpenContentDialog.setOpenGuardCallbackListener(onOpenGuardCallbackListener);
        return guardOpenContentDialog;
    }

    public int getLayoutRes() {
        return R.layout.fq_dialog_open_guard;
    }

    public void initView(View view) {
        this.guardItem = (GuardItemEntity) getArguments().getParcelable(SER_ITEM);
        GuardItemEntity guardItemEntity = this.guardItem;
        if (guardItemEntity != null) {
            this.anchorId = guardItemEntity.anchorId;
            this.liveCount = guardItemEntity.liveCount;
        }
        this.ivCover = (ImageView) view.findViewById(R.id.iv_cover);
        this.tvWeek = (GuardChangeTitleView) view.findViewById(R.id.tv_week);
        this.tvMonth = (GuardChangeTitleView) view.findViewById(R.id.tv_month);
        this.tvYear = (GuardChangeTitleView) view.findViewById(R.id.tv_year);
        this.tvMoney = (TextView) view.findViewById(R.id.tv_money);
        this.tvIdentity = (TextView) view.findViewById(R.id.tv_identity);
        this.tvJoin = (TextView) view.findViewById(R.id.tv_join);
        this.tvPrivilege = (TextView) view.findViewById(R.id.tv_privilege);
        this.tvGift = (TextView) view.findViewById(R.id.tv_gift);
        this.tvChatBg = (TextView) view.findViewById(R.id.tv_guard_chat_bg);
        this.tvOpen = (TextView) view.findViewById(R.id.tv_open);
        this.ivGuardType = (ImageView) view.findViewById(R.id.iv_guard_type);
        this.flAvatarBg = (FrameLayout) view.findViewById(R.id.fl_avatar_bg);
        this.mStateView = StateView.inject((ViewGroup) view.findViewById(R.id.fl_content_view));
        setImgCover(R.drawable.fq_ic_guard_top_bg_1);
        initPop();
        getUserOver();
        sendRequest();
    }

    protected void initListener(View view) {
        super.initListener(view);
        this.tvWeek.setOnClickListener(new -$$Lambda$GuardOpenContentDialog$fG0sSz805IDqRh6DZbs0YNk8_6Y());
        this.tvMonth.setOnClickListener(new -$$Lambda$GuardOpenContentDialog$RnOAdB4nAnHvQJdxl8V5ARTwTjA());
        this.tvYear.setOnClickListener(new -$$Lambda$GuardOpenContentDialog$NY849dagM0R4qIBXhX28zwF9Yuw());
        this.tvIdentity.setOnLongClickListener(new -$$Lambda$GuardOpenContentDialog$FsCGUNUqUajgK004pierTun5Q_w());
        this.tvJoin.setOnLongClickListener(new -$$Lambda$GuardOpenContentDialog$X4Fm3r-nuH-KyZcQoNRksZR5YYs());
        this.tvPrivilege.setOnLongClickListener(new -$$Lambda$GuardOpenContentDialog$hT5-H1fDPkYsEms92hg_DFgQu1A());
        this.tvChatBg.setOnLongClickListener(new -$$Lambda$GuardOpenContentDialog$ojGD6sPPQKNs-Lf8hTNUXW5Sja0());
        this.tvGift.setOnLongClickListener(new -$$Lambda$GuardOpenContentDialog$k7nA1cRFMO9O0vRgTBXt07tI44E());
        RxViewUtils.getInstance().throttleFirst(this.tvOpen, 500, new -$$Lambda$GuardOpenContentDialog$5HSYvRA5Ly0fBZ4owyc-nxl4ivk());
        RxViewUtils.getInstance().throttleFirst(view.findViewById(R.id.tv_guard_rule), 500, new -$$Lambda$GuardOpenContentDialog$VXTzOCDkK0-XypNABVPsuaU_Yf8());
        RxViewUtils.getInstance().throttleFirst(this.tvMoney, 500, new -$$Lambda$GuardOpenContentDialog$E42u1SL50QyEdzFxFOVoTWvhysM());
        this.mStateView.setOnRetryClickListener(new -$$Lambda$GuardOpenContentDialog$jitIA47y5HQcrwSohm_lMQiWV-M());
    }

    public /* synthetic */ void lambda$initListener$0$GuardOpenContentDialog(View view) {
        initGuardViewInfo("1");
    }

    public /* synthetic */ void lambda$initListener$1$GuardOpenContentDialog(View view) {
        initGuardViewInfo("2");
    }

    public /* synthetic */ void lambda$initListener$2$GuardOpenContentDialog(View view) {
        initGuardViewInfo("3");
    }

    public /* synthetic */ boolean lambda$initListener$3$GuardOpenContentDialog(View view) {
        view = this.identityPop;
        if (view != null) {
            view.show(this.tvIdentity);
        }
        return null;
    }

    public /* synthetic */ boolean lambda$initListener$4$GuardOpenContentDialog(View view) {
        view = this.joinPop;
        if (view != null) {
            view.show(this.tvJoin);
        }
        return null;
    }

    public /* synthetic */ boolean lambda$initListener$5$GuardOpenContentDialog(View view) {
        view = this.privilegePop;
        if (view != null) {
            view.show(this.tvPrivilege);
        }
        return null;
    }

    public /* synthetic */ boolean lambda$initListener$6$GuardOpenContentDialog(View view) {
        view = this.chatBgPop;
        if (view != null) {
            view.contentView(TextUtils.equals("3", this.curType) ? R.layout.fq_dialog_pop_guard_year_chat_bg : R.layout.fq_dialog_pop_guard_week_chat_bg);
            this.chatBgPop.show(this.tvPrivilege);
        }
        return null;
    }

    public /* synthetic */ boolean lambda$initListener$7$GuardOpenContentDialog(View view) {
        view = this.giftPop;
        if (view != null) {
            view.show(this.tvGift);
        }
        return null;
    }

    public /* synthetic */ void lambda$initListener$8$GuardOpenContentDialog(Object obj) {
        if (this.tvWeek.isSelected() != null) {
            this.currentSelectGuardItem = this.tvWeek.getGuardItemEntity();
        } else if (this.tvMonth.isSelected() != null) {
            this.currentSelectGuardItem = this.tvMonth.getGuardItemEntity();
        } else if (this.tvYear.isSelected() != null) {
            this.currentSelectGuardItem = this.tvYear.getGuardItemEntity();
        }
        if (this.guardItem != null) {
            obj = this.currentSelectGuardItem;
            if (obj != null) {
                if (NumberUtils.string2Double(obj.price) > NumberUtils.string2Double(this.userOver)) {
                    RechargeDialog.newInstance(this.mContext.getString(R.string.fq_guard_money_not_enough), new OnClickListener() {
                        public void onClick(View view) {
                            AppUtils.onRechargeListener(GuardOpenContentDialog.this.mContext);
                            LogEventUtils.uploadRechargeClick(GuardOpenContentDialog.this.getString(R.string.fq_open_guard_recharge_entrance));
                        }
                    }).show(getFragmentManager());
                    return;
                }
                obj = this.guardItem;
                MyAccountEntity myAccountEntity = this.currentSelectGuardItem;
                obj.price = myAccountEntity.price;
                obj.name = getGuardTypeStr(myAccountEntity.name);
                obj = this.currentSelectGuardItem;
                GuardItemEntity guardItemEntity = this.guardItem;
                obj.expGrade = guardItemEntity.expGrade;
                obj = NumberUtils.string2int(guardItemEntity.userGuardType);
                int string2int = NumberUtils.string2int(this.currentSelectGuardItem.type);
                if (obj == null) {
                    GuardOpenTipsDialog.newInstance(12, this.guardItem, new OnClickListener() {
                        public void onClick(View view) {
                            view = GuardOpenContentDialog.this;
                            view.sendOpenRequest(view.currentSelectGuardItem);
                        }
                    }).show(getFragmentManager());
                    return;
                } else if (obj == string2int) {
                    GuardOpenTipsDialog.newInstance(13, this.guardItem, new OnClickListener() {
                        public void onClick(View view) {
                            view = GuardOpenContentDialog.this;
                            view.sendOpenRequest(view.currentSelectGuardItem);
                        }
                    }).show(getFragmentManager());
                    return;
                } else if (obj < string2int) {
                    GuardOpenTipsDialog.newInstance(15, this.guardItem, new OnClickListener() {
                        public void onClick(View view) {
                            view = GuardOpenContentDialog.this;
                            view.sendOpenRequest(view.currentSelectGuardItem);
                        }
                    }).show(getFragmentManager());
                    return;
                } else {
                    if (obj > string2int) {
                        GuardOpenTipsDialog.newInstance(14).show(getFragmentManager());
                    }
                    return;
                }
            }
        }
        showToast(getString(R.string.fq_guard_select_type));
    }

    public /* synthetic */ void lambda$initListener$9$GuardOpenContentDialog(Object obj) {
        obj = new Intent(this.mContext, WebViewActivity.class);
        obj.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
        obj.putExtra("url", ConstantUtils.APP_PARAM_GUARD_RULE);
        obj.putExtra("title", getString(R.string.fq_guard_rule));
        this.mContext.startActivity(obj);
    }

    public /* synthetic */ void lambda$initListener$10$GuardOpenContentDialog(Object obj) {
        getUserOver();
    }

    public /* synthetic */ void lambda$initListener$11$GuardOpenContentDialog() {
        sendRequest();
    }

    private void setImgCover(@DrawableRes int i) {
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivCover, i, 10, CornerType.TOP);
    }

    private void initPop() {
        this.identityPop = QuickPopupBuilder.with(this).contentView(R.layout.fq_dialog_pop_guard_identity).config(new QuickPopupConfig().gravity(48));
        this.joinPop = QuickPopupBuilder.with(this).contentView(R.layout.fq_dialog_pop_guard_join).config(new QuickPopupConfig().gravity(49));
        this.chatBgPop = QuickPopupBuilder.with(this).config(new QuickPopupConfig().gravity(51));
        this.privilegePop = QuickPopupBuilder.with(this).contentView(R.layout.fq_dialog_pop_guard_privilege).config(new QuickPopupConfig().gravity(49));
        this.giftPop = QuickPopupBuilder.with(this).contentView(R.layout.fq_dialog_pop_guard_gift).config(new QuickPopupConfig().gravity(48));
    }

    private void sendRequest() {
        Observable.zip(ApiRetrofit.getInstance().getApiService().getIsOpenWeekGuardService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<GuardItemEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()), ApiRetrofit.getInstance().getApiService().getGuardListService(new RequestParams().getAppIdParams()).map(new ServerResultFunction<List<GuardItemEntity>>() {
        }).onErrorResumeNext(new HttpResultFunction()), new -$$Lambda$GuardOpenContentDialog$qb8UQBeotfqbNr34xXrE1vmL2yw()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<List<GuardItemEntity>>() {
            public void onError(int i, String str) {
            }

            public void onSuccess(List<GuardItemEntity> list) {
                if (list != null) {
                    GuardOpenContentDialog.this.initGuardChangeTitleView(list);
                }
            }
        }, this.mStateView, true));
    }

    public /* synthetic */ List lambda$sendRequest$12$GuardOpenContentDialog(GuardItemEntity guardItemEntity, List list) throws Exception {
        this.isOnOpenWeekGuard = guardItemEntity.isOpenWeekGuardBoolean();
        return list;
    }

    private void sendOpenRequest(GuardItemEntity guardItemEntity) {
        ApiRetrofit.getInstance().getApiService().getOpenGuardService(new RequestParams().getOpenGuardParams(guardItemEntity, this.liveCount)).map(new ServerResultFunction<GuardItemEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<GuardItemEntity>() {
            public void onSuccess(GuardItemEntity guardItemEntity) {
                if (GuardOpenContentDialog.this.openGuardCallbackListener != null) {
                    GuardOpenContentDialog.this.dismiss();
                    if (guardItemEntity != null) {
                        if (!TextUtils.isEmpty(guardItemEntity.getAccountBalance())) {
                            GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardSuccess(guardItemEntity);
                            return;
                        }
                    }
                    GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardFail();
                }
            }

            public void onError(int i, String str) {
                if (GuardOpenContentDialog.this.openGuardCallbackListener != 0) {
                    GuardOpenContentDialog.this.dismiss();
                    GuardOpenContentDialog.this.showToast(str);
                    GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardFail();
                }
            }
        }, true));
    }

    private void getUserOver() {
        this.tvMoney.setText(getString(R.string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).map(new ServerResultFunction<MyAccountEntity>() {
        }).onErrorResumeNext(new HttpResultFunction()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).compose(bindToLifecycle()).subscribe(new SimpleRxObserver<MyAccountEntity>(this.mContext) {
            public void accept(MyAccountEntity myAccountEntity) {
                String str = "0";
                String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
                GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
                if (myAccountEntity != null) {
                    str = myAccountEntity.getAccountBalance();
                }
                guardOpenContentDialog.userOver = str;
                GuardOpenContentDialog.this.tvMoney.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R.string.fq_my_money_str, new Object[]{AppUtils.formatDisplayPrice(accountBalance, true)})));
            }

            public void onError(Throwable th) {
                super.onError(th);
                GuardOpenContentDialog.this.tvMoney.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(R.string.fq_my_money_str, new Object[]{GuardOpenContentDialog.this.getString(R.string.fq_userover_loading_fail)})));
            }
        });
    }

    private void initGuardChangeTitleView(List<GuardItemEntity> list) {
        for (GuardItemEntity guardItemEntity : list) {
            String str = guardItemEntity.type;
            int i = -1;
            String str2 = "3";
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        i = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        i = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals(str2)) {
                        i = 2;
                        break;
                    }
                    break;
                default:
                    break;
            }
            if (i != 0) {
                if (i == 1) {
                    this.tvMonth.setVisibility(0);
                    this.tvMonth.initData(guardItemEntity, this.anchorId);
                    initGuardViewInfo(this.guardItem.userGuardType);
                } else if (i == 2) {
                    this.tvYear.setVisibility(0);
                    this.tvYear.initData(guardItemEntity, this.anchorId);
                    if (this.tvWeek.getVisibility() == 0 || this.tvMonth.getVisibility() == 0) {
                        initGuardViewInfo(this.guardItem.userGuardType);
                    } else {
                        initGuardViewInfo(str2);
                    }
                }
            } else if (!this.isOnOpenWeekGuard) {
                this.tvWeek.setVisibility(0);
                this.tvWeek.initData(guardItemEntity, this.anchorId);
                initGuardViewInfo(this.guardItem.userGuardType);
            }
        }
    }

    private void initBtnOpen(GuardItemEntity guardItemEntity) {
        if (guardItemEntity != null) {
            this.tvOpen.setText(NumberUtils.string2int(this.guardItem.userGuardType) == NumberUtils.string2int(guardItemEntity.type) ? R.string.fq_guard_renewal_fee : R.string.fq_guard_open);
        }
    }

    private void initGuardViewInfo(String str) {
        boolean z;
        CharSequence charSequence;
        int i;
        this.curType = str;
        CharSequence charSequence2 = "3";
        setImgCover(TextUtils.equals(str, charSequence2) ? R.drawable.fq_ic_guard_top_bg_2 : R.drawable.fq_ic_guard_top_bg_1);
        this.flAvatarBg.setBackgroundResource(TextUtils.equals(str, charSequence2) ? R.drawable.fq_shape_guard_avatar_bg_circle_2 : R.drawable.fq_shape_guard_avatar_bg_circle_1);
        this.ivGuardType.setImageResource(TextUtils.equals(str, charSequence2) ? R.drawable.fq_ic_live_msg_year_guard : R.drawable.fq_ic_live_msg_mouth_guard);
        GuardChangeTitleView guardChangeTitleView = this.tvWeek;
        CharSequence charSequence3 = "1";
        if (!TextUtils.equals(str, "0")) {
            if (!TextUtils.equals(str, charSequence3)) {
                z = false;
                guardChangeTitleView.showArrow(z);
                charSequence = "2";
                this.tvMonth.showArrow(TextUtils.equals(str, charSequence));
                this.tvYear.showArrow(TextUtils.equals(str, charSequence2));
                this.tvPrivilege.setSelected(TextUtils.equals(str, charSequence2));
                i = -1;
                switch (str.hashCode()) {
                    case 49:
                        if (str.equals(charSequence3) != null) {
                            i = 0;
                            break;
                        }
                        break;
                    case 50:
                        if (str.equals(charSequence) != null) {
                            i = 1;
                            break;
                        }
                        break;
                    case 51:
                        if (str.equals(charSequence2) != null) {
                            i = 2;
                            break;
                        }
                        break;
                    default:
                        break;
                }
                if (i != 0) {
                    initBtnOpen(this.tvWeek.getGuardItemEntity());
                } else if (i != 1) {
                    initBtnOpen(this.tvMonth.getGuardItemEntity());
                } else if (i != 2) {
                    initBtnOpen(this.tvYear.getGuardItemEntity());
                }
            }
        }
        z = true;
        guardChangeTitleView.showArrow(z);
        charSequence = "2";
        this.tvMonth.showArrow(TextUtils.equals(str, charSequence));
        this.tvYear.showArrow(TextUtils.equals(str, charSequence2));
        this.tvPrivilege.setSelected(TextUtils.equals(str, charSequence2));
        i = -1;
        switch (str.hashCode()) {
            case 49:
                if (str.equals(charSequence3) != null) {
                    i = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals(charSequence) != null) {
                    i = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals(charSequence2) != null) {
                    i = 2;
                    break;
                }
                break;
            default:
                break;
        }
        if (i != 0) {
            initBtnOpen(this.tvWeek.getGuardItemEntity());
        } else if (i != 1) {
            initBtnOpen(this.tvMonth.getGuardItemEntity());
        } else if (i != 2) {
            initBtnOpen(this.tvYear.getGuardItemEntity());
        }
    }

    private void setOpenGuardCallbackListener(OnOpenGuardCallbackListener onOpenGuardCallbackListener) {
        this.openGuardCallbackListener = onOpenGuardCallbackListener;
    }

    private String getGuardTypeStr(String str) {
        GuardItemEntity guardItemEntity = this.currentSelectGuardItem;
        if (guardItemEntity == null) {
            return str;
        }
        String str2 = guardItemEntity.type;
        int i = -1;
        switch (str2.hashCode()) {
            case 49:
                if (str2.equals("1")) {
                    i = 0;
                    break;
                }
                break;
            case 50:
                if (str2.equals("2")) {
                    i = 1;
                    break;
                }
                break;
            case 51:
                if (str2.equals("3")) {
                    i = 2;
                    break;
                }
                break;
            default:
                break;
        }
        if (i == 0) {
            return this.mContext.getString(R.string.fq_guard_week_money);
        }
        if (i == 1) {
            return this.mContext.getString(R.string.fq_guard_month_money);
        }
        if (i != 2) {
            return str;
        }
        return this.mContext.getString(R.string.fq_guard_year_money);
    }

    public void onDestroy() {
        super.onDestroy();
        if (this.openGuardCallbackListener != null) {
            this.openGuardCallbackListener = null;
        }
    }
}
