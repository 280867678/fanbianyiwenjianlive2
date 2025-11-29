package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jpush.android.local.JPushConstants;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONArray;
import com.p168a.p169a.JSONObject;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseListResponse;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.CoverUrlBean;
import com.wasai.apk.bean.LabelBean;
import com.wasai.apk.bean.PersonBean;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.CityPickerRecyclerAdapter;
import com.wasai.apk.p426a.CoverRecyclerAdapter;
import com.wasai.apk.p426a.LabelRecyclerAdapter;
import com.wasai.apk.p426a.SetChargeRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p431f.OnFileUploadListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6046j;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.yalantis.ucrop.UCrop;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import p054c.Call;
import p054c.Request;

/* loaded from: classes2.dex */
public class ModifyUserInfoActivity extends BaseActivity {
    private boolean isVerify;
    @BindView
    TextView mAgeTv;
    @BindView
    TextView mBodyTv;
    @BindView
    TextView mCityTv;
    private CoverRecyclerAdapter mCoverAdapter;
    @BindView
    RecyclerView mEvidenceRv;
    private GridLayoutManager mGridLayoutManager;
    @BindView
    ImageView mHeadImgIv;
    @BindView
    TextView mHighTv;
    @BindView
    TextView mJobTv;
    @BindView
    TextView mMarriageTv;
    @BindView
    TextView mMobileTv;
    @BindView
    TextView mNickTv;
    private QServiceCfg mQServiceCfg;
    @BindView
    TextView mQqTv;
    @BindView
    LinearLayout mScrollView;
    @BindView
    TextView mSignTv;
    @BindView
    TextView mSubmitTv;
    @BindView
    LinearLayout mTagLl;
    @BindView
    TextView mTagTv;
    @BindView
    ImageView mUploadIv;
    @BindView
    TextView mWeChatTv;
    private PersonBean<LabelBean, CoverUrlBean> personBean;
    private List<LabelBean> mLabelBeans = new ArrayList();
    private String mHeadImageHttpUrl = "";
    private String mHeadImageLocalPath = "";
    private List<LabelBean> mSelectedLabels = new ArrayList();
    private List<CoverUrlBean> mCoverUrlBeans = new ArrayList();
    private String mOptionSelectStr = "";
    private String mOptionSelectCity = "";
    private String mOptionSelectSecondCity = "";
    private List<String> mOptionSelectCityList = new ArrayList();
    private Handler mHandler = new Handler();
    private boolean mNickReapt = false;
    private final int SET_PHONE_NUMBER = 8;
    private String mRequestPhone = "";
    private final int SET_NICK = 9;
    private final int SET_WE_CHAT = 16;
    private final int SET_SIGN = 17;
    private final int SET_QQ = 18;
    private Runnable delayRun = new Runnable() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.20
        @Override // java.lang.Runnable
        public void run() {
            ModifyUserInfoActivity.this.checkNickName();
        }
    };
    private final int JOB = 0;
    private final int AGE = 1;
    private final int MARRIAGE = 2;
    private final int HIGH = 3;
    private final int BODY = 4;

    public static void verifyStart(Context context) {
        Intent intent = new Intent(context, ModifyUserInfoActivity.class);
        intent.putExtra("verify", true);
        context.startActivity(intent);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_modify_user_info_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.edit_verify_info);
        this.isVerify = getIntent().getBooleanExtra("verify", false);
        this.mQServiceCfg = QServiceCfg.m3977a(this);
        setListener();
        controlKeyboardLayout();
        getLabelList();
        getUserInfo();
    }

    private void setListener() {
        this.mNickTv.addTextChangedListener(new TextWatcher() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                if (ModifyUserInfoActivity.this.delayRun != null) {
                    ModifyUserInfoActivity.this.mHandler.removeCallbacks(ModifyUserInfoActivity.this.delayRun);
                }
                if (ModifyUserInfoActivity.this.mNickTv.hasFocus()) {
                    ModifyUserInfoActivity.this.mHandler.postDelayed(ModifyUserInfoActivity.this.delayRun, 1000L);
                }
            }
        });
        this.mCoverAdapter = new CoverRecyclerAdapter(this);
        this.mGridLayoutManager = new GridLayoutManager(this, 1);
        this.mEvidenceRv.setLayoutManager(this.mGridLayoutManager);
        this.mEvidenceRv.setAdapter(this.mCoverAdapter);
        this.mCoverAdapter.m4854a(new CoverRecyclerAdapter.AbstractC4750b() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.12
            @Override // com.wasai.apk.p426a.CoverRecyclerAdapter.AbstractC4750b
            /* renamed from: a */
            public void mo4709a(int i, CoverUrlBean coverUrlBean) {
                ModifyUserInfoActivity.this.showSetCoverDialog(i, coverUrlBean);
            }
        });
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((DevicesUtil.m3874a(this.mContext) - DevicesUtil.m3873a(this.mContext, 40.0f)) / 4, (DevicesUtil.m3874a(this.mContext) - DevicesUtil.m3873a(this.mContext, 40.0f)) / 4);
        layoutParams.leftMargin = DevicesUtil.m3873a(this.mContext, 5.0f);
        layoutParams.rightMargin = DevicesUtil.m3873a(this.mContext, 5.0f);
        this.mUploadIv.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkNickName() {
        String trim = this.mNickTv.getText().toString().trim();
        if (!TextUtils.isEmpty(trim)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            hashMap.put("nickName", trim);
            OkHttpUtils.m387e().m380a(ChatApi.f21957v).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Boolean>>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.21
                /* renamed from: a */
                public void onResponse(BaseResponse<Boolean> baseResponse, int i) {
                    if (baseResponse != null && baseResponse.m_istatus == 1) {
                        if (!baseResponse.m_object.booleanValue()) {
                            ModifyUserInfoActivity.this.mNickReapt = true;
                            ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.nick_repeat);
                            return;
                        }
                        ModifyUserInfoActivity.this.mNickReapt = false;
                    }
                }
            });
        }
    }

    @OnClick
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.age_rl /* 2131296310 */:
                showOptionDialog(1);
                return;
            case R.id.body_rl /* 2131296380 */:
                showOptionDialog(4);
                return;
            case R.id.city_rl /* 2131296486 */:
                showCityPickerDialog();
                return;
            case R.id.head_ll /* 2131296761 */:
                ImageHelper.m4402b(this, 3);
                return;
            case R.id.high_rl /* 2131296766 */:
                showOptionDialog(3);
                return;
            case R.id.job_ll /* 2131296846 */:
                showOptionDialog(0);
                return;
            case R.id.marriage_rl /* 2131296917 */:
                showOptionDialog(2);
                return;
            case R.id.nick_rl /* 2131296981 */:
                String trim = this.mNickTv.getText().toString().trim();
                Intent intent = new Intent(this, ModifyTwoActivity.class);
                intent.putExtra("modify_two", 0);
                intent.putExtra("modify_content", trim);
                startActivityForResult(intent, 9);
                return;
            case R.id.phone_rl /* 2131297053 */:
                startActivityForResult(new Intent(this, PhoneVerifyActivity.class), 8);
                return;
            case R.id.qq_rl /* 2131297081 */:
                String trim2 = this.mQqTv.getText().toString().trim();
                Intent intent2 = new Intent(this, ModifyTwoActivity.class);
                intent2.putExtra("modify_two", 3);
                intent2.putExtra("modify_content", trim2);
                startActivityForResult(intent2, 18);
                return;
            case R.id.sign_rl /* 2131297209 */:
                String trim3 = this.mSignTv.getText().toString().trim();
                Intent intent3 = new Intent(this, ModifyTwoActivity.class);
                intent3.putExtra("modify_two", 2);
                intent3.putExtra("modify_content", trim3);
                startActivityForResult(intent3, 17);
                return;
            case R.id.submit_tv /* 2131297259 */:
                if (submitCheckInput()) {
                    showLoadingDialog();
                    if (!TextUtils.isEmpty(this.mHeadImageLocalPath)) {
                        uploadHeadFileWithQQ(new OnFileUploadListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.22
                            @Override // com.wasai.apk.p431f.OnFileUploadListener
                            /* renamed from: a */
                            public void mo4182a() {
                                ModifyUserInfoActivity.this.uploadInfo();
                            }
                        });
                        return;
                    } else {
                        uploadInfo();
                        return;
                    }
                } else {
                    return;
                }
            case R.id.tag_rl /* 2131297270 */:
                showLabelListDialog();
                return;
            case R.id.upload_iv /* 2131297419 */:
                if (this.mEvidenceRv.getChildCount() >= 4 || this.mCoverUrlBeans.size() >= 4) {
                    ToastUtil.m3822a(this, (int) R.string.four_most);
                    return;
                } else {
                    ImageHelper.m4402b(this, 2);
                    return;
                }
            case R.id.we_chat_rl /* 2131297493 */:
                String trim4 = this.mWeChatTv.getText().toString().trim();
                Intent intent4 = new Intent(this, ModifyTwoActivity.class);
                intent4.putExtra("modify_two", 1);
                intent4.putExtra("modify_content", trim4);
                startActivityForResult(intent4, 16);
                return;
            default:
                return;
        }
    }

    private void showCityPickerDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_city_picker_layout, (ViewGroup) null);
        setCityPickerDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setCityPickerDialogView(View view, final Dialog dialog) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        JSONArray e = JSON.m17434b(C6046j.m3852a(getBaseContext(), "city.json")).m16962e("provinces");
        for (int i = 0; i < e.size(); i++) {
            JSONObject a = e.m17402a(i);
            arrayList.add(a.m16959h("name"));
            JSONArray e2 = a.m16962e("citys");
            ArrayList arrayList3 = new ArrayList();
            for (int i2 = 0; i2 < e2.size(); i2++) {
                arrayList3.add((String) e2.get(i2));
            }
            arrayList2.add(arrayList3);
        }
        CityPickerRecyclerAdapter jVar = new CityPickerRecyclerAdapter(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.left_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(this, recyclerView, 1, false, 5, 0.3f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(jVar);
        jVar.m4866a(arrayList);
        final CityPickerRecyclerAdapter jVar2 = new CityPickerRecyclerAdapter(this);
        RecyclerView recyclerView2 = (RecyclerView) view.findViewById(R.id.right_rv);
        PickerLayoutManager pickerLayoutManager2 = new PickerLayoutManager(this, recyclerView2, 1, false, 5, 0.3f, true);
        recyclerView2.setLayoutManager(pickerLayoutManager2);
        recyclerView2.setAdapter(jVar2);
        jVar2.m4866a((List) arrayList2.get(0));
        this.mOptionSelectCityList = (List) arrayList2.get(0);
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.23
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i3) {
                try {
                    ModifyUserInfoActivity.this.mOptionSelectCity = (String) arrayList.get(i3);
                    ModifyUserInfoActivity.this.mOptionSelectCityList = (List) arrayList2.get(i3);
                    jVar2.m4866a(ModifyUserInfoActivity.this.mOptionSelectCityList);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        });
        pickerLayoutManager2.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.24
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i3) {
                try {
                    ModifyUserInfoActivity.this.mOptionSelectSecondCity = (String) ModifyUserInfoActivity.this.mOptionSelectCityList.get(i3);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        });
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.25
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.26
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (TextUtils.isEmpty(ModifyUserInfoActivity.this.mOptionSelectCity)) {
                    ModifyUserInfoActivity modifyUserInfoActivity = ModifyUserInfoActivity.this;
                    modifyUserInfoActivity.mOptionSelectCity = modifyUserInfoActivity.getResources().getString(R.string.bei_jing_des);
                }
                if (TextUtils.isEmpty(ModifyUserInfoActivity.this.mOptionSelectSecondCity)) {
                    if (ModifyUserInfoActivity.this.mOptionSelectCityList == null || ModifyUserInfoActivity.this.mOptionSelectCityList.size() <= 0) {
                        ModifyUserInfoActivity modifyUserInfoActivity2 = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity2.mOptionSelectSecondCity = modifyUserInfoActivity2.getResources().getString(R.string.dong_cheng);
                    } else {
                        ModifyUserInfoActivity modifyUserInfoActivity3 = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity3.mOptionSelectSecondCity = (String) modifyUserInfoActivity3.mOptionSelectCityList.get(0);
                    }
                }
                ModifyUserInfoActivity.this.mCityTv.setText(ModifyUserInfoActivity.this.mOptionSelectCity + ModifyUserInfoActivity.this.mOptionSelectSecondCity);
                ModifyUserInfoActivity.this.mOptionSelectCity = "";
                ModifyUserInfoActivity.this.mOptionSelectSecondCity = "";
                dialog.dismiss();
                if (ModifyUserInfoActivity.this.checkInput()) {
                    ModifyUserInfoActivity.this.mSubmitTv.setBackgroundResource(R.drawable.bg_send_all_btn);
                } else {
                    ModifyUserInfoActivity.this.mSubmitTv.setBackgroundResource(R.drawable.shape_submit_button_gray);
                }
            }
        });
    }

    private void showOptionDialog(int i) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_set_charge_layout, (ViewGroup) null);
        setDialogView(inflate, dialog, i);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog, final int i) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.title_tv);
        final ArrayList arrayList = new ArrayList();
        switch (i) {
            case 0:
                textView.setText(R.string.job);
                arrayList.add("网红");
                arrayList.add("模特");
                arrayList.add("白领");
                arrayList.add("护士");
                arrayList.add("空姐");
                arrayList.add("学生");
                arrayList.add("健身教练");
                arrayList.add("医生");
                arrayList.add("客服");
                arrayList.add("其他");
                break;
            case 1:
                textView.setText(R.string.age_title);
                for (int i2 = 18; i2 < 100; i2++) {
                    arrayList.add(String.valueOf(i2));
                }
                break;
            case 2:
                textView.setText(R.string.marriage);
                arrayList.add("保密");
                arrayList.add("未婚");
                arrayList.add("已婚");
                break;
            case 3:
                textView.setText(R.string.high_title_des);
                for (int i3 = 160; i3 < 200; i3++) {
                    arrayList.add(String.valueOf(i3));
                }
                break;
            case 4:
                textView.setText(R.string.body_title_des);
                for (int i4 = 30; i4 < 81; i4++) {
                    arrayList.add(String.valueOf(i4));
                }
                break;
        }
        SetChargeRecyclerAdapter atVar = new SetChargeRecyclerAdapter(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(this, recyclerView, 1, false, 5, 0.3f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(atVar);
        atVar.m4957a(arrayList);
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.3
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i5) {
                ModifyUserInfoActivity.this.mOptionSelectStr = (String) arrayList.get(i5);
                C6047k.m3851a("位置: " + i5 + " " + ModifyUserInfoActivity.this.mOptionSelectStr);
            }
        });
        this.mOptionSelectStr = (String) arrayList.get(0);
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                switch (i) {
                    case 0:
                        ModifyUserInfoActivity.this.mJobTv.setText(ModifyUserInfoActivity.this.mOptionSelectStr);
                        break;
                    case 1:
                        ModifyUserInfoActivity.this.mAgeTv.setText(ModifyUserInfoActivity.this.mOptionSelectStr);
                        break;
                    case 2:
                        ModifyUserInfoActivity.this.mMarriageTv.setText(ModifyUserInfoActivity.this.mOptionSelectStr);
                        break;
                    case 3:
                        ModifyUserInfoActivity.this.mHighTv.setText(ModifyUserInfoActivity.this.mOptionSelectStr);
                        break;
                    case 4:
                        ModifyUserInfoActivity.this.mBodyTv.setText(ModifyUserInfoActivity.this.mOptionSelectStr);
                        break;
                }
                dialog.dismiss();
                ModifyUserInfoActivity.this.checkInput();
            }
        });
    }

    private void getUserInfo() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21946k).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<PersonBean<LabelBean, CoverUrlBean>>>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse<PersonBean<LabelBean, CoverUrlBean>> baseResponse, int i) {
                if (!ModifyUserInfoActivity.this.isFinishing() && baseResponse != null && baseResponse.m_istatus == 1) {
                    ModifyUserInfoActivity.this.personBean = baseResponse.m_object;
                    if (ModifyUserInfoActivity.this.personBean != null) {
                        String str = ModifyUserInfoActivity.this.personBean.t_nickName;
                        if (!TextUtils.isEmpty(str)) {
                            ModifyUserInfoActivity.this.mNickTv.setText(str);
                        }
                        String str2 = ModifyUserInfoActivity.this.personBean.t_vocation;
                        if (!TextUtils.isEmpty(str2)) {
                            ModifyUserInfoActivity.this.mJobTv.setText(str2);
                        }
                        ModifyUserInfoActivity modifyUserInfoActivity = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity.mRequestPhone = modifyUserInfoActivity.personBean.t_phone;
                        if (!TextUtils.isEmpty(ModifyUserInfoActivity.this.mRequestPhone)) {
                            ModifyUserInfoActivity.this.mMobileTv.setText(ModifyUserInfoActivity.this.mRequestPhone);
                        }
                        String str3 = ModifyUserInfoActivity.this.personBean.t_weixin;
                        if (!TextUtils.isEmpty(str3)) {
                            ModifyUserInfoActivity.this.mWeChatTv.setText(str3);
                        }
                        ModifyUserInfoActivity.this.mQqTv.setText(ModifyUserInfoActivity.this.personBean.t_qq);
                        int i2 = ModifyUserInfoActivity.this.personBean.t_height;
                        if (i2 > 0) {
                            ModifyUserInfoActivity.this.mHighTv.setText(String.valueOf(i2));
                        }
                        int i3 = ModifyUserInfoActivity.this.personBean.t_age;
                        if (i3 > 0) {
                            ModifyUserInfoActivity.this.mAgeTv.setText(String.valueOf(i3));
                        }
                        double d = ModifyUserInfoActivity.this.personBean.t_weight;
                        if (d > 0.0d) {
                            ModifyUserInfoActivity.this.mBodyTv.setText(String.valueOf(d));
                        }
                        if (!TextUtils.isEmpty(ModifyUserInfoActivity.this.personBean.t_marriage)) {
                            ModifyUserInfoActivity.this.mMarriageTv.setText(ModifyUserInfoActivity.this.personBean.t_marriage);
                        }
                        String str4 = ModifyUserInfoActivity.this.personBean.t_city;
                        if (!TextUtils.isEmpty(str4)) {
                            ModifyUserInfoActivity.this.mCityTv.setText(str4);
                        }
                        String str5 = ModifyUserInfoActivity.this.personBean.t_autograph;
                        if (!TextUtils.isEmpty(str5)) {
                            ModifyUserInfoActivity.this.mSignTv.setText(str5);
                        }
                        ModifyUserInfoActivity modifyUserInfoActivity2 = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity2.mSelectedLabels = modifyUserInfoActivity2.personBean.lable;
                        ModifyUserInfoActivity modifyUserInfoActivity3 = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity3.setLabelView(modifyUserInfoActivity3.mSelectedLabels);
                        ModifyUserInfoActivity modifyUserInfoActivity4 = ModifyUserInfoActivity.this;
                        modifyUserInfoActivity4.mHeadImageHttpUrl = modifyUserInfoActivity4.personBean.t_handImg;
                        if (!TextUtils.isEmpty(ModifyUserInfoActivity.this.mHeadImageHttpUrl)) {
                            ImageLoadHelper.m4390c(ModifyUserInfoActivity.this.mContext, ModifyUserInfoActivity.this.mHeadImageHttpUrl, ModifyUserInfoActivity.this.mHeadImgIv);
                        }
                        List<K> list = ModifyUserInfoActivity.this.personBean.coverList;
                        if (list != 0 && list.size() > 0) {
                            ModifyUserInfoActivity.this.mCoverUrlBeans = list;
                            ModifyUserInfoActivity modifyUserInfoActivity5 = ModifyUserInfoActivity.this;
                            modifyUserInfoActivity5.setThumbImage(modifyUserInfoActivity5.mCoverUrlBeans);
                        }
                        ModifyUserInfoActivity.this.checkInput();
                    }
                }
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onBefore(Request aaVar, int i) {
                super.onBefore(aaVar, i);
                ModifyUserInfoActivity.this.showLoadingDialog();
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i) {
                super.onAfter(i);
                ModifyUserInfoActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadInfo() {
        TextView textView = this.mNickTv;
        if (textView != null) {
            String trim = textView.getText().toString().trim();
            String trim2 = this.mJobTv.getText().toString().trim();
            String trim3 = this.mMobileTv.getText().toString().trim();
            String trim4 = this.mWeChatTv.getText().toString().trim();
            String trim5 = this.mQqTv.getText().toString().trim();
            String trim6 = this.mHighTv.getText().toString().trim();
            String trim7 = this.mAgeTv.getText().toString().trim();
            String trim8 = this.mBodyTv.getText().toString().trim();
            String trim9 = this.mMarriageTv.getText().toString().trim();
            String trim10 = this.mCityTv.getText().toString().trim();
            StringBuilder sb = new StringBuilder();
            String str = "";
            List<LabelBean> list = this.mSelectedLabels;
            if (list != null && list.size() > 0) {
                for (LabelBean labelBean : this.mSelectedLabels) {
                    sb.append(labelBean.t_id);
                    sb.append(",");
                }
                str = sb.toString();
                if (!TextUtils.isEmpty(str) && (str.equals("0,") || str.equals("0,0,"))) {
                    str = "";
                }
            }
            String trim11 = this.mSignTv.getText().toString().trim();
            HashMap hashMap = new HashMap();
            hashMap.put("userId", getUserId());
            hashMap.put("t_nickName", trim);
            hashMap.put("t_phone", trim3);
            hashMap.put("t_height", trim6);
            hashMap.put("t_weight", trim8);
            hashMap.put("t_marriage", trim9);
            hashMap.put("t_city", trim10);
            hashMap.put("t_autograph", trim11);
            hashMap.put("t_vocation", trim2);
            hashMap.put("t_age", trim7);
            hashMap.put("t_weixin", trim4);
            hashMap.put("t_qq", trim5);
            hashMap.put("t_handImg", TextUtils.isEmpty(this.mHeadImageHttpUrl) ? "" : this.mHeadImageHttpUrl);
            hashMap.put("lables", str);
            OkHttpUtils.m387e().m380a(ChatApi.f21944i).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.6
                /* renamed from: a */
                public void onResponse(BaseResponse baseResponse, int i) {
                    ModifyUserInfoActivity.this.dismissLoadingDialog();
                    if (baseResponse == null) {
                        ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.edit_fail);
                    } else if (baseResponse.m_istatus == 1) {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2) && str2.contains(ModifyUserInfoActivity.this.getResources().getString(R.string.success_str))) {
                            ToastUtil.m3821a(ModifyUserInfoActivity.this, str2);
                            ModifyUserInfoActivity.this.finish();
                        }
                    } else {
                        String str3 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str3)) {
                            ToastUtil.m3821a(ModifyUserInfoActivity.this, str3);
                        } else {
                            ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.edit_fail);
                        }
                    }
                }

                @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
                public void onError(Call eVar, Exception exc, int i) {
                    super.onError(eVar, exc, i);
                    ModifyUserInfoActivity.this.dismissLoadingDialog();
                    ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.edit_fail);
                }
            });
        }
    }

    private void getLabelList() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("useType", 1);
        OkHttpUtils.m387e().m380a(ChatApi.f21945j).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseListResponse<LabelBean>>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.7
            /* renamed from: a */
            public void onResponse(BaseListResponse<LabelBean> baseListResponse, int i) {
                List<LabelBean> list;
                if (baseListResponse != null && baseListResponse.m_istatus == 1 && (list = baseListResponse.m_object) != null && list.size() > 0) {
                    ModifyUserInfoActivity.this.mLabelBeans = list;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLabelView(List<LabelBean> list) {
        this.mTagLl.removeAllViews();
        int[] iArr = {R.drawable.tag_1, R.drawable.tag_2, R.drawable.tag_3, R.drawable.tag_4, R.drawable.tag_5, R.drawable.tag_6, R.drawable.tag_7, R.drawable.tag_8, R.drawable.tag_9, R.drawable.tag_10, R.drawable.tag_11, R.drawable.tag_12};
        if (list != null && list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                TextView textView = (TextView) LayoutInflater.from(this).inflate(R.layout.item_tag_grid_layout, (ViewGroup) null).findViewById(R.id.content_tv);
                textView.setText(list.get(i).t_label_name);
                textView.setBackgroundResource(iArr[new Random().nextInt(iArr.length)]);
                if (i != 0) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = 20;
                    textView.setLayoutParams(layoutParams);
                }
                this.mTagLl.addView(textView);
            }
            if (this.mTagLl.getChildCount() > 0) {
                this.mTagLl.setVisibility(0);
                this.mTagTv.setVisibility(8);
                return;
            }
            this.mTagTv.setVisibility(0);
        }
    }

    private void showLabelListDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_label_list_layout, (ViewGroup) null);
        setLabelListView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setLabelListView(View view, final Dialog dialog) {
        ((ImageView) view.findViewById(R.id.close_iv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new GridLayoutManager(getBaseContext(), 4));
        final LabelRecyclerAdapter adVar = new LabelRecyclerAdapter(getBaseContext());
        recyclerView.setAdapter(adVar);
        List<LabelBean> list = this.mLabelBeans;
        if (list != null && list.size() > 0) {
            Random random = new Random();
            for (LabelBean labelBean : this.mLabelBeans) {
                labelBean.selected = false;
            }
            int nextInt = random.nextInt(this.mLabelBeans.size());
            int nextInt2 = random.nextInt(this.mLabelBeans.size());
            this.mLabelBeans.get(nextInt).selected = true;
            if (nextInt != nextInt2) {
                this.mLabelBeans.get(nextInt2).selected = true;
            } else {
                int i = nextInt2 + 1;
                if (i == this.mLabelBeans.size()) {
                    this.mLabelBeans.get(nextInt2 - 1).selected = true;
                } else {
                    this.mLabelBeans.get(i).selected = true;
                }
            }
            adVar.m5020a(this.mLabelBeans);
        }
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                List<LabelBean> a = adVar.m5024a();
                if (a == null) {
                    return;
                }
                if (a.size() == 0) {
                    ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.tags_not_select);
                } else if (a.size() <= 2) {
                    ModifyUserInfoActivity.this.mSelectedLabels = a;
                    ModifyUserInfoActivity.this.setLabelView(a);
                    dialog.dismiss();
                    if (ModifyUserInfoActivity.this.checkInput()) {
                        ModifyUserInfoActivity.this.mSubmitTv.setBackgroundResource(R.drawable.bg_send_all_btn);
                    } else {
                        ModifyUserInfoActivity.this.mSubmitTv.setBackgroundResource(R.drawable.shape_submit_button_gray);
                    }
                }
            }
        });
    }

    private boolean submitCheckInput() {
        if (this.personBean != null) {
            return checkInput(true);
        }
        ToastUtil.m3822a(this, (int) R.string.data_getting);
        getUserInfo();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkInput() {
        return checkInput(false);
    }

    private boolean checkInput(boolean z) {
        List<CoverUrlBean> list;
        this.mSubmitTv.setBackgroundResource(R.drawable.shape_submit_button_gray);
        String trim = this.mNickTv.getText().toString().trim();
        if (this.mNickReapt) {
            if (z) {
                ToastUtil.m3822a(this, (int) R.string.reapt_nickname);
            }
            return false;
        } else if (TextUtils.isEmpty(trim)) {
            if (z) {
                ToastUtil.m3822a(this, (int) R.string.please_input_nick);
            }
            return false;
        } else if (TextUtils.isEmpty(this.mCityTv.getText().toString().trim())) {
            if (z) {
                ToastUtil.m3822a(this, (int) R.string.please_input_city);
            }
            return false;
        } else if ((AppManager.m4489h().m4491f().t_role == 1 || this.isVerify) && ((list = this.mCoverUrlBeans) == null || list.size() == 0)) {
            if (z) {
                ToastUtil.m3822a(this, (int) R.string.actor_at_least_upload_one);
            }
            return false;
        } else {
            this.mSubmitTv.setBackgroundResource(R.drawable.bg_send_all_btn);
            return true;
        }
    }

    private void uploadHeadFileWithQQ(final OnFileUploadListener bVar) {
        if (TextUtils.isEmpty(this.mHeadImageLocalPath)) {
            bVar.mo4182a();
            return;
        }
        String str = this.mHeadImageLocalPath;
        String substring = str.substring(str.length() - 17);
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/head/" + substring, this.mHeadImageLocalPath);
        putObjectRequest.setSign(600L, null, null);
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.10
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success 头像=  " + cosXmlResult.accessUrl);
                ModifyUserInfoActivity.this.mHeadImageHttpUrl = cosXmlResult.accessUrl;
                if (!ModifyUserInfoActivity.this.mHeadImageHttpUrl.contains("http") || !ModifyUserInfoActivity.this.mHeadImageHttpUrl.contains(HttpConstants.Scheme.HTTPS)) {
                    ModifyUserInfoActivity modifyUserInfoActivity = ModifyUserInfoActivity.this;
                    modifyUserInfoActivity.mHeadImageHttpUrl = JPushConstants.HTTPS_PRE + ModifyUserInfoActivity.this.mHeadImageHttpUrl;
                }
                OnFileUploadListener bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.mo4182a();
                }
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
            }
        });
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if ((i == 2 || i == 3) && i2 == -1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            if (obtainResult != null && obtainResult.size() > 0) {
                try {
                    String a = C6043h.m3870a(this, obtainResult.get(0));
                    if (!TextUtils.isEmpty(a)) {
                        File file = new File(a);
                        if (!file.exists()) {
                            C6047k.m3851a("文件不存在 ");
                        } else {
                            C6047k.m3851a("文件大小: " + (file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
                        }
                        if (i == 2) {
                            cutWithUCrop(a, true);
                        } else {
                            cutWithUCrop(a, false);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } else if (i2 == -1 && (i == 12 || i == 15)) {
            Uri output = UCrop.getOutput(intent);
            String a2 = C6043h.m3870a(this, output);
            if (i == 12) {
                uploadCoverFileWithQQ(a2);
            } else {
                this.mHeadImageLocalPath = a2;
                ImageLoadHelper.m4393b(this, output, this.mHeadImgIv, DevicesUtil.m3873a(this, 54.0f), DevicesUtil.m3873a(this, 54.0f));
            }
        } else if (i == 8 && i2 == -1) {
            if (intent != null) {
                String stringExtra = intent.getStringExtra("phone_modify");
                if (!TextUtils.isEmpty(stringExtra)) {
                    this.mMobileTv.setText(stringExtra);
                }
            }
        } else if (i == 9 && i2 == -1) {
            if (intent != null) {
                String stringExtra2 = intent.getStringExtra("modify_content");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    this.mNickTv.setText(stringExtra2);
                }
            }
        } else if (i == 16 && i2 == -1) {
            if (intent != null) {
                String stringExtra3 = intent.getStringExtra("modify_content");
                if (!TextUtils.isEmpty(stringExtra3)) {
                    this.mWeChatTv.setText(stringExtra3);
                }
            }
        } else if (i == 17 && i2 == -1) {
            if (intent != null) {
                String stringExtra4 = intent.getStringExtra("modify_content");
                if (!TextUtils.isEmpty(stringExtra4)) {
                    this.mSignTv.setText(stringExtra4);
                }
            }
        } else if (i == 18 && i2 == -1 && intent != null) {
            String stringExtra5 = intent.getStringExtra("modify_content");
            if (!TextUtils.isEmpty(stringExtra5)) {
                this.mQqTv.setText(stringExtra5);
            }
        }
        checkInput();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSetCoverDialog(int i, CoverUrlBean coverUrlBean) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_set_cover_layout, (ViewGroup) null);
        setCoverDialogView(inflate, dialog, i, coverUrlBean);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(false);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setCoverDialogView(View view, final Dialog dialog, final int i, final CoverUrlBean coverUrlBean) {
        ((TextView) view.findViewById(R.id.delete_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ModifyUserInfoActivity.this.deleteCover(i, coverUrlBean);
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.set_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ModifyUserInfoActivity.this.setMainCover(i, coverUrlBean);
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
    }

    private void cutWithUCrop(String str, boolean z) {
        int i;
        int i2;
        String str2;
        if (z) {
            i2 = DevicesUtil.m3874a(this.mContext);
            i = DevicesUtil.m3873a(this.mContext, 435.0f);
        } else {
            i2 = DevicesUtil.m3874a(this);
            i = DevicesUtil.m3874a(this);
        }
        if (z) {
            str2 = Constant.f21965d;
        } else {
            str2 = Constant.f21964c;
        }
        File file = new File(C6043h.f23064b);
        if (!file.exists()) {
            C6047k.m3851a("res: " + file.mkdir());
        }
        File file2 = new File(str2);
        if (!file2.exists()) {
            C6047k.m3851a("res: " + file2.mkdir());
        }
        if (!z) {
            C6043h.m3865a(str2);
        }
        String str3 = file2.getPath() + File.separator + System.currentTimeMillis() + ".png";
        int i3 = z ? 12 : 15;
        if (!new File(str).exists()) {
            ToastUtil.m3822a(this, (int) R.string.file_not_exist);
        } else {
            UCrop.m398of(Uri.fromFile(new File(str)), Uri.fromFile(new File(str3))).withAspectRatio(i2, i).withMaxResultSize(i2, i).start(this, i3);
        }
    }

    private void uploadCoverFileWithQQ(String str) {
        String str2;
        if (!new File(str).exists()) {
            ToastUtil.m3822a(this, (int) R.string.file_invalidate);
            return;
        }
        if (str.length() < 50) {
            str2 = str.substring(str.length() - 17);
        } else if (str.substring(str.length() - 4).contains("png")) {
            str2 = System.currentTimeMillis() + ".png";
        } else {
            str2 = System.currentTimeMillis() + ".jpg";
        }
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/cover/" + str2, str);
        putObjectRequest.setSign(600L, null, null);
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.15
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success =  " + cosXmlResult.accessUrl);
                String str3 = cosXmlResult.accessUrl;
                if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                    str3 = JPushConstants.HTTPS_PRE + str3;
                }
                ModifyUserInfoActivity.this.uploadToSelfServer(str3);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.upload_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadToSelfServer(final String str) {
        String str2 = "1";
        List<CoverUrlBean> list = this.mCoverUrlBeans;
        if (list != null && list.size() == 0) {
            str2 = "0";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverImg", str);
        hashMap.put("t_first", str2);
        OkHttpUtils.m387e().m380a(ChatApi.f21920cj).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Integer>>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.16
            /* renamed from: a */
            public void onResponse(BaseResponse<Integer> baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.upload_fail);
                    return;
                }
                CoverUrlBean coverUrlBean = new CoverUrlBean();
                coverUrlBean.t_img_url = str;
                coverUrlBean.t_id = baseResponse.m_object.intValue();
                ModifyUserInfoActivity.this.mCoverUrlBeans.add(coverUrlBean);
                ModifyUserInfoActivity modifyUserInfoActivity = ModifyUserInfoActivity.this;
                modifyUserInfoActivity.setThumbImage(modifyUserInfoActivity.mCoverUrlBeans);
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.upload_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThumbImage(List<CoverUrlBean> list) {
        ImageView imageView;
        if (list != null && list.size() > 0) {
            this.mGridLayoutManager.m22809a(list.size());
            if (list.size() >= 4 && (imageView = this.mUploadIv) != null) {
                imageView.setVisibility(8);
            }
        }
        this.mCoverAdapter.m4852a(list);
        RecyclerView recyclerView = this.mEvidenceRv;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteCover(final int i, CoverUrlBean coverUrlBean) {
        if (coverUrlBean.t_first == 0) {
            ToastUtil.m3822a(this, (int) R.string.can_not_delete_main);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverImgId", String.valueOf(coverUrlBean.t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21921ck).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.17
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.delete_fail);
                } else if (ModifyUserInfoActivity.this.mCoverUrlBeans != null && ModifyUserInfoActivity.this.mCoverUrlBeans.size() > i) {
                    ModifyUserInfoActivity.this.mCoverUrlBeans.remove(i);
                    ModifyUserInfoActivity modifyUserInfoActivity = ModifyUserInfoActivity.this;
                    modifyUserInfoActivity.setThumbImage(modifyUserInfoActivity.mCoverUrlBeans);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.delete_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMainCover(final int i, CoverUrlBean coverUrlBean) {
        if (coverUrlBean.t_first == 0) {
            ToastUtil.m3822a(this, (int) R.string.already_main);
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverImgId", String.valueOf(coverUrlBean.t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21922cl).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.18
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i2) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.delete_fail);
                } else if (ModifyUserInfoActivity.this.mCoverUrlBeans != null && ModifyUserInfoActivity.this.mCoverUrlBeans.size() > i) {
                    for (int i3 = 0; i3 < ModifyUserInfoActivity.this.mCoverUrlBeans.size(); i3++) {
                        if (i3 == i) {
                            ((CoverUrlBean) ModifyUserInfoActivity.this.mCoverUrlBeans.get(i3)).t_first = 0;
                        } else {
                            ((CoverUrlBean) ModifyUserInfoActivity.this.mCoverUrlBeans.get(i3)).t_first = 1;
                        }
                    }
                    ModifyUserInfoActivity.this.mCoverAdapter.m4852a(ModifyUserInfoActivity.this.mCoverUrlBeans);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                super.onError(eVar, exc, i2);
                ToastUtil.m3822a(ModifyUserInfoActivity.this, (int) R.string.set_new_password_fail);
            }
        });
    }

    private void controlKeyboardLayout() {
        LinearLayout linearLayout = this.mScrollView;
        if (linearLayout != null) {
            linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.wasai.apk.activity.ModifyUserInfoActivity.19
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    Rect rect = new Rect();
                    if (ModifyUserInfoActivity.this.mScrollView != null) {
                        ModifyUserInfoActivity.this.mScrollView.getWindowVisibleDisplayFrame(rect);
                        if (ModifyUserInfoActivity.this.mScrollView.getRootView().getHeight() - rect.bottom > 200) {
                            ModifyUserInfoActivity.this.mScrollView.scrollTo(0, 150);
                        } else {
                            ModifyUserInfoActivity.this.mScrollView.scrollTo(0, 0);
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21965d);
        C6043h.m3865a(Constant.f21964c);
    }
}
