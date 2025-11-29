package com.seven.movie.pay.mvp.p097ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.pay.bean.rep.RebateConfig;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.C5080R;
import com.seven.movie.pay.mvp.model.data.VipLabelDataHelper;
import com.seven.movie.pay.mvp.p097ui.adapter.SVipDesAdapter;
import com.seven.movie.pay.mvp.p097ui.adapter.VipBuyPagerAdapter;
import com.seven.movie.pay.mvp.p097ui.widget.VipModelNewView;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u00012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0002J\u0006\u0010(\u001a\u00020\u001aJ\b\u0010)\u001a\u00020\u001aH\u0002J\u0006\u0010*\u001a\u00020\u001aJ\b\u0010+\u001a\u00020\u001aH\u0002J\u0010\u0010,\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0010\u0010-\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010!J\u000e\u0010/\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\bR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "onVipListener", "Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView$OnVipListener;", "rl_title", "Landroid/widget/RelativeLayout;", "rv_svip", "Landroidx/recyclerview/widget/RecyclerView;", "sVipDesAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter;", "tv_title", "Landroid/widget/TextView;", "view_pager", "Landroidx/viewpager/widget/ViewPager;", "vipBuyPagerAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/VipBuyPagerAdapter;", "vipListInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "destoryTimer", "", "getRate", "", "type", "", "handlerData", "", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "list", "rebateConfig", "Lcom/seven/movie/commonservice/pay/bean/rep/RebateConfig;", "initId", "view", "Landroid/view/View;", "initOnClick", "initSvipDesRecyclerView", "initView", "initViewPager", "setData", "setSvipTipsData", "vipInfop", "setVipListener", "setmOnClickListener", "onClickListener", "OnVipListener", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.pay.mvp.ui.widget.VipModelNewView */
/* loaded from: classes2.dex */
public final class VipModelNewView extends LinearLayout {
    private HashMap _$_findViewCache;
    private View.OnClickListener mOnClickListener;
    private OnVipListener onVipListener;
    private RelativeLayout rl_title;
    private RecyclerView rv_svip;
    private SVipDesAdapter sVipDesAdapter;
    private TextView tv_title;
    private ViewPager view_pager;
    private VipBuyPagerAdapter vipBuyPagerAdapter;
    private VIPListInfop vipListInfop;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m104d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView$OnVipListener;", "", "onVipSelectData", "", "vipInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "module_pay_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.pay.mvp.ui.widget.VipModelNewView$OnVipListener */
    /* loaded from: classes2.dex */
    public interface OnVipListener {
        void onVipSelectData(@NotNull VIPInfop vIPInfop);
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
    public VipModelNewView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        initView();
    }

