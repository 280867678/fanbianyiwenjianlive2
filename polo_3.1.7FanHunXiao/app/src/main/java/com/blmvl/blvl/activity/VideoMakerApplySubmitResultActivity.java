package com.blmvl.blvl.activity;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.activity.VideoMakerApplySubmitResultActivity;
import com.blmvl.blvl.bean.AppUser;
import me.pzyhe.gdlrup.R;
import p067e.p248k.p249a.ImmersionBar;

/* loaded from: classes.dex */
public class VideoMakerApplySubmitResultActivity extends AbsActivity {

    /* renamed from: b */
    public TextView f942b;

    /* renamed from: c */
    public TextView f943c;

    /* renamed from: d */
    public TextView f944d;

    /* renamed from: e */
    public TextView f945e;

    /* renamed from: f */
    public TextView f946f;

    /* renamed from: g */
    public TextView f947g;

    /* renamed from: h */
    public TextView f948h;

    /* renamed from: i */
    public TextView f949i;

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: B */
    public void mo20620B() {
        ImmersionBar b = ImmersionBar.m5078b(this);
        b.m5105D();
        b.m5075b(true, 0.2f);
        b.m5072c(R.color.white);
        b.m5045w();
    }

    /* renamed from: G */
    public final void m20660G() {
        this.f942b = (TextView) findViewById(R.id.btn_finish);
        this.f943c = (TextView) findViewById(R.id.tv_title);
        this.f944d = (TextView) findViewById(R.id.tv_sub_title);
        this.f945e = (TextView) findViewById(R.id.tv_privilege_1);
        this.f946f = (TextView) findViewById(R.id.tv_privilege_2);
        this.f947g = (TextView) findViewById(R.id.tv_privilege_3);
        TextView textView = (TextView) findViewById(R.id.tv_privilege_4);
        this.f942b.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.c.j2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoMakerApplySubmitResultActivity.this.m20659a(view);
            }
        });
        this.f948h = (TextView) findViewById(R.id.tv_what_video_maker);
        this.f949i = (TextView) findViewById(R.id.tv_video_maker_privilege_hint);
        this.f948h.setText("什麼是菠蘿UP主？");
        this.f949i.setText("菠蘿UP主是官方認證的優質視頻發布者，UP主享有特權：");
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: a */
    public void mo20592a(Bundle bundle) {
        m20660G();
        try {
            String string = getString(R.string.str_privilege_1_hint);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) string);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-3041452), 16, string.length(), 33);
            this.f945e.setText(spannableStringBuilder);
            String string2 = getString(R.string.str_privilege_2_hint);
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            spannableStringBuilder2.append((CharSequence) string2);
            spannableStringBuilder2.setSpan(new ForegroundColorSpan(-3041452), 4, 7, 33);
            this.f946f.setText(spannableStringBuilder2);
            String string3 = getString(R.string.str_privilege_3_hint);
            SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
            spannableStringBuilder3.append((CharSequence) string3);
            spannableStringBuilder3.setSpan(new ForegroundColorSpan(-3041452), 2, string3.length(), 33);
            this.f947g.setText(spannableStringBuilder3);
            int auth_status = AppUser.getInstance().getUser().getAuth_status();
            if (auth_status == 1) {
                this.f943c.setText("申請已提交，正在審核中");
                this.f944d.setText("請耐心等待官方審核消息或可直接聯繫官方客服");
            } else if (auth_status == 3) {
                this.f943c.setText("賬號已被禁用");
                this.f944d.setText("有疑問可聯繫官方客服");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.blmvl.blvl.activity.AbsActivity
    /* renamed from: z */
    public int mo20588z() {
        return R.layout.activity_video_maker_home_apply_submit_result;
    }

    /* renamed from: a */
    public /* synthetic */ void m20659a(View view) {
        finish();
    }
}
