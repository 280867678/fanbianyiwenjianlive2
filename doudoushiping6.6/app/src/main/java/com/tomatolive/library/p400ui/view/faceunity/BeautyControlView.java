package com.tomatolive.library.p400ui.view.faceunity;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.blankj.utilcode.util.C3639ar;
import com.faceunity.beautycontrolview.AbstractC4705c;
import com.faceunity.beautycontrolview.BeautyBox;
import com.faceunity.beautycontrolview.BeautyBoxGroup;
import com.faceunity.beautycontrolview.CheckGroup;
import com.faceunity.beautycontrolview.FilterEnum;
import com.faceunity.beautycontrolview.p159a.C4702a;
import com.faceunity.beautycontrolview.p159a.C4703b;
import com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar;
import com.tomatolive.library.C14375R;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.tomatolive.library.ui.view.faceunity.BeautyControlView */
/* loaded from: classes5.dex */
public class BeautyControlView extends FrameLayout {
    private static final float FINAL_CHANE = 1000.0f;
    private static final String FaceBeautyFilterLevel = "FaceBeautyFilterLevel_";
    private static final List<Integer> FaceShapeIdList = Arrays.asList(Integer.valueOf(C14375R.C14378id.face_shape_0_nvshen), Integer.valueOf(C14375R.C14378id.face_shape_1_wanghong), Integer.valueOf(C14375R.C14378id.face_shape_2_ziran), Integer.valueOf(C14375R.C14378id.face_shape_3_default), Integer.valueOf(C14375R.C14378id.face_shape_4));
    private static final String TAG = "BeautyControlView";
    private List<C4703b> mBeautyFilters;
    private FrameLayout mBeautyMidLayout;
    private DiscreteSeekBar mBeautySeekBar;
    private FrameLayout mBeautySeekBarLayout;
    private float mBeautyTeethLevel;
    private CheckGroup mBottomCheckGroup;
    private ValueAnimator mBottomLayoutAnimator;
    private float mBrightEyesLevel;
    private float mChinLevel;
    private BeautyBox mChinLevelBox;
    private Context mContext;
    private int mEffectPositionSelect;
    private List<C4702a> mEffects;
    private float mFaceBeautyALLBlurLevel;
    private float mFaceBeautyBlurLevel;
    private float mFaceBeautyCheekThin;
    private float mFaceBeautyCheekThin_old;
    private float mFaceBeautyColorLevel;
    private float mFaceBeautyEnlargeEye;
    private float mFaceBeautyEnlargeEye_old;
    private float mFaceBeautyFaceShape;
    private float mFaceBeautyRedLevel;
    private float mFaceBeautyType;
    private BeautyBoxGroup mFaceShapeBeautyBoxGroup;
    private BeautyBox mFaceShapeBox;
    private RadioGroup mFaceShapeRadioGroup;
    private HorizontalScrollView mFaceShapeSelect;
    private Map<String, Float> mFilterLevelIntegerMap;
    private int mFilterPositionSelect;
    private FilterRecyclerAdapter mFilterRecyclerAdapter;
    private RecyclerView mFilterRecyclerView;
    private int mFilterTypeSelect;
    private List<C4703b> mFilters;
    private float mForeheadLevel;
    private BeautyBox mForeheadLevelBox;
    private float mMouthShape;
    private BeautyBox mMouthShapeBox;
    private OnBottomAnimatorChangeListener mOnBottomAnimatorChangeListener;
    private OnDescriptionShowListener mOnDescriptionShowListener;
    private AbstractC4705c mOnFaceUnityControlListener;
    private BeautyBoxGroup mSkinBeautyBoxGroup;
    private HorizontalScrollView mSkinBeautySelect;
    private float mThinNoseLevel;
    private BeautyBox mThinNoseLevelBox;

    /* renamed from: com.tomatolive.library.ui.view.faceunity.BeautyControlView$OnBottomAnimatorChangeListener */
    /* loaded from: classes5.dex */
    public interface OnBottomAnimatorChangeListener {
        void onBottomAnimatorChangeListener(float f);
    }

    /* renamed from: com.tomatolive.library.ui.view.faceunity.BeautyControlView$OnDescriptionShowListener */
    /* loaded from: classes5.dex */
    public interface OnDescriptionShowListener {
        void onDescriptionShowListener(String str);
    }

    public void setOnFaceUnityControlListener(@AbstractC0208af AbstractC4705c cVar) {
        this.mOnFaceUnityControlListener = cVar;
    }

    public BeautyControlView(Context context) {
        this(context, null);
    }

