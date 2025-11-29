package com.gen.p172mh.webapp_extensions.activities;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0220ap;
import android.support.p019v4.app.ActivityCompat;
import android.support.p019v4.app.DialogFragment;
import android.support.p019v4.app.FragmentManager;
import android.support.p019v4.content.ContextCompat;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.app.AlertDialog;
import android.support.p022v7.app.AppCompatActivity;
import android.support.p022v7.widget.Toolbar;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AspectRatio;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment;
import com.gen.p172mh.webapp_extensions.views.camera.smartCamera.CameraView;
import com.gen.p172mh.webapps.utils.Logger;
import io.fabric.sdk.android.services.settings.C17720u;

/* renamed from: com.gen.mh.webapp_extensions.activities.TakePhotoActivity */
/* loaded from: classes3.dex */
public class TakePhotoActivity extends AppCompatActivity implements ActivityCompat.OnRequestPermissionsResultCallback, AspectRatioFragment.AbstractC5535b {

    /* renamed from: a */
    private static final int[] f15513a = {3, 0, 1};

    /* renamed from: b */
    private static final int[] f15514b = {C5201R.C5203drawable.ic_drawable_flash_auto, C5201R.C5203drawable.ic_drawable_flash_off, C5201R.C5203drawable.ic_drawable_flash_on};

    /* renamed from: c */
    private static final int[] f15515c = {C5201R.string.flash_auto, C5201R.string.flash_off, C5201R.string.flash_on};

    /* renamed from: d */
    private int f15516d;

    /* renamed from: e */
    private CameraView f15517e;

    /* renamed from: f */
    private Handler f15518f;

