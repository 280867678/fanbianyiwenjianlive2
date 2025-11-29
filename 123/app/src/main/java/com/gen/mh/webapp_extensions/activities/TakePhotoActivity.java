package com.gen.mh.webapp_extensions.activities;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatio;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.yanzhenjie.permission.Permission;

/* loaded from: classes7.dex */
public class TakePhotoActivity extends AppCompatActivity implements ActivityCompat.OnRequestPermissionsResultCallback, AspectRatioFragment.Listener {
    private Handler mBackgroundHandler;
    private CameraView mCameraView;
    private int mCurrentFlash;
    private static final int[] FLASH_OPTIONS = {3, 0, 1};
    private static final int[] FLASH_ICONS = {R.drawable.ic_drawable_flash_auto, R.drawable.ic_drawable_flash_off, R.drawable.ic_drawable_flash_on};
    private static final int[] FLASH_TITLES = {R.string.flash_auto, R.string.flash_off, R.string.flash_on};
    private View.OnClickListener mOnClickListener = new View.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.take_picture && TakePhotoActivity.this.mCameraView != null) {
                TakePhotoActivity.this.mCameraView.takePicture();
            }
        }
    };
    private CameraView.Callback mCallback = new CameraView.Callback() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.3
        @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.Callback
        public void onCameraOpened(CameraView cameraView) {
            Log.d("MainActivity", "onCameraOpened");
        }

        @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.Callback
        public void onCameraClosed(CameraView cameraView) {
            Log.d("MainActivity", "onCameraClosed");
        }

        @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.Callback
        public void onPictureTaken(CameraView cameraView, final byte[] bArr) {
            Log.d("MainActivity", "onPictureTaken " + bArr.length);
            Toast.makeText(cameraView.getContext(), R.string.picture_taken, 0).show();
            TakePhotoActivity.this.getBackgroundHandler().post(new Runnable() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.3.1
                /* JADX WARN: Code restructure failed: missing block: B:12:0x0044, code lost:
                    if (r2 == null) goto L_0x0047;
                 */
                /* JADX WARN: Removed duplicated region for block: B:26:0x005e A[EXC_TOP_SPLITTER, SYNTHETIC] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void run() {
                    /*
                        r7 = this;
                        java.io.File r0 = new java.io.File
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r1 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.AnonymousClass3.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r1 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.this
                        android.content.Intent r1 = r1.getIntent()
                        java.lang.String r2 = "photo_file_path"
                        java.lang.String r1 = r1.getStringExtra(r2)
                        r0.<init>(r1)
                        r1 = 0
                        java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: all -> 0x0027, IOException -> 0x002a
                        r2.<init>(r0)     // Catch: all -> 0x0027, IOException -> 0x002a
                        byte[] r1 = r2     // Catch: IOException -> 0x0025, all -> 0x005b
                        r2.write(r1)     // Catch: IOException -> 0x0025, all -> 0x005b
                        r2.close()     // Catch: IOException -> 0x0025, all -> 0x005b
                    L_0x0021:
                        r2.close()     // Catch: IOException -> 0x0047
                        goto L_0x0047
                    L_0x0025:
                        r1 = move-exception
                        goto L_0x002e
                    L_0x0027:
                        r0 = move-exception
                        r2 = r1
                        goto L_0x005c
                    L_0x002a:
                        r2 = move-exception
                        r6 = r2
                        r2 = r1
                        r1 = r6
                    L_0x002e:
                        java.lang.String r3 = "MainActivity"
                        java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x005b
                        r4.<init>()     // Catch: all -> 0x005b
                        java.lang.String r5 = "Cannot write to "
                        r4.append(r5)     // Catch: all -> 0x005b
                        r4.append(r0)     // Catch: all -> 0x005b
                        java.lang.String r0 = r4.toString()     // Catch: all -> 0x005b
                        android.util.Log.w(r3, r0, r1)     // Catch: all -> 0x005b
                        if (r2 == 0) goto L_0x0047
                        goto L_0x0021
                    L_0x0047:
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r0 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.AnonymousClass3.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r0 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.this
                        r1 = -1
                        android.content.Intent r2 = r0.getIntent()
                        r0.setResult(r1, r2)
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity$3 r0 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.AnonymousClass3.this
                        com.gen.mh.webapp_extensions.activities.TakePhotoActivity r0 = com.gen.mh.webapp_extensions.activities.TakePhotoActivity.this
                        r0.finish()
                        return
                    L_0x005b:
                        r0 = move-exception
                    L_0x005c:
                        if (r2 == 0) goto L_0x0061
                        r2.close()     // Catch: IOException -> 0x0061
                    L_0x0061:
                        goto L_0x0063
                    L_0x0062:
                        throw r0
                    L_0x0063:
                        goto L_0x0062
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.AnonymousClass3.AnonymousClass1.run():void");
                }
            });
        }
    };

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_sdk_take_photo);
        this.mCameraView = (CameraView) findViewById(R.id.camera);
        CameraView cameraView = this.mCameraView;
        if (cameraView != null) {
            cameraView.addCallback(this.mCallback);
        }
        ImageView imageView = (ImageView) findViewById(R.id.take_picture);
        if (imageView != null) {
            imageView.setOnClickListener(this.mOnClickListener);
        }
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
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
        Logger.i("photo path:" + getIntent().getStringExtra("photo_file_path"));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (ContextCompat.checkSelfPermission(this, Permission.CAMERA) == 0) {
            this.mCameraView.start();
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, Permission.CAMERA)) {
            int i = R.string.permission_request_denied;
            ConfirmationDialogFragment.newInstance(i, new String[]{Permission.CAMERA}, 1, i).show(getSupportFragmentManager(), "dialog");
        } else {
            ActivityCompat.requestPermissions(this, new String[]{Permission.CAMERA}, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.mCameraView.stop();
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            if (Build.VERSION.SDK_INT >= 18) {
                handler.getLooper().quitSafely();
            } else {
                handler.getLooper().quit();
            }
            this.mBackgroundHandler = null;
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            if (strArr.length != 1 || iArr.length != 1) {
                throw new RuntimeException("Error on requesting camera permission.");
            } else if (iArr[0] != 0) {
                Toast.makeText(this, R.string.permission_request_denied, 0).show();
            }
        }
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.aspect_ratio) {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (this.mCameraView != null && supportFragmentManager.findFragmentByTag("dialog") == null) {
                AspectRatioFragment.newInstance(this.mCameraView.getSupportedAspectRatios(), this.mCameraView.getAspectRatio()).show(supportFragmentManager, "dialog");
            }
            return true;
        } else if (itemId == R.id.switch_flash) {
            if (this.mCameraView != null) {
                this.mCurrentFlash = (this.mCurrentFlash + 1) % FLASH_OPTIONS.length;
                menuItem.setTitle(FLASH_TITLES[this.mCurrentFlash]);
                menuItem.setIcon(FLASH_ICONS[this.mCurrentFlash]);
                this.mCameraView.setFlash(FLASH_OPTIONS[this.mCurrentFlash]);
            }
            return true;
        } else if (itemId != R.id.switch_camera) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            CameraView cameraView = this.mCameraView;
            if (cameraView != null) {
                this.mCameraView.setFacing(cameraView.getFacing() == 1 ? 0 : 1);
            }
            return true;
        }
    }

    @Override // com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment.Listener
    public void onAspectRatioSelected(@NonNull AspectRatio aspectRatio) {
        if (this.mCameraView != null) {
            Toast.makeText(this, aspectRatio.toString(), 0).show();
            this.mCameraView.setAspectRatio(aspectRatio);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Handler getBackgroundHandler() {
        if (this.mBackgroundHandler == null) {
            HandlerThread handlerThread = new HandlerThread("background");
            handlerThread.start();
            this.mBackgroundHandler = new Handler(handlerThread.getLooper());
        }
        return this.mBackgroundHandler;
    }

    /* loaded from: classes7.dex */
    public static class ConfirmationDialogFragment extends DialogFragment {
        public static ConfirmationDialogFragment newInstance(@StringRes int i, String[] strArr, int i2, @StringRes int i3) {
            ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(EventBusHub.RED.MESSAGE, i);
            bundle.putStringArray("permissions", strArr);
            bundle.putInt("request_code", i2);
            bundle.putInt("not_granted_message", i3);
            confirmationDialogFragment.setArguments(bundle);
            return confirmationDialogFragment;
        }

        @Override // androidx.fragment.app.DialogFragment
        @NonNull
        public Dialog onCreateDialog(Bundle bundle) {
            final Bundle arguments = getArguments();
            return new AlertDialog.Builder(getActivity()).setMessage(arguments.getInt(EventBusHub.RED.MESSAGE)).setPositiveButton(17039370, new DialogInterface.OnClickListener() { // from class: com.gen.mh.webapp_extensions.activities.TakePhotoActivity.ConfirmationDialogFragment.2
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
