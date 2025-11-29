package com.basics.frame.base;

import android.view.View;
import android.widget.TextView;
import com.blankj.utilcode.util.C3390n;
import com.gyf.immersionbar.C5087h;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.C1436c;
import p063c.p089d.p090a.C1438e;
import p063c.p089d.p090a.p093l.C1481x;

/* loaded from: classes.dex */
public class BaseActivity extends RxAppCompatActivity {
    /* renamed from: D0 */
    public /* synthetic */ void m14613E0(View view) {
        finish();
    }

    /* renamed from: A0 */
    public TextView m14617A0() {
        return (TextView) findViewById(C1438e.f6639l);
    }

    /* renamed from: B0 */
    public void m14616B0(View view) {
        try {
            C5087h.m8391q0(this).m8405j0(true).m8401l0(view).m8435O(C1436c.f6625b).m8433Q(true).m8445E();
        } catch (Exception e) {
            C3390n.m14346i(e.toString());
        }
    }

    /* renamed from: C0 */
    public void m14615C0() {
        m14616B0(findViewById(C1438e.f6635h));
    }

    /* renamed from: F0 */
    public void m14612F0(String str) {
        TextView textView = (TextView) findViewById(C1438e.f6639l);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C1481x.f6880a.m20605d(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C1481x.f6880a.m20604e(this);
    }

    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        View findViewById = findViewById(C1438e.f6628a);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.basics.frame.base.a
                {
                    BaseActivity.this = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseActivity.this.m14613E0(view);
                }
            });
        }
    }

    /* renamed from: z0 */
    public TextView m14611z0() {
        return (TextView) findViewById(C1438e.f6638k);
    }
}
