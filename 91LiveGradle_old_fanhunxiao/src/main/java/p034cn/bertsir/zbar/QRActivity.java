package p034cn.bertsir.zbar;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.media.SoundPool;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.support.annotation.RequiresApi;
import android.support.p002v4.util.Pair;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.gen.p060mh.webapp_extensions.R$color;
import com.gen.p060mh.webapp_extensions.R$id;
import com.gen.p060mh.webapp_extensions.R$layout;
import com.gen.p060mh.webapp_extensions.R$style;
import com.gyf.immersionbar.ImmersionBar;
import com.iceteck.silicompressorr.FileUtils;
import com.soundcloud.android.crop.Crop;
import java.io.File;
import p034cn.bertsir.zbar.QRActivity;
import p034cn.bertsir.zbar.format_control.BarCodeUtil;
import p034cn.bertsir.zbar.p035Qr.ScanResult;
import p034cn.bertsir.zbar.p035Qr.Symbol;
import p034cn.bertsir.zbar.utils.GetPathFromUri;
import p034cn.bertsir.zbar.utils.QRUtils;
import p034cn.bertsir.zbar.view.ScanView;
import p034cn.bertsir.zbar.view.VerticalSeekBar;

/* renamed from: cn.bertsir.zbar.QRActivity */
public class QRActivity extends Activity implements View.OnClickListener {
    static final int REQUEST_IMAGE_GET = 1;
    static final int REQUEST_PHOTO_CUT = 2;
    private static final String TAG = "QRActivity";

    /* renamed from: cp */
    private CameraPreview f747cp;
    private String cropTempPath = (Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + "cropQr.jpg");
    private FrameLayout fl_title;
    Handler handler;
    private ImageView iv_album;
    private ImageView iv_flash;
    private ImageView mo_scanner_back;
    private float oldDist = 1.0f;
    private QrConfig options;
    private AlertDialog progressDialog;
    private ScanCallback resultCallback = new ScanCallback() {
        /* class p034cn.bertsir.zbar.QRActivity.C08242 */

        @Override // p034cn.bertsir.zbar.ScanCallback
        public void onScanResult(ScanResult scanResult) {
            if (QRActivity.this.options.isPlay_sound()) {
                QRActivity.this.soundPool.play(1, 1.0f, 1.0f, 0, 0, 1.0f);
            }
            if (QRActivity.this.f747cp != null) {
                QRActivity.this.f747cp.setFlash(false);
            }
            QrManager.getInstance().getResultCallback().onScanSuccess(scanResult);
            if (!Symbol.looperScan) {
                QRActivity.this.finish();
            }
        }
    };
    private SoundPool soundPool;

