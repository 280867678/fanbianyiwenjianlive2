package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.app.FragmentActivity;
import android.support.p025v4.content.ContextCompat;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jiguang.android.BuildConfig;
import cn.jpush.android.local.JPushConstants;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.p237e.p238a.SimpleTarget;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONObject;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.p409mm.opensdk.constants.ConstantsAPI;
import com.tencent.qcloud.core.http.HttpConstants;
import com.tencent.qcloud.tim.uikit.modules.chat.layout.message.ImCustomMessage;
import com.tencent.qcloud.tim.uikit.modules.message.MessageInfo;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveLocalBean;
import com.wasai.apk.bean.PostFileBean;
import com.wasai.apk.bean.VideoRetrieverBean;
import com.wasai.apk.layoutmanager.PickerLayoutManager;
import com.wasai.apk.p426a.PostActiveRecyclerAdapter;
import com.wasai.apk.p426a.SetChargeRecyclerAdapter;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p431f.OnFileUploadListener;
import com.wasai.apk.p431f.OnLuCompressListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p433h.QServiceCfg;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.DialogUtil;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VideoFileUtils;
import com.wasai.apk.p439k.TXUGCPublish;
import com.wasai.apk.p439k.TXUGCPublishTypeDef;
import com.wasai.apk.view.MyProcessView;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import com.zhy.p455a.p456a.p458b.StringCallback;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class PostActiveActivity extends BaseActivity {
    private PostActiveRecyclerAdapter mAdapter;
    @BindView
    EditText mContentEt;
    @BindView
    RecyclerView mContentRv;
    private Dialog mDialogLoading;
    @BindView
    MyProcessView mProcessPv;
    private QServiceCfg mQServiceCfg;
    @BindView
    FrameLayout mUploadFl;
    @BindView
    TextView mVideoChargeTv;
    @BindView
    TextView mVideoDoneTv;
    @BindView
    FrameLayout mVideoFl;
    @BindView
    ImageView mVideoIv;
    @BindView
    ImageView mWhereIv;
    @BindView
    TextView mWhereTv;
    private List<ActiveLocalBean> mLocalBeans = new ArrayList();
    private final int REQUEST_ALBUM_IMAGE_VIDEO = 256;
    private final int REQUEST_ALBUM_IMAGE = MessageInfo.MSG_STATUS_READ;
    private String mSelectedLocalVideoThumbPath = "";
    private String mVideoFileId = "";
    private String mVideoFileUrl = "";
    private String mVideoTime = "";
    private final int VIDEO = 0;
    private final int PICTURE = 1;
    private String[] mVideoStrs = new String[0];
    private String[] mPictureStrs = new String[0];
    private String mSelectContent = "";
    private int mPostType = 1;
    private final int CAMERA_REQUEST_CODE = BuildConfig.VERSION_CODE;
    private final int REQUEST_SELECT_POSITION = 384;
    private TXUGCPublish mVideoPublish = null;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_post_active_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        initTitle();
        initRecycler();
        getAnchorVideoCost();
        getPrivatePhotoMoney();
        dealPassUri();
        this.mDialogLoading = DialogUtil.m3871a(this);
    }

    private void dealPassUri() {
        int intExtra = getIntent().getIntExtra("post_from", 0);
        int intExtra2 = getIntent().getIntExtra("pass_type", 17);
        if (intExtra == 1) {
            if (intExtra2 == 17) {
                String stringExtra = getIntent().getStringExtra("post_image_path");
                C6047k.m3851a("传递过来的图片Path: " + stringExtra);
                if (!TextUtils.isEmpty(stringExtra)) {
                    this.mPostType = 1;
                    compressImageWithLuBan(stringExtra);
                }
            } else if (intExtra2 == 18) {
                String stringExtra2 = getIntent().getStringExtra("post_video_url");
                if (!TextUtils.isEmpty(stringExtra2)) {
                    this.mPostType = 0;
                    dealShootVideoFile(stringExtra2);
                }
            }
        } else if (intExtra == 2) {
            String stringExtra3 = getIntent().getStringExtra("post_file_uri");
            Uri parse = Uri.parse(stringExtra3);
            if (intExtra2 == 17) {
                C6047k.m3851a("传递过来的Uri: " + stringExtra3);
                if (parse != null) {
                    this.mPostType = 1;
                    dealImageFile(parse);
                }
            } else if (intExtra2 == 18 && parse != null) {
                this.mPostType = 0;
                dealVideoFile(parse);
            }
        }
    }

    private void initTitle() {
        setTitle(R.string.post_active);
        setRightText(R.string.post);
        this.mRightTv.setTextColor(getResources().getColor(R.color.white));
        this.mRightTv.setBackgroundResource(R.drawable.shape_post_text_back);
        this.mRightTv.setGravity(17);
        ((RelativeLayout.LayoutParams) this.mRightTv.getLayoutParams()).rightMargin = DevicesUtil.m3873a(getApplicationContext(), 15.0f);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
    }

    private void initRecycler() {
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getApplicationContext(), 3);
        this.mContentRv.setNestedScrollingEnabled(false);
        this.mContentRv.setLayoutManager(gridLayoutManager);
        this.mAdapter = new PostActiveRecyclerAdapter(this);
        this.mContentRv.setAdapter(this.mAdapter);
        this.mAdapter.m4988a(new PostActiveRecyclerAdapter.AbstractC4647b() { // from class: com.wasai.apk.activity.PostActiveActivity.1
            @Override // com.wasai.apk.p426a.PostActiveRecyclerAdapter.AbstractC4647b
            /* renamed from: a */
            public void mo4685a(int i) {
                PostActiveActivity.this.showChooseDialog();
            }

            @Override // com.wasai.apk.p426a.PostActiveRecyclerAdapter.AbstractC4647b
            /* renamed from: a */
            public void mo4684a(ActiveLocalBean activeLocalBean, int i) {
                if (activeLocalBean != null) {
                    try {
                        if (TextUtils.isEmpty(activeLocalBean.localPath)) {
                            return;
                        }
                        if (new File(activeLocalBean.localPath).delete()) {
                            int size = PostActiveActivity.this.mLocalBeans.size();
                            if (size < 9 || TextUtils.isEmpty(((ActiveLocalBean) PostActiveActivity.this.mLocalBeans.get(size - 1)).localPath)) {
                                PostActiveActivity.this.mLocalBeans.remove(i);
                            } else {
                                PostActiveActivity.this.mLocalBeans.remove(i);
                                PostActiveActivity.this.mLocalBeans.add(new ActiveLocalBean());
                            }
                            PostActiveActivity.this.mAdapter.m4986a(PostActiveActivity.this.mLocalBeans);
                            return;
                        }
                        ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.delete_fail);
                    } catch (Exception e) {
                        e.printStackTrace();
                        ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.delete_fail);
                    }
                }
            }

            @Override // com.wasai.apk.p426a.PostActiveRecyclerAdapter.AbstractC4647b
            /* renamed from: b */
            public void mo4683b(ActiveLocalBean activeLocalBean, int i) {
                PostActiveActivity.this.showChargeOptionDialog(1, i);
            }
        });
        this.mLocalBeans.add(new ActiveLocalBean());
        this.mAdapter.m4986a(this.mLocalBeans);
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.right_text) {
            postActive();
        } else if (id == R.id.video_charge_tv) {
            showChargeOptionDialog(0, 0);
        } else if (id == R.id.video_delete_iv) {
            this.mContentRv.setVisibility(0);
            this.mVideoFl.setVisibility(8);
            this.mSelectedLocalVideoThumbPath = "";
            this.mVideoChargeTv.setText(getResources().getString(R.string.free_one));
            this.mVideoFileId = "";
            this.mVideoFileUrl = "";
            this.mVideoTime = "";
        } else if (id == R.id.where_ll) {
            startActivityForResult(new Intent(getApplicationContext(), SelectPositionActivity.class), 384);
        }
    }

    private void postActive() {
        String trim = this.mContentEt.getText().toString().trim();
        if (this.mLocalBeans.size() != 1 || !TextUtils.isEmpty(this.mSelectedLocalVideoThumbPath) || !TextUtils.isEmpty(trim)) {
            showLoadingDialog();
            if (this.mPostType != 0) {
                List<ActiveLocalBean> list = this.mLocalBeans;
                if (list == null || list.size() <= 1) {
                    addToOurActive(null);
                } else {
                    uploadImageFileWithQQ(0, new OnFileUploadListener() { // from class: com.wasai.apk.activity.PostActiveActivity.10
                        @Override // com.wasai.apk.p431f.OnFileUploadListener
                        /* renamed from: a */
                        public void mo4182a() {
                            ArrayList arrayList = new ArrayList();
                            for (ActiveLocalBean activeLocalBean : PostActiveActivity.this.mLocalBeans) {
                                if (!TextUtils.isEmpty(activeLocalBean.imageUrl)) {
                                    int i = activeLocalBean.gold;
                                    PostFileBean postFileBean = new PostFileBean();
                                    postFileBean.fileType = 0;
                                    postFileBean.fileUrl = activeLocalBean.imageUrl;
                                    postFileBean.gold = i;
                                    if (i > 0) {
                                        postFileBean.t_is_private = 1;
                                    }
                                    arrayList.add(postFileBean);
                                }
                            }
                            PostActiveActivity.this.addToOurActive(arrayList);
                        }
                    });
                }
            } else if (!TextUtils.isEmpty(this.mSelectedLocalVideoThumbPath)) {
                uploadVideoCoverFileWithQQ(this.mSelectedLocalVideoThumbPath);
            }
        } else {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.set_content);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadImageFileWithQQ(final int i, final OnFileUploadListener bVar) {
        String str;
        String str2 = this.mLocalBeans.get(i).localPath;
        if (TextUtils.isEmpty(str2)) {
            bVar.mo4182a();
        } else if (!new File(str2).exists()) {
            uploadImageFileWithQQ(i + 1, bVar);
        } else {
            if (str2.length() < 50) {
                str = str2.substring(str2.length() - 17, str2.length());
            } else if (str2.substring(str2.length() - 4, str2.length()).contains("png")) {
                str = System.currentTimeMillis() + ".png";
            } else {
                str = System.currentTimeMillis() + ".jpg";
            }
            runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.11
                @Override // java.lang.Runnable
                public void run() {
                    PostActiveActivity.this.mDialogLoading.show();
                }
            });
            PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/active/" + str, str2);
            putObjectRequest.setSign(600L, null, null);
            this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.PostActiveActivity.12
                @Override // com.tencent.cos.xml.listener.CosXmlResultListener
                public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                    C6047k.m3851a("腾讯云动态success =  " + cosXmlResult.accessUrl);
                    String str3 = cosXmlResult.accessUrl;
                    if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                        str3 = JPushConstants.HTTPS_PRE + str3;
                    }
                    if (PostActiveActivity.this.mLocalBeans != null) {
                        if (PostActiveActivity.this.mLocalBeans.size() >= i + 1) {
                            ((ActiveLocalBean) PostActiveActivity.this.mLocalBeans.get(i)).imageUrl = str3;
                        }
                        if (PostActiveActivity.this.mLocalBeans.size() <= i + 1 || TextUtils.isEmpty(((ActiveLocalBean) PostActiveActivity.this.mLocalBeans.get(i + 1)).localPath)) {
                            bVar.mo4182a();
                        } else {
                            PostActiveActivity.this.uploadImageFileWithQQ(i + 1, bVar);
                        }
                    }
                    PostActiveActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.12.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (PostActiveActivity.this.mDialogLoading != null && PostActiveActivity.this.mDialogLoading.isShowing()) {
                                    PostActiveActivity.this.mDialogLoading.dismiss();
                                }
                            } catch (Exception unused) {
                            }
                        }
                    });
                }

                @Override // com.tencent.cos.xml.listener.CosXmlResultListener
                public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                    String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                    C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                    PostActiveActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.12.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (PostActiveActivity.this.mDialogLoading != null && PostActiveActivity.this.mDialogLoading.isShowing()) {
                                PostActiveActivity.this.mDialogLoading.dismiss();
                            }
                        }
                    });
                }
            });
        }
    }

    private void uploadVideoCoverFileWithQQ(String str) {
        String str2;
        if (str.length() < 50) {
            str2 = str.substring(str.length() - 17, str.length());
        } else if (str.substring(str.length() - 4, str.length()).contains("png")) {
            str2 = System.currentTimeMillis() + ".png";
        } else {
            str2 = System.currentTimeMillis() + ".jpg";
        }
        this.mDialogLoading.show();
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/active/" + str2, str);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.PostActiveActivity.13
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.PostActiveActivity.14
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success =  " + cosXmlResult.accessUrl);
                String str3 = cosXmlResult.accessUrl;
                if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                    str3 = JPushConstants.HTTPS_PRE + str3;
                }
                PostActiveActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.14.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (PostActiveActivity.this.mDialogLoading != null && PostActiveActivity.this.mDialogLoading.isShowing()) {
                            PostActiveActivity.this.mDialogLoading.dismiss();
                        }
                    }
                });
                int i = 0;
                if (!PostActiveActivity.this.mVideoChargeTv.getText().toString().trim().equals(PostActiveActivity.this.getResources().getString(R.string.free_one))) {
                    i = Integer.parseInt(PostActiveActivity.this.mVideoChargeTv.getText().toString());
                }
                ArrayList arrayList = new ArrayList();
                PostFileBean postFileBean = new PostFileBean();
                postFileBean.fileId = PostActiveActivity.this.mVideoFileId;
                postFileBean.fileType = 1;
                postFileBean.fileUrl = PostActiveActivity.this.mVideoFileUrl;
                postFileBean.gold = i;
                postFileBean.t_video_time = PostActiveActivity.this.mVideoTime;
                if (i > 0) {
                    postFileBean.t_is_private = 1;
                }
                postFileBean.t_cover_img_url = str3;
                arrayList.add(postFileBean);
                PostActiveActivity.this.addToOurActive(arrayList);
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                PostActiveActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.14.2
                    @Override // java.lang.Runnable
                    public void run() {
                        PostActiveActivity.this.dismissLoadingDialog();
                        ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.post_fail);
                        if (PostActiveActivity.this.mDialogLoading != null && PostActiveActivity.this.mDialogLoading.isShowing()) {
                            PostActiveActivity.this.mDialogLoading.dismiss();
                        }
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addToOurActive(List<PostFileBean> list) {
        String trim = this.mContentEt.getText().toString().trim();
        Object obj = "";
        if (list != null && list.size() > 0) {
            obj = JSON.m17435b(list);
        }
        String trim2 = this.mWhereTv.getText().toString().trim();
        if (!TextUtils.isEmpty(trim2) && trim2.equals(getResources().getString(R.string.where))) {
            trim2 = "";
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("content", trim);
        hashMap.put("isVisible", 0);
        hashMap.put("address", trim2);
        hashMap.put("files", obj);
        OkHttpUtils.m387e().m380a(ChatApi.f21832bA).m377a("param", ParamUtil.m3838a(hashMap, false)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.PostActiveActivity.15
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                PostActiveActivity.this.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.post_fail);
                    return;
                }
                ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.post_success);
                PostActiveActivity.this.finish();
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                PostActiveActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.post_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showChooseDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(getApplicationContext()).inflate(R.layout.dialog_choose_image_from_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(17);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.shoot_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                PostActiveActivity.this.jumpToCamera();
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.album_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity.17
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PostActiveActivity.this.mLocalBeans == null || PostActiveActivity.this.mLocalBeans.size() != 1) {
                    ImageHelper.m4402b(PostActiveActivity.this, MessageInfo.MSG_STATUS_READ);
                } else {
                    ImageHelper.m4404a(PostActiveActivity.this, 256);
                }
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpToCamera() {
        if (Build.VERSION.SDK_INT < 23) {
            startActivityForResult(new Intent(getApplicationContext(), CameraActivity.class), BuildConfig.VERSION_CODE);
        } else if (ContextCompat.m24400b(getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && ContextCompat.m24400b(getApplicationContext(), "android.permission.RECORD_AUDIO") == 0 && ContextCompat.m24400b(getApplicationContext(), "android.permission.CAMERA") == 0) {
            startActivityForResult(new Intent(getApplicationContext(), CameraActivity.class), BuildConfig.VERSION_CODE);
        } else {
            ActivityCompat.m24857a(this, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.RECORD_AUDIO", "android.permission.CAMERA"}, 100);
        }
    }

    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        super.onActivityResult(i, i2, intent);
        if (i2 == -1) {
            if (i == 256 || i == 273) {
                List<Uri> obtainResult = Matisse.obtainResult(intent);
                if (obtainResult != null && obtainResult.size() > 0) {
                    C6047k.m3851a("选择的: " + obtainResult.toString());
                    if (checkUri(obtainResult) && (uri = obtainResult.get(0)) != null) {
                        if (i == 273 || !uri.toString().contains(ImCustomMessage.Call_Type_Video)) {
                            this.mPostType = 1;
                            dealImageFile(uri);
                            return;
                        }
                        this.mPostType = 0;
                        dealVideoFile(uri);
                    }
                }
            } else if (i == 384 && intent != null) {
                String stringExtra = intent.getStringExtra("choose_position");
                if (!TextUtils.isEmpty(stringExtra) && !stringExtra.equals(getResources().getString(R.string.not_show))) {
                    this.mWhereTv.setText(stringExtra);
                    this.mWhereTv.setTextColor(getResources().getColor(R.color.main));
                    this.mWhereIv.setSelected(true);
                }
            }
        } else if (i == 278 && intent != null) {
            if (i2 == 101) {
                String stringExtra2 = intent.getStringExtra("imagePath");
                C6047k.m3851a("相机拍照图片:  " + stringExtra2);
                if (!TextUtils.isEmpty(stringExtra2)) {
                    this.mPostType = 1;
                    compressImageWithLuBan(stringExtra2);
                    return;
                }
                ToastUtil.m3822a(this.mContext.getApplicationContext(), (int) R.string.file_invalidate);
            } else if (i2 == 102) {
                String stringExtra3 = intent.getStringExtra("videoUrl");
                C6047k.m3851a("相机录视频Url:  " + stringExtra3);
                if (!TextUtils.isEmpty(stringExtra3)) {
                    this.mPostType = 0;
                    dealShootVideoFile(stringExtra3);
                    return;
                }
                ToastUtil.m3822a(this.mContext.getApplicationContext(), (int) R.string.file_invalidate);
            }
        }
    }

    private boolean checkUri(List<Uri> list) {
        if (checkUriFileExist(list.get(0))) {
            return true;
        }
        ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_invalidate);
        return false;
    }

    private boolean checkUriFileExist(Uri uri) {
        if (uri != null) {
            String a = C6043h.m3870a(this, uri);
            if (!TextUtils.isEmpty(a)) {
                if (new File(a).exists()) {
                    return true;
                }
                C6047k.m3851a("文件不存在: " + uri.toString());
                return false;
            }
        }
        return false;
    }

    private void dealShootVideoFile(String str) {
        File file = new File(str);
        if (!file.exists()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
            return;
        }
        C6047k.m3851a("视频大小: " + ((file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
        if ((file.length() / 1024.0d) / 1024.0d > 50.0d) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_too_big);
            return;
        }
        new AsyncTaskC5178a(this, str).execute(new Integer[0]);
        getSign(str);
    }

    private void dealVideoFile(Uri uri) {
        try {
            String a = VideoFileUtils.m3811a(this, uri);
            if (!TextUtils.isEmpty(a)) {
                File file = new File(a);
                C6047k.m3851a("视频大小: " + ((file.length() / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS) / ConstantsAPI.AppSupportContentFlag.MMAPP_SUPPORT_XLS));
                if ((file.length() / 1024.0d) / 1024.0d > 50.0d) {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_too_big);
                    return;
                }
                showLoadingDialog();
                new AsyncTaskC5178a(this, a).execute(new Integer[0]);
                getSign(a);
                return;
            }
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.upload_fail);
            dismissLoadingDialog();
        } catch (Exception e) {
            e.printStackTrace();
            dismissLoadingDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.PostActiveActivity$a */
    /* loaded from: classes2.dex */
    public static class AsyncTaskC5178a extends AsyncTask<Integer, Void, Bitmap> {

        /* renamed from: a */
        private WeakReference<PostActiveActivity> f20926a;

        /* renamed from: b */
        private String f20927b;

        AsyncTaskC5178a(PostActiveActivity postActiveActivity, String str) {
            this.f20926a = new WeakReference<>(postActiveActivity);
            this.f20927b = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Bitmap doInBackground(Integer... numArr) {
            final PostActiveActivity postActiveActivity = this.f20926a.get();
            if (postActiveActivity != null) {
                try {
                    final int a = (int) (DevicesUtil.m3874a(postActiveActivity) * 0.75d);
                    final int b = (int) (DevicesUtil.m3872b(postActiveActivity) * 0.75d);
                    VideoRetrieverBean b2 = VideoFileUtils.m3804b(this.f20927b);
                    Bitmap bitmap = b2.bitmap;
                    Bitmap a2 = VideoFileUtils.m3807a(this.f20927b, DevicesUtil.m3873a(postActiveActivity, 100.0f), DevicesUtil.m3873a(postActiveActivity, 100.0f), 3);
                    File file = new File(C6043h.f23064b);
                    if (!file.exists() && !file.mkdir()) {
                        return null;
                    }
                    File file2 = new File(Constant.f21969h);
                    if (file2.exists()) {
                        C6043h.m3865a(Constant.f21969h);
                    } else if (!file2.mkdir()) {
                        return null;
                    }
                    postActiveActivity.mVideoTime = b2.videoDuration;
                    postActiveActivity.mSelectedLocalVideoThumbPath = Constant.f21969h + System.currentTimeMillis() + ".png";
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    final byte[] byteArray = byteArrayOutputStream.toByteArray();
                    postActiveActivity.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.a.1
                        @Override // java.lang.Runnable
                        public void run() {
                            Glide.m11477a((FragmentActivity) postActiveActivity).m11127f().m11152a(byteArray).m11385c(a, b).m11379g().m11166a((RequestBuilder) new SimpleTarget<Bitmap>() { // from class: com.wasai.apk.activity.PostActiveActivity.a.1.1
                                @Override // com.bumptech.glide.p237e.p238a.Target
                                /* renamed from: a */
                                public /* bridge */ /* synthetic */ void mo3930a(Object obj, AbstractC2705d dVar) {
                                    m4676a((Bitmap) obj, (AbstractC2705d<? super Bitmap>) dVar);
                                }

                                /* renamed from: a */
                                public void m4676a(Bitmap bitmap2, AbstractC2705d<? super Bitmap> dVar) {
                                    C6041c.m3889a(bitmap2, postActiveActivity.mSelectedLocalVideoThumbPath);
                                }
                            });
                        }
                    });
                    return a2;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Bitmap bitmap) {
            PostActiveActivity postActiveActivity = this.f20926a.get();
            if (postActiveActivity != null && bitmap != null) {
                postActiveActivity.mVideoFl.setVisibility(0);
                postActiveActivity.mContentRv.setVisibility(8);
                postActiveActivity.mVideoIv.setImageBitmap(bitmap);
                postActiveActivity.dismissLoadingDialog();
            }
        }
    }

    private void getSign(final String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21757F).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new StringCallback() { // from class: com.wasai.apk.activity.PostActiveActivity.2
            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.upload_fail);
            }

            /* renamed from: a */
            public void onResponse(String str2, int i) {
                if (!TextUtils.isEmpty(str2)) {
                    JSONObject b = JSON.m17434b(str2);
                    if (b.m16961f("m_istatus").intValue() == 1) {
                        String h = b.m16959h("m_object");
                        if (!TextUtils.isEmpty(h)) {
                            PostActiveActivity.this.beginUpload(h, str);
                        } else {
                            ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.upload_fail);
                        }
                    } else {
                        ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.upload_fail);
                    }
                } else {
                    ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.upload_fail);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void beginUpload(String str, String str2) {
        this.mUploadFl.setVisibility(0);
        this.mProcessPv.setVisibility(0);
        if (this.mVideoPublish == null) {
            this.mVideoPublish = new TXUGCPublish(getApplicationContext(), "carol_android");
            this.mVideoPublish.m3788a(new TXUGCPublishTypeDef.AbstractC6075a() { // from class: com.wasai.apk.activity.PostActiveActivity.3
                @Override // com.wasai.apk.p439k.TXUGCPublishTypeDef.AbstractC6075a
                /* renamed from: a */
                public void mo3693a(long j, long j2) {
                    PostActiveActivity.this.mProcessPv.setProcess((int) ((j * 100) / j2));
                }

                @Override // com.wasai.apk.p439k.TXUGCPublishTypeDef.AbstractC6075a
                /* renamed from: a */
                public void mo3692a(TXUGCPublishTypeDef.C6077c cVar) {
                    if (cVar.f23222a == 0) {
                        PostActiveActivity.this.mVideoDoneTv.setVisibility(0);
                        PostActiveActivity.this.mProcessPv.setVisibility(4);
                        C6047k.m3851a("视频文件id: " + cVar.f23224c);
                        C6047k.m3851a("视频文件url: " + cVar.f23225d);
                        PostActiveActivity.this.mVideoFileId = cVar.f23224c;
                        PostActiveActivity.this.mVideoFileUrl = cVar.f23225d;
                        return;
                    }
                    PostActiveActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.PostActiveActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.upload_fail);
                        }
                    });
                }
            });
        }
        TXUGCPublishTypeDef.C6076b bVar = new TXUGCPublishTypeDef.C6076b();
        bVar.f23216a = str;
        bVar.f23217b = str2;
        int a = this.mVideoPublish.m3787a(bVar);
        if (a != 0) {
            C6047k.m3851a("发布失败，错误码：" + a);
        }
    }

    private void dealImageFile(Uri uri) {
        try {
            String a = C6043h.m3870a(this, uri);
            if (!TextUtils.isEmpty(a)) {
                compressImageWithLuBan(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void compressImageWithLuBan(String str) {
        ImageHelper.m4401b(getApplicationContext(), str, Constant.f21970i, new OnLuCompressListener() { // from class: com.wasai.apk.activity.PostActiveActivity.4
            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3909a() {
                PostActiveActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3908a(File file) {
                if (!TextUtils.isEmpty(file.getAbsolutePath())) {
                    ActiveLocalBean activeLocalBean = new ActiveLocalBean();
                    activeLocalBean.type = 0;
                    activeLocalBean.localPath = file.getAbsolutePath();
                    if (PostActiveActivity.this.mLocalBeans != null && PostActiveActivity.this.mLocalBeans.size() > 0) {
                        int size = PostActiveActivity.this.mLocalBeans.size();
                        if (size >= 9) {
                            PostActiveActivity.this.mLocalBeans.remove(size - 1);
                        }
                        PostActiveActivity.this.mLocalBeans.add(size - 1, activeLocalBean);
                        PostActiveActivity.this.mAdapter.m4986a(PostActiveActivity.this.mLocalBeans);
                    }
                }
                PostActiveActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3907a(Throwable th) {
                ToastUtil.m3822a(PostActiveActivity.this.getApplicationContext(), (int) R.string.choose_picture_failed);
                PostActiveActivity.this.dismissLoadingDialog();
            }
        });
    }

    private void getAnchorVideoCost() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21873bp).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.activity.PostActiveActivity.5
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    String str = baseResponse.m_object;
                    if (!TextUtils.isEmpty(str)) {
                        PostActiveActivity.this.mVideoStrs = str.split(",");
                    }
                }
            }
        });
    }

    private void getPrivatePhotoMoney() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        OkHttpUtils.m387e().m380a(ChatApi.f21874bq).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.activity.PostActiveActivity.6
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1) {
                    String str = baseResponse.m_object;
                    if (!TextUtils.isEmpty(str)) {
                        PostActiveActivity.this.mPictureStrs = str.split(",");
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showChargeOptionDialog(int i, int i2) {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_set_charge_layout, (ViewGroup) null);
        setDialogView(inflate, dialog, i, i2);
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

    private void setDialogView(View view, final Dialog dialog, final int i, final int i2) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.title_tv);
        final ArrayList arrayList = new ArrayList();
        switch (i) {
            case 0:
                textView.setText(getResources().getString(R.string.private_video) + getResources().getString(R.string.gold_des));
                arrayList.addAll(Arrays.asList(this.mVideoStrs));
                break;
            case 1:
                textView.setText(getResources().getString(R.string.private_image) + getResources().getString(R.string.gold_des));
                arrayList.addAll(Arrays.asList(this.mPictureStrs));
                break;
        }
        SetChargeRecyclerAdapter atVar = new SetChargeRecyclerAdapter(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.content_rv);
        PickerLayoutManager pickerLayoutManager = new PickerLayoutManager(getApplicationContext(), recyclerView, 1, false, 5, 0.4f, true);
        recyclerView.setLayoutManager(pickerLayoutManager);
        recyclerView.setAdapter(atVar);
        atVar.m4957a(arrayList);
        pickerLayoutManager.m3690a(new PickerLayoutManager.AbstractC6078a() { // from class: com.wasai.apk.activity.PostActiveActivity.8
            @Override // com.wasai.apk.layoutmanager.PickerLayoutManager.AbstractC6078a
            /* renamed from: a */
            public void mo3688a(View view2, int i3) {
                C6047k.m3851a("位置: " + i3);
                if (i3 < arrayList.size()) {
                    PostActiveActivity.this.mSelectContent = (String) arrayList.get(i3);
                }
            }
        });
        ((TextView) view.findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.PostActiveActivity.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                try {
                    switch (i) {
                        case 0:
                            if (TextUtils.isEmpty(PostActiveActivity.this.mSelectContent)) {
                                PostActiveActivity.this.mSelectContent = PostActiveActivity.this.mVideoStrs[0];
                            }
                            PostActiveActivity.this.mVideoChargeTv.setText(PostActiveActivity.this.mSelectContent);
                            PostActiveActivity.this.mSelectContent = "";
                            break;
                        case 1:
                            if (TextUtils.isEmpty(PostActiveActivity.this.mSelectContent)) {
                                PostActiveActivity.this.mSelectContent = PostActiveActivity.this.mPictureStrs[0];
                            }
                            if (PostActiveActivity.this.mLocalBeans != null && PostActiveActivity.this.mLocalBeans.size() > i2 + 1) {
                                ((ActiveLocalBean) PostActiveActivity.this.mLocalBeans.get(i2)).gold = Integer.parseInt(PostActiveActivity.this.mSelectContent);
                                PostActiveActivity.this.mAdapter.m4986a(PostActiveActivity.this.mLocalBeans);
                            }
                            PostActiveActivity.this.mSelectContent = "";
                            break;
                    }
                } catch (Exception unused) {
                    PostActiveActivity.this.mSelectContent = "";
                }
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            C6043h.m3865a(Constant.f21969h);
            C6043h.m3865a(Constant.f21970i);
            C6043h.m3865a(Environment.getExternalStorageDirectory().getPath() + File.separator + "JCamera");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