    public BeautyControlView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public BeautyControlView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mFilterLevelIntegerMap = new HashMap();
        this.mFaceBeautyALLBlurLevel = 1.0f;
        this.mFaceBeautyType = 0.0f;
        this.mFaceBeautyBlurLevel = 0.7f;
        this.mFaceBeautyColorLevel = 0.5f;
        this.mFaceBeautyRedLevel = 0.5f;
        this.mBrightEyesLevel = 1000.7f;
        this.mBeautyTeethLevel = 1000.7f;
        this.mFaceBeautyFaceShape = 4.0f;
        this.mFaceBeautyEnlargeEye = 0.4f;
        this.mFaceBeautyCheekThin = 0.4f;
        this.mFaceBeautyEnlargeEye_old = 0.4f;
        this.mFaceBeautyCheekThin_old = 0.4f;
        this.mChinLevel = 0.3f;
        this.mForeheadLevel = 0.3f;
        this.mThinNoseLevel = 0.5f;
        this.mMouthShape = 0.4f;
        this.mEffectPositionSelect = 0;
        this.mFilterPositionSelect = 0;
        this.mFilterTypeSelect = 1;
        this.mContext = context;
        LayoutInflater.from(context).inflate(C14375R.C14379layout.layout_beauty_control, this);
        initView();
        post(new Runnable() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.1
            @Override // java.lang.Runnable
            public void run() {
                BeautyControlView.this.updateViewSkinBeauty();
                BeautyControlView.this.updateViewFaceShape();
                BeautyControlView.this.mSkinBeautyBoxGroup.m55112a(-1);
                BeautyControlView.this.mFaceShapeBeautyBoxGroup.m55112a(-1);
            }
        });
        this.mBeautyFilters = FilterEnum.getFiltersByFilterType(1);
        this.mFilters = FilterEnum.getFiltersByFilterType(0);
        getLastParam();
    }

    private void getLastParam() {
        this.mFaceBeautyALLBlurLevel = C3639ar.m59096a().m59078b(FaceConstant.FACE_BEAUTY_ALLBLUR_LEVEL, 1.0f);
        this.mFaceBeautyType = C3639ar.m59096a().m59078b(FaceConstant.FACE_BEAUTYTYPE, 0.0f);
        this.mFaceBeautyBlurLevel = C3639ar.m59096a().m59078b(FaceConstant.FACE_BEAUTYBLUR_LEVEL, 0.7f);
        this.mFaceBeautyColorLevel = C3639ar.m59096a().m59078b(FaceConstant.FACE_BEAUTYCOLOR_LEVEL, 0.5f);
        this.mFaceBeautyRedLevel = C3639ar.m59096a().m59078b(FaceConstant.FACE_BEAUTYRED_LEVEL, 0.5f);
        this.mBrightEyesLevel = C3639ar.m59096a().m59078b(FaceConstant.BRIGHTEYES_LEVEL, 0.0f);
        this.mBeautyTeethLevel = C3639ar.m59096a().m59078b(FaceConstant.BEAUTYTEETH_LEVEL, 0.0f);
        this.mFaceBeautyFaceShape = C3639ar.m59096a().m59078b(FaceConstant.FACEBEAUTY_FACESHAPE, 4.0f);
        this.mFaceBeautyEnlargeEye = C3639ar.m59096a().m59078b(FaceConstant.FACEBEAUTY_ENLARGEEYE, 0.4f);
        this.mFaceBeautyCheekThin = C3639ar.m59096a().m59078b(FaceConstant.FACEBEAUTY_CHEEKTHIN, 0.4f);
        this.mChinLevel = C3639ar.m59096a().m59078b(FaceConstant.CHIN_LEVEL, 0.3f);
        this.mForeheadLevel = C3639ar.m59096a().m59078b(FaceConstant.FOREHEAD_LEVEL, 0.3f);
        this.mThinNoseLevel = C3639ar.m59096a().m59078b(FaceConstant.THINNOSE_LEVEL, 0.5f);
        this.mMouthShape = C3639ar.m59096a().m59078b(FaceConstant.Mouth_Shape, 0.4f);
        this.mFilterLevelIntegerMap.clear();
        for (C4703b bVar : this.mBeautyFilters) {
            float b = C3639ar.m59096a().m59078b(bVar.m55083a(), 1.0f);
            Map<String, Float> map = this.mFilterLevelIntegerMap;
            map.put(FaceBeautyFilterLevel + bVar.m55083a(), Float.valueOf(b));
        }
        for (C4703b bVar2 : this.mFilters) {
            float b2 = C3639ar.m59096a().m59078b(bVar2.m55083a(), 1.0f);
            Map<String, Float> map2 = this.mFilterLevelIntegerMap;
            map2.put(FaceBeautyFilterLevel + bVar2.m55083a(), Float.valueOf(b2));
        }
    }

    private void initView() {
        initViewBottomRadio();
        this.mBeautyMidLayout = (FrameLayout) findViewById(C14375R.C14378id.beauty_mid_layout);
        initViewSkinBeauty();
        initViewFaceShape();
        initViewRecyclerView();
        initViewTop();
    }

    private void initViewBottomRadio() {
        this.mBottomCheckGroup = (CheckGroup) findViewById(C14375R.C14378id.beauty_radio_group);
        this.mBottomCheckGroup.setOnCheckedChangeListener(new CheckGroup.AbstractC4694b() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.2
            @Override // com.faceunity.beautycontrolview.CheckGroup.AbstractC4694b
            public void onCheckedChanged(CheckGroup checkGroup, int i) {
                BeautyControlView.this.clickViewBottomRadio(i);
                BeautyControlView.this.changeBottomLayoutAnimator(true);
            }
        });
    }

    private void initViewSkinBeauty() {
        this.mSkinBeautySelect = (HorizontalScrollView) findViewById(C14375R.C14378id.skin_beauty_select_block);
        this.mSkinBeautyBoxGroup = (BeautyBoxGroup) findViewById(C14375R.C14378id.beauty_box_skin_beauty);
        this.mSkinBeautyBoxGroup.setOnCheckedChangeListener(new BeautyBoxGroup.AbstractC4690b() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.3
            @Override // com.faceunity.beautycontrolview.BeautyBoxGroup.AbstractC4690b
            public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, int i, boolean z) {
                BeautyControlView.this.mFaceShapeRadioGroup.setVisibility(8);
                BeautyControlView.this.mBeautySeekBarLayout.setVisibility(8);
                float f = 1.0f;
                if (i == C14375R.C14378id.beauty_all_blur_box) {
                    BeautyControlView beautyControlView = BeautyControlView.this;
                    if (!z) {
                        f = 0.0f;
                    }
                    beautyControlView.mFaceBeautyALLBlurLevel = f;
                    BeautyControlView beautyControlView2 = BeautyControlView.this;
                    beautyControlView2.setDescriptionShowStr(beautyControlView2.mFaceBeautyALLBlurLevel == 0.0f ? "精准美肤 关闭" : "精准美肤 开启");
                    BeautyControlView beautyControlView3 = BeautyControlView.this;
                    beautyControlView3.onChangeFaceBeautyLevel(i, beautyControlView3.mFaceBeautyALLBlurLevel);
                } else if (i == C14375R.C14378id.beauty_type_box) {
                    BeautyControlView beautyControlView4 = BeautyControlView.this;
                    if (!z) {
                        f = 0.0f;
                    }
                    beautyControlView4.mFaceBeautyType = f;
                    BeautyControlView beautyControlView5 = BeautyControlView.this;
                    beautyControlView5.setDescriptionShowStr(beautyControlView5.mFaceBeautyType == 0.0f ? "当前为 清晰磨皮 模式" : "当前为 朦胧磨皮 模式");
                    BeautyControlView beautyControlView6 = BeautyControlView.this;
                    beautyControlView6.onChangeFaceBeautyLevel(i, beautyControlView6.mFaceBeautyType);
                } else if (i == C14375R.C14378id.beauty_blur_box) {
                    if (z && BeautyControlView.this.mFaceBeautyBlurLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyBlurLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("磨皮 开启");
                    } else if (!z && BeautyControlView.this.mFaceBeautyBlurLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyBlurLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("磨皮 关闭");
                    }
                    BeautyControlView beautyControlView7 = BeautyControlView.this;
                    beautyControlView7.seekToSeekBar(beautyControlView7.mFaceBeautyBlurLevel);
                    BeautyControlView beautyControlView8 = BeautyControlView.this;
                    beautyControlView8.onChangeFaceBeautyLevel(i, beautyControlView8.mFaceBeautyBlurLevel);
                } else if (i == C14375R.C14378id.beauty_color_box) {
                    if (z && BeautyControlView.this.mFaceBeautyColorLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyColorLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("美白 开启");
                    } else if (!z && BeautyControlView.this.mFaceBeautyColorLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyColorLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("美白 关闭");
                    }
                    BeautyControlView beautyControlView9 = BeautyControlView.this;
                    beautyControlView9.seekToSeekBar(beautyControlView9.mFaceBeautyColorLevel);
                    BeautyControlView beautyControlView10 = BeautyControlView.this;
                    beautyControlView10.onChangeFaceBeautyLevel(i, beautyControlView10.mFaceBeautyColorLevel);
                } else if (i == C14375R.C14378id.beauty_red_box) {
                    if (z && BeautyControlView.this.mFaceBeautyRedLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyRedLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("红润 开启");
                    } else if (!z && BeautyControlView.this.mFaceBeautyRedLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mFaceBeautyRedLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("红润 关闭");
                    }
                    BeautyControlView beautyControlView11 = BeautyControlView.this;
                    beautyControlView11.seekToSeekBar(beautyControlView11.mFaceBeautyRedLevel);
                    BeautyControlView beautyControlView12 = BeautyControlView.this;
                    beautyControlView12.onChangeFaceBeautyLevel(i, beautyControlView12.mFaceBeautyRedLevel);
                } else if (i == C14375R.C14378id.beauty_bright_eyes_box) {
                    if (z && BeautyControlView.this.mBrightEyesLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mBrightEyesLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("亮眼 开启");
                    } else if (!z && BeautyControlView.this.mBrightEyesLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mBrightEyesLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("亮眼 关闭");
                    }
                    BeautyControlView beautyControlView13 = BeautyControlView.this;
                    beautyControlView13.seekToSeekBar(beautyControlView13.mBrightEyesLevel);
                    BeautyControlView beautyControlView14 = BeautyControlView.this;
                    beautyControlView14.onChangeFaceBeautyLevel(i, beautyControlView14.mBrightEyesLevel);
                } else if (i == C14375R.C14378id.beauty_teeth_box) {
                    if (z && BeautyControlView.this.mBeautyTeethLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mBeautyTeethLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("美牙 开启");
                    } else if (!z && BeautyControlView.this.mBeautyTeethLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mBeautyTeethLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("美牙 关闭");
                    }
                    BeautyControlView beautyControlView15 = BeautyControlView.this;
                    beautyControlView15.seekToSeekBar(beautyControlView15.mBeautyTeethLevel);
                    BeautyControlView beautyControlView16 = BeautyControlView.this;
                    beautyControlView16.onChangeFaceBeautyLevel(i, beautyControlView16.mBeautyTeethLevel);
                }
                BeautyControlView.this.changeBottomLayoutAnimator(false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewSkinBeauty() {
        boolean z = true;
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_all_blur_box)).setChecked(this.mFaceBeautyALLBlurLevel == 1.0f);
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_type_box)).setChecked(this.mFaceBeautyType == 1.0f);
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_blur_box)).setChecked(this.mFaceBeautyBlurLevel < FINAL_CHANE);
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_color_box)).setChecked(this.mFaceBeautyColorLevel < FINAL_CHANE);
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_red_box)).setChecked(this.mFaceBeautyRedLevel < FINAL_CHANE);
        ((BeautyBox) findViewById(C14375R.C14378id.beauty_bright_eyes_box)).setChecked(this.mBrightEyesLevel < FINAL_CHANE);
        BeautyBox beautyBox = (BeautyBox) findViewById(C14375R.C14378id.beauty_teeth_box);
        if (this.mBeautyTeethLevel >= FINAL_CHANE) {
            z = false;
        }
        beautyBox.setChecked(z);
    }

    private void initViewFaceShape() {
        this.mFaceShapeSelect = (HorizontalScrollView) findViewById(C14375R.C14378id.face_shape_select_block);
        this.mFaceShapeBeautyBoxGroup = (BeautyBoxGroup) findViewById(C14375R.C14378id.beauty_box_face_shape);
        this.mFaceShapeBeautyBoxGroup.setOnCheckedChangeListener(new BeautyBoxGroup.AbstractC4690b() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.4
            @Override // com.faceunity.beautycontrolview.BeautyBoxGroup.AbstractC4690b
            public void onCheckedChanged(BeautyBoxGroup beautyBoxGroup, int i, boolean z) {
                BeautyControlView.this.mFaceShapeRadioGroup.setVisibility(8);
                BeautyControlView.this.mBeautySeekBarLayout.setVisibility(8);
                if (i == C14375R.C14378id.face_shape_box) {
                    BeautyControlView.this.mFaceShapeRadioGroup.setVisibility(0);
                } else if (i == C14375R.C14378id.enlarge_eye_level_box) {
                    if (BeautyControlView.this.mFaceBeautyFaceShape == 4.0f) {
                        if (z && BeautyControlView.this.mFaceBeautyEnlargeEye >= BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyEnlargeEye -= BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("大眼 开启");
                        } else if (!z && BeautyControlView.this.mFaceBeautyEnlargeEye < BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyEnlargeEye += BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("大眼 关闭");
                        }
                        BeautyControlView beautyControlView = BeautyControlView.this;
                        beautyControlView.seekToSeekBar(beautyControlView.mFaceBeautyEnlargeEye);
                        BeautyControlView beautyControlView2 = BeautyControlView.this;
                        beautyControlView2.onChangeFaceBeautyLevel(i, beautyControlView2.mFaceBeautyEnlargeEye);
                    } else {
                        if (z && BeautyControlView.this.mFaceBeautyEnlargeEye_old >= BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyEnlargeEye_old -= BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("大眼 开启");
                        } else if (!z && BeautyControlView.this.mFaceBeautyEnlargeEye_old < BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyEnlargeEye_old += BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("大眼 关闭");
                        }
                        BeautyControlView beautyControlView3 = BeautyControlView.this;
                        beautyControlView3.seekToSeekBar(beautyControlView3.mFaceBeautyEnlargeEye_old);
                        BeautyControlView beautyControlView4 = BeautyControlView.this;
                        beautyControlView4.onChangeFaceBeautyLevel(i, beautyControlView4.mFaceBeautyEnlargeEye_old);
                    }
                } else if (i == C14375R.C14378id.cheek_thin_level_box) {
                    if (BeautyControlView.this.mFaceBeautyFaceShape == 4.0f) {
                        if (z && BeautyControlView.this.mFaceBeautyCheekThin >= BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyCheekThin -= BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("瘦脸 开启");
                        } else if (!z && BeautyControlView.this.mFaceBeautyCheekThin < BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyCheekThin += BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("瘦脸 关闭");
                        }
                        BeautyControlView beautyControlView5 = BeautyControlView.this;
                        beautyControlView5.seekToSeekBar(beautyControlView5.mFaceBeautyCheekThin);
                        BeautyControlView beautyControlView6 = BeautyControlView.this;
                        beautyControlView6.onChangeFaceBeautyLevel(i, beautyControlView6.mFaceBeautyCheekThin);
                    } else {
                        if (z && BeautyControlView.this.mFaceBeautyCheekThin_old >= BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyCheekThin_old -= BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("瘦脸 开启");
                        } else if (!z && BeautyControlView.this.mFaceBeautyCheekThin_old < BeautyControlView.FINAL_CHANE) {
                            BeautyControlView.this.mFaceBeautyCheekThin_old += BeautyControlView.FINAL_CHANE;
                            BeautyControlView.this.setDescriptionShowStr("瘦脸 关闭");
                        }
                        BeautyControlView beautyControlView7 = BeautyControlView.this;
                        beautyControlView7.seekToSeekBar(beautyControlView7.mFaceBeautyCheekThin_old);
                        BeautyControlView beautyControlView8 = BeautyControlView.this;
                        beautyControlView8.onChangeFaceBeautyLevel(i, beautyControlView8.mFaceBeautyCheekThin_old);
                    }
                } else if (i == C14375R.C14378id.chin_level_box) {
                    if (z && BeautyControlView.this.mChinLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mChinLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("下巴 开启");
                    } else if (!z && BeautyControlView.this.mChinLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mChinLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("下巴 关闭");
                    }
                    BeautyControlView beautyControlView9 = BeautyControlView.this;
                    beautyControlView9.seekToSeekBar(beautyControlView9.mChinLevel, -50, 50);
                    BeautyControlView beautyControlView10 = BeautyControlView.this;
                    beautyControlView10.onChangeFaceBeautyLevel(i, beautyControlView10.mChinLevel);
                } else if (i == C14375R.C14378id.forehead_level_box) {
                    if (z && BeautyControlView.this.mForeheadLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mForeheadLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("额头 开启");
                    } else if (!z && BeautyControlView.this.mForeheadLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mForeheadLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("额头 关闭");
                    }
                    BeautyControlView beautyControlView11 = BeautyControlView.this;
                    beautyControlView11.seekToSeekBar(beautyControlView11.mForeheadLevel, -50, 50);
                    BeautyControlView beautyControlView12 = BeautyControlView.this;
                    beautyControlView12.onChangeFaceBeautyLevel(i, beautyControlView12.mForeheadLevel);
                } else if (i == C14375R.C14378id.thin_nose_level_box) {
                    if (z && BeautyControlView.this.mThinNoseLevel >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mThinNoseLevel -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("瘦鼻 开启");
                    } else if (!z && BeautyControlView.this.mThinNoseLevel < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mThinNoseLevel += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("瘦鼻 关闭");
                    }
                    BeautyControlView beautyControlView13 = BeautyControlView.this;
                    beautyControlView13.seekToSeekBar(beautyControlView13.mThinNoseLevel);
                    BeautyControlView beautyControlView14 = BeautyControlView.this;
                    beautyControlView14.onChangeFaceBeautyLevel(i, beautyControlView14.mThinNoseLevel);
                } else if (i == C14375R.C14378id.mouth_shape_box) {
                    if (z && BeautyControlView.this.mMouthShape >= BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mMouthShape -= BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("嘴形 开启");
                    } else if (!z && BeautyControlView.this.mMouthShape < BeautyControlView.FINAL_CHANE) {
                        BeautyControlView.this.mMouthShape += BeautyControlView.FINAL_CHANE;
                        BeautyControlView.this.setDescriptionShowStr("嘴形 关闭");
                    }
                    BeautyControlView beautyControlView15 = BeautyControlView.this;
                    beautyControlView15.seekToSeekBar(beautyControlView15.mMouthShape, -50, 50);
                    BeautyControlView beautyControlView16 = BeautyControlView.this;
                    beautyControlView16.onChangeFaceBeautyLevel(i, beautyControlView16.mMouthShape);
                }
                BeautyControlView.this.changeBottomLayoutAnimator(false);
            }
        });
        this.mFaceShapeBox = (BeautyBox) findViewById(C14375R.C14378id.face_shape_box);
        this.mChinLevelBox = (BeautyBox) findViewById(C14375R.C14378id.chin_level_box);
        this.mForeheadLevelBox = (BeautyBox) findViewById(C14375R.C14378id.forehead_level_box);
        this.mThinNoseLevelBox = (BeautyBox) findViewById(C14375R.C14378id.thin_nose_level_box);
        this.mMouthShapeBox = (BeautyBox) findViewById(C14375R.C14378id.mouth_shape_box);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateViewFaceShape() {
        boolean z = true;
        if (this.mFaceBeautyFaceShape == 4.0f) {
            ((BeautyBox) findViewById(C14375R.C14378id.enlarge_eye_level_box)).setChecked(this.mFaceBeautyEnlargeEye < FINAL_CHANE);
            ((BeautyBox) findViewById(C14375R.C14378id.cheek_thin_level_box)).setChecked(this.mFaceBeautyCheekThin < FINAL_CHANE);
        } else {
            ((BeautyBox) findViewById(C14375R.C14378id.enlarge_eye_level_box)).setChecked(this.mFaceBeautyEnlargeEye_old < FINAL_CHANE);
            ((BeautyBox) findViewById(C14375R.C14378id.cheek_thin_level_box)).setChecked(this.mFaceBeautyCheekThin_old < FINAL_CHANE);
        }
        ((BeautyBox) findViewById(C14375R.C14378id.chin_level_box)).setChecked(this.mChinLevel < FINAL_CHANE);
        ((BeautyBox) findViewById(C14375R.C14378id.forehead_level_box)).setChecked(this.mForeheadLevel < FINAL_CHANE);
        ((BeautyBox) findViewById(C14375R.C14378id.thin_nose_level_box)).setChecked(this.mThinNoseLevel < FINAL_CHANE);
        BeautyBox beautyBox = (BeautyBox) findViewById(C14375R.C14378id.mouth_shape_box);
        if (this.mMouthShape >= FINAL_CHANE) {
            z = false;
        }
        beautyBox.setChecked(z);
        float f = this.mFaceBeautyFaceShape;
        if (f != 4.0f) {
            this.mFaceShapeRadioGroup.check(FaceShapeIdList.get((int) f).intValue());
            this.mChinLevelBox.setVisibility(8);
            this.mForeheadLevelBox.setVisibility(8);
            this.mThinNoseLevelBox.setVisibility(8);
            this.mMouthShapeBox.setVisibility(8);
            return;
        }
        this.mFaceShapeRadioGroup.check(C14375R.C14378id.face_shape_4);
        this.mChinLevelBox.setVisibility(0);
        this.mForeheadLevelBox.setVisibility(0);
        this.mThinNoseLevelBox.setVisibility(0);
        this.mMouthShapeBox.setVisibility(0);
    }

    private void initViewRecyclerView() {
        this.mFilterRecyclerView = (RecyclerView) findViewById(C14375R.C14378id.filter_recycle_view);
        this.mFilterRecyclerView.setLayoutManager(new LinearLayoutManager(this.mContext, 0, false));
        RecyclerView recyclerView = this.mFilterRecyclerView;
        FilterRecyclerAdapter filterRecyclerAdapter = new FilterRecyclerAdapter();
        this.mFilterRecyclerAdapter = filterRecyclerAdapter;
        recyclerView.setAdapter(filterRecyclerAdapter);
    }

    private void initViewTop() {
        this.mFaceShapeRadioGroup = (RadioGroup) findViewById(C14375R.C14378id.face_shape_radio_group);
        this.mFaceShapeRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.5
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public void onCheckedChanged(RadioGroup radioGroup, int i) {
                float f;
                float f2;
                boolean z = false;
                if (i == C14375R.C14378id.face_shape_4) {
                    BeautyControlView.this.mChinLevelBox.setVisibility(0);
                    BeautyControlView.this.mForeheadLevelBox.setVisibility(0);
                    BeautyControlView.this.mThinNoseLevelBox.setVisibility(0);
                    BeautyControlView.this.mMouthShapeBox.setVisibility(0);
                } else {
                    BeautyControlView.this.mChinLevelBox.setVisibility(8);
                    BeautyControlView.this.mForeheadLevelBox.setVisibility(8);
                    BeautyControlView.this.mThinNoseLevelBox.setVisibility(8);
                    BeautyControlView.this.mMouthShapeBox.setVisibility(8);
                }
                BeautyControlView.this.mFaceBeautyFaceShape = BeautyControlView.FaceShapeIdList.indexOf(Integer.valueOf(i));
                if (BeautyControlView.this.mOnFaceUnityControlListener != null) {
                    BeautyControlView.this.mOnFaceUnityControlListener.onFaceShapeSelected(BeautyControlView.this.mFaceBeautyFaceShape);
                }
                if (BeautyControlView.this.mFaceBeautyFaceShape == 4.0f) {
                    f = BeautyControlView.this.mFaceBeautyEnlargeEye;
                    f2 = BeautyControlView.this.mFaceBeautyCheekThin;
                } else {
                    f = BeautyControlView.this.mFaceBeautyEnlargeEye_old;
                    f2 = BeautyControlView.this.mFaceBeautyCheekThin_old;
                }
                BeautyControlView.this.onChangeFaceBeautyLevel(C14375R.C14378id.enlarge_eye_level_box, f);
                BeautyControlView.this.onChangeFaceBeautyLevel(C14375R.C14378id.cheek_thin_level_box, f2);
                ((BeautyBox) BeautyControlView.this.findViewById(C14375R.C14378id.enlarge_eye_level_box)).setChecked(f < BeautyControlView.FINAL_CHANE);
                ((BeautyBox) BeautyControlView.this.findViewById(C14375R.C14378id.cheek_thin_level_box)).setChecked(f2 < BeautyControlView.FINAL_CHANE);
                BeautyBox beautyBox = BeautyControlView.this.mFaceShapeBox;
                if (i != C14375R.C14378id.face_shape_3_default) {
                    z = true;
                }
                beautyBox.setChecked(z);
            }
        });
        this.mBeautySeekBarLayout = (FrameLayout) findViewById(C14375R.C14378id.beauty_seek_bar_layout);
        this.mBeautySeekBar = (DiscreteSeekBar) findViewById(C14375R.C14378id.beauty_seek_bar);
        this.mBeautySeekBar.setOnProgressChangeListener(new DiscreteSeekBar.AbstractC4712c() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.6
            @Override // com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.AbstractC4712c
            public void onStartTrackingTouch(DiscreteSeekBar discreteSeekBar) {
            }

            @Override // com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.AbstractC4712c
            public void onStopTrackingTouch(DiscreteSeekBar discreteSeekBar) {
            }

            @Override // com.faceunity.beautycontrolview.seekbar.DiscreteSeekBar.AbstractC4712c
            public void onProgressChanged(DiscreteSeekBar discreteSeekBar, int i, boolean z) {
                if (z) {
                    float min = ((i - discreteSeekBar.getMin()) * 1.0f) / 100.0f;
                    if (BeautyControlView.this.mBottomCheckGroup.getCheckedCheckBoxId() == C14375R.C14378id.beauty_radio_skin_beauty) {
                        BeautyControlView beautyControlView = BeautyControlView.this;
                        beautyControlView.onChangeFaceBeautyLevel(beautyControlView.mSkinBeautyBoxGroup.getCheckedBeautyBoxId(), min);
                    } else if (BeautyControlView.this.mBottomCheckGroup.getCheckedCheckBoxId() == C14375R.C14378id.beauty_radio_face_shape) {
                        BeautyControlView beautyControlView2 = BeautyControlView.this;
                        beautyControlView2.onChangeFaceBeautyLevel(beautyControlView2.mFaceShapeBeautyBoxGroup.getCheckedBeautyBoxId(), min);
                    } else if (BeautyControlView.this.mBottomCheckGroup.getCheckedCheckBoxId() == C14375R.C14378id.beauty_radio_beauty_filter || BeautyControlView.this.mBottomCheckGroup.getCheckedCheckBoxId() == C14375R.C14378id.beauty_radio_filter) {
                        BeautyControlView.this.mFilterRecyclerAdapter.setFilterLevels(min);
                        if (BeautyControlView.this.mOnFaceUnityControlListener != null) {
                            BeautyControlView.this.mOnFaceUnityControlListener.onFilterLevelSelected(min);
                        }
                    }
                }
            }
        });
    }

    private void updateTopView(int i) {
        this.mFaceShapeRadioGroup.setVisibility(8);
        this.mBeautySeekBarLayout.setVisibility(8);
        if (i == C14375R.C14378id.beauty_blur_box) {
            seekToSeekBar(this.mFaceBeautyBlurLevel);
        } else if (i == C14375R.C14378id.beauty_color_box) {
            seekToSeekBar(this.mFaceBeautyColorLevel);
        } else if (i == C14375R.C14378id.beauty_red_box) {
            seekToSeekBar(this.mFaceBeautyRedLevel);
        } else if (i == C14375R.C14378id.beauty_bright_eyes_box) {
            seekToSeekBar(this.mBrightEyesLevel);
        } else if (i == C14375R.C14378id.beauty_teeth_box) {
            seekToSeekBar(this.mBeautyTeethLevel);
        } else if (i == C14375R.C14378id.face_shape_box) {
            this.mFaceShapeRadioGroup.setVisibility(0);
        } else if (i == C14375R.C14378id.enlarge_eye_level_box) {
            if (this.mFaceBeautyFaceShape == 4.0f) {
                seekToSeekBar(this.mFaceBeautyEnlargeEye);
            } else {
                seekToSeekBar(this.mFaceBeautyEnlargeEye_old);
            }
        } else if (i == C14375R.C14378id.cheek_thin_level_box) {
            if (this.mFaceBeautyFaceShape == 4.0f) {
                seekToSeekBar(this.mFaceBeautyCheekThin);
            } else {
                seekToSeekBar(this.mFaceBeautyCheekThin_old);
            }
        } else if (i == C14375R.C14378id.chin_level_box) {
            seekToSeekBar(this.mChinLevel, -50, 50);
        } else if (i == C14375R.C14378id.forehead_level_box) {
            seekToSeekBar(this.mForeheadLevel, -50, 50);
        } else if (i == C14375R.C14378id.thin_nose_level_box) {
            seekToSeekBar(this.mThinNoseLevel);
        } else if (i == C14375R.C14378id.mouth_shape_box) {
            seekToSeekBar(this.mMouthShape, -50, 50);
        }
        changeBottomLayoutAnimator(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onChangeFaceBeautyLevel(int i, float f) {
        boolean z = f >= FINAL_CHANE;
        if (i == C14375R.C14378id.beauty_all_blur_box) {
            AbstractC4705c cVar = this.mOnFaceUnityControlListener;
            if (cVar != null) {
                cVar.onALLBlurLevelSelected(f);
            }
        } else if (i == C14375R.C14378id.beauty_type_box) {
            AbstractC4705c cVar2 = this.mOnFaceUnityControlListener;
            if (cVar2 != null) {
                cVar2.onBeautySkinTypeSelected(f);
            }
        } else {
            float f2 = 0.0f;
            if (i == C14375R.C14378id.beauty_blur_box) {
                this.mFaceBeautyBlurLevel = f;
                AbstractC4705c cVar3 = this.mOnFaceUnityControlListener;
                if (cVar3 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyBlurLevel;
                    }
                    cVar3.onBlurLevelSelected(f2);
                }
            } else if (i == C14375R.C14378id.beauty_color_box) {
                this.mFaceBeautyColorLevel = f;
                AbstractC4705c cVar4 = this.mOnFaceUnityControlListener;
                if (cVar4 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyColorLevel;
                    }
                    cVar4.onColorLevelSelected(f2);
                }
            } else if (i == C14375R.C14378id.beauty_red_box) {
                this.mFaceBeautyRedLevel = f;
                AbstractC4705c cVar5 = this.mOnFaceUnityControlListener;
                if (cVar5 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyRedLevel;
                    }
                    cVar5.onRedLevelSelected(f2);
                }
            } else if (i == C14375R.C14378id.beauty_bright_eyes_box) {
                this.mBrightEyesLevel = f;
                AbstractC4705c cVar6 = this.mOnFaceUnityControlListener;
                if (cVar6 != null) {
                    if (!z) {
                        f2 = this.mBrightEyesLevel;
                    }
                    cVar6.onBrightEyesSelected(f2);
                }
            } else if (i == C14375R.C14378id.beauty_teeth_box) {
                this.mBeautyTeethLevel = f;
                AbstractC4705c cVar7 = this.mOnFaceUnityControlListener;
                if (cVar7 != null) {
                    if (!z) {
                        f2 = this.mBeautyTeethLevel;
                    }
                    cVar7.onBeautyTeethSelected(f2);
                }
            } else if (i == C14375R.C14378id.enlarge_eye_level_box) {
                if (this.mFaceBeautyFaceShape == 4.0f) {
                    this.mFaceBeautyEnlargeEye = f;
                    AbstractC4705c cVar8 = this.mOnFaceUnityControlListener;
                    if (cVar8 != null) {
                        if (!z) {
                            f2 = this.mFaceBeautyEnlargeEye;
                        }
                        cVar8.onEnlargeEyeSelected(f2);
                        return;
                    }
                    return;
                }
                this.mFaceBeautyEnlargeEye_old = f;
                AbstractC4705c cVar9 = this.mOnFaceUnityControlListener;
                if (cVar9 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyEnlargeEye_old;
                    }
                    cVar9.onEnlargeEyeSelected(f2);
                }
            } else if (i != C14375R.C14378id.cheek_thin_level_box) {
                float f3 = 0.5f;
                if (i == C14375R.C14378id.chin_level_box) {
                    this.mChinLevel = f;
                    AbstractC4705c cVar10 = this.mOnFaceUnityControlListener;
                    if (cVar10 != null) {
                        if (!z) {
                            f3 = this.mChinLevel;
                        }
                        cVar10.onChinLevelSelected(f3);
                    }
                } else if (i == C14375R.C14378id.forehead_level_box) {
                    this.mForeheadLevel = f;
                    AbstractC4705c cVar11 = this.mOnFaceUnityControlListener;
                    if (cVar11 != null) {
                        if (!z) {
                            f3 = this.mForeheadLevel;
                        }
                        cVar11.onForeheadLevelSelected(f3);
                    }
                } else if (i == C14375R.C14378id.thin_nose_level_box) {
                    this.mThinNoseLevel = f;
                    AbstractC4705c cVar12 = this.mOnFaceUnityControlListener;
                    if (cVar12 != null) {
                        if (!z) {
                            f2 = this.mThinNoseLevel;
                        }
                        cVar12.onThinNoseLevelSelected(f2);
                    }
                } else if (i == C14375R.C14378id.mouth_shape_box) {
                    this.mMouthShape = f;
                    AbstractC4705c cVar13 = this.mOnFaceUnityControlListener;
                    if (cVar13 != null) {
                        if (!z) {
                            f3 = this.mMouthShape;
                        }
                        cVar13.onMouthShapeSelected(f3);
                    }
                }
            } else if (this.mFaceBeautyFaceShape == 4.0f) {
                this.mFaceBeautyCheekThin = f;
                AbstractC4705c cVar14 = this.mOnFaceUnityControlListener;
                if (cVar14 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyCheekThin;
                    }
                    cVar14.onCheekThinSelected(f2);
                }
            } else {
                this.mFaceBeautyCheekThin_old = f;
                AbstractC4705c cVar15 = this.mOnFaceUnityControlListener;
                if (cVar15 != null) {
                    if (!z) {
                        f2 = this.mFaceBeautyCheekThin_old;
                    }
                    cVar15.onCheekThinSelected(f2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clickViewBottomRadio(int i) {
        this.mBeautyMidLayout.setVisibility(8);
        this.mSkinBeautySelect.setVisibility(8);
        this.mFaceShapeSelect.setVisibility(8);
        this.mFilterRecyclerView.setVisibility(8);
        this.mFaceShapeRadioGroup.setVisibility(8);
        this.mBeautySeekBarLayout.setVisibility(8);
        if (i == C14375R.C14378id.beauty_radio_skin_beauty) {
            this.mBeautyMidLayout.setVisibility(0);
            this.mSkinBeautySelect.setVisibility(0);
            updateTopView(this.mSkinBeautyBoxGroup.getCheckedBeautyBoxId());
        } else if (i == C14375R.C14378id.beauty_radio_face_shape) {
            this.mBeautyMidLayout.setVisibility(0);
            this.mFaceShapeSelect.setVisibility(0);
            updateTopView(this.mFaceShapeBeautyBoxGroup.getCheckedBeautyBoxId());
        } else if (i == C14375R.C14378id.beauty_radio_beauty_filter) {
            this.mFilterRecyclerAdapter.setFilterType(1);
            this.mBeautyMidLayout.setVisibility(0);
            this.mFilterRecyclerView.setVisibility(0);
            if (this.mFilterTypeSelect == 1) {
                this.mFilterRecyclerAdapter.setFilterProgress();
            }
        } else if (i == C14375R.C14378id.beauty_radio_filter) {
            this.mFilterRecyclerAdapter.setFilterType(0);
            this.mBeautyMidLayout.setVisibility(0);
            this.mFilterRecyclerView.setVisibility(0);
            if (this.mFilterTypeSelect == 0) {
                this.mFilterRecyclerAdapter.setFilterProgress();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToSeekBar(float f) {
        seekToSeekBar(f, 0, 100);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void seekToSeekBar(float f, int i, int i2) {
        if (f < FINAL_CHANE) {
            this.mBeautySeekBarLayout.setVisibility(0);
            this.mBeautySeekBar.setMin(i);
            this.mBeautySeekBar.setMax(i2);
            this.mBeautySeekBar.setProgress((int) ((f * (i2 - i)) + i));
        }
    }

    public float getFaceBeautyFilterLevel(String str) {
        Map<String, Float> map = this.mFilterLevelIntegerMap;
        Float f = map.get(FaceBeautyFilterLevel + str);
        float floatValue = f == null ? 1.0f : f.floatValue();
        setFaceBeautyFilterLevel(str, floatValue);
        return floatValue;
    }

    public void setFaceBeautyFilterLevel(String str, float f) {
        C3639ar.m59096a().m59093a(str, f);
        Map<String, Float> map = this.mFilterLevelIntegerMap;
        map.put(FaceBeautyFilterLevel + str, Float.valueOf(f));
        AbstractC4705c cVar = this.mOnFaceUnityControlListener;
        if (cVar != null) {
            cVar.onFilterLevelSelected(f);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.tomatolive.library.ui.view.faceunity.BeautyControlView$FilterRecyclerAdapter */
    /* loaded from: classes5.dex */
    public class FilterRecyclerAdapter extends RecyclerView.Adapter<HomeRecyclerHolder> {
        int filterType;

        FilterRecyclerAdapter() {
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        @AbstractC0208af
        public HomeRecyclerHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new HomeRecyclerHolder(LayoutInflater.from(BeautyControlView.this.mContext).inflate(C14375R.C14379layout.layout_beauty_control_recycler, viewGroup, false));
        }

        public void onBindViewHolder(@AbstractC0208af HomeRecyclerHolder homeRecyclerHolder, @SuppressLint({"RecyclerView"}) final int i) {
            final List<C4703b> items = getItems(this.filterType);
            homeRecyclerHolder.filterImg.setBackgroundResource(items.get(i).m55082b());
            homeRecyclerHolder.filterName.setText(items.get(i).m55081c());
            if (BeautyControlView.this.mFilterPositionSelect == i && this.filterType == BeautyControlView.this.mFilterTypeSelect) {
                homeRecyclerHolder.filterImg.setImageResource(C14375R.C14377drawable.control_filter_select);
            } else {
                homeRecyclerHolder.filterImg.setImageResource(0);
            }
            homeRecyclerHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.FilterRecyclerAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    BeautyControlView.this.mFilterPositionSelect = i;
                    BeautyControlView.this.mFilterTypeSelect = FilterRecyclerAdapter.this.filterType;
                    FilterRecyclerAdapter.this.setFilterProgress();
                    FilterRecyclerAdapter.this.notifyDataSetChanged();
                    BeautyControlView.this.mBeautySeekBarLayout.setVisibility(0);
                    BeautyControlView.this.changeBottomLayoutAnimator(false);
                    if (BeautyControlView.this.mOnFaceUnityControlListener != null) {
                        BeautyControlView.this.mOnFaceUnityControlListener.onFilterSelected((C4703b) items.get(BeautyControlView.this.mFilterPositionSelect));
                    }
                }
            });
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return getItems(this.filterType).size();
        }

        public void setFilterType(int i) {
            this.filterType = i;
            notifyDataSetChanged();
        }

        public void setFilterLevels(float f) {
            BeautyControlView beautyControlView = BeautyControlView.this;
            beautyControlView.setFaceBeautyFilterLevel(getItems(beautyControlView.mFilterTypeSelect).get(BeautyControlView.this.mFilterPositionSelect).m55083a(), f);
        }

        public void setFilterProgress() {
            BeautyControlView beautyControlView = BeautyControlView.this;
            beautyControlView.seekToSeekBar(beautyControlView.getFaceBeautyFilterLevel(getItems(beautyControlView.mFilterTypeSelect).get(BeautyControlView.this.mFilterPositionSelect).m55083a()));
        }

        public List<C4703b> getItems(int i) {
            if (i != 0 && i == 1) {
                return BeautyControlView.this.mBeautyFilters;
            }
            return BeautyControlView.this.mFilters;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.tomatolive.library.ui.view.faceunity.BeautyControlView$FilterRecyclerAdapter$HomeRecyclerHolder */
        /* loaded from: classes5.dex */
        public class HomeRecyclerHolder extends RecyclerView.ViewHolder {
            ImageView filterImg;
            TextView filterName;

            public HomeRecyclerHolder(View view) {
                super(view);
                this.filterImg = (ImageView) view.findViewById(C14375R.C14378id.control_recycler_img);
                this.filterName = (TextView) view.findViewById(C14375R.C14378id.control_recycler_text);
            }
        }
    }

    public void setOnBottomAnimatorChangeListener(OnBottomAnimatorChangeListener onBottomAnimatorChangeListener) {
        this.mOnBottomAnimatorChangeListener = onBottomAnimatorChangeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeBottomLayoutAnimator(final boolean z) {
        ValueAnimator valueAnimator = this.mBottomLayoutAnimator;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.mBottomLayoutAnimator.end();
        }
        final int height = getHeight();
        measure(0, View.MeasureSpec.makeMeasureSpec(0, 0));
        final int measuredHeight = getMeasuredHeight();
        if (height != measuredHeight) {
            this.mBottomLayoutAnimator = ValueAnimator.ofInt(height, measuredHeight).setDuration(50L);
            this.mBottomLayoutAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tomatolive.library.ui.view.faceunity.BeautyControlView.7
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    int intValue = ((Integer) valueAnimator2.getAnimatedValue()).intValue();
                    ViewGroup.LayoutParams layoutParams = BeautyControlView.this.getLayoutParams();
                    layoutParams.height = intValue;
                    BeautyControlView.this.setLayoutParams(layoutParams);
                    if (z && BeautyControlView.this.mOnBottomAnimatorChangeListener != null) {
                        int i = height;
                        float f = ((intValue - i) * 1.0f) / (measuredHeight - i);
                        OnBottomAnimatorChangeListener onBottomAnimatorChangeListener = BeautyControlView.this.mOnBottomAnimatorChangeListener;
                        if (height > measuredHeight) {
                            f = 1.0f - f;
                        }
                        onBottomAnimatorChangeListener.onBottomAnimatorChangeListener(f);
                    }
                }
            });
            this.mBottomLayoutAnimator.start();
        }
    }

    public void hideBottomLayoutAnimator() {
        clickViewBottomRadio(0);
        changeBottomLayoutAnimator(true);
    }

    public void setOnDescriptionShowListener(OnDescriptionShowListener onDescriptionShowListener) {
        this.mOnDescriptionShowListener = onDescriptionShowListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setDescriptionShowStr(String str) {
        OnDescriptionShowListener onDescriptionShowListener = this.mOnDescriptionShowListener;
        if (onDescriptionShowListener != null) {
            onDescriptionShowListener.onDescriptionShowListener(str);
        }
    }

    public void setBeautyFilters(List<C4703b> list) {
        this.mBeautyFilters = list;
    }

    public void setFilters(List<C4703b> list) {
        this.mFilters = list;
    }
}
