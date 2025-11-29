package cn.bertsir.zbar;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.AlertDialog.Builder;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.PorterDuff.Mode;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore.Images.Media;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.SeekBar.OnSeekBarChangeListener;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.RequiresApi;
import androidx.core.util.Pair;
import cn.bertsir.zbar.Qr.ScanResult;
import cn.bertsir.zbar.Qr.Symbol;
import cn.bertsir.zbar.format_control.BarCodeUtil;
import cn.bertsir.zbar.utils.GetPathFromUri;
import cn.bertsir.zbar.utils.QRUtils;
import cn.bertsir.zbar.view.ScanView;
import cn.bertsir.zbar.view.VerticalSeekBar;
import com.gen.mh.webapp_extensions.R;
import com.gyf.immersionbar.ImmersionBar;
import com.iceteck.silicompressorr.FileUtils;
import com.soundcloud.android.crop.Crop;
import java.io.File;

public class QRActivity extends Activity implements OnClickListener {
    static final int REQUEST_IMAGE_GET = 1;
    static final int REQUEST_PHOTO_CUT = 2;
    private static final String TAG = "QRActivity";
    private CameraPreview cp;
    private String cropTempPath;
    private FrameLayout fl_title;
    Handler handler;
    private ImageView iv_album;
    private ImageView iv_flash;
    private ImageView mo_scanner_back;
    private float oldDist = 1.0f;
    private QrConfig options;
    private AlertDialog progressDialog;
    private ScanCallback resultCallback = new ScanCallback() {
        public void onScanResult(ScanResult scanResult) {
            if (QRActivity.this.options.isPlay_sound()) {
                QRActivity.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
            }
            if (QRActivity.this.cp != null) {
                QRActivity.this.cp.setFlash(false);
            }
            QrManager.getInstance().getResultCallback().onScanSuccess(scanResult);
            if (Symbol.looperScan == null) {
                QRActivity.this.finish();
            }
        }
    };
    private SoundPool soundPool;
    private ScanView sv;
    private TextView textDialog;
    private TextView tv_des;
    private TextView tv_title;
    private Uri uriCropFile;
    private VerticalSeekBar vsb_zoom;

