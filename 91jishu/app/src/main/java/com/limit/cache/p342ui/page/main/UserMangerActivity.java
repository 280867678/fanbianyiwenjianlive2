package com.limit.cache.p342ui.page.main;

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
import com.basics.frame.dialog.DialogC3329b;
import com.blankj.utilcode.util.C3403p;
import com.bumptech.glide.ComponentCallbacks2C3436c;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.base.PlayerBaseActivity;
import com.limit.cache.bean.BindPhoneEvent;
import com.limit.cache.bean.UpdateAvatarResult;
import com.limit.cache.p336d.C5377i;
import com.limit.cache.p336d.C5383m;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p342ui.page.mine.pwd.SetAccountPwdActivity;
import com.limit.cache.p342ui.page.mine.user.UpdateAccountActivity;
import com.p481cw.p482x173d658.R;
import com.umeng.analytics.pro.C6475am;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.yalantis.ucrop.C6844i;
import de.hdodenhof.circleimageview.CircleImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.AbstractC7802m;
import org.greenrobot.eventbus.C7786c;
import org.greenrobot.eventbus.ThreadMode;
import p063c.p089d.p090a.p091j.C1445c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1462i;
import p063c.p089d.p090a.p093l.C1468n;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1481x;
import p063c.p089d.p090a.p093l.C1482y;
import p063c.p089d.p090a.p093l.C1483z;
import p063c.p219j.p220a.C3104b;
import p063c.p219j.p220a.p221a.C3101a;
import p063c.p219j.p220a.p222l.AbstractC3115b;
import p063c.p219j.p220a.p224n.p226b.p227b.C3124c;
import p421f.p424c0.C7109f;
import p421f.p435x.p437c.C7256g;
import p421f.p435x.p437c.C7261l;
import p421f.p435x.p437c.C7267q;
import p446h.AbstractC7313d0;
import p446h.C7560y;
import p446h.C7562z;

@Route(path = "/app/UserMangerActivity")
/* renamed from: com.limit.cache.ui.page.main.UserMangerActivity */
/* loaded from: classes.dex */
public final class UserMangerActivity extends PlayerBaseActivity {

    /* renamed from: u */
    public static final C5835a f23950u = new C5835a(null);

    /* renamed from: v */
    private static final String f23951v;

    /* renamed from: w */
    private static final String f23952w;

    /* renamed from: A */
    private int f23953A;

    /* renamed from: x */
    private UserInfo f23954x;

    /* renamed from: y */
    private DialogC3329b f23955y;

    /* renamed from: z */
    private DialogC3329b f23956z;

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$a */
    /* loaded from: classes.dex */
    public static final class C5835a {
        private C5835a() {
        }

