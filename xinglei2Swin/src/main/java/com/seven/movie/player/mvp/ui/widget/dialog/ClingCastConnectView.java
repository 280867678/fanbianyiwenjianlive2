package com.seven.movie.player.mvp.ui.widget.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.common.use.util.NetworkUtils;
import com.common.use.util.ToastUtils;
import com.dlna.upnp.entity.ClingDevice;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.player.R;
import com.seven.movie.player.mvp.ui.adapter.ClingDeviceAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001-B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013J\u0014\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u0015H\u0014J\b\u0010!\u001a\u00020\u001bH\u0014J\u0006\u0010\"\u001a\u00020\u001bJ\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0013H\u0002J\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020\u001bJ\u0006\u0010*\u001a\u00020\u001bJ\u0006\u0010+\u001a\u00020\u001bJ\u0006\u0010,\u001a\u00020\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006."}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "castConnectListener", "Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "getCastConnectListener", "()Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "setCastConnectListener", "(Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;)V", "deviceAdapter", "Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "getDeviceAdapter", "()Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "setDeviceAdapter", "(Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;)V", "deviceList", "", "Lcom/dlna/upnp/entity/ClingDevice;", "topMargin", "", "getTopMargin", "()I", "setTopMargin", "(I)V", "addDevice", "", "clingDevice", "addDeviceList", "clingDevices", "dismiss", "getImplLayoutId", "init", "initView", "researchDevice", "searchDevice", "selectDevice", "device", "setMarginTopContainer", "marginTopPx", "showDeviceView", "showNoDeviceView", "showNoWifiView", "showSearchDeviceView", "ICastConnectListener", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
public final class ClingCastConnectView extends BottomPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private ICastConnectListener castConnectListener;
    @NotNull
    private ClingDeviceAdapter deviceAdapter = new ClingDeviceAdapter();
    private List<ClingDevice> deviceList = new ArrayList();
    private int topMargin;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "", "onClose", "", "researchDevice", "searchDevice", "selectDevice", "device", "Lcom/dlna/upnp/entity/ClingDevice;", "module_player_hlwRelease"}, k = 1, mv = {1, 4, 0})
    public interface ICastConnectListener {
        void onClose();

        void researchDevice();

        void searchDevice();

        void selectDevice(@NotNull ClingDevice clingDevice);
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

    public ClingCastConnectView(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super(context);
    }

    @Nullable
    public final ICastConnectListener getCastConnectListener() {
        return this.castConnectListener;
    }

    public final void setCastConnectListener(@Nullable ICastConnectListener iCastConnectListener) {
        this.castConnectListener = iCastConnectListener;
    }

    @NotNull
    public final ClingDeviceAdapter getDeviceAdapter() {
        return this.deviceAdapter;
    }

    public final void setDeviceAdapter(@NotNull ClingDeviceAdapter clingDeviceAdapter) {
        Intrinsics.checkNotNullParameter(clingDeviceAdapter, "<set-?>");
        this.deviceAdapter = clingDeviceAdapter;
    }

    public final int getTopMargin() {
        return this.topMargin;
    }

    public final void setTopMargin(int i) {
        this.topMargin = i;
    }

    protected int getImplLayoutId() {
        return R.layout.view_cling_device_connect;
    }

    protected void init() {
        super.init();
        initView();
    }

    public final void initView() {
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        String str = "rvDeviceConnect";
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, str);
        recyclerView.setAdapter(this.deviceAdapter);
        ((ImageView) _$_findCachedViewById(R.id.ivDeviceConnectScan)).setOnClickListener(new ClingCastConnectView$initView$1(this));
        this.deviceAdapter.sethOnItemClickListener(new ClingCastConnectView$initView$2(this));
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.ll_device_connect_container);
        str = "ll_device_connect_container";
        Intrinsics.checkNotNullExpressionValue(linearLayout, str);
        LayoutParams layoutParams = linearLayout.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = this.topMargin;
            LinearLayout linearLayout2 = (LinearLayout) _$_findCachedViewById(R.id.ll_device_connect_container);
            Intrinsics.checkNotNullExpressionValue(linearLayout2, str);
            linearLayout2.setLayoutParams(layoutParams2);
            if ((this.deviceList.isEmpty() ^ 1) != 0) {
                showDeviceView();
                return;
            } else if (NetworkUtils.isWifiNet()) {
                searchDevice();
                return;
            } else {
                showNoWifiView();
                return;
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
    }

    private final void selectDevice(ClingDevice clingDevice) {
        if (!clingDevice.isSelected()) {
            List list = null;
            if ((clingDevice != null ? Boolean.valueOf(clingDevice.isProtocolSupport()) : null).booleanValue()) {
                BaseQuickAdapter baseQuickAdapter = this.deviceAdapter;
                if (baseQuickAdapter != null) {
                    list = baseQuickAdapter.getData();
                }
                for (ClingDevice clingDevice2 : r0) {
                    if (clingDevice2 != null) {
                        clingDevice2.setSelected(false);
                    }
                }
                clingDevice.setSelected(true);
                ICastConnectListener iCastConnectListener = this.castConnectListener;
                if (iCastConnectListener != null) {
                    iCastConnectListener.selectDevice(clingDevice);
                }
                clingDevice = this.deviceAdapter;
                if (clingDevice != null) {
                    clingDevice.notifyDataSetChanged();
                }
            } else {
                ToastUtils.showShort("该设备不支持播放");
            }
        }
    }

    public final void searchDevice() {
        showSearchDeviceView();
        ICastConnectListener iCastConnectListener = this.castConnectListener;
        if (iCastConnectListener != null) {
            iCastConnectListener.searchDevice();
        }
    }

    public final void researchDevice() {
        if (NetworkUtils.isWifiNet()) {
            showSearchDeviceView();
            this.deviceList.clear();
            this.deviceAdapter.getData().clear();
            ICastConnectListener iCastConnectListener = this.castConnectListener;
            if (iCastConnectListener != null) {
                iCastConnectListener.researchDevice();
            }
        }
    }

    public final void setMarginTopContainer(int i) {
        this.topMargin = i;
    }

    public final void showSearchDeviceView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectTitle");
        textView.setText("投屏功能设定中");
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDeviceConnectWifiContainer");
        linearLayout.setVisibility(0);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvDeviceConnect");
        recyclerView.setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.ivDeviceConnectWifi)).setImageResource(R.mipmap.tv_prompt_wifi);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectWifiOpera");
        textView.setVisibility(8);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        String str = "tvDeviceConnectWifiStatus";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setText("请先确保您的手机与投屏设备处于同一WIFI");
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivDeviceConnectScan");
        imageView.setVisibility(8);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lavDeviceConnectScan");
        lottieAnimationView.setVisibility(0);
        ((LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan)).playAnimation();
    }

    public final void showNoWifiView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectTitle");
        textView.setText("未连接wifi，无法支持投屏");
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDeviceConnectWifiContainer");
        linearLayout.setVisibility(0);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvDeviceConnect");
        recyclerView.setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.ivDeviceConnectWifi)).setImageResource(R.mipmap.tv_prompt_nowifi);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectWifiOpera");
        textView.setVisibility(8);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        String str = "tvDeviceConnectWifiStatus";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setText("请前往手机设置，链接可用的WIFI并确保手机于电视/盒子链接同一WIFI");
    }

    public final void showNoDeviceView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectTitle");
        textView.setText("未发现可投屏的设备");
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDeviceConnectWifiContainer");
        linearLayout.setVisibility(0);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvDeviceConnect");
        recyclerView.setVisibility(8);
        ((ImageView) _$_findCachedViewById(R.id.ivDeviceConnectWifi)).setImageResource(R.mipmap.tv_prompt_equipment);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiOpera);
        String str = "tvDeviceConnectWifiOpera";
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setVisibility(0);
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        String str2 = "tvDeviceConnectWifiStatus";
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setVisibility(0);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivDeviceConnectScan");
        imageView.setVisibility(0);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lavDeviceConnectScan");
        lottieAnimationView.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan)).cancelAnimation();
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(textView, str);
        textView.setText("打开智能电视或盒子，确认电视/盒子于手机连接着同一WIFI");
        textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(textView, str2);
        textView.setText("检测不到设备，可点击刷新重新搜索，若还是检测不到，可能是设备不支持，可尝试AirPlay进行投屏");
    }

    public final void showDeviceView() {
        TextView textView = (TextView) _$_findCachedViewById(R.id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(textView, "tvDeviceConnectTitle");
        textView.setText("请选择投屏设备");
        LinearLayout linearLayout = (LinearLayout) _$_findCachedViewById(R.id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(linearLayout, "llDeviceConnectWifiContainer");
        linearLayout.setVisibility(8);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(recyclerView, "rvDeviceConnect");
        recyclerView.setVisibility(0);
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(imageView, "ivDeviceConnectScan");
        imageView.setVisibility(0);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lavDeviceConnectScan");
        lottieAnimationView.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan)).cancelAnimation();
        this.deviceAdapter.setNewData(this.deviceList);
    }

    public final void addDeviceList(@NotNull List<ClingDevice> list) {
        Intrinsics.checkNotNullParameter(list, "clingDevices");
        if (!list.isEmpty()) {
            post(new ClingCastConnectView$addDeviceList$1(this, list));
        }
    }

    public final void addDevice(@Nullable ClingDevice clingDevice) {
        post(new ClingCastConnectView$addDevice$1(this, clingDevice));
    }

    public void dismiss() {
        super.dismiss();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lottieAnimationView, "lavDeviceConnectScan");
        if (lottieAnimationView.isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(R.id.lavDeviceConnectScan)).cancelAnimation();
        }
        ICastConnectListener iCastConnectListener = this.castConnectListener;
        if (iCastConnectListener != null) {
            iCastConnectListener.onClose();
        }
    }
}
