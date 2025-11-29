package com.one.cucumber.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.annotation.AbstractC0208af;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.blankj.utilcode.util.C3706w;
import com.one.cucumber.C8607R;
import com.one.cucumber.retrofit.AbstractC9303b;
import com.one.cucumber.retrofit.C9326o;
import com.one.cucumber.utils.C10716t;
import com.one.cucumber.widget.CircleProgress;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.AbstractC19979ae;
import retrofit2.AbstractC21751c;
import retrofit2.AbstractC21755e;
import retrofit2.C21806r;

/* renamed from: com.one.cucumber.utils.t */
/* loaded from: classes4.dex */
public class C10716t {

    /* renamed from: b */
    private static final String f36384b = "DownloadUtil";

    /* renamed from: c */
    private static String f36385c = Environment.getExternalStorageDirectory() + "/DCIM/Camera";

    /* renamed from: a */
    protected AbstractC9303b f36386a;

    /* renamed from: d */
    private AbstractC21751c<AbstractC19979ae> f36387d;

    /* renamed from: e */
    private File f36388e;

    /* renamed from: f */
    private Thread f36389f;

    /* renamed from: g */
    private String f36390g;

    /* renamed from: h */
    private boolean f36391h = false;

    /* renamed from: com.one.cucumber.utils.t$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10720a {
        void close();
    }

    public C10716t() {
        if (this.f36386a == null) {
            this.f36386a = C9326o.m40403a().m40401b();
        }
    }

    /* renamed from: a */
    public void m36081a(String str, String str2, final long j, final AbstractC10715s sVar) {
        this.f36390g = f36385c + "/" + str2 + str.substring(str.lastIndexOf("."));
        if (TextUtils.isEmpty(this.f36390g)) {
            C10624ag.m36653d(f36384b, "downloadVideo: 存储路径为空了");
            return;
        }
        this.f36388e = new File(this.f36390g);
        if (this.f36391h && C3706w.m58090a(this.f36388e)) {
            C3706w.m58072b(this.f36388e, new File(f36385c + "/" + str2 + System.currentTimeMillis() + str.substring(str.lastIndexOf("."))));
            sVar.mo36069a(this.f36390g);
        } else if (C3706w.m58090a(this.f36388e) || !C3706w.m58051e(this.f36388e)) {
            if (C3706w.m58090a(this.f36388e)) {
                sVar.mo36069a(this.f36390g);
            } else {
                sVar.mo36068b();
            }
        } else if (this.f36386a == null) {
            C10624ag.m36653d(f36384b, "downloadVideo: 下载接口为空了");
        } else {
            String c = C10700h.m36195a().m36183c(str);
            AbstractC9303b bVar = this.f36386a;
            this.f36387d = bVar.m40443b(c + str);
            this.f36387d.mo355a(new AbstractC21755e<AbstractC19979ae>() { // from class: com.one.cucumber.utils.t.1
                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo364a(@AbstractC0208af AbstractC21751c<AbstractC19979ae> cVar, @AbstractC0208af final C21806r<AbstractC19979ae> rVar) {
                    C10716t.this.f36389f = new Thread() { // from class: com.one.cucumber.utils.t.1.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            super.run();
                            C10716t.this.m36080a(rVar, C10716t.this.f36388e, j, sVar);
                        }
                    };
                    C10716t.this.f36389f.start();
                }

                @Override // retrofit2.AbstractC21755e
                /* renamed from: a */
                public void mo365a(AbstractC21751c<AbstractC19979ae> cVar, Throwable th) {
                    C10716t tVar = C10716t.this;
                    tVar.m36082a(tVar.f36390g);
                    sVar.mo36068b();
                }
            });
        }
    }

    /* renamed from: a */
    public void m36082a(String str) {
        C3706w.m58043h(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.lang.String] */
    /* renamed from: a */
    public void m36080a(C21806r<AbstractC19979ae> rVar, File file, long j, AbstractC10715s sVar) {
        Throwable th;
        Exception e;
        long j2;
        FileOutputStream fileOutputStream;
        sVar.mo36076a();
        if (rVar == 0 || rVar.m288f() == null) {
            m36082a(this.f36390g);
            sVar.mo36068b();
            return;
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                long b = ((AbstractC19979ae) rVar.m288f()).mo343b();
                j2 = 0;
                if (b > 0) {
                    j = b;
                }
                if (j <= 0) {
                    j = 1048576;
                }
                rVar = ((AbstractC19979ae) rVar.m288f()).m8499d();
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            rVar = null;
        } catch (Throwable th3) {
            th = th3;
            rVar = 0;
        }
        try {
            byte[] bArr = new byte[1024];
            int i = 0;
            while (true) {
                int read = rVar.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                    j2 += read;
                    int min = Math.min(100, (int) ((100 * j2) / j));
                    if (min > i) {
                        sVar.mo36075a(min);
                        i = min;
                    }
                } else {
                    try {
                        break;
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                }
            }
            fileOutputStream.close();
            if (rVar != 0) {
                try {
                    rVar.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            sVar.mo36069a(this.f36390g);
        } catch (Exception e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            if (rVar != null) {
                try {
                    rVar.close();
                } catch (IOException e8) {
                    e8.printStackTrace();
                }
            }
            rVar = this.f36390g;
            m36082a((String) rVar);
            sVar.mo36068b();
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e9) {
                    e9.printStackTrace();
                }
            }
            if (rVar != 0) {
                try {
                    rVar.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            m36082a(this.f36390g);
            sVar.mo36068b();
            throw th;
        }
    }

    /* renamed from: a */
    public void m36087a(Context context, String str, String str2, long j, AbstractC10715s sVar) {
        m36086a(context, str, str2, j, sVar, null);
    }

    /* renamed from: a */
    public void m36086a(Context context, String str, String str2, long j, AbstractC10715s sVar, final AbstractC10720a aVar) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            C10650ay.m36467a("url错误");
        } else if (j <= 0) {
            C10650ay.m36467a("文件大小有误");
        } else {
            View inflate = LayoutInflater.from(context).inflate(C8607R.C8611layout.layout_download, (ViewGroup) null);
            final AlertDialog create = new AlertDialog.Builder(context).setView(inflate).create();
            create.setCancelable(false);
            create.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            CircleProgress circleProgress = (CircleProgress) inflate.findViewById(C8607R.C8610id.pb_loading);
            create.show();
            WindowManager.LayoutParams attributes = create.getWindow().getAttributes();
            double b = C10714r.m36109b();
            Double.isNaN(b);
            attributes.height = (int) (b * 0.8d);
            double b2 = C10714r.m36109b();
            Double.isNaN(b2);
            attributes.width = (int) (b2 * 0.8d);
            create.getWindow().setAttributes(attributes);
            ((ImageView) inflate.findViewById(C8607R.C8610id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.utils.-$$Lambda$t$LtYP_v5pk-L6jK5uvK8TUgruQCc
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C10716t.this.m36088a(create, aVar, view);
                }
            });
            m36081a(str, str2, j, new C107192(circleProgress, sVar, create, context));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m36088a(AlertDialog alertDialog, AbstractC10720a aVar, View view) {
        alertDialog.dismiss();
        if (aVar != null) {
            m36082a(this.f36390g);
            aVar.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.utils.t$2 */
    /* loaded from: classes4.dex */
    public class C107192 implements AbstractC10715s {

        /* renamed from: a */
        final /* synthetic */ CircleProgress f36397a;

        /* renamed from: b */
        final /* synthetic */ AbstractC10715s f36398b;

        /* renamed from: c */
        final /* synthetic */ AlertDialog f36399c;

        /* renamed from: d */
        final /* synthetic */ Context f36400d;

        C107192(CircleProgress circleProgress, AbstractC10715s sVar, AlertDialog alertDialog, Context context) {
            this.f36397a = circleProgress;
            this.f36398b = sVar;
            this.f36399c = alertDialog;
            this.f36400d = context;
        }

        @Override // com.one.cucumber.utils.AbstractC10715s
        /* renamed from: a */
        public void mo36076a() {
            CircleProgress circleProgress = this.f36397a;
            final AbstractC10715s sVar = this.f36398b;
            circleProgress.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$t$2$4QuY_r0cYEC0VUUOxtZRALJHHlU
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC10715s.this.mo36076a();
                }
            });
        }

        @Override // com.one.cucumber.utils.AbstractC10715s
        /* renamed from: a */
        public void mo36075a(final int i) {
            final CircleProgress circleProgress = this.f36397a;
            final AbstractC10715s sVar = this.f36398b;
            circleProgress.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$t$2$rMMtHKYVCvrlzPJ6GFZKvsnW89A
                @Override // java.lang.Runnable
                public final void run() {
                    C10716t.C107192.m36070a(CircleProgress.this, i, sVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m36070a(CircleProgress circleProgress, int i, AbstractC10715s sVar) {
            circleProgress.setProgress(i);
            sVar.mo36075a(i);
        }

        @Override // com.one.cucumber.utils.AbstractC10715s
        /* renamed from: a */
        public void mo36069a(final String str) {
            CircleProgress circleProgress = this.f36397a;
            final AlertDialog alertDialog = this.f36399c;
            final AbstractC10715s sVar = this.f36398b;
            circleProgress.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$t$2$QJnapAOlEra90Vo8L8DFEysDXFc
                @Override // java.lang.Runnable
                public final void run() {
                    C10716t.C107192.this.m36073a(alertDialog, sVar, str);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m36073a(AlertDialog alertDialog, AbstractC10715s sVar, String str) {
            alertDialog.dismiss();
            sVar.mo36069a(str);
            m36067c();
        }

        /* renamed from: c */
        private void m36067c() {
            if (Build.VERSION.SDK_INT >= 19) {
                Context context = this.f36400d;
                String[] strArr = {C10716t.this.f36388e.getAbsolutePath()};
                final Context context2 = this.f36400d;
                MediaScannerConnection.scanFile(context, strArr, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.one.cucumber.utils.-$$Lambda$t$2$trCmdizrsZ7X8DJzA4bhI_q60Jg
                    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                    public final void onScanCompleted(String str, Uri uri) {
                        C10716t.C107192.m36072a(context2, str, uri);
                    }
                });
                return;
            }
            this.f36400d.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.fromFile(new File(C10716t.this.f36388e.getParent()).getAbsoluteFile())));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m36072a(Context context, String str, Uri uri) {
            Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(uri);
            context.sendBroadcast(intent);
        }

        @Override // com.one.cucumber.utils.AbstractC10715s
        /* renamed from: b */
        public void mo36068b() {
            CircleProgress circleProgress = this.f36397a;
            final AlertDialog alertDialog = this.f36399c;
            final AbstractC10715s sVar = this.f36398b;
            circleProgress.post(new Runnable() { // from class: com.one.cucumber.utils.-$$Lambda$t$2$azG4YdJ7vH0HCHnUY8rSj1BVAPM
                @Override // java.lang.Runnable
                public final void run() {
                    C10716t.C107192.m36074a(alertDialog, sVar);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ void m36074a(AlertDialog alertDialog, AbstractC10715s sVar) {
            alertDialog.dismiss();
            sVar.mo36068b();
        }
    }

    /* renamed from: b */
    public static boolean m36078b(String str) {
        return new File(f36385c + "/" + str + ".gif").exists();
    }
}
