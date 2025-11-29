package com.gen.mh.webapp_extensions.activities;

import android.app.Dialog;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.StringRes;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AlertDialog.Builder;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.app.ActivityCompat;
import androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.gen.mh.webapp_extensions.R;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatio;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.AspectRatioFragment$Listener;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView;
import com.gen.mh.webapp_extensions.views.camera.smartCamera.CameraView.Callback;
import com.gen.mh.webapps.utils.Logger;
import com.seven.movie.commonsdk.core.EventBusHub.RED;
import com.yanzhenjie.permission.Permission;

public class TakePhotoActivity extends AppCompatActivity implements OnRequestPermissionsResultCallback, AspectRatioFragment$Listener {
    private static final int[] FLASH_ICONS = new int[]{R.drawable.ic_drawable_flash_auto, R.drawable.ic_drawable_flash_off, R.drawable.ic_drawable_flash_on};
    private static final int[] FLASH_OPTIONS = new int[]{3, 0, 1};
    private static final int[] FLASH_TITLES = new int[]{R.string.flash_auto, R.string.flash_off, R.string.flash_on};
    private Handler mBackgroundHandler;
    private Callback mCallback = new TakePhotoActivity$3(this);
    private CameraView mCameraView;
    private int mCurrentFlash;
    private OnClickListener mOnClickListener = new TakePhotoActivity$1(this);

    public static class ConfirmationDialogFragment extends DialogFragment {
        public static ConfirmationDialogFragment newInstance(@StringRes int i, String[] strArr, int i2, @StringRes int i3) {
            Fragment confirmationDialogFragment = new ConfirmationDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putInt(RED.MESSAGE, i);
            bundle.putStringArray("permissions", strArr);
            bundle.putInt("request_code", i2);
            bundle.putInt("not_granted_message", i3);
            confirmationDialogFragment.setArguments(bundle);
            return confirmationDialogFragment;
        }

        @NonNull
        public Dialog onCreateDialog(Bundle bundle) {
            bundle = getArguments();
            return new Builder(getActivity()).setMessage(bundle.getInt(RED.MESSAGE)).setPositiveButton(17039370, new TakePhotoActivity$ConfirmationDialogFragment$2(this, bundle)).setNegativeButton(17039360, new TakePhotoActivity$ConfirmationDialogFragment$1(this, bundle)).create();
        }
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_web_sdk_take_photo);
        this.mCameraView = (CameraView) findViewById(R.id.camera);
        bundle = this.mCameraView;
        if (bundle != null) {
            bundle.addCallback(this.mCallback);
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
        toolbar.setNavigationOnClickListener(new TakePhotoActivity$2(this));
        bundle = new StringBuilder();
        bundle.append("photo path:");
        bundle.append(getIntent().getStringExtra("photo_file_path"));
        Logger.i(bundle.toString());
    }

    protected void onResume() {
        super.onResume();
        String str = Permission.CAMERA;
        if (ContextCompat.checkSelfPermission(this, str) == 0) {
            this.mCameraView.start();
        } else if (ActivityCompat.shouldShowRequestPermissionRationale(this, str)) {
            int i = R.string.permission_request_denied;
            ConfirmationDialogFragment.newInstance(i, new String[]{str}, 1, i).show(getSupportFragmentManager(), "dialog");
        } else {
            ActivityCompat.requestPermissions(this, new String[]{str}, 1);
        }
    }

    protected void onPause() {
        this.mCameraView.stop();
        super.onPause();
    }

    protected void onDestroy() {
        super.onDestroy();
        Handler handler = this.mBackgroundHandler;
        if (handler != null) {
            if (VERSION.SDK_INT >= 18) {
                handler.getLooper().quitSafely();
            } else {
                handler.getLooper().quit();
            }
            this.mBackgroundHandler = null;
        }
    }

    public void onRequestPermissionsResult(int i, @NonNull String[] strArr, @NonNull int[] iArr) {
        if (i == 1) {
            if (strArr.length != 1 || iArr.length != 1) {
                throw new RuntimeException("Error on requesting camera permission.");
            } else if (iArr[0] != null) {
                Toast.makeText(this, R.string.permission_request_denied, 0).show();
            }
        }
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int itemId = menuItem.getItemId();
        if (itemId == R.id.aspect_ratio) {
            menuItem = getSupportFragmentManager();
            if (this.mCameraView != null) {
                String str = "dialog";
                if (menuItem.findFragmentByTag(str) == null) {
                    AspectRatioFragment.newInstance(this.mCameraView.getSupportedAspectRatios(), this.mCameraView.getAspectRatio()).show(menuItem, str);
                }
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
            menuItem = this.mCameraView;
            if (menuItem != null) {
                this.mCameraView.setFacing(menuItem.getFacing() == 1 ? null : true);
            }
            return true;
        }
    }

    public void onAspectRatioSelected(@NonNull AspectRatio aspectRatio) {
        if (this.mCameraView != null) {
            Toast.makeText(this, aspectRatio.toString(), 0).show();
            this.mCameraView.setAspectRatio(aspectRatio);
        }
    }

    private Handler getBackgroundHandler() {
        if (this.mBackgroundHandler == null) {
            HandlerThread handlerThread = new HandlerThread("background");
            handlerThread.start();
            this.mBackgroundHandler = new Handler(handlerThread.getLooper());
        }
        return this.mBackgroundHandler;
    }
}
