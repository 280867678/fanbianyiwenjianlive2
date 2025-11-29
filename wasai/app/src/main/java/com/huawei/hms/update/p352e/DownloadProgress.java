package com.huawei.hms.update.p352e;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.huawei.hms.p331i.ResourceLoaderUtil;
import com.huawei.hms.support.p344d.HMSLog;
import java.text.NumberFormat;

/* renamed from: com.huawei.hms.update.e.g */
/* loaded from: classes.dex */
public class DownloadProgress extends AbstractC3454c {

    /* renamed from: a */
    private ProgressBar f16369a;

    /* renamed from: b */
    private TextView f16370b;

    /* renamed from: c */
    private int f16371c = 0;

    /* renamed from: d */
    private DialogInterface.OnKeyListener f16372d = new DialogInterface$OnKeyListenerC3464a();

    @Override // com.huawei.hms.update.p352e.AbstractC3454c
    /* renamed from: a */
    public AlertDialog mo7854a() {
        AlertDialog.Builder builder = new AlertDialog.Builder(m7873f(), m7872g());
        View inflate = View.inflate(m7873f(), ResourceLoaderUtil.m8240a("hms_download_progress"), null);
        builder.setView(inflate);
        builder.setCancelable(false);
        builder.setOnKeyListener(this.f16372d);
        this.f16369a = (ProgressBar) inflate.findViewById(ResourceLoaderUtil.m8238b("download_info_progress"));
        this.f16370b = (TextView) inflate.findViewById(ResourceLoaderUtil.m8238b("hms_progress_text"));
        m7864b(this.f16371c);
        return builder.create();
    }

    /* renamed from: a */
    public void m7865a(int i) {
        this.f16371c = i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m7864b(int i) {
        ProgressBar progressBar;
        Activity f = m7873f();
        if (f == null || f.isFinishing()) {
            HMSLog.m7976c("DownloadProgress", "In setDownloading, The activity is null or finishing.");
        } else if (this.f16370b != null && (progressBar = this.f16369a) != null) {
            progressBar.setProgress(i);
            this.f16370b.setText(NumberFormat.getPercentInstance().format(i / 100.0f));
        }
    }

    /* compiled from: DownloadProgress.java */
    /* renamed from: com.huawei.hms.update.e.g$a */
    /* loaded from: classes.dex */
    private static class DialogInterface$OnKeyListenerC3464a implements DialogInterface.OnKeyListener {
        private DialogInterface$OnKeyListenerC3464a() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            return i == 4 && keyEvent.getRepeatCount() == 0;
        }
    }
}
