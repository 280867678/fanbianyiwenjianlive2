package com.one.cucumber.utils;

import android.annotation.SuppressLint;
import android.app.DownloadManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.content.FileProvider;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.ScrollingMovementMethod;
import android.text.style.UnderlineSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.base.BaseActivity;
import com.one.cucumber.base.BaseApplication;
import com.one.cucumber.constants.C8911g;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.entity.BaseModel;
import com.one.cucumber.entity.UpdateInfo;
import com.one.cucumber.net.ResponseObserver;
import com.one.cucumber.net.net2.BaseModel2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.C8940b;
import com.one.cucumber.p292ui.video.AbstractC10557i;
import com.one.cucumber.widget.C11039f;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

/* renamed from: com.one.cucumber.utils.az */
/* loaded from: classes3.dex */
public class C10651az implements ResponseObserver {

    /* renamed from: b */
    private static C10651az f36179b = null;

    /* renamed from: c */
    private static final int f36180c = 0;

    /* renamed from: d */
    private static final int f36181d = 1;

    /* renamed from: e */
    private static final int f36182e = 2;

    /* renamed from: f */
    private static final int f36183f = 3;

    /* renamed from: g */
    private static final int f36184g = 4;

    /* renamed from: h */
    private static final int f36185h = 5;

    /* renamed from: i */
    private static final int f36186i = 6;

    /* renamed from: j */
    private static final int f36187j = 0;

    /* renamed from: k */
    private static final int f36188k = 1;

    /* renamed from: l */
    private static final int f36189l = 2;

    /* renamed from: E */
    private AbstractC10669b f36194E;

    /* renamed from: F */
    private Handler f36195F;

    /* renamed from: G */
    private UpdateInfo f36196G;

    /* renamed from: H */
    private AbstractC10557i f36197H;

    /* renamed from: I */
    private DownloadManager f36198I;

    /* renamed from: J */
    private long f36199J;

    /* renamed from: K */
    private Timer f36200K;

    /* renamed from: M */
    private RelativeLayout f36202M;

    /* renamed from: N */
    private RelativeLayout f36203N;

    /* renamed from: O */
    private TextView f36204O;

    /* renamed from: P */
    private TextView f36205P;

    /* renamed from: Q */
    private LinearLayout f36206Q;

    /* renamed from: R */
    private TextView f36207R;

    /* renamed from: S */
    private AbstractC10668a f36208S;

    /* renamed from: a */
    private Context f36213a;

    /* renamed from: n */
    private String f36215n;

    /* renamed from: o */
    private String f36216o;

    /* renamed from: p */
    private ProgressBar f36217p;

    /* renamed from: q */
    private TextView f36218q;

    /* renamed from: r */
    private ProgressDialog f36219r;

    /* renamed from: t */
    private int f36221t;

    /* renamed from: u */
    private int f36222u;

    /* renamed from: v */
    private boolean f36223v;

    /* renamed from: y */
    private String f36226y;

    /* renamed from: m */
    private int f36214m = 1;

    /* renamed from: s */
    private int f36220s = 0;

    /* renamed from: w */
    private String f36224w = "";

    /* renamed from: x */
    private String f36225x = "";

    /* renamed from: z */
    private int f36227z = 0;

    /* renamed from: A */
    private boolean f36190A = false;

    /* renamed from: B */
    private boolean f36191B = false;

    /* renamed from: C */
    private boolean f36192C = false;

    /* renamed from: D */
    private boolean f36193D = false;
    @SuppressLint({"HandlerLeak"})