        public /* synthetic */ C5835a(C7256g c7256g) {
            this();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$b */
    /* loaded from: classes.dex */
    public static final class C5836b extends AbstractC5471c<Auth> {
        C5836b() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n("");
            ApplicationC5344b.f22811h.m14596m("");
            ApplicationC5344b.f22811h.m14594o(auth);
            UserMangerActivity.this.m5928p1();
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$c */
    /* loaded from: classes.dex */
    public static final class C5837c extends AbstractC5471c<Auth> {
        C5837c() {
            super(UserMangerActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(Auth auth) {
            ApplicationC5344b.f22811h.m14595n("");
            ApplicationC5344b.f22811h.m14596m("");
            ApplicationC5344b.f22811h.m14594o(auth);
            UserMangerActivity.this.m5928p1();
            UserMangerActivity.this.f23953A = 0;
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d */
    /* loaded from: classes.dex */
    public static final class C5838d implements C3403p.AbstractC3405b {

        /* renamed from: a */
        final /* synthetic */ int f23959a;

        /* renamed from: b */
        final /* synthetic */ UserMangerActivity f23960b;

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$a */
        /* loaded from: classes.dex */
        public static final class C5839a extends AbstractC3115b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f23961a;

            C5839a(UserMangerActivity userMangerActivity) {
                this.f23961a = userMangerActivity;
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3115b
            /* renamed from: a */
            public void mo5915a(ArrayList<C3124c> arrayList, boolean z) {
                C7261l.m1863e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f23961a;
                String str = arrayList.get(0).f13095c;
                C7261l.m1864d(str, "photos[0].path");
                userMangerActivity.m5967B1(str);
                DialogC3329b dialogC3329b = this.f23961a.f23956z;
                if (dialogC3329b == null) {
                    return;
                }
                dialogC3329b.dismiss();
            }
        }

        /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$d$b */
        /* loaded from: classes.dex */
        public static final class C5840b extends AbstractC3115b {

            /* renamed from: a */
            final /* synthetic */ UserMangerActivity f23962a;

            C5840b(UserMangerActivity userMangerActivity) {
                this.f23962a = userMangerActivity;
            }

            @Override // p063c.p219j.p220a.p222l.AbstractC3115b
            /* renamed from: a */
            public void mo5915a(ArrayList<C3124c> arrayList, boolean z) {
                C7261l.m1863e(arrayList, "photos");
                UserMangerActivity userMangerActivity = this.f23962a;
                String str = arrayList.get(0).f13095c;
                C7261l.m1864d(str, "photos[0].path");
                userMangerActivity.m5967B1(str);
                DialogC3329b dialogC3329b = this.f23962a.f23956z;
                if (dialogC3329b == null) {
                    return;
                }
                dialogC3329b.dismiss();
            }
        }

        C5838d(int i, UserMangerActivity userMangerActivity) {
            this.f23959a = i;
            this.f23960b = userMangerActivity;
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: a */
        public void mo5806a(List<String> list) {
            C3101a m15060f;
            AbstractC3115b c5840b;
            C7261l.m1863e(list, "permissionsGranted");
            if (this.f23959a == 0) {
                m15060f = C3104b.m15051a(this.f23960b, true, C1468n.m20648e()).m15059g(1).m15057i(false).m15058h(C7261l.m1857k(this.f23960b.getPackageName(), ".fileProvider")).m15056j(false).m15060f(false);
                c5840b = new C5839a(this.f23960b);
            } else {
                m15060f = C3104b.m15049c(this.f23960b).m15059g(1).m15057i(false).m15058h(C7261l.m1857k(this.f23960b.getPackageName(), ".fileProvider")).m15056j(false).m15060f(false);
                c5840b = new C5840b(this.f23960b);
            }
            m15060f.m15053m(c5840b);
        }

        @Override // com.blankj.utilcode.util.C3403p.AbstractC3405b
        /* renamed from: b */
        public void mo5805b(List<String> list, List<String> list2) {
            C7261l.m1863e(list, "permissionsDeniedForever");
            C7261l.m1863e(list2, "permissionsDenied");
            C1483z.m20581e(this.f23960b, "请打开相机和存储权限");
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$e */
    /* loaded from: classes.dex */
    public static final class C5841e implements TextWatcher {

        /* renamed from: a */
        final /* synthetic */ C7267q<String> f23963a;

        /* renamed from: b */
        final /* synthetic */ EditText f23964b;

        /* renamed from: c */
        final /* synthetic */ ImageView f23965c;

        C5841e(C7267q<String> c7267q, EditText editText, ImageView imageView) {
            this.f23963a = c7267q;
            this.f23964b = editText;
            this.f23965c = imageView;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            C7261l.m1863e(editable, C6475am.f26134aB);
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
            this.f23963a.f29202a = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            C7261l.m1863e(charSequence, C6475am.f26134aB);
            boolean z = true;
            try {
                if (C1482y.m20591g(charSequence.toString())) {
                    this.f23964b.setText(this.f23963a.f29202a);
                    this.f23964b.setSelection(this.f23963a.f29202a.length() - 1);
                }
            } catch (Exception e) {
                C1459g.f6860a.m20683a(e.toString());
            }
            ImageView imageView = this.f23965c;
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
    public static final class C5842f extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f23967e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5842f(String str) {
            super(UserMangerActivity.this, true);
            this.f23967e = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C5377i.m7512b("提示", str);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            TextView textView = (TextView) UserMangerActivity.this.findViewById(R$id.tv_modify_nick_name);
            if (textView != null) {
                textView.setText(this.f23967e);
            }
            View findViewById = UserMangerActivity.this.findViewById(R$id.view_nickname);
            if (findViewById != null) {
                findViewById.setVisibility(8);
            }
            UserInfo userInfo = UserMangerActivity.this.f23954x;
            if (userInfo != null) {
                userInfo.setNick_name(this.f23967e);
            }
            ApplicationC5344b.f22811h.m14590s(UserMangerActivity.this.f23954x);
            C7786c.m177c().m168l(new UpdateMineUiEvent());
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.UserMangerActivity$g */
    /* loaded from: classes.dex */
    public static final class C5843g extends AbstractC5471c<Object> {

        /* renamed from: e */
        final /* synthetic */ String f23969e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5843g(String str) {
            super(UserMangerActivity.this, true);
            this.f23969e = str;
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            Drawable drawable;
            TextView textView;
            UserMangerActivity userMangerActivity;
            int i;
            UserMangerActivity userMangerActivity2 = UserMangerActivity.this;
            int i2 = R$id.tv_modify_sex;
            TextView textView2 = (TextView) userMangerActivity2.findViewById(i2);
            if (textView2 != null) {
                if (C7261l.m1867a(this.f23969e, SdkVersion.MINI_VERSION)) {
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
            UserInfo userInfo = UserMangerActivity.this.f23954x;
            if (userInfo != null) {
                userInfo.setSex(Integer.parseInt(this.f23969e));
            }
            UserInfo userInfo2 = UserMangerActivity.this.f23954x;
            if (userInfo2 != null) {
                userInfo2.setIs_sex(1);
            }
            ApplicationC5344b.f22811h.m14590s(UserMangerActivity.this.f23954x);
            C7786c.m177c().m168l(new UpdateMineUiEvent());
            if (C7261l.m1867a(this.f23969e, SdkVersion.MINI_VERSION)) {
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
    public static final class C5844h extends AbstractC5471c<UpdateAvatarResult> {

        /* renamed from: e */
        final /* synthetic */ File f23971e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5844h(File file) {
            super(UserMangerActivity.this, true);
            this.f23971e = file;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UpdateAvatarResult updateAvatarResult) {
            C7261l.m1863e(updateAvatarResult, "updateAvatarResult");
            UserMangerActivity userMangerActivity = UserMangerActivity.this;
            C1483z.m20581e(userMangerActivity, userMangerActivity.getString(R.string.upload_avatar_success));
            CircleImageView circleImageView = (CircleImageView) UserMangerActivity.this.findViewById(R$id.civ_head);
            C7261l.m1865c(circleImageView);
            ComponentCallbacks2C3436c.m14172u(ApplicationC5344b.f22811h).mo7551u(this.f23971e).mo7583g().m14006z0(circleImageView);
            if (UserMangerActivity.this.f23954x != null) {
                UserInfo userInfo = UserMangerActivity.this.f23954x;
                if (userInfo != null) {
                    userInfo.setAvatar(updateAvatarResult.getAvatar());
                }
                View findViewById = UserMangerActivity.this.findViewById(R$id.view_head);
                if (findViewById != null) {
                    findViewById.setVisibility(8);
                }
            }
            ApplicationC5344b.f22811h.m14590s(UserMangerActivity.this.f23954x);
            C7786c.m177c().m168l(new UpdateMineUiEvent());
        }
    }

    static {
        String absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM).getAbsolutePath();
        f23951v = absolutePath;
        f23952w = C7261l.m1857k(absolutePath, "/KuMi/camera/");
    }

    /* renamed from: A1 */
    private final void m5968A1() {
        TextView textView;
        String str;
        if (ApplicationC5344b.f22811h.m14601h().getBind_ob() == 1) {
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
    public final void m5967B1(String str) {
        C6844i.m2719c(Uri.fromFile(new File(str)), Uri.fromFile(m5957M0())).m2716f(1.0f, 1.0f).m2715g(400, 400).m2718d(this);
    }

    /* renamed from: C1 */
    private final void m5966C1(String str) {
        C5482i.m7101b().m7179R(str).m2454k(C1477v.m20621f(this)).mo2376d(new C5842f(str));
    }

    /* renamed from: D1 */
    private final void m5965D1(String str) {
        C5482i.m7101b().m7157f(str).m2454k(C1477v.m20621f(this)).mo2376d(new C5843g(str));
    }

    /* renamed from: E1 */
    private final void m5964E1(File file) {
        if (file == null || !file.exists()) {
            C1483z.m20581e(this, "文件不存在");
            return;
        }
        C5482i.m7101b().m7137p(C7562z.C7565c.f30224a.m691b("avatar", file.getName(), AbstractC7313d0.f29371a.m1631a(file, C7560y.f30202c.m702b("multipart/form-data")))).m2454k(C1477v.m20621f(this)).mo2376d(new C5844h(file));
    }

    /* renamed from: L0 */
    private final void m5958L0() {
        UserInfo userInfo = this.f23954x;
        if (TextUtils.isEmpty(userInfo == null ? null : userInfo.getMobile())) {
            C5377i.m7501m(this, 0);
        }
    }

    /* renamed from: M0 */
    private final File m5957M0() {
        File file = new File(f23952w);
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
    private final void m5956N0() {
        Drawable drawable;
        TextView textView;
        UserInfo m14601h = ApplicationC5344b.f22811h.m14601h();
        this.f23954x = m14601h;
        if (m14601h != null) {
            View findViewById = findViewById(R$id.view_sex);
            if (findViewById != null) {
                UserInfo userInfo = this.f23954x;
                int i = 0;
                if (!(userInfo != null && userInfo.getIs_sex() == 2)) {
                    i = 8;
                }
                findViewById.setVisibility(i);
            }
            C1445c.C1446a c1446a = C1445c.f6845a;
            UserInfo userInfo2 = this.f23954x;
            String str = null;
            String avatar = userInfo2 == null ? null : userInfo2.getAvatar();
            CircleImageView circleImageView = (CircleImageView) findViewById(R$id.civ_head);
            C7261l.m1864d(circleImageView, "civ_head");
            c1446a.m20706b(avatar, circleImageView, R.drawable.ic_head_l);
            UserInfo userInfo3 = this.f23954x;
            String nick_name = userInfo3 == null ? null : userInfo3.getNick_name();
            UserInfo userInfo4 = this.f23954x;
            String mobile = userInfo4 == null ? null : userInfo4.getMobile();
            UserInfo userInfo5 = this.f23954x;
            Integer valueOf = userInfo5 == null ? null : Integer.valueOf(userInfo5.getSex());
            C1462i.m20662k(nick_name, (TextView) findViewById(R$id.tv_modify_nick_name));
            TextView textView2 = (TextView) findViewById(R$id.tv_modify_phone);
            if (textView2 != null) {
                textView2.setText(C1482y.m20586l(mobile));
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
                UserInfo userInfo6 = this.f23954x;
                textView4.setText(userInfo6 == null ? null : userInfo6.getUserId());
                TextView textView5 = (TextView) findViewById(R$id.tv_modify_name);
                UserInfo userInfo7 = this.f23954x;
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
    private final void m5955O0() {
        DialogC3329b dialogC3329b = this.f23955y;
        if (dialogC3329b != null) {
            dialogC3329b.m14586d(new DialogC3329b.AbstractC3330a() { // from class: com.limit.cache.ui.page.main.g1
                @Override // com.basics.frame.dialog.DialogC3329b.AbstractC3330a
                /* renamed from: a */
                public final void mo5891a(String str) {
                    UserMangerActivity.m5954P0(UserMangerActivity.this, str);
                }
            });
        }
        DialogC3329b dialogC3329b2 = this.f23956z;
        if (dialogC3329b2 == null) {
            return;
        }
        dialogC3329b2.m14586d(new DialogC3329b.AbstractC3330a() { // from class: com.limit.cache.ui.page.main.o1
            @Override // com.basics.frame.dialog.DialogC3329b.AbstractC3330a
            /* renamed from: a */
            public final void mo5891a(String str) {
                UserMangerActivity.m5953Q0(UserMangerActivity.this, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m5954P0(UserMangerActivity userMangerActivity, String str) {
        C7261l.m1863e(userMangerActivity, "this$0");
        C7261l.m1863e(str, "item");
        userMangerActivity.m5965D1(C7261l.m1867a(str, userMangerActivity.getString(R.string.sex_male)) ? SdkVersion.MINI_VERSION : "2");
        DialogC3329b dialogC3329b = userMangerActivity.f23955y;
        if (dialogC3329b == null) {
            return;
        }
        dialogC3329b.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m5953Q0(UserMangerActivity userMangerActivity, String str) {
        C7261l.m1863e(userMangerActivity, "this$0");
        C7261l.m1863e(str, "item");
        userMangerActivity.m5935i1(C7261l.m1867a(str, userMangerActivity.getString(R.string.select_album)) ? 0 : 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* renamed from: R0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m5952R0() {
        int i;
        UserInfo userInfo;
        ImageView imageView = (ImageView) findViewById(R$id.ivNameArrow);
        UserInfo userInfo2 = this.f23954x;
        int i2 = 0;
        if (!(userInfo2 != null && userInfo2.getIs_vip() == 1)) {
            UserInfo userInfo3 = this.f23954x;
            if (!(userInfo3 != null && userInfo3.getIs_super_vip() == 1)) {
                i = 4;
                imageView.setVisibility(i);
                ImageView imageView2 = (ImageView) findViewById(R$id.ivHeadArrow);
                userInfo = this.f23954x;
                if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
                    UserInfo userInfo4 = this.f23954x;
                    if (!(userInfo4 != null && userInfo4.getIs_super_vip() == 1)) {
                        i2 = 4;
                    }
                }
                imageView2.setVisibility(i2);
                m5927q1();
                this.f23955y = new DialogC3329b(this, 1);
                this.f23956z = new DialogC3329b(this, 2);
            }
        }
        i = 0;
        imageView.setVisibility(i);
        ImageView imageView22 = (ImageView) findViewById(R$id.ivHeadArrow);
        userInfo = this.f23954x;
        if (userInfo != null) {
            if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            }
            imageView22.setVisibility(i2);
            m5927q1();
            this.f23955y = new DialogC3329b(this, 1);
            this.f23956z = new DialogC3329b(this, 2);
        }
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
        }
        imageView22.setVisibility(i2);
        m5927q1();
        this.f23955y = new DialogC3329b(this, 1);
        this.f23956z = new DialogC3329b(this, 2);
    }

    /* renamed from: g1 */
    private final void m5937g1() {
        if (ApplicationC5344b.f22811h.m14597l()) {
            m5928p1();
        } else if (TextUtils.isEmpty(ApplicationC5344b.f22811h.m14601h().getMobile())) {
            C5383m.m7432k(this);
        } else {
            C5482i.m7101b().m7124v0().m2454k(C1477v.m20621f(this)).mo2376d(new C5836b());
        }
    }

    /* renamed from: h1 */
    private final void m5936h1() {
        int i = this.f23953A + 1;
        this.f23953A = i;
        if (i >= 20) {
            if (ApplicationC5344b.f22811h.m14597l()) {
                m5928p1();
            } else {
                C5482i.m7101b().m7124v0().m2454k(C1477v.m20621f(this)).mo2376d(new C5837c());
            }
        }
    }

    @SuppressLint({"CheckResult"})
    /* renamed from: i1 */
    private final void m5935i1(int i) {
        C3403p.m14262x("STORAGE", "CAMERA").m14272n(new C5838d(i, this)).m14260z();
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
    private final void m5934j1() {
        T t;
        View inflate = LayoutInflater.from(this).inflate(R.layout.layout_dialog_modify_nickname, (ViewGroup) null, false);
        final EditText editText = (EditText) inflate.findViewById(R.id.et_modify_nick_name);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.iv_del);
        final AlertDialog create = new AlertDialog.Builder(this).setTitle(getString(R.string.modify_nickname)).setPositiveButton(getString(R.string.commit), (DialogInterface.OnClickListener) null).setNegativeButton(getString(R.string.cancel), (DialogInterface.OnClickListener) null).create();
        create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.limit.cache.ui.page.main.k1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                UserMangerActivity.m5933k1(create, editText, this, dialogInterface);
            }
        });
        C7267q c7267q = new C7267q();
        UserInfo userInfo = this.f23954x;
        if (userInfo != null) {
            String nick_name = userInfo.getNick_name();
            t = nick_name;
        }
        t = "";
        c7267q.f29202a = t;
        ?? m2189b = new C7109f("\\d+").m2189b((CharSequence) t, "");
        c7267q.f29202a = m2189b;
        C1459g.f6860a.m20682b("strTemp", (String) m2189b);
        editText.addTextChangedListener(new C5841e(c7267q, editText, imageView));
        C1462i.m20662k((String) c7267q.f29202a, editText);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.j1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5931m1(editText, view);
            }
        });
        create.setView(inflate);
        create.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k1 */
    public static final void m5933k1(final AlertDialog alertDialog, final EditText editText, final UserMangerActivity userMangerActivity, DialogInterface dialogInterface) {
        C7261l.m1863e(userMangerActivity, "this$0");
        alertDialog.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.n1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5932l1(editText, userMangerActivity, alertDialog, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l1 */
    public static final void m5932l1(EditText editText, UserMangerActivity userMangerActivity, AlertDialog alertDialog, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        String obj = editText.getText().toString();
        boolean z = true;
        int length = obj.length() - 1;
        int i = 0;
        boolean z2 = false;
        while (i <= length) {
            boolean z3 = C7261l.m1861g(obj.charAt(!z2 ? i : length), 32) <= 0;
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
            C1483z.m20581e(ApplicationC5344b.f22811h, userMangerActivity.getString(R.string.tip_nickname_empty));
            return;
        }
        if (obj2.length() != 0) {
            z = false;
        }
        if (z || obj2.length() > 10) {
            C1483z.m20581e(ApplicationC5344b.f22811h, "请输入1-10字符");
            return;
        }
        userMangerActivity.m5966C1(obj2);
        alertDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m1 */
    public static final void m5931m1(EditText editText, View view) {
        editText.setText("");
    }

    /* renamed from: n1 */
    private final void m5930n1() {
        C5377i.m7524N(this, SetAccountPwdActivity.class);
    }

    /* renamed from: o1 */
    private final void m5929o1() {
        UserInfo userInfo = this.f23954x;
        if (userInfo != null) {
            boolean z = false;
            if (userInfo != null && userInfo.getSex() == 0) {
                z = true;
            }
            if (z) {
                DialogC3329b dialogC3329b = this.f23955y;
                if (dialogC3329b == null) {
                    return;
                }
                dialogC3329b.show();
                return;
            }
        }
        C1483z.m20581e(this, "性别只能修改一次");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p1 */
    public final void m5928p1() {
        this.f23954x = new UserInfo();
        ApplicationC5344b.f22811h.m14608a();
        Aria.download(this).stopAllTask();
        C7786c.m177c().m168l(new UpdateUserClearInfoEvent());
        C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
        C5377i.m7511c(this);
        finish();
    }

    /* renamed from: q1 */
    private final void m5927q1() {
        String nick_name;
        ((LinearLayout) findViewById(R$id.ll_modify_head)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.e1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5925s1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_phone)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.p1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5924t1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_nickname)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.f1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5923u1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_pwd)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.l1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5922v1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_sex)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.m1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5921w1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.h1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5920x1(UserMangerActivity.this, view);
            }
        });
        ((TextView) findViewById(R$id.bt_logout_debug)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.r1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5919y1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_id)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.i1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5918z1(UserMangerActivity.this, view);
            }
        });
        ((LinearLayout) findViewById(R$id.ll_modify_name)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.q1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserMangerActivity.m5926r1(UserMangerActivity.this, view);
            }
        });
        UserInfo userInfo = this.f23954x;
        if (userInfo == null || (nick_name = userInfo.getNick_name()) == null) {
            nick_name = "";
        }
        C1459g.f6860a.m20682b("strTemp", new C7109f("\\d+").m2189b(nick_name, ""));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r1 */
    public static final void m5926r1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        C5377i.m7524N(userMangerActivity, UpdateAccountActivity.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s1 */
    public static final void m5925s1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f23954x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f23954x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        DialogC3329b dialogC3329b = userMangerActivity.f23956z;
        if (dialogC3329b == null) {
            return;
        }
        dialogC3329b.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t1 */
    public static final void m5924t1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        userMangerActivity.m5958L0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: u1 */
    public static final void m5923u1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        UserInfo userInfo = userMangerActivity.f23954x;
        boolean z = false;
        if (!(userInfo != null && userInfo.getIs_vip() == 1)) {
            UserInfo userInfo2 = userMangerActivity.f23954x;
            if (userInfo2 != null && userInfo2.getIs_super_vip() == 1) {
                z = true;
            }
            if (!z) {
                return;
            }
        }
        userMangerActivity.m5934j1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: v1 */
    public static final void m5922v1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        userMangerActivity.m5930n1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w1 */
    public static final void m5921w1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        userMangerActivity.m5929o1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x1 */
    public static final void m5920x1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        userMangerActivity.m5937g1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y1 */
    public static final void m5919y1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        userMangerActivity.m5936h1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: z1 */
    public static final void m5918z1(UserMangerActivity userMangerActivity, View view) {
        C7261l.m1863e(userMangerActivity, "this$0");
        C1482y.m20596b(((TextView) userMangerActivity.findViewById(R$id.tv_modify_id)).getText().toString(), userMangerActivity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 69) {
            C7261l.m1865c(intent);
            Uri m2720b = C6844i.m2720b(intent);
            m5964E1(new File(m2720b == null ? null : m2720b.getPath()));
        } else if (i2 != 96) {
        } else {
            C1483z.m20581e(ApplicationC5344b.f22811h, "请重新选择图片上传");
        }
    }

    @AbstractC7802m(threadMode = ThreadMode.MAIN)
    public final void onBindPhone(BindPhoneEvent bindPhoneEvent) {
        this.f23954x = ApplicationC5344b.f22811h.m14601h();
        TextView textView = (TextView) findViewById(R$id.tv_modify_phone);
        if (textView == null) {
            return;
        }
        UserInfo userInfo = this.f23954x;
        textView.setText(C1482y.m20586l(userInfo == null ? null : userInfo.getMobile()));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.limit.cache.base.PlayerBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_user_manager);
        m14612F0(getString(R.string.account_setting));
        C7786c.m177c().m164p(this);
        m14616B0(findViewById(R.id.toolbar));
        m5956N0();
        m5952R0();
        m5955O0();
        C1481x.f6880a.m20602g("personal_information");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C7786c.m177c().m162r(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.basics.frame.base.BaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        m5956N0();
        m5968A1();
    }
}
