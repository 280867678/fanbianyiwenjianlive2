package com.limit.cache.p343ui.page.main;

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
import com.basics.frame.dialog.DialogC3311b;
import com.blankj.utilcode.util.C3385p;
import com.bumptech.glide.ComponentCallbacks2C3418c;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.UpdateAvatarResult;
import com.limit.cache.p337d.C5352i;
import com.limit.cache.p337d.C5358m;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p343ui.page.mine.pwd.SetAccountPwdActivity;
import com.limit.cache.p343ui.page.mine.user.UpdateAccountActivity;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.analytics.pro.C6448am;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yalantis.ucrop.C6817i;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7775m;
import org.greenrobot.eventbus.C7759c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1427c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1444i;
import p063c.p089d.p090a.p093l.C1450n;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1463x;
import p063c.p089d.p090a.p093l.C1464y;
import p063c.p089d.p090a.p093l.C1465z;
import p063c.p219j.p220a.C3086b;
import p063c.p219j.p220a.p221a.C3083a;
import p063c.p219j.p220a.p222l.AbstractC3097b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3106c;
import p417de.hdodenhof.circleimageview.CircleImageView;
import p423f.p426c0.C7082f;
import p423f.p437x.p439c.C7229g;
import p423f.p437x.p439c.C7234l;
import p423f.p437x.p439c.C7240q;
import p448h.AbstractC7286d0;
import p448h.C7533y;
import p448h.C7535z;

@Route(path = "/app/UserMangerActivity")
/* renamed from: com.limit.cache.ui.page.main.UserMangerActivity */
/* loaded from: classes.dex */
public final class UserMangerActivity extends PlayerBaseActivity {

    /* renamed from: u */
    public static final C5809a f21798u = new C5809a(null);

    /* renamed from: v */
    private static final String f21799v;

    /* renamed from: w */
    private static final String f21800w;

    /* renamed from: A */
    private int f21801A;

    /* renamed from: x */
    private UserInfo f21802x;

    /* renamed from: y */
    private DialogC3311b f21803y;

    /* renamed from: z */
    private DialogC3311b f21804z;

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$a */
    /* loaded from: classes.dex */
    public static final class C5809a {
        private C5809a() {
        }

