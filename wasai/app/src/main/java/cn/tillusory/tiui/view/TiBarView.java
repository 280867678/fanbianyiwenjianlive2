package cn.tillusory.tiui.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import cn.tillusory.sdk.TiSDKManager;
import cn.tillusory.sdk.bean.TiHairEnum;
import cn.tillusory.tiui.C1559R;
import cn.tillusory.tiui.NasiSDKManager;
import cn.tillusory.tiui.custom.TiSharePreferences;
import cn.tillusory.tiui.model.RxBusAction;
import cn.tillusory.tiui.model.TiFaceShapeVal;
import cn.tillusory.tiui.model.TiMakeupConfig;
import cn.tillusory.tiui.model.TiQuickBeautyVal;
import com.hwangjr.rxbus.RxBus;
import com.hwangjr.rxbus.annotation.Subscribe;
import com.hwangjr.rxbus.annotation.Tag;
import com.hwangjr.rxbus.thread.EventThread;

/* loaded from: classes.dex */
public class TiBarView extends LinearLayout {
    private static String currentBeautyAction = "ACTION_SKIN_WHITENING";
    private static String currentFaceTrimAction = "ACTION_EYE_MAGNIFYING";
    private static String currentGreenScreenEditAction = "ACTION_GREEN_SCREEN_SIMILARITY";
    private TextView tiBubbleTV;
    private View tiMiddleV;
    private TextView tiNumberTV;
    private View tiProgressV;
    private ImageView tiRenderEnableIV;
    private SeekBar tiSeekBar;
    private static TiQuickBeautyVal tiQuickBeautyVal = TiQuickBeautyVal.STANDARD_QUICK_BEAUTY;
    private static TiFaceShapeVal tiFaceShapeVal = TiFaceShapeVal.CLASSIC_FACE_SHAPE;
    public static String tiFilterName = "";
    private static TiHairEnum tiHairEnum = TiHairEnum.NO_HAIR;
    private static String tiBlusherName = "";
    private static String tiEyelashName = "";
    private static String tiEyebrowName = "";
    private static String tiEyeshadowName = "";
    private static String tiEyelineName = "";
    private static String tiLipGloss = "";
    private static String tiGreenScreenName = "";
    private static int tiGreenScreenSimilarityValue = 0;
    private static int tiGreenScreenSmoothnessValue = 0;
    private static int tiGreenScreenAlphaValue = 0;
    private int tiSeekBarWidth = 0;
    private String currentAction = RxBusAction.ACTION_SKIN_WHITENING;
    private SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: cn.tillusory.tiui.view.TiBarView.1
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                String str = TiBarView.this.currentAction;
                char c = 65535;
                switch (str.hashCode()) {
                    case -2139209906:
                        if (str.equals(RxBusAction.ACTION_FACE_NARROWING)) {
                            c = '\r';
                            break;
                        }
                        break;
                    case -2099158816:
                        if (str.equals(RxBusAction.ACTION_SKIN_DARK_CIRCLE)) {
                            c = 4;
                            break;
                        }
                        break;
                    case -1945942473:
                        if (str.equals(RxBusAction.ACTION_MOUTH_TRANSFORMING)) {
                            c = 25;
                            break;
                        }
                        break;
                    case -1787937852:
                        if (str.equals(RxBusAction.ACTION_MOUTH_SMILING)) {
                            c = 28;
                            break;
                        }
                        break;
                    case -1685814879:
                        if (str.equals(RxBusAction.ACTION_FILTER)) {
                            c = '\"';
                            break;
                        }
                        break;
                    case -1675202904:
                        if (str.equals(RxBusAction.ACTION_SKIN_PRECISE_TENDERNESS)) {
                            c = '\n';
                            break;
                        }
                        break;
                    case -1404123424:
                        if (str.equals(RxBusAction.ACTION_SKIN_BLEMISH_REMOVAL)) {
                            c = 1;
                            break;
                        }
                        break;
                    case -1399036493:
                        if (str.equals(RxBusAction.ACTION_BROW_CORNER)) {
                            c = '!';
                            break;
                        }
                        break;
                    case -1265400699:
                        if (str.equals(RxBusAction.ACTION_BROW_HEIGHT)) {
                            c = 29;
                            break;
                        }
                        break;
                    case -1237151421:
                        if (str.equals(RxBusAction.ACTION_EYE_OUTER_CORNERS)) {
                            c = 20;
                            break;
                        }
                        break;
                    case -1157079360:
                        if (str.equals(RxBusAction.ACTION_EYEBROW)) {
                            c = '\'';
                            break;
                        }
                        break;
                    case -1156797678:
                        if (str.equals(RxBusAction.ACTION_EYELASH)) {
                            c = '&';
                            break;
                        }
                        break;
                    case -1156790148:
                        if (str.equals(RxBusAction.ACTION_EYELINE)) {
                            c = '*';
                            break;
                        }
                        break;
                    case -1150734780:
                        if (str.equals(RxBusAction.ACTION_BROW_LENGTH)) {
                            c = 30;
                            break;
                        }
                        break;
                    case -1140648225:
                        if (str.equals(RxBusAction.ACTION_BROW_SIZE)) {
                            c = ' ';
                            break;
                        }
                        break;
                    case -1000172088:
                        if (str.equals(RxBusAction.ACTION_BROW_SPACE)) {
                            c = 31;
                            break;
                        }
                        break;
                    case -652367897:
                        if (str.equals(RxBusAction.ACTION_EYE_CORNERS)) {
                            c = 22;
                            break;
                        }
                        break;
                    case -586956843:
                        if (str.equals(RxBusAction.ACTION_NOSE_MINIFYING)) {
                            c = 23;
                            break;
                        }
                        break;
                    case -529076149:
                        if (str.equals(RxBusAction.ACTION_HAIR)) {
                            c = '+';
                            break;
                        }
                        break;
                    case -519312591:
                        if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_SIMILARITY)) {
                            c = ',';
                            break;
                        }
                        break;
                    case -518536408:
                        if (str.equals(RxBusAction.ACTION_MOUTH_HEIGHT)) {
                            c = 26;
                            break;
                        }
                        break;
                    case -396058332:
                        if (str.equals(RxBusAction.ACTION_SKIN_WHITENING)) {
                            c = 0;
                            break;
                        }
                        break;
                    case -346735682:
                        if (str.equals(RxBusAction.ACTION_JAW_TRANSFORMING)) {
                            c = 16;
                            break;
                        }
                        break;
                    case -313373176:
                        if (str.equals(RxBusAction.ACTION_SKIN_SHARPNESS)) {
                            c = '\t';
                            break;
                        }
                        break;
                    case -53550959:
                        if (str.equals(RxBusAction.ACTION_SKIN_NASOLABIAL_FOLD)) {
                            c = 6;
                            break;
                        }
                        break;
                    case 12027064:
                        if (str.equals(RxBusAction.ACTION_EYE_MAGNIFYING)) {
                            c = 11;
                            break;
                        }
                        break;
                    case 118470788:
                        if (str.equals(RxBusAction.ACTION_BLUSHER)) {
                            c = '%';
                            break;
                        }
                        break;
                    case 148698993:
                        if (str.equals(RxBusAction.ACTION_SKIN_CROWS_FEET)) {
                            c = 5;
                            break;
                        }
                        break;
                    case 553421909:
                        if (str.equals(RxBusAction.ACTION_LIP_GLOSS)) {
                            c = ')';
                            break;
                        }
                        break;
                    case 628013104:
                        if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_ALPHA)) {
                            c = '.';
                            break;
                        }
                        break;
                    case 641406152:
                        if (str.equals(RxBusAction.ACTION_FACE_SHAPE)) {
                            c = '#';
                            break;
                        }
                        break;
                    case 675394412:
                        if (str.equals(RxBusAction.ACTION_EYE_SPACING)) {
                            c = 21;
                            break;
                        }
                        break;
                    case 920292264:
                        if (str.equals(RxBusAction.ACTION_EYESHADOW)) {
                            c = '(';
                            break;
                        }
                        break;
                    case 983157834:
                        if (str.equals(RxBusAction.ACTION_SKIN_BRIGHTNESS)) {
                            c = '\b';
                            break;
                        }
                        break;
                    case 1136825124:
                        if (str.equals(RxBusAction.ACTION_SKIN_TENDERNESS)) {
                            c = 3;
                            break;
                        }
                        break;
                    case 1225094934:
                        if (str.equals(RxBusAction.ACTION_JAWBONE_SLIMMING)) {
                            c = 15;
                            break;
                        }
                        break;
                    case 1296887123:
                        if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_SMOOTHNESS)) {
                            c = '-';
                            break;
                        }
                        break;
                    case 1321068273:
                        if (str.equals(RxBusAction.ACTION_NOSE_ELONGATING)) {
                            c = 24;
                            break;
                        }
                        break;
                    case 1341906800:
                        if (str.equals(RxBusAction.ACTION_CHEEKBONE_SLIMMING)) {
                            c = 14;
                            break;
                        }
                        break;
                    case 1389179929:
                        if (str.equals(RxBusAction.ACTION_SKIN_HIGH_LIGHT)) {
                            c = 7;
                            break;
                        }
                        break;
                    case 1421155614:
                        if (str.equals(RxBusAction.ACTION_CHIN_SLIMMING)) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1587602071:
                        if (str.equals(RxBusAction.ACTION_QUICK_BEAUTY)) {
                            c = '$';
                            break;
                        }
                        break;
                    case 1736563321:
                        if (str.equals(RxBusAction.ACTION_SKIN_PRECISE_BEAUTY)) {
                            c = 2;
                            break;
                        }
                        break;
                    case 1811461150:
                        if (str.equals(RxBusAction.ACTION_EYE_INNER_CORNERS)) {
                            c = 19;
                            break;
                        }
                        break;
                    case 1880002160:
                        if (str.equals(RxBusAction.ACTION_FOREHEAD_TRANSFORMING)) {
                            c = 18;
                            break;
                        }
                        break;
                    case 2026023386:
                        if (str.equals(RxBusAction.ACTION_JAW_SLIMMING)) {
                            c = 17;
                            break;
                        }
                        break;
                    case 2056928270:
                        if (str.equals(RxBusAction.ACTION_MOUTH_LIP_SIZE)) {
                            c = 27;
                            break;
                        }
                        break;
                }
                switch (c) {
                    case 0:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putWhiteningVal(i);
                        NasiSDKManager.setSkinWhitening(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 1:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putBlemishRemovalVal(i);
                        TiSharePreferences.getInstance().putPreciseBeautyVal(0);
                        NasiSDKManager.setSkinBlemishRemoval(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 2:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putPreciseBeautyVal(i);
                        TiSharePreferences.getInstance().putBlemishRemovalVal(0);
                        NasiSDKManager.setSkinPreciseBeauty(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 3:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putTendernessVal(i);
                        NasiSDKManager.setSkinTenderness(i);
                        TiSharePreferences.getInstance().putPreciseTendernessVal(0);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 4:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putDarkCircleVal(i);
                        NasiSDKManager.setDarkCircle(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 5:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putCrowsFeetVal(i);
                        NasiSDKManager.setCrowsFeet(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 6:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putNasolabialFold(i);
                        NasiSDKManager.setNasolabialFold(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 7:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putHighLight(i);
                        NasiSDKManager.setHighlight(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\b':
                        TiBarView.this.styleTransform(i);
                        int i2 = i - 50;
                        TiSharePreferences.getInstance().putBrightnessVal(i2);
                        NasiSDKManager.setSkinBrightness(i2);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\t':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putSharpnessVal(i);
                        NasiSDKManager.setSkinSharpness(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\n':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putPreciseTendernessVal(i);
                        TiSharePreferences.getInstance().putTendernessVal(0);
                        NasiSDKManager.setPreciseTenderness(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 11:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putEyeMagnifyingVal(i);
                        NasiSDKManager.setEyeMagnifying(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\f':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putChinSlimmingVal(i);
                        NasiSDKManager.setChinSlimming(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\r':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putFaceNarrowingVal(i);
                        NasiSDKManager.setFaceNarrowing(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 14:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putCheekboneSlimmingVal(i);
                        NasiSDKManager.setCheekboneSlimming(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 15:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putJawboneSlimmingVal(i);
                        NasiSDKManager.setJawboneSlimming(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 16:
                        TiBarView.this.styleTransform(i);
                        int i3 = i - 50;
                        TiSharePreferences.getInstance().putJawTransformingVal(i3);
                        NasiSDKManager.setJawTransforming(i3);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 17:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putJawSlimmingVal(i);
                        NasiSDKManager.setJawSlimming(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 18:
                        TiBarView.this.styleTransform(i);
                        int i4 = i - 50;
                        TiSharePreferences.getInstance().putForeheadTransformingVal(i4);
                        NasiSDKManager.setForeheadTransforming(i4);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 19:
                        TiBarView.this.styleTransform(i);
                        int i5 = i - 50;
                        TiSharePreferences.getInstance().putEyeInnerCornersVal(i5);
                        NasiSDKManager.setEyeInnerCorners(i5);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 20:
                        TiBarView.this.styleTransform(i);
                        int i6 = i - 50;
                        TiSharePreferences.getInstance().putEyeOuterCornersVal(i6);
                        NasiSDKManager.setEyeOuterCorners(i6);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 21:
                        TiBarView.this.styleTransform(i);
                        int i7 = i - 50;
                        TiSharePreferences.getInstance().putEyeSpacingVal(i7);
                        NasiSDKManager.setEyeSpacing(i7);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 22:
                        TiBarView.this.styleTransform(i);
                        int i8 = i - 50;
                        TiSharePreferences.getInstance().putEyeCornersVal(i8);
                        NasiSDKManager.setEyeCorners(i8);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 23:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putNoseMinifyingVal(i);
                        NasiSDKManager.setNoseMinifying(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 24:
                        TiBarView.this.styleTransform(i);
                        int i9 = i - 50;
                        TiSharePreferences.getInstance().putNoseElongatingVal(i9);
                        NasiSDKManager.setNoseElongating(i9);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 25:
                        TiBarView.this.styleTransform(i);
                        int i10 = i - 50;
                        TiSharePreferences.getInstance().putMouthTransformingVal(i10);
                        NasiSDKManager.setMouthTransforming(i10);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 26:
                        TiBarView.this.styleTransform(i);
                        int i11 = i - 50;
                        TiSharePreferences.getInstance().putMouthHeightVal(i11);
                        NasiSDKManager.setMouthHeight(i11);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 27:
                        TiBarView.this.styleTransform(i);
                        int i12 = i - 50;
                        TiSharePreferences.getInstance().putMouthLipSizeVal(i12);
                        NasiSDKManager.setMouthLipSize(i12);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 28:
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putMouthSmilingVal(i);
                        NasiSDKManager.setMouthSmiling(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 29:
                        TiBarView.this.styleTransform(i);
                        int i13 = i - 50;
                        TiSharePreferences.getInstance().putBrowHeightVal(i13);
                        NasiSDKManager.setBrowHeight(i13);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 30:
                        TiBarView.this.styleTransform(i);
                        int i14 = i - 50;
                        TiSharePreferences.getInstance().putBrowLengthVal(i14);
                        NasiSDKManager.setBrowLength(i14);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case 31:
                        TiBarView.this.styleTransform(i);
                        int i15 = i - 50;
                        TiSharePreferences.getInstance().putBrowSpaceVal(i15);
                        NasiSDKManager.setBrowSpace(i15);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case ' ':
                        TiBarView.this.styleTransform(i);
                        int i16 = i - 50;
                        TiSharePreferences.getInstance().putBrowSizeVal(i16);
                        NasiSDKManager.setBrowSize(i16);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '!':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putBrowCornerVal(i);
                        NasiSDKManager.setBrowCorner(i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\"':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putBeautyFilterVal(TiBarView.tiFilterName, i);
                        NasiSDKManager.setBeautyFilter(TiBarView.tiFilterName, i);
                        return;
                    case '#':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putFaceShapeVal(TiBarView.tiFaceShapeVal.name(), i);
                        TiSharePreferences.getInstance().putFaceShapeRelated(TiBarView.tiFaceShapeVal, i);
                        NasiSDKManager.setFaceShape(TiBarView.tiFaceShapeVal.faceShapeEnum, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '$':
                        TiBarView.this.styleNormal(i);
                        TiSharePreferences.getInstance().putQuickBeautyVal(TiBarView.tiQuickBeautyVal.name(), i);
                        TiSharePreferences.getInstance().putQuickBeautyRelated(TiBarView.tiQuickBeautyVal, i);
                        TiSharePreferences.getInstance().putFilterSelectPosition(TiBarView.tiQuickBeautyVal.filterPosition);
                        TiSharePreferences.getInstance().putBeautyFilterVal(TiBarView.tiQuickBeautyVal.filterName, (int) (TiBarView.tiQuickBeautyVal.filterVal * (i / 100.0f)));
                        NasiSDKManager.setOnekeyBeauty(TiBarView.tiQuickBeautyVal.onekeyBeautyEnum, i);
                        return;
                    case '%':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setBlusher(TiBarView.tiBlusherName, i);
                        TiSharePreferences.getInstance().putBlusherVal(TiBarView.tiBlusherName, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '&':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setEyeLash(TiBarView.tiEyelashName, i);
                        TiSharePreferences.getInstance().putEyelashVal(TiBarView.tiEyelashName, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '\'':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setEyeBrow(TiBarView.tiEyebrowName, i);
                        TiSharePreferences.getInstance().putEyebrowVal(TiBarView.tiEyebrowName, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '(':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setEyeShadow(TiBarView.tiEyeshadowName, i);
                        TiSharePreferences.getInstance().putEyeshadowVal(TiBarView.tiEyeshadowName, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case ')':
                        TiBarView.this.styleNormal(i);
                        Log.e("设置唇彩：" + TiBarView.tiLipGloss, i + "%");
                        NasiSDKManager.setLipGloss(TiBarView.tiLipGloss, i);
                        TiSharePreferences.getInstance().putLipGlossVal(TiBarView.tiLipGloss, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '*':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setEyeLine(TiBarView.tiEyelineName, i);
                        TiSharePreferences.getInstance().putEyelineVal(TiBarView.tiEyelineName, i);
                        TiBarView.this.enabledBtnReset();
                        return;
                    case '+':
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setHair(TiBarView.tiHairEnum, i);
                        TiSharePreferences.getInstance().setHairProgress(TiBarView.tiHairEnum, i);
                        return;
                    case ',':
                        TiBarView.this.styleTransform(i);
                        int i17 = i - 50;
                        int unused = TiBarView.tiGreenScreenSimilarityValue = i17;
                        NasiSDKManager.setGreenScreen(TiBarView.tiGreenScreenName, TiBarView.tiGreenScreenSimilarityValue, TiBarView.tiGreenScreenSmoothnessValue, TiBarView.tiGreenScreenAlphaValue);
                        TiSharePreferences.getInstance().putGreenScreenSimilarityVal(i17);
                        TiBarView.this.enabledGreenScreenRestore();
                        return;
                    case '-':
                        int unused2 = TiBarView.tiGreenScreenSmoothnessValue = i;
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setGreenScreen(TiBarView.tiGreenScreenName, TiBarView.tiGreenScreenSimilarityValue, TiBarView.tiGreenScreenSmoothnessValue, TiBarView.tiGreenScreenAlphaValue);
                        TiSharePreferences.getInstance().putGreenScreenSmoothnessVal(i);
                        TiBarView.this.enabledGreenScreenRestore();
                        return;
                    case '.':
                        int unused3 = TiBarView.tiGreenScreenAlphaValue = i;
                        TiBarView.this.styleNormal(i);
                        NasiSDKManager.setGreenScreen(TiBarView.tiGreenScreenName, TiBarView.tiGreenScreenSimilarityValue, TiBarView.tiGreenScreenSmoothnessValue, TiBarView.tiGreenScreenAlphaValue);
                        TiSharePreferences.getInstance().putGreenScreenAlphaVal(i);
                        TiBarView.this.enabledGreenScreenRestore();
                        return;
                    default:
                        return;
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            TiBarView.this.tiBubbleTV.setVisibility(0);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            TiBarView.this.tiBubbleTV.setVisibility(8);
        }
    };

    public TiBarView(Context context) {
        super(context);
    }

    public TiBarView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TiBarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public TiBarView init(TiSDKManager tiSDKManager) {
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
        LayoutInflater.from(getContext()).inflate(C1559R.C1562layout.layout_ti_bar, this);
        this.tiBubbleTV = (TextView) findViewById(C1559R.C1561id.tiBubbleTV);
        this.tiNumberTV = (TextView) findViewById(C1559R.C1561id.tiNumberTV);
        this.tiSeekBar = (SeekBar) findViewById(C1559R.C1561id.tiSeekBar);
        this.tiProgressV = findViewById(C1559R.C1561id.tiProgressV);
        this.tiMiddleV = findViewById(C1559R.C1561id.tiMiddleV);
        this.tiRenderEnableIV = (ImageView) findViewById(C1559R.C1561id.tiRenderEnableIV);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initData() {
        this.tiSeekBar.setOnSeekBarChangeListener(this.onSeekBarChangeListener);
        this.tiSeekBar.setProgress(0);
        this.tiRenderEnableIV.setOnTouchListener(new View.OnTouchListener() { // from class: cn.tillusory.tiui.view.TiBarView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                switch (motionEvent.getAction()) {
                    case 0:
                        NasiSDKManager.renderEnable(false);
                        return true;
                    case 1:
                        NasiSDKManager.renderEnable(true);
                        return true;
                    default:
                        return false;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void styleNormal(final int i) {
        this.tiMiddleV.setVisibility(8);
        final StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append("%");
        this.tiNumberTV.setText(sb);
        int i2 = this.tiSeekBarWidth;
        if (i2 <= 0) {
            this.tiSeekBar.post(new Runnable() { // from class: cn.tillusory.tiui.view.TiBarView.3
                @Override // java.lang.Runnable
                public void run() {
                    TiBarView tiBarView = TiBarView.this;
                    tiBarView.tiSeekBarWidth = tiBarView.tiSeekBar.getWidth();
                    float width = TiBarView.this.tiSeekBar.getWidth() - ((TiBarView.this.getContext().getResources().getDisplayMetrics().density * 34.0f) + 0.5f);
                    TiBarView.this.tiBubbleTV.setText(sb);
                    float f = width / 100.0f;
                    TiBarView.this.tiBubbleTV.setX((i * f) + (TiBarView.this.getContext().getResources().getDisplayMetrics().density * 1.0f) + 0.5f);
                    TiBarView.this.tiProgressV.setVisibility(0);
                    ViewGroup.LayoutParams layoutParams = TiBarView.this.tiProgressV.getLayoutParams();
                    layoutParams.width = (int) (f * i);
                    TiBarView.this.tiProgressV.setLayoutParams(layoutParams);
                }
            });
            return;
        }
        float f = i2 - ((getContext().getResources().getDisplayMetrics().density * 34.0f) + 0.5f);
        this.tiBubbleTV.setText(sb);
        float f2 = (f / 100.0f) * i;
        this.tiBubbleTV.setX((getContext().getResources().getDisplayMetrics().density * 1.0f) + 0.5f + f2);
        this.tiProgressV.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.tiProgressV.getLayoutParams();
        this.tiProgressV.setX((getContext().getResources().getDisplayMetrics().density * 16.0f) + 0.5f);
        layoutParams.width = (int) f2;
        this.tiProgressV.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void styleTransform(int i) {
        this.tiMiddleV.setVisibility((i <= 48 || i >= 52) ? 0 : 8);
        StringBuilder sb = new StringBuilder();
        int i2 = i - 50;
        sb.append(i2);
        sb.append("%");
        this.tiNumberTV.setText(sb);
        float width = this.tiSeekBar.getWidth() - ((getContext().getResources().getDisplayMetrics().density * 34.0f) + 0.5f);
        this.tiBubbleTV.setText(sb);
        float f = (width / 100.0f) * i;
        this.tiBubbleTV.setX((getContext().getResources().getDisplayMetrics().density * 1.0f) + 0.5f + f);
        this.tiProgressV.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = this.tiProgressV.getLayoutParams();
        if (i < 51) {
            this.tiProgressV.setX(f + (getContext().getResources().getDisplayMetrics().density * 16.0f) + 0.5f);
            layoutParams.width = (int) ((width * (50 - i)) / 100.0f);
        } else {
            this.tiProgressV.setX((width / 2.0f) + (getContext().getResources().getDisplayMetrics().density * 16.0f) + 0.5f);
            layoutParams.width = (int) ((width * i2) / 100.0f);
        }
        this.tiProgressV.setLayoutParams(layoutParams);
    }

    public void selectQuickBeauty(boolean z) {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(true);
        if (z) {
            busCurrentQuickBeauty(tiQuickBeautyVal);
        } else {
            showQuickBeautyProgressOnly(tiQuickBeautyVal);
        }
    }

    public void selectBeauty() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getBeautyEnable());
        busCurrentAction(currentBeautyAction);
    }

    public void selectFaceShape(boolean z) {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(true);
        if (z) {
            busCurrentFaceShape(tiFaceShapeVal);
        } else {
            showFaceShapeProgressOnly(tiFaceShapeVal);
        }
    }

    public void selectFaceTrim() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getFaceTrimEnable());
        busCurrentAction(currentFaceTrimAction);
    }

    public void selectFilter() {
        this.tiSeekBar.setEnabled(true);
        showFilterProgressOnly(tiFilterName);
    }

    public void selectMakeupBlusher() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentBlusher(tiBlusherName);
    }

    public void selectMakeupEyelash() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentEyelash(tiEyelashName);
    }

    public void selectMakeupEyebrow() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentEyebrow(tiEyebrowName);
    }

    public void selectMakeupEyeshadow() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentEyeshadow(tiEyeshadowName);
    }

    public void selectMakeupEyeline() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentEyeline(tiEyelineName);
    }

    public void selectMakeupLipGloss() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(TiSharePreferences.getInstance().getMakeupEnable());
        busCurrentLipGloss(tiLipGloss);
    }

    public void selectHair() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(true);
        busCurrentHair(tiHairEnum);
    }

    public void selectGreenScreenEdit() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiSeekBar.setEnabled(true);
        busCurrentAction(currentGreenScreenEditAction);
    }

    public void hideSeekBar() {
        this.tiNumberTV.setVisibility(4);
        this.tiSeekBar.setVisibility(4);
        this.tiProgressV.setVisibility(8);
        this.tiMiddleV.setVisibility(8);
    }

    public void showNormalSeekBar() {
        this.tiNumberTV.setVisibility(0);
        this.tiSeekBar.setVisibility(0);
        this.tiProgressV.setVisibility(0);
        this.tiMiddleV.setVisibility(8);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_QUICK_BEAUTY)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentQuickBeauty(TiQuickBeautyVal tiQuickBeautyVal2) {
        this.currentAction = RxBusAction.ACTION_QUICK_BEAUTY;
        tiQuickBeautyVal = tiQuickBeautyVal2;
        tiFilterName = tiQuickBeautyVal.filterName;
        showNormalSeekBar();
        int quickBeautyVal = TiSharePreferences.getInstance().getQuickBeautyVal(tiQuickBeautyVal.name());
        this.tiSeekBar.setProgress(quickBeautyVal);
        styleNormal(quickBeautyVal);
        NasiSDKManager.setOnekeyBeauty(tiQuickBeautyVal.onekeyBeautyEnum, quickBeautyVal);
        TiSharePreferences.getInstance().putQuickBeautyRelated(tiQuickBeautyVal, quickBeautyVal);
        TiSharePreferences.getInstance().putBeautyFilterVal(tiQuickBeautyVal.filterName, quickBeautyVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_QUICK_BEAUTY_SELECTION)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentQuickBeautySelection(TiQuickBeautyVal tiQuickBeautyVal2) {
        this.currentAction = RxBusAction.ACTION_QUICK_BEAUTY;
        tiQuickBeautyVal = tiQuickBeautyVal2;
        tiFilterName = tiQuickBeautyVal.filterName;
        showNormalSeekBar();
        int quickBeautyVal = TiSharePreferences.getInstance().getQuickBeautyVal(tiQuickBeautyVal.name());
        this.tiSeekBar.setProgress(quickBeautyVal);
        styleNormal(quickBeautyVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_FACE_SHAPE)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentFaceShape(TiFaceShapeVal tiFaceShapeVal2) {
        this.currentAction = RxBusAction.ACTION_FACE_SHAPE;
        tiFaceShapeVal = tiFaceShapeVal2;
        showNormalSeekBar();
        int faceShapeVal = TiSharePreferences.getInstance().getFaceShapeVal(tiFaceShapeVal.name());
        this.tiSeekBar.setProgress(faceShapeVal);
        styleNormal(faceShapeVal);
        NasiSDKManager.setFaceShape(tiFaceShapeVal.faceShapeEnum, faceShapeVal);
        TiSharePreferences.getInstance().putFaceShapeVal(tiFaceShapeVal.name(), faceShapeVal);
        TiSharePreferences.getInstance().putFaceShapeRelated(tiFaceShapeVal, faceShapeVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_FACE_SHAPE_SELECTION)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentFaceShapeSelection(TiFaceShapeVal tiFaceShapeVal2) {
        this.currentAction = RxBusAction.ACTION_FACE_SHAPE;
        tiFaceShapeVal = tiFaceShapeVal2;
        showNormalSeekBar();
        int faceShapeVal = TiSharePreferences.getInstance().getFaceShapeVal(tiFaceShapeVal.name());
        this.tiSeekBar.setProgress(faceShapeVal);
        styleNormal(faceShapeVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_FILTER)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentFilter(String str) {
        this.currentAction = RxBusAction.ACTION_FILTER;
        tiFilterName = str;
        if (str.equals("")) {
            hideSeekBar();
            NasiSDKManager.setBeautyFilter(str, 0);
            return;
        }
        showNormalSeekBar();
        int beautyFilterVal = TiSharePreferences.getInstance().getBeautyFilterVal(str);
        this.tiSeekBar.setProgress(beautyFilterVal);
        styleNormal(beautyFilterVal);
        NasiSDKManager.setBeautyFilter(str, beautyFilterVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_FILTER_SELECTION)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentFilterSelection(String str) {
        this.currentAction = RxBusAction.ACTION_FILTER;
        tiFilterName = str;
        if (str.equals("")) {
            hideSeekBar();
            return;
        }
        showNormalSeekBar();
        int beautyFilterVal = TiSharePreferences.getInstance().getBeautyFilterVal(str);
        this.tiSeekBar.setProgress(beautyFilterVal);
        styleNormal(beautyFilterVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_HAIR)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentHair(TiHairEnum tiHairEnum2) {
        this.currentAction = RxBusAction.ACTION_HAIR;
        tiHairEnum = tiHairEnum2;
        if (tiHairEnum == TiHairEnum.NO_HAIR) {
            hideSeekBar();
            NasiSDKManager.setHair(tiHairEnum, 0);
            TiSharePreferences.getInstance().setHairProgress(tiHairEnum, 0);
            return;
        }
        showNormalSeekBar();
        int hairProgress = TiSharePreferences.getInstance().getHairProgress(tiHairEnum);
        this.tiSeekBar.setProgress(hairProgress);
        styleNormal(hairProgress);
        NasiSDKManager.setHair(tiHairEnum, hairProgress);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_BLUSHER)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentBlusher(String str) {
        this.currentAction = RxBusAction.ACTION_BLUSHER;
        tiBlusherName = str;
        if (tiBlusherName.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setBlusher(tiBlusherName, 0);
            return;
        }
        showNormalSeekBar();
        int blusherVal = TiSharePreferences.getInstance().getBlusherVal(tiBlusherName);
        this.tiSeekBar.setProgress(blusherVal);
        styleNormal(blusherVal);
        NasiSDKManager.setBlusher(tiBlusherName, blusherVal);
        TiSharePreferences.getInstance().putBlusherVal(tiBlusherName, blusherVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_EYELASH)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentEyelash(String str) {
        this.currentAction = RxBusAction.ACTION_EYELASH;
        tiEyelashName = str;
        if (tiEyelashName.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setEyeLash(tiEyelashName, 0);
            return;
        }
        showNormalSeekBar();
        int eyelashVal = TiSharePreferences.getInstance().getEyelashVal(tiEyelashName);
        this.tiSeekBar.setProgress(eyelashVal);
        styleNormal(eyelashVal);
        NasiSDKManager.setEyeLash(tiEyelashName, eyelashVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_EYEBROW)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentEyebrow(String str) {
        this.currentAction = RxBusAction.ACTION_EYEBROW;
        tiEyebrowName = str;
        if (tiEyebrowName.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setEyeBrow(tiEyebrowName, 0);
            return;
        }
        showNormalSeekBar();
        int eyebrowVal = TiSharePreferences.getInstance().getEyebrowVal(tiEyebrowName);
        this.tiSeekBar.setProgress(eyebrowVal);
        styleNormal(eyebrowVal);
        NasiSDKManager.setEyeBrow(tiEyebrowName, eyebrowVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_EYESHADOW)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentEyeshadow(String str) {
        this.currentAction = RxBusAction.ACTION_EYESHADOW;
        tiEyeshadowName = str;
        if (tiEyeshadowName.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setEyeShadow(tiEyeshadowName, 0);
            return;
        }
        showNormalSeekBar();
        int eyeshadowVal = TiSharePreferences.getInstance().getEyeshadowVal(tiEyeshadowName);
        this.tiSeekBar.setProgress(eyeshadowVal);
        styleNormal(eyeshadowVal);
        NasiSDKManager.setEyeShadow(tiEyeshadowName, eyeshadowVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_EYELINE)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentEyeline(String str) {
        this.currentAction = RxBusAction.ACTION_EYELINE;
        tiEyelineName = str;
        if (tiEyelineName.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setEyeLine(tiEyelineName, 0);
            return;
        }
        showNormalSeekBar();
        int eyelineVal = TiSharePreferences.getInstance().getEyelineVal(tiEyelineName);
        this.tiSeekBar.setProgress(eyelineVal);
        styleNormal(eyelineVal);
        NasiSDKManager.setEyeLine(tiEyelineName, eyelineVal);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_LIP_GLOSS)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentLipGloss(String str) {
        this.currentAction = RxBusAction.ACTION_LIP_GLOSS;
        tiLipGloss = str;
        if (tiLipGloss.equals(TiMakeupConfig.TiMakeup.NO_MAKEUP.getName())) {
            hideSeekBar();
            NasiSDKManager.setLipGloss(str, 0);
            return;
        }
        showNormalSeekBar();
        int lipGlossValue = TiSharePreferences.getInstance().getLipGlossValue(tiLipGloss);
        this.tiSeekBar.setProgress(lipGlossValue);
        styleNormal(lipGlossValue);
        NasiSDKManager.setLipGloss(tiLipGloss, lipGlossValue);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_GREEN_SCREEN)}, thread = EventThread.MAIN_THREAD)
    public void busCurrentGreenScreen(String str) {
        tiGreenScreenName = str;
        tiGreenScreenSimilarityValue = TiSharePreferences.getInstance().getGreenScreenSimilarityVal();
        tiGreenScreenSmoothnessValue = TiSharePreferences.getInstance().getGreenScreenSmoothnessVal();
        tiGreenScreenAlphaValue = TiSharePreferences.getInstance().getGreenScreenAlphaVal();
        NasiSDKManager.setGreenScreen(str, tiGreenScreenSimilarityValue, tiGreenScreenSmoothnessValue, tiGreenScreenAlphaValue);
    }

    @Subscribe(tags = {@Tag(RxBusAction.ACTION_RESTORE_GREEN_SCREEN)}, thread = EventThread.MAIN_THREAD)
    public void restoreGreenScreen(Boolean bool) {
        NasiSDKManager.setGreenScreen(tiGreenScreenName, 0, 0, 0);
        busCurrentAction(currentGreenScreenEditAction);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Subscribe(thread = EventThread.MAIN_THREAD)
    public void busCurrentAction(String str) {
        char c;
        this.currentAction = str;
        switch (str.hashCode()) {
            case -2139209906:
                if (str.equals(RxBusAction.ACTION_FACE_NARROWING)) {
                    c = '\r';
                    break;
                }
                c = 65535;
                break;
            case -2099158816:
                if (str.equals(RxBusAction.ACTION_SKIN_DARK_CIRCLE)) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1945942473:
                if (str.equals(RxBusAction.ACTION_MOUTH_TRANSFORMING)) {
                    c = 25;
                    break;
                }
                c = 65535;
                break;
            case -1787937852:
                if (str.equals(RxBusAction.ACTION_MOUTH_SMILING)) {
                    c = 28;
                    break;
                }
                c = 65535;
                break;
            case -1675202904:
                if (str.equals(RxBusAction.ACTION_SKIN_PRECISE_TENDERNESS)) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1404123424:
                if (str.equals(RxBusAction.ACTION_SKIN_BLEMISH_REMOVAL)) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -1399036493:
                if (str.equals(RxBusAction.ACTION_BROW_CORNER)) {
                    c = '!';
                    break;
                }
                c = 65535;
                break;
            case -1265400699:
                if (str.equals(RxBusAction.ACTION_BROW_HEIGHT)) {
                    c = 29;
                    break;
                }
                c = 65535;
                break;
            case -1237151421:
                if (str.equals(RxBusAction.ACTION_EYE_OUTER_CORNERS)) {
                    c = 20;
                    break;
                }
                c = 65535;
                break;
            case -1150734780:
                if (str.equals(RxBusAction.ACTION_BROW_LENGTH)) {
                    c = 30;
                    break;
                }
                c = 65535;
                break;
            case -1140648225:
                if (str.equals(RxBusAction.ACTION_BROW_SIZE)) {
                    c = ' ';
                    break;
                }
                c = 65535;
                break;
            case -1000172088:
                if (str.equals(RxBusAction.ACTION_BROW_SPACE)) {
                    c = 31;
                    break;
                }
                c = 65535;
                break;
            case -652367897:
                if (str.equals(RxBusAction.ACTION_EYE_CORNERS)) {
                    c = 22;
                    break;
                }
                c = 65535;
                break;
            case -586956843:
                if (str.equals(RxBusAction.ACTION_NOSE_MINIFYING)) {
                    c = 23;
                    break;
                }
                c = 65535;
                break;
            case -519312591:
                if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_SIMILARITY)) {
                    c = '\"';
                    break;
                }
                c = 65535;
                break;
            case -518536408:
                if (str.equals(RxBusAction.ACTION_MOUTH_HEIGHT)) {
                    c = 26;
                    break;
                }
                c = 65535;
                break;
            case -396058332:
                if (str.equals(RxBusAction.ACTION_SKIN_WHITENING)) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -346735682:
                if (str.equals(RxBusAction.ACTION_JAW_TRANSFORMING)) {
                    c = 16;
                    break;
                }
                c = 65535;
                break;
            case -313373176:
                if (str.equals(RxBusAction.ACTION_SKIN_SHARPNESS)) {
                    c = '\n';
                    break;
                }
                c = 65535;
                break;
            case -53550959:
                if (str.equals(RxBusAction.ACTION_SKIN_NASOLABIAL_FOLD)) {
                    c = 7;
                    break;
                }
                c = 65535;
                break;
            case 12027064:
                if (str.equals(RxBusAction.ACTION_EYE_MAGNIFYING)) {
                    c = 11;
                    break;
                }
                c = 65535;
                break;
            case 148698993:
                if (str.equals(RxBusAction.ACTION_SKIN_CROWS_FEET)) {
                    c = 6;
                    break;
                }
                c = 65535;
                break;
            case 628013104:
                if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_ALPHA)) {
                    c = '$';
                    break;
                }
                c = 65535;
                break;
            case 675394412:
                if (str.equals(RxBusAction.ACTION_EYE_SPACING)) {
                    c = 21;
                    break;
                }
                c = 65535;
                break;
            case 983157834:
                if (str.equals(RxBusAction.ACTION_SKIN_BRIGHTNESS)) {
                    c = '\t';
                    break;
                }
                c = 65535;
                break;
            case 1136825124:
                if (str.equals(RxBusAction.ACTION_SKIN_TENDERNESS)) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1225094934:
                if (str.equals(RxBusAction.ACTION_JAWBONE_SLIMMING)) {
                    c = 15;
                    break;
                }
                c = 65535;
                break;
            case 1296887123:
                if (str.equals(RxBusAction.ACTION_GREEN_SCREEN_SMOOTHNESS)) {
                    c = '#';
                    break;
                }
                c = 65535;
                break;
            case 1321068273:
                if (str.equals(RxBusAction.ACTION_NOSE_ELONGATING)) {
                    c = 24;
                    break;
                }
                c = 65535;
                break;
            case 1341906800:
                if (str.equals(RxBusAction.ACTION_CHEEKBONE_SLIMMING)) {
                    c = 14;
                    break;
                }
                c = 65535;
                break;
            case 1389179929:
                if (str.equals(RxBusAction.ACTION_SKIN_HIGH_LIGHT)) {
                    c = '\b';
                    break;
                }
                c = 65535;
                break;
            case 1421155614:
                if (str.equals(RxBusAction.ACTION_CHIN_SLIMMING)) {
                    c = '\f';
                    break;
                }
                c = 65535;
                break;
            case 1736563321:
                if (str.equals(RxBusAction.ACTION_SKIN_PRECISE_BEAUTY)) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1811461150:
                if (str.equals(RxBusAction.ACTION_EYE_INNER_CORNERS)) {
                    c = 19;
                    break;
                }
                c = 65535;
                break;
            case 1880002160:
                if (str.equals(RxBusAction.ACTION_FOREHEAD_TRANSFORMING)) {
                    c = 18;
                    break;
                }
                c = 65535;
                break;
            case 2026023386:
                if (str.equals(RxBusAction.ACTION_JAW_SLIMMING)) {
                    c = 17;
                    break;
                }
                c = 65535;
                break;
            case 2056928270:
                if (str.equals(RxBusAction.ACTION_MOUTH_LIP_SIZE)) {
                    c = 27;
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
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getWhiteningVal());
                styleNormal(TiSharePreferences.getInstance().getWhiteningVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_WHITENING;
                return;
            case 1:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBlemishRemovalVal());
                styleNormal(TiSharePreferences.getInstance().getBlemishRemovalVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_BLEMISH_REMOVAL;
                NasiSDKManager.setSkinBlemishRemoval(TiSharePreferences.getInstance().getBlemishRemovalVal());
                return;
            case 2:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getPreciseBeautyVal());
                styleNormal(TiSharePreferences.getInstance().getPreciseBeautyVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_PRECISE_BEAUTY;
                NasiSDKManager.setSkinPreciseBeauty(TiSharePreferences.getInstance().getPreciseBeautyVal());
                return;
            case 3:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getTendernessVal());
                styleNormal(TiSharePreferences.getInstance().getTendernessVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_TENDERNESS;
                return;
            case 4:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getPreciseTendernessVal());
                styleNormal(TiSharePreferences.getInstance().getPreciseTendernessVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_PRECISE_TENDERNESS;
                return;
            case 5:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getDarkCircleVal());
                styleNormal(TiSharePreferences.getInstance().getDarkCircleVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_DARK_CIRCLE;
                return;
            case 6:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getCrowsFeetVal());
                styleNormal(TiSharePreferences.getInstance().getCrowsFeetVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_CROWS_FEET;
                return;
            case 7:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getNasolabialFold());
                styleNormal(TiSharePreferences.getInstance().getNasolabialFold());
                currentBeautyAction = RxBusAction.ACTION_SKIN_NASOLABIAL_FOLD;
                return;
            case '\b':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getHighLight());
                styleNormal(TiSharePreferences.getInstance().getHighLight());
                currentBeautyAction = RxBusAction.ACTION_SKIN_HIGH_LIGHT;
                return;
            case '\t':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrightnessVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getBrightnessVal() + 50);
                currentBeautyAction = RxBusAction.ACTION_SKIN_BRIGHTNESS;
                return;
            case '\n':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getSharpnessVal());
                styleNormal(TiSharePreferences.getInstance().getSharpnessVal());
                currentBeautyAction = RxBusAction.ACTION_SKIN_SHARPNESS;
                return;
            case 11:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getEyeMagnifyingVal());
                styleNormal(TiSharePreferences.getInstance().getEyeMagnifyingVal());
                currentFaceTrimAction = RxBusAction.ACTION_EYE_MAGNIFYING;
                return;
            case '\f':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getChinSlimmingVal());
                styleNormal(TiSharePreferences.getInstance().getChinSlimmingVal());
                currentFaceTrimAction = RxBusAction.ACTION_CHIN_SLIMMING;
                return;
            case '\r':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getFaceNarrowingVal());
                styleNormal(TiSharePreferences.getInstance().getFaceNarrowingVal());
                currentFaceTrimAction = RxBusAction.ACTION_FACE_NARROWING;
                return;
            case 14:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getCheekboneSlimmingVal());
                styleNormal(TiSharePreferences.getInstance().getCheekboneSlimmingVal());
                currentFaceTrimAction = RxBusAction.ACTION_CHEEKBONE_SLIMMING;
                return;
            case 15:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getJawboneSlimmingVal());
                styleNormal(TiSharePreferences.getInstance().getJawboneSlimmingVal());
                currentFaceTrimAction = RxBusAction.ACTION_JAWBONE_SLIMMING;
                return;
            case 16:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getJawTransformingVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getJawTransformingVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_JAW_TRANSFORMING;
                return;
            case 17:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getJawSlimmingVal());
                Log.e("削下把：", TiSharePreferences.getInstance().getJawSlimmingVal() + "%");
                styleNormal(TiSharePreferences.getInstance().getJawSlimmingVal());
                currentFaceTrimAction = RxBusAction.ACTION_JAW_SLIMMING;
                return;
            case 18:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getForeheadTransformingVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getForeheadTransformingVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_FOREHEAD_TRANSFORMING;
                return;
            case 19:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getEyeInnerCornersVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getEyeInnerCornersVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_EYE_INNER_CORNERS;
                return;
            case 20:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getEyeOuterCornersVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getEyeOuterCornersVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_EYE_OUTER_CORNERS;
                return;
            case 21:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getEyeSpacingVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getEyeSpacingVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_EYE_SPACING;
                return;
            case 22:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getEyeCornersVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getEyeCornersVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_EYE_CORNERS;
                return;
            case 23:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getNoseMinifyingVal());
                styleNormal(TiSharePreferences.getInstance().getNoseMinifyingVal());
                currentFaceTrimAction = RxBusAction.ACTION_NOSE_MINIFYING;
                return;
            case 24:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getNoseElongatingVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getNoseElongatingVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_NOSE_ELONGATING;
                return;
            case 25:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getMouthTransformingVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getMouthTransformingVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_MOUTH_TRANSFORMING;
                return;
            case 26:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getMouthHeightVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getMouthHeightVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_MOUTH_HEIGHT;
                return;
            case 27:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getMouthLipSizeVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getMouthLipSizeVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_MOUTH_LIP_SIZE;
                return;
            case 28:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getMouthSmilingVal());
                styleNormal(TiSharePreferences.getInstance().getMouthSmilingVal());
                currentFaceTrimAction = RxBusAction.ACTION_MOUTH_SMILING;
                return;
            case 29:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrowHeightVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getBrowHeightVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_BROW_HEIGHT;
                return;
            case 30:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrowLengthVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getBrowLengthVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_BROW_LENGTH;
                return;
            case 31:
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrowSpaceVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getBrowSpaceVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_BROW_SPACE;
                return;
            case ' ':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrowSizeVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getBrowSizeVal() + 50);
                currentFaceTrimAction = RxBusAction.ACTION_BROW_SIZE;
                return;
            case '!':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBrowCornerVal());
                styleNormal(TiSharePreferences.getInstance().getBrowCornerVal());
                currentFaceTrimAction = RxBusAction.ACTION_BROW_CORNER;
                return;
            case '\"':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getGreenScreenSimilarityVal() + 50);
                styleTransform(TiSharePreferences.getInstance().getGreenScreenSimilarityVal() + 50);
                currentGreenScreenEditAction = RxBusAction.ACTION_GREEN_SCREEN_SIMILARITY;
                return;
            case '#':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getGreenScreenSmoothnessVal());
                styleNormal(TiSharePreferences.getInstance().getGreenScreenSmoothnessVal());
                currentGreenScreenEditAction = RxBusAction.ACTION_GREEN_SCREEN_SMOOTHNESS;
                return;
            case '$':
                this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getGreenScreenAlphaVal());
                styleNormal(TiSharePreferences.getInstance().getGreenScreenAlphaVal());
                currentGreenScreenEditAction = RxBusAction.ACTION_GREEN_SCREEN_ALPHA;
                return;
            default:
                return;
        }
    }

    @Subscribe(tags = {@Tag("ACTION_CHANGE_BAR_VIEW_COLOR")}, thread = EventThread.MAIN_THREAD)
    public void changeViewColor(Boolean bool) {
        if (bool.booleanValue()) {
            this.tiNumberTV.setTextColor(getResources().getColor(C1559R.color.ti_unselected_tab));
            this.tiBubbleTV.setTextColor(getResources().getColor(C1559R.color.white));
            this.tiBubbleTV.setBackground(getResources().getDrawable(C1559R.C1560drawable.ic_ti_bubble_black));
            this.tiSeekBar.setProgressDrawable(getResources().getDrawable(C1559R.C1560drawable.bg_ti_seek_bar_1v1));
            this.tiSeekBar.setThumb(getResources().getDrawable(C1559R.C1560drawable.ic_ti_seek_bar_thumb_1v1));
            this.tiProgressV.setBackground(getResources().getDrawable(C1559R.C1560drawable.bg_ti_bar_process_1v1));
            this.tiMiddleV.setBackground(getResources().getDrawable(C1559R.C1560drawable.ic_ti_seek_bar_middle_1v1));
            this.tiRenderEnableIV.setImageResource(C1559R.C1560drawable.ic_ti_render_black);
            return;
        }
        this.tiNumberTV.setTextColor(getResources().getColor(C1559R.color.white));
        this.tiBubbleTV.setTextColor(getResources().getColor(C1559R.color.ti_bubble_gray));
        this.tiBubbleTV.setBackground(getResources().getDrawable(C1559R.C1560drawable.ic_ti_bubble_white));
        this.tiSeekBar.setProgressDrawable(getResources().getDrawable(C1559R.C1560drawable.bg_ti_seek_bar));
        this.tiSeekBar.setThumb(getResources().getDrawable(C1559R.C1560drawable.ic_ti_seek_bar_thumb));
        this.tiProgressV.setBackground(getResources().getDrawable(C1559R.C1560drawable.bg_ti_bar_process));
        this.tiMiddleV.setBackground(getResources().getDrawable(C1559R.C1560drawable.ic_ti_seek_bar_middle));
        this.tiRenderEnableIV.setImageResource(C1559R.C1560drawable.ic_ti_render_white);
    }

    public void showQuickBeautyProgressOnly(TiQuickBeautyVal tiQuickBeautyVal2) {
        this.currentAction = RxBusAction.ACTION_QUICK_BEAUTY;
        tiQuickBeautyVal = tiQuickBeautyVal2;
        showNormalSeekBar();
        int quickBeautyVal = TiSharePreferences.getInstance().getQuickBeautyVal(tiQuickBeautyVal.name());
        this.tiSeekBar.setProgress(quickBeautyVal);
        styleNormal(quickBeautyVal);
    }

    public void showFaceShapeProgressOnly(TiFaceShapeVal tiFaceShapeVal2) {
        this.currentAction = RxBusAction.ACTION_FACE_SHAPE;
        tiFaceShapeVal = tiFaceShapeVal2;
        showNormalSeekBar();
        int faceShapeVal = TiSharePreferences.getInstance().getFaceShapeVal(tiFaceShapeVal.name());
        this.tiSeekBar.setProgress(faceShapeVal);
        styleNormal(faceShapeVal);
    }

    private void showFilterProgressOnly(String str) {
        this.currentAction = RxBusAction.ACTION_FILTER;
        if (str.equals("")) {
            hideSeekBar();
            return;
        }
        this.tiSeekBar.setProgress(TiSharePreferences.getInstance().getBeautyFilterVal(str));
        this.tiSeekBar.setEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enabledBtnReset() {
        RxBus.get().post(RxBusAction.ACTION_ENABLED_BTN_RESET, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enabledGreenScreenRestore() {
        RxBus.get().post(RxBusAction.ACTION_ENABLE_GREEN_SCREEN_RESTORE, true);
    }
}
