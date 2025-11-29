package com;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Application;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.util.AndroidRuntimeException;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import arm.a5;
import arm.model.single.CardInfo;
import arm.model.soft.SoftInfo;
import arm.x4;
import arm.y4;
import com.amazonaws.mobileconnectors.p091s3.transferutility.TransferTable;
import com.umeng.socialize.net.utils.C16443b;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ۖۢۖۢۖۢۢۖۖۢۢۖۖۢۢۖۢۖۖۢۢۖۖۢۢۢۢۖۢۢ */
@SuppressLint({"StaticFieldLeak"})
/* renamed from: com.rF */
/* loaded from: classes6.dex */
public class C11426rF {

    /* renamed from: i */
    public static final AtomicReference<x4> f39110i = new AtomicReference<>();

    /* renamed from: a */
    public final String f39111a = C11426rF.class.getSimpleName();

    /* renamed from: b */
    public final AtomicReference<Activity> f39112b = new AtomicReference<>();

    /* renamed from: c */
    public final AtomicReference<SoftInfo> f39113c = new AtomicReference<>();

    /* renamed from: d */
    public final AtomicBoolean f39114d = new AtomicBoolean(false);

    /* renamed from: e */
    public final AtomicBoolean f39115e = new AtomicBoolean(false);

    /* renamed from: f */
    public final AtomicBoolean f39116f = new AtomicBoolean(false);

    /* renamed from: g */
    public final AtomicReference<String> f39117g = new AtomicReference<>();

    /* renamed from: h */
    public Locale f39118h;

    /* renamed from: a */
    public static /* synthetic */ void m33629a(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
    }

