package com.vector.update_app;

import android.app.Activity;
import android.content.ComponentName;
import android.content.DialogInterface;
import android.content.DialogInterface.OnKeyListener;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager.LayoutParams;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.vector.update_app.listener.ExceptionHandlerHelper;
import com.vector.update_app.listener.IUpdateDialogFragmentListener;
import com.vector.update_app.service.DownloadService;
import com.vector.update_app.service.DownloadService.DownloadBinder;
import com.vector.update_app.service.DownloadService.DownloadCallback;
import com.vector.update_app.utils.AppUpdateUtils;
import com.vector.update_app.utils.ColorUtil;
import com.vector.update_app.utils.DrawableUtil;
import com.vector.update_app.view.NumberProgressBar;
import com.yanzhenjie.permission.Permission;
import java.io.File;

public class UpdateDialogFragment extends DialogFragment implements OnClickListener {
    public static final String TIPS = "请授权访问存储空间权限，否则App无法更新";
    public static boolean isShow;
    private ServiceConnection conn = new ServiceConnection() {
        public void onServiceDisconnected(ComponentName componentName) {
        }

        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            UpdateDialogFragment.this.startDownloadApp((DownloadBinder) iBinder);
        }
    };
    private Activity mActivity;
    private TextView mContentTextView;
    private int mDefaultColor = -1490119;
    private int mDefaultPicResId = R.mipmap.lib_update_app_top_bg;
    private DownloadBinder mDownloadBinder;
    private TextView mIgnore;
    private ImageView mIvClose;
    private LinearLayout mLlClose;
    private NumberProgressBar mNumberProgressBar;
    private TextView mTitleTextView;
    private ImageView mTopIv;
    private UpdateAppBean mUpdateApp;
    private IUpdateDialogFragmentListener mUpdateDialogFragmentListener;
    private Button mUpdateOkButton;

    public UpdateDialogFragment setUpdateDialogFragmentListener(IUpdateDialogFragmentListener iUpdateDialogFragmentListener) {
        this.mUpdateDialogFragmentListener = iUpdateDialogFragmentListener;
        return this;
    }

    public static UpdateDialogFragment newInstance(Bundle bundle) {
        Fragment updateDialogFragment = new UpdateDialogFragment();
        if (bundle != null) {
            updateDialogFragment.setArguments(bundle);
        }
        return updateDialogFragment;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        isShow = true;
        setStyle(1, R.style.UpdateAppDialog);
        this.mActivity = getActivity();
    }

    public void onStart() {
        super.onStart();
        getDialog().setCanceledOnTouchOutside(false);
        getDialog().setOnKeyListener(new OnKeyListener() {
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (i != 4 || UpdateDialogFragment.this.mUpdateApp == 0 || UpdateDialogFragment.this.mUpdateApp.isConstraint() == 0) {
                    return false;
                }
                UpdateDialogFragment.this.startActivity(new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME"));
                return true;
            }
        });
        Window window = getDialog().getWindow();
        window.setGravity(17);
        LayoutParams attributes = window.getAttributes();
        attributes.height = (int) (((float) getContext().getResources().getDisplayMetrics().heightPixels) * 0.8f);
        window.setAttributes(attributes);
    }

    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        return layoutInflater.inflate(R.layout.lib_update_app_dialog, viewGroup);
    }

    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        initView(view);
    }

    private void initView(View view) {
        this.mContentTextView = (TextView) view.findViewById(R.id.tv_update_info);
        this.mTitleTextView = (TextView) view.findViewById(R.id.tv_title);
        this.mUpdateOkButton = (Button) view.findViewById(R.id.btn_ok);
        this.mNumberProgressBar = (NumberProgressBar) view.findViewById(R.id.npb);
        this.mIvClose = (ImageView) view.findViewById(R.id.iv_close);
        this.mLlClose = (LinearLayout) view.findViewById(R.id.ll_close);
        this.mTopIv = (ImageView) view.findViewById(R.id.iv_top);
        this.mIgnore = (TextView) view.findViewById(R.id.tv_ignore);
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initData();
    }

    private void initData() {
        this.mUpdateApp = (UpdateAppBean) getArguments().getSerializable("update_dialog_values");
        initTheme();
        UpdateAppBean updateAppBean = this.mUpdateApp;
        if (updateAppBean != null) {
            CharSequence charSequence;
            StringBuilder stringBuilder;
            CharSequence updateDefDialogTitle = updateAppBean.getUpdateDefDialogTitle();
            String newVersion = this.mUpdateApp.getNewVersion();
            Object targetSize = this.mUpdateApp.getTargetSize();
            Object updateLog = this.mUpdateApp.getUpdateLog();
            if (TextUtils.isEmpty(targetSize)) {
                charSequence = "";
            } else {
                stringBuilder = new StringBuilder();
                stringBuilder.append("新版本大小：");
                stringBuilder.append(targetSize);
                stringBuilder.append("\n\n");
                charSequence = stringBuilder.toString();
            }
            if (!TextUtils.isEmpty(updateLog)) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(charSequence);
                stringBuilder.append(updateLog);
                charSequence = stringBuilder.toString();
            }
            this.mContentTextView.setText(charSequence);
            TextView textView = this.mTitleTextView;
            if (TextUtils.isEmpty(updateDefDialogTitle)) {
                updateDefDialogTitle = String.format("是否升级到%s版本？", new Object[]{newVersion});
            }
            textView.setText(updateDefDialogTitle);
            if (this.mUpdateApp.isConstraint()) {
                this.mLlClose.setVisibility(8);
            } else if (this.mUpdateApp.isShowIgnoreVersion()) {
                this.mIgnore.setVisibility(0);
            }
            initEvents();
        }
    }

    private void initTheme() {
        int i = getArguments().getInt("theme_color", -1);
        int i2 = getArguments().getInt("top_resId", -1);
        if (-1 == i2) {
            if (-1 == i) {
                setDialogTheme(this.mDefaultColor, this.mDefaultPicResId);
            } else {
                setDialogTheme(i, this.mDefaultPicResId);
            }
        } else if (-1 == i) {
            setDialogTheme(this.mDefaultColor, i2);
        } else {
            setDialogTheme(i, i2);
        }
    }

    private void setDialogTheme(int i, int i2) {
        this.mTopIv.setImageResource(i2);
        this.mUpdateOkButton.setBackgroundDrawable(DrawableUtil.getDrawable(AppUpdateUtils.dip2px(4, getActivity()), i));
        this.mNumberProgressBar.setProgressTextColor(i);
        this.mNumberProgressBar.setReachedBarColor(i);
        this.mUpdateOkButton.setTextColor(ColorUtil.isTextColorDark(i) != 0 ? -16777216 : -1);
    }

    private void initEvents() {
        this.mUpdateOkButton.setOnClickListener(this);
        this.mIvClose.setOnClickListener(this);
        this.mIgnore.setOnClickListener(this);
    }

    public void onClick(View view) {
        view = view.getId();
        if (view == R.id.btn_ok) {
            view = getActivity();
            String str = Permission.WRITE_EXTERNAL_STORAGE;
            if (ContextCompat.checkSelfPermission(view, str) == null) {
                installApp();
            } else if (ActivityCompat.shouldShowRequestPermissionRationale(getActivity(), str) != null) {
                Toast.makeText(getActivity(), TIPS, 1).show();
            } else {
                requestPermissions(new String[]{str}, 1);
            }
        } else if (view == R.id.iv_close) {
            cancelDownloadService();
            view = this.mUpdateDialogFragmentListener;
            if (view != null) {
                view.onUpdateNotifyDialogCancel(this.mUpdateApp);
            }
            dismiss();
        } else if (view == R.id.tv_ignore) {
            AppUpdateUtils.saveIgnoreVersion(getActivity(), this.mUpdateApp.getNewVersion());
            dismiss();
        }
    }

    public void cancelDownloadService() {
        DownloadBinder downloadBinder = this.mDownloadBinder;
        if (downloadBinder != null) {
            downloadBinder.stop("取消下载");
        }
    }

    private void installApp() {
        if (AppUpdateUtils.appIsDownloaded(this.mUpdateApp)) {
            AppUpdateUtils.installApp((Fragment) this, AppUpdateUtils.getAppFile(this.mUpdateApp));
            if (this.mUpdateApp.isConstraint()) {
                showInstallBtn(AppUpdateUtils.getAppFile(this.mUpdateApp));
                return;
            } else {
                dismiss();
                return;
            }
        }
        downloadApp();
        if (this.mUpdateApp.isHideDialog() && !this.mUpdateApp.isConstraint()) {
            dismiss();
        }
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i != 1) {
            return;
        }
        if (iArr.length <= 0 || iArr[0] != 0) {
            Toast.makeText(getActivity(), TIPS, 1).show();
            dismiss();
            return;
        }
        installApp();
    }

    private void downloadApp() {
        DownloadService.bindService(getActivity().getApplicationContext(), this.conn);
    }

    private void startDownloadApp(DownloadBinder downloadBinder) {
        UpdateAppBean updateAppBean = this.mUpdateApp;
        if (updateAppBean != null) {
            this.mDownloadBinder = downloadBinder;
            downloadBinder.start(updateAppBean, new DownloadCallback() {
                public void setMax(long j) {
                }

                public void onStart() {
                    if (!UpdateDialogFragment.this.isRemoving()) {
                        UpdateDialogFragment.this.mNumberProgressBar.setVisibility(0);
                        UpdateDialogFragment.this.mUpdateOkButton.setVisibility(8);
                    }
                }

                public void onProgress(float f, long j) {
                    if (UpdateDialogFragment.this.isRemoving() == null) {
                        UpdateDialogFragment.this.mNumberProgressBar.setProgress(Math.round(f * 100.0f));
                        UpdateDialogFragment.this.mNumberProgressBar.setMax(100);
                    }
                }

                public boolean onFinish(File file) {
                    if (!UpdateDialogFragment.this.isRemoving()) {
                        if (UpdateDialogFragment.this.mUpdateApp.isConstraint()) {
                            UpdateDialogFragment.this.showInstallBtn(file);
                        } else {
                            UpdateDialogFragment.this.dismissAllowingStateLoss();
                        }
                    }
                    return true;
                }

                public void onError(String str) {
                    if (UpdateDialogFragment.this.isRemoving() == null) {
                        UpdateDialogFragment.this.dismissAllowingStateLoss();
                    }
                }

                public boolean onInstallAppAndAppOnForeground(File file) {
                    if (!UpdateDialogFragment.this.mUpdateApp.isConstraint()) {
                        UpdateDialogFragment.this.dismiss();
                    }
                    if (UpdateDialogFragment.this.mActivity == null) {
                        return null;
                    }
                    AppUpdateUtils.installApp(UpdateDialogFragment.this.mActivity, file);
                    return true;
                }
            });
        }
    }

    private void showInstallBtn(final File file) {
        this.mNumberProgressBar.setVisibility(8);
        this.mUpdateOkButton.setText("安装");
        this.mUpdateOkButton.setVisibility(0);
        this.mUpdateOkButton.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                AppUpdateUtils.installApp(UpdateDialogFragment.this, file);
            }
        });
    }

    public void show(FragmentManager fragmentManager, String str) {
        if (VERSION.SDK_INT <= 16 || !fragmentManager.isDestroyed()) {
            try {
                super.show(fragmentManager, str);
            } catch (FragmentManager fragmentManager2) {
                str = ExceptionHandlerHelper.getInstance();
                if (str != null) {
                    str.onException(fragmentManager2);
                }
            }
        }
    }

    public void onDestroyView() {
        isShow = false;
        super.onDestroyView();
    }
}