        public /* synthetic */ C5809a(C7229g c7229g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$b */
    /* loaded from: classes.dex */
    public static final class C5810b extends AbstractC5445c<Auth> {
        C5810b() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n("");
            ApplicationC5319b.f20658h.mo12210m("");
            ApplicationC5319b.f20658h.mo12212o(auth);
            UserMangerActivity.this.m25829p1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$c */
    /* loaded from: classes.dex */
    public static final class C5811c extends AbstractC5445c<Auth> {
        C5811c() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(Auth auth) {
            ApplicationC5319b.f20658h.mo12211n("");
            ApplicationC5319b.f20658h.mo12210m("");
            ApplicationC5319b.f20658h.mo12212o(auth);
            UserMangerActivity.this.m25829p1();
            UserMangerActivity.this.f21801A = 0;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d */
    /* loaded from: classes.dex */
    public static final class C5812d implements C3385p.AbstractC3387b {

        /* renamed from: a */
        final /* synthetic */ int f21807a;

        /* renamed from: b */
        final /* synthetic */ UserMangerActivity f21808b;

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5813a extends AbstractC3097b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f21809a;

            C5813a(UserMangerActivity userMangerActivity) {
                this.f21809a = userMangerActivity;
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3097b
            /* renamed from: a */
            public void mo10517a(ArrayList<C3106c> arrayList, boolean z) {
                C7234l.m30617e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f21809a;
                String str = arrayList.get(0).f13089c;
                C7234l.m30616d(str, "photos[0].path");
                userMangerActivity.m25790B1(str);
                DialogC3311b dialogC3311b = this.f21809a.f21804z;
                if (dialogC3311b == null) {
                    return;
                }
                dialogC3311b.dismiss();
            }
        }

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$b */
        /* loaded from: classes.dex */
        public static final class C5814b extends AbstractC3097b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f21810a;

            C5814b(UserMangerActivity userMangerActivity) {
                this.f21810a = userMangerActivity;
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3097b
            /* renamed from: a */
            public void mo10517a(ArrayList<C3106c> arrayList, boolean z) {
                C7234l.m30617e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f21810a;
                String str = arrayList.get(0).f13089c;
                C7234l.m30616d(str, "photos[0].path");
                userMangerActivity.m25790B1(str);
                DialogC3311b dialogC3311b = this.f21810a.f21804z;
                if (dialogC3311b == null) {
                    return;
                }
                dialogC3311b.dismiss();
            }
        }

        C5812d(int i, UserMangerActivity userMangerActivity) {
            this.f21807a = i;
            this.f21808b = userMangerActivity;
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: a */
        public void mo12682a(List<String> list) {
            C3083a mo10510f;
            AbstractC3097b c5814b;
            C7234l.m30617e(list, "permissionsGranted");
            if (this.f21807a == 0) {
                mo10510f = C3086b.m14708a(this.f21808b, true, C1450n.m7392e()).mo10511g(1).mo10513i(false).mo10512h(C7234l.m30623k(this.f21808b.getPackageName(), ".fileProvider")).mo10514j(false).mo10510f(false);
                c5814b = new C5813a(this.f21808b);
            } else {
                mo10510f = C3086b.m14710c(this.f21808b).mo10511g(1).mo10513i(false).mo10512h(C7234l.m30623k(this.f21808b.getPackageName(), ".fileProvider")).mo10514j(false).mo10510f(false);
                c5814b = new C5814b(this.f21808b);
            }
            mo10510f.mo10516m(c5814b);
        }

        @Override // com.blankj.utilcode.util.C3385p.AbstractC3387b
        /* renamed from: b */
        public void mo12683b(List<String> list, List<String> list2) {
            C7234l.m30617e(list, "permissionsDeniedForever");
            C7234l.m30617e(list2, "permissionsDenied");
            C1465z.m7463e(this.f21808b, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$e */
    /* loaded from: classes.dex */
    public static final class C5815e implements TextWatcher {

        /* renamed from: a */
        final /* synthetic */ C7240q<String> f21811a;

        /* renamed from: b */
        final /* synthetic */ EditText f21812b;

        /* renamed from: c */
        final /* synthetic */ ImageView f21813c;

        C5815e(C7240q<String> c7240q, EditText editText, ImageView imageView) {
            this.f21811a = c7240q;
            this.f21812b = editText;
            this.f21813c = imageView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7234l.m30617e(editable, C6448am.f23973aB);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7234l.m30617e(charSequence, C6448am.f23973aB);
            this.f21811a.f26353a = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7234l.m30617e(charSequence, C6448am.f23973aB);
            boolean z = true;
            try {
                if (C1464y.m7454g(charSequence.toString())) {
                    this.f21812b.setText(this.f21811a.f26353a);
                    this.f21812b.setSelection(this.f21811a.f26353a.length() - 1);
                }
            } catch (Exception e) {
                C1441g.f6854a.mo6765a(e.toString());
            }
            ImageView imageView = this.f21813c;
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
    public static final class C5816f extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f21815e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5816f(String str) {
            super(UserMangerActivity.this, true);
            this.f21815e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C5352i.m23824b("提示", str);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            TextView textView = (TextView) UserMangerActivity.this.findViewById(R$id.tv_modify_nick_name);
            if (textView != null) {
                textView.setText(this.f21815e);
            }
            View findViewById = UserMangerActivity.this.findViewById(R$id.view_nickname);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            UserInfo userInfo = UserMangerActivity.this.f21802x;
            if (userInfo != null) {
                userInfo.setNick_name(this.f21815e);
            }
            ApplicationC5319b.f20658h.mo12217s(UserMangerActivity.this.f21802x);
            C7759c.m32683c().mo26425l(new UpdateMineUiEvent());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$g */
    /* loaded from: classes.dex */
    public static final class C5817g extends AbstractC5445c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f21817e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5817g(String str) {
            super(UserMangerActivity.this, true);
            this.f21817e = str;
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            Drawable drawable;
            TextView textView;
            UserMangerActivity userMangerActivity;
            int i;
            UserMangerActivity userMangerActivity2 = UserMangerActivity.this;
            int i2 = R$id.tv_modify_sex;
            TextView textView2 = (TextView) userMangerActivity2.findViewById(i2);
            if (textView2 != null) {
                if (C7234l.m30613a(this.f21817e, SdkVersion.MINI_VERSION)) {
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
            UserInfo userInfo = UserMangerActivity.this.f21802x;
            if (userInfo != null) {
                userInfo.setSex(Integer.parseInt(this.f21817e));
            }
            UserInfo userInfo2 = UserMangerActivity.this.f21802x;
            if (userInfo2 != null) {
                userInfo2.setIs_sex(1);
            }
            ApplicationC5319b.f20658h.mo12217s(UserMangerActivity.this.f21802x);
            C7759c.m32683c().mo26425l(new UpdateMineUiEvent());
            if (C7234l.m30613a(this.f21817e, SdkVersion.MINI_VERSION)) {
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
    public static final class C5818h extends AbstractC5445c<UpdateAvatarResult> {

        /* renamed from: e */
        final /* synthetic */ File f21819e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5818h(File file) {
            super(UserMangerActivity.this, true);
            this.f21819e = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UpdateAvatarResult updateAvatarResult) {
            C7234l.m30617e(updateAvatarResult, "updateAvatarResult");
            UserMangerActivity userMangerActivity = UserMangerActivity.this;
            C1465z.m7463e(userMangerActivity, userMangerActivity.getString(R.string.upload_avatar_success));
            CircleImageView circleImageView = (CircleImageView) UserMangerActivity.this.findViewById(R$id.civ_head);
            C7234l.m30615c(circleImageView);
            ComponentCallbacks2C3418c.m15647u(ApplicationC5319b.f20658h).mo12930u(this.f21819e).mo13626g().mo12907z0(circleImageView);
            if (UserMangerActivity.this.f21802x != null) {
                UserInfo userInfo = UserMangerActivity.this.f21802x;
                if (userInfo != null) {
                    userInfo.setAvatar(updateAvatarResult.getAvatar());
                }
                View findViewById = UserMangerActivity.this.findViewById(R$id.view_head);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
            }
            ApplicationC5319b.f20658h.mo12217s(UserMangerActivity.this.f21802x);
            C7759c.m32683c().mo26425l(new UpdateMineUiEvent());
        }
    }

    static {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        f21799v = absolutePath;
        f21800w = C7234l.m30623k(absolutePath, "/KuMi/camera/");
    }

    /* renamed from: A1 */
    private final void m25789A1() {
        TextView textView;
        String str;
        if (ApplicationC5319b.f20658h.mo12205h().getBind_ob() == 1) {
            textView = (TextView) findViewById(R$id.tv_modify_pwd);
            str = "修改密码";
        } else {
            textView = (TextView) findViewById(R$id.tv_modify_pwd);
            str = "账密设置";
        }
        textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: B1 */
    public final void m25790B1(String str) {
        C6817i.m29619c(Uri.fromFile(new File(str)), Uri.fromFile(m25800M0())).mo24349f(1.0f, 1.0f).mo24350g(400, 400).mo24347d(this);
    }

    /* renamed from: C1 */
    private final void m25791C1(String str) {
        C5456i.m24297b().mo21012R(str).mo24599k(C1459v.m7424f(this)).mo24598d(new C5816f(str));
    }

    /* renamed from: D1 */
    private final void m25792D1(String str) {
        C5456i.m24297b().mo21034f(str).mo24599k(C1459v.m7424f(this)).mo24598d(new C5817g(str));
    }

    /* renamed from: E1 */
    private final void m25793E1(File file) {
        if (file == null || !file.exists()) {
            C1465z.m7463e(this, "文件不存在");
            return;
        }
        C5456i.m24297b().mo21054p(C7535z.C7538c.f27375a.mo25949b("avatar", file.getName(), AbstractC7286d0.f26522a.mo25225a(file, C7533y.f27353c.mo25939b("multipart/form-data")))).mo24599k(C1459v.m7424f(this)).mo24598d(new C5818h(file));
    }

    /* renamed from: L0 */
    private final void m25799L0() {
        UserInfo userInfo = this.f21802x;
        if (TextUtils.isEmpty(userInfo == null ? null : userInfo.getMobile())) {
            C5352i.m23835m(this, 0);
        }
    }

    /* renamed from: M0 */
    private final File m25800M0() {
        File file = new File(f21800w);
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
    /* renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m25801N0() {
        Drawable drawable;
        TextView textView;
        UserInfo mo12205h = ApplicationC5319b.f20658h.mo12205h();
        this.f21802x = mo12205h;
        if (mo12205h != null) {
            View findViewById = findViewById(R$id.view_sex);
            if (findViewById != null) {
                UserInfo userInfo = this.f21802x;
                int i = 0;
                if (!(userInfo != null && userInfo.getIs_sex() == 2)) {
                    i = 8;
                }
                findViewById.setVisibility(i);
            }
            C1427c.C1428a c1428a = C1427c.f6839a;
            UserInfo userInfo2 = this.f21802x;
            String str = null;
            String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
            CircleImageView circleImageView = (CircleImageView) findViewById(R$id.civ_head);
            C7234l.m30616d(circleImageView, "civ_head");
            c1428a.mo6738b(avatar, circleImageView, R.drawable.ic_head_l);
            UserInfo userInfo3 = this.f21802x;
            String nick_name = userInfo3 == null ? null : userInfo3.getNick_name();
            UserInfo userInfo4 = this.f21802x;
            String mobile = userInfo4 == null ? null : userInfo4.getMobile();
            UserInfo userInfo5 = this.f21802x;
            Integer valueOf = userInfo5 == null ? null : Integer.valueOf(userInfo5.getSex());
            C1444i.m7378k(nick_name, (TextView) findViewById(R$id.tv_modify_nick_name));
            TextView textView2 = (TextView) findViewById(R$id.tv_modify_phone);
            if (textView2 != null) {
                textView2.setText(C1464y.m7459l(mobile));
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
                UserInfo userInfo6 = this.f21802x;
                textView4.setText(userInfo6 == null ? null : userInfo6.getUserId());
                TextView textView5 = (TextView) findViewById(R$id.tv_modify_name);
                UserInfo userInfo7 = this.f21802x;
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

    /* renamed from: O0 */
    private final void m25802O0() {
        DialogC3311b dialogC3311b = this.f21803y;
        if (dialogC3311b != null) {
            dialogC3311b.mo12501d(new DialogC3311b.AbstractC3312a() { // from class: com.limit.cache.ui.page.main.g1
                @Override // com.basics.frame.dialog.DialogC3311b.AbstractC3312a
                /* renamed from: a */
                public final void mo12504a(String str) {
                    UserMangerActivity.m25803P0(UserMangerActivity.this, str);
                }
            });
        }
        DialogC3311b dialogC3311b2 = this.f21804z;
        if (dialogC3311b2 == null) {
            return;
        }
        dialogC3311b2.mo12501d(new DialogC3311b.AbstractC3312a() { // from class: com.limit.cache.ui.page.main.o1
            @Override // com.basics.frame.dialog.DialogC3311b.AbstractC3312a
            /* renamed from: a */
            public final void mo12504a(String str) {
                UserMangerActivity.m25804Q0(UserMangerActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m25803P0(UserMangerActivity userMangerActivity, String str) {
        C7234l.m30617e(userMangerActivity, "this$0");
        C7234l.m30617e(str, "item");
        userMangerActivity.m25792D1(C7234l.m30613a(str, userMangerActivity.getString(R.string.sex_male)) ? SdkVersion.MINI_VERSION : "2");
        DialogC3311b dialogC3311b = userMangerActivity.f21803y;
        if (dialogC3311b == null) {
            return;
        }
        dialogC3311b.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m25804Q0(UserMangerActivity userMangerActivity, String str) {
        C7234l.m30617e(userMangerActivity, "this$0");
        C7234l.m30617e(str, "item");
        userMangerActivity.m25822i1(C7234l.m30613a(str, userMangerActivity.getString(R.string.select_album)) ? 0 : 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* renamed from: R0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m25805R0() {
        int i;
        UserInfo userInfo;
        ImageView imageView = (ImageView) findViewById(R$id.ivNameArrow);
        UserInfo userInfo2 = this.f21802x;
        int i2 = 0;
        if (!(userInfo2 != null && userInfo2.getIs_vip() == 1)) {
            UserInfo userInfo3 = this.f21802x;
            if (!(userInfo3 != null && userInfo3.getIs_super_vip() == 1)) {
                i = 4;
                imageView.setVisibility(i);
                ImageView imageView2 = (ImageView) findViewById(R$id.ivHeadArrow);
                userInfo = this.f21802x;
                if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
                    UserInfo userInfo4 = this.f21802x;
                    if (!(userInfo4 != null && userInfo4.getIs_super_vip() == 1)) {
                        i2 = 4;
                    }
                }
                imageView2.setVisibility(i2);
                m25830q1();
                this.f21803y = new DialogC3311b(this, 1);
                this.f21804z = new DialogC3311b(this, 2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        ImageView imageView22 = (ImageView) findViewById(R$id.ivHeadArrow);
        userInfo = this.f21802x;
        if (userInfo != null) {
            if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            }
            imageView22.setVisibility(i2);
            m25830q1();
            this.f21803y = new DialogC3311b(this, 1);
            this.f21804z = new DialogC3311b(this, 2);
        }
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
        }
        imageView22.setVisibility(i2);
        m25830q1();
        this.f21803y = new DialogC3311b(this, 1);
        this.f21804z = new DialogC3311b(this, 2);
    }

    /* renamed from: g1 */
    private final void m25820g1() {
        if (ApplicationC5319b.f20658h.mo12209l()) {
            m25829p1();
        } else if (TextUtils.isEmpty(ApplicationC5319b.f20658h.mo12205h().getMobile())) {
            C5358m.m23903k(this);
        } else {
            C5456i.m24297b().mo21067v0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5810b());
        }
    }

    /* renamed from: h1 */
    private final void m25821h1() {
        int i = this.f21801A + 1;
        this.f21801A = i;
        if (i >= 20) {
            if (ApplicationC5319b.f20658h.mo12209l()) {
                m25829p1();
            } else {
                C5456i.m24297b().mo21067v0().mo24599k(C1459v.m7424f(this)).mo24598d(new C5811c());
            }
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: i1 */
    private final void m25822i1(int i) {
        C3385p.m15561x("STORAGE", "CAMERA").mo12680n(new C5812d(i, this)).mo12681z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0062, code lost:
        if (r5 == null) goto L3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [T, java.lang.String] */
    /* renamed from: j1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m25823j1() {
        T t;
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_dialog_modify_nickname, (ViewGroup) null, false);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_modify_nick_name);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_del);
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(getString(R.string.modify_nickname)).setPositiveButton(getString(R.string.commit), (DialogInterface.OnClickListener) null).setNegativeButton(getString(R.string.cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.limit.cache.ui.page.main.k1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UserMangerActivity.m25824k1(create, editText, this, dialogInterface);
            }
        });
        C7240q c7240q = new C7240q();
        UserInfo userInfo = this.f21802x;
        if (userInfo != null) {
            String nick_name = userInfo.getNick_name();
            t = nick_name;
        }
        t = "";
        c7240q.f26353a = t;
        ?? mo24812b = new C7082f("\\d+").mo24812b((CharSequence) t, "");
        c7240q.f26353a = mo24812b;
        C1441g.f6854a.mo6766b("strTemp", (String) mo24812b);
        editText.addTextChangedListener(new C5815e(c7240q, editText, imageView));
        C1444i.m7378k((String) c7240q.f26353a, editText);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25826m1(editText, view);
            }
        });
        create.setView(inflate);
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m25824k1(final AlertDialog alertDialog, final EditText editText, final UserMangerActivity userMangerActivity, DialogInterface dialogInterface) {
        C7234l.m30617e(userMangerActivity, "this$0");
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25825l1(editText, userMangerActivity, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public static final void m25825l1(EditText editText, UserMangerActivity userMangerActivity, AlertDialog alertDialog, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        String obj = editText.getText().toString();
        boolean z = true;
        int length = obj.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean z3 = C7234l.m30619g(obj.charAt(!z2 ? i : length), 32) <= 0;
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
            C1465z.m7463e(ApplicationC5319b.f20658h, userMangerActivity.getString(R.string.tip_nickname_empty));
            return;
        }
        if (obj2.length() != 0) {
            z = false;
        }
        if (z || obj2.length() > 10) {
            C1465z.m7463e(ApplicationC5319b.f20658h, "请输入1-10字符");
            return;
        }
        userMangerActivity.m25791C1(obj2);
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public static final void m25826m1(EditText editText, View view) {
        editText.setText("");
    }

    /* renamed from: n1 */
    private final void m25827n1() {
        C5352i.m23812N(this, SetAccountPwdActivity.class);
    }

    /* renamed from: o1 */
    private final void m25828o1() {
        UserInfo userInfo = this.f21802x;
        if (userInfo != null) {
            boolean z = false;
            if (userInfo != null && userInfo.getSex() == 0) {
                z = true;
            }
            if (z) {
                DialogC3311b dialogC3311b = this.f21803y;
                if (dialogC3311b == null) {
                    return;
                }
                dialogC3311b.show();
                return;
            }
        }
        C1465z.m7463e(this, "性别只能修改一次");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public final void m25829p1() {
        this.f21802x = new UserInfo();
        ApplicationC5319b.f20658h.mo12198a();
        Aria.download(this).stopAllTask();
        C7759c.m32683c().mo26425l(new UpdateUserClearInfoEvent());
        C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
        C5352i.m23825c(this);
        finish();
    }

    /* renamed from: q1 */
    private final void m25830q1() {
        String nick_name;
        ((LinearLayout) findViewById(R$id.ll_modify_head)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25832s1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_phone)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25833t1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_nickname)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25834u1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25835v1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_sex)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25836w1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25837x1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout_debug)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25838y1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_id)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25839z1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_name)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m25831r1(UserMangerActivity.this, view);
            }
        });
        UserInfo userInfo = this.f21802x;
        if (userInfo == null || (nick_name = userInfo.getNick_name()) == null) {
            nick_name = "";
        }
        C1441g.f6854a.mo6766b("strTemp", new C7082f("\\d+").mo24812b(nick_name, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public static final void m25831r1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        C5352i.m23812N(userMangerActivity, UpdateAccountActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s1 */
    public static final void m25832s1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f21802x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f21802x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        DialogC3311b dialogC3311b = userMangerActivity.f21804z;
        if (dialogC3311b == null) {
            return;
        }
        dialogC3311b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t1 */
    public static final void m25833t1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        userMangerActivity.m25799L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u1 */
    public static final void m25834u1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f21802x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f21802x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        userMangerActivity.m25823j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v1 */
    public static final void m25835v1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        userMangerActivity.m25827n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w1 */
    public static final void m25836w1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        userMangerActivity.m25828o1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x1 */
    public static final void m25837x1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        userMangerActivity.m25820g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y1 */
    public static final void m25838y1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        userMangerActivity.m25821h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z1 */
    public static final void m25839z1(UserMangerActivity userMangerActivity, View view) {
        C7234l.m30617e(userMangerActivity, "this$0");
        C1464y.m7449b(((TextView) userMangerActivity.findViewById(R$id.tv_modify_id)).getText().toString(), userMangerActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 69) {
            C7234l.m30615c(intent);
            Uri m29618b = C6817i.m29618b(intent);
            m25793E1(new File(m29618b == null ? null : m29618b.getPath()));
        } else if (i2 != 96) {
        } else {
            C1465z.m7463e(ApplicationC5319b.f20658h, "请重新选择图片上传");
        }
    }

    @AbstractC7775m(threadMode = ThreadMode.MAIN)
    public final void onBindPhone(BindPhoneEvent bindPhoneEvent) {
        this.f21802x = ApplicationC5319b.f20658h.mo12205h();
        TextView textView = (TextView) findViewById(R$id.tv_modify_phone);
        if (textView == null) {
            return;
        }
        UserInfo userInfo = this.f21802x;
        textView.setText(C1464y.m7459l(userInfo == null ? null : userInfo.getMobile()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_manager);
        mo12190F0(getString(R.string.account_setting));
        C7759c.m32683c().mo26426p(this);
        mo12187B0(findViewById(R.id.toolbar));
        m25801N0();
        m25805R0();
        m25802O0();
        C1463x.f6874a.mo6790g("personal_information");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7759c.m32683c().mo26427r(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m25801N0();
        m25789A1();
    }
}
