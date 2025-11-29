package com.blmvl.blvl.activity;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.util.AntiCollisionHashMap;
import com.blmvl.blvl.activity.MyQRCodeActivity;
import com.blmvl.blvl.bean.AppUser;
import me.pzyhe.gdlrup.R;
import p062d.p063a.p064a.p065a.BGAQRCodeUtil;
import p062d.p063a.p064a.p066b.QRCodeEncoder;
import p067e.p103c.p104a.p113k.BitmapUtils;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.IntentUtil;
import p067e.p130f.p131a.p135d.ScreenUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class MyQRCodeActivity extends AbsActivity implements View.OnClickListener {

    /* renamed from: b */
    public TextView f623b;

    /* renamed from: c */
    public TextView f624c;

    /* renamed from: d */
    public ImageView f625d;

    /* renamed from: e */
    public TextView f626e;

    /* renamed from: f */
    public TextView f627f;

    /* renamed from: g */
    public TextView f628g;

    /* renamed from: h */
    public int f629h = 0;

    /* renamed from: i */
    public int f630i = 0;

    /* renamed from: j */
    public View f631j;

    /* renamed from: a */
    public static void m21004a(Context context) {
        IntentUtil.m9081a(context, MyQRCodeActivity.class);
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        super.mo20620B();
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5070c(false);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m21008G() {
        this.f623b = (TextView) findViewById(R.id.tv_sub_title);
        this.f624c = (TextView) findViewById(R.id.tv_aff_code);
        this.f625d = (ImageView) findViewById(R.id.img_aff_code);
        this.f626e = (TextView) findViewById(R.id.btn_save_img);
        this.f627f = (TextView) findViewById(R.id.btn_copy_link);
        this.f628g = (TextView) findViewById(R.id.btn_get_promote_method);
    }

    /* renamed from: N */
    public /* synthetic */ void m21007N() {
        m21001b(this.f631j);
    }

    /* renamed from: Q */
    public final void m21006Q() {
        try {
            String share_url = AppUser.getInstance().getUser().getShare_url();
            m21002a(this.f631j, this.f629h, this.f630i);
            ((ImageView) this.f631j.findViewById(R.id.img_qr_code)).setImageBitmap(QRCodeEncoder.m11023a(share_url, BGAQRCodeUtil.m11049a(this, 80.0f), -16777216, BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            new Handler().post(new Runnable() { // from class: e.c.a.c.l0
                @Override // java.lang.Runnable
                public final void run() {
                    MyQRCodeActivity.this.m21007N();
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: R */
    public final void m21005R() {
        try {
            if (this.f629h == 0) {
                this.f629h = ScreenUtil.m9202b(this);
                this.f630i = ScreenUtil.m9203a(this);
            }
            if (this.f631j == null) {
                this.f631j = LayoutInflater.from(this).inflate(R.layout.view_save_share_img, (ViewGroup) null, false);
            }
            if (!(AppUser.getInstance() == null || AppUser.getInstance().getUser() == null)) {
                ((TextView) this.f631j.findViewById(R.id.tv_invite_code)).setText(String.format("%s：%s", getString(R.string.str_my_promote_code), AppUser.getInstance().getUser().getAff_code()));
                ((TextView) this.f631j.findViewById(R.id.tv_hint)).setText(String.format("%s%s", getString(R.string.str_invite_hint), AppUser.getInstance().getUser().getShare_url()));
            }
            m21006Q();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m21001b(View view) {
        try {
            Bitmap a = m21003a(view);
            if (BitmapUtils.m9499a(a, "boluo_" + System.currentTimeMillis() + ".png", this)) {
                ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.save_success));
            }
            view.destroyDrawingCache();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_sub_title) {
            InviteRecordActivity.m21067a(this);
        } else if (view.getId() == R.id.btn_get_promote_method) {
            PromoteMethodActivity.m20962a(this);
        } else if (view.getId() == R.id.btn_copy_link) {
            try {
                ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("boluo_share", AppUser.getInstance().getUser().getShare_text()));
                ToastUtil.m9102c(this, CustomWordUtil.m9463a((int) R.string.copy_success));
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else if (view.getId() == R.id.btn_save_img) {
            m21005R();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_my_qrcode;
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        try {
            m21008G();
            m21290i(R.mipmap.ic_back_white);
            m21293a(R.color.color_4e3a48, true, false);
            m21288k(R.color.white);
            m21289j(R.color.white);
            m21291d(getString(R.string.str_my_qrcode));
            m21292c(getString(R.string.str_invite_record));
            this.f624c.setText(String.format("%s：%s", getString(R.string.str_my_promote_code), AppUser.getInstance().getUser().getAff_code()));
            this.f623b.setOnClickListener(this);
            this.f627f.setOnClickListener(this);
            this.f626e.setOnClickListener(this);
            this.f628g.setOnClickListener(this);
            this.f625d.setImageBitmap(QRCodeEncoder.m11023a(AppUser.getInstance().getUser().getShare_url(), BGAQRCodeUtil.m11049a(this, 100.0f), -16777216, BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            LogUtil.m9410a("BL_MY_QRCODE_PAGE");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m21002a(View view, int i, int i2) {
        try {
            view.layout(0, 0, i, i2);
            view.measure(View.MeasureSpec.makeMeasureSpec(i, AntiCollisionHashMap.MAXIMUM_CAPACITY), View.MeasureSpec.makeMeasureSpec(10000, Integer.MIN_VALUE));
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: a */
    public final Bitmap m21003a(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return createBitmap;
    }
}
