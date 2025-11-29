package cn.tillusory.tiui.view;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Bundle;
import android.support.p025v4.app.Fragment;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.view.ViewPager;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.TiPanelLayout;
import cn.tillusory.tiui.custom.DrawableTextView;
import cn.tillusory.tiui.custom.TiResetDialogFragment;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.fragment.TiBeautyFragment;
import cn.tillusory.tiui.fragment.TiDistortionFragment;
import cn.tillusory.tiui.fragment.TiFaceShapeFragment;
import cn.tillusory.tiui.fragment.TiFaceTrimFragment;
import cn.tillusory.tiui.fragment.TiFilterFragment;
import cn.tillusory.tiui.fragment.TiGestureFragment;
import cn.tillusory.tiui.fragment.TiGiftFragment;
import cn.tillusory.tiui.fragment.TiGreenScreenFragment;
import cn.tillusory.tiui.fragment.TiHairFragment;
import cn.tillusory.tiui.fragment.TiInteractionFragment;
import cn.tillusory.tiui.fragment.TiMakeupFragment;
import cn.tillusory.tiui.fragment.TiMaskFragment;
import cn.tillusory.tiui.fragment.TiPortraitFragment;
import cn.tillusory.tiui.fragment.TiQuickBeautyFragment;
import cn.tillusory.tiui.fragment.TiRockFragment;
import cn.tillusory.tiui.fragment.TiStickerFragment;
import cn.tillusory.tiui.fragment.TiWatermarkFragment;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiFaceShapeVal;
import cn.tillusory.tiui.model.TiQuickBeautyVal;
import cn.tillusory.tiui.model.TiTypeEnum;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;
import com.shizhefei.view.indicator.IndicatorViewPager;
import com.shizhefei.view.indicator.RecyclerIndicatorView;
import com.shizhefei.view.indicator.p399a.LayoutBar;
import com.shizhefei.view.indicator.p400b.OnTransitionTextListener;
import com.shizhefei.view.viewpager.SViewPager;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class TiBeautyView extends LinearLayout {
    private IndicatorViewPager.AbstractC3810a fragmentPagerAdapter;
    private IndicatorViewPager indicatorViewPager;
    public TiBarView tiBarView;
    private LinearLayout tiBeautyLL;
    private ImageView tiBtnBack;
    private View tiBtnBackCute;
    private View tiBtnBackCuteGroup;
    private View tiBtnBottomContainer;
    private DrawableTextView tiBtnReset;
    private View tiDividerV;
    private ImageView tiEnableIV;
    private LinearLayout tiEnableLL;
    private TextView tiEnableTV;
    private TiGreenScreenView tiGreenScreenView;
    private View tiIndicatorContainer;
    private RecyclerIndicatorView tiIndicatorView;
    private TiMakeupView tiMakeupView;
    private SViewPager tiViewPager;
    private List<Integer> tiTabs = new ArrayList();
    private boolean isBeautyEnable = false;
    private boolean isFaceTrimEnable = false;
    private boolean isMakeupEnable = false;
    private boolean isFromHome = false;
    private int tiMode = 10;
    private int tiSubMode = 13;

    public TiBeautyView(Context context) {
        super(context);
    }

    public TiBeautyView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TiBeautyView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @TargetApi(21)
    public TiBeautyView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public TiBeautyView init(TiSDKManager tiSDKManager) {
        RxBus.get().register(this);
        initView();
        initData();
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        RxBus.get().unregister(this);
    }

    private void initView() {
        LayoutInflater.from(getContext()).inflate(C1559R.C1562layout.layout_ti_beauty, this);
        this.tiBarView = (TiBarView) findViewById(C1559R.C1561id.tiBarView);
        this.tiBarView.init(NasiSDKManager.tisdk());
        this.tiMakeupView = (TiMakeupView) findViewById(C1559R.C1561id.tiMakeupView);
        this.tiMakeupView.init();
        this.tiGreenScreenView = (TiGreenScreenView) findViewById(C1559R.C1561id.tiGreenScreenView);
        this.tiGreenScreenView.init();
        this.tiIndicatorView = (RecyclerIndicatorView) findViewById(C1559R.C1561id.tiIndicatorView);
        this.tiBeautyLL = (LinearLayout) findViewById(C1559R.C1561id.tiBeautyLL);
        this.tiEnableLL = (LinearLayout) findViewById(C1559R.C1561id.tiEnableLL);
        this.tiEnableTV = (TextView) findViewById(C1559R.C1561id.tiEnableTV);
        this.tiEnableIV = (ImageView) findViewById(C1559R.C1561id.tiEnableIV);
        this.tiDividerV = findViewById(C1559R.C1561id.tiDividerV);
        this.tiBtnBack = (ImageView) findViewById(C1559R.C1561id.btn_back);
        this.tiBtnReset = (DrawableTextView) findViewById(C1559R.C1561id.btn_reset);
        this.tiBtnBottomContainer = findViewById(C1559R.C1561id.btn_bottom_container);
        this.tiIndicatorContainer = findViewById(C1559R.C1561id.indicator_container);
        this.tiBtnBackCuteGroup = findViewById(C1559R.C1561id.btn_back_cute_group);
        this.tiBtnBackCute = findViewById(C1559R.C1561id.btn_back_cute);
        this.tiViewPager = (SViewPager) findViewById(C1559R.C1561id.tiViewPager);
    }

    private void initData() {
        setOnClickListener(null);
        this.tiEnableLL.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiBeautyView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TiBeautyView.this.tiMode == 10) {
                    if (TiBeautyView.this.tiSubMode == 11) {
                        TiBeautyView tiBeautyView = TiBeautyView.this;
                        tiBeautyView.isBeautyEnable = !tiBeautyView.isBeautyEnable;
                        TiSharePreferences.getInstance().setBeautyEnable(TiBeautyView.this.isBeautyEnable);
                        NasiSDKManager.setBeautyEnable(TiBeautyView.this.isBeautyEnable);
                        TiBeautyView.this.tiEnableIV.setSelected(TiBeautyView.this.isBeautyEnable);
                        TiBeautyView.this.tiEnableTV.setSelected(TiBeautyView.this.isBeautyEnable);
                        TiBeautyView.this.tiEnableTV.setText(TiBeautyView.this.isBeautyEnable ? C1559R.string.ti_beauty_on : C1559R.string.ti_beauty_off);
                        TiBeautyView.this.tiBarView.selectBeauty();
                    } else if (TiBeautyView.this.tiSubMode == 12) {
                        TiBeautyView tiBeautyView2 = TiBeautyView.this;
                        tiBeautyView2.isFaceTrimEnable = !tiBeautyView2.isFaceTrimEnable;
                        TiSharePreferences.getInstance().setFaceTrimEnable(Boolean.valueOf(TiBeautyView.this.isFaceTrimEnable));
                        NasiSDKManager.setFaceTrimEnable(TiBeautyView.this.isFaceTrimEnable);
                        TiBeautyView.this.tiEnableIV.setSelected(TiBeautyView.this.isFaceTrimEnable);
                        TiBeautyView.this.tiEnableTV.setSelected(TiBeautyView.this.isFaceTrimEnable);
                        TiBeautyView.this.tiEnableTV.setText(TiBeautyView.this.isFaceTrimEnable ? C1559R.string.ti_face_trim_on : C1559R.string.ti_face_trim_off);
                        TiBeautyView.this.tiBarView.selectFaceTrim();
                    }
                } else if (TiBeautyView.this.tiMode == 40) {
                    TiBeautyView tiBeautyView3 = TiBeautyView.this;
                    tiBeautyView3.isMakeupEnable = !tiBeautyView3.isMakeupEnable;
                    NasiSDKManager.enableMakeup(TiBeautyView.this.isMakeupEnable);
                    TiSharePreferences.getInstance().putMakeupEnable(TiBeautyView.this.isMakeupEnable);
                    TiBeautyView.this.tiEnableIV.setSelected(TiBeautyView.this.isMakeupEnable);
                    TiBeautyView.this.tiEnableTV.setSelected(TiBeautyView.this.isMakeupEnable);
                    TiBeautyView.this.tiEnableTV.setText(TiBeautyView.this.isMakeupEnable ? C1559R.string.makeup_on : C1559R.string.makeup_off);
                }
            }
        });
        this.tiBtnBack.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiBeautyView.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RxBus.get().post(RxBusAction.ACTION_HIDE_MODE_CONTAINER, true);
            }
        });
        this.tiBtnBackCute.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiBeautyView.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RxBus.get().post(RxBusAction.ACTION_HIDE_MODE_CONTAINER, true);
            }
        });
        this.tiBtnReset.setOnClickListener(new View.OnClickListener() { // from class: cn.tillusory.tiui.view.TiBeautyView.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TiResetDialogFragment tiResetDialogFragment = new TiResetDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putInt(TiResetDialogFragment.BEAUTY_MODE, TiBeautyView.this.tiMode);
                tiResetDialogFragment.setArguments(bundle);
                tiResetDialogFragment.show(((FragmentActivity) TiBeautyView.this.getContext()).getSupportFragmentManager(), "TiResetDialogFragment");
            }
        });
        this.tiViewPager.setCanScroll(false);
        this.tiViewPager.addOnPageChangeListener(new ViewPager.AbstractC0467f() { // from class: cn.tillusory.tiui.view.TiBeautyView.5
            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrollStateChanged(int i) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageScrolled(int i, float f, int i2) {
            }

            @Override // android.support.p025v4.view.ViewPager.AbstractC0467f
            public void onPageSelected(int i) {
                if (TiBeautyView.this.tiMode == 10) {
                    switch (i) {
                        case 0:
                            TiBeautyView.this.chooseQuickBeauty();
                            return;
                        case 1:
                            TiBeautyView.this.chooseBeauty();
                            return;
                        case 2:
                            TiBeautyView.this.chooseFaceShape();
                            return;
                        case 3:
                            TiBeautyView.this.chooseFaceTrim();
                            return;
                        default:
                            return;
                    }
                } else if (TiBeautyView.this.tiMode == 30) {
                    if (i == 0) {
                        TiBeautyView.this.tiBarView.selectFilter();
                    } else {
                        TiBeautyView.this.tiBarView.hideSeekBar();
                    }
                } else if (TiBeautyView.this.tiMode != 40) {
                } else {
                    if (i == 0) {
                        TiBeautyView.this.chooseMakeup();
                    } else if (i == 1) {
                        TiBeautyView.this.chooseHair();
                    }
                }
            }
        });
        this.indicatorViewPager = new IndicatorViewPager(this.tiIndicatorView, this.tiViewPager);
        this.indicatorViewPager.m6421a(new LayoutBar(getContext(), C1559R.C1562layout.layout_indicator_tab));
        this.indicatorViewPager.m6422a(6);
        this.fragmentPagerAdapter = new IndicatorViewPager.AbstractC3810a(((FragmentActivity) getContext()).getSupportFragmentManager()) { // from class: cn.tillusory.tiui.view.TiBeautyView.6
            @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3810a
            public int getItemPosition(Object obj) {
                return -2;
            }

            @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3810a
            public int getCount() {
                return TiBeautyView.this.tiTabs.size();
            }

            @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3810a
            public View getViewForTab(int i, View view, ViewGroup viewGroup) {
                View inflate = LayoutInflater.from(TiBeautyView.this.getContext()).inflate(C1559R.C1562layout.item_ti_tab, viewGroup, false);
                ((TextView) inflate).setText(inflate.getContext().getResources().getString(((Integer) TiBeautyView.this.tiTabs.get(i)).intValue()));
                return inflate;
            }

            @Override // com.shizhefei.view.indicator.IndicatorViewPager.AbstractC3810a
            public Fragment getFragmentForPage(int i) {
                if (TiBeautyView.this.tiMode == 10) {
                    switch (i) {
                        case 0:
                            return new TiQuickBeautyFragment();
                        case 1:
                            return new TiBeautyFragment();
                        case 2:
                            return new TiFaceShapeFragment();
                        case 3:
                            if (TiBeautyView.this.isFromHome && TiBeautyView.this.tiSubMode == 14) {
                                TiBeautyView.this.tiViewPager.setCurrentItem(2);
                            }
                            return new TiFaceTrimFragment();
                        default:
                            return null;
                    }
                } else if (TiBeautyView.this.tiMode == 30) {
                    switch (i) {
                        case 0:
                            return new TiFilterFragment();
                        case 1:
                            return new TiRockFragment();
                        case 2:
                            return new TiDistortionFragment();
                        default:
                            return null;
                    }
                } else if (TiBeautyView.this.tiMode == 20) {
                    switch (i) {
                        case 0:
                            return new TiStickerFragment();
                        case 1:
                            return new TiInteractionFragment();
                        case 2:
                            return new TiMaskFragment();
                        case 3:
                            return new TiGiftFragment();
                        case 4:
                            return new TiWatermarkFragment();
                        case 5:
                            return new TiGreenScreenFragment();
                        case 6:
                            return new TiPortraitFragment();
                        case 7:
                            return new TiGestureFragment();
                        default:
                            return null;
                    }
                } else if (TiBeautyView.this.tiMode != 40) {
                    return null;
                } else {
                    switch (i) {
                        case 0:
                            return new TiMakeupFragment();
                        case 1:
                            return new TiHairFragment();
                        default:
                            return null;
                    }
                }
            }
        };
        this.indicatorViewPager.m6420a(this.fragmentPagerAdapter);
    }

    public void refreshData(int i, boolean z, int i2) {
        this.isFromHome = z;
        this.tiViewPager.setCurrentItem(0);
        this.tiIndicatorView.setCurrentItem(0);
        this.tiMode = i;
        this.tiTabs.clear();
        int i3 = this.tiMode;
        if (i3 == 10) {
            this.tiTabs.add(Integer.valueOf(C1559R.string.quick_beauty));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Beauty.getStringId()));
            this.tiTabs.add(Integer.valueOf(C1559R.string.face_shape));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.FaceTrim.getStringId()));
            chooseQuickBeauty();
        } else if (i3 == 30) {
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Filter.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Rock.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Distortion.getStringId()));
            this.tiEnableLL.setVisibility(8);
            this.tiDividerV.setVisibility(8);
            this.tiBarView.selectFilter();
        } else if (i3 == 20) {
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Sticker.getStringId()));
            this.tiTabs.add(Integer.valueOf(C1559R.string.interaction));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Mask.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Gift.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Watermark.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.GreenScreen.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.PORTRAIT.getStringId()));
            this.tiTabs.add(Integer.valueOf(C1559R.string.gesture));
            this.tiEnableLL.setVisibility(8);
            this.tiDividerV.setVisibility(8);
            this.tiBarView.hideSeekBar();
        } else if (i3 == 40) {
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.Makeup.getStringId()));
            this.tiTabs.add(Integer.valueOf(TiTypeEnum.HAIR.getStringId()));
            this.isMakeupEnable = TiSharePreferences.getInstance().getMakeupEnable();
            NasiSDKManager.enableMakeup(this.isMakeupEnable);
            this.tiEnableIV.setSelected(this.isMakeupEnable);
            this.tiEnableTV.setSelected(this.isMakeupEnable);
            this.tiEnableTV.setText(this.isMakeupEnable ? C1559R.string.makeup_on : C1559R.string.makeup_off);
            chooseMakeup();
        }
        if (TiPanelLayout.isFullRatio || this.tiMode == 20) {
            this.tiIndicatorView.setOnTransitionListener(new OnTransitionTextListener().m6429a(getResources().getColor(C1559R.color.ti_selected), getResources().getColor(C1559R.color.white)));
            changeViewByRatio(true);
        } else {
            this.tiIndicatorView.setOnTransitionListener(new OnTransitionTextListener().m6429a(getResources().getColor(C1559R.color.ti_selected), getResources().getColor(C1559R.color.ti_unselected)));
            changeViewByRatio(false);
        }
        controlBtnBottomContainer(this.tiMode);
        this.tiIndicatorView.getAdapter().notifyDataSetChanged();
        this.fragmentPagerAdapter.notifyDataSetChanged();
        if (z && i2 != 0) {
            this.tiSubMode = i2;
            if (i2 == 27) {
                this.tiViewPager.setCurrentItem(6);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseQuickBeauty() {
        this.tiSubMode = 13;
        this.tiEnableLL.setVisibility(8);
        this.tiDividerV.setVisibility(8);
        this.tiBarView.selectQuickBeauty(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseBeauty() {
        this.tiSubMode = 11;
        this.tiEnableLL.setVisibility(0);
        this.tiDividerV.setVisibility(0);
        this.tiBarView.selectBeauty();
        this.isBeautyEnable = TiSharePreferences.getInstance().getBeautyEnable();
        this.tiEnableIV.setSelected(this.isBeautyEnable);
        this.tiEnableTV.setSelected(this.isBeautyEnable);
        this.tiEnableTV.setText(this.isBeautyEnable ? C1559R.string.ti_beauty_on : C1559R.string.ti_beauty_off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseFaceShape() {
        this.tiSubMode = 14;
        this.tiEnableLL.setVisibility(8);
        this.tiDividerV.setVisibility(8);
        this.tiBarView.selectFaceShape(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseFaceTrim() {
        this.tiSubMode = 12;
        this.tiEnableLL.setVisibility(0);
        this.tiDividerV.setVisibility(0);
        this.tiBarView.selectFaceTrim();
        this.isFaceTrimEnable = TiSharePreferences.getInstance().getFaceTrimEnable();
        this.tiEnableIV.setSelected(this.isFaceTrimEnable);
        this.tiEnableTV.setSelected(this.isFaceTrimEnable);
        this.tiEnableTV.setText(this.isFaceTrimEnable ? C1559R.string.ti_face_trim_on : C1559R.string.ti_face_trim_off);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseMakeup() {
        this.tiBtnReset.setVisibility(0);
        this.tiEnableLL.setVisibility(0);
        this.tiDividerV.setVisibility(0);
        this.tiBarView.hideSeekBar();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void chooseHair() {
        this.tiBtnReset.setVisibility(8);
        this.tiEnableLL.setVisibility(8);
        this.tiDividerV.setVisibility(8);
        this.tiBarView.selectHair();
    }

    private void controlBtnBottomContainer(int i) {
        if (i == 30) {
            this.tiBtnBottomContainer.setVisibility(0);
            this.tiBtnReset.setVisibility(8);
            this.tiBtnBackCuteGroup.setVisibility(8);
        } else if (i == 20) {
            this.tiBtnBottomContainer.setVisibility(8);
            this.tiBtnBackCuteGroup.setVisibility(0);
        } else {
            this.tiBtnBottomContainer.setVisibility(0);
            this.tiBtnReset.setVisibility(0);
            this.tiBtnBackCuteGroup.setVisibility(8);
            if (i == 10) {
                this.tiBtnReset.setEnabled(TiSharePreferences.getInstance().isBeautyResetEnable());
            } else {
                this.tiBtnReset.setEnabled(TiSharePreferences.getInstance().isMakeupResetEnable());
            }
        }
    }

    public boolean hideMakeupView() {
        TiMakeupView tiMakeupView = this.tiMakeupView;
        if (tiMakeupView == null || tiMakeupView.getVisibility() != 0) {
            return false;
        }
        showMakeupView(RxBusAction.ACTION_MAKEUP_BACK);
        return true;
    }

    public boolean hideGreenScreenView() {
        TiGreenScreenView tiGreenScreenView = this.tiGreenScreenView;
        if (tiGreenScreenView == null || tiGreenScreenView.getVisibility() != 0) {
            return false;
        }
        showGreenScreenView(false);
        return true;
    }

    public void changeViewByRatio(boolean z) {
        if (z) {
            this.tiIndicatorContainer.setBackgroundColor(getResources().getColor(C1559R.color.ti_bg_cute));
            this.tiBeautyLL.setBackgroundColor(getResources().getColor(C1559R.color.ti_bg_cute));
            this.tiEnableTV.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_full));
            this.tiDividerV.setBackgroundColor(getResources().getColor(C1559R.color.ti_divider_full));
            this.tiBtnBack.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_white);
            this.tiBtnReset.setLeftDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_reset_full));
            this.tiBtnReset.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_reset_full));
            this.tiMakeupView.changeViewByRatio(true);
            return;
        }
        this.tiIndicatorContainer.setBackgroundColor(getResources().getColor(C1559R.color.white));
        this.tiBeautyLL.setBackgroundColor(getResources().getColor(C1559R.color.white));
        this.tiEnableTV.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_not_full));
        this.tiDividerV.setBackgroundColor(getResources().getColor(C1559R.color.ti_divider));
        this.tiBtnBack.setImageResource(C1559R.C1560drawable.ic_ti_mode_back_black);
        this.tiBtnReset.setLeftDrawable(getResources().getDrawable(C1559R.C1560drawable.ic_ti_reset));
        this.tiBtnReset.setTextColor(getResources().getColorStateList(C1559R.color.color_ti_selector_reset));
        this.tiMakeupView.changeViewByRatio(false);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_ENABLED_BTN_RESET)}, thread = EventThread.MAIN_THREAD)
    public void setBtnResetEnabled(Boolean bool) {
        if (bool.booleanValue()) {
            if (!this.tiBtnReset.isEnabled()) {
                this.tiBtnReset.setEnabled(true);
                int i = this.tiMode;
                if (i == 10) {
                    TiSharePreferences.getInstance().putBeautyResetEnable(true);
                } else if (i == 40) {
                    TiSharePreferences.getInstance().putMakeupResetEnable(true);
                }
            }
        } else if (this.tiBtnReset.isEnabled()) {
            this.tiBtnReset.setEnabled(false);
            int i2 = this.tiMode;
            if (i2 == 10) {
                TiSharePreferences.getInstance().putBeautyResetEnable(false);
                setBarViewProgressBeauty();
            } else if (i2 == 40) {
                TiSharePreferences.getInstance().putMakeupResetEnable(false);
                setBarViewProgressMakeup();
            }
        }
    }

    private void setBarViewProgressBeauty() {
        RxBus.get().post(RxBusAction.ACTION_RESET_BEAUTY, true);
        switch (this.tiSubMode) {
            case 11:
                this.tiBarView.selectBeauty();
                return;
            case 12:
                this.tiBarView.selectFaceTrim();
                return;
            case 13:
                this.tiBarView.showQuickBeautyProgressOnly(TiQuickBeautyVal.STANDARD_QUICK_BEAUTY);
                return;
            case 14:
                this.tiBarView.showFaceShapeProgressOnly(TiFaceShapeVal.CLASSIC_FACE_SHAPE);
                return;
            default:
                return;
        }
    }

    private void setBarViewProgressMakeup() {
        this.tiBarView.selectMakeupBlusher();
        this.tiBarView.selectMakeupEyelash();
        this.tiBarView.selectMakeupEyebrow();
        this.tiBarView.selectMakeupEyeshadow();
        this.tiBarView.selectMakeupEyeline();
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_SHOW_GREEN_SCREEN)}, thread = EventThread.MAIN_THREAD)
    public void showGreenScreenView(Boolean bool) {
        if (bool.booleanValue()) {
            this.tiIndicatorContainer.setVisibility(8);
            this.tiBeautyLL.setVisibility(8);
            this.tiGreenScreenView.setVisibility(0);
            this.tiBarView.selectGreenScreenEdit();
            return;
        }
        this.tiIndicatorContainer.setVisibility(0);
        this.tiBeautyLL.setVisibility(0);
        this.tiGreenScreenView.setVisibility(8);
        this.tiBarView.hideSeekBar();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void showMakeupView(String str) {
        char c;
        switch (str.hashCode()) {
            case -1157079360:
                if (str.equals(RxBusAction.ACTION_EYEBROW)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1156797678:
                if (str.equals(RxBusAction.ACTION_EYELASH)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1156790148:
                if (str.equals(RxBusAction.ACTION_EYELINE)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case 118470788:
                if (str.equals(RxBusAction.ACTION_BLUSHER)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 553421909:
                if (str.equals(RxBusAction.ACTION_LIP_GLOSS)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 920292264:
                if (str.equals(RxBusAction.ACTION_EYESHADOW)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1085496788:
                if (str.equals(RxBusAction.ACTION_MAKEUP_BACK)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.tiIndicatorContainer.setVisibility(0);
                this.tiBeautyLL.setVisibility(0);
                this.tiMakeupView.setVisibility(8);
                this.tiBarView.hideSeekBar();
                return;
            case 1:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupBlusher();
                return;
            case 2:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupEyelash();
                return;
            case 3:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupEyebrow();
                return;
            case 4:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupEyeshadow();
                return;
            case 5:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupEyeline();
                return;
            case 6:
                this.tiIndicatorContainer.setVisibility(8);
                this.tiBeautyLL.setVisibility(8);
                this.tiMakeupView.setVisibility(0);
                this.tiBarView.selectMakeupLipGloss();
                return;
            default:
                return;
        }
    }
}
