package com.wasai.apk.p432g;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.AudioChatActivity;
import com.wasai.apk.activity.VideoChatOneActivity2;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.VideoSignBean;
import com.wasai.apk.dialog.VipDialog;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.socket.ConnectHelper;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import p054c.Call;
import sakura.bottommenulibrary.bottompopfragmentmenu.BottomMenuFragment;
import sakura.bottommenulibrary.bottompopfragmentmenu.MenuItem;

/* renamed from: com.wasai.apk.g.b */
/* loaded from: classes2.dex */
public class AudioVideoRequester {

    /* renamed from: a */
    private WeakReference<Activity> f22920a;

    /* renamed from: b */
    private boolean f22921b;

    /* renamed from: c */
    private int f22922c;

    /* renamed from: d */
    private String f22923d;

    /* renamed from: e */
    private String f22924e;

    /* renamed from: f */
    private Activity f22925f;

    public AudioVideoRequester(Activity activity, boolean z, int i, String str, String str2) {
        this.f22925f = activity;
        this.f22920a = new WeakReference<>(activity);
        this.f22921b = z;
        this.f22922c = i;
        this.f22923d = str;
        this.f22924e = str2;
    }

    /* renamed from: a */
    public final void m4060a() {
        new BottomMenuFragment(this.f22920a.get()).m40a(new MenuItem("视频通话")).m40a(new MenuItem("语音通话")).m42a(new BottomMenuFragment.AbstractC7443a() { // from class: com.wasai.apk.g.b.1
            @Override // sakura.bottommenulibrary.bottompopfragmentmenu.BottomMenuFragment.AbstractC7443a
            /* renamed from: a */
            public void mo38a(TextView textView, int i) {
                if (i == 0) {
                    AudioVideoRequester.this.m4052b();
                } else {
                    AudioVideoRequester.this.m4050c();
                }
            }
        }).m43a();
    }

    /* renamed from: b */
    public final void m4052b() {
        m4059a(1);
    }

    /* renamed from: c */
    public final void m4050c() {
        m4059a(2);
    }

