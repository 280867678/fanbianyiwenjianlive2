package org.opengl.surface;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes14.dex */
public class TestActivity extends AppCompatActivity {
    GLSurface glSurface;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C9991R.C9996layout.activity_glsurface_test);
        this.glSurface = new GLSurface(this);
        ((LinearLayout) findViewById(C9991R.C9995id.root)).addView(this.glSurface);
        this.glSurface.setOnClickListener(new View.OnClickListener() { // from class: org.opengl.surface.TestActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.glSurface.onPause();
        this.glSurface.onStop();
    }
}
