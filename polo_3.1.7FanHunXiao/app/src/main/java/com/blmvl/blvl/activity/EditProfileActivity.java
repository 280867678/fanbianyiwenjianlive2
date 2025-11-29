package com.blmvl.blvl.activity;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.p001v4.app.NotificationCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.blmvl.blvl.activity.EditProfileActivity;
import com.blmvl.blvl.bean.AppUser;
import com.blmvl.blvl.bean.UserBean;
import com.blmvl.blvl.event.UserInfoChangeEvent;
import com.luck.picture.lib.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.makeramen.roundedimageview.RoundedImageView;
import java.io.File;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p110h.CommonCallback;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.DialogUtil;
import p067e.p103c.p104a.p113k.ImgLoader;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p103c.p104a.p113k.UploadImgUtil;
import p067e.p130f.p131a.p135d.ProcessResultUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p522h.p523a.p524a.EventBus;

/* loaded from: classes.dex */
public class EditProfileActivity extends AbsActivity {

    /* renamed from: b */
    public ImageView f464b;

    /* renamed from: c */
    public TextView f465c;

    /* renamed from: d */
    public RoundedImageView f466d;

    /* renamed from: e */
    public RelativeLayout f467e;

    /* renamed from: f */
    public EditText f468f;

    /* renamed from: g */
    public EditText f469g;

    /* renamed from: h */
    public UserBean f470h;

    /* renamed from: i */
    public Dialog f471i;

    /* renamed from: j */
    public ProcessResultUtil f472j;

    /* renamed from: k */
    public Runnable f473k = new Runnable() { // from class: e.c.a.c.s2
        @Override // java.lang.Runnable
        public final void run() {
            EditProfileActivity.this.m21163V();
        }
    };

    /* renamed from: com.blmvl.blvl.activity.EditProfileActivity$a */
    /* loaded from: classes.dex */
    public class C0612a implements DialogUtil.AbstractC4242b {
        public C0612a() {
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4244d
        /* renamed from: a */
        public void mo9437a(Dialog dialog, String str) {
            EditProfileActivity.this.m21164U();
        }

        @Override // p067e.p103c.p104a.p113k.DialogUtil.AbstractC4242b
        /* renamed from: b */
        public void mo9439b() {
            EditProfileActivity.this.finish();
        }
    }

    /* renamed from: com.blmvl.blvl.activity.EditProfileActivity$b */
    /* loaded from: classes.dex */
    public class C0613b extends CommonCallback<UserBean> {
        public C0613b() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9799a(UserBean userBean) {
            EditProfileActivity.this.f470h = userBean;
            EditProfileActivity.this.m21157a(userBean);
        }
    }

