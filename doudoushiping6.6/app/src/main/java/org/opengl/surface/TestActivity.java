package org.opengl.surface;

import android.os.Bundle;
import android.support.p022v7.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes.dex */
public class TestActivity extends AppCompatActivity {

    /* renamed from: a */
    GLSurface f66258a;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C21437R.C21441layout.activity_glsurface_test);
        this.f66258a = new GLSurface(this);
        ((LinearLayout) findViewById(C21437R.C21440id.root)).addView(this.f66258a);
        this.f66258a.setOnClickListener(new View.OnClickListener() { // from class: org.opengl.surface.TestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f66258a.m1517b();
        this.f66258a.m1514c();
    }
}