    /* renamed from: a */
    public static /* synthetic */ void m33628a(View view) {
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: a */
    public static /* synthetic */ void m33614a(C7732jY jYVar, View view, AlertDialog alertDialog, View view2) {
        if (jYVar.getDialogStyle().intValue() == 4) {
            C11399qf qfVar = (C11399qf) view.findViewWithTag("video");
            qfVar.m33682d();
            qfVar.setVisibility(8);
        }
        alertDialog.dismiss();
    }

    /* renamed from: b */
    public static /* synthetic */ void m33609b(DialogInterface dialogInterface, int i) {
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: b */
    public static /* synthetic */ void m33608b(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
    }

    /* renamed from: b */
    public static /* synthetic */ void m33607b(View view) {
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: c */
    public static C11426rF m33600c() {
        C11426rF rFVar;
        if (f39110i.get() != null) {
            return f39110i.get();
        }
        synchronized (C11426rF.class) {
            f39110i.set(new C11426rF());
            rFVar = f39110i.get();
        }
        return rFVar;
    }

    /* renamed from: c */
    public static /* synthetic */ void m33597c(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        mediaPlayer.setLooping(true);
    }

    /* renamed from: c */
    public static /* synthetic */ void m33596c(View view) {
        System.exit(0);
        Process.killProcess(Process.myPid());
    }

    /* renamed from: a */
    public C11426rF m33633a(Activity activity) {
        this.f39112b.set(activity);
        Locale locale = activity.getResources().getConfiguration().locale;
        this.f39118h = locale;
        if (locale == null) {
            this.f39118h = new Locale("unknown");
        }
        return this;
    }

    /* renamed from: a */
    public final void m33636a() {
        ViewGroup viewGroup = (ViewGroup) this.f39112b.get().getWindow().getDecorView();
        if (viewGroup.findViewWithTag("arm") != null) {
            viewGroup.removeView(viewGroup.findViewWithTag("arm"));
        }
    }

    @SuppressLint({"PrivateApi", "DiscouragedPrivateApi"})
    /* renamed from: a */
    public final void m33635a(int i) {
        this.f39117g.get();
        if (EnumC3450at.Custom.isSet(this.f39113c.get().getData().getHandle()) && this.f39113c.get().getData().getSoftCustom() != null && this.f39113c.get().getData().getSoftCustom().getCustomInvokeMode().intValue() == 1) {
            C5165fw.m52404a(this.f39113c.get().getData().getSoftCustom(), this.f39112b.get());
        }
        Application application = this.f39112b.get().getApplication();
        Handler handler = new Handler();
        handler.postDelayed(new RunnableC11425rE(this, application, i, handler), 60000L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
        if (r5.resolveActivity(r4.f39112b.get().getPackageManager()) != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
        r4.f39112b.get().startActivity(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005b, code lost:
        android.widget.Toast.makeText(r4.f39112b.get(), com.C11458rl.m33488c(r4.f39118h), 1).show();
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0098, code lost:
        if (r5.resolveActivity(r4.f39112b.get().getPackageManager()) != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00c5, code lost:
        if (r5.resolveActivity(r4.f39112b.get().getPackageManager()) != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00f7, code lost:
        if (r5.resolveActivity(r4.f39112b.get().getPackageManager()) != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00fb, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33634a(int r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r0 = "android.intent.action.VIEW"
            r1 = 1
            if (r5 == r1) goto Lc8
            r2 = 2
            if (r5 == r2) goto L9b
            r2 = 3
            if (r5 == r2) goto L7f
            r0 = 4
            if (r5 == r0) goto L72
            r0 = 5
            if (r5 == r0) goto L13
            goto Lfb
        L13:
            android.content.Intent r5 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.SEND"
            r5.<init>(r0)
            java.lang.String r0 = "text/plain"
            r5.setType(r0)
            java.lang.String r0 = "android.intent.extra.SUBJECT"
            java.lang.String r2 = "分享"
            r5.putExtra(r0, r2)
            java.lang.String r0 = "android.intent.extra.TEXT"
            r5.putExtra(r0, r6)
            r6 = 268435456(0x10000000, float:2.5243549E-29)
            r5.setFlags(r6)
            android.content.ComponentName r6 = new android.content.ComponentName
            java.lang.String r0 = "com.tencent.mobileqq"
            java.lang.String r2 = "com.tencent.mobileqq.activity.JumpActivity"
            r6.<init>(r0, r2)
            r5.setComponent(r6)
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r6 = r4.f39112b
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            android.content.ComponentName r6 = r5.resolveActivity(r6)
            if (r6 == 0) goto L5b
        L4e:
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r6 = r4.f39112b
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            r6.startActivity(r5)
            goto Lfb
        L5b:
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r5 = r4.f39112b
            java.lang.Object r5 = r5.get()
            android.content.Context r5 = (android.content.Context) r5
            java.util.Locale r6 = r4.f39118h
            java.lang.String r6 = com.C11458rl.m33488c(r6)
            android.widget.Toast r5 = android.widget.Toast.makeText(r5, r6, r1)
            r5.show()
            goto Lfb
        L72:
            r5 = 0
            java.lang.System.exit(r5)
            int r5 = android.os.Process.myPid()
            android.os.Process.killProcess(r5)
            goto Lfb
        L7f:
            android.content.Intent r5 = new android.content.Intent
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.<init>(r0, r6)
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r6 = r4.f39112b
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            android.content.ComponentName r6 = r5.resolveActivity(r6)
            if (r6 == 0) goto L5b
            goto L4e
        L9b:
            android.content.Intent r5 = new android.content.Intent
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "mqqwpa://im/chat?chat_type=wpa&uin="
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.<init>(r0, r6)
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r6 = r4.f39112b
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            android.content.ComponentName r6 = r5.resolveActivity(r6)
            if (r6 == 0) goto L5b
            goto L4e
        Lc8:
            android.content.Intent r5 = new android.content.Intent
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "mqqapi://card/show_pslcard?src_type=internal&version=1&uin="
            r2.append(r3)
            r2.append(r6)
            java.lang.String r6 = "&card_type=group&source=qrcode"
            r2.append(r6)
            java.lang.String r6 = r2.toString()
            android.net.Uri r6 = android.net.Uri.parse(r6)
            r5.<init>(r0, r6)
            java.util.concurrent.atomic.AtomicReference<android.app.Activity> r6 = r4.f39112b
            java.lang.Object r6 = r6.get()
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.pm.PackageManager r6 = r6.getPackageManager()
            android.content.ComponentName r6 = r5.resolveActivity(r6)
            if (r6 == 0) goto L5b
            goto L4e
        Lfb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C11426rF.m33634a(int, java.lang.String):void");
    }

    /* renamed from: a */
    public /* synthetic */ void m33632a(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: a */
    public /* synthetic */ void m33631a(AlertDialog alertDialog, C7724jQ jQVar) {
        C15950tt.m24771b().m24773a();
        if (jQVar.getCode() == 200) {
            Toast.makeText(this.f39112b.get(), String.format(C11458rl.m33484e(this.f39118h), jQVar.getData().getTime()), 1).show();
            this.f39117g.set(jQVar.getData().getToken());
            this.f39114d.set(true);
            m33636a();
            alertDialog.dismiss();
            m33635a(jQVar.getData().getType());
            return;
        }
        Toast.makeText(this.f39112b.get(), jQVar.getMsg(), 1).show();
    }

    /* renamed from: a */
    public /* synthetic */ void m33630a(DialogInterface dialogInterface, int i) {
        this.f39115e.set(true);
    }

    /* renamed from: a */
    public final void m33627a(View view, String str, int i) {
        if (view instanceof ViewGroup) {
            int i2 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i2 < viewGroup.getChildCount()) {
                    View childAt = viewGroup.getChildAt(i2);
                    if (childAt instanceof TextView) {
                        TextView textView = (TextView) childAt;
                        if (!(!str.equals(textView.getText().toString()) || textView.getId() == 16908299 || textView.getId() == -1 || textView.getId() == -2 || textView.getId() == -3)) {
                            textView.setTextColor(i);
                        }
                    } else if (childAt instanceof ViewGroup) {
                        m33627a(childAt, str, i);
                    }
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m33626a(EditText editText, final AlertDialog alertDialog, View view) {
        String obj = editText.getText().toString();
        if (!obj.isEmpty()) {
            C15950tt.m24771b().m24772a(this.f39112b.get(), C11458rl.m33486d(this.f39118h));
            C7706iz.m44029b().m44033a((y4<CardInfo>) new AbstractC3278aq() { // from class: com.gi
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj2) {
                    C11426rF.this.m33598c(alertDialog, (C7724jQ) obj2);
                }
            }, C7715jH.appkey.get(), obj, C11458rl.m33511a((Context) this.f39112b.get()));
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m33625a(EditText editText, C7728jU jUVar, AlertDialog alertDialog, View view) {
        m33616a(jUVar, editText.getText().toString(), alertDialog);
    }

    /* renamed from: a */
    public /* synthetic */ void m33624a(EditText editText, final C7728jU jUVar, final View view, final AlertDialog alertDialog, View view2) {
        String obj = editText.getText().toString();
        if (!obj.isEmpty()) {
            C15950tt.m24771b().m24772a(this.f39112b.get(), C11458rl.m33486d(this.f39118h));
            C7706iz.m44029b().m44033a((y4<CardInfo>) new AbstractC3278aq() { // from class: com.gP
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj2) {
                    C11426rF.this.m33617a(jUVar, view, alertDialog, (C7724jQ) obj2);
                }
            }, C7715jH.appkey.get(), obj, C11458rl.m33511a((Context) this.f39112b.get()));
        }
    }

    @SuppressLint({"CommitPrefEdits", "SetTextI18n"})
    /* renamed from: a */
    public final void m33622a(final C7727jT jTVar) {
        Button button;
        String str;
        Activity activity;
        SharedPreferences sharedPreferences = this.f39112b.get().getSharedPreferences("notice", 0);
        SharedPreferences.Editor edit = sharedPreferences.edit();
        if (!jTVar.getSmartPop().booleanValue() || !Objects.equals(sharedPreferences.getString("pop", ""), Base64.encodeToString(jTVar.getMsg().getBytes(), 2))) {
            switch (jTVar.getDialogStyle().intValue()) {
                case 0:
                    activity = this.f39112b.get();
                    str = jTVar.getMsg();
                    Toast.makeText(activity, str, 1).show();
                    this.f39115e.set(true);
                    break;
                case 1:
                case 2:
                    AlertDialog create = new AlertDialog.Builder(this.f39112b.get(), jTVar.getDialogStyle().intValue() == 1 ? 5 : 4).setTitle(jTVar.getTitle()).setMessage(jTVar.getMsg()).setCancelable(!jTVar.getCancelable().booleanValue()).create();
                    if (!C11458rl.m33501a(jTVar.getConfirmText())) {
                        create.setButton(-1, jTVar.getConfirmText(), new DialogInterface.OnClickListener() { // from class: com.qZ
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                C11426rF.this.m33620a(jTVar, dialogInterface, i);
                            }
                        });
                    }
                    if (!C11458rl.m33501a(jTVar.getCancelText())) {
                        create.setButton(-2, jTVar.getCancelText(), new DialogInterface.OnClickListener() { // from class: com.oq
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                C11426rF.this.m33630a(dialogInterface, i);
                            }
                        });
                    }
                    if (!C11458rl.m33501a(jTVar.getExtraText())) {
                        create.setButton(-3, jTVar.getExtraText(), new DialogInterface.OnClickListener() { // from class: com.op
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                C11426rF.this.m33603b(jTVar, dialogInterface, i);
                            }
                        });
                    }
                    create.show();
                    if (Build.VERSION.SDK_INT >= 28) {
                        ViewGroup viewGroup = (ViewGroup) ((Window) Objects.requireNonNull(create.getWindow())).getDecorView();
                        ((TextView) viewGroup.findViewById(16908299)).setTextColor(jTVar.getMsgColor().intValue());
                        m33627a(viewGroup, jTVar.getTitle(), jTVar.getTitleColor().intValue());
                    } else {
                        try {
                            Field declaredField = AlertDialog.class.getDeclaredField("mAlert");
                            declaredField.setAccessible(true);
                            Object obj = declaredField.get(create);
                            Field declaredField2 = Objects.requireNonNull(obj).getClass().getDeclaredField("mMessageView");
                            declaredField2.setAccessible(true);
                            TextView textView = (TextView) declaredField2.get(obj);
                            if (textView != null) {
                                textView.setTextColor(jTVar.getMsgColor().intValue());
                            }
                            Field declaredField3 = Objects.requireNonNull(obj).getClass().getDeclaredField("mTitleView");
                            declaredField3.setAccessible(true);
                            TextView textView2 = (TextView) declaredField3.get(obj);
                            if (textView2 != null) {
                                textView2.setTextColor(jTVar.getTitleColor().intValue());
                            }
                        } catch (Exception unused) {
                        }
                    }
                    if (!C11458rl.m33501a(jTVar.getConfirmText())) {
                        create.getButton(-1).setTextColor(jTVar.getConfirmTextColor().intValue());
                    }
                    if (!C11458rl.m33501a(jTVar.getExtraText())) {
                        create.getButton(-3).setTextColor(jTVar.getExtraTextColor().intValue());
                    }
                    if (!C11458rl.m33501a(jTVar.getCancelText())) {
                        create.getButton(-2).setTextColor(jTVar.getCancelTextColor().intValue());
                        break;
                    }
                    break;
                case 3:
                    try {
                        View inflate = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser("res/layout/arm_ios.xml"), (ViewGroup) null);
                        C11221pR pRVar = (C11221pR) inflate.findViewWithTag("cardview");
                        pRVar.setRadius(45.0f);
                        pRVar.setCardElevation(1.0f);
                        pRVar.setPreventCornerOverlap(false);
                        final AlertDialog show = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate).setCancelable(!jTVar.getCancelable().booleanValue()).show();
                        ((Window) Objects.requireNonNull(show.getWindow())).setBackgroundDrawableResource(17170445);
                        inflate.findViewWithTag("et").setVisibility(8);
                        TextView textView3 = (TextView) inflate.findViewWithTag("title");
                        TextView textView4 = (TextView) inflate.findViewWithTag("msg");
                        textView3.setText(jTVar.getTitle());
                        textView3.setTextColor(jTVar.getTitleColor().intValue());
                        textView4.setText(jTVar.getMsg());
                        textView4.setTextColor(jTVar.getMsgColor().intValue());
                        Button button2 = (Button) inflate.findViewWithTag("bt1");
                        button = (Button) inflate.findViewWithTag("bt2");
                        Button button3 = (Button) inflate.findViewWithTag("bt3");
                        button.setVisibility(8);
                        button3.setVisibility(8);
                        button2.setVisibility(8);
                        if (!C11458rl.m33501a(jTVar.getConfirmText())) {
                            button3.setVisibility(0);
                            button3.setText(jTVar.getConfirmText());
                            button3.setOnClickListener(new View.OnClickListener() { // from class: com.kd
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33621a(jTVar, show, view);
                                }
                            });
                            button3.setTextColor(jTVar.getConfirmTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getCancelText())) {
                            button2.setVisibility(0);
                            button2.setText(jTVar.getCancelText());
                            button2.setOnClickListener(new View.OnClickListener() { // from class: com.mP
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33632a(show, view);
                                }
                            });
                            button2.setTextColor(jTVar.getCancelTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getExtraText())) {
                            button.setVisibility(0);
                            button.setText(jTVar.getExtraText());
                            button.setOnClickListener(new View.OnClickListener() { // from class: com.nF
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33604b(jTVar, show, view);
                                }
                            });
                            button.setTextColor(jTVar.getExtraTextColor().intValue());
                            break;
                        }
                    } catch (IOException unused2) {
                        throw new AndroidRuntimeException();
                    }
                    break;
                case 4:
                case 5:
                    try {
                        final View inflate2 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(jTVar.getDialogStyle().intValue() == 4 ? "res/layout/arm_wave.xml" : "res/layout/arm_video.xml"), (ViewGroup) null);
                        C11221pR pRVar2 = (C11221pR) inflate2.findViewWithTag("cardview");
                        pRVar2.setRadius(45.0f);
                        pRVar2.setCardElevation(1.0f);
                        pRVar2.setPreventCornerOverlap(false);
                        final AlertDialog show2 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate2).setCancelable(!jTVar.getCancelable().booleanValue()).show();
                        ((Window) Objects.requireNonNull(show2.getWindow())).setBackgroundDrawableResource(17170445);
                        if (jTVar.getDialogStyle().intValue() == 5) {
                            C11399qf qfVar = (C11399qf) inflate2.findViewWithTag("video");
                            qfVar.setVideoURI(Uri.parse(jTVar.getBackgroundUrl()));
                            qfVar.requestFocus();
                            qfVar.setOnPreparedListener(C7563hO.f25296a);
                            qfVar.start();
                        }
                        ((C11226pW) inflate2.findViewWithTag("app_icon")).setBackground(C11458rl.m33485e(this.f39112b.get()));
                        ((TextView) inflate2.findViewWithTag("app_ver")).setText(C11458rl.m33487d(this.f39112b.get()) + "(" + C11458rl.m33490c(this.f39112b.get()) + ")");
                        ((TextView) inflate2.findViewWithTag("app_name")).setText(C11458rl.m33494b(this.f39112b.get()));
                        inflate2.findViewWithTag("et").setVisibility(8);
                        TextView textView5 = (TextView) inflate2.findViewWithTag("title");
                        TextView textView6 = (TextView) inflate2.findViewWithTag("msg");
                        textView5.setText(jTVar.getTitle());
                        textView5.setTextColor(jTVar.getTitleColor().intValue());
                        textView6.setText(jTVar.getMsg());
                        textView6.setTextColor(jTVar.getMsgColor().intValue());
                        Button button4 = (Button) inflate2.findViewWithTag("bt1");
                        button = (Button) inflate2.findViewWithTag("bt2");
                        Button button5 = (Button) inflate2.findViewWithTag("bt3");
                        button.setVisibility(8);
                        button5.setVisibility(8);
                        button4.setVisibility(8);
                        if (!C11458rl.m33501a(jTVar.getConfirmText())) {
                            button5.setVisibility(0);
                            button5.setText(jTVar.getConfirmText());
                            button5.setOnClickListener(new View.OnClickListener() { // from class: com.nG
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33619a(jTVar, inflate2, show2, view);
                                }
                            });
                            button5.setTextColor(jTVar.getConfirmTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getCancelText())) {
                            button4.setVisibility(0);
                            button4.setText(jTVar.getCancelText());
                            button4.setOnClickListener(new View.OnClickListener() { // from class: com.pj
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33602b(jTVar, inflate2, show2, view);
                                }
                            });
                            button4.setTextColor(jTVar.getCancelTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getExtraText())) {
                            button.setVisibility(0);
                            button.setText(jTVar.getExtraText());
                            button.setOnClickListener(new View.OnClickListener() { // from class: com.hN
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33592c(jTVar, inflate2, show2, view);
                                }
                            });
                            button.setTextColor(jTVar.getExtraTextColor().intValue());
                            break;
                        }
                    } catch (IOException unused3) {
                        throw new AndroidRuntimeException();
                    }
                    break;
                case 6:
                case 7:
                case 8:
                    try {
                        View inflate3 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(jTVar.getDialogStyle().intValue() == 6 ? "res/layout/arm_gif.xml" : "res/layout/arm_bilibili.xml"), (ViewGroup) null);
                        final AlertDialog show3 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate3).setCancelable(!jTVar.getCancelable().booleanValue()).show();
                        ((Window) Objects.requireNonNull(show3.getWindow())).setBackgroundDrawableResource(17170445);
                        if (jTVar.getDialogStyle().intValue() == 6) {
                            C11221pR pRVar3 = (C11221pR) inflate3.findViewWithTag("cardview");
                            pRVar3.setRadius(45.0f);
                            pRVar3.setCardElevation(1.0f);
                            pRVar3.setPreventCornerOverlap(false);
                            ImageView imageView = (ImageView) inflate3.findViewWithTag("gif");
                            C11197ou ouVar = (C11197ou) ComponentCallbacks2C7966jp.m43693a(this.f39112b.get()).m34052e().m34275b();
                            ouVar.m34266a(C11458rl.m33501a(jTVar.getBackgroundUrl()) ? C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/arm_default_gif.gif")) : jTVar.getBackgroundUrl());
                            ouVar.m34270a(imageView);
                        } else if (jTVar.getDialogStyle().intValue() == 7) {
                            byte[] a = C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/bilibili.png"));
                            Bitmap decodeByteArray = BitmapFactory.decodeByteArray(a, 0, a.length);
                            if (decodeByteArray.getNinePatchChunk() != null) {
                                inflate3.findViewWithTag("root").setBackground(C5164fv.create9PatchDrawable(this.f39112b.get(), decodeByteArray, (String) null));
                            }
                            show3.getWindow().setLayout(-1, -2);
                        } else if (jTVar.getDialogStyle().intValue() == 8) {
                            ((C11223pT) inflate3.findViewWithTag("root")).m34212a(this.f39112b.get(), jTVar.getBackgroundUrl());
                        }
                        inflate3.findViewWithTag("et").setVisibility(8);
                        TextView textView7 = (TextView) inflate3.findViewWithTag("title");
                        TextView textView8 = (TextView) inflate3.findViewWithTag("msg");
                        textView7.setText(jTVar.getTitle());
                        textView7.setTextColor(jTVar.getTitleColor().intValue());
                        textView8.setText(jTVar.getMsg());
                        textView8.setTextColor(jTVar.getMsgColor().intValue());
                        Button button6 = (Button) inflate3.findViewWithTag("bt1");
                        Button button7 = (Button) inflate3.findViewWithTag("bt2");
                        Button button8 = (Button) inflate3.findViewWithTag("bt3");
                        button7.setVisibility(8);
                        button8.setVisibility(8);
                        button6.setVisibility(8);
                        if (!C11458rl.m33501a(jTVar.getConfirmText())) {
                            button8.setVisibility(0);
                            button8.setText(jTVar.getConfirmText());
                            button8.setOnClickListener(new View.OnClickListener() { // from class: com.jm
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33593c(jTVar, show3, view);
                                }
                            });
                            button8.setTextColor(jTVar.getConfirmTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getCancelText())) {
                            button6.setVisibility(0);
                            button6.setText(jTVar.getCancelText());
                            button6.setOnClickListener(new View.OnClickListener() { // from class: com.mk
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33611b(show3, view);
                                }
                            });
                            button6.setTextColor(jTVar.getCancelTextColor().intValue());
                        }
                        if (!C11458rl.m33501a(jTVar.getExtraText())) {
                            button7.setVisibility(0);
                            button7.setText(jTVar.getExtraText());
                            button7.setOnClickListener(new View.OnClickListener() { // from class: com.qq
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    C11426rF.this.m33587d(jTVar, show3, view);
                                }
                            });
                            button7.setTextColor(jTVar.getExtraTextColor().intValue());
                            break;
                        }
                    } catch (IOException unused4) {
                        throw new AndroidRuntimeException();
                    }
                    break;
                default:
                    activity = this.f39112b.get();
                    str = C11458rl.m33491b(this.f39118h) + jTVar.getDialogStyle();
                    Toast.makeText(activity, str, 1).show();
                    this.f39115e.set(true);
                    break;
            }
            edit.putString("pop", Base64.encodeToString(jTVar.getMsg().getBytes(), 2)).apply();
            return;
        }
        this.f39114d.set(true);
        m33636a();
    }

    /* renamed from: a */
    public /* synthetic */ void m33621a(C7727jT jTVar, AlertDialog alertDialog, View view) {
        m33634a(jTVar.getConfirmAction().intValue(), jTVar.getConfirmBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: a */
    public /* synthetic */ void m33620a(C7727jT jTVar, DialogInterface dialogInterface, int i) {
        m33634a(jTVar.getConfirmAction().intValue(), jTVar.getConfirmBody());
        this.f39115e.set(true);
    }

    /* renamed from: a */
    public /* synthetic */ void m33619a(C7727jT jTVar, View view, AlertDialog alertDialog, View view2) {
        if (jTVar.getDialogStyle().intValue() == 5) {
            C11399qf qfVar = (C11399qf) view.findViewWithTag("video");
            qfVar.m33682d();
            qfVar.setVisibility(8);
        }
        m33634a(jTVar.getConfirmAction().intValue(), jTVar.getConfirmBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: a */
    public final void m33618a(final C7728jU jUVar) {
        Button button;
        FrameLayout frameLayout = (FrameLayout) this.f39112b.get().getWindow().getDecorView();
        if (frameLayout.findViewWithTag("arm") != null) {
            frameLayout.removeView(frameLayout.findViewWithTag("arm"));
        }
        LinearLayout linearLayout = new LinearLayout(this.f39112b.get());
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        linearLayout.setClickable(true);
        linearLayout.setTag("arm");
        frameLayout.addView(linearLayout);
        int i = 5;
        switch (jUVar.getDialogStyle()) {
            case 0:
            case 1:
                LinearLayout linearLayout2 = new LinearLayout(this.f39112b.get());
                final EditText editText = new EditText(this.f39112b.get());
                editText.setGravity(17);
                linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                linearLayout2.setOrientation(1);
                linearLayout2.setPadding(25, 0, 25, 0);
                linearLayout2.addView(editText);
                Activity activity = this.f39112b.get();
                if (jUVar.getDialogStyle() != 0) {
                    i = 4;
                }
                final AlertDialog create = new AlertDialog.Builder(activity, i).setTitle(jUVar.getTitle()).setMessage(jUVar.getMsg()).setView(linearLayout2).setCancelable(false).create();
                create.setButton(-1, C11458rl.m33501a(jUVar.getConfirmText()) ? C11458rl.m33499a(this.f39118h) : jUVar.getConfirmText(), (DialogInterface.OnClickListener) null);
                if (!C11458rl.m33501a(jUVar.getCancelText())) {
                    create.setButton(-2, jUVar.getCancelText(), DialogInterface$OnClickListenerC11486sM.f39304a);
                }
                if (!C11458rl.m33501a(jUVar.getExtraText())) {
                    create.setButton(-3, jUVar.getExtraText(), (DialogInterface.OnClickListener) null);
                }
                create.show();
                create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.gj
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C11426rF.this.m33606b(editText, create, view);
                    }
                });
                if (!C11458rl.m33501a(jUVar.getExtraText())) {
                    create.getButton(-3).setOnClickListener(new View.OnClickListener() { // from class: com.ft
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C11426rF.this.m33594c(editText, jUVar, create, view);
                        }
                    });
                }
                if (Build.VERSION.SDK_INT >= 28) {
                    ViewGroup viewGroup = (ViewGroup) ((Window) Objects.requireNonNull(create.getWindow())).getDecorView();
                    ((TextView) viewGroup.findViewById(16908299)).setTextColor(jUVar.getMsgTextColor().intValue());
                    m33627a(viewGroup, jUVar.getTitle(), jUVar.getTitleTextColor().intValue());
                } else {
                    try {
                        Field declaredField = AlertDialog.class.getDeclaredField("mAlert");
                        declaredField.setAccessible(true);
                        Object obj = declaredField.get(create);
                        Field declaredField2 = Objects.requireNonNull(obj).getClass().getDeclaredField("mMessageView");
                        declaredField2.setAccessible(true);
                        TextView textView = (TextView) declaredField2.get(obj);
                        if (textView != null) {
                            textView.setTextColor(jUVar.getMsgTextColor().intValue());
                        }
                        Field declaredField3 = Objects.requireNonNull(obj).getClass().getDeclaredField("mTitleView");
                        declaredField3.setAccessible(true);
                        TextView textView2 = (TextView) declaredField3.get(obj);
                        if (textView2 != null) {
                            textView2.setTextColor(jUVar.getTitleTextColor().intValue());
                        }
                    } catch (Exception unused) {
                    }
                }
                create.getButton(-1).setTextColor(jUVar.getConfirmTextColor());
                if (!C11458rl.m33501a(jUVar.getExtraText())) {
                    create.getButton(-3).setTextColor(jUVar.getExtraTextColor());
                }
                if (!C11458rl.m33501a(jUVar.getCancelText())) {
                    create.getButton(-2).setTextColor(jUVar.getCancelTextColor());
                }
                String string = this.f39112b.get().getSharedPreferences("card", 0).getString("card", null);
                if (string != null && !string.isEmpty()) {
                    editText.setText(string);
                    button = create.getButton(-1);
                    break;
                } else {
                    return;
                }
                break;
            case 2:
                try {
                    View inflate = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser("res/layout/arm_ios.xml"), (ViewGroup) null);
                    C11221pR pRVar = (C11221pR) inflate.findViewWithTag("cardview");
                    pRVar.setRadius(45.0f);
                    pRVar.setCardElevation(1.0f);
                    pRVar.setPreventCornerOverlap(false);
                    final AlertDialog show = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate).setCancelable(false).show();
                    ((Window) Objects.requireNonNull(show.getWindow())).setBackgroundDrawableResource(17170445);
                    final EditText editText2 = (EditText) inflate.findViewWithTag("et");
                    TextView textView3 = (TextView) inflate.findViewWithTag("title");
                    TextView textView4 = (TextView) inflate.findViewWithTag("msg");
                    textView3.setText(jUVar.getTitle());
                    textView3.setTextColor(jUVar.getTitleTextColor().intValue());
                    textView4.setText(jUVar.getMsg());
                    textView4.setTextColor(jUVar.getMsgTextColor().intValue());
                    Button button2 = (Button) inflate.findViewWithTag("bt1");
                    Button button3 = (Button) inflate.findViewWithTag("bt2");
                    button = (Button) inflate.findViewWithTag("bt3");
                    button2.setVisibility(8);
                    button3.setVisibility(8);
                    button.setText(C11458rl.m33501a(jUVar.getConfirmText()) ? C11458rl.m33499a(this.f39118h) : jUVar.getConfirmText());
                    button.setTextColor(jUVar.getConfirmTextColor());
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.fu
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C11426rF.this.m33595c(editText2, show, view);
                        }
                    });
                    if (!C11458rl.m33501a(jUVar.getCancelText())) {
                        button2.setVisibility(0);
                        button2.setTextColor(jUVar.getCancelTextColor());
                        button2.setText(jUVar.getCancelText());
                        button2.setOnClickListener(View$OnClickListenerC4558eL.f13261a);
                    }
                    if (!C11458rl.m33501a(jUVar.getExtraText())) {
                        button3.setVisibility(0);
                        button3.setText(jUVar.getExtraText());
                        button3.setTextColor(jUVar.getExtraTextColor());
                        button3.setOnClickListener(new View.OnClickListener() { // from class: com.dl
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                C11426rF.this.m33588d(editText2, jUVar, show, view);
                            }
                        });
                    }
                    String string2 = this.f39112b.get().getSharedPreferences("card", 0).getString("card", null);
                    if (string2 != null && !string2.isEmpty()) {
                        editText2.setText(string2);
                        break;
                    } else {
                        return;
                    }
                } catch (IOException unused2) {
                    throw new AndroidRuntimeException();
                }
                break;
            case 3:
            case 4:
                try {
                    final View inflate2 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(jUVar.getDialogStyle() == 3 ? "res/layout/arm_wave.xml" : "res/layout/arm_video.xml"), (ViewGroup) null);
                    C11221pR pRVar2 = (C11221pR) inflate2.findViewWithTag("cardview");
                    pRVar2.setRadius(45.0f);
                    pRVar2.setCardElevation(1.0f);
                    pRVar2.setPreventCornerOverlap(false);
                    final AlertDialog show2 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate2).setCancelable(false).show();
                    ((Window) Objects.requireNonNull(show2.getWindow())).setBackgroundDrawableResource(17170445);
                    if (jUVar.getDialogStyle() == 4) {
                        C11399qf qfVar = (C11399qf) inflate2.findViewWithTag("video");
                        qfVar.setVideoURI(Uri.parse(jUVar.getBackgroundUrl()));
                        qfVar.requestFocus();
                        qfVar.setOnPreparedListener(C7704ix.f25644a);
                        qfVar.start();
                    }
                    ((C11226pW) inflate2.findViewWithTag("app_icon")).setBackground(C11458rl.m33485e(this.f39112b.get()));
                    ((TextView) inflate2.findViewWithTag("app_ver")).setText(C11458rl.m33487d(this.f39112b.get()) + "(" + C11458rl.m33490c(this.f39112b.get()) + ")");
                    ((TextView) inflate2.findViewWithTag("app_name")).setText(C11458rl.m33494b(this.f39112b.get()));
                    final EditText editText3 = (EditText) inflate2.findViewWithTag("et");
                    TextView textView5 = (TextView) inflate2.findViewWithTag("title");
                    TextView textView6 = (TextView) inflate2.findViewWithTag("msg");
                    textView5.setText(jUVar.getTitle());
                    textView5.setTextColor(jUVar.getTitleTextColor().intValue());
                    textView6.setText(jUVar.getMsg());
                    textView6.setTextColor(jUVar.getMsgTextColor().intValue());
                    Button button4 = (Button) inflate2.findViewWithTag("bt1");
                    Button button5 = (Button) inflate2.findViewWithTag("bt2");
                    Button button6 = (Button) inflate2.findViewWithTag("bt3");
                    button4.setVisibility(8);
                    button5.setVisibility(8);
                    button6.setText(C11458rl.m33501a(jUVar.getConfirmText()) ? C11458rl.m33499a(this.f39118h) : jUVar.getConfirmText());
                    button6.setTextColor(jUVar.getConfirmTextColor());
                    button6.setOnClickListener(new View.OnClickListener() { // from class: com.kc
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C11426rF.this.m33624a(editText3, jUVar, inflate2, show2, view);
                        }
                    });
                    if (!C11458rl.m33501a(jUVar.getCancelText())) {
                        button4.setVisibility(0);
                        button4.setTextColor(jUVar.getCancelTextColor());
                        button4.setText(jUVar.getCancelText());
                        button4.setOnClickListener(View$OnClickListenerC8496mj.f27450a);
                    }
                    if (!C11458rl.m33501a(jUVar.getExtraText())) {
                        button5.setVisibility(0);
                        button5.setText(jUVar.getExtraText());
                        button5.setTextColor(jUVar.getExtraTextColor());
                        button5.setOnClickListener(new View.OnClickListener() { // from class: com.dk
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                C11426rF.this.m33625a(editText3, jUVar, show2, view);
                            }
                        });
                    }
                    String string3 = this.f39112b.get().getSharedPreferences("card", 0).getString("card", null);
                    if (string3 != null && !string3.isEmpty()) {
                        editText3.setText(string3);
                        button6.performClick();
                        return;
                    }
                    return;
                } catch (IOException unused3) {
                    throw new AndroidRuntimeException();
                }
            case 5:
            case 6:
            case 7:
                try {
                    View inflate3 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(jUVar.getDialogStyle() == 5 ? "res/layout/arm_gif.xml" : "res/layout/arm_bilibili.xml"), (ViewGroup) null);
                    final AlertDialog show3 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate3).setCancelable(false).show();
                    ((Window) Objects.requireNonNull(show3.getWindow())).setBackgroundDrawableResource(17170445);
                    if (jUVar.getDialogStyle() == 5) {
                        C11221pR pRVar3 = (C11221pR) inflate3.findViewWithTag("cardview");
                        pRVar3.setRadius(45.0f);
                        pRVar3.setCardElevation(1.0f);
                        pRVar3.setPreventCornerOverlap(false);
                        ImageView imageView = (ImageView) inflate3.findViewWithTag("gif");
                        C11197ou ouVar = (C11197ou) ComponentCallbacks2C7966jp.m43693a(this.f39112b.get()).m34052e().m34275b();
                        ouVar.m34266a(C11458rl.m33501a(jUVar.getBackgroundUrl()) ? C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/arm_default_gif.gif")) : jUVar.getBackgroundUrl());
                        ouVar.m34270a(imageView);
                    } else if (jUVar.getDialogStyle() == 6) {
                        byte[] a = C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/bilibili.png"));
                        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(a, 0, a.length);
                        if (decodeByteArray.getNinePatchChunk() != null) {
                            inflate3.findViewWithTag("root").setBackground(C5164fv.create9PatchDrawable(this.f39112b.get(), decodeByteArray, (String) null));
                        }
                        show3.getWindow().setLayout(-1, -2);
                    } else if (jUVar.getDialogStyle() == 7) {
                        ((C11223pT) inflate3.findViewWithTag("root")).m34212a(this.f39112b.get(), jUVar.getBackgroundUrl());
                    }
                    final EditText editText4 = (EditText) inflate3.findViewWithTag("et");
                    TextView textView7 = (TextView) inflate3.findViewWithTag("title");
                    TextView textView8 = (TextView) inflate3.findViewWithTag("msg");
                    textView7.setText(jUVar.getTitle());
                    textView7.setTextColor(jUVar.getTitleTextColor().intValue());
                    textView8.setText(jUVar.getMsg());
                    textView8.setTextColor(jUVar.getMsgTextColor().intValue());
                    Button button7 = (Button) inflate3.findViewWithTag("bt1");
                    Button button8 = (Button) inflate3.findViewWithTag("bt2");
                    button = (Button) inflate3.findViewWithTag("bt3");
                    button7.setVisibility(8);
                    button8.setVisibility(8);
                    button.setText(C11458rl.m33501a(jUVar.getConfirmText()) ? C11458rl.m33499a(this.f39118h) : jUVar.getConfirmText());
                    button.setTextColor(jUVar.getConfirmTextColor());
                    button.setOnClickListener(new View.OnClickListener() { // from class: com.ef
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            C11426rF.this.m33626a(editText4, show3, view);
                        }
                    });
                    if (!C11458rl.m33501a(jUVar.getCancelText())) {
                        button7.setVisibility(0);
                        button7.setTextColor(jUVar.getCancelTextColor());
                        button7.setText(jUVar.getCancelText());
                        button7.setOnClickListener(View$OnClickListenerC8098mO.f26338a);
                    }
                    if (!C11458rl.m33501a(jUVar.getExtraText())) {
                        button8.setVisibility(0);
                        button8.setText(jUVar.getExtraText());
                        button8.setTextColor(jUVar.getExtraTextColor());
                        button8.setOnClickListener(new View.OnClickListener() { // from class: com.ts
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                C11426rF.this.m33605b(editText4, jUVar, show3, view);
                            }
                        });
                    }
                    String string4 = this.f39112b.get().getSharedPreferences("card", 0).getString("card", null);
                    if (string4 != null && !string4.isEmpty()) {
                        editText4.setText(string4);
                        break;
                    } else {
                        return;
                    }
                } catch (IOException unused4) {
                    throw new AndroidRuntimeException();
                }
            default:
                Toast.makeText(this.f39112b.get(), C11458rl.m33491b(this.f39118h) + jUVar.getDialogStyle(), 1).show();
                this.f39114d.set(true);
                m33636a();
                return;
        }
        button.performClick();
    }

    /* renamed from: a */
    public /* synthetic */ void m33617a(C7728jU jUVar, View view, AlertDialog alertDialog, C7724jQ jQVar) {
        C15950tt.m24771b().m24773a();
        if (jQVar.getCode() == 200) {
            if (jUVar.getDialogStyle() == 4) {
                C11399qf qfVar = (C11399qf) view.findViewWithTag("video");
                qfVar.m33682d();
                qfVar.setVisibility(8);
            }
            Toast.makeText(this.f39112b.get(), String.format(C11458rl.m33484e(this.f39118h), jQVar.getData().getTime()), 1).show();
            this.f39117g.set(jQVar.getData().getToken());
            this.f39112b.get().getSharedPreferences("card", 0).edit().putString("card", jQVar.getData().getCard()).apply();
            this.f39114d.set(true);
            m33636a();
            alertDialog.dismiss();
            m33635a(jQVar.getData().getType());
            return;
        }
        Toast.makeText(this.f39112b.get(), jQVar.getMsg(), 1).show();
    }

    /* renamed from: a */
    public /* synthetic */ void m33615a(C7732jY jYVar, View view) {
        m33612b(jYVar.getConfirmAction().intValue(), jYVar.getUpdateUrl());
    }

    /* renamed from: b */
    public final void m33612b(int i, String str) {
        if (i == 0) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            if (intent.resolveActivity(this.f39112b.get().getPackageManager()) != null) {
                this.f39112b.get().startActivity(intent);
            } else {
                Toast.makeText(this.f39112b.get(), C11458rl.m33488c(this.f39118h), 1).show();
            }
        } else if (i == 1) {
            File file = new File(this.f39112b.get().getFilesDir(), "update.apk");
            C15950tt b = C15950tt.m24771b();
            Activity activity = this.f39112b.get();
            String str2 = "zh".equals(this.f39118h.getLanguage()) ? "下载更新资源包中......" : "Downloading the update resource pack......";
            if (b.f49474a.get() != null) {
                b.f49474a.get().dismiss();
            }
            b.f49474a.set(new ProgressDialog(activity));
            b.f49474a.get().setTitle("Tips");
            b.f49474a.get().setMessage(str2);
            b.f49474a.get().setMax(100);
            b.f49474a.get().setProgressStyle(1);
            b.f49474a.get().setProgress(0);
            b.f49474a.get().setCancelable(false);
            b.f49474a.get().show();
            if (C5188gS.f15436b == null) {
                C5188gS.f15436b = new C5188gS();
            }
            C5188gS gSVar = C5188gS.f15436b;
            C11424rD rDVar = new C11424rD(this);
            if (gSVar != null) {
                C5176gG gGVar = new C5176gG();
                gGVar.m52385a(str);
                C5177gH a = gGVar.m52387a();
                C4547eA eAVar = gSVar.f15437a;
                if (eAVar != null) {
                    new C5196ga(eAVar, a, false).m52365a(new C5905gm(gSVar, rDVar, file));
                    return;
                }
                throw null;
            }
            throw null;
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m33611b(AlertDialog alertDialog, View view) {
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: b */
    public /* synthetic */ void m33610b(AlertDialog alertDialog, C7724jQ jQVar) {
        C15950tt.m24771b().m24773a();
        if (jQVar.getCode() == 200) {
            Toast.makeText(this.f39112b.get(), String.format(C11458rl.m33484e(this.f39118h), jQVar.getData().getTime()), 1).show();
            this.f39117g.set(jQVar.getData().getToken());
            this.f39112b.get().getSharedPreferences("card", 0).edit().putString("card", jQVar.getData().getCard()).apply();
            this.f39114d.set(true);
            m33636a();
            alertDialog.dismiss();
            m33635a(jQVar.getData().getType());
            return;
        }
        Toast.makeText(this.f39112b.get(), jQVar.getMsg(), 1).show();
    }

    /* renamed from: b */
    public /* synthetic */ void m33606b(EditText editText, final AlertDialog alertDialog, View view) {
        String obj = editText.getText().toString();
        if (!obj.isEmpty()) {
            C15950tt.m24771b().m24772a(this.f39112b.get(), C11458rl.m33486d(this.f39118h));
            C7706iz.m44029b().m44033a((y4<CardInfo>) new AbstractC3278aq() { // from class: com.ra
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj2) {
                    C11426rF.this.m33610b(alertDialog, (C7724jQ) obj2);
                }
            }, C7715jH.appkey.get(), obj, C11458rl.m33511a((Context) this.f39112b.get()));
        }
    }

    /* renamed from: b */
    public /* synthetic */ void m33605b(EditText editText, C7728jU jUVar, AlertDialog alertDialog, View view) {
        m33616a(jUVar, editText.getText().toString(), alertDialog);
    }

    /* renamed from: b */
    public /* synthetic */ void m33604b(C7727jT jTVar, AlertDialog alertDialog, View view) {
        m33634a(jTVar.getExtraAction().intValue(), jTVar.getExtraBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: b */
    public /* synthetic */ void m33603b(C7727jT jTVar, DialogInterface dialogInterface, int i) {
        m33634a(jTVar.getExtraAction().intValue(), jTVar.getExtraBody());
        this.f39115e.set(true);
    }

    /* renamed from: b */
    public /* synthetic */ void m33602b(C7727jT jTVar, View view, AlertDialog alertDialog, View view2) {
        if (jTVar.getDialogStyle().intValue() == 5) {
            C11399qf qfVar = (C11399qf) view.findViewWithTag("video");
            qfVar.m33682d();
            qfVar.setVisibility(8);
        }
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: b */
    public /* synthetic */ void m33601b(C7732jY jYVar, View view) {
        m33634a(jYVar.getExtraAction().intValue(), jYVar.getExtraBody());
    }

    /* renamed from: c */
    public /* synthetic */ void m33598c(AlertDialog alertDialog, C7724jQ jQVar) {
        C15950tt.m24771b().m24773a();
        if (jQVar.getCode() == 200) {
            Toast.makeText(this.f39112b.get(), String.format(C11458rl.m33484e(this.f39118h), jQVar.getData().getTime()), 1).show();
            this.f39117g.set(jQVar.getData().getToken());
            this.f39112b.get().getSharedPreferences("card", 0).edit().putString("card", jQVar.getData().getCard()).apply();
            this.f39114d.set(true);
            m33636a();
            alertDialog.dismiss();
            m33635a(jQVar.getData().getType());
            return;
        }
        Toast.makeText(this.f39112b.get(), jQVar.getMsg(), 1).show();
    }

    /* renamed from: c */
    public /* synthetic */ void m33595c(EditText editText, final AlertDialog alertDialog, View view) {
        String obj = editText.getText().toString();
        if (!obj.isEmpty()) {
            C15950tt.m24771b().m24772a(this.f39112b.get(), C11458rl.m33486d(this.f39118h));
            C7706iz.m44029b().m44033a((y4<CardInfo>) new AbstractC3278aq() { // from class: com.qp
                @Override // com.AbstractC3278aq
                /* renamed from: a */
                public final void mo33536a(Object obj2) {
                    C11426rF.this.m33589d(alertDialog, (C7724jQ) obj2);
                }
            }, C7715jH.appkey.get(), obj, C11458rl.m33511a((Context) this.f39112b.get()));
        }
    }

    /* renamed from: c */
    public /* synthetic */ void m33594c(EditText editText, C7728jU jUVar, AlertDialog alertDialog, View view) {
        m33616a(jUVar, editText.getText().toString(), alertDialog);
    }

    /* renamed from: c */
    public /* synthetic */ void m33593c(C7727jT jTVar, AlertDialog alertDialog, View view) {
        m33634a(jTVar.getConfirmAction().intValue(), jTVar.getConfirmBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: c */
    public /* synthetic */ void m33592c(C7727jT jTVar, View view, AlertDialog alertDialog, View view2) {
        if (jTVar.getDialogStyle().intValue() == 5) {
            C11399qf qfVar = (C11399qf) view.findViewWithTag("video");
            qfVar.m33682d();
            qfVar.setVisibility(8);
        }
        m33634a(jTVar.getExtraAction().intValue(), jTVar.getExtraBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: c */
    public /* synthetic */ void m33591c(C7732jY jYVar, View view) {
        m33612b(jYVar.getConfirmAction().intValue(), jYVar.getUpdateUrl());
    }

    /* renamed from: d */
    public /* synthetic */ void m33589d(AlertDialog alertDialog, C7724jQ jQVar) {
        C15950tt.m24771b().m24773a();
        if (jQVar.getCode() == 200) {
            Toast.makeText(this.f39112b.get(), String.format(C11458rl.m33484e(this.f39118h), jQVar.getData().getTime()), 1).show();
            this.f39117g.set(jQVar.getData().getToken());
            this.f39112b.get().getSharedPreferences("card", 0).edit().putString("card", jQVar.getData().getCard()).apply();
            this.f39114d.set(true);
            m33636a();
            alertDialog.dismiss();
            m33635a(jQVar.getData().getType());
            return;
        }
        Toast.makeText(this.f39112b.get(), jQVar.getMsg(), 1).show();
    }

    /* renamed from: d */
    public /* synthetic */ void m33588d(EditText editText, C7728jU jUVar, AlertDialog alertDialog, View view) {
        m33616a(jUVar, editText.getText().toString(), alertDialog);
    }

    /* renamed from: d */
    public /* synthetic */ void m33587d(C7727jT jTVar, AlertDialog alertDialog, View view) {
        m33634a(jTVar.getExtraAction().intValue(), jTVar.getExtraBody());
        alertDialog.dismiss();
        this.f39115e.set(true);
    }

    /* renamed from: d */
    public /* synthetic */ void m33586d(C7732jY jYVar, View view) {
        m33634a(jYVar.getExtraAction().intValue(), jYVar.getExtraBody());
    }

    /* renamed from: e */
    public /* synthetic */ void m33585e(C7732jY jYVar, View view) {
        m33612b(jYVar.getConfirmAction().intValue(), jYVar.getUpdateUrl());
    }

    /* renamed from: f */
    public /* synthetic */ void m33584f(C7732jY jYVar, View view) {
        m33634a(jYVar.getExtraAction().intValue(), jYVar.getExtraBody());
    }

    /* renamed from: g */
    public /* synthetic */ void m33583g(C7732jY jYVar, View view) {
        m33612b(jYVar.getConfirmAction().intValue(), jYVar.getUpdateUrl());
    }

    /* renamed from: h */
    public /* synthetic */ void m33582h(C7732jY jYVar, View view) {
        m33634a(jYVar.getExtraAction().intValue(), jYVar.getExtraBody());
    }

    /* renamed from: a */
    public final void m33616a(C7728jU jUVar, String str, final AlertDialog alertDialog) {
        int extraAction = jUVar.getExtraAction();
        if (extraAction != 1) {
            if (extraAction != 2) {
                if (extraAction == 3) {
                    C15950tt.m24771b().m24772a(this.f39112b.get(), "zh".equals(this.f39118h.getLanguage()) ? "获取试用信息中...." : "Getting trial information....");
                    C7706iz b = C7706iz.m44029b();
                    AbstractC3278aq asVar = new AbstractC3278aq() { // from class: com.as
                        @Override // com.AbstractC3278aq
                        /* renamed from: a */
                        public final void mo33536a(Object obj) {
                            C11426rF.this.m33631a(alertDialog, (C7724jQ) obj);
                        }
                    };
                    String str2 = C7715jH.appkey.get();
                    String a = C11458rl.m33511a((Context) this.f39112b.get());
                    if (b != null) {
                        HashMap<String, Object> hashMap = new HashMap<>();
                        hashMap.put(TransferTable.f7663g, str2);
                        hashMap.put(C16443b.f51494f, a);
                        b.m44032a((y4<?>) asVar, hashMap, (a5) EnumC11473s.TRIAL, C7724jQ.class);
                        return;
                    }
                    throw null;
                }
            } else if (!str.isEmpty()) {
                C15950tt.m24771b().m24772a(this.f39112b.get(), "zh".equals(this.f39118h.getLanguage()) ? "获取卡密信息中...." : "Obtaining card secret information....");
                C7706iz b2 = C7706iz.m44029b();
                AbstractC3278aq cxVar = new AbstractC3278aq() { // from class: com.cx
                    @Override // com.AbstractC3278aq
                    /* renamed from: a */
                    public final void mo33536a(Object obj) {
                        C11426rF.this.m33623a((C7726jS) obj);
                    }
                };
                String str3 = C7715jH.appkey.get();
                if (b2 != null) {
                    HashMap<String, Object> hashMap2 = new HashMap<>();
                    hashMap2.put(TransferTable.f7663g, str3);
                    hashMap2.put("card", str);
                    b2.m44032a((y4<?>) cxVar, hashMap2, (a5) EnumC11473s.QUERTCARD, C7726jS.class);
                    return;
                }
                throw null;
            }
        } else if (jUVar.getWeburl() != null && !jUVar.getWeburl().isEmpty()) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(jUVar.getWeburl()));
            if (intent.resolveActivity(this.f39112b.get().getPackageManager()) != null) {
                this.f39112b.get().startActivity(intent);
            } else {
                Toast.makeText(this.f39112b.get(), C11458rl.m33488c(this.f39118h), 1).show();
            }
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m33623a(C7726jS jSVar) {
        String str;
        String str2;
        C15950tt.m24771b().m24773a();
        if (jSVar.getCode() != 200) {
            Toast.makeText(this.f39112b.get(), jSVar.getMsg(), 1).show();
            return;
        }
        switch (jSVar.getData().getType().intValue()) {
            case 1:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Minute Card";
                    break;
                } else {
                    str = "分钟卡";
                    break;
                }
            case 2:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Hour Card";
                    break;
                } else {
                    str = "小时卡";
                    break;
                }
            case 3:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Day Card";
                    break;
                } else {
                    str = "天卡";
                    break;
                }
            case 4:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Week Card";
                    break;
                } else {
                    str = "周卡";
                    break;
                }
            case 5:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Month Card";
                    break;
                } else {
                    str = "月卡";
                    break;
                }
            case 6:
                if (!"zh".equals(this.f39118h.getLanguage())) {
                    str = "Year Card";
                    break;
                } else {
                    str = "年卡";
                    break;
                }
            default:
                str = null;
                break;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(jSVar.getData().getCard());
        sb.append("\n");
        sb.append("zh".equals(this.f39118h.getLanguage()) ? "类型:" : "Type:");
        sb.append(str);
        sb.append("\n");
        sb.append("zh".equals(this.f39118h.getLanguage()) ? "时长:" : "Count:");
        sb.append(jSVar.getData().getValue());
        sb.append("\n");
        sb.append("zh".equals(this.f39118h.getLanguage()) ? "设备码:" : "Mac:");
        sb.append(jSVar.getData().getMac());
        sb.append("\n");
        sb.append("zh".equals(this.f39118h.getLanguage()) ? "激活时间:" : "Activation time:");
        sb.append(jSVar.getData().getUsrTime());
        sb.append("\n");
        sb.append("zh".equals(this.f39118h.getLanguage()) ? "状态:" : "Status:");
        if (jSVar.getData().getUsable().booleanValue()) {
            str2 = "zh".equals(this.f39118h.getLanguage()) ? "正常" : "Normal";
        } else {
            str2 = "zh".equals(this.f39118h.getLanguage()) ? "冻结" : "Frozen";
        }
        sb.append(str2);
        new AlertDialog.Builder(this.f39112b.get()).setTitle("zh".equals(this.f39118h.getLanguage()) ? "提示" : "Tips").setMessage(String.format("zh".equals(this.f39118h.getLanguage()) ? "查询成功\n%s" : "search successful\n%s", sb.toString())).setPositiveButton("zh".equals(this.f39118h.getLanguage()) ? "取消" : "Cancel", (DialogInterface.OnClickListener) null).show();
    }

    /* renamed from: b */
    public void m33613b() {
        EnumC3450at[] atVarArr;
        boolean z;
        AtomicBoolean atomicBoolean;
        Button button;
        View.OnClickListener kGVar;
        Object obj;
        DialogInterface.OnClickListener onClickListener;
        if (!this.f39112b.get().isDestroyed()) {
            boolean z2 = true;
            if (this.f39113c.get().getCode() == 404) {
                System.exit(1);
            }
            EnumC3450at[] flags = EnumC3450at.getFlags(this.f39113c.get().getData().getHandle());
            if (flags.length != 0) {
                int length = flags.length;
                int i = 0;
                while (i < length) {
                    int ordinal = flags[i].ordinal();
                    if (ordinal == 0) {
                        atVarArr = flags;
                        if (!this.f39114d.get()) {
                            if (this.f39113c.get().getData().getSingleVerify() != null) {
                                m33618a(this.f39113c.get().getData().getSingleVerify());
                            } else {
                                z = true;
                                Toast.makeText(this.f39112b.get(), "zh".equals(this.f39118h.getLanguage()) ? "卡密验证模式未找到对应配置规则" : "No corresponding configuration rules were found in card secret verification mode", 1).show();
                                atomicBoolean = this.f39114d;
                                atomicBoolean.set(z);
                            }
                        }
                    } else if (ordinal != 3) {
                        if (ordinal == 4) {
                            final C7732jY softUpdate = this.f39113c.get().getData().getSoftUpdate();
                            if (Integer.parseInt(C7715jH.ver.get()) != softUpdate.getUpdateVer().intValue()) {
                                switch (softUpdate.getDialogStyle().intValue()) {
                                    case 0:
                                    case 1:
                                        atVarArr = flags;
                                        AlertDialog create = new AlertDialog.Builder(this.f39112b.get(), softUpdate.getDialogStyle().intValue() == 0 ? 5 : 4).setTitle(softUpdate.getTitle()).setMessage(softUpdate.getMsg()).setCancelable(!softUpdate.getCancelable().booleanValue()).create();
                                        if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                            onClickListener = null;
                                            create.setButton(-1, softUpdate.getConfirmText(), (DialogInterface.OnClickListener) null);
                                        } else {
                                            onClickListener = null;
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getCancelText())) {
                                            create.setButton(-2, softUpdate.getCancelText(), onClickListener);
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                            create.setButton(-3, softUpdate.getExtraText(), onClickListener);
                                        }
                                        create.show();
                                        if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                            create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.bn
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    C11426rF.this.m33615a(softUpdate, view);
                                                }
                                            });
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                            create.getButton(-3).setOnClickListener(new View.OnClickListener() { // from class: com.kF
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    C11426rF.this.m33601b(softUpdate, view);
                                                }
                                            });
                                        }
                                        if (Build.VERSION.SDK_INT >= 28) {
                                            ViewGroup viewGroup = (ViewGroup) ((Window) Objects.requireNonNull(create.getWindow())).getDecorView();
                                            ((TextView) viewGroup.findViewById(16908299)).setTextColor(softUpdate.getMsgColor().intValue());
                                            m33627a(viewGroup, softUpdate.getTitle(), softUpdate.getTitleColor().intValue());
                                        } else {
                                            try {
                                                Field declaredField = AlertDialog.class.getDeclaredField("mAlert");
                                                declaredField.setAccessible(true);
                                                Object obj2 = declaredField.get(create);
                                                Field declaredField2 = Objects.requireNonNull(obj2).getClass().getDeclaredField("mMessageView");
                                                declaredField2.setAccessible(true);
                                                TextView textView = (TextView) declaredField2.get(obj2);
                                                if (textView != null) {
                                                    textView.setTextColor(softUpdate.getMsgColor().intValue());
                                                }
                                                Field declaredField3 = Objects.requireNonNull(obj2).getClass().getDeclaredField("mTitleView");
                                                declaredField3.setAccessible(true);
                                                TextView textView2 = (TextView) declaredField3.get(obj2);
                                                if (textView2 != null) {
                                                    textView2.setTextColor(softUpdate.getTitleColor().intValue());
                                                }
                                            } catch (Exception unused) {
                                            }
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                            create.getButton(-1).setTextColor(softUpdate.getConfirmTextColor().intValue());
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                            create.getButton(-3).setTextColor(softUpdate.getExtraTextColor().intValue());
                                        }
                                        if (!C11458rl.m33501a(softUpdate.getCancelText())) {
                                            create.getButton(-2).setTextColor(softUpdate.getCancelTextColor().intValue());
                                            break;
                                        }
                                        break;
                                    case 2:
                                        atVarArr = flags;
                                        try {
                                            View inflate = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser("res/layout/arm_ios.xml"), (ViewGroup) null);
                                            C11221pR pRVar = (C11221pR) inflate.findViewWithTag("cardview");
                                            pRVar.setRadius(45.0f);
                                            pRVar.setCardElevation(1.0f);
                                            pRVar.setPreventCornerOverlap(false);
                                            final AlertDialog show = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate).setCancelable(!softUpdate.getCancelable().booleanValue()).show();
                                            ((Window) Objects.requireNonNull(show.getWindow())).setBackgroundDrawableResource(17170445);
                                            inflate.findViewWithTag("et").setVisibility(8);
                                            TextView textView3 = (TextView) inflate.findViewWithTag("title");
                                            TextView textView4 = (TextView) inflate.findViewWithTag("msg");
                                            textView3.setText(softUpdate.getTitle());
                                            textView3.setTextColor(softUpdate.getTitleColor().intValue());
                                            textView4.setText(softUpdate.getMsg());
                                            textView4.setTextColor(softUpdate.getMsgColor().intValue());
                                            Button button2 = (Button) inflate.findViewWithTag("bt1");
                                            Button button3 = (Button) inflate.findViewWithTag("bt2");
                                            Button button4 = (Button) inflate.findViewWithTag("bt3");
                                            button3.setVisibility(8);
                                            button4.setVisibility(8);
                                            button2.setVisibility(8);
                                            if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                                button4.setVisibility(0);
                                                button4.setText(softUpdate.getConfirmText());
                                                button4.setOnClickListener(new View.OnClickListener() { // from class: com.lw
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33591c(softUpdate, view);
                                                    }
                                                });
                                                button4.setTextColor(softUpdate.getConfirmTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getCancelText())) {
                                                button2.setVisibility(0);
                                                button2.setText(softUpdate.getCancelText());
                                                button2.setOnClickListener(new View.OnClickListener() { // from class: com.iy
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        show.dismiss();
                                                    }
                                                });
                                                button2.setTextColor(softUpdate.getCancelTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                                button3.setVisibility(0);
                                                button3.setText(softUpdate.getExtraText());
                                                kGVar = new View.OnClickListener() { // from class: com.lv
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33586d(softUpdate, view);
                                                    }
                                                };
                                                button = button3;
                                                button.setOnClickListener(kGVar);
                                                button.setTextColor(softUpdate.getExtraTextColor().intValue());
                                                break;
                                            }
                                        } catch (IOException unused2) {
                                            throw new AndroidRuntimeException();
                                        }
                                        break;
                                    case 3:
                                    case 4:
                                        atVarArr = flags;
                                        try {
                                            final View inflate2 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(softUpdate.getDialogStyle().intValue() == 3 ? "res/layout/arm_wave.xml" : "res/layout/arm_video.xml"), (ViewGroup) null);
                                            C11221pR pRVar2 = (C11221pR) inflate2.findViewWithTag("cardview");
                                            pRVar2.setRadius(45.0f);
                                            pRVar2.setCardElevation(1.0f);
                                            pRVar2.setPreventCornerOverlap(false);
                                            final AlertDialog show2 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate2).setCancelable(!softUpdate.getCancelable().booleanValue()).show();
                                            ((Window) Objects.requireNonNull(show2.getWindow())).setBackgroundDrawableResource(17170445);
                                            if (softUpdate.getDialogStyle().intValue() == 4) {
                                                C11399qf qfVar = (C11399qf) inflate2.findViewWithTag("video");
                                                qfVar.setVideoURI(Uri.parse(softUpdate.getBackgroundUrl()));
                                                qfVar.requestFocus();
                                                qfVar.setOnPreparedListener(C11266pi.f38553a);
                                                qfVar.start();
                                            }
                                            ((C11226pW) inflate2.findViewWithTag("app_icon")).setBackground(C11458rl.m33485e(this.f39112b.get()));
                                            ((TextView) inflate2.findViewWithTag("app_ver")).setText(C11458rl.m33487d(this.f39112b.get()) + "(" + C11458rl.m33490c(this.f39112b.get()) + ")");
                                            ((TextView) inflate2.findViewWithTag("app_name")).setText(C11458rl.m33494b(this.f39112b.get()));
                                            inflate2.findViewWithTag("et").setVisibility(8);
                                            TextView textView5 = (TextView) inflate2.findViewWithTag("title");
                                            TextView textView6 = (TextView) inflate2.findViewWithTag("msg");
                                            textView5.setText(softUpdate.getTitle());
                                            textView5.setTextColor(softUpdate.getTitleColor().intValue());
                                            textView6.setText(softUpdate.getMsg());
                                            textView6.setTextColor(softUpdate.getMsgColor().intValue());
                                            Button button5 = (Button) inflate2.findViewWithTag("bt1");
                                            Button button6 = (Button) inflate2.findViewWithTag("bt2");
                                            Button button7 = (Button) inflate2.findViewWithTag("bt3");
                                            button6.setVisibility(8);
                                            button7.setVisibility(8);
                                            button5.setVisibility(8);
                                            if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                                button7.setVisibility(0);
                                                button7.setText(softUpdate.getConfirmText());
                                                button7.setOnClickListener(new View.OnClickListener() { // from class: com.eg
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33585e(softUpdate, view);
                                                    }
                                                });
                                                button7.setTextColor(softUpdate.getConfirmTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getCancelText())) {
                                                button5.setVisibility(0);
                                                button5.setText(softUpdate.getCancelText());
                                                button5.setOnClickListener(new View.OnClickListener() { // from class: com.gQ
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.m33614a(C7732jY.this, inflate2, show2, view);
                                                    }
                                                });
                                                button5.setTextColor(softUpdate.getCancelTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                                button6.setVisibility(0);
                                                button6.setText(softUpdate.getExtraText());
                                                kGVar = new View.OnClickListener() { // from class: com.rB
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33584f(softUpdate, view);
                                                    }
                                                };
                                                button = button6;
                                                button.setOnClickListener(kGVar);
                                                button.setTextColor(softUpdate.getExtraTextColor().intValue());
                                                break;
                                            }
                                        } catch (IOException unused3) {
                                            throw new AndroidRuntimeException();
                                        }
                                        break;
                                    case 5:
                                    case 6:
                                    case 7:
                                        try {
                                            View inflate3 = LayoutInflater.from(this.f39112b.get()).inflate(this.f39112b.get().getAssets().openXmlResourceParser(softUpdate.getDialogStyle().intValue() == 5 ? "res/layout/arm_gif.xml" : "res/layout/arm_bilibili.xml"), (ViewGroup) null);
                                            final AlertDialog show3 = new AlertDialog.Builder(this.f39112b.get(), 4).setView(inflate3).setCancelable(!softUpdate.getCancelable().booleanValue()).show();
                                            ((Window) Objects.requireNonNull(show3.getWindow())).setBackgroundDrawableResource(17170445);
                                            if (softUpdate.getDialogStyle().intValue() == 5) {
                                                C11221pR pRVar3 = (C11221pR) inflate3.findViewWithTag("cardview");
                                                pRVar3.setRadius(45.0f);
                                                pRVar3.setCardElevation(1.0f);
                                                pRVar3.setPreventCornerOverlap(false);
                                                ImageView imageView = (ImageView) inflate3.findViewWithTag("gif");
                                                C11197ou ouVar = (C11197ou) ComponentCallbacks2C7966jp.m43693a(this.f39112b.get()).m34052e().m34275b();
                                                if (C11458rl.m33501a(softUpdate.getBackgroundUrl())) {
                                                    atVarArr = flags;
                                                    obj = C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/arm_default_gif.gif"));
                                                } else {
                                                    atVarArr = flags;
                                                    obj = softUpdate.getBackgroundUrl();
                                                }
                                                ouVar.m34266a(obj);
                                                ouVar.m34270a(imageView);
                                            } else {
                                                atVarArr = flags;
                                                if (softUpdate.getDialogStyle().intValue() == 6) {
                                                    byte[] a = C11458rl.m33505a(this.f39112b.get().getClassLoader().getResourceAsStream("res/drawable/bilibili.png"));
                                                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(a, 0, a.length);
                                                    if (decodeByteArray.getNinePatchChunk() != null) {
                                                        inflate3.findViewWithTag("root").setBackground(C5164fv.create9PatchDrawable(this.f39112b.get(), decodeByteArray, (String) null));
                                                    }
                                                    show3.getWindow().setLayout(-1, -2);
                                                } else if (softUpdate.getDialogStyle().intValue() == 7) {
                                                    ((C11223pT) inflate3.findViewWithTag("root")).m34212a(this.f39112b.get(), softUpdate.getBackgroundUrl());
                                                }
                                            }
                                            inflate3.findViewWithTag("et").setVisibility(8);
                                            TextView textView7 = (TextView) inflate3.findViewWithTag("title");
                                            TextView textView8 = (TextView) inflate3.findViewWithTag("msg");
                                            textView7.setText(softUpdate.getTitle());
                                            textView7.setTextColor(softUpdate.getTitleColor().intValue());
                                            textView8.setText(softUpdate.getMsg());
                                            textView8.setTextColor(softUpdate.getMsgColor().intValue());
                                            Button button8 = (Button) inflate3.findViewWithTag("bt1");
                                            button = (Button) inflate3.findViewWithTag("bt2");
                                            Button button9 = (Button) inflate3.findViewWithTag("bt3");
                                            button.setVisibility(8);
                                            button9.setVisibility(8);
                                            button8.setVisibility(8);
                                            if (!C11458rl.m33501a(softUpdate.getConfirmText())) {
                                                button9.setVisibility(0);
                                                button9.setText(softUpdate.getConfirmText());
                                                button9.setOnClickListener(new View.OnClickListener() { // from class: com.jl
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33583g(softUpdate, view);
                                                    }
                                                });
                                                button9.setTextColor(softUpdate.getConfirmTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getCancelText())) {
                                                button8.setVisibility(0);
                                                button8.setText(softUpdate.getCancelText());
                                                button8.setOnClickListener(new View.OnClickListener() { // from class: com.r
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        show3.dismiss();
                                                    }
                                                });
                                                button8.setTextColor(softUpdate.getCancelTextColor().intValue());
                                            }
                                            if (!C11458rl.m33501a(softUpdate.getExtraText())) {
                                                button.setVisibility(0);
                                                button.setText(softUpdate.getExtraText());
                                                kGVar = new View.OnClickListener() { // from class: com.kG
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view) {
                                                        C11426rF.this.m33582h(softUpdate, view);
                                                    }
                                                };
                                                button.setOnClickListener(kGVar);
                                                button.setTextColor(softUpdate.getExtraTextColor().intValue());
                                                break;
                                            }
                                        } catch (IOException unused4) {
                                            throw new AndroidRuntimeException();
                                        }
                                        break;
                                    default:
                                        atVarArr = flags;
                                        Toast.makeText(this.f39112b.get(), C11458rl.m33491b(this.f39118h) + softUpdate.getDialogStyle(), 1).show();
                                        break;
                                }
                            } else {
                                atVarArr = flags;
                            }
                        } else {
                            if (ordinal == 5 && !this.f39116f.get()) {
                                if (this.f39113c.get().getData().getSoftCustom() == null) {
                                    Activity activity = this.f39112b.get();
                                    String str = "zh".equals(this.f39118h.getLanguage()) ? "自定义模块未找到对应配置规则" : "The custom module did not find the corresponding configuration rule";
                                    int i2 = z2 ? 1 : 0;
                                    int i3 = z2 ? 1 : 0;
                                    Toast.makeText(activity, str, i2).show();
                                } else if (this.f39113c.get().getData().getSoftCustom().getCustomInvokeMode().intValue() == 0) {
                                    C5165fw.m52404a(this.f39113c.get().getData().getSoftCustom(), this.f39112b.get());
                                }
                                this.f39116f.set(z2);
                            }
                            atVarArr = flags;
                        }
                    } else {
                        atVarArr = flags;
                        if (!this.f39115e.get()) {
                            if (this.f39113c.get().getData().getRemoteNotice() != null) {
                                m33622a(this.f39113c.get().getData().getRemoteNotice());
                            } else {
                                z = true;
                                Toast.makeText(this.f39112b.get(), "zh".equals(this.f39118h.getLanguage()) ? "公告模式未找到对应配置规则" : "No corresponding configuration rules found in announcement mode", 1).show();
                                atomicBoolean = this.f39115e;
                                atomicBoolean.set(z);
                            }
                        }
                    }
                    i++;
                    flags = atVarArr;
                    z2 = true;
                }
            }
        }
    }
}
