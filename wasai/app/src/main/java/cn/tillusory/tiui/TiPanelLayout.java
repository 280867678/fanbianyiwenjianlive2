package cn.tillusory.tiui;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.tiui.custom.DrawableTextView;
import cn.tillusory.tiui.custom.TiConfigTools;
import cn.tillusory.tiui.custom.TiFileUtil;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.view.TiBeautyView;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;

/* loaded from: classes.dex */
public class TiPanelLayout extends ConstraintLayout {
    public static boolean isFullRatio = true;
    private boolean isLiveOrVideo = false;
    private ImageView tiBeautyIV;
    private View tiBeautyModeContainer;
    private TiBeautyView tiBeautyView;
    private ImageView tiBtnBack;
    private TextView tiInteractionHint;
    private DrawableTextView tiModeBeauty;
    private DrawableTextView tiModeCute;
    private DrawableTextView tiModeFilter;
    private DrawableTextView tiModeMakeup;
    private TiSDKManager tiSDKManager;

    public TiPanelLayout(Context context) {
        super(context);
    }

    public TiPanelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TiPanelLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TiPanelLayout init(TiSDKManager tiSDKManager) {
        this.tiSDKManager = tiSDKManager;
        TiSharePreferences.getInstance().init(getContext(), tiSDKManager);
        RxBus.get().register(this);
        TiConfigTools.getInstance().initTiConfigTools(getContext());
        checkVersion();
        initView();
        initData();
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TiConfigTools.getInstance().release();
        RxBus.get().unregister(this);
    }

    public void setLiveOrVideo(boolean z) {
        this.isLiveOrVideo = z;
    }

