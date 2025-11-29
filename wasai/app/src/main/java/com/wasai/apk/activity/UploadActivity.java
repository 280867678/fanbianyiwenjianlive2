package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Point;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.bumptech.glide.Glide;
import com.tencent.open.SocialConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.dialog.ChoosePriceDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.VideoFileUtils;
import com.wasai.apk.p436j.VideoFrame;
import com.wasai.apk.p436j.p438b.FileUploadManager;
import com.wasai.apk.p436j.p438b.UploadTask;
import com.wasai.apk.view.MyProcessView;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class UploadActivity extends BaseActivity {
    private UploadTask imgTask;
    @BindView
    View mChargeRl;
    @BindView
    TextView mMoneyTv;
    @BindView
    MyProcessView mProcessPv;
    @BindView
    EditText mTitleEt;
    private int mType;
    @BindView
    ImageView mUploadIv;
    @BindView
    TextView mVideoDoneTv;
    private boolean onlyOneType;
    private UploadTask videoCoverPictureTask;
    private UploadTask videoTask;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_upload_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.upload_album);
        int intExtra = getIntent().getIntExtra("type", -1);
        this.onlyOneType = intExtra >= 0;
        if (this.onlyOneType) {
            this.mType = intExtra;
        }
        if (AppManager.m4489h().m4491f().isWomenActor()) {
            this.mChargeRl.setVisibility(0);
        } else {
            this.mChargeRl.setVisibility(8);
        }
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.charge_rl) {
            if (id == R.id.left_fl) {
                finish();
            } else if (id != R.id.submit_tv) {
                if (id == R.id.upload_iv) {
                    if (!this.onlyOneType) {
                        showSelectDialog();
                    } else if (this.mType == 0) {
                        ImageHelper.m4402b(this, 2);
                    } else {
                        ImageHelper.m4400c(this, 5);
                    }
                }
            } else if (this.videoTask == null && this.imgTask == null) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_file);
            } else if (isVideo()) {
                uploadVideo();
            } else {
                uploadPicture();
            }
        } else if (this.videoTask == null && this.imgTask == null) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_choose_file);
        } else {
            new ChoosePriceDialog(this, isVideo()) { // from class: com.wasai.apk.activity.UploadActivity.1
                @Override // com.wasai.apk.dialog.ChoosePriceDialog
                /* renamed from: a */
                public void mo4269a(String str) {
                    UploadActivity.this.mMoneyTv.setText(str);
                }
            }.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 5 || i == 2) {
            if (i == 5 && i2 == -1) {
                this.mType = 1;
                dealVideoFile(Matisse.obtainResult(intent));
            } else if (i == 2 && i2 == -1) {
                this.mType = 0;
                dealImageFile(Matisse.obtainResult(intent));
            }
            this.mProcessPv.setVisibility(8);
            this.mVideoDoneTv.setVisibility(8);
        }
    }

    private void dealVideoFile(List<Uri> list) {
        if (list != null && list.size() > 0) {
            try {
                final String a = VideoFileUtils.m3811a(this, list.get(0));
                if (!TextUtils.isEmpty(a)) {
                    File file = new File(a);
                    if (!file.exists()) {
                        ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_not_exist);
                    } else if (!C6043h.m3866a(file)) {
                        ToastUtil.m3822a(getApplicationContext(), (int) R.string.file_too_big);
                    } else {
                        new VideoFrame(a) { // from class: com.wasai.apk.activity.UploadActivity.2
                            @Override // com.wasai.apk.p436j.VideoFrame
                            /* renamed from: a */
                            public void mo3801a(File file2) {
                                super.mo3801a(file2);
                                if (this.f23077c) {
                                    UploadActivity.this.videoCoverPictureTask = new UploadTask();
                                    UploadActivity.this.videoCoverPictureTask.f23054g = file2.getAbsolutePath();
                                    UploadActivity.this.videoTask = new UploadTask(true);
                                    UploadActivity.this.videoTask.f23054g = a;
                                    UploadActivity.this.videoTask.m3903b(new OnCommonListener<Integer>() { // from class: com.wasai.apk.activity.UploadActivity.2.1
                                        /* renamed from: a  reason: avoid collision after fix types in other method */
                                        public void mo3663a(Integer num) {
                                            UploadActivity.this.mProcessPv.setVisibility(0);
                                            UploadActivity.this.mProcessPv.setProcess(num.intValue());
                                        }
                                    });
                                    UploadActivity.this.videoTask.m3904a(new OnCommonListener<UploadTask>() { // from class: com.wasai.apk.activity.UploadActivity.2.2
                                        /* renamed from: a  reason: avoid collision after fix types in other method */
                                        public void mo3663a(UploadTask cVar) {
                                            int i = 8;
                                            UploadActivity.this.mProcessPv.setVisibility(8);
                                            TextView textView = UploadActivity.this.mVideoDoneTv;
                                            if (cVar.m3906a()) {
                                                i = 0;
                                            }
                                            textView.setVisibility(i);
                                        }
                                    });
                                    Glide.m11475a(UploadActivity.this.mUploadIv).m11136a(file2).m11379g().m11385c(UploadActivity.this.mUploadIv.getWidth(), UploadActivity.this.mUploadIv.getHeight()).m11167a(UploadActivity.this.mUploadIv);
                                    return;
                                }
                                ToastUtil.m3820a("获取图片封面失败，请尝试重新选择视频");
                            }
                        }.m3800b();
                    }
                } else {
                    ToastUtil.m3822a(getApplicationContext(), (int) R.string.upload_fail);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void dealImageFile(List<Uri> list) {
        if (list != null && list.size() > 0) {
            try {
                String a = C6043h.m3870a(this, list.get(0));
                if (!TextUtils.isEmpty(a)) {
                    this.imgTask = new UploadTask();
                    this.imgTask.f23054g = a;
                    Glide.m11475a(this.mUploadIv).m11132a(a).m11379g().m11385c(this.mUploadIv.getWidth(), this.mUploadIv.getHeight()).m11167a(this.mUploadIv);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean isVideo() {
        return 1 == this.mType;
    }

    private void showSelectDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_select_video_image_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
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

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.UploadActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.album_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.UploadActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ImageHelper.m4402b(UploadActivity.this, 2);
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.take_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.UploadActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ImageHelper.m4400c(UploadActivity.this, 5);
                dialog.dismiss();
            }
        });
    }

    private void uploadVideo() {
        if (this.videoTask != null) {
            showLoadingDialog();
            FileUploadManager.m3920a(Arrays.asList(this.videoTask, this.videoCoverPictureTask), new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.UploadActivity.6
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Boolean bool) {
                    if (bool.booleanValue()) {
                        UploadActivity.this.addMyPhotoAlbum();
                    } else {
                        UploadActivity.this.dismissLoadingDialog();
                    }
                }
            });
            return;
        }
        ToastUtil.m3820a("请选择视频上传");
    }

    private void uploadPicture() {
        if (this.imgTask != null) {
            showLoadingDialog();
            FileUploadManager.m3920a(Arrays.asList(this.imgTask), new OnCommonListener<Boolean>() { // from class: com.wasai.apk.activity.UploadActivity.7
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Boolean bool) {
                    if (bool.booleanValue()) {
                        UploadActivity.this.addMyPhotoAlbum();
                    } else {
                        UploadActivity.this.dismissLoadingDialog();
                    }
                }
            });
            return;
        }
        ToastUtil.m3820a("请选择图片上传");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addMyPhotoAlbum() {
        String trim = this.mTitleEt.getText().toString().trim();
        String trim2 = this.mMoneyTv.getText().toString().trim();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("t_title", trim);
        hashMap.put("type", Integer.valueOf(this.mType));
        hashMap.put("gold", trim2);
        if (isVideo()) {
            hashMap.put("video_img", this.videoCoverPictureTask.f23049b);
            hashMap.put(SocialConstants.PARAM_URL, this.videoTask.f23049b);
            hashMap.put("fileId", this.videoTask.f23048a);
        } else {
            hashMap.put(SocialConstants.PARAM_URL, this.imgTask.f23049b);
        }
        OkHttpUtils.m387e().m380a(ChatApi.f21758G).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.UploadActivity.8
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                UploadActivity.this.dismissLoadingDialog();
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(UploadActivity.this.getApplicationContext(), (int) R.string.upload_fail);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(UploadActivity.this.getResources().getString(R.string.success_str))) {
                    UploadActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.UploadActivity.8.1
                        @Override // java.lang.Runnable
                        public void run() {
                            UploadActivity.this.finish();
                        }
                    }, 100L);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                UploadActivity.this.dismissLoadingDialog();
                ToastUtil.m3822a(UploadActivity.this.getApplicationContext(), (int) R.string.upload_fail);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21962a);
    }
}
