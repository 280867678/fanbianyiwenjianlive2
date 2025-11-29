package com.seven.movie.player.mvp.p099ui.widget.dialog;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.NetworkUtils;
import com.common.use.util.ToastUtils;
import com.dlna.upnp.entity.ClingDevice;
import com.lxj.xpopup.core.BottomPopupView;
import com.seven.movie.commonres.recyclerview.HLWBaseAdapter;
import com.seven.movie.player.C5255R;
import com.seven.movie.player.mvp.p099ui.adapter.ClingDeviceAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001:\u0001-B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0013J\u0014\u0010\u001d\u001a\u00020\u001b2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\b\u0010 \u001a\u00020\u0015H\u0014J\b\u0010!\u001a\u00020\u001bH\u0014J\u0006\u0010\"\u001a\u00020\u001bJ\u0006\u0010#\u001a\u00020\u001bJ\u0006\u0010$\u001a\u00020\u001bJ\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u0013H\u0002J\u000e\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020\u0015J\u0006\u0010)\u001a\u00020\u001bJ\u0006\u0010*\u001a\u00020\u001bJ\u0006\u0010+\u001a\u00020\u001bJ\u0006\u0010,\u001a\u00020\u001bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006."}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView;", "Lcom/lxj/xpopup/core/BottomPopupView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "castConnectListener", "Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "getCastConnectListener", "()Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "setCastConnectListener", "(Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;)V", "deviceAdapter", "Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "getDeviceAdapter", "()Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;", "setDeviceAdapter", "(Lcom/seven/movie/player/mvp/ui/adapter/ClingDeviceAdapter;)V", "deviceList", "", "Lcom/dlna/upnp/entity/ClingDevice;", "topMargin", "", "getTopMargin", "()I", "setTopMargin", "(I)V", "addDevice", "", "clingDevice", "addDeviceList", "clingDevices", "dismiss", "getImplLayoutId", "init", "initView", "researchDevice", "searchDevice", "selectDevice", "device", "setMarginTopContainer", "marginTopPx", "showDeviceView", "showNoDeviceView", "showNoWifiView", "showSearchDeviceView", "ICastConnectListener", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
/* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView */
/* loaded from: classes3.dex */
public final class ClingCastConnectView extends BottomPopupView {
    private HashMap _$_findViewCache;
    @Nullable
    private ICastConnectListener castConnectListener;
    @NotNull
    private ClingDeviceAdapter deviceAdapter = new ClingDeviceAdapter();
    private List<ClingDevice> deviceList = new ArrayList();
    private int topMargin;

