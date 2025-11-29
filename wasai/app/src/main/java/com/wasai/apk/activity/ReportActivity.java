package com.wasai.apk.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.support.p036v7.widget.LinearLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import cn.jpush.android.local.JPushConstants;
import com.tencent.cos.xml.exception.CosXmlClientException;
import com.tencent.cos.xml.exception.CosXmlServiceException;
import com.tencent.cos.xml.listener.CosXmlProgressListener;
import com.tencent.cos.xml.listener.CosXmlResultListener;
import com.tencent.cos.xml.model.CosXmlRequest;
import com.tencent.cos.xml.model.CosXmlResult;
import com.tencent.cos.xml.model.object.PutObjectRequest;
import com.tencent.open.SocialConstants;
import com.tencent.qcloud.core.http.HttpConstants;
import com.wasai.apk.R;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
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
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.view.recycle.AbsRecycleAdapter;
import com.wasai.apk.view.recycle.ViewHolder;
import com.zhihu.matisse.Matisse;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import p054c.Call;

/* loaded from: classes2.dex */
public class ReportActivity extends BaseActivity {
    private int mActorId;
    @BindView
    LinearLayout mEvidenceLl;
    private QServiceCfg mQServiceCfg;
    @BindView
    RecyclerView mReasonRcv;
    private List<C5256a> reasonList;
    private List<String> mSelectFilePath = new ArrayList();
    private String mCoverImageHttpUrl = "";

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_report_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.complain);
        this.mActorId = getIntent().getIntExtra("actor_id", 0);
        this.mQServiceCfg = QServiceCfg.m3977a(getApplicationContext());
        this.reasonList = Arrays.asList(new C5256a("黑屏看不到人"), new C5256a("态度恶劣"), new C5256a("垃圾广告"), new C5256a("淫秽色情"), new C5256a("违法行为"));
        AbsRecycleAdapter aVar = new AbsRecycleAdapter(this.reasonList, new AbsRecycleAdapter.C6129a(R.layout.item_report_layout, C5256a.class)) { // from class: com.wasai.apk.activity.ReportActivity.1
            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3501a(ViewHolder hVar, Object obj) {
                C5256a aVar2 = (C5256a) obj;
                ((TextView) hVar.m3470a(R.id.reason_tv)).setText(aVar2.f21100a);
                hVar.m3470a(R.id.selected_iv).setSelected(aVar2.f21101b);
            }

            @Override // com.wasai.apk.view.recycle.AbsRecycleAdapter
            /* renamed from: a */
            public void mo3503a(final ViewHolder hVar) {
                hVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ReportActivity.1.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        C5256a aVar2 = (C5256a) m3507a().get(hVar.m3471a());
                        aVar2.f21101b = !aVar2.f21101b;
                        notifyDataSetChanged();
                    }
                });
            }
        };
        this.mReasonRcv.setLayoutManager(new LinearLayoutManager(this));
        this.mReasonRcv.setAdapter(aVar);
    }

    @OnClick
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.report_tv) {
            int i = 0;
            for (C5256a aVar : this.reasonList) {
                if (aVar.f21101b) {
                    i++;
                }
            }
            if (i == 0) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.please_select_reason);
                return;
            }
            showLoadingDialog();
            List<String> list = this.mSelectFilePath;
            if (list == null || list.size() <= 0) {
                complainUser();
            } else {
                uploadReportFileWithQQ(0, new OnFileUploadListener() { // from class: com.wasai.apk.activity.ReportActivity.2
                    @Override // com.wasai.apk.p431f.OnFileUploadListener
                    /* renamed from: a */
                    public void mo4182a() {
                        ReportActivity.this.complainUser();
                    }
                });
            }
        } else if (id == R.id.upload_iv) {
            if (this.mEvidenceLl.getChildCount() >= 4) {
                ToastUtil.m3822a(getApplicationContext(), (int) R.string.four_most);
            } else {
                ImageHelper.m4402b(this, 2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void complainUser() {
        StringBuilder sb = new StringBuilder();
        for (C5256a aVar : this.reasonList) {
            if (aVar.f21101b) {
                sb.append(aVar.f21100a);
                sb.append(",");
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("userId", getUserId());
        hashMap.put("coverUserId", String.valueOf(this.mActorId));
        hashMap.put("comment", sb.toString());
        hashMap.put(SocialConstants.PARAM_IMG_URL, this.mCoverImageHttpUrl);
        OkHttpUtils.m387e().m380a(ChatApi.f21756E).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.activity.ReportActivity.3
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (baseResponse == null || baseResponse.m_istatus != 1) {
                    ToastUtil.m3822a(ReportActivity.this.getApplicationContext(), (int) R.string.complain_fail);
                    return;
                }
                String str = baseResponse.m_strMessage;
                if (!TextUtils.isEmpty(str) && str.contains(ReportActivity.this.getResources().getString(R.string.success_str))) {
                    ToastUtil.m3821a(ReportActivity.this.getApplicationContext(), str);
                    ReportActivity.this.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.wasai.apk.activity.ReportActivity.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ReportActivity.this.finish();
                        }
                    }, 300L);
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                super.onError(eVar, exc, i);
                ToastUtil.m3822a(ReportActivity.this.getApplicationContext(), (int) R.string.complain_fail);
            }

            @Override // com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onAfter(int i) {
                super.onAfter(i);
                ReportActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 2 && i2 == -1) {
            List<Uri> obtainResult = Matisse.obtainResult(intent);
            C6047k.m3849b("==--", "mSelected: " + obtainResult);
            dealFile(obtainResult);
        }
    }

    private void dealFile(List<Uri> list) {
        if (list != null && list.size() > 0) {
            try {
                String a = C6043h.m3870a(this, list.get(0));
                if (!TextUtils.isEmpty(a)) {
                    compressImageWithLuBan(a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void compressImageWithLuBan(String str) {
        ImageHelper.m4401b(getApplicationContext(), str, Constant.f21966e, new OnLuCompressListener() { // from class: com.wasai.apk.activity.ReportActivity.4
            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3909a() {
                ReportActivity.this.showLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3908a(File file) {
                ReportActivity.this.mSelectFilePath.add(file.getAbsolutePath());
                ReportActivity.this.addImageToLinearLayout(C6041c.m3887a(file.getAbsolutePath(), DevicesUtil.m3873a(ReportActivity.this.getApplicationContext(), 50.0f), DevicesUtil.m3873a(ReportActivity.this.getApplicationContext(), 50.0f)));
                ReportActivity.this.dismissLoadingDialog();
            }

            @Override // com.wasai.apk.p431f.OnLuCompressListener
            /* renamed from: a */
            public void mo3907a(Throwable th) {
                ToastUtil.m3822a(ReportActivity.this.getApplicationContext(), (int) R.string.choose_picture_failed);
                ReportActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImageToLinearLayout(Bitmap bitmap) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(DevicesUtil.m3873a(getApplicationContext(), 50.0f), DevicesUtil.m3873a(getApplicationContext(), 50.0f));
        layoutParams.leftMargin = 15;
        layoutParams.rightMargin = 15;
        ImageView imageView = new ImageView(this);
        imageView.setLayoutParams(layoutParams);
        imageView.setImageBitmap(bitmap);
        this.mEvidenceLl.addView(imageView);
        this.mEvidenceLl.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uploadReportFileWithQQ(final int i, final OnFileUploadListener bVar) {
        String str;
        String str2 = this.mSelectFilePath.get(i);
        if (str2.length() < 50) {
            str = str2.substring(str2.length() - 17, str2.length());
        } else if (str2.substring(str2.length() - 4, str2.length()).contains("png")) {
            str = System.currentTimeMillis() + ".png";
        } else {
            str = System.currentTimeMillis() + ".jpg";
        }
        PutObjectRequest putObjectRequest = new PutObjectRequest("wasa1-1306294050", "/report/" + str, str2);
        putObjectRequest.setSign(600L, null, null);
        putObjectRequest.setProgressListener(new CosXmlProgressListener() { // from class: com.wasai.apk.activity.ReportActivity.5
            @Override // com.tencent.qcloud.core.common.QCloudProgressListener
            public void onProgress(long j, long j2) {
            }
        });
        this.mQServiceCfg.m3978a().putObjectAsync(putObjectRequest, new CosXmlResultListener() { // from class: com.wasai.apk.activity.ReportActivity.6
            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onSuccess(CosXmlRequest cosXmlRequest, CosXmlResult cosXmlResult) {
                C6047k.m3851a("腾讯云success =  " + cosXmlResult.accessUrl);
                String str3 = cosXmlResult.accessUrl;
                if (!str3.contains("http") || !str3.contains(HttpConstants.Scheme.HTTPS)) {
                    str3 = JPushConstants.HTTPS_PRE + str3;
                }
                ReportActivity.this.mCoverImageHttpUrl = ReportActivity.this.mCoverImageHttpUrl + str3 + ",";
                if (ReportActivity.this.mSelectFilePath != null) {
                    int size = ReportActivity.this.mSelectFilePath.size();
                    int i2 = i;
                    if (size > i2 + 1) {
                        ReportActivity.this.uploadReportFileWithQQ(i2 + 1, bVar);
                    } else {
                        bVar.mo4182a();
                    }
                }
            }

            @Override // com.tencent.cos.xml.listener.CosXmlResultListener
            public void onFail(CosXmlRequest cosXmlRequest, CosXmlClientException cosXmlClientException, CosXmlServiceException cosXmlServiceException) {
                String cosXmlClientException2 = cosXmlClientException != null ? cosXmlClientException.toString() : cosXmlServiceException.toString();
                C6047k.m3851a("腾讯云fail: " + cosXmlClientException2);
                ToastUtil.m3822a(ReportActivity.this.getApplicationContext(), (int) R.string.choose_picture_failed);
                ReportActivity.this.dismissLoadingDialog();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C6043h.m3865a(Constant.f21966e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.wasai.apk.activity.ReportActivity$a */
    /* loaded from: classes2.dex */
    public static class C5256a {

        /* renamed from: a */
        public String f21100a;

        /* renamed from: b */
        public boolean f21101b;

        public C5256a(String str) {
            this.f21100a = str;
        }
    }
}
