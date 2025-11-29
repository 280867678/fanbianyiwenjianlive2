package com.wasai.apk.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.wasai.apk.R;
import com.wasai.apk.activity.ActorVideoPlayActivity;
import com.wasai.apk.activity.PhotoActivity;
import com.wasai.apk.activity.VipCenterActivity;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ActiveFileBean;
import com.wasai.apk.bean.AlbumBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.ChargeHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.Map;
import p054c.Call;

/* renamed from: com.wasai.apk.dialog.j */
/* loaded from: classes2.dex */
public class LookResourceDialog extends Dialog {

    /* renamed from: a */
    private Activity f22261a;

    /* renamed from: b */
    private Map<String, Object> f22262b;

    /* renamed from: c */
    private String f22263c;

    /* renamed from: d */
    private SpannableString f22264d;

    /* renamed from: e */
    private OnCommonListener<Boolean> f22265e;

    /* renamed from: f */
    private AjaxCallback<BaseResponse> f22266f = new AjaxCallback<BaseResponse>() { // from class: com.wasai.apk.dialog.j.6
        /* renamed from: a */
        public void onResponse(BaseResponse baseResponse, int i) {
            if (LookResourceDialog.this.f22261a != null && !LookResourceDialog.this.f22261a.isFinishing()) {
                boolean z = false;
                if (baseResponse == null) {
                    ToastUtil.m3822a(LookResourceDialog.this.f22261a, (int) R.string.system_error);
                } else if (baseResponse.m_istatus == 1 || baseResponse.m_istatus == 2) {
                    if (baseResponse.m_istatus == 2) {
                        ToastUtil.m3821a(LookResourceDialog.this.f22261a, "无需支付");
                    }
                    z = true;
                } else if (baseResponse.m_istatus == -1) {
                    ChargeHelper.m4438a(LookResourceDialog.this.f22261a);
                } else {
                    ToastUtil.m3821a(LookResourceDialog.this.f22261a, baseResponse.m_strMessage);
                }
                m4210a(z);
            }
        }

        @Override // com.wasai.apk.p432g.AjaxCallback, com.zhy.p455a.p456a.p458b.AbstractC6804a
        public void onError(Call eVar, Exception exc, int i) {
            if (LookResourceDialog.this.f22261a != null && !LookResourceDialog.this.f22261a.isFinishing()) {
                super.onError(eVar, exc, i);
                LookResourceDialog.this.f22265e.mo3663a(false);
                ToastUtil.m3822a(LookResourceDialog.this.f22261a, (int) R.string.system_error);
            }
        }

        /* renamed from: a */
        private void m4210a(boolean z) {
            if (LookResourceDialog.this.f22265e != null) {
                LookResourceDialog.this.f22265e.mo3663a(Boolean.valueOf(z));
            }
        }
    };

    private LookResourceDialog(Activity activity, Map<String, Object> map, String str, SpannableString spannableString, OnCommonListener<Boolean> aVar) {
        super(activity);
        this.f22261a = activity;
        this.f22262b = map;
        this.f22262b.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        this.f22263c = str;
        this.f22264d = spannableString;
        this.f22265e = aVar;
    }

    /* renamed from: a */
    public static void m4220a(Activity activity, final AlbumBean albumBean, int i, final OnCommonListener<Boolean> aVar) {
        if (albumBean != null) {
            OnCommonListener<Boolean> aVar2 = new OnCommonListener<Boolean>() { // from class: com.wasai.apk.dialog.j.1
                /* renamed from: a  reason: avoid collision after fix types in other method */
                public void mo3663a(Boolean bool) {
                    if (bool.booleanValue()) {
                        AlbumBean.this.is_see = 1;
                    }
                    OnCommonListener aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.mo3663a(bool);
                    }
                }
            };
            boolean z = true;
            String str = albumBean.t_file_type == 1 ? ChatApi.f21774W : ChatApi.f21773V;
            HashMap hashMap = new HashMap();
            hashMap.put(albumBean.t_file_type == 1 ? "videoId" : "photoId", Integer.valueOf(albumBean.t_id));
            hashMap.put("coverConsumeUserId", Integer.valueOf(i));
            if (albumBean.t_file_type != 1) {
                z = false;
            }
            new LookResourceDialog(activity, hashMap, str, m4218a(z, albumBean.t_money), aVar2).show();
        }
    }

    /* renamed from: a */
    public static void m4221a(final Activity activity, final ActiveFileBean activeFileBean, final int i, final OnCommonListener<Boolean> aVar) {
        AbstractC5671a aVar2 = new AbstractC5671a() { // from class: com.wasai.apk.dialog.j.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
            }

            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(Boolean bool) {
                if (this.f22277e || bool.booleanValue()) {
                    if (ActiveFileBean.this.t_file_type == 1) {
                        ActorVideoPlayActivity.start(activity, i, ActiveFileBean.this.t_file_url);
                    } else {
                        Intent intent = new Intent(activity, PhotoActivity.class);
                        intent.putExtra("image_url", ActiveFileBean.this.t_file_url);
                        activity.startActivity(intent);
                    }
                }
                if (this.f22277e) {
                    return;
                }
                if (bool.booleanValue()) {
                    ActiveFileBean.this.isConsume = 1;
                    OnCommonListener aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.mo3663a(true);
                        return;
                    }
                    return;
                }
                OnCommonListener aVar4 = aVar;
                if (aVar4 != null) {
                    aVar4.mo3663a(false);
                }
            }
        };
        boolean z = true;
        if (activeFileBean.judgePrivate(i)) {
            HashMap hashMap = new HashMap();
            hashMap.put("fileId", Integer.valueOf(activeFileBean.t_id));
            String str = ChatApi.f21837bF;
            if (activeFileBean.t_file_type != 1) {
                z = false;
            }
            new LookResourceDialog(activity, hashMap, str, m4218a(z, activeFileBean.t_gold), aVar2).show();
            return;
        }
        aVar2.f22277e = true;
        aVar2.mo3663a(true);
    }

    /* renamed from: a */
    private static SpannableString m4218a(boolean z, int i) {
        String str = z ? "查看本视频需要支付 %s金币 哦!" : "查看本图片需要支付 %s金币 哦!";
        int indexOf = str.indexOf("%s");
        SpannableString spannableString = new SpannableString(String.format(str, Integer.valueOf(i)));
        spannableString.setSpan(new ForegroundColorSpan(AppManager.m4489h().getResources().getColor(R.color.main)), indexOf, String.valueOf(i).length() + indexOf, 33);
        return spannableString;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_pay_video_layout);
        if (getWindow() != null) {
            getWindow().setGravity(17);
            ((TextView) findViewById(R.id.des_tv)).setText(this.f22264d);
            findViewById(R.id.vip_btn).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.j.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.this.f22261a.startActivity(new Intent(LookResourceDialog.this.getContext(), VipCenterActivity.class));
                    LookResourceDialog.this.dismiss();
                }
            });
            ((TextView) findViewById(R.id.cancel_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.j.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    LookResourceDialog.this.dismiss();
                }
            });
            ((TextView) findViewById(R.id.confirm_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.dialog.j.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    OkHttpUtils.m387e().m380a(LookResourceDialog.this.f22263c).m377a("param", ParamUtil.m3839a(LookResourceDialog.this.f22262b)).m378a().m350b(LookResourceDialog.this.f22266f);
                    LookResourceDialog.this.dismiss();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LookResourceDialog.java */
    /* renamed from: com.wasai.apk.dialog.j$a */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC5671a implements OnCommonListener<Boolean> {

        /* renamed from: e */
        boolean f22277e;

        private AbstractC5671a() {
        }
    }
}