    @Metadata(m106bv = {1, 0, 3}, m105d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m104d2 = {"Lcom/seven/movie/player/mvp/ui/widget/dialog/ClingCastConnectView$ICastConnectListener;", "", "onClose", "", "researchDevice", "searchDevice", "selectDevice", "device", "Lcom/dlna/upnp/entity/ClingDevice;", "module_player_hlw2Release"}, m103k = 1, m102mv = {1, 4, 0})
    /* renamed from: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView$ICastConnectListener */
    /* loaded from: classes3.dex */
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
        View findViewById = findViewById(i);
        this._$_findViewCache.put(Integer.valueOf(i), findViewById);
        return findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClingCastConnectView(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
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

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public int getImplLayoutId() {
        return C5255R.C5262layout.view_cling_device_connect;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.lxj.xpopup.core.BasePopupView
    public void init() {
        super.init();
        initView();
    }

    public final void initView() {
        RecyclerView rvDeviceConnect = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
        rvDeviceConnect.setLayoutManager(new LinearLayoutManager(getContext()));
        RecyclerView rvDeviceConnect2 = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect2, "rvDeviceConnect");
        rvDeviceConnect2.setAdapter(this.deviceAdapter);
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan)).setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView$initView$1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(@Nullable View view) {
                ClingCastConnectView.this.researchDevice();
            }
        });
        this.deviceAdapter.sethOnItemClickListener(new HLWBaseAdapter.HOnItemClickListener<ClingDevice>() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView$initView$2
            public final void onItemClick(View view, ClingDevice data) {
                ClingCastConnectView clingCastConnectView = ClingCastConnectView.this;
                Intrinsics.checkNotNullExpressionValue(data, "data");
                clingCastConnectView.selectDevice(data);
            }
        });
        LinearLayout ll_device_connect_container = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.ll_device_connect_container);
        Intrinsics.checkNotNullExpressionValue(ll_device_connect_container, "ll_device_connect_container");
        ViewGroup.LayoutParams layoutParams = ll_device_connect_container.getLayoutParams();
        if (layoutParams != null) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = this.topMargin;
            LinearLayout ll_device_connect_container2 = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.ll_device_connect_container);
            Intrinsics.checkNotNullExpressionValue(ll_device_connect_container2, "ll_device_connect_container");
            ll_device_connect_container2.setLayoutParams(layoutParams2);
            if (!this.deviceList.isEmpty()) {
                showDeviceView();
            } else if (!NetworkUtils.isWifiNet()) {
                showNoWifiView();
            } else {
                searchDevice();
            }
        } else {
            throw new NullPointerException("null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectDevice(ClingDevice clingDevice) {
        if (!clingDevice.isSelected()) {
            List<ClingDevice> list = null;
            if (!(clingDevice != null ? Boolean.valueOf(clingDevice.isProtocolSupport()) : null).booleanValue()) {
                ToastUtils.showShort("该设备不支持播放");
                return;
            }
            ClingDeviceAdapter clingDeviceAdapter = this.deviceAdapter;
            if (clingDeviceAdapter != null) {
                list = clingDeviceAdapter.getData();
            }
            for (ClingDevice clingDevice2 : list) {
                if (clingDevice2 != null) {
                    clingDevice2.setSelected(false);
                }
            }
            clingDevice.setSelected(true);
            ICastConnectListener iCastConnectListener = this.castConnectListener;
            if (iCastConnectListener != null) {
                iCastConnectListener.selectDevice(clingDevice);
            }
            ClingDeviceAdapter clingDeviceAdapter2 = this.deviceAdapter;
            if (clingDeviceAdapter2 != null) {
                clingDeviceAdapter2.notifyDataSetChanged();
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
        TextView tvDeviceConnectTitle = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
        tvDeviceConnectTitle.setText("投屏功能设定中");
        LinearLayout llDeviceConnectWifiContainer = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
        llDeviceConnectWifiContainer.setVisibility(0);
        RecyclerView rvDeviceConnect = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
        rvDeviceConnect.setVisibility(8);
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectWifi)).setImageResource(C5255R.mipmap.tv_prompt_wifi);
        TextView tvDeviceConnectWifiOpera = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiOpera, "tvDeviceConnectWifiOpera");
        tvDeviceConnectWifiOpera.setVisibility(8);
        TextView tvDeviceConnectWifiStatus = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus.setVisibility(0);
        TextView tvDeviceConnectWifiStatus2 = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus2, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus2.setText("请先确保您的手机与投屏设备处于同一WIFI");
        ImageView ivDeviceConnectScan = (ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(ivDeviceConnectScan, "ivDeviceConnectScan");
        ivDeviceConnectScan.setVisibility(8);
        LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
        lavDeviceConnectScan.setVisibility(0);
        ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).playAnimation();
    }

    public final void showNoWifiView() {
        TextView tvDeviceConnectTitle = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
        tvDeviceConnectTitle.setText("未连接wifi，无法支持投屏");
        LinearLayout llDeviceConnectWifiContainer = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
        llDeviceConnectWifiContainer.setVisibility(0);
        RecyclerView rvDeviceConnect = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
        rvDeviceConnect.setVisibility(8);
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectWifi)).setImageResource(C5255R.mipmap.tv_prompt_nowifi);
        TextView tvDeviceConnectWifiOpera = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiOpera, "tvDeviceConnectWifiOpera");
        tvDeviceConnectWifiOpera.setVisibility(8);
        TextView tvDeviceConnectWifiStatus = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus.setVisibility(0);
        TextView tvDeviceConnectWifiStatus2 = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus2, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus2.setText("请前往手机设置，链接可用的WIFI并确保手机于电视/盒子链接同一WIFI");
    }

    public final void showNoDeviceView() {
        TextView tvDeviceConnectTitle = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
        tvDeviceConnectTitle.setText("未发现可投屏的设备");
        LinearLayout llDeviceConnectWifiContainer = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
        llDeviceConnectWifiContainer.setVisibility(0);
        RecyclerView rvDeviceConnect = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
        rvDeviceConnect.setVisibility(8);
        ((ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectWifi)).setImageResource(C5255R.mipmap.tv_prompt_equipment);
        TextView tvDeviceConnectWifiOpera = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiOpera, "tvDeviceConnectWifiOpera");
        tvDeviceConnectWifiOpera.setVisibility(0);
        TextView tvDeviceConnectWifiStatus = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus.setVisibility(0);
        ImageView ivDeviceConnectScan = (ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(ivDeviceConnectScan, "ivDeviceConnectScan");
        ivDeviceConnectScan.setVisibility(0);
        LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
        lavDeviceConnectScan.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).cancelAnimation();
        TextView tvDeviceConnectWifiOpera2 = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiOpera);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiOpera2, "tvDeviceConnectWifiOpera");
        tvDeviceConnectWifiOpera2.setText("打开智能电视或盒子，确认电视/盒子于手机连接着同一WIFI");
        TextView tvDeviceConnectWifiStatus2 = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectWifiStatus);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectWifiStatus2, "tvDeviceConnectWifiStatus");
        tvDeviceConnectWifiStatus2.setText("检测不到设备，可点击刷新重新搜索，若还是检测不到，可能是设备不支持，可尝试AirPlay进行投屏");
    }

    public final void showDeviceView() {
        TextView tvDeviceConnectTitle = (TextView) _$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
        Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
        tvDeviceConnectTitle.setText("请选择投屏设备");
        LinearLayout llDeviceConnectWifiContainer = (LinearLayout) _$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
        Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
        llDeviceConnectWifiContainer.setVisibility(8);
        RecyclerView rvDeviceConnect = (RecyclerView) _$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
        Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
        rvDeviceConnect.setVisibility(0);
        ImageView ivDeviceConnectScan = (ImageView) _$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(ivDeviceConnectScan, "ivDeviceConnectScan");
        ivDeviceConnectScan.setVisibility(0);
        LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
        lavDeviceConnectScan.setVisibility(8);
        ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).cancelAnimation();
        this.deviceAdapter.setNewData(this.deviceList);
    }

    public final void addDeviceList(@NotNull final List<ClingDevice> clingDevices) {
        Intrinsics.checkNotNullParameter(clingDevices, "clingDevices");
        if (!clingDevices.isEmpty()) {
            post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView$addDeviceList$1
                @Override // java.lang.Runnable
                public final void run() {
                    List list;
                    List list2;
                    List<ClingDevice> data;
                    List list3;
                    list = ClingCastConnectView.this.deviceList;
                    list.clear();
                    list2 = ClingCastConnectView.this.deviceList;
                    list2.addAll(clingDevices);
                    TextView tvDeviceConnectTitle = (TextView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
                    Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
                    tvDeviceConnectTitle.setText("请选择投屏设备");
                    LinearLayout llDeviceConnectWifiContainer = (LinearLayout) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
                    Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
                    llDeviceConnectWifiContainer.setVisibility(8);
                    RecyclerView rvDeviceConnect = (RecyclerView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
                    Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
                    rvDeviceConnect.setVisibility(0);
                    ImageView ivDeviceConnectScan = (ImageView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan);
                    Intrinsics.checkNotNullExpressionValue(ivDeviceConnectScan, "ivDeviceConnectScan");
                    ivDeviceConnectScan.setVisibility(0);
                    LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
                    Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
                    lavDeviceConnectScan.setVisibility(8);
                    ((LottieAnimationView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).cancelAnimation();
                    ClingDeviceAdapter deviceAdapter = ClingCastConnectView.this.getDeviceAdapter();
                    (deviceAdapter != null ? deviceAdapter.getData() : null).clear();
                    ClingDeviceAdapter deviceAdapter2 = ClingCastConnectView.this.getDeviceAdapter();
                    if (!(deviceAdapter2 == null || (data = deviceAdapter2.getData()) == null)) {
                        list3 = ClingCastConnectView.this.deviceList;
                        data.addAll(list3);
                    }
                    ClingCastConnectView.this.getDeviceAdapter().notifyDataSetChanged();
                }
            });
        }
    }

    public final void addDevice(@Nullable final ClingDevice clingDevice) {
        post(new Runnable() { // from class: com.seven.movie.player.mvp.ui.widget.dialog.ClingCastConnectView$addDevice$1
            @Override // java.lang.Runnable
            public final void run() {
                TextView tvDeviceConnectTitle = (TextView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.tvDeviceConnectTitle);
                Intrinsics.checkNotNullExpressionValue(tvDeviceConnectTitle, "tvDeviceConnectTitle");
                tvDeviceConnectTitle.setText("请选择投屏设备");
                LinearLayout llDeviceConnectWifiContainer = (LinearLayout) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.llDeviceConnectWifiContainer);
                Intrinsics.checkNotNullExpressionValue(llDeviceConnectWifiContainer, "llDeviceConnectWifiContainer");
                llDeviceConnectWifiContainer.setVisibility(8);
                RecyclerView rvDeviceConnect = (RecyclerView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.rvDeviceConnect);
                Intrinsics.checkNotNullExpressionValue(rvDeviceConnect, "rvDeviceConnect");
                rvDeviceConnect.setVisibility(0);
                ImageView ivDeviceConnectScan = (ImageView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.ivDeviceConnectScan);
                Intrinsics.checkNotNullExpressionValue(ivDeviceConnectScan, "ivDeviceConnectScan");
                ivDeviceConnectScan.setVisibility(0);
                LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
                Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
                lavDeviceConnectScan.setVisibility(8);
                ((LottieAnimationView) ClingCastConnectView.this._$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).cancelAnimation();
                ClingDeviceAdapter deviceAdapter = ClingCastConnectView.this.getDeviceAdapter();
                List<ClingDevice> data = deviceAdapter != null ? deviceAdapter.getData() : null;
                Intrinsics.checkNotNullExpressionValue(data, "deviceAdapter?.data");
                if (data != null) {
                    data.add(clingDevice);
                }
                ClingCastConnectView.this.getDeviceAdapter().notifyDataSetChanged();
            }
        });
    }

    @Override // com.lxj.xpopup.core.BottomPopupView, com.lxj.xpopup.core.BasePopupView
    public void dismiss() {
        super.dismiss();
        LottieAnimationView lavDeviceConnectScan = (LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan);
        Intrinsics.checkNotNullExpressionValue(lavDeviceConnectScan, "lavDeviceConnectScan");
        if (lavDeviceConnectScan.isAnimating()) {
            ((LottieAnimationView) _$_findCachedViewById(C5255R.C5260id.lavDeviceConnectScan)).cancelAnimation();
        }
        ICastConnectListener iCastConnectListener = this.castConnectListener;
        if (iCastConnectListener != null) {
            iCastConnectListener.onClose();
        }
    }
}
