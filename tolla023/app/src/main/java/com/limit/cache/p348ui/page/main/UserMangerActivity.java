package com.limit.cache.p348ui.page.main;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.arialyy.aria.core.Aria;
import com.basics.frame.bean.Auth;
import com.basics.frame.bean.UpdateMineUiEvent;
import com.basics.frame.bean.UpdateUserClearInfoEvent;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.basics.frame.dialog.DialogC3392b;
import com.blankj.utilcode.util.C3476p;
import com.bumptech.glide.ComponentCallbacks2C3509c;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.UpdateAvatarResult;
import com.limit.cache.p341d.C5477j;
import com.limit.cache.p341d.C5484n;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p348ui.page.login.LoginObActivity;
import com.limit.cache.p348ui.page.mine.pwd.SetAccountPwdActivity;
import com.limit.cache.p348ui.page.mine.user.UpdateAccountActivity;
import com.p490wr.p491xf0493707.R;
import com.umeng.analytics.pro.C6817am;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yalantis.ucrop.C7186i;
import de.hdodenhof.circleimageview.CircleImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC8178m;
import org.greenrobot.eventbus.C8162c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1457d;
import p063c.p089d.p090a.p093l.C1465a0;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1478j;
import p063c.p089d.p090a.p093l.C1484o;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1498z;
import p063c.p221k.p222a.C3128b;
import p063c.p221k.p222a.p223a.C3125a;
import p063c.p221k.p222a.p224l.AbstractC3139b;
import p063c.p221k.p222a.p226n.p228b.p229b.C3148c;
import p426f.p429c0.C7451f;
import p426f.p440x.p442c.C7598g;
import p426f.p440x.p442c.C7603l;
import p426f.p440x.p442c.C7610r;
import p451h.AbstractC7656d0;
import p451h.C7924y;
import p451h.C7926z;

@Route(path = "/app/UserMangerActivity")
/* renamed from: com.limit.cache.ui.page.main.UserMangerActivity */
/* loaded from: classes.dex */
public final class UserMangerActivity extends PlayerBaseActivity {

    /* renamed from: u */
    public static final C6115a f24578u = new C6115a(null);

    /* renamed from: v */
    private static final String f24579v;

    /* renamed from: w */
    private static final String f24580w;

    /* renamed from: A */
    private int f24581A;

    /* renamed from: x */
    private UserInfo f24582x;

    /* renamed from: y */
    private DialogC3392b f24583y;

    /* renamed from: z */
    private DialogC3392b f24584z;

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$a */
    /* loaded from: classes.dex */
    public static final class C6115a {
        private C6115a() {
        }