    public /* synthetic */ VipModelNewView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    public final void initView() {
        View view = LayoutInflater.from(getContext()).inflate(C5080R.C5087layout.widget_vip_model_new_view, (ViewGroup) null, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        view.setLayoutParams(layoutParams);
        addView(view);
        initId(view);
        initOnClick();
        initSvipDesRecyclerView();
    }

    private final void initId(View view) {
        this.view_pager = (ViewPager) view.findViewById(C5080R.C5085id.view_pager);
        this.rv_svip = (RecyclerView) view.findViewById(C5080R.C5085id.rv_svip);
        this.tv_title = (TextView) view.findViewById(C5080R.C5085id.tv_title);
        this.rl_title = (RelativeLayout) view.findViewById(C5080R.C5085id.rl_title);
    }

    public final void initOnClick() {
        RelativeLayout relativeLayout = this.rl_title;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.pay.mvp.ui.widget.VipModelNewView$initOnClick$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    View.OnClickListener onClickListener;
                    onClickListener = VipModelNewView.this.mOnClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
            });
        }
    }

    private final void initViewPager() {
        ViewPager viewPager = this.view_pager;
        if (viewPager != null) {
            viewPager.setPageMargin((int) DeviceUtils.dpToPixel(getContext(), -40.0f));
        }
        ViewPager viewPager2 = this.view_pager;
        if (viewPager2 != null) {
            viewPager2.setAdapter(this.vipBuyPagerAdapter);
        }
        ViewPager viewPager3 = this.view_pager;
        if (viewPager3 != null) {
            viewPager3.setPadding((int) DeviceUtils.dpToPixel(getContext(), 8.0f), 0, (int) DeviceUtils.dpToPixel(getContext(), 8.0f), 0);
        }
        ViewPager viewPager4 = this.view_pager;
        if (viewPager4 != null) {
            viewPager4.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.seven.movie.pay.mvp.ui.widget.VipModelNewView$initViewPager$1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int i) {
                    VIPListInfop vIPListInfop;
                    VIPListInfop vIPListInfop2;
                    VIPListInfop vIPListInfop3;
                    VipModelNewView.OnVipListener onVipListener;
                    List<VIPInfop> vipDTOList;
                    List<VIPInfop> vipDTOList2;
                    vIPListInfop = VipModelNewView.this.vipListInfop;
                    VIPInfop vIPInfop = null;
                    if ((vIPListInfop != null ? vIPListInfop.getVipDTOList() : null) != null) {
                        vIPListInfop2 = VipModelNewView.this.vipListInfop;
                        if (vIPListInfop2 == null || (vipDTOList2 = vIPListInfop2.getVipDTOList()) == null || vipDTOList2.size() != 0) {
                            vIPListInfop3 = VipModelNewView.this.vipListInfop;
                            if (!(vIPListInfop3 == null || (vipDTOList = vIPListInfop3.getVipDTOList()) == null)) {
                                vIPInfop = vipDTOList.get(i);
                            }
                            VipModelNewView.this.setSvipTipsData(vIPInfop);
                            onVipListener = VipModelNewView.this.onVipListener;
                            if (onVipListener != null) {
                                Intrinsics.checkNotNull(vIPInfop);
                                onVipListener.onVipSelectData(vIPInfop);
                            }
                        }
                    }
                }
            });
        }
    }

    private final void initSvipDesRecyclerView() {
        final Context context = getContext();
        GridLayoutManager vipModelNewView$initSvipDesRecyclerView$svipLayoutManager$1 = new GridLayoutManager(context, 4) { // from class: com.seven.movie.pay.mvp.ui.widget.VipModelNewView$initSvipDesRecyclerView$svipLayoutManager$1
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollHorizontally() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean canScrollVertically() {
                return false;
            }
        };
        this.sVipDesAdapter = new SVipDesAdapter(SVipDesAdapter.Companion.getFrom_vip());
        RecyclerView recyclerView = this.rv_svip;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(vipModelNewView$initSvipDesRecyclerView$svipLayoutManager$1);
        }
        RecyclerView recyclerView2 = this.rv_svip;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.sVipDesAdapter);
        }
    }

    public final void setVipListener(@NotNull OnVipListener onVipListener) {
        Intrinsics.checkNotNullParameter(onVipListener, "onVipListener");
        this.onVipListener = onVipListener;
    }

    public final void setmOnClickListener(@NotNull View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mOnClickListener = onClickListener;
    }

    public final void setData(@Nullable VIPListInfop vIPListInfop) {
        List<VIPInfop> vipDTOList;
        this.vipListInfop = vIPListInfop;
        RebateConfig rebateConfig = null;
        setSvipTipsData((vIPListInfop == null || (vipDTOList = vIPListInfop.getVipDTOList()) == null) ? null : vipDTOList.get(0));
        this.vipBuyPagerAdapter = new VipBuyPagerAdapter();
        VipBuyPagerAdapter vipBuyPagerAdapter = this.vipBuyPagerAdapter;
        if (vipBuyPagerAdapter != null) {
            List<VIPInfop> vipDTOList2 = vIPListInfop != null ? vIPListInfop.getVipDTOList() : null;
            if (vIPListInfop != null) {
                rebateConfig = vIPListInfop.getRebateConfDTO();
            }
            vipBuyPagerAdapter.addCardItem(handlerData(vipDTOList2, rebateConfig));
        }
        initViewPager();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<VIPInfop> handlerData(List<? extends VIPInfop> list, RebateConfig rebateConfig) {
        if (rebateConfig != null) {
            if (!(list == 0 || list.isEmpty())) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((VIPInfop) list.get(i)).setCountdownTime(rebateConfig.getCountdownTime());
                }
            }
        }
        return list;
    }

    public final void setSvipTipsData(@Nullable VIPInfop vIPInfop) {
        Integer valueOf = vIPInfop != null ? Integer.valueOf(vIPInfop.getVipStatus()) : null;
        if (valueOf != null && valueOf.intValue() == 4) {
            TextView textView = this.tv_title;
            if (textView != null) {
                textView.setText("VIP特权");
            }
            SVipDesAdapter sVipDesAdapter = this.sVipDesAdapter;
            if (sVipDesAdapter != null) {
                VipLabelDataHelper vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter.setNewData(vipLabelDataHelper.getVipData(channelInfo.isLoufeng(), getRate(4)));
            }
        } else if (valueOf != null && valueOf.intValue() == 5) {
            TextView textView2 = this.tv_title;
            if (textView2 != null) {
                textView2.setText("VIP特权");
            }
            SVipDesAdapter sVipDesAdapter2 = this.sVipDesAdapter;
            if (sVipDesAdapter2 != null) {
                VipLabelDataHelper vipLabelDataHelper2 = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo2 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo2, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter2.setNewData(vipLabelDataHelper2.getVipData(channelInfo2.isLoufeng(), getRate(5)));
            }
        } else if (valueOf != null && valueOf.intValue() == 6) {
            TextView textView3 = this.tv_title;
            if (textView3 != null) {
                textView3.setText("VIP特权");
            }
            SVipDesAdapter sVipDesAdapter3 = this.sVipDesAdapter;
            if (sVipDesAdapter3 != null) {
                VipLabelDataHelper vipLabelDataHelper3 = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo3 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo3, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter3.setNewData(vipLabelDataHelper3.getVipData(channelInfo3.isLoufeng(), getRate(6)));
            }
        } else if (valueOf != null && valueOf.intValue() == 7) {
            TextView textView4 = this.tv_title;
            if (textView4 != null) {
                textView4.setText("VIP特权");
            }
            SVipDesAdapter sVipDesAdapter4 = this.sVipDesAdapter;
            if (sVipDesAdapter4 != null) {
                VipLabelDataHelper vipLabelDataHelper4 = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo4 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo4, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter4.setNewData(vipLabelDataHelper4.getVipData(channelInfo4.isLoufeng(), getRate(7)));
            }
        } else if (valueOf != null && valueOf.intValue() == 2) {
            TextView textView5 = this.tv_title;
            if (textView5 != null) {
                textView5.setText("SVIP特权");
            }
            SVipDesAdapter sVipDesAdapter5 = this.sVipDesAdapter;
            if (sVipDesAdapter5 != null) {
                VipLabelDataHelper vipLabelDataHelper5 = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo5 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo5, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter5.setNewData(vipLabelDataHelper5.getSvipData(channelInfo5.isLoufeng(), getRate(2)));
            }
        } else if (valueOf != null && valueOf.intValue() == 3) {
            TextView textView6 = this.tv_title;
            if (textView6 != null) {
                textView6.setText("SSVIP特权");
            }
            SVipDesAdapter sVipDesAdapter6 = this.sVipDesAdapter;
            if (sVipDesAdapter6 != null) {
                VipLabelDataHelper vipLabelDataHelper6 = VipLabelDataHelper.INSTANCE;
                ChannelInfop channelInfo6 = ChannelInfoMgr.getChannelInfo();
                Intrinsics.checkNotNullExpressionValue(channelInfo6, "ChannelInfoMgr.getChannelInfo()");
                sVipDesAdapter6.setNewData(vipLabelDataHelper6.getSSVipData(channelInfo6.isLoufeng(), getRate(3)));
            }
        }
    }

    public final void destoryTimer() {
        VipBuyPagerAdapter vipBuyPagerAdapter = this.vipBuyPagerAdapter;
        if (vipBuyPagerAdapter != null) {
            vipBuyPagerAdapter.destoryTimer();
        }
    }

    @NotNull
    public final String getRate(int i) {
        List<VIPInfop> vipDTOList;
        VIPInfop vIPInfop;
        VIPListInfop vIPListInfop = this.vipListInfop;
        if (!(vIPListInfop == null || vIPListInfop == null || (vipDTOList = vIPListInfop.getVipDTOList()) == null || !(!vipDTOList.isEmpty()))) {
            VIPListInfop vIPListInfop2 = this.vipListInfop;
            Integer num = null;
            List<VIPInfop> vipDTOList2 = vIPListInfop2 != null ? vIPListInfop2.getVipDTOList() : null;
            int size = vipDTOList2 != null ? vipDTOList2.size() : 0;
            for (int i2 = 0; i2 < size; i2++) {
                if (vipDTOList2 != null && (vIPInfop = vipDTOList2.get(i2)) != null && vIPInfop.getVipStatus() == i) {
                    VIPInfop vIPInfop2 = vipDTOList2.get(i2);
                    if (vIPInfop2 != null && vIPInfop2.getDiscount() == 0) {
                        return "付费视频(免费)";
                    }
                    VIPInfop vIPInfop3 = vipDTOList2.get(i2);
                    Intrinsics.checkNotNullExpressionValue(vIPInfop3, "vipDTOList[i]");
                    if (vIPInfop3.getDiscount() == 10) {
                        return "付费视频";
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("付费视频(");
                    VIPInfop vIPInfop4 = vipDTOList2.get(i2);
                    if (vIPInfop4 != null) {
                        num = Integer.valueOf(vIPInfop4.getDiscount());
                    }
                    sb.append(num);
                    sb.append("折)");
                    return sb.toString();
                }
            }
        }
        return "付费视频";
    }
}
