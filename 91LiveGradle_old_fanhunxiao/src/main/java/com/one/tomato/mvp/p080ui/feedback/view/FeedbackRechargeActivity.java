package com.one.tomato.mvp.p080ui.feedback.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.support.p005v7.widget.RecyclerView;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.entity.LocalMedia;
import com.one.tomato.R$id;
import com.one.tomato.dialog.CustomAlertDialog;
import com.one.tomato.entity.RechargeProblemOrder;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackRechargeContact$IFeedbackRechargeView;
import com.one.tomato.mvp.p080ui.feedback.presenter.FeedbackRechargePresenter;
import com.one.tomato.thirdpart.pictureselector.FullyGridLayoutManager;
import com.one.tomato.thirdpart.pictureselector.SelectGridImageAdapter;
import com.one.tomato.thirdpart.pictureselector.SelectPicTypeUtil;
import com.one.tomato.utils.AppUtil;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.DeviceInfoUtil;
import com.one.tomato.utils.NetWorkUtil;
import com.one.tomato.utils.TTUtil;
import com.one.tomato.utils.ToastUtil;
import com.one.tomato.widget.ClearEditText;
import com.shizhefei.view.largeimage.LargeImageView;
import com.totfq.liverr.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity */
/* compiled from: FeedbackRechargeActivity.kt */
public final class FeedbackRechargeActivity extends MvpBaseActivity<IFeedbackRechargeContact$IFeedbackRechargeView, FeedbackRechargePresenter> implements IFeedbackRechargeContact$IFeedbackRechargeView {
    public static final Companion Companion = new Companion(null);
    private HashMap _$_findViewCache;
    private LocalMedia demo;
    private String imgUrl = "";
    private boolean isFirstSelect = true;
    private RechargeProblemOrder rechargeProblemOrder;
    private String recharge_type = "feedback_jc";
    private SelectGridImageAdapter selectGridImageAdapter;
    private List<LocalMedia> selectList = new ArrayList();
    private boolean selectOrder;
    private SelectPicTypeUtil selectPicTypeUtil;
    private TTUtil ttUtil;
    private final ArrayList<LocalMedia> uploadSuccessList = new ArrayList<>();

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

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return R.layout.activity_feedback_recharge;
    }

    public static final /* synthetic */ LocalMedia access$getDemo$p(FeedbackRechargeActivity feedbackRechargeActivity) {
        LocalMedia localMedia = feedbackRechargeActivity.demo;
        if (localMedia != null) {
            return localMedia;
        }
        Intrinsics.throwUninitializedPropertyAccessException("demo");
        throw null;
    }

    /* renamed from: com.one.tomato.mvp.ui.feedback.view.FeedbackRechargeActivity$Companion */
    /* compiled from: FeedbackRechargeActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void startActivity(Context context) {
            Intrinsics.checkParameterIsNotNull(context, "context");
            Intent intent = new Intent();
            intent.setClass(context, FeedbackRechargeActivity.class);
            context.startActivity(intent);
        }
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public FeedbackRechargePresenter createPresenter() {
        return new FeedbackRechargePresenter();
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
        initTitleBar();
        TextView titleTV = getTitleTV();
        if (titleTV != null) {
            titleTV.setText(R.string.recharge_feedback_item1);
        }
        updateRechargeSelect();
        ((TextView) _$_findCachedViewById(R$id.tv_feedback_jc)).setOnClickListener(new FeedbackRechargeActivity$initView$1(this));
        ((TextView) _$_findCachedViewById(R$id.tv_feedback_online)).setOnClickListener(new FeedbackRechargeActivity$initView$2(this));
        ((TextView) _$_findCachedViewById(R$id.tv_select_order)).setOnClickListener(new FeedbackRechargeActivity$initView$3(this));
        TextView textView = (TextView) _$_findCachedViewById(R$id.tv_input_num);
        Intrinsics.checkExpressionValueIsNotNull(textView, "tv_input_num");
        textView.setText(AppUtil.getString(R.string.update_report_text_num, 0));
        ((ClearEditText) _$_findCachedViewById(R$id.et_input)).addTextChangedListener(new FeedbackRechargeActivity$initView$4(this));
        ((LargeImageView) _$_findCachedViewById(R$id.iv_demo_full_screen)).setOnClickListener(new FeedbackRechargeActivity$initView$5(this));
        ((TextView) _$_findCachedViewById(R$id.tv_feedback)).setOnClickListener(new FeedbackRechargeActivity$initView$6(this));
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
        this.demo = new LocalMedia();
        LocalMedia localMedia = this.demo;
        if (localMedia != null) {
            localMedia.setPath("");
            LocalMedia localMedia2 = this.demo;
            if (localMedia2 != null) {
                localMedia2.setDemo(true);
                LocalMedia localMedia3 = this.demo;
                if (localMedia3 != null) {
                    localMedia3.setDemoResId(R.drawable.recharge_feedback_img_demo);
                    initGridImgAdapter();
                    ((LargeImageView) _$_findCachedViewById(R$id.iv_demo_full_screen)).setImage(R.drawable.recharge_feedback_img_demo);
                    return;
                }
                Intrinsics.throwUninitializedPropertyAccessException("demo");
                throw null;
            }
            Intrinsics.throwUninitializedPropertyAccessException("demo");
            throw null;
        }
        Intrinsics.throwUninitializedPropertyAccessException("demo");
        throw null;
    }

    /* access modifiers changed from: private */
    public final void updateRechargeSelect() {
        String str = this.recharge_type;
        int hashCode = str.hashCode();
        if (hashCode != -1302586317) {
            if (hashCode == -1156401075 && str.equals("feedback_online")) {
                ((TextView) _$_findCachedViewById(R$id.tv_feedback_jc)).setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.feedback_recharge_type_n), (Drawable) null, (Drawable) null, (Drawable) null);
                ((TextView) _$_findCachedViewById(R$id.tv_feedback_online)).setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.feedback_recharge_type_s), (Drawable) null, (Drawable) null, (Drawable) null);
            }
        } else if (str.equals("feedback_jc")) {
            ((TextView) _$_findCachedViewById(R$id.tv_feedback_jc)).setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.feedback_recharge_type_s), (Drawable) null, (Drawable) null, (Drawable) null);
            ((TextView) _$_findCachedViewById(R$id.tv_feedback_online)).setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(R.drawable.feedback_recharge_type_n), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.selectOrder = false;
        this.rechargeProblemOrder = null;
        ((TextView) _$_findCachedViewById(R$id.tv_select_order)).setText("");
    }

    private final void initGridImgAdapter() {
        this.selectPicTypeUtil = new SelectPicTypeUtil(this);
        FullyGridLayoutManager fullyGridLayoutManager = new FullyGridLayoutManager(this, 3, 1, false);
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
        Intrinsics.checkExpressionValueIsNotNull(recyclerView, "recyclerView");
        recyclerView.setLayoutManager(fullyGridLayoutManager);
        this.selectGridImageAdapter = new SelectGridImageAdapter(this);
        List<LocalMedia> list = this.selectList;
        LocalMedia localMedia = this.demo;
        if (localMedia != null) {
            list.add(0, localMedia);
            SelectGridImageAdapter selectGridImageAdapter2 = this.selectGridImageAdapter;
            if (selectGridImageAdapter2 != null) {
                selectGridImageAdapter2.setSelectMax(10);
                SelectGridImageAdapter selectGridImageAdapter3 = this.selectGridImageAdapter;
                if (selectGridImageAdapter3 != null) {
                    selectGridImageAdapter3.setList(this.selectList);
                    RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R$id.recyclerView);
                    Intrinsics.checkExpressionValueIsNotNull(recyclerView2, "recyclerView");
                    SelectGridImageAdapter selectGridImageAdapter4 = this.selectGridImageAdapter;
                    if (selectGridImageAdapter4 != null) {
                        recyclerView2.setAdapter(selectGridImageAdapter4);
                        SelectGridImageAdapter selectGridImageAdapter5 = this.selectGridImageAdapter;
                        if (selectGridImageAdapter5 != null) {
                            selectGridImageAdapter5.setOnItemClickListener(new FeedbackRechargeActivity$initGridImgAdapter$1(this));
                            SelectGridImageAdapter selectGridImageAdapter6 = this.selectGridImageAdapter;
                            if (selectGridImageAdapter6 != null) {
                                selectGridImageAdapter6.setOnAddPicClickListener(new FeedbackRechargeActivity$initGridImgAdapter$2(this));
                            } else {
                                Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                                throw null;
                            }
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                            throw null;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                    throw null;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("demo");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void selectRechargeImg() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.selectList);
        LocalMedia localMedia = this.demo;
        if (localMedia != null) {
            arrayList.remove(localMedia);
            SelectPicTypeUtil selectPicTypeUtil2 = this.selectPicTypeUtil;
            if (selectPicTypeUtil2 != null) {
                selectPicTypeUtil2.selectCommonPhoto(9, false, false, false, arrayList);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("selectPicTypeUtil");
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("demo");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void showSelectRechargeImgDialog() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = (T) new CustomAlertDialog(this);
        ref$ObjectRef.element.bottomLayoutGone();
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_recharge_select_img_tip, (ViewGroup) null);
        ref$ObjectRef.element.setMiddleNeedPadding(false);
        ref$ObjectRef.element.setContentView(inflate);
        ((ImageView) inflate.findViewById(R.id.iv_scale)).setOnClickListener(new FeedbackRechargeActivity$showSelectRechargeImgDialog$1(this, ref$ObjectRef));
        ((TextView) inflate.findViewById(R.id.tv_get)).setOnClickListener(new FeedbackRechargeActivity$showSelectRechargeImgDialog$2(this, ref$ObjectRef));
    }

    /* access modifiers changed from: private */
    public final void submitCheck() {
        if (!this.selectOrder) {
            ToastUtil.showCenterToast((int) R.string.recharge_feedback_order);
            return;
        }
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_member);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input_pay_member");
        Editable text = clearEditText.getText();
        Intrinsics.checkExpressionValueIsNotNull(text, "et_input_pay_member.text");
        boolean z = false;
        if (text.length() == 0) {
            ToastUtil.showCenterToast((int) R.string.recharge_feedback_pay_member);
            return;
        }
        ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_card);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_input_pay_card");
        Editable text2 = clearEditText2.getText();
        Intrinsics.checkExpressionValueIsNotNull(text2, "et_input_pay_card.text");
        if (text2.length() == 0) {
            ToastUtil.showCenterToast((int) R.string.recharge_feedback_pay_card);
            return;
        }
        ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_order);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_input_pay_order");
        Editable text3 = clearEditText3.getText();
        Intrinsics.checkExpressionValueIsNotNull(text3, "et_input_pay_order.text");
        if (text3.length() == 0) {
            ToastUtil.showCenterToast((int) R.string.recharge_feedback_pay_order);
            return;
        }
        ClearEditText clearEditText4 = (ClearEditText) _$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input");
        Editable text4 = clearEditText4.getText();
        Intrinsics.checkExpressionValueIsNotNull(text4, "et_input.text");
        if (text4.length() == 0) {
            z = true;
        }
        if (!z) {
            ClearEditText clearEditText5 = (ClearEditText) _$_findCachedViewById(R$id.et_input);
            Intrinsics.checkExpressionValueIsNotNull(clearEditText5, "et_input");
            if (clearEditText5.getText().length() >= 10) {
                ClearEditText clearEditText6 = (ClearEditText) _$_findCachedViewById(R$id.et_input);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText6, "et_input");
                if (clearEditText6.getText().length() <= 200) {
                    if (this.selectList.size() == 1) {
                        ToastUtil.showCenterToast((int) R.string.recharge_feedback_img_tip);
                        return;
                    } else {
                        uploadImg();
                        return;
                    }
                }
            }
        }
        ToastUtil.showCenterToast((int) R.string.recharge_feedback_issues_intro);
    }

    private final void uploadImg() {
        this.ttUtil = new TTUtil(1, new FeedbackRechargeActivity$uploadImg$1(this));
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.selectList);
        LocalMedia localMedia = this.demo;
        if (localMedia != null) {
            arrayList.remove(localMedia);
            TTUtil tTUtil = this.ttUtil;
            if (tTUtil != null) {
                tTUtil.getStsToken(arrayList);
            } else {
                Intrinsics.throwNpe();
                throw null;
            }
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("demo");
            throw null;
        }
    }

    /* access modifiers changed from: private */
    public final void submit() {
        String money;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("brand", DeviceInfoUtil.getDeviceBrand());
        hashMap.put("model", DeviceInfoUtil.getDeviceTypeName());
        hashMap.put(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, DeviceInfoUtil.getPhoneOSVersion());
        hashMap.put("netStatus", NetWorkUtil.getNetWorkType());
        hashMap.put("memberId", String.valueOf(DBUtil.getMemberId()));
        ClearEditText clearEditText = (ClearEditText) _$_findCachedViewById(R$id.et_input);
        Intrinsics.checkExpressionValueIsNotNull(clearEditText, "et_input");
        String obj = clearEditText.getText().toString();
        int length = obj.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = obj.charAt(!z ? i : length) <= ' ';
            if (!z) {
                if (!z2) {
                    z = true;
                } else {
                    i++;
                }
            } else if (!z2) {
                break;
            } else {
                length--;
            }
        }
        hashMap.put("description", obj.subSequence(i, length + 1).toString());
        hashMap.put("imageUrl", this.imgUrl);
        RechargeProblemOrder rechargeProblemOrder2 = this.rechargeProblemOrder;
        String id = rechargeProblemOrder2 != null ? rechargeProblemOrder2.getId() : null;
        if (id != null) {
            hashMap.put("orderId", id);
            RechargeProblemOrder rechargeProblemOrder3 = this.rechargeProblemOrder;
            hashMap.put("orderAmount", String.valueOf((rechargeProblemOrder3 == null || (money = rechargeProblemOrder3.getMoney()) == null) ? null : Integer.valueOf((int) (Float.parseFloat(money) * ((float) 100)))));
            RechargeProblemOrder rechargeProblemOrder4 = this.rechargeProblemOrder;
            String date = rechargeProblemOrder4 != null ? rechargeProblemOrder4.getDate() : null;
            if (date != null) {
                hashMap.put("orderTime", date);
                ClearEditText clearEditText2 = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_member);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText2, "et_input_pay_member");
                hashMap.put("payerName", clearEditText2.getText().toString());
                ClearEditText clearEditText3 = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_card);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText3, "et_input_pay_card");
                hashMap.put("payerAccountNo", clearEditText3.getText().toString());
                ClearEditText clearEditText4 = (ClearEditText) _$_findCachedViewById(R$id.et_input_pay_order);
                Intrinsics.checkExpressionValueIsNotNull(clearEditText4, "et_input_pay_order");
                hashMap.put("payFlowOrderId", clearEditText4.getText().toString());
                if (this.recharge_type.equals("feedback_jc")) {
                    hashMap.put("feedbackType", "3");
                } else if (this.recharge_type.equals("feedback_online")) {
                    hashMap.put("feedbackType", "4");
                }
                FeedbackRechargePresenter feedbackRechargePresenter = (FeedbackRechargePresenter) getMPresenter();
                if (feedbackRechargePresenter != null) {
                    feedbackRechargePresenter.submit(hashMap);
                    return;
                }
                return;
            }
            Intrinsics.throwNpe();
            throw null;
        }
        Intrinsics.throwNpe();
        throw null;
    }

    @Override // com.one.tomato.mvp.p080ui.feedback.impl.IFeedbackRechargeContact$IFeedbackRechargeView
    public void handleSubmit() {
        hideWaitingDialog();
        ToastUtil.showCenterToast((int) R.string.recharge_feedback_success);
        finish();
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            String str = null;
            if (i == 1) {
                Serializable serializableExtra = intent != null ? intent.getSerializableExtra("orderBean") : null;
                if (serializableExtra != null) {
                    this.rechargeProblemOrder = (RechargeProblemOrder) serializableExtra;
                    TextView textView = (TextView) _$_findCachedViewById(R$id.tv_select_order);
                    Intrinsics.checkExpressionValueIsNotNull(textView, "tv_select_order");
                    RechargeProblemOrder rechargeProblemOrder2 = this.rechargeProblemOrder;
                    if (rechargeProblemOrder2 != null) {
                        str = rechargeProblemOrder2.getId();
                    }
                    textView.setText(str);
                    this.selectOrder = true;
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.RechargeProblemOrder");
            } else if (i == 188) {
                List<LocalMedia> obtainMultipleResult = PictureSelector.obtainMultipleResult(intent);
                Intrinsics.checkExpressionValueIsNotNull(obtainMultipleResult, "PictureSelector.obtainMultipleResult(data)");
                this.selectList = obtainMultipleResult;
                List<LocalMedia> list = this.selectList;
                LocalMedia localMedia = this.demo;
                if (localMedia != null) {
                    list.add(0, localMedia);
                    SelectGridImageAdapter selectGridImageAdapter2 = this.selectGridImageAdapter;
                    if (selectGridImageAdapter2 != null) {
                        selectGridImageAdapter2.setList(this.selectList);
                        SelectGridImageAdapter selectGridImageAdapter3 = this.selectGridImageAdapter;
                        if (selectGridImageAdapter3 != null) {
                            selectGridImageAdapter3.notifyDataSetChanged();
                        } else {
                            Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                            throw null;
                        }
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("selectGridImageAdapter");
                        throw null;
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("demo");
                    throw null;
                }
            }
        }
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
        LargeImageView largeImageView = (LargeImageView) _$_findCachedViewById(R$id.iv_demo_full_screen);
        Intrinsics.checkExpressionValueIsNotNull(largeImageView, "iv_demo_full_screen");
        if (largeImageView.getVisibility() == 0) {
            LargeImageView largeImageView2 = (LargeImageView) _$_findCachedViewById(R$id.iv_demo_full_screen);
            Intrinsics.checkExpressionValueIsNotNull(largeImageView2, "iv_demo_full_screen");
            largeImageView2.setVisibility(8);
            return;
        }
        super.onBackPressed();
    }
}
