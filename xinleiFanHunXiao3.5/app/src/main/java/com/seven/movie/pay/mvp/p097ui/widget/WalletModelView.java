package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.data.VipLabelDataHelper;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.p097ui.adapter.SVipDesAdapter;
import com.seven.movie.pay.mvp.p097ui.adapter.WalletPayAdapter;
import com.seven.movie.pay.mvp.p097ui.widget.WalletModelView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u0014\u0010\u001c\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010$\u001a\u00020\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006("}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ll_account", "mWalletManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "mWalletPayAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/WalletPayAdapter;", "onWalletListener", "Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView$OnWalletListener;", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "rv_wallet", "tv_user_name", "Landroid/widget/TextView;", "walletDesAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter;", "initId", "", "view", "Landroid/view/View;", "initSVipDesRecyclerView", "initView", "initWalletPayRecyclerView", "setData", "list", "", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "setMoney", "money", "", "setOnWalletListener", "setWalletBalance", "setWalletPayData", "position", "OnWalletListener", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.WalletModelView */
/* loaded from: classes2.dex */
public final class WalletModelView extends LinearLayout {
    private HashMap _$_findViewCache;
    private LinearLayout ll_account;
    private RecyclerView.LayoutManager mWalletManager;
    private WalletPayAdapter mWalletPayAdapter;
    private OnWalletListener onWalletListener;
    private RecyclerView rv_list;
    private RecyclerView rv_wallet;
    private TextView tv_user_name;
    private SVipDesAdapter walletDesAdapter;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView$OnWalletListener;", "", "onWalletSelectData", "", "walletPayNewp", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.pay.mvp.ui.widget.WalletModelView$OnWalletListener */
    /* loaded from: classes2.dex */
    public interface OnWalletListener {
        void onWalletSelectData(@NotNull WalletPayNewp walletPayNewp);
    }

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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WalletModelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ WalletModelView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_wallet_model_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initId(view);
        setWalletBalance();
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
        if (channelInfo.isShowDedicatedService()) {
            TextView tv_service = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_service);
            Intrinsics.checkNotNullExpressionValue(tv_service, "tv_service");
            tv_service.setVisibility(0);
        } else {
            TextView tv_service2 = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_service);
            Intrinsics.checkNotNullExpressionValue(tv_service2, "tv_service");
            tv_service2.setVisibility(8);
        }
        ((TextView) _$_findCachedViewById(C5080R.C5085id.tv_service)).setOnClickListener(WalletModelView$initView$1.INSTANCE);
        initWalletPayRecyclerView();
        initSVipDesRecyclerView();
    }

    public final void initId(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(C5080R.C5085id.ll_account);
        Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.ll_account)");
        this.ll_account = (LinearLayout) findViewById;
        View findViewById2 = view.findViewById(C5080R.C5085id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(findViewById2, "view.findViewById(R.id.tv_user_name)");
        this.tv_user_name = (TextView) findViewById2;
        View findViewById3 = view.findViewById(C5080R.C5085id.rv_list);
        Intrinsics.checkNotNullExpressionValue(findViewById3, "view.findViewById(R.id.rv_list)");
        this.rv_list = (RecyclerView) findViewById3;
        View findViewById4 = view.findViewById(C5080R.C5085id.rv_wallet);
        Intrinsics.checkNotNullExpressionValue(findViewById4, "view.findViewById(R.id.rv_wallet)");
        this.rv_wallet = (RecyclerView) findViewById4;
    }

    public final void setMoney(int i) {
        TextView tv_recharge_money = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_recharge_money);
        Intrinsics.checkNotNullExpressionValue(tv_recharge_money, "tv_recharge_money");
        tv_recharge_money.setVisibility(0);
        TextView tv_recharge_money2 = (TextView) _$_findCachedViewById(C5080R.C5085id.tv_recharge_money);
        Intrinsics.checkNotNullExpressionValue(tv_recharge_money2, "tv_recharge_money");
        Context context = getContext();
        tv_recharge_money2.setText(TextStyleUtils.setStyleRechargeMoneyText(context, "请选择充值金额", "（首充活动最低充值为" + i + "元）"));
    }

    public final void setWalletBalance() {
        TextView textView = this.tv_user_name;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tv_user_name");
        }
        textView.setText(TextStyleUtils.setTwoDifferentBoldTextStyle(getContext(), MoneyDataHelper.getTwoDecimalBalance()));
    }

    private final void initWalletPayRecyclerView() {
        int dpToPixel = (int) DeviceUtils.dpToPixel(getContext(), 6.0f);
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_list");
        }
        recyclerView.setPadding(dpToPixel, 0, dpToPixel, dpToPixel);
        final Context context = getContext();
        this.mWalletManager = new GridLayoutManager(context, 3) { // from class: com.seven.movie.pay.mvp.ui.widget.WalletModelView$initWalletPayRecyclerView$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.mWalletPayAdapter = new WalletPayAdapter();
        RecyclerView recyclerView2 = this.rv_list;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_list");
        }
        recyclerView2.setLayoutManager(this.mWalletManager);
        RecyclerView recyclerView3 = this.rv_list;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_list");
        }
        recyclerView3.setAdapter(this.mWalletPayAdapter);
        WalletPayAdapter walletPayAdapter = this.mWalletPayAdapter;
        if (walletPayAdapter != null) {
            RecyclerView recyclerView4 = this.rv_list;
            if (recyclerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rv_list");
            }
            walletPayAdapter.bindToRecyclerView(recyclerView4);
        }
        WalletPayAdapter walletPayAdapter2 = this.mWalletPayAdapter;
        if (walletPayAdapter2 != null) {
            walletPayAdapter2.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.WalletModelView$initWalletPayRecyclerView$2
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter<Object, BaseViewHolder> baseQuickAdapter, View view, int i) {
                    WalletPayAdapter walletPayAdapter3;
                    WalletModelView.OnWalletListener onWalletListener;
                    WalletPayAdapter walletPayAdapter4;
                    WalletPayNewp walletPayNewp;
                    List<WalletPayNewp> data;
                    WalletModelView.this.setWalletPayData(i);
                    walletPayAdapter3 = WalletModelView.this.mWalletPayAdapter;
                    if (walletPayAdapter3 != null) {
                        walletPayAdapter3.notifyDataSetChanged();
                    }
                    onWalletListener = WalletModelView.this.onWalletListener;
                    if (onWalletListener != null) {
                        walletPayAdapter4 = WalletModelView.this.mWalletPayAdapter;
                        if (walletPayAdapter4 == null || (data = walletPayAdapter4.getData()) == null || (walletPayNewp = data.get(i)) == null) {
                            walletPayNewp = new WalletPayNewp();
                        }
                        onWalletListener.onWalletSelectData(walletPayNewp);
                    }
                }
            });
        }
    }

    public final void setData(@NotNull List<? extends WalletPayNewp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        WalletPayAdapter walletPayAdapter = this.mWalletPayAdapter;
        if (walletPayAdapter != null) {
            walletPayAdapter.setNewData(list);
        }
    }

    private final void initSVipDesRecyclerView() {
        final Context context = getContext();
        GridLayoutManager walletModelView$initSVipDesRecyclerView$walletLayoutManager$1 = new GridLayoutManager(context, 4) { // from class: com.seven.movie.pay.mvp.ui.widget.WalletModelView$initSVipDesRecyclerView$walletLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.walletDesAdapter = new SVipDesAdapter(SVipDesAdapter.Companion.getFrom_wallet());
        RecyclerView recyclerView = this.rv_wallet;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_wallet");
        }
        recyclerView.setLayoutManager(walletModelView$initSVipDesRecyclerView$walletLayoutManager$1);
        RecyclerView recyclerView2 = this.rv_wallet;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rv_wallet");
        }
        recyclerView2.setAdapter(this.walletDesAdapter);
        SVipDesAdapter sVipDesAdapter = this.walletDesAdapter;
        if (sVipDesAdapter != null) {
            VipLabelDataHelper vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
            ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
            Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
            sVipDesAdapter.setNewData(vipLabelDataHelper.getWalletData(channelInfo.isLoufeng()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setWalletPayData(int i) {
        WalletPayAdapter walletPayAdapter = this.mWalletPayAdapter;
        List<WalletPayNewp> data = walletPayAdapter != null ? walletPayAdapter.getData() : null;
        Intrinsics.checkNotNull(data);
        int size = data.size();
        int i2 = 0;
        while (i2 < size) {
            WalletPayAdapter walletPayAdapter2 = this.mWalletPayAdapter;
            List<WalletPayNewp> data2 = walletPayAdapter2 != null ? walletPayAdapter2.getData() : null;
            Intrinsics.checkNotNull(data2);
            WalletPayNewp walletPayNewp = data2.get(i2);
            Intrinsics.checkNotNullExpressionValue(walletPayNewp, "mWalletPayAdapter?.data!![i]");
            walletPayNewp.setSelect(i == i2);
            i2++;
        }
    }

    public final void setOnWalletListener(@NotNull OnWalletListener onWalletListener) {
        Intrinsics.checkNotNullParameter(onWalletListener, "onWalletListener");
        this.onWalletListener = onWalletListener;
    }
}
