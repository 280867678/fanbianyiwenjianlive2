package com.limit.cache.dialog;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.arialyy.aria.core.Aria;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.download.target.HttpBuilderTarget;
import com.arialyy.aria.core.task.DownloadTask;
import com.basics.frame.dialog.AbsDialogFragment;
import com.blankj.utilcode.util.C3476p;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p346h.C5689y;
import com.p490wr.p491xf0493707.R;
import java.io.File;
import java.util.List;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1483n;
import p063c.p089d.p090a.p093l.C1488r;

/* loaded from: classes.dex */
public class UpdateDialog extends AbsDialogFragment implements View.OnClickListener {
    Context context;
    private ImageView icClose;
    private long mTaskId = -1;
    AppVersion mVersion;
    private ProgressBar progressBar;
    private TextView tvCancel;
    private TextView tvConfirm;
    WebView webView;

    /* renamed from: com.limit.cache.dialog.UpdateDialog$a */
    /* loaded from: classes.dex */
    class C5528a extends WebViewClient {
        C5528a() {
            UpdateDialog.this = r1;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            C5477j.m8294s(UpdateDialog.this.context, str);
            if (UpdateDialog.this.mVersion.getForce() != 1) {
                UpdateDialog.this.dismiss();
            }
            return true;
        }
    }

    /* renamed from: com.limit.cache.dialog.UpdateDialog$b */
    /* loaded from: classes.dex */
    class C5529b implements C3476p.AbstractC3478b {
        C5529b() {
            UpdateDialog.this = r1;
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            UpdateDialog updateDialog = UpdateDialog.this;
            HttpBuilderTarget load = Aria.download(this).load(UpdateDialog.this.mVersion.getUrl());
            updateDialog.mTaskId = load.setFilePath(C1483n.m21666b() + "/" + UpdateDialog.this.context.getString(R.string.app_name) + UpdateDialog.this.mVersion.getVersion_name() + ".apk").ignoreFilePathOccupy().ignoreCheckPermissions().create();
            UpdateDialog.this.tvConfirm.setText(UpdateDialog.this.getString(R.string.update_downloading, "0%"));
            UpdateDialog.this.tvConfirm.setEnabled(false);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C1467b0.m21713e(UpdateDialog.this.context, "没有存储权限，无法更新");
        }
    }

