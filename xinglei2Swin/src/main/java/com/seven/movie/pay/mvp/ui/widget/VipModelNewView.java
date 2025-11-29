package com.seven.movie.pay.mvp.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonservice.pay.bean.rep.RebateConfig;
import com.seven.movie.commonservice.pay.bean.rep.VIPInfop;
import com.seven.movie.commonservice.pay.bean.rep.VIPListInfop;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.pay.R;
import com.seven.movie.pay.mvp.model.data.VipLabelDataHelper;
import com.seven.movie.pay.mvp.ui.adapter.SVipDesAdapter;
import com.seven.movie.pay.mvp.ui.adapter.VipBuyPagerAdapter;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001:\u00012B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eJ*\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010$H\u0002J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020'H\u0002J\u0006\u0010(\u001a\u00020\u001aJ\b\u0010)\u001a\u00020\u001aH\u0002J\u0006\u0010*\u001a\u00020\u001aJ\b\u0010+\u001a\u00020\u001aH\u0002J\u0010\u0010,\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u0010\u0010-\u001a\u00020\u001a2\b\u0010.\u001a\u0004\u0018\u00010!J\u000e\u0010/\u001a\u00020\u001a2\u0006\u0010\t\u001a\u00020\nJ\u000e\u00100\u001a\u00020\u001a2\u0006\u00101\u001a\u00020\bR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "mOnClickListener", "Landroid/view/View$OnClickListener;", "onVipListener", "Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView$OnVipListener;", "rl_title", "Landroid/widget/RelativeLayout;", "rv_svip", "Landroidx/recyclerview/widget/RecyclerView;", "sVipDesAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/SVipDesAdapter;", "tv_title", "Landroid/widget/TextView;", "view_pager", "Landroidx/viewpager/widget/ViewPager;", "vipBuyPagerAdapter", "Lcom/seven/movie/pay/mvp/ui/adapter/VipBuyPagerAdapter;", "vipListInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPListInfop;", "destoryTimer", "", "getRate", "", "type", "", "handlerData", "", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "list", "rebateConfig", "Lcom/seven/movie/commonservice/pay/bean/rep/RebateConfig;", "initId", "view", "Landroid/view/View;", "initOnClick", "initSvipDesRecyclerView", "initView", "initViewPager", "setData", "setSvipTipsData", "vipInfop", "setVipListener", "setmOnClickListener", "onClickListener", "OnVipListener", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class VipModelNewView extends LinearLayout {
    private HashMap _$_findViewCache;
    private OnClickListener mOnClickListener;
    private OnVipListener onVipListener;
    private RelativeLayout rl_title;
    private RecyclerView rv_svip;
    private SVipDesAdapter sVipDesAdapter;
    private TextView tv_title;
    private ViewPager view_pager;
    private VipBuyPagerAdapter vipBuyPagerAdapter;
    private VIPListInfop vipListInfop;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/seven/movie/pay/mvp/ui/widget/VipModelNewView$OnVipListener;", "", "onVipSelectData", "", "vipInfop", "Lcom/seven/movie/commonservice/pay/bean/rep/VIPInfop;", "module_pay_hlwRelease"}, k = 1, mv = {1, 4, 0})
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
        view = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), view);
        return view;
    }

    public VipModelNewView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        initView();
    }

    public /* synthetic */ VipModelNewView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public final void initView() {
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.widget_vip_model_new_view, null, false);
        LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        Intrinsics.checkNotNullExpressionValue(inflate, "view");
        inflate.setLayoutParams(layoutParams);
        addView(inflate);
        initId(inflate);
        initOnClick();
        initSvipDesRecyclerView();
    }

    private final void initId(View view) {
        this.view_pager = (ViewPager) view.findViewById(R.id.view_pager);
        this.rv_svip = (RecyclerView) view.findViewById(R.id.rv_svip);
        this.tv_title = (TextView) view.findViewById(R.id.tv_title);
        this.rl_title = (RelativeLayout) view.findViewById(R.id.rl_title);
    }

    public final void initOnClick() {
        RelativeLayout relativeLayout = this.rl_title;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new VipModelNewView$initOnClick$1(this));
        }
    }

    private final void initViewPager() {
        ViewPager viewPager = this.view_pager;
        if (viewPager != null) {
            viewPager.setPageMargin((int) DeviceUtils.dpToPixel(getContext(), -40.0f));
        }
        viewPager = this.view_pager;
        if (viewPager != null) {
            viewPager.setAdapter(this.vipBuyPagerAdapter);
        }
        ViewGroup viewGroup = this.view_pager;
        if (viewGroup != null) {
            viewGroup.setPadding((int) DeviceUtils.dpToPixel(getContext(), 8.0f), 0, (int) DeviceUtils.dpToPixel(getContext(), 8.0f), 0);
        }
        viewPager = this.view_pager;
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new VipModelNewView$initViewPager$1(this));
        }
    }

    private final void initSvipDesRecyclerView() {
        LayoutManager vipModelNewView$initSvipDesRecyclerView$svipLayoutManager$1 = new VipModelNewView$initSvipDesRecyclerView$svipLayoutManager$1(this, getContext(), 4);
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

    public final void setmOnClickListener(@NotNull OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.mOnClickListener = onClickListener;
    }

    public final void setData(@Nullable VIPListInfop vIPListInfop) {
        VIPInfop vIPInfop;
        VipBuyPagerAdapter vipBuyPagerAdapter;
        this.vipListInfop = vIPListInfop;
        RebateConfig rebateConfig = null;
        if (vIPListInfop != null) {
            List vipDTOList = vIPListInfop.getVipDTOList();
            if (vipDTOList != null) {
                vIPInfop = (VIPInfop) vipDTOList.get(0);
                setSvipTipsData(vIPInfop);
                this.vipBuyPagerAdapter = new VipBuyPagerAdapter();
                vipBuyPagerAdapter = this.vipBuyPagerAdapter;
                if (vipBuyPagerAdapter != null) {
                    List vipDTOList2 = vIPListInfop == null ? vIPListInfop.getVipDTOList() : null;
                    if (vIPListInfop != null) {
                        rebateConfig = vIPListInfop.getRebateConfDTO();
                    }
                    vipBuyPagerAdapter.addCardItem(handlerData(vipDTOList2, rebateConfig));
                }
                initViewPager();
            }
        }
        vIPInfop = null;
        setSvipTipsData(vIPInfop);
        this.vipBuyPagerAdapter = new VipBuyPagerAdapter();
        vipBuyPagerAdapter = this.vipBuyPagerAdapter;
        if (vipBuyPagerAdapter != null) {
            if (vIPListInfop == null) {
            }
            if (vIPListInfop != null) {
                rebateConfig = vIPListInfop.getRebateConfDTO();
            }
            vipBuyPagerAdapter.addCardItem(handlerData(vipDTOList2, rebateConfig));
        }
        initViewPager();
    }

    private final List<VIPInfop> handlerData(List<? extends VIPInfop> list, RebateConfig rebateConfig) {
        if (rebateConfig != null) {
            Object obj;
            int size;
            int i;
            if (list != null) {
                if (!list.isEmpty()) {
                    obj = null;
                    if (obj != null) {
                        size = list.size();
                        for (i = 0; i < size; i++) {
                            ((VIPInfop) list.get(i)).setCountdownTime(rebateConfig.getCountdownTime());
                        }
                    }
                }
            }
            obj = 1;
            if (obj != null) {
                size = list.size();
                for (i = 0; i < size; i++) {
                    ((VIPInfop) list.get(i)).setCountdownTime(rebateConfig.getCountdownTime());
                }
            }
        }
        return list;
    }

    public final void setSvipTipsData(@Nullable VIPInfop vIPInfop) {
        vIPInfop = vIPInfop != null ? Integer.valueOf(vIPInfop.getVipStatus()) : null;
        CharSequence charSequence = "VIP特权";
        String str = "ChannelInfoMgr.getChannelInfo()";
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 4) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText(charSequence);
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    VipLabelDataHelper vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                    ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo, str);
                    vIPInfop.setNewData(vipLabelDataHelper.getVipData(channelInfo.isLoufeng(), getRate(4)));
                    return;
                }
                return;
            }
        }
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 5) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText(charSequence);
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                    channelInfo = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo, str);
                    vIPInfop.setNewData(vipLabelDataHelper.getVipData(channelInfo.isLoufeng(), getRate(5)));
                    return;
                }
                return;
            }
        }
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 6) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText(charSequence);
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                    channelInfo = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo, str);
                    vIPInfop.setNewData(vipLabelDataHelper.getVipData(channelInfo.isLoufeng(), getRate(6)));
                    return;
                }
                return;
            }
        }
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 7) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText(charSequence);
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                    channelInfo = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo, str);
                    vIPInfop.setNewData(vipLabelDataHelper.getVipData(channelInfo.isLoufeng(), getRate(7)));
                    return;
                }
                return;
            }
        }
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 2) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText("SVIP特权");
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    vipLabelDataHelper = VipLabelDataHelper.INSTANCE;
                    ChannelInfop channelInfo2 = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo2, str);
                    vIPInfop.setNewData(vipLabelDataHelper.getSvipData(channelInfo2.isLoufeng(), getRate(2)));
                    return;
                }
                return;
            }
        }
        if (vIPInfop != null) {
            if (vIPInfop.intValue() == 3) {
                vIPInfop = this.tv_title;
                if (vIPInfop != null) {
                    vIPInfop.setText("SSVIP特权");
                }
                vIPInfop = this.sVipDesAdapter;
                if (vIPInfop != null) {
                    VipLabelDataHelper vipLabelDataHelper2 = VipLabelDataHelper.INSTANCE;
                    channelInfo2 = ChannelInfoMgr.getChannelInfo();
                    Intrinsics.checkNotNullExpressionValue(channelInfo2, str);
                    vIPInfop.setNewData(vipLabelDataHelper2.getSSVipData(channelInfo2.isLoufeng(), getRate(3)));
                }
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
        VIPListInfop vIPListInfop = this.vipListInfop;
        String str = "付费视频";
        if (!(vIPListInfop == null || vIPListInfop == null)) {
            Collection vipDTOList = vIPListInfop.getVipDTOList();
            if (vipDTOList != null && (vipDTOList.isEmpty() ^ 1) == 1) {
                vIPListInfop = this.vipListInfop;
                Object obj = null;
                List vipDTOList2 = vIPListInfop != null ? vIPListInfop.getVipDTOList() : null;
                int i2 = 0;
                int size = vipDTOList2 != null ? vipDTOList2.size() : 0;
                while (i2 < size) {
                    if (vipDTOList2 != null) {
                        VIPInfop vIPInfop = (VIPInfop) vipDTOList2.get(i2);
                        if (vIPInfop != null && vIPInfop.getVipStatus() == i) {
                            VIPInfop vIPInfop2 = (VIPInfop) vipDTOList2.get(i2);
                            if (vIPInfop2 == null || vIPInfop2.getDiscount() != 0) {
                                i = vipDTOList2.get(i2);
                                Intrinsics.checkNotNullExpressionValue(i, "vipDTOList[i]");
                                if (((VIPInfop) i).getDiscount() != 10) {
                                    i = new StringBuilder();
                                    i.append("付费视频(");
                                    VIPInfop vIPInfop3 = (VIPInfop) vipDTOList2.get(i2);
                                    if (vIPInfop3 != null) {
                                        obj = Integer.valueOf(vIPInfop3.getDiscount());
                                    }
                                    i.append(obj);
                                    i.append("折)");
                                    str = i.toString();
                                }
                            } else {
                                str = "付费视频(免费)";
                            }
                            return str;
                        }
                    }
                    i2++;
                }
            }
        }
        return str;
    }
}