    /* renamed from: g */
    private View.OnClickListener f15519g = new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == C5201R.C5204id.take_picture && TakePhotoActivity.this.f15517e != null) {
                TakePhotoActivity.this.f15517e.m51959d();
            }
        }
    };

    /* renamed from: h */
    private CameraView.AbstractC5538a f15520h = new CameraView.AbstractC5538a() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.3
        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.CameraView.AbstractC5538a
        /* renamed from: a */
        public void mo51955a(CameraView cameraView) {
            Log.d("MainActivity", "onCameraOpened");
        }

        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.CameraView.AbstractC5538a
        /* renamed from: b */
        public void mo51953b(CameraView cameraView) {
            Log.d("MainActivity", "onCameraClosed");
        }

        @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.CameraView.AbstractC5538a
        /* renamed from: a */
        public void mo51954a(CameraView cameraView, final byte[] bArr) {
            Log.d("MainActivity", "onPictureTaken " + bArr.length);
            Toast.makeText(cameraView.getContext(), C5201R.string.picture_taken, 0).show();
            TakePhotoActivity.this.m52309a().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.3.1
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
                    if (r2 == null) goto L13;
                 */
                /* JADX WARN: Removed duplicated region for block: B:24:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r7 = this;
                        java.io.File r0 = new java.io.File
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r1 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.C52263.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r1 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.this
                        android.content.Intent r1 = r1.getIntent()
                        java.lang.String r2 = "photo_file_path"
                        java.lang.String r1 = r1.getStringExtra(r2)
                        r0.<init>(r1)
                        r1 = 0
                        java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
                        r2.<init>(r0)     // Catch: java.lang.Throwable -> L27 java.io.IOException -> L2a
                        byte[] r1 = r2     // Catch: java.io.IOException -> L25 java.lang.Throwable -> L5f
                        r2.write(r1)     // Catch: java.io.IOException -> L25 java.lang.Throwable -> L5f
                        r2.close()     // Catch: java.io.IOException -> L25 java.lang.Throwable -> L5f
                    L21:
                        r2.close()     // Catch: java.io.IOException -> L47
                        goto L47
                    L25:
                        r1 = move-exception
                        goto L2e
                    L27:
                        r0 = move-exception
                        r2 = r1
                        goto L60
                    L2a:
                        r2 = move-exception
                        r6 = r2
                        r2 = r1
                        r1 = r6
                    L2e:
                        java.lang.String r3 = "MainActivity"
                        java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
                        r4.<init>()     // Catch: java.lang.Throwable -> L5f
                        java.lang.String r5 = "Cannot write to "
                        r4.append(r5)     // Catch: java.lang.Throwable -> L5f
                        r4.append(r0)     // Catch: java.lang.Throwable -> L5f
                        java.lang.String r0 = r4.toString()     // Catch: java.lang.Throwable -> L5f
                        android.util.Log.w(r3, r0, r1)     // Catch: java.lang.Throwable -> L5f
                        if (r2 == 0) goto L47
                        goto L21
                    L47:
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r0 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.C52263.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r0 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.this
                        r1 = -1
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r2 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.C52263.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r2 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.this
                        android.content.Intent r2 = r2.getIntent()
                        r0.setResult(r1, r2)
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r0 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.C52263.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r0 = com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.this
                        r0.finish()
                        return
                    L5f:
                        r0 = move-exception
                    L60:
                        if (r2 == 0) goto L65
                        r2.close()     // Catch: java.io.IOException -> L65
                    L65:
                        goto L67
                    L66:
                        throw r0
                    L67:
                        goto L66
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.gen.p172mh.webapp_extensions.activities.TakePhotoActivity.C52263.RunnableC52271.run():void");
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.support.p019v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.activity_web_sdk_take_photo);
        this.f15517e = (CameraView) findViewById(C5201R.C5204id.camera);
        CameraView cameraView = this.f15517e;
        if (cameraView != null) {
            cameraView.m51962a(this.f15520h);
        }
        ImageView imageView = (ImageView) findViewById(C5201R.C5204id.take_picture);
        if (imageView != null) {
            imageView.setOnClickListener(this.f15519g);
        }
        Toolbar toolbar = (Toolbar) findViewById(C5201R.C5204id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.setDisplayShowTitleEnabled(false);
        }
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setHomeButtonEnabled(true);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TakePhotoActivity.this.onBackPressed();
            }
        });
        Logger.m51441i("photo path:" + getIntent().getStringExtra("photo_file_path"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            this.f15517e.m51964a();
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.CAMERA")) {
            ConfirmationDialogFragment.m52306a(C5201R.string.permission_request_denied, new String[]{"android.permission.CAMERA"}, 1, C5201R.string.permission_request_denied).show(getSupportFragmentManager(), "dialog");
        } else {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f15517e.m51961b();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.app.AppCompatActivity, android.support.p019v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f15518f != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                this.f15518f.getLooper().quitSafely();
            } else {
                this.f15518f.getLooper().quit();
            }
            this.f15518f = null;
        }
    }

    @Override // android.support.p019v4.app.FragmentActivity, android.app.Activity, android.support.p019v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @AbstractC0208af String[] strArr, @AbstractC0208af int[] iArr) {
        if (i == 1) {
            if (strArr.length != 1 || iArr.length != 1) {
                throw new RuntimeException("Error on requesting camera permission.");
            } else if (iArr[0] != 0) {
                Toast.makeText(this, C5201R.string.permission_request_denied, 0).show();
            }
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C5201R.C5206menu.main, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == C5201R.C5204id.aspect_ratio) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (this.f15517e != null && supportFragmentManager.findFragmentByTag("dialog") == null) {
                AspectRatioFragment.m51967a(this.f15517e.getSupportedAspectRatios(), this.f15517e.getAspectRatio()).show(supportFragmentManager, "dialog");
            }
            return true;
        } else if (itemId == C5201R.C5204id.switch_flash) {
            if (this.f15517e != null) {
                this.f15516d = (this.f15516d + 1) % f15513a.length;
                menuItem.setTitle(f15515c[this.f15516d]);
                menuItem.setIcon(f15514b[this.f15516d]);
                this.f15517e.setFlash(f15513a[this.f15516d]);
            }
            return true;
        } else if (itemId != C5201R.C5204id.switch_camera) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            CameraView cameraView = this.f15517e;
            if (cameraView != null) {
                this.f15517e.setFacing(cameraView.getFacing() == 1 ? 0 : 1);
            }
            return true;
        }
    }

    @Override // com.gen.p172mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment.AbstractC5535b
    /* renamed from: a */
    public void mo51965a(@AbstractC0208af AspectRatio aspectRatio) {
        if (this.f15517e != null) {
            Toast.makeText(this, aspectRatio.toString(), 0).show();
            this.f15517e.setAspectRatio(aspectRatio);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public Handler m52309a() {
        if (this.f15518f == null) {
            HandlerThread handlerThread = new HandlerThread("background");
            handlerThread.start();
            this.f15518f = new Handler(handlerThread.getLooper());
        }
        return this.f15518f;
    }

    /* renamed from: com.gen.mh.webapp_extensions.activities.TakePhotoActivity$ConfirmationDialogFragment */
    /* loaded from: classes3.dex */
    public static class ConfirmationDialogFragment extends DialogFragment {
        /* renamed from: a */
        public static ConfirmationDialogFragment m52306a(@AbstractC0220ap int i, String[] strArr, int i2, @AbstractC0220ap int i3) {
            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(C17720u.f56325aw, i);
            bundle.putStringArray("permissions", strArr);
            bundle.putInt("request_code", i2);
            bundle.putInt("not_granted_message", i3);
            confirmationDialogFragment.setArguments(bundle);
            return confirmationDialogFragment;
        }

        @Override // android.support.p019v4.app.DialogFragment
        @AbstractC0208af
        public Dialog onCreateDialog(Bundle bundle) {
            final Bundle arguments = getArguments();
            return new AlertDialog.Builder(getActivity()).setMessage(arguments.getInt(C17720u.f56325aw)).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.ConfirmationDialogFragment.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    String[] stringArray = arguments.getStringArray("permissions");
                    if (stringArray != null) {
                        ActivityCompat.requestPermissions(ConfirmationDialogFragment.this.getActivity(), stringArray, arguments.getInt("request_code"));
                        return;
                    }
                    throw new IllegalArgumentException();
                }
            }).setNegativeButton(17039360, new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.ConfirmationDialogFragment.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    Toast.makeText(ConfirmationDialogFragment.this.getActivity(), arguments.getInt("not_granted_message"), 0).show();
                }
            }).create();
        }
    }
}