    public QRActivity() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append("cropQr.jpg");
        this.cropTempPath = stringBuilder.toString();
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ImmersionBar.with(this).statusBarDarkFont(true, 0.2f).init();
        this.handler = new Handler(Looper.getMainLooper());
        this.options = (QrConfig) getIntent().getExtras().get(QrConfig.EXTRA_THIS_CONFIG);
        bundle = this.options.getSCREEN_ORIENTATION();
        if (bundle != 1) {
            if (bundle != 2) {
                if (bundle != 3) {
                    setRequestedOrientation(1);
                } else {
                    setRequestedOrientation(4);
                }
            } else if (getResources().getConfiguration().orientation == 1) {
                setRequestedOrientation(null);
            }
        } else if (getResources().getConfiguration().orientation == 2) {
            setRequestedOrientation(1);
        }
        Symbol.scanType = this.options.getScan_type();
        Symbol.scanFormat = this.options.getCustomBarcodeFormatList();
        Symbol.is_only_scan_center = this.options.isOnly_center();
        Symbol.is_auto_zoom = this.options.isAuto_zoom();
        Symbol.doubleEngine = this.options.isDouble_engine();
        Symbol.looperScan = this.options.isLoop_scan();
        Symbol.looperWaitTime = this.options.getLoop_wait_time();
        Symbol.screenWidth = QRUtils.getInstance().getScreenWidth(this);
        Symbol.screenHeight = QRUtils.getInstance().getScreenHeight(this);
        setContentView(R.layout.activity_web_sdk_qr);
        initView();
    }

    protected void onResume() {
        super.onResume();
        CameraPreview cameraPreview = this.cp;
        if (cameraPreview != null) {
            cameraPreview.setScanCallback(this.resultCallback);
            this.cp.start();
        }
        this.sv.onResume();
    }

    public void onBackPressed() {
        super.onBackPressed();
        QrManager.getInstance().getResultCallback().onFailure(new Exception("user canceled"));
    }

    private void initView() {
        this.cp = (CameraPreview) findViewById(R.id.cp);
        this.soundPool = new SoundPool(10, 1, 5);
        this.soundPool.load(this, QrConfig.getDing_path(), 1);
        this.sv = (ScanView) findViewById(R.id.sv);
        this.sv.setType(this.options.getScan_view_type());
        this.sv.startScan();
        this.mo_scanner_back = (ImageView) findViewById(R.id.mo_scanner_back);
        this.mo_scanner_back.setOnClickListener(this);
        this.iv_flash = (ImageView) findViewById(R.id.iv_flash);
        this.iv_flash.setOnClickListener(this);
        this.iv_album = (ImageView) findViewById(R.id.iv_album);
        this.iv_album.setOnClickListener(this);
        this.tv_title = (TextView) findViewById(R.id.tv_title);
        this.fl_title = (FrameLayout) findViewById(R.id.fl_title);
        this.tv_des = (TextView) findViewById(R.id.tv_des);
        this.vsb_zoom = (VerticalSeekBar) findViewById(R.id.vsb_zoom);
        int i = 0;
        this.iv_album.setVisibility(this.options.isShow_light() ? 0 : 8);
        this.fl_title.setVisibility(this.options.isShow_title() ? 0 : 8);
        this.iv_flash.setVisibility(this.options.isShow_light() ? 0 : 8);
        this.iv_album.setVisibility(this.options.isShow_album() ? 0 : 8);
        this.tv_des.setVisibility(this.options.isShow_des() ? 0 : 8);
        SeekBar seekBar = this.vsb_zoom;
        if (!this.options.isShow_zoom()) {
            i = 8;
        }
        seekBar.setVisibility(i);
        this.tv_des.setText(this.options.getDes_text());
        this.tv_title.setText(this.options.getTitle_text());
        this.fl_title.setBackgroundColor(this.options.getTITLE_BACKGROUND_COLOR());
        this.tv_title.setTextColor(this.options.getTITLE_TEXT_COLOR());
        this.sv.setCornerColor(this.options.getCORNER_COLOR());
        this.sv.setLineSpeed(this.options.getLine_speed());
        this.sv.setLineColor(this.options.getLINE_COLOR());
        if (VERSION.SDK_INT >= 16) {
            setSeekBarColor(this.vsb_zoom, this.options.getCORNER_COLOR());
        }
        this.vsb_zoom.setOnSeekBarChangeListener(new OnSeekBarChangeListener() {
            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                QRActivity.this.cp.setZoom(((float) i) / true);
            }
        });
    }

    @RequiresApi(api = 16)
    public void setSeekBarColor(SeekBar seekBar, int i) {
        seekBar.getThumb().setColorFilter(i, Mode.SRC_ATOP);
        seekBar.getProgressDrawable().setColorFilter(i, Mode.SRC_ATOP);
    }

    protected void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = this.cp;
        if (cameraPreview != null) {
            cameraPreview.setFlash(false);
            this.cp.stop();
        }
        this.soundPool.release();
    }

    protected void onPause() {
        super.onPause();
        CameraPreview cameraPreview = this.cp;
        if (cameraPreview != null) {
            cameraPreview.stop();
        }
        this.sv.onPause();
    }

    private void fromAlbum() {
        boolean isMIUI = QRUtils.getInstance().isMIUI();
        String str = FileUtils.MIME_TYPE_IMAGE;
        if (isMIUI) {
            Intent intent = new Intent("android.intent.action.PICK", Media.EXTERNAL_CONTENT_URI);
            intent.setDataAndType(Media.EXTERNAL_CONTENT_URI, str);
            startActivityForResult(Intent.createChooser(intent, this.options.getOpen_album_text()), 1);
            return;
        }
        intent = new Intent();
        if (VERSION.SDK_INT < 19) {
            intent.setAction("android.intent.action.GET_CONTENT");
            intent.setType(str);
        } else {
            intent.setAction("android.intent.action.OPEN_DOCUMENT");
            intent.addCategory("android.intent.category.OPENABLE");
            intent.setType(str);
        }
        startActivityForResult(Intent.createChooser(intent, this.options.getOpen_album_text()), 1);
    }

    public void onClick(View view) {
        if (view.getId() == R.id.iv_album) {
            fromAlbum();
        } else if (view.getId() == R.id.iv_flash) {
            view = this.cp;
            if (view != null) {
                view.setFlash();
            }
        } else if (view.getId() == R.id.mo_scanner_back) {
            QrManager.getInstance().getResultCallback().onFailure(new Exception("user canceled"));
            finish();
        }
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 1) {
                if (i == Crop.REQUEST_CROP) {
                    recognitionLocation(this.uriCropFile);
                }
            } else if (this.options.isNeed_crop()) {
                cropPhoto(intent.getData());
            } else {
                recognitionLocation(intent.getData());
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    private void recognitionLocation(Uri uri) {
        uri = GetPathFromUri.getPath(this, uri);
        this.textDialog = showProgressDialog();
        this.textDialog.setText("请稍后...");
        new Thread(new Runnable() {
            public void run() {
                try {
                    if (TextUtils.isEmpty(uri)) {
                        QRActivity.this.handler.post(new -$$Lambda$QRActivity$3$lEzk5l5X8lglKwzBA_LVoROOcSw());
                        return;
                    }
                    final Pair decodeQRcodeDetail = QRUtils.getInstance().decodeQRcodeDetail(uri);
                    final String str = (String) decodeQRcodeDetail.first;
                    QRActivity.this.runOnUiThread(new Runnable() {
                        public void run() {
                            if (TextUtils.isEmpty(str)) {
                                Object decodeQRcodeByZxing = QRUtils.getInstance().decodeQRcodeByZxing(uri);
                                if (TextUtils.isEmpty(decodeQRcodeByZxing)) {
                                    try {
                                        Pair decodeBarcodeDetail = QRUtils.getInstance().decodeBarcodeDetail(uri);
                                        String str = (String) decodeBarcodeDetail.first;
                                        if (TextUtils.isEmpty(str)) {
                                            Toast.makeText(QRActivity.this.getApplicationContext(), "识别失败！", 0).show();
                                            QRActivity.this.closeProgressDialog();
                                            return;
                                        }
                                        QRActivity.this.closeProgressDialog();
                                        ScanResult scanResult = new ScanResult();
                                        scanResult.setResult(str);
                                        scanResult.setScanType(BarCodeUtil.getScanTypeNameFromSymbolType(((Integer) decodeBarcodeDetail.second).intValue()));
                                        QrManager.getInstance().getResultCallback().onScanSuccess(scanResult);
                                        QRActivity.this.delete(QRActivity.this.cropTempPath);
                                        QRActivity.this.finish();
                                        return;
                                    } catch (Exception e) {
                                        Toast.makeText(QRActivity.this.getApplicationContext(), "识别异常！", 0).show();
                                        QRActivity.this.closeProgressDialog();
                                        e.printStackTrace();
                                        return;
                                    }
                                }
                                QRActivity.this.closeProgressDialog();
                                ScanResult scanResult2 = new ScanResult();
                                scanResult2.setResult(decodeQRcodeByZxing);
                                scanResult2.setScanType("QRCODE");
                                QrManager.getInstance().getResultCallback().onScanSuccess(scanResult2);
                                QRActivity qRActivity = QRActivity.this;
                                qRActivity.delete(qRActivity.cropTempPath);
                                QRActivity.this.finish();
                                return;
                            }
                            QRActivity.this.closeProgressDialog();
                            ScanResult scanResult3 = new ScanResult();
                            scanResult3.setResult(str);
                            scanResult3.setScanType(BarCodeUtil.getScanTypeNameFromSymbolType(((Integer) decodeQRcodeDetail.second).intValue()));
                            QrManager.getInstance().getResultCallback().onScanSuccess(scanResult3);
                            qRActivity = QRActivity.this;
                            qRActivity.delete(qRActivity.cropTempPath);
                            QRActivity.this.finish();
                        }
                    });
                } catch (Exception e) {
                    QRActivity.this.handler.post(new -$$Lambda$QRActivity$3$iFgKMMlMoxig9l93OMloNmCndOw(this, e));
                }
            }

            public /* synthetic */ void lambda$run$0$QRActivity$3() {
                Toast.makeText(QRActivity.this.getApplicationContext(), "获取图片失败！", 0).show();
                QrManager.getInstance().getResultCallback().onFailure(new RuntimeException("imagePath is null"));
                QRActivity.this.closeProgressDialog();
            }

            public /* synthetic */ void lambda$run$1$QRActivity$3(Exception exception) {
                Toast.makeText(QRActivity.this.getApplicationContext(), "识别异常！", 0).show();
                QRActivity.this.closeProgressDialog();
                QrManager.getInstance().getResultCallback().onFailure(exception);
            }
        }).start();
    }

    public void cropPhoto(Uri uri) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file:///");
        stringBuilder.append(this.cropTempPath);
        this.uriCropFile = Uri.parse(stringBuilder.toString());
        Crop.of(uri, this.uriCropFile).asSquare().start(this);
    }

    private boolean delete(String str) {
        File file = new File(str);
        if (file.exists() == null || file.isFile() == null || file.delete() == null) {
            return false;
        }
        return true;
    }

    public TextView showProgressDialog() {
        Builder builder = new Builder(this, R.style.SDK_AlertDialogStyle);
        builder.setCancelable(false);
        View inflate = View.inflate(this, R.layout.web_sdk_dialog_loading, null);
        builder.setView(inflate);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.pb_loading);
        TextView textView = (TextView) inflate.findViewById(R.id.tv_hint);
        if (VERSION.SDK_INT >= 23) {
            progressBar.setIndeterminateTintList(getColorStateList(R.color.dialog_pro_color));
        }
        this.progressDialog = builder.create();
        this.progressDialog.show();
        return textView;
    }

    public void closeProgressDialog() {
        try {
            if (this.progressDialog != null) {
                this.progressDialog.dismiss();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.options.isFinger_zoom()) {
            int action = motionEvent.getAction() & 255;
            if (action != 2) {
                if (action == 5) {
                    this.oldDist = QRUtils.getInstance().getFingerSpacing(motionEvent);
                }
            } else if (motionEvent.getPointerCount() == 2) {
                float fingerSpacing = QRUtils.getInstance().getFingerSpacing(motionEvent);
                float f = this.oldDist;
                if (fingerSpacing > f) {
                    this.cp.handleZoom(true);
                } else if (fingerSpacing < f) {
                    this.cp.handleZoom(false);
                }
                this.oldDist = fingerSpacing;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }
}