    /* renamed from: L */
    private Handler f36201L = new Handler() { // from class: com.one.cucumber.utils.az.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                C10651az.this.m36442a(C10680c.m36346a(C8607R.string.no_sdcard), true);
            } else if (i != 1) {
                if (i == 2) {
                    C10651az.this.f36190A = false;
                    C10651az.this.f36191B = true;
                    C10651az.this.f36205P.setText("立即安装");
                    C10651az.this.f36206Q.setVisibility(0);
                    C10680c.m36304c(C10651az.this.f36224w);
                    if (C10651az.this.f36214m != 2) {
                        C10651az.this.m36441b();
                    }
                } else if (i == 3) {
                    C10651az.this.m36442a((String) message.obj, false);
                } else if (i == 4) {
                    C10651az.this.m36442a((String) message.obj, true);
                } else if (i == 6) {
                    C10651az.this.m36442a(C10680c.m36346a(C8607R.string.no_write_external_storage), true);
                }
            } else if (C10651az.this.f36217p != null) {
                C10651az.this.f36217p.setProgress(C10651az.this.f36220s);
                String str = (C10651az.this.f36221t / 1048576) + "M";
                String str2 = (C10651az.this.f36222u / 1048576) + "M";
                if (!"0M".equals(str2)) {
                    C10651az.this.f36218q.setText(str + "/" + str2);
                }
                if (C10651az.this.f36227z == 0 || C10651az.this.f36220s - C10651az.this.f36227z >= 1) {
                    C10651az azVar = C10651az.this;
                    azVar.f36227z = azVar.f36220s;
                }
            }
        }
    };

    /* renamed from: T */
    private TimerTask f36209T = new TimerTask() { // from class: com.one.cucumber.utils.az.14
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C10624ag.m36660a("test", "progressRunnable");
            DownloadManager.Query query = new DownloadManager.Query();
            query.setFilterById(C10651az.this.f36199J);
            Cursor query2 = C10651az.this.f36198I.query(query);
            if (query2 != null && query2.moveToNext()) {
                if (-1 != query2.getColumnIndex("bytes_so_far")) {
                    int i = query2.getInt(query2.getColumnIndexOrThrow("bytes_so_far"));
                    int i2 = query2.getInt(query2.getColumnIndexOrThrow("total_size"));
                    new DecimalFormat("0.00");
                    C10651az.this.f36220s = (int) ((i / i2) * 100.0f);
                    C10651az.this.f36221t = i;
                    C10651az.this.f36222u = i2;
                    C10651az.this.f36201L.sendEmptyMessage(1);
                } else if (query2.getInt(query2.getColumnIndex("status")) == 16) {
                    C10651az.this.f36207R.setText("官网下载");
                    C10651az.this.f36207R.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.utils.az.14.1
                        @Override // android.view.View.OnClickListener
                        public void onClick(View view) {
                            C10680c.m36327a(C10633an.m36595a().m36553q().getHome_website());
                        }
                    });
                    C10651az.this.f36205P.setText("重新下载");
                    C10651az.this.f36206Q.setVisibility(0);
                }
                query2.close();
            }
        }
    };

    /* renamed from: U */
    private BroadcastReceiver f36210U = new BroadcastReceiver() { // from class: com.one.cucumber.utils.az.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            C10624ag.m36660a("test", "checkStatus onReceive:");
            C10651az.this.m36410m();
        }
    };

    /* renamed from: V */
    private Runnable f36211V = new Runnable() { // from class: com.one.cucumber.utils.az.3
        /* JADX WARN: Can't wrap try/catch for region: R(6:172|9|(8:10|(2:12|(2:179|14)(1:15))|178|16|(3:177|18|(1:20))(1:21)|170|23|(2:168|27))|170|23|(0)) */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x01c1, code lost:
            if (r6 == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:123:0x01fa, code lost:
            if (r6 == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:124:0x01fc, code lost:
            r6.disconnect();
         */
        /* JADX WARN: Code restructure failed: missing block: B:125:0x01ff, code lost:
            r15.f36239a.f36190A = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:126:0x0204, code lost:
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x009f, code lost:
            r1.printStackTrace();
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ac, code lost:
            if (r6 != null) goto L124;
         */
        /* JADX WARN: Code restructure failed: missing block: B:74:0x011c, code lost:
            if (r6 == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:86:0x0153, code lost:
            if (r6 == null) goto L125;
         */
        /* JADX WARN: Code restructure failed: missing block: B:98:0x018a, code lost:
            if (r6 == null) goto L125;
         */
        /* JADX WARN: Removed duplicated region for block: B:138:0x021d  */
        /* JADX WARN: Removed duplicated region for block: B:155:0x0213 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:164:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:168:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 552
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.one.cucumber.utils.C10651az.RunnableC106603.run():void");
        }
    };

    /* renamed from: W */
    private DialogInterface.OnKeyListener f36212W = new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.utils.az.4
        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            if (i == 4 && keyEvent.getAction() == 0) {
                dialogInterface.dismiss();
                C10651az.this.f36223v = true;
                if (C10651az.this.f36194E != null) {
                    C10651az.this.f36194E.m36392a();
                }
                if (C10651az.this.f36214m == 2) {
                    C10680c.m36262v();
                } else {
                    C10651az.this.m36441b();
                }
            }
            return true;
        }
    };

    /* renamed from: com.one.cucumber.utils.az$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10668a {
        /* renamed from: a */
        void mo36393a(int i);
    }

    /* renamed from: com.one.cucumber.utils.az$b */
    /* loaded from: classes4.dex */
    public interface AbstractC10669b {
        /* renamed from: a */
        void m36392a();
    }

    /* renamed from: o */
    private void m36406o() {
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleRequestCancel(Message message) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36442a(String str, boolean z) {
        if (z) {
            m36436b(str, z);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C10650ay.m36466a(str, 0);
        }
        if (this.f36214m == 2) {
            this.f36223v = true;
            AbstractC10669b bVar = this.f36194E;
            if (bVar != null) {
                bVar.m36392a();
            }
            C10680c.m36262v();
            return;
        }
        m36441b();
    }

    /* renamed from: b */
    private void m36436b(String str, boolean z) {
        if (((BaseActivity) this.f36213a).isDestroyed()) {
            C10650ay.m36467a(str);
            m36441b();
            return;
        }
        final C11039f fVar = new C11039f(this.f36213a);
        fVar.m34892a("重新下载新版本");
        if (TextUtils.isEmpty(str)) {
            fVar.m34884b("下载过程中出现异常，是否重新下载？");
        } else {
            fVar.m34884b(str);
        }
        fVar.m34888a(false);
        if (this.f36214m == 2) {
            fVar.m34874f(2);
            fVar.setOnKeyListener(this.f36212W);
        } else {
            fVar.m34895a(C8607R.string.cancel, new View.OnClickListener() { // from class: com.one.cucumber.utils.az.7
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    C10651az.this.f36192C = false;
                    fVar.m34881c();
                    if (C10651az.this.f36194E != null) {
                        C10651az.this.f36194E.m36392a();
                    }
                    C10651az.this.m36441b();
                }
            });
        }
        fVar.m34883b("重新下载", new View.OnClickListener() { // from class: com.one.cucumber.utils.az.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10651az.this.m36444a(fVar);
            }
        });
    }

    /* renamed from: a */
    public static C10651az m36458a() {
        if (f36179b == null) {
            f36179b = new C10651az();
        }
        C10651az azVar = f36179b;
        azVar.f36223v = false;
        return azVar;
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: a */
    public void m36456a(Context context, final boolean z, final boolean z2, AbstractC10557i iVar, AbstractC10668a aVar) {
        this.f36193D = z2;
        this.f36208S = aVar;
        this.f36197H = iVar;
        if (this.f36190A) {
            C10650ay.m36471a(C8607R.string.version_update_downloading, 0);
            return;
        }
        this.f36213a = context;
        if (z2 && !this.f36192C) {
            ProgressDialog progressDialog = this.f36219r;
            if (progressDialog == null) {
                this.f36219r = ProgressDialog.show(this.f36213a, null, C10680c.m36346a(C8607R.string.version_update_loading), true, true);
                this.f36219r.setCanceledOnTouchOutside(false);
                this.f36219r.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.one.cucumber.utils.-$$Lambda$az$f6cVDkkKrvpx7QNI7nMYtGmQuu8
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                        boolean a;
                        a = C10651az.this.m36455a(dialogInterface, i, keyEvent);
                        return a;
                    }
                });
            } else if (progressDialog.isShowing()) {
                return;
            }
        }
        if (!this.f36192C) {
            this.f36191B = false;
            this.f36192C = true;
            this.f36195F = new Handler() { // from class: com.one.cucumber.utils.az.9
                @Override // android.os.Handler
                public void handleMessage(Message message) {
                    if (C10651az.this.f36219r == null || C10651az.this.f36219r.isShowing()) {
                        if (z2 && C10651az.this.f36219r != null) {
                            C10651az.this.f36219r.dismiss();
                            C10651az.this.f36219r = null;
                        }
                        C10651az.this.f36196G = (UpdateInfo) message.obj;
                        if (C10651az.this.f36196G == null) {
                            C10651az.this.m36427e();
                            if (C10651az.this.f36208S != null) {
                                C10651az.this.f36208S.mo36393a(1);
                                return;
                            }
                            return;
                        }
                        if (C10651az.this.f36196G.getViewIsEffective() == 1 && C10651az.this.f36197H != null) {
                            C10624ag.m36660a("jinmu", "版本升级的回调触发");
                            C10651az.this.f36197H.mo35459a(true, C10651az.this.f36196G.getExtrViewMsg());
                        }
                        C10651az azVar = C10651az.this;
                        azVar.f36214m = azVar.f36196G.getState();
                        if (C10651az.this.f36214m == 0) {
                            C10651az.this.m36424f();
                            if (C10651az.this.f36208S != null) {
                                C10651az.this.f36208S.mo36393a(1);
                                return;
                            }
                            return;
                        }
                        C10651az azVar2 = C10651az.this;
                        azVar2.f36215n = azVar2.f36196G.getVersion();
                        C10624ag.m36660a("jinmu", "version=" + C10651az.this.f36215n);
                        C10651az azVar3 = C10651az.this;
                        azVar3.f36216o = azVar3.f36196G.getAppLink();
                        if (message.what != 5) {
                            return;
                        }
                        if (C10680c.m36324a(C10680c.m36265t(), C10651az.this.f36215n)) {
                            BaseApplication.getInstance().setUpdate(true);
                            if (z) {
                                if (!C10651az.this.m36420h()) {
                                    if (C10651az.this.f36208S != null) {
                                        C10651az.this.f36208S.mo36393a(1);
                                        return;
                                    }
                                    return;
                                } else if (C10651az.this.m36418i()) {
                                    C10651az.this.f36201L.sendEmptyMessage(2);
                                    if (C10651az.this.f36214m == 1 && C10651az.this.f36194E != null) {
                                        C10651az.this.f36194E.m36392a();
                                    }
                                    if (C10651az.this.f36208S != null) {
                                        C10651az.this.f36208S.mo36393a(1);
                                        return;
                                    }
                                    return;
                                }
                            }
                            C10651az azVar4 = C10651az.this;
                            C11039f a = azVar4.m36457a(azVar4.f36213a, C10651az.this.f36196G);
                            if (a != null) {
                                a.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.one.cucumber.utils.az.9.1
                                    @Override // android.content.DialogInterface.OnDismissListener
                                    public void onDismiss(DialogInterface dialogInterface) {
                                        if (C10651az.this.f36208S != null) {
                                            C10651az.this.f36208S.mo36393a(1);
                                        }
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        BaseApplication.getInstance().setUpdate(false);
                        C10651az.this.m36424f();
                        if (C10651az.this.f36208S != null) {
                            C10651az.this.f36208S.mo36393a(1);
                            return;
                        }
                        return;
                    }
                    C10651az.this.m36427e();
                }
            };
            m36422g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ boolean m36455a(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 0) {
            this.f36219r.dismiss();
            this.f36192C = false;
            this.f36219r = null;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m36427e() {
        if (this.f36193D) {
            C10650ay.m36472a(C8607R.string.version_update_fail);
        }
        m36441b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m36424f() {
        if (this.f36193D) {
            C10650ay.m36471a(C8607R.string.current_new_version, 0);
        }
        m36441b();
    }

    /* renamed from: g */
    private void m36422g() {
        C8940b.m41304b(C8915i.f29363i, UpdateInfo.class).m41253a(new RequestCallback<UpdateInfo>() { // from class: com.one.cucumber.utils.az.10
            @Override // com.one.cucumber.net.net2.RequestCallback
            public void onSuccess(BaseModel2<UpdateInfo> baseModel2, boolean z) {
                if (baseModel2.dataList.size() <= 0) {
                    C10651az.this.m36441b();
                    return;
                }
                Message message = new Message();
                message.what = 5;
                message.obj = baseModel2.dataList.get(0);
                C10651az.this.f36195F.sendMessage(message);
            }
        });
    }

    @SuppressLint({"InflateParams"})
    /* renamed from: a */
    public C11039f m36457a(Context context, final UpdateInfo updateInfo) {
        float f;
        this.f36213a = context;
        final C11039f fVar = new C11039f(this.f36213a);
        fVar.m34882b(false);
        fVar.m34898a();
        fVar.m34897a(this.f36213a.getResources().getColor(C8607R.color.transparent));
        View inflate = LayoutInflater.from(this.f36213a).inflate(C8607R.C8611layout.dialog_update_description_layout, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(C8607R.C8610id.tv_version);
        TextView textView2 = (TextView) inflate.findViewById(C8607R.C8610id.tv_description);
        this.f36205P = (TextView) inflate.findViewById(C8607R.C8610id.tv_confirm);
        this.f36207R = (TextView) inflate.findViewById(C8607R.C8610id.tv_cancel);
        this.f36218q = (TextView) inflate.findViewById(C8607R.C8610id.update_progress_text);
        this.f36203N = (RelativeLayout) inflate.findViewById(C8607R.C8610id.rl_update_info);
        this.f36202M = (RelativeLayout) inflate.findViewById(C8607R.C8610id.rl_update_progress);
        this.f36204O = (TextView) inflate.findViewById(C8607R.C8610id.update_progress_content);
        this.f36217p = (ProgressBar) inflate.findViewById(C8607R.C8610id.progress);
        this.f36206Q = (LinearLayout) inflate.findViewById(C8607R.C8610id.ll_button);
        TextView textView3 = (TextView) inflate.findViewById(C8607R.C8610id.tv_web_info);
        SpannableString spannableString = new SpannableString("注：系统提示病毒禁止安装解决方案*");
        spannableString.setSpan(new UnderlineSpan(), 0, 17, 0);
        textView3.setText(spannableString);
        ((TextView) inflate.findViewById(C8607R.C8610id.tv_website)).setText("最新官网:" + C10633an.m36595a().m36553q().getHome_website());
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.utils.az.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C10624ag.m36660a("test", "to info:" + C10633an.m36595a().m36553q().getHome_website() + "/#/andProcess");
                StringBuilder sb = new StringBuilder();
                sb.append(C10633an.m36595a().m36553q().getHome_website());
                sb.append("/#/andProcess");
                C10680c.m36327a(sb.toString());
            }
        });
        TextView textView4 = (TextView) inflate.findViewById(C8607R.C8610id.tv_upgrade_reward_des);
        int i = this.f36214m;
        if (i != 2 && i == 1) {
            this.f36207R.setVisibility(0);
        }
        if (!TextUtils.isEmpty(updateInfo.getPkgSize())) {
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            try {
                f = Float.parseFloat(updateInfo.getPkgSize());
            } catch (NumberFormatException e) {
                e.printStackTrace();
                f = 0.0f;
            }
            if (f > 0.0f) {
                this.f36226y = decimalFormat.format((f / 1024.0f) / 1024.0f) + "MB";
            }
        }
        if (this.f36226y != null) {
            textView.setText("最新版本：" + this.f36215n + ConstantUtils.PLACEHOLDER_STR_ONE + this.f36226y);
        } else {
            textView.setText("最新版本：" + this.f36215n + ConstantUtils.PLACEHOLDER_STR_ONE);
        }
        textView2.setMovementMethod(new ScrollingMovementMethod());
        textView2.setText(updateInfo.getDetail());
        fVar.m34894a(inflate);
        fVar.setOnKeyListener(this.f36212W);
        this.f36205P.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.utils.az.12
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                C11039f fVar2;
                if (C10651az.this.f36191B) {
                    C10680c.m36304c(C10651az.this.f36224w);
                    return;
                }
                if (updateInfo.getViewIsEffective() == 1) {
                    C10633an.m36595a().m36582a(C8911g.f29047ah, updateInfo.getExtrViewMsg());
                    C10633an.m36595a().m36582a(C8911g.f29048ai, C10651az.this.f36215n);
                }
                UpdateInfo updateInfo2 = updateInfo;
                if (updateInfo2 != null && (fVar2 = fVar) != null) {
                    C10651az.this.m36454a(updateInfo2, fVar2);
                }
            }
        });
        this.f36207R.setOnClickListener(new View.OnClickListener() { // from class: com.one.cucumber.utils.az.13
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (C10651az.this.f36214m == 2) {
                    C10680c.m36262v();
                } else if (C10651az.this.f36214m == 1) {
                    C10651az.this.f36192C = false;
                    fVar.m34881c();
                    if (C10651az.this.f36194E != null) {
                        C10651az.this.f36194E.m36392a();
                    }
                    C10651az.this.m36441b();
                }
            }
        });
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36454a(UpdateInfo updateInfo, C11039f fVar) {
        if (!C10680c.m36318b() || ActivityCompat.checkSelfPermission(this.f36213a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0) {
            m36444a(fVar);
        } else {
            m36435c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m36444a(C11039f fVar) {
        AbstractC10669b bVar;
        this.f36192C = false;
        if (m36418i()) {
            this.f36201L.sendEmptyMessage(2);
            if (this.f36214m == 1 && (bVar = this.f36194E) != null) {
                bVar.m36392a();
            }
        } else if (m36420h()) {
            int i = this.f36214m;
            if (i == 2) {
                m36416j();
            } else if (i == 1) {
                AbstractC10669b bVar2 = this.f36194E;
                if (bVar2 != null) {
                    bVar2.m36392a();
                }
                m36414k();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public boolean m36420h() {
        String str = "cucumber_" + this.f36215n + ".apk";
        String str2 = "cucumber_" + this.f36215n + ".tmp";
        if (C10723w.m36050a()) {
            File d = C10723w.m36025d();
            if (d.exists() || d.mkdirs()) {
                this.f36224w = C10723w.m36025d().getAbsolutePath() + File.separator + str;
                this.f36225x = C10723w.m36025d().getAbsolutePath() + File.separator + str2;
            } else {
                this.f36201L.sendEmptyMessage(6);
                return false;
            }
        }
        String str3 = this.f36224w;
        if (str3 != null && str3 != "") {
            return true;
        }
        this.f36201L.sendEmptyMessage(0);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public boolean m36418i() {
        return new File(this.f36224w).exists();
    }

    /* renamed from: j */
    private void m36416j() {
        this.f36203N.setVisibility(8);
        this.f36202M.setVisibility(0);
        this.f36206Q.setVisibility(8);
        m36412l();
    }

    /* renamed from: k */
    private void m36414k() {
        if (TextUtils.isEmpty(this.f36216o)) {
            Handler handler = this.f36201L;
            handler.sendMessage(handler.obtainMessage(3, C10680c.m36346a(C8607R.string.invalid_url)));
            return;
        }
        RelativeLayout relativeLayout = this.f36203N;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
            this.f36202M.setVisibility(0);
            this.f36206Q.setVisibility(8);
        }
        m36412l();
    }

    /* renamed from: l */
    private void m36412l() {
        this.f36190A = true;
        m36443a(this.f36216o);
    }

    /* renamed from: a */
    private void m36443a(String str) {
        C10624ag.m36660a("test", "downloadAPK checkStatus url：" + str);
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(str));
        request.setAllowedOverRoaming(false);
        request.setNotificationVisibility(0);
        request.setTitle(C10680c.m36314b(this.f36213a));
        request.setDescription(this.f36213a.getString(C8607R.string.version_update_downloading));
        request.setVisibleInDownloadsUi(true);
        request.setDestinationUri(Uri.fromFile(new File(this.f36225x)));
        this.f36213a.registerReceiver(this.f36210U, new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE"));
        if (this.f36198I == null) {
            this.f36198I = (DownloadManager) this.f36213a.getSystemService(C10723w.f36409h);
        }
        DownloadManager downloadManager = this.f36198I;
        if (downloadManager != null) {
            this.f36199J = downloadManager.enqueue(request);
        }
        this.f36200K = new Timer();
        this.f36200K.schedule(this.f36209T, 0L, 1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public void m36410m() {
        int i;
        DownloadManager.Query query = new DownloadManager.Query();
        query.setFilterById(this.f36199J);
        Cursor query2 = this.f36198I.query(query);
        C10624ag.m36660a("test", "checkStatus cursor:" + query2);
        if (query2.moveToFirst() && (i = query2.getInt(query2.getColumnIndex("status"))) != 1 && i != 2 && i != 4) {
            if (i == 8) {
                if (new File(this.f36225x).renameTo(new File(this.f36224w))) {
                    this.f36201L.sendEmptyMessage(2);
                }
                this.f36200K.cancel();
                this.f36200K = null;
                query2.close();
            } else if (i == 16) {
                Handler handler = this.f36201L;
                handler.sendMessage(handler.obtainMessage(4, C10680c.m36346a(C8607R.string.download_error)));
                query2.close();
                this.f36213a.unregisterReceiver(this.f36210U);
            }
        }
    }

    /* renamed from: n */
    private void m36408n() {
        Uri uri;
        File file = new File(this.f36224w);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        if (C10680c.m36306c()) {
            Context context = this.f36213a;
            uri = FileProvider.getUriForFile(context, C10680c.m36263u() + ".apkProvider", file);
        } else {
            uri = Uri.fromFile(file);
        }
        intent.setDataAndType(uri, "application/vnd.android.package-archive");
        intent.addFlags(805306368);
        PendingIntent.getActivity(this.f36213a, 0, intent, 0);
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public void handleResponse(Message message) {
        BaseModel baseModel = (BaseModel) message.obj;
        ArrayList arrayList = (ArrayList) baseModel.obj;
        if (arrayList == null && arrayList.size() == 0) {
            m36441b();
            return;
        }
        Message message2 = new Message();
        message2.what = 5;
        message2.obj = (UpdateInfo) arrayList.get(0);
        this.f36195F.sendMessage(message2);
        C10624ag.m36660a("UpdateManager", baseModel.result);
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleResponseError(Message message) {
        ProgressDialog progressDialog = this.f36219r;
        if (progressDialog != null) {
            progressDialog.dismiss();
            this.f36219r = null;
        }
        this.f36192C = false;
        m36441b();
        return this.f36193D;
    }

    @Override // com.one.cucumber.net.ResponseObserver
    public boolean handleTokenTimeOut(Message message) {
        handleResponseError(null);
        return true;
    }

    public void setExitListener(AbstractC10669b bVar) {
        this.f36194E = bVar;
    }

    /* renamed from: b */
    public void m36441b() {
        m36406o();
        this.f36190A = false;
        this.f36192C = false;
        this.f36223v = true;
        this.f36213a = null;
        f36179b = null;
    }

    /* renamed from: c */
    public void m36435c() {
        String string = this.f36213a.getResources().getString(C8607R.string.storage_permission_tip);
        final C11039f fVar = new C11039f(this.f36213a);
        fVar.m34874f(0);
        fVar.m34884b(string);
        fVar.m34883b("去设置", new View.OnClickListener() { // from class: com.one.cucumber.utils.az.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.m34881c();
                C10651az.this.m36431d();
            }
        });
        fVar.m34889a("取消", new View.OnClickListener() { // from class: com.one.cucumber.utils.az.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                fVar.m34881c();
            }
        });
    }

    /* renamed from: d */
    public void m36431d() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.parse("package:" + this.f36213a.getPackageName()));
        this.f36213a.startActivity(intent);
    }
}
