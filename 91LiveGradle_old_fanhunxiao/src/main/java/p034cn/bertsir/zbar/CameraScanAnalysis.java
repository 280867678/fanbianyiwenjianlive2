package p034cn.bertsir.zbar;

import android.content.Context;
import android.hardware.Camera;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.DecodeHintType;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.NotFoundException;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.Result;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.datamatrix.detector.Detector;
import com.google.zxing.qrcode.QRCodeReader;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import p034cn.bertsir.zbar.format_control.BarCodeUtil;
import p034cn.bertsir.zbar.format_control.BarcodeFormat;
import p034cn.bertsir.zbar.format_control.BarcodeType;
import p034cn.bertsir.zbar.p035Qr.Image;
import p034cn.bertsir.zbar.p035Qr.ImageScanner;
import p034cn.bertsir.zbar.p035Qr.ScanResult;
import p034cn.bertsir.zbar.p035Qr.Symbol;
import p034cn.bertsir.zbar.utils.QRUtils;

/* renamed from: cn.bertsir.zbar.CameraScanAnalysis */
class CameraScanAnalysis implements Camera.PreviewCallback {
    private static final String TAG = "CameraScanAnalysis";
    private boolean allowAnalysis = true;
    private Image barcode;
    private Camera camera;
    private Context context;
    private int cropHeight;
    private int cropWidth;
    private byte[] data;
    private ExecutorService executorService = Executors.newSingleThreadExecutor();
    private long lastResultTime = 0;
    private Runnable mAnalysisTask = new Runnable() {
        /* class p034cn.bertsir.zbar.CameraScanAnalysis.RunnableC08222 */

        public void run() {
            if (Symbol.is_auto_zoom && Symbol.scanType == BarcodeType.QRCODE && QRUtils.getInstance().isScreenOriatationPortrait(CameraScanAnalysis.this.context)) {
                if (Symbol.cropX != 0 && Symbol.cropY != 0 && CameraScanAnalysis.this.cropWidth != 0 && CameraScanAnalysis.this.cropHeight != 0) {
                    try {
                        ResultPoint[] points = new Detector(new BinaryBitmap(new HybridBinarizer(new PlanarYUVLuminanceSource(CameraScanAnalysis.this.data, CameraScanAnalysis.this.size.width, CameraScanAnalysis.this.size.height, Symbol.cropX, Symbol.cropY, CameraScanAnalysis.this.cropWidth, CameraScanAnalysis.this.cropHeight, true))).getBlackMatrix()).detect().getPoints();
                        float x = points[0].getX();
                        float y = points[0].getY();
                        float x2 = points[1].getX();
                        float f = x - x2;
                        float y2 = y - points[1].getY();
                        int sqrt = (int) Math.sqrt((double) ((Math.abs(f) * Math.abs(f)) + (Math.abs(y2) * Math.abs(y2))));
                        if (sqrt < CameraScanAnalysis.this.cropWidth / 4 && sqrt > 10) {
                            CameraScanAnalysis.this.cameraZoom(CameraScanAnalysis.this.camera);
                        }
                    } catch (NotFoundException e) {
                        e.printStackTrace();
                    }
                } else {
                    return;
                }
            }
            String str = null;
            int i = -1;
            if (CameraScanAnalysis.this.mImageScanner.scanImage(CameraScanAnalysis.this.barcode) != 0) {
                Iterator<Symbol> it = CameraScanAnalysis.this.mImageScanner.getResults().iterator();
                while (it.hasNext()) {
                    Symbol next = it.next();
                    String data = next.getData();
                    i = next.getType();
                    str = data;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                ScanResult scanResult = new ScanResult();
                scanResult.setResult(str);
                scanResult.setScanType(BarCodeUtil.getScanTypeNameFromSymbolType(i));
                Message obtainMessage = CameraScanAnalysis.this.mHandler.obtainMessage();
                obtainMessage.obj = scanResult;
                obtainMessage.sendToTarget();
                CameraScanAnalysis.this.lastResultTime = System.currentTimeMillis();
                if (Symbol.looperScan) {
                    CameraScanAnalysis.this.allowAnalysis = true;
                }
            } else if (Symbol.doubleEngine) {
                CameraScanAnalysis cameraScanAnalysis = CameraScanAnalysis.this;
                cameraScanAnalysis.decode(cameraScanAnalysis.data, CameraScanAnalysis.this.size.width, CameraScanAnalysis.this.size.height);
            } else {
                CameraScanAnalysis.this.allowAnalysis = true;
            }
        }
    };
    private ScanCallback mCallback;
    private Handler mHandler;
    private ImageScanner mImageScanner;
    private MultiFormatReader multiFormatReader = new MultiFormatReader();
    private Camera.Size size;

    CameraScanAnalysis(Context context2) {
        this.context = context2;
        this.mImageScanner = new ImageScanner();
        if (Symbol.scanType == BarcodeType.ALL) {
            this.mImageScanner.setConfig(0, 0, 0);
            this.mImageScanner.setConfig(64, 0, 1);
            this.mImageScanner.setConfig(128, 0, 1);
            this.mImageScanner.setConfig(39, 0, 1);
            this.mImageScanner.setConfig(13, 0, 1);
            this.mImageScanner.setConfig(8, 0, 1);
            this.mImageScanner.setConfig(12, 0, 1);
            this.mImageScanner.setConfig(9, 0, 1);
            this.mImageScanner.setConfig(9, 0, 1);
        } else {
            this.mImageScanner.setConfig(0, 0, 0);
            for (BarcodeFormat barcodeFormat : getFormats()) {
                this.mImageScanner.setConfig(barcodeFormat.getId(), 0, 1);
            }
        }
        this.mHandler = new Handler(Looper.getMainLooper()) {
            /* class p034cn.bertsir.zbar.CameraScanAnalysis.HandlerC08211 */

            public void handleMessage(Message message) {
                if (CameraScanAnalysis.this.mCallback != null) {
                    CameraScanAnalysis.this.mCallback.onScanResult((ScanResult) message.obj);
                }
            }
        };
    }

    private Collection<BarcodeFormat> getFormats() {
        if (Symbol.scanType == BarcodeType.BARCODE) {
            return BarcodeFormat.ONE_DIMENSION_FORMAT_LIST;
        }
        if (Symbol.scanType == BarcodeType.QRCODE) {
            return BarcodeFormat.TWO_DIMENSION_FORMAT_LIST;
        }
        if (Symbol.scanType == BarcodeType.ONLY_QR_CODE) {
            return Collections.singletonList(BarcodeFormat.QRCODE);
        }
        if (Symbol.scanType == BarcodeType.ONLY_CODE_128) {
            return Collections.singletonList(BarcodeFormat.CODE128);
        }
        if (Symbol.scanType == BarcodeType.ONLY_EAN_13) {
            return Collections.singletonList(BarcodeFormat.EAN13);
        }
        if (Symbol.scanType == BarcodeType.HIGH_FREQUENCY) {
            return BarcodeFormat.HIGH_FREQUENCY_FORMAT_LIST;
        }
        if (Symbol.scanType == BarcodeType.CUSTOM) {
            return Symbol.scanFormat;
        }
        return BarcodeFormat.ALL_FORMAT_LIST;
    }

    /* access modifiers changed from: package-private */
    public void setScanCallback(ScanCallback scanCallback) {
        this.mCallback = scanCallback;
    }

    /* access modifiers changed from: package-private */
    public void onStop() {
        this.allowAnalysis = false;
    }

    /* access modifiers changed from: package-private */
    public void onStart() {
        this.allowAnalysis = true;
    }

    public void onPreviewFrame(byte[] bArr, Camera camera2) {
        if (this.allowAnalysis) {
            this.allowAnalysis = false;
            this.data = bArr;
            this.camera = camera2;
            this.size = camera2.getParameters().getPreviewSize();
            Camera.Size size2 = this.size;
            this.barcode = new Image(size2.width, size2.height, "Y800");
            this.barcode.setData(bArr);
            if (Symbol.is_only_scan_center) {
                Camera.Size size3 = this.size;
                int i = size3.height;
                this.cropWidth = (int) (((float) Symbol.cropWidth) * (((float) i) / ((float) Symbol.screenWidth)));
                int i2 = size3.width;
                this.cropHeight = (int) (((float) Symbol.cropHeight) * (((float) i2) / ((float) Symbol.screenHeight)));
                int i3 = this.cropHeight;
                Symbol.cropX = (i2 / 2) - (i3 / 2);
                int i4 = this.cropWidth;
                Symbol.cropY = (i / 2) - (i4 / 2);
                this.barcode.setCrop(Symbol.cropX, Symbol.cropY, i3, i4);
            }
            if (!Symbol.looperScan || System.currentTimeMillis() - this.lastResultTime >= ((long) Symbol.looperWaitTime)) {
                this.executorService.execute(this.mAnalysisTask);
            } else {
                this.allowAnalysis = true;
            }
        }
    }

    public void cameraZoom(Camera camera2) {
        if (camera2 != null) {
            Camera.Parameters parameters = camera2.getParameters();
            if (parameters.isZoomSupported() && parameters.getMaxZoom() != 0 && parameters.getZoom() + 10 <= parameters.getMaxZoom()) {
                parameters.setZoom(parameters.getZoom() + 10);
                camera2.setParameters(parameters);
            }
        }
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0096, code lost:
        r12 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:?, code lost:
        r11.allowAnalysis = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00a0, code lost:
        r11.multiFormatReader.reset();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a5, code lost:
        throw r12;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0098 */
    private void decode(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[bArr.length];
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i; i4++) {
                bArr2[(((i4 * i2) + i2) - i3) - 1] = bArr[(i3 * i) + i4];
            }
        }
        PlanarYUVLuminanceSource planarYUVLuminanceSource = new PlanarYUVLuminanceSource(bArr2, i2, i, 0, 0, i2, i, true);
        Hashtable hashtable = new Hashtable();
        hashtable.put(DecodeHintType.CHARACTER_SET, EncryptUtil.CHARSET);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new QRCodeReader());
        hashtable.put(DecodeHintType.POSSIBLE_FORMATS, arrayList);
        this.multiFormatReader.setHints(hashtable);
        Result decodeWithState = this.multiFormatReader.decodeWithState(new BinaryBitmap(new HybridBinarizer(planarYUVLuminanceSource)));
        String result = decodeWithState.toString();
        com.google.zxing.BarcodeFormat barcodeFormat = decodeWithState.getBarcodeFormat();
        if (!TextUtils.isEmpty(result)) {
            ScanResult scanResult = new ScanResult();
            scanResult.setResult(result);
            scanResult.setScanType(BarCodeUtil.getScanTypeNameFromZXingBarCodeFormat(barcodeFormat));
            Message obtainMessage = this.mHandler.obtainMessage();
            obtainMessage.obj = scanResult;
            obtainMessage.sendToTarget();
            this.lastResultTime = System.currentTimeMillis();
            if (Symbol.looperScan) {
                this.allowAnalysis = true;
            }
        } else {
            this.allowAnalysis = true;
        }
        this.multiFormatReader.reset();
    }
}
