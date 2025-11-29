package com.tomatolive.library.p400ui.view.dialog;

import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.AbstractC0242p;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.http.ApiRetrofit;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.GuardItemEntity;
import com.tomatolive.library.model.MyAccountEntity;
import com.tomatolive.library.p400ui.activity.home.WebViewActivity;
import com.tomatolive.library.p400ui.view.custom.GuardChangeTitleView;
import com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment;
import com.tomatolive.library.p400ui.view.widget.StateView;
import com.tomatolive.library.utils.AppUtils;
import com.tomatolive.library.utils.ConstantUtils;
import com.tomatolive.library.utils.GlideUtils;
import com.tomatolive.library.utils.LogEventUtils;
import com.tomatolive.library.utils.NumberUtils;
import com.tomatolive.library.utils.live.SimpleRxObserver;
import io.reactivex.AbstractC17741af;
import io.reactivex.AbstractC18590z;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p471f.C17800b;
import java.util.List;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;
import razerdp.basepopup.C21668n;
import razerdp.basepopup.C21670o;

/* renamed from: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog */
/* loaded from: classes5.dex */
public class GuardOpenContentDialog extends BaseBottomDialogFragment {
    private static final String ANCHORID_KEY = "anchorId_key";
    private static final String SER_ITEM = "serItem";
    private C21668n chatBgPop;
    private String curType;
    private GuardItemEntity currentSelectGuardItem;
    private FrameLayout flAvatarBg;
    private C21668n giftPop;
    private GuardItemEntity guardItem;
    private C21668n identityPop;
    private boolean isOnOpenWeekGuard;
    private ImageView ivCover;
    private ImageView ivGuardType;
    private C21668n joinPop;
    private String liveCount;
    private StateView mStateView;
    private OnOpenGuardCallbackListener openGuardCallbackListener;
    private C21668n privilegePop;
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
    private String anchorId = "";
    private String userOver = "0";

    /* renamed from: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog$OnOpenGuardCallbackListener */
    /* loaded from: classes5.dex */
    public interface OnOpenGuardCallbackListener {
        void OnOpenGuardFail();

        void OnOpenGuardSuccess(GuardItemEntity guardItemEntity);
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public double getHeightScale() {
        return -2.0d;
    }

