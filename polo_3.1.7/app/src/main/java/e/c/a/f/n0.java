package e.c.a.f;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.support.annotation.NonNull;
import android.support.v4.content.FileProvider;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.alibaba.fastjson.asm.Label;
import com.blmvl.blvl.bean.VersionBean;
import com.comod.baselib.view.CustomTextView;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.FileCallback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.base.Request;
import com.tencent.qcloud.core.util.IOUtils;
import e.c.a.k.c0;
import e.c.a.k.n;
import e.c.a.k.v;
import e.f.a.d.m0;
import java.io.File;
import me.pzyhe.gdlrup.R;

/* compiled from: UpgradeDialog.java */
/* loaded from: classes.dex */
public class n0 extends e.f.a.a.a {

    /* renamed from: b  reason: collision with root package name */
    public CustomTextView f8399b;

    /* renamed from: c  reason: collision with root package name */
    public TextView f8400c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8401d;

    /* renamed from: e  reason: collision with root package name */
    public TextView f8402e;

    /* renamed from: f  reason: collision with root package name */
    public VersionBean f8403f;

    /* renamed from: g  reason: collision with root package name */
    public b f8404g;

    /* renamed from: h  reason: collision with root package name */
    public ProgressBar f8405h;

    /* renamed from: i  reason: collision with root package name */
    public TextView f8406i;
    public LinearLayout j;
    public LinearLayout k;

    /* compiled from: UpgradeDialog.java */
    /* loaded from: classes.dex */
    public class a extends FileCallback {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void downloadProgress(Progress progress) {
            super.downloadProgress(progress);
            try {
                int i2 = (int) ((progress.currentSize * 100) / progress.totalSize);
                n0.this.f8405h.setProgress(i2);
                n0.this.f8406i.setText(String.format(n0.this.getContext().getString(R.string.str_apk_download_ing), String.valueOf(i2)));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<File> response) {
            super.onError(response);
            n0.this.h();
            m0.c(n0.this.getContext(), n0.this.getContext().getString(R.string.str_apk_download_exception));
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onFinish() {
            super.onFinish();
            n0.this.h();
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onStart(Request<File, ? extends Request> request) {
            super.onStart(request);
            n0.this.i();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<File> response) {
            n0 n0Var = n0.this;
            n0Var.a(n0Var.getContext(), response.body());
            m0.c(n0.this.getContext(), n0.this.getContext().getString(R.string.str_apk_download_finish));
        }
    }

    /* compiled from: UpgradeDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(String str);

        void onCancel();
    }

    public n0(@NonNull Context context, VersionBean versionBean) {
        this(context, (int) R.style.UpgradeDialog);
        this.f8403f = versionBean;
    }

    @Override // e.f.a.a.a
    public boolean a() {
        return false;
    }

    @Override // e.f.a.a.a
    public boolean b() {
        return false;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_version_upgrade;
    }

    public final void h() {
        this.j.setVisibility(4);
        this.k.setVisibility(0);
    }

    public final void i() {
        this.f8405h.setProgress(0);
        this.j.setVisibility(0);
        this.k.setVisibility(4);
        this.f8406i.setText(getContext().getString(R.string.str_wait_download_hint));
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        c(window);
        v.a("BL_DIALOG_VERSION_UPGRADE");
    }

    public final void c(Window window) {
        if (window != null) {
            try {
                this.f8399b = (CustomTextView) window.findViewById(R.id.tv_version_name);
                this.f8400c = (TextView) window.findViewById(R.id.tv_desc);
                this.f8400c.setAutoLinkMask(15);
                this.f8400c.setMovementMethod(ScrollingMovementMethod.getInstance());
                this.f8401d = (TextView) window.findViewById(R.id.btn_confirm);
                this.f8402e = (TextView) window.findViewById(R.id.btn_cancel);
                this.f8405h = (ProgressBar) window.findViewById(R.id.progress_bar);
                this.f8406i = (TextView) window.findViewById(R.id.tv_progress_hint);
                this.j = (LinearLayout) window.findViewById(R.id.progress_layout);
                this.k = (LinearLayout) window.findViewById(R.id.fun_layout);
                h();
                if (this.f8403f != null) {
                    if (!TextUtils.isEmpty(this.f8403f.getVersion())) {
                        this.f8399b.setText(String.format("V%s", this.f8403f.getVersion()));
                    }
                    if (!TextUtils.isEmpty(this.f8403f.getTips())) {
                        this.f8400c.setText(c0.a(this.f8403f.getTips().trim().replaceAll("#", IOUtils.LINE_SEPARATOR_UNIX), getContext().getResources().getColor(R.color.color_ffc100)));
                    }
                    if (this.f8403f.getMust() == 1) {
                        this.f8402e.setVisibility(8);
                    } else {
                        this.f8402e.setVisibility(0);
                    }
                    this.f8401d.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n0.this.a(view);
                        }
                    });
                    this.f8402e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.f.n
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            n0.this.b(view);
                        }
                    });
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public n0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(b bVar) {
        this.f8404g = bVar;
    }

    public /* synthetic */ void a(View view) {
        try {
            if (this.f8404g != null) {
                this.f8404g.a(this.f8403f.getApk());
            }
            a(n.a(this.f8403f.getApk()));
            v.a("BL_DIALOG_VERSION_UPGRADE_CONFIRM");
        } catch (Exception unused) {
            m0.c(getContext(), getContext().getString(R.string.str_apk_download_exception));
        }
    }

    public /* synthetic */ void b(View view) {
        b bVar = this.f8404g;
        if (bVar != null) {
            bVar.onCancel();
        }
        v.a("BL_DIALOG_VERSION_UPGRADE_CANCEL");
    }

    public final void a(String str) {
        File file = new File(e.c.a.b.f7932e);
        if (file.exists() || file.mkdirs()) {
            File file2 = new File(file, "boluoapp.apk");
            if (!file2.exists() || file2.delete()) {
                ((GetRequest) OkGo.get(str).tag("download_apk")).execute(new a(file.getAbsolutePath(), "boluoapp.apk"));
            } else {
                m0.c(getContext(), getContext().getString(R.string.str_apk_download_exception));
            }
        } else {
            m0.c(getContext(), getContext().getString(R.string.str_apk_download_exception));
        }
    }

    public final void a(Context context, File file) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
            if (Build.VERSION.SDK_INT >= 24) {
                Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file);
                intent.addFlags(3);
                intent.setDataAndType(uriForFile, "application/vnd.android.package-archive");
            } else {
                intent.setDataAndType(Uri.fromFile(file), "application/vnd.android.package-archive");
            }
            context.startActivity(intent);
            e.f.a.d.n0.a(context, "com.iboluo.boluovl");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