        public /* synthetic */ C6115a(C7598g c7598g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$b */
    /* loaded from: classes.dex */
    public static final class C6116b extends AbstractC5583c<Auth> {
        C6116b() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n("");
            ApplicationC5437b.f23061h.m15533m("");
            ApplicationC5437b.f23061h.m15531o(auth);
            UserMangerActivity.this.m6192z1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$c */
    /* loaded from: classes.dex */
    public static final class C6117c extends AbstractC5583c<Auth> {
        C6117c() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(Auth auth) {
            ApplicationC5437b.f23061h.m15532n("");
            ApplicationC5437b.f23061h.m15533m("");
            ApplicationC5437b.f23061h.m15531o(auth);
            UserMangerActivity.this.m6192z1();
            UserMangerActivity.this.f24581A = 0;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d */
    /* loaded from: classes.dex */
    public static final class C6118d implements C3476p.AbstractC3478b {

        /* renamed from: a */
        final /* synthetic */ int f24587a;

        /* renamed from: b */
        final /* synthetic */ UserMangerActivity f24588b;

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C6119a extends AbstractC3139b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f24589a;

            C6119a(UserMangerActivity userMangerActivity) {
                this.f24589a = userMangerActivity;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                C7603l.m1980e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f24589a;
                String str = arrayList.get(0).f13123c;
                C7603l.m1981d(str, "photos[0].path");
                userMangerActivity.m6231L1(str);
                DialogC3392b dialogC3392b = this.f24589a.f24584z;
                if (dialogC3392b == null) {
                    return;
                }
                dialogC3392b.dismiss();
            }
        }

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$b */
        /* loaded from: classes.dex */
        public static final class C6120b extends AbstractC3139b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f24590a;

            C6120b(UserMangerActivity userMangerActivity) {
                this.f24590a = userMangerActivity;
            }

            @Override // p063c.p221k.p222a.p224l.AbstractC3139b
            /* renamed from: a */
            public void mo5632a(ArrayList<C3148c> arrayList, boolean z) {
                C7603l.m1980e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f24590a;
                String str = arrayList.get(0).f13123c;
                C7603l.m1981d(str, "photos[0].path");
                userMangerActivity.m6231L1(str);
                DialogC3392b dialogC3392b = this.f24590a.f24584z;
                if (dialogC3392b == null) {
                    return;
                }
                dialogC3392b.dismiss();
            }
        }

        C6118d(int i, UserMangerActivity userMangerActivity) {
            this.f24587a = i;
            this.f24588b = userMangerActivity;
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: a */
        public void mo5629a(List<String> list) {
            C3125a m16064i;
            AbstractC3139b c6120b;
            C7603l.m1980e(list, "permissionsGranted");
            if (this.f24587a == 0) {
                m16064i = C3128b.m16052b(this.f24588b, true, C1484o.m21662e()).m16063j(1).m16061l(false).m16062k(C7603l.m1974k(this.f24588b.getPackageName(), ".fileProvider")).m16060m(false).m16064i(false);
                c6120b = new C6119a(this.f24588b);
            } else {
                m16064i = C3128b.m16050d(this.f24588b).m16063j(1).m16061l(false).m16062k(C7603l.m1974k(this.f24588b.getPackageName(), ".fileProvider")).m16060m(false).m16064i(false);
                c6120b = new C6120b(this.f24588b);
            }
            m16064i.m16056q(c6120b);
        }

        @Override // com.blankj.utilcode.util.C3476p.AbstractC3478b
        /* renamed from: b */
        public void mo5628b(List<String> list, List<String> list2) {
            C7603l.m1980e(list, "permissionsDeniedForever");
            C7603l.m1980e(list2, "permissionsDenied");
            C1467b0.m21713e(this.f24588b, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$e */
    /* loaded from: classes.dex */
    public static final class C6121e implements TextWatcher {

        /* renamed from: a */
        final /* synthetic */ C7610r<String> f24591a;

        /* renamed from: b */
        final /* synthetic */ EditText f24592b;

        /* renamed from: c */
        final /* synthetic */ ImageView f24593c;

        C6121e(C7610r<String> c7610r, EditText editText, ImageView imageView) {
            this.f24591a = c7610r;
            this.f24592b = editText;
            this.f24593c = imageView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7603l.m1980e(editable, C6817am.f26892aB);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
            this.f24591a.f29961a = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7603l.m1980e(charSequence, C6817am.f26892aB);
            boolean z = true;
            try {
                if (C1465a0.m21723h(charSequence.toString())) {
                    this.f24592b.setText(this.f24591a.f29961a);
                    this.f24592b.setSelection(this.f24591a.f29961a.length() - 1);
                }
            } catch (Exception e) {
                C1474g.f6864a.m21704a(e.toString());
            }
            ImageView imageView = this.f24593c;
            int i4 = 0;
            if (charSequence.length() != 0) {
                z = false;
            }
            if (z) {
                i4 = 8;
            }
            imageView.setVisibility(i4);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$f */
    /* loaded from: classes.dex */
    public static final class C6122f extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f24595e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6122f(String str) {
            super(UserMangerActivity.this, true);
            this.f24595e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C5477j.m8307f("提示", str);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            TextView textView = (TextView) UserMangerActivity.this.findViewById(R$id.tv_modify_nick_name);
            if (textView != null) {
                textView.setText(this.f24595e);
            }
            View findViewById = UserMangerActivity.this.findViewById(R$id.view_nickname);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            UserInfo userInfo = UserMangerActivity.this.f24582x;
            if (userInfo != null) {
                userInfo.setNick_name(this.f24595e);
            }
            ApplicationC5437b.f23061h.m15527s(UserMangerActivity.this.f24582x);
            C8162c.m177c().m168l(new UpdateMineUiEvent());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$g */
    /* loaded from: classes.dex */
    public static final class C6123g extends AbstractC5583c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f24597e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6123g(String str) {
            super(UserMangerActivity.this, true);
            this.f24597e = str;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            Drawable drawable;
            TextView textView;
            UserMangerActivity userMangerActivity;
            int i;
            UserMangerActivity userMangerActivity2 = UserMangerActivity.this;
            int i2 = R$id.tv_modify_sex;
            TextView textView2 = (TextView) userMangerActivity2.findViewById(i2);
            if (textView2 != null) {
                if (C7603l.m1984a(this.f24597e, SdkVersion.MINI_VERSION)) {
                    userMangerActivity = UserMangerActivity.this;
                    i = R.string.sex_male;
                } else {
                    userMangerActivity = UserMangerActivity.this;
                    i = R.string.sex_fmale;
                }
                textView2.setText(userMangerActivity.getString(i));
            }
            View findViewById = UserMangerActivity.this.findViewById(R$id.view_sex);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            UserInfo userInfo = UserMangerActivity.this.f24582x;
            if (userInfo != null) {
                userInfo.setSex(Integer.parseInt(this.f24597e));
            }
            UserInfo userInfo2 = UserMangerActivity.this.f24582x;
            if (userInfo2 != null) {
                userInfo2.setIs_sex(1);
            }
            ApplicationC5437b.f23061h.m15527s(UserMangerActivity.this.f24582x);
            C8162c.m177c().m168l(new UpdateMineUiEvent());
            if (C7603l.m1984a(this.f24597e, SdkVersion.MINI_VERSION)) {
                drawable = UserMangerActivity.this.getDrawable(R.drawable.icon_sex_male);
                textView = (TextView) UserMangerActivity.this.findViewById(i2);
                if (textView == null) {
                    return;
                }
            } else {
                drawable = UserMangerActivity.this.getDrawable(R.drawable.icon_sex_woman);
                textView = (TextView) UserMangerActivity.this.findViewById(i2);
                if (textView == null) {
                    return;
                }
            }
            textView.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$h */
    /* loaded from: classes.dex */
    public static final class C6124h extends AbstractC5583c<UpdateAvatarResult> {

        /* renamed from: e */
        final /* synthetic */ File f24599e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C6124h(File file) {
            super(UserMangerActivity.this, true);
            this.f24599e = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UpdateAvatarResult updateAvatarResult) {
            C7603l.m1980e(updateAvatarResult, "updateAvatarResult");
            UserMangerActivity userMangerActivity = UserMangerActivity.this;
            C1467b0.m21713e(userMangerActivity, userMangerActivity.getString(R.string.upload_avatar_success));
            CircleImageView circleImageView = (CircleImageView) UserMangerActivity.this.findViewById(R$id.civ_head);
            C7603l.m1982c(circleImageView);
            ComponentCallbacks2C3509c.m15083u(ApplicationC5437b.f23061h).mo8360u(this.f24599e).mo8397h().m14929B0(circleImageView);
            if (UserMangerActivity.this.f24582x != null) {
                UserInfo userInfo = UserMangerActivity.this.f24582x;
                if (userInfo != null) {
                    userInfo.setAvatar(updateAvatarResult.getAvatar());
                }
                View findViewById = UserMangerActivity.this.findViewById(R$id.view_head);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
            }
            ApplicationC5437b.f23061h.m15527s(UserMangerActivity.this.f24582x);
            C8162c.m177c().m168l(new UpdateMineUiEvent());
        }
    }

    static {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        f24579v = absolutePath;
        f24580w = C7603l.m1974k(absolutePath, "/KuMi/camera/");
    }

    /* renamed from: A1 */
    private final void m6242A1() {
        String nick_name;
        ((LinearLayout) findViewById(R$id.ll_modify_head)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6240C1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_phone)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.a2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6239D1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_nickname)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6238E1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.w1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6237F1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_sex)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.x1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6236G1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.s1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6235H1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout_debug)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.c2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6234I1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_id)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.t1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6233J1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_name)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.b2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6241B1(UserMangerActivity.this, view);
            }
        });
        UserInfo userInfo = this.f24582x;
        if (userInfo == null || (nick_name = userInfo.getNick_name()) == null) {
            nick_name = "";
        }
        C1474g.f6864a.m21703b("strTemp", new C7451f("\\d+").m2318b(nick_name, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B1 */
    public static final void m6241B1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        C5477j.m8322U(userMangerActivity, UpdateAccountActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C1 */
    public static final void m6240C1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f24582x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f24582x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        DialogC3392b dialogC3392b = userMangerActivity.f24584z;
        if (dialogC3392b == null) {
            return;
        }
        dialogC3392b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: D1 */
    public static final void m6239D1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        userMangerActivity.m6222V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: E1 */
    public static final void m6238E1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f24582x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f24582x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        userMangerActivity.m6198t1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F1 */
    public static final void m6237F1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        userMangerActivity.m6194x1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: G1 */
    public static final void m6236G1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        userMangerActivity.m6193y1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H1 */
    public static final void m6235H1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        userMangerActivity.m6201q1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I1 */
    public static final void m6234I1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        userMangerActivity.m6200r1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J1 */
    public static final void m6233J1(UserMangerActivity userMangerActivity, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        C1465a0.m21729b(((TextView) userMangerActivity.findViewById(R$id.tv_modify_id)).getText().toString(), userMangerActivity);
    }

    /* renamed from: K1 */
    private final void m6232K1() {
        TextView textView;
        String str;
        if (ApplicationC5437b.f23061h.m15538h().getBind_ob() == 1) {
            textView = (TextView) findViewById(R$id.tv_modify_pwd);
            str = "修改密码";
        } else {
            textView = (TextView) findViewById(R$id.tv_modify_pwd);
            str = "账密设置";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L1 */
    public final void m6231L1(String str) {
        C7186i.m2848c(Uri.fromFile(new File(str)), Uri.fromFile(m6221W0())).m2845f(1.0f, 1.0f).m2844g(400, 400).m2847d(this);
    }

    /* renamed from: M1 */
    private final void m6230M1(String str) {
        C5594i.m7839b().m7909e0(str).m2583k(C1493w.m21634f(this)).mo2505d(new C6122f(str));
    }

    /* renamed from: N1 */
    private final void m6229N1(String str) {
        C5594i.m7839b().m7907f(str).m2583k(C1493w.m21634f(this)).mo2505d(new C6123g(str));
    }

    /* renamed from: O1 */
    private final void m6228O1(File file) {
        if (file == null || !file.exists()) {
            C1467b0.m21713e(this, "文件不存在");
            return;
        }
        C5594i.m7839b().m7871r(C7926z.C7929c.f31086a.m736c("avatar", file.getName(), AbstractC7656d0.f30130a.m1744a(file, C7924y.f31064c.m750b("multipart/form-data")))).m2583k(C1493w.m21634f(this)).mo2505d(new C6124h(file));
    }

    /* renamed from: V0 */
    private final void m6222V0() {
        UserInfo userInfo = this.f24582x;
        if (TextUtils.isEmpty(userInfo == null ? null : userInfo.getMobile())) {
            C5477j.m8296q(this, 0);
        }
    }

    /* renamed from: W0 */
    private final File m6221W0() {
        File file = new File(f24580w);
        if (!file.exists()) {
            file.mkdirs();
        }
        return new File(file, System.currentTimeMillis() + ".png");
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b5, code lost:
        if (r0 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b8, code lost:
        r0.setCompoundDrawablesWithIntrinsicBounds(r1, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null, (android.graphics.drawable.Drawable) null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e7, code lost:
        if (r0 == null) goto L38;
     */
    /* renamed from: X0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6220X0() {
        Drawable drawable;
        TextView textView;
        UserInfo m15538h = ApplicationC5437b.f23061h.m15538h();
        this.f24582x = m15538h;
        if (m15538h != null) {
            View findViewById = findViewById(R$id.view_sex);
            if (findViewById != null) {
                UserInfo userInfo = this.f24582x;
                int i = 0;
                if (!(userInfo != null && userInfo.getIs_sex() == 2)) {
                    i = 8;
                }
                findViewById.setVisibility(i);
            }
            C1457d.C1458a c1458a = C1457d.f6844a;
            UserInfo userInfo2 = this.f24582x;
            String str = null;
            String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
            CircleImageView circleImageView = (CircleImageView) findViewById(R$id.civ_head);
            C7603l.m1981d(circleImageView, "civ_head");
            c1458a.m21749b(avatar, circleImageView, R.drawable.ic_head_l);
            UserInfo userInfo3 = this.f24582x;
            String nick_name = userInfo3 == null ? null : userInfo3.getNick_name();
            UserInfo userInfo4 = this.f24582x;
            String mobile = userInfo4 == null ? null : userInfo4.getMobile();
            UserInfo userInfo5 = this.f24582x;
            Integer valueOf = userInfo5 == null ? null : Integer.valueOf(userInfo5.getSex());
            C1478j.m21679o(nick_name, (TextView) findViewById(R$id.tv_modify_nick_name));
            TextView textView2 = (TextView) findViewById(R$id.tv_modify_phone);
            if (textView2 != null) {
                textView2.setText(C1465a0.m21718m(mobile));
            }
            if (valueOf == null || valueOf.intValue() != 1) {
                if (valueOf != null && valueOf.intValue() == 2) {
                    int i2 = R$id.tv_modify_sex;
                    TextView textView3 = (TextView) findViewById(i2);
                    if (textView3 != null) {
                        textView3.setText(getString(R.string.sex_fmale));
                    }
                    drawable = getDrawable(R.drawable.icon_sex_woman);
                    textView = (TextView) findViewById(i2);
                }
                TextView textView4 = (TextView) findViewById(R$id.tv_modify_id);
                UserInfo userInfo6 = this.f24582x;
                textView4.setText(userInfo6 == null ? null : userInfo6.getUserId());
                TextView textView5 = (TextView) findViewById(R$id.tv_modify_name);
                UserInfo userInfo7 = this.f24582x;
                if (userInfo7 != null) {
                    str = userInfo7.getAccount();
                }
                textView5.setText(str);
                return;
            }
            int i3 = R$id.tv_modify_sex;
            TextView textView6 = (TextView) findViewById(i3);
            if (textView6 != null) {
                textView6.setText(getString(R.string.sex_male));
            }
            drawable = getDrawable(R.drawable.icon_sex_male);
            textView = (TextView) findViewById(i3);
        }
    }

    /* renamed from: Y0 */
    private final void m6219Y0() {
        DialogC3392b dialogC3392b = this.f24583y;
        if (dialogC3392b != null) {
            dialogC3392b.m15521d(new DialogC3392b.AbstractC3393a() { // from class: com.limit.cache.ui.page.main.r1
                @Override // com.basics.frame.dialog.DialogC3392b.AbstractC3393a
                /* renamed from: a */
                public final void mo5573a(String str) {
                    UserMangerActivity.m6218Z0(UserMangerActivity.this, str);
                }
            });
        }
        DialogC3392b dialogC3392b2 = this.f24584z;
        if (dialogC3392b2 == null) {
            return;
        }
        dialogC3392b2.m15521d(new DialogC3392b.AbstractC3393a() { // from class: com.limit.cache.ui.page.main.z1
            @Override // com.basics.frame.dialog.DialogC3392b.AbstractC3393a
            /* renamed from: a */
            public final void mo5573a(String str) {
                UserMangerActivity.m6217a1(UserMangerActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z0 */
    public static final void m6218Z0(UserMangerActivity userMangerActivity, String str) {
        C7603l.m1980e(userMangerActivity, "this$0");
        C7603l.m1980e(str, "item");
        userMangerActivity.m6229N1(C7603l.m1984a(str, userMangerActivity.getString(R.string.sex_male)) ? SdkVersion.MINI_VERSION : "2");
        DialogC3392b dialogC3392b = userMangerActivity.f24583y;
        if (dialogC3392b == null) {
            return;
        }
        dialogC3392b.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m6217a1(UserMangerActivity userMangerActivity, String str) {
        C7603l.m1980e(userMangerActivity, "this$0");
        C7603l.m1980e(str, "item");
        userMangerActivity.m6199s1(C7603l.m1984a(str, userMangerActivity.getString(R.string.select_album)) ? 0 : 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* renamed from: b1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6216b1() {
        int i;
        UserInfo userInfo;
        ImageView imageView = (ImageView) findViewById(R$id.ivNameArrow);
        UserInfo userInfo2 = this.f24582x;
        int i2 = 0;
        if (!(userInfo2 != null && userInfo2.getIs_vip() == 1)) {
            UserInfo userInfo3 = this.f24582x;
            if (!(userInfo3 != null && userInfo3.getIs_super_vip() == 1)) {
                i = 4;
                imageView.setVisibility(i);
                ImageView imageView2 = (ImageView) findViewById(R$id.ivHeadArrow);
                userInfo = this.f24582x;
                if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
                    UserInfo userInfo4 = this.f24582x;
                    if (!(userInfo4 != null && userInfo4.getIs_super_vip() == 1)) {
                        i2 = 4;
                    }
                }
                imageView2.setVisibility(i2);
                m6242A1();
                this.f24583y = new DialogC3392b(this, 1);
                this.f24584z = new DialogC3392b(this, 2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        ImageView imageView22 = (ImageView) findViewById(R$id.ivHeadArrow);
        userInfo = this.f24582x;
        if (userInfo != null) {
            if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            }
            imageView22.setVisibility(i2);
            m6242A1();
            this.f24583y = new DialogC3392b(this, 1);
            this.f24584z = new DialogC3392b(this, 2);
        }
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
        }
        imageView22.setVisibility(i2);
        m6242A1();
        this.f24583y = new DialogC3392b(this, 1);
        this.f24584z = new DialogC3392b(this, 2);
    }

    /* renamed from: q1 */
    private final void m6201q1() {
        if (ApplicationC5437b.f23061h.m15534l()) {
            m6192z1();
        } else if (TextUtils.isEmpty(ApplicationC5437b.f23061h.m15538h().getMobile())) {
            C5484n.m8224k(this);
        } else {
            C5594i.m7839b().m7943P0().m2583k(C1493w.m21634f(this)).mo2505d(new C6116b());
        }
    }

    /* renamed from: r1 */
    private final void m6200r1() {
        int i = this.f24581A + 1;
        this.f24581A = i;
        if (i >= 20) {
            if (ApplicationC5437b.f23061h.m15534l()) {
                m6192z1();
            } else {
                C5594i.m7839b().m7943P0().m2583k(C1493w.m21634f(this)).mo2505d(new C6117c());
            }
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: s1 */
    private final void m6199s1(int i) {
        C3476p.m15173x("STORAGE", "CAMERA").m15183n(new C6118d(i, this)).m15171z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0062, code lost:
        if (r5 == null) goto L3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, java.lang.String] */
    /* renamed from: t1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m6198t1() {
        T t;
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_dialog_modify_nickname, (ViewGroup) null, false);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_modify_nick_name);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_del);
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(getString(R.string.modify_nickname)).setPositiveButton(getString(R.string.commit), (DialogInterface.OnClickListener) null).setNegativeButton(getString(R.string.cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.limit.cache.ui.page.main.v1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UserMangerActivity.m6197u1(create, editText, this, dialogInterface);
            }
        });
        C7610r c7610r = new C7610r();
        UserInfo userInfo = this.f24582x;
        if (userInfo != null) {
            String nick_name = userInfo.getNick_name();
            t = nick_name;
        }
        t = "";
        c7610r.f29961a = t;
        ?? m2318b = new C7451f("\\d+").m2318b((CharSequence) t, "");
        c7610r.f29961a = m2318b;
        C1474g.f6864a.m21703b("strTemp", (String) m2318b);
        editText.addTextChangedListener(new C6121e(c7610r, editText, imageView));
        C1478j.m21679o((String) c7610r.f29961a, editText);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6195w1(editText, view);
            }
        });
        create.setView(inflate);
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u1 */
    public static final void m6197u1(final AlertDialog alertDialog, final EditText editText, final UserMangerActivity userMangerActivity, DialogInterface dialogInterface) {
        C7603l.m1980e(userMangerActivity, "this$0");
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.y1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m6196v1(editText, userMangerActivity, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v1 */
    public static final void m6196v1(EditText editText, UserMangerActivity userMangerActivity, AlertDialog alertDialog, View view) {
        C7603l.m1980e(userMangerActivity, "this$0");
        String obj = editText.getText().toString();
        boolean z = true;
        int length = obj.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean z3 = C7603l.m1978g(obj.charAt(!z2 ? i : length), 32) <= 0;
            if (!z2) {
                if (!z3) {
                    z2 = true;
                } else {
                    i++;
                }
            } else if (!z3) {
                break;
            } else {
                length--;
            }
        }
        String obj2 = obj.subSequence(i, length + 1).toString();
        if (TextUtils.isEmpty(obj2)) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, userMangerActivity.getString(R.string.tip_nickname_empty));
            return;
        }
        if (obj2.length() != 0) {
            z = false;
        }
        if (z || obj2.length() > 10) {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "请输入1-10字符");
            return;
        }
        userMangerActivity.m6230M1(obj2);
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w1 */
    public static final void m6195w1(EditText editText, View view) {
        editText.setText("");
    }

    /* renamed from: x1 */
    private final void m6194x1() {
        if (this.f24582x != null) {
            C5477j.m8322U(this, ApplicationC5437b.f23061h.m15538h().getBind_ob() == 1 ? SetAccountPwdActivity.class : LoginObActivity.class);
        }
    }

    /* renamed from: y1 */
    private final void m6193y1() {
        UserInfo userInfo = this.f24582x;
        if (userInfo != null) {
            boolean z = false;
            if (userInfo != null && userInfo.getSex() == 0) {
                z = true;
            }
            if (z) {
                DialogC3392b dialogC3392b = this.f24583y;
                if (dialogC3392b == null) {
                    return;
                }
                dialogC3392b.show();
                return;
            }
        }
        C1467b0.m21713e(this, "性别只能修改一次");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z1 */
    public final void m6192z1() {
        this.f24582x = new UserInfo();
        ApplicationC5437b.f23061h.m15545a();
        Aria.download(this).stopAllTask();
        C8162c.m177c().m168l(new UpdateUserClearInfoEvent());
        C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
        C5477j.m8306g(this);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 69) {
            C7603l.m1982c(intent);
            Uri m2849b = C7186i.m2849b(intent);
            m6228O1(new File(m2849b == null ? null : m2849b.getPath()));
        } else if (i2 != 96) {
        } else {
            C1467b0.m21713e(ApplicationC5437b.f23061h, "请重新选择图片上传");
        }
    }

    @AbstractC8178m(threadMode = ThreadMode.MAIN)
    public final void onBindPhone(BindPhoneEvent bindPhoneEvent) {
        this.f24582x = ApplicationC5437b.f23061h.m15538h();
        TextView textView = (TextView) findViewById(R$id.tv_modify_phone);
        if (textView == null) {
            return;
        }
        UserInfo userInfo = this.f24582x;
        textView.setText(C1465a0.m21718m(userInfo == null ? null : userInfo.getMobile()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_manager);
        m15548P0(getString(R.string.account_setting));
        C8162c.m177c().m164p(this);
        m15552L0(findViewById(R.id.toolbar));
        m6220X0();
        m6216b1();
        m6219Y0();
        C1498z.f6887a.m21614g("personal_information");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8162c.m177c().m162r(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m6220X0();
        m6232K1();
    }
}