    /* renamed from: com.blmvl.blvl.activity.EditProfileActivity$c */
    /* loaded from: classes.dex */
    public class C0614c extends StringCallback {
        public C0614c() {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            EditProfileActivity.this.m21155a0();
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JSONObject parseObject = JSON.parseObject(response.body());
                if (parseObject == null || !parseObject.containsKey("code") || parseObject.getInteger("code").intValue() != 1) {
                    EditProfileActivity.this.m21155a0();
                } else {
                    String string = parseObject.getString(NotificationCompat.CATEGORY_MESSAGE);
                    if (!TextUtils.isEmpty(string)) {
                        EditProfileActivity.this.m21149h(string);
                    } else {
                        EditProfileActivity.this.m21155a0();
                    }
                }
            } catch (Exception unused) {
                EditProfileActivity.this.m21155a0();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.EditProfileActivity$d */
    /* loaded from: classes.dex */
    public class C0615d extends HttpCallback {
        public C0615d() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            EditProfileActivity.this.m21155a0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            if (!TextUtils.isEmpty(str)) {
                ToastUtil.m9102c(EditProfileActivity.this, str);
            }
            EditProfileActivity.this.m21155a0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            EditProfileActivity.this.m21155a0();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(EditProfileActivity.this.f471i);
                ToastUtil.m9102c(EditProfileActivity.this, EditProfileActivity.this.getString(R.string.edit_profile_avatar_success));
                UserBean user = AppUser.getInstance().getUser();
                if (user != null) {
                    user.setAvatar_url(JSON.parseObject(str).getString(NotificationCompat.CATEGORY_MESSAGE));
                }
                AppUser.getInstance().setUser(user);
                EventBus.m309d().m320a(new UserInfoChangeEvent());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: com.blmvl.blvl.activity.EditProfileActivity$e */
    /* loaded from: classes.dex */
    public class C0616e extends HttpCallback {

        /* renamed from: a */
        public final /* synthetic */ String f478a;

        /* renamed from: b */
        public final /* synthetic */ String f479b;

        public C0616e(String str, String str2) {
            this.f478a = str;
            this.f479b = str2;
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            DialogUtil.m9459a(EditProfileActivity.this.f471i);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                DialogUtil.m9459a(EditProfileActivity.this.f471i);
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(EditProfileActivity.this, str);
                } else {
                    ToastUtil.m9102c(EditProfileActivity.this, CustomWordUtil.m9463a((int) R.string.mod_fail));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            DialogUtil.m9459a(EditProfileActivity.this.f471i);
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            try {
                DialogUtil.m9459a(EditProfileActivity.this.f471i);
                UserBean user = AppUser.getInstance().getUser();
                user.setNickname(this.f478a);
                user.setPerson_signnatrue(this.f479b);
                AppUser.getInstance().setUser(user);
                ToastUtil.m9102c(EditProfileActivity.this, EditProfileActivity.this.getString(R.string.mod_success));
                EventBus.m309d().m320a(new UserInfoChangeEvent());
                EditProfileActivity.this.finish();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: G */
    public final void m21168G() {
        if (m21165R()) {
            DialogUtil.m9452a(this, getString(R.string.str_personal_info_update_hint), CustomWordUtil.m9463a((int) R.string.str_no_save), CustomWordUtil.m9463a((int) R.string.str_save), true, false, new C0612a());
        } else {
            finish();
        }
    }

    /* renamed from: N */
    public final void m21167N() {
        HttpUtil.m9737b(new C0613b());
    }

    /* renamed from: Q */
    public final void m21166Q() {
        this.f464b = (ImageView) findViewById(R.id.img_back);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        this.f465c = (TextView) findViewById(R.id.tv_sub_title);
        this.f466d = (RoundedImageView) findViewById(R.id.img_avatar);
        this.f467e = (RelativeLayout) findViewById(R.id.layout_avatar);
        this.f468f = (EditText) findViewById(R.id.et_name);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.layout_name);
        this.f469g = (EditText) findViewById(R.id.et_sign);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.layout_sign);
    }

    /* renamed from: R */
    public final boolean m21165R() {
        try {
            String trim = this.f468f.getText().toString().trim();
            String trim2 = this.f469g.getText().toString().trim();
            if (trim.equals(this.f470h.getNickname())) {
                if (trim2.equals(this.f470h.getPerson_signnatrue())) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    /* renamed from: U */
    public final void m21164U() {
        String trim = this.f468f.getText().toString().trim();
        if (TextUtils.isEmpty(trim)) {
            ToastUtil.m9102c(this, getString(R.string.str_name_empty_hint));
            return;
        }
        String trim2 = this.f469g.getText().toString().trim();
        this.f471i = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.str_modifying));
        DialogUtil.m9457a(this, this.f471i);
        HttpUtil.m9680g(trim, trim2, new C0616e(trim, trim2));
    }

    /* renamed from: V */
    public final void m21163V() {
        PictureSelector.create(this).openGallery(PictureMimeType.ofImage()).maxSelectNum(1).minSelectNum(1).imageSpanCount(4).selectionMode(1).previewImage(true).isCamera(true).isZoomAnim(true).enableCrop(true).compress(true).synOrAsy(true).isGif(false).freeStyleCropEnabled(true).circleDimmedLayer(true).showCropFrame(false).showCropGrid(false).minimumCompressSize(100).forResult(188);
    }

    /* renamed from: a0 */
    public final void m21155a0() {
        DialogUtil.m9459a(this.f471i);
        ToastUtil.m9102c(this, getString(R.string.edit_profile_avatar_fail));
    }

    /* renamed from: h */
    public final void m21149h(String str) {
        HttpUtil.m9732b(str, new C0615d());
    }

    @Override // android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 188) {
            try {
                String cutPath = PictureSelector.obtainMultipleResult(intent).get(0).getCutPath();
                ImgLoader.m9423c(this, cutPath, this.f466d);
                m21156a(new File(cutPath));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity, android.support.p004v7.app.AppCompatActivity, android.support.p001v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        HttpUtil.m9735b("updateAvatar");
        HttpUtil.m9735b("updateUserInfo");
        super.onDestroy();
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_edit_profile;
    }

    /* renamed from: c */
    public /* synthetic */ void m21151c(View view) {
        this.f472j.m9218a(new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA", "android.permission.READ_PHONE_STATE"}, this.f473k);
    }

    /* renamed from: b */
    public /* synthetic */ void m21154b(View view) {
        m21168G();
    }

    /* renamed from: a */
    public static void m21162a(Context context) {
        context.startActivity(new Intent(context, EditProfileActivity.class));
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            m21291d(CustomWordUtil.m9463a((int) R.string.edit_profile));
            m21292c(CustomWordUtil.m9463a((int) R.string.str_save));
            m21166Q();
            this.f472j = new ProcessResultUtil(this);
            this.f465c = (TextView) findViewById(R.id.tv_sub_title);
            this.f465c.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.m21161a(view);
                }
            });
            this.f464b = (ImageView) findViewById(R.id.img_back);
            this.f464b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.m21154b(view);
                }
            });
            this.f467e.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EditProfileActivity.this.m21151c(view);
                }
            });
            m21167N();
            LogUtil.m9410a("BL_EDIT_PROFILE_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m21161a(View view) {
        m21164U();
    }

    /* renamed from: a */
    public final void m21157a(UserBean userBean) {
        if (userBean != null) {
            try {
                ImgLoader.m9426b(this, userBean.getAvatar_url(), this.f466d);
                this.f468f.setText(userBean.getNickname());
                this.f469g.setText(userBean.getPerson_signnatrue());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m21156a(File file) {
        String b = UploadImgUtil.m9505b();
        if (!TextUtils.isEmpty(b)) {
            this.f471i = DialogUtil.m9456a(this, CustomWordUtil.m9463a((int) R.string.str_setting_ing));
            DialogUtil.m9457a(this, this.f471i);
            ((PostRequest) OkGo.post(b).params(UploadImgUtil.m9507a(file))).execute(new C0614c());
        }
    }
}
