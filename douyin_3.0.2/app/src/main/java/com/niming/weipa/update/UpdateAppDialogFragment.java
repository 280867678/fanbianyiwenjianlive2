package com.niming.weipa.update;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.format.Formatter;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import butterknife.BindView;
import butterknife.ButterKnife;
import butterknife.OnClick;
import butterknife.Unbinder;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.PermissionUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.blankj.utilcode.util.UriUtils;
import com.lili.dwalulu.R;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.p256b.FileCallback;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.base.Request;
import com.niming.framework.base.BaseDialogFragment;
import com.niming.weipa.model.AppUpdate2;
import com.niming.weipa.utils.C5531x;
import com.niming.weipa.utils.FireBaseUtil;
import java.io.File;
import java.text.NumberFormat;
import java.util.List;

/* loaded from: classes2.dex */
public class UpdateAppDialogFragment extends BaseDialogFragment {

    /* renamed from: b */
    Unbinder f29012b;

    /* renamed from: c */
    AbstractC5475a f29013c;

    /* renamed from: d */
    private AppUpdate2 f29014d;

    /* renamed from: e */
    private NumberFormat f29015e;
    @BindView(R.id.iv_notice_close)
    ImageView ivNoticeClose;
    @BindView(R.id.ll_update_progress)
    LinearLayout llUpdateProgress;
    @BindView(R.id.progress)
    ProgressBar progressBar;
    @BindView(R.id.rl_top)
    CardView rlTop;
    @BindView(R.id.tv_des_text)
    TextView tvDesText;
    @BindView(R.id.tv_progress)
    TextView tvProgress;
    @BindView(R.id.fl_update_btn)
    TextView tvUpdateBtn;
    @BindView(R.id.tv_update_btn_web)
    TextView tvUpdateBtnWeb;

    /* renamed from: com.niming.weipa.update.UpdateAppDialogFragment$a */
    /* loaded from: classes2.dex */
    public interface AbstractC5475a {
        /* renamed from: a */
        void mo6554a();

