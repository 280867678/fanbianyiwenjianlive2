package com.niming.weipa.update;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.blankj.utilcode.constant.PermissionConstants;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UriUtils;
import com.blankj.utilcode.util.UtilsTransActivity;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p280b.FileCallback;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.utils.C6540ab;
import com.niming.weipa.utils.FireBaseUtil;
import com.wechat.gogogo_0423.R;
import java.io.File;
import java.text.NumberFormat;
import java.util.List;

/* loaded from: classes2.dex */
public class UpdateAppDialogFragment extends BaseDialogFragment {

    /* renamed from: a */
    Unbinder f32499a;

    /* renamed from: b */
    AbstractC6512a f32500b;

    /* renamed from: d */
    private AppUpdate2 f32501d;

    /* renamed from: e */
    private NumberFormat f32502e;
    @BindView(R.id.ll_update_progress)
    LinearLayout llUpdateProgress;
    @BindView(R.id.progress)
    ProgressBar progressBar;
    @BindView(R.id.rl_top)
    CardView rlTop;
    @BindView(R.id.tv_des_text)
    TextView tvDesText;
    @BindView(R.id.tv_next_time)
    TextView tvNextTime;
    @BindView(R.id.tv_progress)
    TextView tvProgress;
    @BindView(R.id.fl_update_btn)
    TextView tvUpdateBtn;
    @BindView(R.id.tvVersion)
    TextView tvVersion;

    /* renamed from: com.niming.weipa.update.UpdateAppDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC6512a {
        /* renamed from: a */
        void mo6729a();