    public UpdateDialog(Context context, AppVersion appVersion) {
        this.context = context;
        this.mVersion = appVersion;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initDownload() {
        TextView textView;
        String str;
        TextView textView2;
        String string;
        DownloadEntity firstDownloadEntity = Aria.download(this).getFirstDownloadEntity(this.mVersion.getUrl());
        File file = (firstDownloadEntity == null || TextUtils.isEmpty(firstDownloadEntity.getFilePath())) ? null : new File(firstDownloadEntity.getFilePath());
        if (file != null && file.exists() && firstDownloadEntity.getMd5Code() != null && firstDownloadEntity.getMd5Code() != null && firstDownloadEntity.getMd5Code().equalsIgnoreCase(C1488r.m21650e(file))) {
            int state = firstDownloadEntity.getState();
            this.mTaskId = firstDownloadEntity.getId();
            if (state != 4) {
                this.progressBar.setProgress(firstDownloadEntity.getPercent());
                textView2 = this.tvConfirm;
                string = "继续更新";
            } else {
                this.tvConfirm.setEnabled(false);
                textView2 = this.tvConfirm;
                string = getString(R.string.update_downloading, firstDownloadEntity.getPercent() + "%");
            }
            textView2.setText(string);
            if (state == 1) {
                this.progressBar.setProgress(firstDownloadEntity.getPercent());
                textView = this.tvConfirm;
                str = "立即安装";
            }
            if (this.mVersion.getForce() != 1) {
                this.icClose.setVisibility(8);
                this.tvCancel.setVisibility(8);
                setCancelable(false);
            } else {
                this.icClose.setVisibility(0);
                this.tvCancel.setVisibility(0);
            }
            Aria.download(this).register();
        }
        textView = this.tvConfirm;
        str = "立即更新";
        textView.setText(str);
        if (this.mVersion.getForce() != 1) {
        }
        Aria.download(this).register();
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected boolean canCancel() {
        return false;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getDialogStyle() {
        return R.style.update_dialog;
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected int getLayoutId() {
        return R.layout.layout_version_update;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.webView = (WebView) findViewById(R.id.sys_note_content_t);
        this.progressBar = (ProgressBar) findViewById(R.id.pb);
        this.tvConfirm = (TextView) findViewById(R.id.tv_confirm);
        this.icClose = (ImageView) findViewById(R.id.ic_delete);
        this.tvCancel = (TextView) findViewById(R.id.tv_cancel);
        this.icClose.setOnClickListener(this);
        this.tvConfirm.setOnClickListener(this);
        this.tvCancel.setOnClickListener(this);
        this.webView.loadDataWithBaseURL(null, this.mVersion.getContent(), "text/html", "utf-8", null);
        this.webView.setWebViewClient(new C5528a());
        initDownload();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id != R.id.ic_delete) {
            if (id != R.id.tv_cancel) {
                if (id != R.id.tv_confirm) {
                    return;
                }
                if (this.mTaskId == -1) {
                    C3476p.m15173x("STORAGE").m15183n(new C5529b()).m15171z();
                    return;
                } else if (!Aria.download(this).load(this.mTaskId).taskExists()) {
                    return;
                } else {
                    if (Aria.download(this).load(this.mTaskId).mo27638getEntity().isComplete()) {
                        C5689y.m7602d(getActivity(), new File(Aria.download(this).load(this.mTaskId).mo27638getEntity().getFilePath()));
                        return;
                    }
                    Aria.download(this).load(this.mTaskId).resume();
                    TextView textView = this.tvConfirm;
                    textView.setText(getString(R.string.update_downloading, Aria.download(this).load(this.mTaskId).mo27638getEntity().getPercent() + "%"));
                    this.tvConfirm.setEnabled(false);
                    return;
                }
            } else if (Aria.download(this).load(this.mTaskId).getTaskState() == 4) {
                Aria.download(this).load(this.mTaskId).stop();
            }
        } else if (Aria.download(this).load(this.mTaskId).getTaskState() == 4) {
            C1467b0.m21713e(this.mContext, ApplicationC5437b.f23061h.getString(R.string.background_update));
        }
        dismiss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Aria.download(this).unRegister();
    }

    public void onTaskCancel(DownloadTask downloadTask) {
        this.progressBar.setProgress(0);
    }

    public void onTaskComplete(DownloadTask downloadTask) {
        C1467b0.m21713e(this.context, "下载完成");
        this.tvConfirm.setText("立即安装");
        this.progressBar.setProgress(100);
        this.tvConfirm.setEnabled(true);
        C5689y.m7602d(getActivity(), new File(downloadTask.getDownloadEntity().getFilePath()));
    }

    public void onTaskFail(DownloadTask downloadTask) {
        C1467b0.m21713e(this.context, "下载失败");
        this.tvConfirm.setText("继续更新");
        this.tvConfirm.setEnabled(true);
    }

    public void onTaskPre(DownloadTask downloadTask) {
    }

    public void onTaskRunning(DownloadTask downloadTask) {
        int i = (downloadTask.getFileSize() > 0L ? 1 : (downloadTask.getFileSize() == 0L ? 0 : -1));
        ProgressBar progressBar = this.progressBar;
        if (i == 0) {
            progressBar.setProgress(0);
        } else {
            progressBar.setProgress(downloadTask.getPercent());
            this.tvConfirm.setText(ApplicationC5437b.f23061h.getString(R.string.update_downloading, new Object[]{downloadTask.getPercent() + "%"}));
        }
        C1474g.m21706c("更新进度:", downloadTask.getPercent() + "");
    }

    public void onTaskStop(DownloadTask downloadTask) {
        this.tvConfirm.setText("继续更新");
        this.tvConfirm.setEnabled(true);
    }

    @Override // com.basics.frame.dialog.AbsDialogFragment
    protected void setWindowAttributes(Window window) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.width = displayMetrics.widthPixels;
            attributes.height = displayMetrics.heightPixels;
            attributes.gravity |= 17;
            window.setAttributes(attributes);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