    public static GuardOpenContentDialog newInstance(GuardItemEntity guardItemEntity, OnOpenGuardCallbackListener onOpenGuardCallbackListener) {
        Bundle bundle = new Bundle();
        GuardOpenContentDialog guardOpenContentDialog = new GuardOpenContentDialog();
        bundle.putParcelable(SER_ITEM, guardItemEntity);
        guardOpenContentDialog.setArguments(bundle);
        guardOpenContentDialog.setOpenGuardCallbackListener(onOpenGuardCallbackListener);
        return guardOpenContentDialog;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public int getLayoutRes() {
        return C14375R.C14379layout.fq_dialog_open_guard;
    }

    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initView(View view) {
        this.guardItem = (GuardItemEntity) getArguments().getParcelable(SER_ITEM);
        GuardItemEntity guardItemEntity = this.guardItem;
        if (guardItemEntity != null) {
            this.anchorId = guardItemEntity.anchorId;
            this.liveCount = this.guardItem.liveCount;
        }
        this.ivCover = (ImageView) view.findViewById(C14375R.C14378id.iv_cover);
        this.tvWeek = (GuardChangeTitleView) view.findViewById(C14375R.C14378id.tv_week);
        this.tvMonth = (GuardChangeTitleView) view.findViewById(C14375R.C14378id.tv_month);
        this.tvYear = (GuardChangeTitleView) view.findViewById(C14375R.C14378id.tv_year);
        this.tvMoney = (TextView) view.findViewById(C14375R.C14378id.tv_money);
        this.tvIdentity = (TextView) view.findViewById(C14375R.C14378id.tv_identity);
        this.tvJoin = (TextView) view.findViewById(C14375R.C14378id.tv_join);
        this.tvPrivilege = (TextView) view.findViewById(C14375R.C14378id.tv_privilege);
        this.tvGift = (TextView) view.findViewById(C14375R.C14378id.tv_gift);
        this.tvChatBg = (TextView) view.findViewById(C14375R.C14378id.tv_guard_chat_bg);
        this.tvOpen = (TextView) view.findViewById(C14375R.C14378id.tv_open);
        this.ivGuardType = (ImageView) view.findViewById(C14375R.C14378id.iv_guard_type);
        this.flAvatarBg = (FrameLayout) view.findViewById(C14375R.C14378id.fl_avatar_bg);
        this.mStateView = StateView.inject((ViewGroup) view.findViewById(C14375R.C14378id.fl_content_view));
        setImgCover(C14375R.C14377drawable.fq_ic_guard_top_bg_1);
        initPop();
        getUserOver();
        lambda$initListener$10$GuardOpenContentDialog();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.tomatolive.library.p400ui.view.dialog.base.BaseBottomDialogFragment
    public void initListener(View view) {
        super.initListener(view);
        this.tvWeek.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$0J31zt2FGmNZ8eDcIryi9krXIm4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.lambda$initListener$0$GuardOpenContentDialog(view2);
            }
        });
        this.tvMonth.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$fnuhCYAnsSDtHzDG9NrAZflWo-k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.lambda$initListener$1$GuardOpenContentDialog(view2);
            }
        });
        this.tvYear.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$nMpK3Rsbo5MYcstM5WAZ37O319o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.lambda$initListener$2$GuardOpenContentDialog(view2);
            }
        });
        this.tvIdentity.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$Rzr4BkNcVMRuXDrtgKmnpySqnd8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.lambda$initListener$3$GuardOpenContentDialog(view2);
            }
        });
        this.tvJoin.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$tVdjPOzilEuIflJ4Dxloh2-_Poc
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.lambda$initListener$4$GuardOpenContentDialog(view2);
            }
        });
        this.tvPrivilege.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$CLiSPFPbyxvpqO72RCOrQfI9_Bk
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.lambda$initListener$5$GuardOpenContentDialog(view2);
            }
        });
        this.tvChatBg.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$W4ez6J7DfOXEdgc0nFJ6ewGk6kI
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.lambda$initListener$6$GuardOpenContentDialog(view2);
            }
        });
        this.tvGift.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$BAJ7lLOokIU7RZe_GYL4XVCO_9Y
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                return GuardOpenContentDialog.this.lambda$initListener$7$GuardOpenContentDialog(view2);
            }
        });
        this.tvOpen.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$ZYnkv2LyghtGVeij7MVKfmLLIMs
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.lambda$initListener$8$GuardOpenContentDialog(view2);
            }
        });
        view.findViewById(C14375R.C14378id.tv_guard_rule).setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                Intent intent = new Intent(GuardOpenContentDialog.this.mContext, WebViewActivity.class);
                intent.putExtra(ConstantUtils.WEB_VIEW_FROM_SERVICE, true);
                intent.putExtra("url", ConstantUtils.APP_PARAM_GUARD_RULE);
                intent.putExtra("title", GuardOpenContentDialog.this.getString(C14375R.string.fq_guard_rule));
                GuardOpenContentDialog.this.mContext.startActivity(intent);
            }
        });
        this.tvMoney.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$xDoZ2QcJx7mpmj3nPy5ErJe7FjI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                GuardOpenContentDialog.this.lambda$initListener$9$GuardOpenContentDialog(view2);
            }
        });
        this.mStateView.setOnRetryClickListener(new StateView.OnRetryClickListener() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$U9nvkIIDONqTQGlchE7WT0QhzlA
            @Override // com.tomatolive.library.p400ui.view.widget.StateView.OnRetryClickListener
            public final void onRetryClick() {
                GuardOpenContentDialog.this.lambda$initListener$10$GuardOpenContentDialog();
            }
        });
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
        C21668n nVar = this.identityPop;
        if (nVar == null) {
            return false;
        }
        nVar.m622a(this.tvIdentity);
        return false;
    }

    public /* synthetic */ boolean lambda$initListener$4$GuardOpenContentDialog(View view) {
        C21668n nVar = this.joinPop;
        if (nVar == null) {
            return false;
        }
        nVar.m622a(this.tvJoin);
        return false;
    }

    public /* synthetic */ boolean lambda$initListener$5$GuardOpenContentDialog(View view) {
        C21668n nVar = this.privilegePop;
        if (nVar == null) {
            return false;
        }
        nVar.m622a(this.tvPrivilege);
        return false;
    }

    public /* synthetic */ boolean lambda$initListener$6$GuardOpenContentDialog(View view) {
        C21668n nVar = this.chatBgPop;
        if (nVar == null) {
            return false;
        }
        nVar.m625a(TextUtils.equals("3", this.curType) ? C14375R.C14379layout.fq_dialog_pop_guard_year_chat_bg : C14375R.C14379layout.fq_dialog_pop_guard_week_chat_bg);
        this.chatBgPop.m622a(this.tvPrivilege);
        return false;
    }

    public /* synthetic */ boolean lambda$initListener$7$GuardOpenContentDialog(View view) {
        C21668n nVar = this.giftPop;
        if (nVar == null) {
            return false;
        }
        nVar.m622a(this.tvGift);
        return false;
    }

    public /* synthetic */ void lambda$initListener$8$GuardOpenContentDialog(View view) {
        GuardItemEntity guardItemEntity;
        if (this.tvWeek.isSelected()) {
            this.currentSelectGuardItem = this.tvWeek.getGuardItemEntity();
        } else if (this.tvMonth.isSelected()) {
            this.currentSelectGuardItem = this.tvMonth.getGuardItemEntity();
        } else if (this.tvYear.isSelected()) {
            this.currentSelectGuardItem = this.tvYear.getGuardItemEntity();
        }
        if (this.guardItem == null || (guardItemEntity = this.currentSelectGuardItem) == null) {
            showToast(getString(C14375R.string.fq_guard_select_type));
        } else if (NumberUtils.string2Double(guardItemEntity.price) > NumberUtils.string2Double(this.userOver)) {
            RechargeDialog.newInstance(this.mContext.getString(C14375R.string.fq_guard_money_not_enough), new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AppUtils.onRechargeListener(GuardOpenContentDialog.this.mContext);
                    LogEventUtils.uploadRechargeClick(GuardOpenContentDialog.this.getString(C14375R.string.fq_open_guard_recharge_entrance));
                }
            }).show(getFragmentManager());
        } else {
            this.guardItem.price = this.currentSelectGuardItem.price;
            this.guardItem.name = getGuardTypeStr(this.currentSelectGuardItem.name);
            this.currentSelectGuardItem.expGrade = this.guardItem.expGrade;
            int string2int = NumberUtils.string2int(this.guardItem.userGuardType);
            int string2int2 = NumberUtils.string2int(this.currentSelectGuardItem.type);
            if (string2int == 0) {
                GuardOpenTipsDialog.newInstance(12, this.guardItem, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
                        guardOpenContentDialog.sendOpenRequest(guardOpenContentDialog.currentSelectGuardItem);
                    }
                }).show(getFragmentManager());
            } else if (string2int == string2int2) {
                GuardOpenTipsDialog.newInstance(13, this.guardItem, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
                        guardOpenContentDialog.sendOpenRequest(guardOpenContentDialog.currentSelectGuardItem);
                    }
                }).show(getFragmentManager());
            } else if (string2int < string2int2) {
                GuardOpenTipsDialog.newInstance(15, this.guardItem, new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
                        guardOpenContentDialog.sendOpenRequest(guardOpenContentDialog.currentSelectGuardItem);
                    }
                }).show(getFragmentManager());
            } else if (string2int > string2int2) {
                GuardOpenTipsDialog.newInstance(14).show(getFragmentManager());
            }
        }
    }

    public /* synthetic */ void lambda$initListener$9$GuardOpenContentDialog(View view) {
        getUserOver();
    }

    private void setImgCover(@AbstractC0242p int i) {
        GlideUtils.loadRoundCornersImage(this.mContext, this.ivCover, i, 10, RoundedCornersTransformation.CornerType.TOP);
    }

    private void initPop() {
        this.identityPop = C21668n.m623a(getContext()).m625a(C14375R.C14379layout.fq_dialog_pop_guard_identity).m620a((C21668n) new C21670o().m585e(48));
        this.joinPop = C21668n.m623a(getContext()).m625a(C14375R.C14379layout.fq_dialog_pop_guard_join).m620a((C21668n) new C21670o().m585e(49));
        this.chatBgPop = C21668n.m623a(getContext()).m620a((C21668n) new C21670o().m585e(51));
        this.privilegePop = C21668n.m623a(getContext()).m625a(C14375R.C14379layout.fq_dialog_pop_guard_privilege).m620a((C21668n) new C21670o().m585e(49));
        this.giftPop = C21668n.m623a(getContext()).m625a(C14375R.C14379layout.fq_dialog_pop_guard_gift).m620a((C21668n) new C21670o().m585e(48));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendRequest */
    public void lambda$initListener$10$GuardOpenContentDialog() {
        AbstractC18590z.m15309b(ApiRetrofit.getInstance().getApiService().getIsOpenWeekGuardService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<GuardItemEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.7
        }).m15070v(new HttpResultFunction()), ApiRetrofit.getInstance().getApiService().getGuardListService(new RequestParams().getAppIdParams()).m15073u(new ServerResultFunction<List<GuardItemEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.6
        }).m15070v(new HttpResultFunction()), new AbstractC17769c() { // from class: com.tomatolive.library.ui.view.dialog.-$$Lambda$GuardOpenContentDialog$nz5mbbNb8Hu-sWKls3j2X3RcDXY
            @Override // io.reactivex.p468c.AbstractC17769c
            public final Object apply(Object obj, Object obj2) {
                return GuardOpenContentDialog.this.lambda$sendRequest$11$GuardOpenContentDialog((GuardItemEntity) obj, (List) obj2);
            }
        }).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, (ResultCallBack) new ResultCallBack<List<GuardItemEntity>>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.8
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            public void onSuccess(List<GuardItemEntity> list) {
                if (list != null) {
                    GuardOpenContentDialog.this.initGuardChangeTitleView(list);
                }
            }
        }, this.mStateView, true));
    }

    public /* synthetic */ List lambda$sendRequest$11$GuardOpenContentDialog(GuardItemEntity guardItemEntity, List list) throws Exception {
        this.isOnOpenWeekGuard = guardItemEntity.isOpenWeekGuardBoolean();
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendOpenRequest(GuardItemEntity guardItemEntity) {
        ApiRetrofit.getInstance().getApiService().getOpenGuardService(new RequestParams().getOpenGuardParams(guardItemEntity, this.liveCount)).m15073u(new ServerResultFunction<GuardItemEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.10
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new HttpRxObserver(this.mContext, new ResultCallBack<GuardItemEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.9
            public void onSuccess(GuardItemEntity guardItemEntity2) {
                if (GuardOpenContentDialog.this.openGuardCallbackListener != null) {
                    GuardOpenContentDialog.this.dismiss();
                    if (guardItemEntity2 == null || TextUtils.isEmpty(guardItemEntity2.getAccountBalance())) {
                        GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardFail();
                    } else {
                        GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardSuccess(guardItemEntity2);
                    }
                }
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str) {
                if (GuardOpenContentDialog.this.openGuardCallbackListener != null) {
                    GuardOpenContentDialog.this.dismiss();
                    GuardOpenContentDialog.this.showToast(str);
                    GuardOpenContentDialog.this.openGuardCallbackListener.OnOpenGuardFail();
                }
            }
        }, true));
    }

    private void getUserOver() {
        this.tvMoney.setText(getString(C14375R.string.fq_userover_loading));
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m15073u(new ServerResultFunction<MyAccountEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.12
        }).m15070v(new HttpResultFunction()).m15250c(C17800b.m17020b()).m15425a(C17730a.m17310a()).m15426a((AbstractC17741af) bindToLifecycle()).subscribe(new SimpleRxObserver<MyAccountEntity>() { // from class: com.tomatolive.library.ui.view.dialog.GuardOpenContentDialog.11
            public void accept(MyAccountEntity myAccountEntity) {
                String str = "0";
                String accountBalance = myAccountEntity == null ? str : myAccountEntity.getAccountBalance();
                GuardOpenContentDialog guardOpenContentDialog = GuardOpenContentDialog.this;
                if (myAccountEntity != null) {
                    str = myAccountEntity.getAccountBalance();
                }
                guardOpenContentDialog.userOver = str;
                GuardOpenContentDialog.this.tvMoney.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(C14375R.string.fq_my_money_str, AppUtils.formatDisplayPrice(accountBalance, true))));
            }

            @Override // com.tomatolive.library.utils.live.SimpleRxObserver, io.reactivex.AbstractC17742ag
            public void onError(Throwable th) {
                super.onError(th);
                GuardOpenContentDialog.this.tvMoney.setText(Html.fromHtml(GuardOpenContentDialog.this.mContext.getString(C14375R.string.fq_my_money_str, GuardOpenContentDialog.this.getString(C14375R.string.fq_userover_loading_fail))));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initGuardChangeTitleView(List<GuardItemEntity> list) {
        for (GuardItemEntity guardItemEntity : list) {
            String str = guardItemEntity.type;
            char c = 65535;
            switch (str.hashCode()) {
                case 49:
                    if (str.equals("1")) {
                        c = 0;
                        break;
                    }
                    break;
                case 50:
                    if (str.equals("2")) {
                        c = 1;
                        break;
                    }
                    break;
                case 51:
                    if (str.equals("3")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            if (c != 0) {
                if (c == 1) {
                    this.tvMonth.setVisibility(0);
                    this.tvMonth.initData(guardItemEntity, this.anchorId);
                    initGuardViewInfo(this.guardItem.userGuardType);
                } else if (c == 2) {
                    this.tvYear.setVisibility(0);
                    this.tvYear.initData(guardItemEntity, this.anchorId);
                    if (this.tvWeek.getVisibility() == 0 || this.tvMonth.getVisibility() == 0) {
                        initGuardViewInfo(this.guardItem.userGuardType);
                    } else {
                        initGuardViewInfo("3");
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
            this.tvOpen.setText(NumberUtils.string2int(this.guardItem.userGuardType) == NumberUtils.string2int(guardItemEntity.type) ? C14375R.string.fq_guard_renewal_fee : C14375R.string.fq_guard_open);
        }
    }

    private void initGuardViewInfo(String str) {
        this.curType = str;
        setImgCover(TextUtils.equals(str, "3") ? C14375R.C14377drawable.fq_ic_guard_top_bg_2 : C14375R.C14377drawable.fq_ic_guard_top_bg_1);
        this.flAvatarBg.setBackgroundResource(TextUtils.equals(str, "3") ? C14375R.C14377drawable.fq_shape_guard_avatar_bg_circle_2 : C14375R.C14377drawable.fq_shape_guard_avatar_bg_circle_1);
        this.ivGuardType.setImageResource(TextUtils.equals(str, "3") ? C14375R.C14377drawable.fq_ic_live_msg_year_guard : C14375R.C14377drawable.fq_ic_live_msg_mouth_guard);
        this.tvWeek.showArrow(TextUtils.equals(str, "0") || TextUtils.equals(str, "1"));
        this.tvMonth.showArrow(TextUtils.equals(str, "2"));
        this.tvYear.showArrow(TextUtils.equals(str, "3"));
        this.tvPrivilege.setSelected(TextUtils.equals(str, "3"));
        char c = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            initBtnOpen(this.tvWeek.getGuardItemEntity());
        } else if (c == 1) {
            initBtnOpen(this.tvMonth.getGuardItemEntity());
        } else if (c == 2) {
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
        char c = 65535;
        switch (str2.hashCode()) {
            case 49:
                if (str2.equals("1")) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str2.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str2.equals("3")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0) {
            return this.mContext.getString(C14375R.string.fq_guard_week_money);
        }
        if (c != 1) {
            return c != 2 ? str : this.mContext.getString(C14375R.string.fq_guard_year_money);
        }
        return this.mContext.getString(C14375R.string.fq_guard_month_money);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxDialogFragment, android.support.p019v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        if (this.openGuardCallbackListener != null) {
            this.openGuardCallbackListener = null;
        }
    }
}