    private void checkVersion() {
        String uIVersion = TiSharePreferences.getInstance().getUIVersion();
        if (uIVersion.equals("") || Float.parseFloat(BuildConfig.TIUI_VERSION) > Float.parseFloat(uIVersion)) {
            TiConfigTools.getInstance().resetConfigFile();
            TiSharePreferences.getInstance().putUIVersion(BuildConfig.TIUI_VERSION);
            TiFileUtil.resetFile(getContext());
        }
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C1559R.C1562layout.layout_ti_panel, this);
        this.tiBeautyIV = (ImageView) findViewById(C1559R.C1561id.tiBeautyIV);
        this.tiBeautyView = (TiBeautyView) findViewById(C1559R.C1561id.tiBeautyView);
        this.tiBeautyModeContainer = findViewById(C1559R.C1561id.tiBeautyModeContainer);
        this.tiModeBeauty = (DrawableTextView) findViewById(C1559R.C1561id.beauty);
        this.tiModeFilter = (DrawableTextView) findViewById(C1559R.C1561id.filter);
        this.tiModeCute = (DrawableTextView) findViewById(C1559R.C1561id.cute);
        this.tiModeMakeup = (DrawableTextView) findViewById(C1559R.C1561id.makeup);
        this.tiBtnBack = (ImageView) findViewById(C1559R.C1561id.btn_back);
        this.tiInteractionHint = (TextView) findViewById(C1559R.C1561id.interaction_hint);
    }

    private void initData() {
        this.tiBeautyView.init(this.tiSDKManager);
        TiSharePreferences.getInstance().initCacheValue();
        this.tiBeautyIV.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TiPanelLayout.this.tiBeautyModeContainer != null && TiPanelLayout.this.tiBeautyModeContainer.getVisibility() == 8) {
                    TiPanelLayout.this.tiBeautyModeContainer.setVisibility(0);
                }
                if (TiPanelLayout.this.tiBeautyIV != null) {
                    TiPanelLayout.this.tiBeautyIV.setVisibility(8);
                }
            }
        });
        this.tiModeBeauty.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiPanelLayout.this.showBeautyView(10, false, 0);
            }
        });
        this.tiModeFilter.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiPanelLayout.this.tiBeautyView.tiBarView.hideSeekBar();
                TiPanelLayout.this.showBeautyView(30, false, 0);
            }
        });
        this.tiModeCute.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiPanelLayout.this.showBeautyView(20, false, 0);
            }
        });
        this.tiModeMakeup.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiPanelLayout.this.showBeautyView(40, false, 0);
            }
        });
        this.tiBtnBack.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.TiPanelLayout.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiPanelLayout.this.hideModeContainer(true);
            }
        });
        setOnTouchListener(new View.OnTouchListener() { // from class: cn.tillusory.tiui.TiPanelLayout.7
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                view.performClick();
                return (TiPanelLayout.this.tiBeautyView.hideMakeupView() || TiPanelLayout.this.tiBeautyView.hideGreenScreenView() || TiPanelLayout.this.hideBeautyView() || TiPanelLayout.this.hideModeContainer(true)) ? false : false;
            }
        });
    }

    public void showBeautyView(int i, boolean z, int i2) {
        this.tiBeautyView.refreshData(i, z, i2);
        TiBeautyView tiBeautyView = this.tiBeautyView;
        if (tiBeautyView != null && tiBeautyView.getVisibility() == 8) {
            this.tiBeautyView.setVisibility(0);
        }
        hideModeContainer(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hideBeautyView() {
        TiBeautyView tiBeautyView = this.tiBeautyView;
        if (tiBeautyView == null || tiBeautyView.getVisibility() != 0) {
            return false;
        }
        this.tiBeautyView.setVisibility(8);
        if (this.isLiveOrVideo) {
            RxBus.get().post("SHOW_LIVE_OR_VIDEO_CONTAINER", true);
        } else {
            this.tiBeautyModeContainer.setVisibility(0);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hideModeContainer(boolean z) {
        View view = this.tiBeautyModeContainer;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        this.tiBeautyModeContainer.setVisibility(8);
        if (z) {
            ImageView imageView = this.tiBeautyIV;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            RxBus.get().post("CONTROL_BTN_CAPTURE", true);
        }
        return true;
    }

    public void hideAllVisibleViews() {
        this.tiBeautyView.hideMakeupView();
        hideBeautyView();
        hideModeContainer(true);
    }

    public void changeViewByRatio(boolean z) {
        if (z) {
            isFullRatio = true;
            this.tiModeBeauty.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_beauty_white));
            this.tiModeFilter.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_filter_white));
            this.tiModeCute.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_cute_white));
            this.tiModeMakeup.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_makeup_white));
            this.tiModeBeauty.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiModeFilter.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiModeCute.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiModeMakeup.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiBtnBack.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_white);
            this.tiBeautyView.changeViewByRatio(true);
            return;
        }
        isFullRatio = false;
        this.tiModeBeauty.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_beauty_black));
        this.tiModeFilter.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_filter_black));
        this.tiModeCute.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_cute_black));
        this.tiModeMakeup.setTopDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_mode_makeup_black));
        this.tiModeBeauty.setTextColor(getResources().getColor(C1559R.color.ti_unselected));
        this.tiModeFilter.setTextColor(getResources().getColor(C1559R.color.ti_unselected));
        this.tiModeCute.setTextColor(getResources().getColor(C1559R.color.ti_unselected));
        this.tiModeMakeup.setTextColor(getResources().getColor(C1559R.color.ti_unselected));
        this.tiBtnBack.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_black);
        this.tiBeautyView.changeViewByRatio(false);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_SHOW_INTERACTION), @Tag(RxBusAction.ACTION_SHOW_GESTURE)}, thread = EventThread.MAIN_THREAD)
    public void showHint(String str) {
        this.tiInteractionHint.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.tiInteractionHint.setText(str);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_HIDE_MODE_CONTAINER)}, thread = EventThread.MAIN_THREAD)
    public void onBeautyViewBackClick(Boolean bool) {
        hideBeautyView();
    }
}