        /* renamed from: b */
        void mo6728b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6186a() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: b */
    public boolean mo6180b() {
        return false;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public float mo6178c() {
        return 0.4f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public int mo6177d() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: f */
    protected int mo6175f() {
        return R.layout.dialog_fragment_update_app;
    }

    /* renamed from: a */
    public static UpdateAppDialogFragment m6748a(AppUpdate2 appUpdate2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("update", appUpdate2);
        UpdateAppDialogFragment updateAppDialogFragment = new UpdateAppDialogFragment();
        updateAppDialogFragment.setArguments(bundle);
        return updateAppDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6184a(Bundle bundle) {
        super.mo6184a(bundle);
        this.f32501d = (AppUpdate2) bundle.getSerializable("update");
        this.f32502e = NumberFormat.getPercentInstance();
        this.f32502e.setMinimumFractionDigits(2);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6183a(View view) {
        this.f32499a = ButterKnife.m34323a(this, view);
        this.tvDesText.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.tvDesText.setText(this.f32501d.getRemark());
        TextView textView = this.tvVersion;
        textView.setText(ExifInterface.f6158er + this.f32501d.getVersion_code());
        if (this.f32501d.getForce() == 1) {
            this.tvNextTime.setVisibility(8);
        } else {
            this.tvNextTime.setVisibility(0);
        }
        if (this.tvProgress == null) {
            this.tvProgress = (TextView) view.findViewById(R.id.tv_progress);
        }
        if (this.progressBar == null) {
            this.progressBar = (ProgressBar) view.findViewById(R.id.progress);
        }
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        AbstractC6512a aVar = this.f32500b;
        if (aVar != null) {
            aVar.mo6728b();
        }
        super.onDestroy();
        OkGo.m12789a().m12782a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        AbstractC6512a aVar = this.f32500b;
        if (aVar != null) {
            aVar.mo6729a();
        }
        return super.show(mVar, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC6512a aVar = this.f32500b;
        if (aVar != null) {
            aVar.mo6729a();
        }
        super.show(gVar, str);
    }

    /* renamed from: a */
    public void m6747a(AbstractC6512a aVar) {
        this.f32500b = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f32499a.unbind();
    }

    @OnClick({R.id.fl_update_btn, R.id.tv_next_time, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.fl_update_btn) {
            m6743e();
        } else if (id == R.id.iv_notice_close) {
            FireBaseUtil.m6459a().m6456a("升级-点击取消升级");
            dismissAllowingStateLoss();
        } else if (id == R.id.tv_next_time) {
            dismissAllowingStateLoss();
        }
    }

    /* renamed from: e */
    private void m6743e() {
        PermissionUtils.m30623b(PermissionConstants.f12241i).m30641a(new PermissionUtils.AbstractC1921b() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.2
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1921b
            public void rationale(UtilsTransActivity utilsTransActivity, PermissionUtils.AbstractC1921b.AbstractC1922a aVar) {
                aVar.mo30608a(true);
            }
        }).m30642a(new PermissionUtils.AbstractC1920a() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.1
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onGranted(List<String> list) {
                UpdateAppDialogFragment.this.m6742g();
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1920a
            public void onDenied(List<String> list, List<String> list2) {
                ToastUtils.m30055a("權限被拒絕！");
            }
        }).m30615e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m6742g() {
        String package_path = this.f32501d.getPackage_path();
        if (!TextUtils.isEmpty(package_path) && package_path.startsWith("http")) {
            final String str = C6540ab.m6633a(getActivity()).getPath() + "/apkupdate";
            LogUtils.m31413b("==save:" + str);
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            FileDownloader.m13383a().m13371a(package_path).mo13909a(str).mo13911a(new FileDownloadListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.3
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6738a(BaseDownloadTask aVar, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6737a(BaseDownloadTask aVar, String str2, boolean z, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6735a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: b */
                public void mo6734b(BaseDownloadTask aVar) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: c */
                public void mo6731c(BaseDownloadTask aVar, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: d */
                public void mo6730d(BaseDownloadTask aVar) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6739a(BaseDownloadTask aVar) {
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(false);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(false);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: b */
                public void mo6733b(BaseDownloadTask aVar, int i, int i2) {
                    if (UpdateAppDialogFragment.this.tvProgress != null) {
                        UpdateAppDialogFragment.this.tvProgress.setText(UpdateAppDialogFragment.this.f32502e.format((i * 1.0f) / i2));
                    }
                    if (UpdateAppDialogFragment.this.progressBar != null) {
                        UpdateAppDialogFragment.this.progressBar.setMax(i2);
                        UpdateAppDialogFragment.this.progressBar.setProgress(i);
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: c */
                public void mo6732c(BaseDownloadTask aVar) {
                    UpdateAppDialogFragment.this.m6749a(Uri.fromFile(new File(str)));
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(4);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(true);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6736a(BaseDownloadTask aVar, Throwable th) {
                    if (UpdateAppDialogFragment.this.tvProgress != null) {
                        UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    }
                    if (UpdateAppDialogFragment.this.llUpdateProgress != null) {
                        UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    }
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(true);
                    LogUtils.m31413b("===" + th);
                }
            }).mo13883h();
        }
    }

    /* renamed from: h */
    private void m6741h() {
        String package_path = this.f32501d.getPackage_path();
        if (package_path.startsWith("http")) {
            ((GetRequest) ((GetRequest) OkGo.m12781a(package_path).headers("dy_down", "true")).tag(this)).execute(new FileCallback("temp.apk") { // from class: com.niming.weipa.update.UpdateAppDialogFragment.4
                @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onStart(Request<File, ? extends Request> request) {
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(false);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(false);
                }

                @Override // com.lzy.okgo.p280b.Callback
                public void onSuccess(Response<File> bVar) {
                    File e = bVar.m12514e();
                    if (e == null) {
                        UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    } else {
                        UpdateAppDialogFragment.this.m6749a(Uri.fromFile(e));
                    }
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(8);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(true);
                }

                @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void onError(Response<File> bVar) {
                    UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvNextTime.setEnabled(true);
                }

                @Override // com.lzy.okgo.p280b.AbsCallback, com.lzy.okgo.p280b.Callback
                public void downloadProgress(Progress progress) {
                    System.out.println(progress);
                    Formatter.formatFileSize(UpdateAppDialogFragment.this.getContext(), progress.speed);
                    UpdateAppDialogFragment.this.tvProgress.setText(UpdateAppDialogFragment.this.f32502e.format(progress.fraction));
                    UpdateAppDialogFragment.this.progressBar.setMax(10000);
                    UpdateAppDialogFragment.this.progressBar.setProgress((int) (progress.fraction * 10000.0f));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6749a(Uri uri) {
        if (Build.VERSION.SDK_INT < 24) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.setFlags(268435456);
            startActivity(intent);
            return;
        }
        Uri a = FileProvider.m39753a(getContext(), "com.wechat.gogogo_0423.apkdownload", UriUtils.m30000a(uri));
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setFlags(268435456);
        intent2.addFlags(1);
        intent2.setDataAndType(a, "application/vnd.android.package-archive");
        getContext().startActivity(intent2);
    }

    /* renamed from: l */
    private void m6740l() {
        String app_url = this.f32501d.getApp_url();
        if (app_url.startsWith("http")) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(app_url)));
        }
    }
}