    /* renamed from: a */
    private void m4059a(final int i) {
        if (!this.f22921b || !AppManager.m4489h().m4491f().isSVip()) {
            m4053a(this.f22921b, i);
        } else {
            m4057a(new OnCommonListener<Boolean>() { // from class: com.wasai.apk.g.b.2
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Boolean bool) {
                    if (bool.booleanValue()) {
                        AudioVideoRequester bVar = AudioVideoRequester.this;
                        bVar.m4053a(bVar.f22921b, i);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4053a(boolean z, final int i) {
        if (!AppManager.m4489h().m4491f().isSexMan()) {
            long currentTimeMillis = (AppManager.m4489h().f22025b - System.currentTimeMillis()) / 1000;
            if (currentTimeMillis > 0) {
                ToastUtil.m3820a("修改收费设置，" + currentTimeMillis + "秒后可发起通话");
                return;
            } else if (Build.VERSION.SDK_INT >= 23 && AppManager.m4489h().checkSelfPermission("android.permission.CAMERA") != 0) {
                ToastUtil.m3820a("没有摄头权限，无法进入通话！");
                return;
            }
        }
        m4045f();
        HashMap hashMap = new HashMap();
        Log.v("ltl", "userId is " + m4048d() + " otherId is " + this.f22922c);
        hashMap.put("userId", z ? m4048d() : Integer.valueOf(this.f22922c));
        hashMap.put("anthorId", z ? Integer.valueOf(this.f22922c) : m4048d());
        OkHttpUtils.m387e().m380a(ChatApi.f21765N).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<VideoSignBean>>() { // from class: com.wasai.apk.g.b.3
            /* renamed from: a */
            public void onResponse(BaseResponse<VideoSignBean> baseResponse, int i2) {
                if (!((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                    boolean z2 = false;
                    if (baseResponse != null) {
                        if (baseResponse.m_istatus == 1) {
                            VideoSignBean videoSignBean = baseResponse.m_object;
                            if (videoSignBean != null) {
                                AudioVideoRequester.this.m4058a(videoSignBean.roomId, i);
                                z2 = true;
                            } else {
                                ToastUtil.m3823a((int) R.string.system_error);
                            }
                        } else if (baseResponse.m_istatus == -7) {
                            new VipDialog((Activity) AudioVideoRequester.this.f22920a.get(), baseResponse.m_strMessage).show();
                        } else {
                            if (baseResponse.m_istatus == -10) {
                                ConnectHelper.get().checkLogin();
                            }
                            ToastUtil.m3820a(baseResponse.m_strMessage);
                        }
                        if (!z2) {
                            AudioVideoRequester.this.m4046e();
                        }
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i2) {
                try {
                    if (((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                super.onError(eVar, exc, i2);
                AudioVideoRequester.this.m4046e();
                ToastUtil.m3823a((int) R.string.system_error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4058a(final int i, final int i2) {
        String str;
        HashMap hashMap = new HashMap();
        Log.v("ltl", "roomId is " + i + " chatType is " + i2);
        hashMap.put("roomId", Integer.valueOf(i));
        hashMap.put("chatType", Integer.valueOf(i2));
        if (this.f22921b) {
            str = ChatApi.f21767P;
            hashMap.put("userId", m4048d());
            hashMap.put("coverLinkUserId", Integer.valueOf(this.f22922c));
        } else {
            str = ChatApi.f21825au;
            hashMap.put("anchorUserId", m4048d());
            hashMap.put("userId", Integer.valueOf(this.f22922c));
        }
        OkHttpUtils.m387e().m380a(str).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.g.b.4
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i3) {
                if (!((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                    AudioVideoRequester.this.m4046e();
                    if (baseResponse == null) {
                        ToastUtil.m3823a((int) R.string.system_error);
                    } else if (baseResponse.m_istatus == 1) {
                        if (i2 == 1) {
                            Intent intent = new Intent(AppManager.m4489h(), VideoChatOneActivity2.class);
                            intent.putExtra("room_id", i);
                            intent.putExtra("actor_id", AudioVideoRequester.this.f22922c);
                            intent.putExtra("from_type", AudioVideoRequester.this.f22921b ? 0 : 2);
                            ((Activity) AudioVideoRequester.this.f22920a.get()).startActivity(intent);
                            return;
                        }
                        AudioChatActivity.startCall((Context) AudioVideoRequester.this.f22920a.get(), AudioVideoRequester.this.f22922c, i, AudioVideoRequester.this.f22921b);
                    } else if (baseResponse.m_istatus == -2) {
                        String str2 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str2)) {
                            ToastUtil.m3820a(str2);
                        } else {
                            ToastUtil.m3823a((int) R.string.busy_actor);
                        }
                    } else if (baseResponse.m_istatus == -1) {
                        String str3 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str3)) {
                            ToastUtil.m3820a(str3);
                        } else {
                            ToastUtil.m3823a((int) R.string.not_online);
                        }
                    } else if (baseResponse.m_istatus == -3) {
                        String str4 = baseResponse.m_strMessage;
                        if (!TextUtils.isEmpty(str4)) {
                            ToastUtil.m3820a(str4);
                        } else {
                            ToastUtil.m3823a((int) R.string.not_bother);
                        }
                    } else if (baseResponse.m_istatus == -4) {
                        ChargeHelper.m4438a((Activity) AudioVideoRequester.this.f22920a.get());
                    } else if (baseResponse.m_istatus == -7) {
                        new VipDialog((Activity) AudioVideoRequester.this.f22920a.get(), baseResponse.m_strMessage).show();
                    } else {
                        if (baseResponse.m_istatus == -10) {
                            ConnectHelper.get().checkLogin();
                        }
                        ToastUtil.m3820a(baseResponse.m_strMessage);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i3) {
                try {
                    if (((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                super.onError(eVar, exc, i3);
                AudioVideoRequester.this.m4046e();
                ToastUtil.m3823a((int) R.string.system_error);
            }
        });
    }

    /* renamed from: a */
    private void m4057a(final OnCommonListener<Boolean> aVar) {
        m4045f();
        HashMap hashMap = new HashMap();
        hashMap.put("userId", m4048d());
        hashMap.put("coverLinkUserId", Integer.valueOf(this.f22922c));
        hashMap.put("launchUserId", m4048d());
        OkHttpUtils.m387e().m380a(ChatApi.f21899cO).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.g.b.5
            /* renamed from: a */
            public void onResponse(BaseResponse baseResponse, int i) {
                if (!((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                    AudioVideoRequester.this.m4046e();
                    if (baseResponse == null) {
                        ToastUtil.m3823a((int) R.string.system_error);
                    } else if (baseResponse.m_istatus == 1) {
                        aVar.mo3663a(true);
                    } else if (baseResponse.m_istatus == 2) {
                        new AlertDialog.Builder((Context) AudioVideoRequester.this.f22920a.get()).setMessage(baseResponse.m_strMessage).setPositiveButton(R.string.confirm, new DialogInterface.OnClickListener() { // from class: com.wasai.apk.g.b.5.1
                            @Override // android.content.DialogInterface.OnClickListener
                            public void onClick(DialogInterface dialogInterface, int i2) {
                                dialogInterface.dismiss();
                                aVar.mo3663a(true);
                            }
                        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).create().show();
                    } else {
                        ToastUtil.m3820a(baseResponse.m_strMessage);
                    }
                }
            }

            @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
            public void onError(Call eVar, Exception exc, int i) {
                if (!((Activity) AudioVideoRequester.this.f22920a.get()).isFinishing()) {
                    super.onError(eVar, exc, i);
                    AudioVideoRequester.this.m4046e();
                    ToastUtil.m3823a((int) R.string.system_error);
                }
            }
        });
    }

    /* renamed from: d */
    private String m4048d() {
        return AppManager.m4489h().m4491f().t_id + "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m4046e() {
        if (this.f22920a.get() instanceof BaseActivity) {
            ((BaseActivity) this.f22920a.get()).dismissLoadingDialog();
        }
    }

    /* renamed from: f */
    private void m4045f() {
        if (this.f22920a.get() instanceof BaseActivity) {
            ((BaseActivity) this.f22920a.get()).showLoadingDialog();
        }
    }
}
