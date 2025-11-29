package org.opengl.surface;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;

/* loaded from: classes4.dex */
public class TestActivity extends AppCompatActivity {
    GLSurface glSurface;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_glsurface_test);
        this.glSurface = new GLSurface(this);
        ((LinearLayout) findViewById(R.id.root)).addView(this.glSurface);
        this.glSurface.setOnClickListener(new View.OnClickListener() { // from class: org.opengl.surface.TestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.glSurface.onPause();
        this.glSurface.onStop();
    }
}
