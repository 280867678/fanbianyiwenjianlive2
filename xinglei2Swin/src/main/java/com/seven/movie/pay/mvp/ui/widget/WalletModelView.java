package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonres.utils.TextStyleUtils;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.data.VipLabelDataHelper;
import com.seven.movie.pay.mvp.model.entity.rep.WalletPayNewp;
import com.seven.movie.pay.mvp.ui.adapter.SVipDesAdapter;
import com.seven.movie.pay.mvp.ui.adapter.WalletPayAdapter;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001'B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\b\u0010\u0019\u001a\u00020\u0016H\u0002J\u0006\u0010\u001a\u001a\u00020\u0016J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u0014\u0010\u001c\u001a\u00020\u00162\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eJ\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010$\u001a\u00020\u0016J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\"H\u0002R\u000e\u0010\u0007\u001a\u00020\u0001X.¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X.¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "ll_account", "mWalletManager", "Landroidx/recyclerview/widget/RecyclerView$LayoutManager;", "mWalletPayAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/WalletPayAdapter;", "onWalletListener", "Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView$OnWalletListener;", "rv_list", "Landroidx/recyclerview/widget/RecyclerView;", "rv_wallet", "tv_user_name", "Landroid/widget/TextView;", "walletDesAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter;", "initId", "", "view", "Landroid/view/View;", "initSVipDesRecyclerView", "initView", "initWalletPayRecyclerView", "setData", "list", "", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "setMoney", "money", "", "setOnWalletListener", "setWalletBalance", "setWalletPayData", "position", "OnWalletListener", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class WalletModelView extends LinearLayout {
    private HashMap _$_findViewCache;
    private LinearLayout ll_account;
    private LayoutManager mWalletManager;
    private WalletPayAdapter mWalletPayAdapter;
    private OnWalletListener onWalletListener;
    private RecyclerView rv_list;
    private RecyclerView rv_wallet;
    private TextView tv_user_name;
    private SVipDesAdapter walletDesAdapter;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/WalletModelView$OnWalletListener;", "", "onWalletSelectData", "", "walletPayNewp", "Lcom/seven/movie/pay/mvp/model/entity/rep/WalletPayNewp;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public WalletModelView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ WalletModelView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_wallet_model_view, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        initId(inflate);
        setWalletBalance();
        initWalletPayRecyclerView();
        initSVipDesRecyclerView();
    }

    public final void initId(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        View findViewById = view.findViewById(R.id.ll_account);
        Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.ll_account)");
        this.ll_account = (LinearLayout) findViewById;
        findViewById = view.findViewById(R.id.tv_user_name);
        Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.tv_user_name)");
        this.tv_user_name = (TextView) findViewById;
        findViewById = view.findViewById(R.id.rv_list);
        Intrinsics.checkNotNullExpressionValue(findViewById, "view.findViewById(R.id.rv_list)");
        this.rv_list = (RecyclerView) findViewById;
        view = view.findViewById(R.id.rv_wallet);
        Intrinsics.checkNotNullExpressionValue(view, "view.findViewById(R.id.rv_wallet)");
        this.rv_wallet = (RecyclerView) view;
    }

    public final void setMoney(int i) {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_recharge_money);
        String str = "tv_recharge_money";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tv_recharge_money);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        Context context = getContext();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("（首充活动最低充值为");
        stringBuilder.append(i);
        stringBuilder.append("元）");
        textView.setText(TextStyleUtils.setStyleRechargeMoneyText(context, "请选择充值金额", stringBuilder.toString()));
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
        ViewGroup viewGroup = this.rv_list;
        String str = "rv_list";
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        viewGroup.setPadding(dpToPixel, 0, dpToPixel, dpToPixel);
        this.mWalletManager = new WalletModelView$initWalletPayRecyclerView$1(this, getContext(), 3);
        this.mWalletPayAdapter = new WalletPayAdapter();
        RecyclerView recyclerView = this.rv_list;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        recyclerView.setLayoutManager(this.mWalletManager);
        recyclerView = this.rv_list;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        recyclerView.setAdapter(this.mWalletPayAdapter);
        BaseQuickAdapter baseQuickAdapter = this.mWalletPayAdapter;
        if (baseQuickAdapter != null) {
            RecyclerView recyclerView2 = this.rv_list;
            if (recyclerView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(str);
            }
            baseQuickAdapter.bindToRecyclerView(recyclerView2);
        }
        baseQuickAdapter = this.mWalletPayAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setOnItemClickListener(new WalletModelView$initWalletPayRecyclerView$2(this));
        }
    }

    public final void setData(@NotNull List<? extends WalletPayNewp> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        BaseQuickAdapter baseQuickAdapter = this.mWalletPayAdapter;
        if (baseQuickAdapter != null) {
            baseQuickAdapter.setNewData(list);
        }
    }

    private final void initSVipDesRecyclerView() {
        LayoutManager walletModelView$initSVipDesRecyclerView$walletLayoutManager$1 = new WalletModelView$initSVipDesRecyclerView$walletLayoutManager$1(this, getContext(), 4);
        this.walletDesAdapter = new SVipDesAdapter(SVipDesAdapter.Companion.getFrom_wallet());
        RecyclerView recyclerView = this.rv_wallet;
        String str = "rv_wallet";
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        recyclerView.setLayoutManager(walletModelView$initSVipDesRecyclerView$walletLayoutManager$1);
        RecyclerView recyclerView2 = this.rv_wallet;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(str);
        }
        recyclerView2.setAdapter(this.walletDesAdapter);
        BaseQuickAdapter baseQuickAdapter = this.walletDesAdapter;
        if (baseQuickAdapter != null) {
            VipLabelDataHelper vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
            ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
            Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
            baseQuickAdapter.setNewData(vipLabelDataHelper.getWalletData(channelInfo.isLoufeng()));
        }
    }

    private final void setWalletPayData(int i) {
        BaseQuickAdapter baseQuickAdapter = this.mWalletPayAdapter;
        List data = baseQuickAdapter != null ? baseQuickAdapter.getData() : null;
        Intrinsics.checkNotNull(data);
        int size = data.size();
        int i2 = 0;
        while (i2 < size) {
            BaseQuickAdapter baseQuickAdapter2 = this.mWalletPayAdapter;
            List data2 = baseQuickAdapter2 != null ? baseQuickAdapter2.getData() : null;
            Intrinsics.checkNotNull(data2);
            Object obj = data2.get(i2);
            Intrinsics.checkNotNullExpressionValue(obj, "mWalletPayAdapter?.data!![i]");
            ((WalletPayNewp) obj).setSelect(i == i2);
            i2++;
        }
    }

    public final void setOnWalletListener(@NotNull OnWalletListener onWalletListener) {
        Intrinsics.checkNotNullParameter(onWalletListener, "onWalletListener");
        this.onWalletListener = onWalletListener;
    }
}