    /* renamed from: sv */
    private ScanView f748sv;
    private TextView textDialog;
    private TextView tv_des;
    private TextView tv_title;
    private Uri uriCropFile;
    private VerticalSeekBar vsb_zoom;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ImmersionBar with = ImmersionBar.with(this);
        with.statusBarDarkFont(true, 0.2f);
        with.init();
        this.handler = new Handler(Looper.getMainLooper());
        this.options = (QrConfig) getIntent().getExtras().get(QrConfig.EXTRA_THIS_CONFIG);
        int screen_orientation = this.options.getSCREEN_ORIENTATION();
        if (screen_orientation != 1) {
            if (screen_orientation != 2) {
                if (screen_orientation != 3) {
                    setRequestedOrientation(1);
                } else {
                    setRequestedOrientation(4);
                }
            } else if (getResources().getConfiguration().orientation == 1) {
                setRequestedOrientation(0);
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
        setContentView(R$layout.activity_web_sdk_qr);
        initView();
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        CameraPreview cameraPreview = this.f747cp;
        if (cameraPreview != null) {
            cameraPreview.setScanCallback(this.resultCallback);
            this.f747cp.start();
        }
        this.f748sv.onResume();
    }

    public void onBackPressed() {
        super.onBackPressed();
        QrManager.getInstance().getResultCallback().onFailure(new Exception("user canceled"));
    }

    private void initView() {
        this.f747cp = (CameraPreview) findViewById(R$id.f1350cp);
        this.soundPool = new SoundPool(10, 1, 5);
        this.soundPool.load(this, QrConfig.getDing_path(), 1);
        this.f748sv = (ScanView) findViewById(R$id.f1352sv);
        this.f748sv.setType(this.options.getScan_view_type());
        this.f748sv.startScan();
        this.mo_scanner_back = (ImageView) findViewById(R$id.mo_scanner_back);
        this.mo_scanner_back.setOnClickListener(this);
        this.iv_flash = (ImageView) findViewById(R$id.iv_flash);
        this.iv_flash.setOnClickListener(this);
        this.iv_album = (ImageView) findViewById(R$id.iv_album);
        this.iv_album.setOnClickListener(this);
        this.tv_title = (TextView) findViewById(R$id.tv_title);
        this.fl_title = (FrameLayout) findViewById(R$id.fl_title);
        this.tv_des = (TextView) findViewById(R$id.tv_des);
        this.vsb_zoom = (VerticalSeekBar) findViewById(R$id.vsb_zoom);
        int i = 0;
        this.iv_album.setVisibility(this.options.isShow_light() ? 0 : 8);
        this.fl_title.setVisibility(this.options.isShow_title() ? 0 : 8);
        this.iv_flash.setVisibility(this.options.isShow_light() ? 0 : 8);
        this.iv_album.setVisibility(this.options.isShow_album() ? 0 : 8);
        this.tv_des.setVisibility(this.options.isShow_des() ? 0 : 8);
        VerticalSeekBar verticalSeekBar = this.vsb_zoom;
        if (!this.options.isShow_zoom()) {
            i = 8;
        }
        verticalSeekBar.setVisibility(i);
        this.tv_des.setText(this.options.getDes_text());
        this.tv_title.setText(this.options.getTitle_text());
        this.fl_title.setBackgroundColor(this.options.getTITLE_BACKGROUND_COLOR());
        this.tv_title.setTextColor(this.options.getTITLE_TEXT_COLOR());
        this.f748sv.setCornerColor(this.options.getCORNER_COLOR());
        this.f748sv.setLineSpeed(this.options.getLine_speed());
        this.f748sv.setLineColor(this.options.getLINE_COLOR());
        if (Build.VERSION.SDK_INT >= 16) {
            setSeekBarColor(this.vsb_zoom, this.options.getCORNER_COLOR());
        }
        this.vsb_zoom.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            /* class p034cn.bertsir.zbar.QRActivity.C08231 */

            public void onStartTrackingTouch(SeekBar seekBar) {
            }

            public void onStopTrackingTouch(SeekBar seekBar) {
            }

            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                QRActivity.this.f747cp.setZoom(((float) i) / 100.0f);
            }
        });
    }

    @RequiresApi(api = 16)
    public void setSeekBarColor(SeekBar seekBar, int i) {
        seekBar.getThumb().setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
        seekBar.getProgressDrawable().setColorFilter(i, PorterDuff.Mode.SRC_ATOP);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        CameraPreview cameraPreview = this.f747cp;
        if (cameraPreview != null) {
            cameraPreview.setFlash(false);
            this.f747cp.stop();
        }
        this.soundPool.release();
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        CameraPreview cameraPreview = this.f747cp;
        if (cameraPreview != null) {
            cameraPreview.stop();
        }
        this.f748sv.onPause();
    }

    private void fromAlbum() {
        if (QRUtils.getInstance().isMIUI()) {
            Intent intent = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            intent.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, FileUtils.MIME_TYPE_IMAGE);
            startActivityForResult(Intent.createChooser(intent, this.options.getOpen_album_text()), 1);
            return;
        }
        Intent intent2 = new Intent();
        if (Build.VERSION.SDK_INT < 19) {
            intent2.setAction("android.intent.action.GET_CONTENT");
            intent2.setType(FileUtils.MIME_TYPE_IMAGE);
        } else {
            intent2.setAction("android.intent.action.OPEN_DOCUMENT");
            intent2.addCategory("android.intent.category.OPENABLE");
            intent2.setType(FileUtils.MIME_TYPE_IMAGE);
        }
        startActivityForResult(Intent.createChooser(intent2, this.options.getOpen_album_text()), 1);
    }

    public void onClick(View view) {
        if (view.getId() == R$id.iv_album) {
            fromAlbum();
        } else if (view.getId() == R$id.iv_flash) {
            CameraPreview cameraPreview = this.f747cp;
            if (cameraPreview != null) {
                cameraPreview.setFlash();
            }
        } else if (view.getId() == R$id.mo_scanner_back) {
            QrManager.getInstance().getResultCallback().onFailure(new Exception("user canceled"));
            finish();
        }
    }

    /* access modifiers changed from: protected */
    public void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == -1) {
            if (i != 1) {
                if (i == 6709) {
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
        final String path = GetPathFromUri.getPath(this, uri);
        this.textDialog = showProgressDialog();
        this.textDialog.setText("请稍后...");
        new Thread(new Runnable() {
            /* class p034cn.bertsir.zbar.QRActivity.RunnableC08253 */

            public void run() {
                try {
                    if (TextUtils.isEmpty(path)) {
                        QRActivity.this.handler.post(new Runnable() {
                            /* class p034cn.bertsir.zbar.$$Lambda$QRActivity$3$lEzk5l5X8lglKwzBA_LVoROOcSw */

                            public final void run() {
                                QRActivity.RunnableC08253.this.lambda$run$0$QRActivity$3();
                            }
                        });
                        return;
                    }
                    final Pair<String, Integer> decodeQRcodeDetail = QRUtils.getInstance().decodeQRcodeDetail(path);
                    final F f = decodeQRcodeDetail.first;
                    QRActivity.this.runOnUiThread(new Runnable() {
                        /* class p034cn.bertsir.zbar.QRActivity.RunnableC08253.RunnableC08261 */

                        public void run() {
                            if (!TextUtils.isEmpty(f)) {
                                QRActivity.this.closeProgressDialog();
                                ScanResult scanResult = new ScanResult();
                                scanResult.setResult(f);
                                scanResult.setScanType(BarCodeUtil.getScanTypeNameFromSymbolType(decodeQRcodeDetail.second.intValue()));
                                QrManager.getInstance().getResultCallback().onScanSuccess(scanResult);
                                QRActivity qRActivity = QRActivity.this;
                                qRActivity.delete(qRActivity.cropTempPath);
                                QRActivity.this.finish();
                                return;
                            }
                            String decodeQRcodeByZxing = QRUtils.getInstance().decodeQRcodeByZxing(path);
                            if (!TextUtils.isEmpty(decodeQRcodeByZxing)) {
                                QRActivity.this.closeProgressDialog();
                                ScanResult scanResult2 = new ScanResult();
                                scanResult2.setResult(decodeQRcodeByZxing);
                                scanResult2.setScanType("QRCODE");
                                QrManager.getInstance().getResultCallback().onScanSuccess(scanResult2);
                                QRActivity qRActivity2 = QRActivity.this;
                                qRActivity2.delete(qRActivity2.cropTempPath);
                                QRActivity.this.finish();
                                return;
                            }
                            try {
                                Pair<String, Integer> decodeBarcodeDetail = QRUtils.getInstance().decodeBarcodeDetail(path);
                                F f = decodeBarcodeDetail.first;
                                if (!TextUtils.isEmpty(f)) {
                                    QRActivity.this.closeProgressDialog();
                                    ScanResult scanResult3 = new ScanResult();
                                    scanResult3.setResult(f);
                                    scanResult3.setScanType(BarCodeUtil.getScanTypeNameFromSymbolType(decodeBarcodeDetail.second.intValue()));
                                    QrManager.getInstance().getResultCallback().onScanSuccess(scanResult3);
                                    QRActivity.this.delete(QRActivity.this.cropTempPath);
                                    QRActivity.this.finish();
                                    return;
                                }
                                Toast.makeText(QRActivity.this.getApplicationContext(), "识别失败！", 0).show();
                                QRActivity.this.closeProgressDialog();
                            } catch (Exception e) {
                                Toast.makeText(QRActivity.this.getApplicationContext(), "识别异常！", 0).show();
                                QRActivity.this.closeProgressDialog();
                                e.printStackTrace();
                            }
                        }
                    });
                } catch (Exception e) {
                    QRActivity.this.handler.post(new Runnable(e) {
                        /* class p034cn.bertsir.zbar.$$Lambda$QRActivity$3$iFgKMMlMoxig9l93OMloNmCndOw */
                        private final /* synthetic */ Exception f$1;

                        {
                            this.f$1 = r2;
                        }

                        public final void run() {
                            QRActivity.RunnableC08253.this.lambda$run$1$QRActivity$3(this.f$1);
                        }
                    });
                }
            }

            public /* synthetic */ void lambda$run$0$QRActivity$3() {
                Toast.makeText(QRActivity.this.getApplicationContext(), "获取图片失败！", 0).show();
                QrManager.getInstance().getResultCallback().onFailure(new RuntimeException("imagePath is null"));
                QRActivity.this.closeProgressDialog();
            }

            public /* synthetic */ void lambda$run$1$QRActivity$3(Exception exc) {
                Toast.makeText(QRActivity.this.getApplicationContext(), "识别异常！", 0).show();
                QRActivity.this.closeProgressDialog();
                QrManager.getInstance().getResultCallback().onFailure(exc);
            }
        }).start();
    }

    public void cropPhoto(Uri uri) {
        this.uriCropFile = Uri.parse("file:///" + this.cropTempPath);
        Crop of = Crop.m2181of(uri, this.uriCropFile);
        of.asSquare();
        of.start(this);
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    private boolean delete(String str) {
        File file = new File(str);
        if (!file.exists() || !file.isFile() || !file.delete()) {
            return false;
        }
        return true;
    }

    public TextView showProgressDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this, R$style.SDK_AlertDialogStyle);
        builder.setCancelable(false);
        View inflate = View.inflate(this, R$layout.web_sdk_dialog_loading, null);
        builder.setView(inflate);
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R$id.pb_loading);
        TextView textView = (TextView) inflate.findViewById(R$id.tv_hint);
        if (Build.VERSION.SDK_INT >= 23) {
            progressBar.setIndeterminateTintList(getColorStateList(R$color.dialog_pro_color));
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
                    this.f747cp.handleZoom(true);
                } else if (fingerSpacing < f) {
                    this.f747cp.handleZoom(false);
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