        /* renamed from: b */
        void mo6553b();
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: c */
    public int mo6226c() {
        return 17;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: d */
    public float mo6224d() {
        return 0.4f;
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: h */
    protected int mo6222h() {
        return R.layout.dialog_fragment_update_app;
    }

    /* renamed from: a */
    public static UpdateAppDialogFragment m6573a(AppUpdate2 appUpdate2) {
        Bundle bundle = new Bundle();
        bundle.putSerializable("update", appUpdate2);
        UpdateAppDialogFragment updateAppDialogFragment = new UpdateAppDialogFragment();
        updateAppDialogFragment.setArguments(bundle);
        return updateAppDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public boolean mo6232a() {
        return this.f29014d.getForce() != 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: g */
    public boolean mo6223g() {
        return this.f29014d.getForce() != 1;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    public void mo6231a(Bundle bundle) {
        super.mo6231a(bundle);
        this.f29014d = (AppUpdate2) bundle.getSerializable("update");
        this.f29015e = NumberFormat.getPercentInstance();
        this.f29015e.setMinimumFractionDigits(2);
    }

    @Override // com.niming.framework.base.BaseDialogFragment
    /* renamed from: a */
    protected void mo6230a(View view) {
        this.f29012b = ButterKnife.m30466a(this, view);
        this.tvDesText.setMovementMethod(ScrollingMovementMethod.getInstance());
        this.tvDesText.setText(this.f29014d.getRemark());
        if (this.f29014d.getForce() == 1) {
            this.ivNoticeClose.setVisibility(8);
        } else {
            this.ivNoticeClose.setVisibility(0);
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
        AbstractC5475a aVar = this.f29013c;
        if (aVar != null) {
            aVar.mo6553b();
        }
        super.onDestroy();
        OkGo.m10376a().m10369a(this);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction mVar, String str) {
        AbstractC5475a aVar = this.f29013c;
        if (aVar != null) {
            aVar.mo6554a();
        }
        return super.show(mVar, str);
    }

    @Override // com.niming.framework.base.BaseDialogFragment, android.support.p002v4.app.BaseDialogFragment, androidx.fragment.app.DialogFragment
    public void show(FragmentManager gVar, String str) {
        AbstractC5475a aVar = this.f29013c;
        if (aVar != null) {
            aVar.mo6554a();
        }
        super.show(gVar, str);
    }

    /* renamed from: a */
    public void m6572a(AbstractC5475a aVar) {
        this.f29013c = aVar;
    }

    @Override // com.niming.framework.base.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.f29012b.unbind();
    }

    @OnClick({R.id.fl_update_btn, R.id.tv_update_btn_web, R.id.iv_notice_close})
    public void onViewClicked(View view) {
        int id = view.getId();
        if (id == R.id.fl_update_btn) {
            m6568i();
        } else if (id == R.id.iv_notice_close) {
            FireBaseUtil.m6407a().m6404a("升级-点击取消升级");
            dismissAllowingStateLoss();
        } else if (id == R.id.tv_update_btn_web) {
            m6565l();
        }
    }

    /* renamed from: i */
    private void m6568i() {
        PermissionUtils.m27554b("android.permission-group.STORAGE").m27568a(new PermissionUtils.AbstractC1657b() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.2
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1657b
            public void rationale(PermissionUtils.AbstractC1657b.AbstractC1658a aVar) {
                aVar.mo27536a(true);
            }
        }).m27569a(new PermissionUtils.AbstractC1656a() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.1
            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onGranted(List<String> list) {
                UpdateAppDialogFragment.this.m6567j();
            }

            @Override // com.blankj.utilcode.util.PermissionUtils.AbstractC1656a
            public void onDenied(List<String> list, List<String> list2) {
                ToastUtils.m26597a("權限被拒絕！");
            }
        }).m27544e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j */
    public void m6567j() {
        String package_path = this.f29014d.getPackage_path();
        if (package_path.startsWith("http")) {
            final String str = C5531x.m6339a(getActivity()).getPath() + "/apkupdate";
            LogUtils.m27671b("==save:" + str);
            File file = new File(str);
            if (file.exists()) {
                file.delete();
            }
            FileDownloader.m10981a().m10969a(package_path).mo11507a(str).mo11509a(new FileDownloadListener() { // from class: com.niming.weipa.update.UpdateAppDialogFragment.3
                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6563a(BaseDownloadTask aVar, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6562a(BaseDownloadTask aVar, String str2, boolean z, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6560a(BaseDownloadTask aVar, Throwable th, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: b */
                public void mo6559b(BaseDownloadTask aVar) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: c */
                public void mo6556c(BaseDownloadTask aVar, int i, int i2) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: d */
                public void mo6555d(BaseDownloadTask aVar) {
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6564a(BaseDownloadTask aVar) {
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(false);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(false);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: b */
                public void mo6558b(BaseDownloadTask aVar, int i, int i2) {
                    if (UpdateAppDialogFragment.this.tvProgress != null) {
                        UpdateAppDialogFragment.this.tvProgress.setText(UpdateAppDialogFragment.this.f29015e.format((i * 1.0f) / i2));
                    }
                    if (UpdateAppDialogFragment.this.progressBar != null) {
                        UpdateAppDialogFragment.this.progressBar.setMax(i2);
                        UpdateAppDialogFragment.this.progressBar.setProgress(i);
                    }
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: c */
                public void mo6557c(BaseDownloadTask aVar) {
                    UpdateAppDialogFragment.this.m6574a(Uri.fromFile(new File(str)));
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(4);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(true);
                }

                /* JADX INFO: Access modifiers changed from: protected */
                @Override // com.liulishuo.filedownloader.FileDownloadListener
                /* renamed from: a */
                public void mo6561a(BaseDownloadTask aVar, Throwable th) {
                    UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(true);
                    LogUtils.m27671b("===" + th);
                }
            }).mo11481h();
        }
    }

    /* renamed from: k */
    private void m6566k() {
        String package_path = this.f29014d.getPackage_path();
        if (package_path.startsWith("http")) {
            ((GetRequest) ((GetRequest) OkGo.m10368a(package_path).headers("dy_down", "true")).tag(this)).execute(new FileCallback("temp.apk") { // from class: com.niming.weipa.update.UpdateAppDialogFragment.4
                @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                public void onStart(Request<File, ? extends Request> request) {
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(false);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(false);
                }

                @Override // com.lzy.okgo.p256b.Callback
                public void onSuccess(Response<File> bVar) {
                    File e = bVar.m10102e();
                    if (e == null) {
                        UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    } else {
                        UpdateAppDialogFragment.this.m6574a(Uri.fromFile(e));
                    }
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(8);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(true);
                }

                @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                public void onError(Response<File> bVar) {
                    UpdateAppDialogFragment.this.tvProgress.setText("请重新下载");
                    UpdateAppDialogFragment.this.llUpdateProgress.setVisibility(0);
                    UpdateAppDialogFragment.this.tvUpdateBtn.setEnabled(true);
                    UpdateAppDialogFragment.this.tvUpdateBtnWeb.setEnabled(true);
                }

                @Override // com.lzy.okgo.p256b.AbsCallback, com.lzy.okgo.p256b.Callback
                public void downloadProgress(Progress progress) {
                    System.out.println(progress);
                    Formatter.formatFileSize(UpdateAppDialogFragment.this.getContext(), progress.speed);
                    UpdateAppDialogFragment.this.tvProgress.setText(UpdateAppDialogFragment.this.f29015e.format(progress.fraction));
                    UpdateAppDialogFragment.this.progressBar.setMax(10000);
                    UpdateAppDialogFragment.this.progressBar.setProgress((int) (progress.fraction * 10000.0f));
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m6574a(Uri uri) {
        if (Build.VERSION.SDK_INT < 24) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uri, "application/vnd.android.package-archive");
            intent.setFlags(268435456);
            startActivity(intent);
            return;
        }
        Uri a = FileProvider.m35956a(getContext(), "com.lili.dwalulu.apkdownload", UriUtils.m26560a(uri));
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setFlags(268435456);
        intent2.addFlags(1);
        intent2.setDataAndType(a, "application/vnd.android.package-archive");
        getContext().startActivity(intent2);
    }

    /* renamed from: l */
    private void m6565l() {
        String app_url = this.f29014d.getApp_url();
        if (app_url.startsWith("http")) {
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(app_url)));
        }
    }
}
