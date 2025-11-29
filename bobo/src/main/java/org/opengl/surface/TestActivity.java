package org.opengl.surface;

import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.LinearLayout;

public class TestActivity extends AppCompatActivity {
    GLSurface glSurface;

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.SupportActivity, android.support.v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_glsurface_test);
        this.glSurface = new GLSurface(this);
        ((LinearLayout) findViewById(R.id.root)).addView(this.glSurface);
        this.glSurface.setOnClickListener(new View.OnClickListener() {
            /* class org.opengl.surface.TestActivity.AnonymousClass1 */

            public void onClick(View view) {
            }
        });
    }

    /* access modifiers changed from: protected */
    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity
    public void onDestroy() {
        super.onDestroy();
        this.glSurface.onPause();
        this.glSurface.onStop();
    }
}
