package cn.bertsir.zbar;

import android.content.Context;
import android.hardware.Camera;
import android.hardware.Camera.Parameters;
import android.hardware.Camera.PreviewCallback;
import android.hardware.Camera.Size;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.bertsir.zbar.Qr.Image;
import cn.bertsir.zbar.Qr.ImageScanner;
import cn.bertsir.zbar.Qr.ScanResult;
import cn.bertsir.zbar.Qr.Symbol;
import cn.bertsir.zbar.format_control.BarCodeUtil;
import cn.bertsir.zbar.format_control.BarcodeFormat;
import cn.bertsir.zbar.format_control.BarcodeType;
import cn.bertsir.zbar.utils.QRUtils;
import com.google.zxing.BinaryBitmap;
import com.google.zxing.MultiFormatReader;
import com.google.zxing.PlanarYUVLuminanceSource;
import com.google.zxing.ResultPoint;
import com.google.zxing.common.HybridBinarizer;
import com.google.zxing.datamatrix.detector.Detector;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

class CameraScanAnalysis implements PreviewCallback {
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
        public void run() {
            if (Symbol.is_auto_zoom && Symbol.scanType == BarcodeType.QRCODE && QRUtils.getInstance().isScreenOriatationPortrait(CameraScanAnalysis.this.context)) {
                if (!(Symbol.cropX == 0 || Symbol.cropY == 0 || CameraScanAnalysis.this.cropWidth == 0)) {
                    if (CameraScanAnalysis.this.cropHeight != 0) {
                        try {
                            ResultPoint[] points = new Detector(new BinaryBitmap(new HybridBinarizer(new PlanarYUVLuminanceSource(CameraScanAnalysis.this.data, CameraScanAnalysis.this.size.width, CameraScanAnalysis.this.size.height, Symbol.cropX, Symbol.cropY, CameraScanAnalysis.this.cropWidth, CameraScanAnalysis.this.cropHeight, true))).getBlackMatrix()).detect().getPoints();
                            float x = points[0].getX();
                            float y = points[0].getY();
                            float x2 = points[1].getX();
                            x -= x2;
                            y -= points[1].getY();
                            int sqrt = (int) Math.sqrt((double) ((Math.abs(x) * Math.abs(x)) + (Math.abs(y) * Math.abs(y))));
                            if (sqrt < CameraScanAnalysis.this.cropWidth / 4 && sqrt > 10) {
                                CameraScanAnalysis.this.cameraZoom(CameraScanAnalysis.this.camera);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
                return;
            }
            Object obj = null;
            int i = -1;
            if (CameraScanAnalysis.this.mImageScanner.scanImage(CameraScanAnalysis.this.barcode) != 0) {
                Iterator it = CameraScanAnalysis.this.mImageScanner.getResults().iterator();
                while (it.hasNext()) {
                    Symbol symbol = (Symbol) it.next();
                    String data = symbol.getData();
                    i = symbol.getType();
                    String str = data;
                }
            }
            if (!TextUtils.isEmpty(obj)) {
                ScanResult scanResult = new ScanResult();
                scanResult.setResult(obj);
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
    private Size size;

    CameraScanAnalysis(Context context) {
        this.context = context;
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
            for (BarcodeFormat id : getFormats()) {
                this.mImageScanner.setConfig(id.getId(), 0, 1);
            }
        }
        this.mHandler = new Handler(Looper.getMainLooper()) {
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

    void setScanCallback(ScanCallback scanCallback) {
        this.mCallback = scanCallback;
    }

    void onStop() {
        this.allowAnalysis = false;
    }

    void onStart() {
        this.allowAnalysis = true;
    }

    public void onPreviewFrame(byte[] bArr, Camera camera) {
        if (this.allowAnalysis) {
            this.allowAnalysis = false;
            this.data = bArr;
            this.camera = camera;
            this.size = camera.getParameters().getPreviewSize();
            Size size = this.size;
            this.barcode = new Image(size.width, size.height, "Y800");
            this.barcode.setData(bArr);
            if (Symbol.is_only_scan_center != null) {
                bArr = (float) Symbol.cropWidth;
                camera = this.size;
                int i = camera.height;
                this.cropWidth = (int) (bArr * (((float) i) / ((float) Symbol.screenWidth)));
                bArr = (float) Symbol.cropHeight;
                camera = camera.width;
                this.cropHeight = (int) (bArr * (((float) camera) / ((float) Symbol.screenHeight)));
                camera /= 2;
                bArr = this.cropHeight;
                Symbol.cropX = camera - (bArr / 2);
                i /= 2;
                camera = this.cropWidth;
                Symbol.cropY = i - (camera / 2);
                this.barcode.setCrop(Symbol.cropX, Symbol.cropY, bArr, camera);
            }
            if (Symbol.looperScan == null || System.currentTimeMillis() - this.lastResultTime >= ((long) Symbol.looperWaitTime)) {
                this.executorService.execute(this.mAnalysisTask);
            } else {
                this.allowAnalysis = 1;
            }
        }
    }

    public void cameraZoom(Camera camera) {
        if (camera != null) {
            Parameters parameters = camera.getParameters();
            if (parameters.isZoomSupported() && parameters.getMaxZoom() != 0 && parameters.getZoom() + 10 <= parameters.getMaxZoom()) {
                parameters.setZoom(parameters.getZoom() + 10);
                camera.setParameters(parameters);
            }
        }
    }

    private void decode(byte[] r12, int r13, int r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r11 = this;
        r0 = r12.length;
        r2 = new byte[r0];
        r0 = 0;
        r1 = 0;
    L_0x0005:
        r10 = 1;
        if (r1 >= r14) goto L_0x001d;
    L_0x0008:
        r3 = 0;
    L_0x0009:
        if (r3 >= r13) goto L_0x001a;
    L_0x000b:
        r4 = r3 * r14;
        r4 = r4 + r14;
        r4 = r4 - r1;
        r4 = r4 - r10;
        r5 = r1 * r13;
        r5 = r5 + r3;
        r5 = r12[r5];
        r2[r4] = r5;
        r3 = r3 + 1;
        goto L_0x0009;
    L_0x001a:
        r1 = r1 + 1;
        goto L_0x0005;
    L_0x001d:
        r12 = new com.google.zxing.PlanarYUVLuminanceSource;
        r5 = 0;
        r6 = 0;
        r9 = 1;
        r1 = r12;
        r3 = r14;
        r4 = r13;
        r7 = r14;
        r8 = r13;
        r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9);
        r13 = new java.util.Hashtable;
        r13.<init>();
        r14 = com.google.zxing.DecodeHintType.CHARACTER_SET;
        r0 = "utf-8";
        r13.put(r14, r0);
        r14 = new java.util.ArrayList;
        r14.<init>();
        r0 = new com.google.zxing.qrcode.QRCodeReader;
        r0.<init>();
        r14.add(r0);
        r0 = com.google.zxing.DecodeHintType.POSSIBLE_FORMATS;
        r13.put(r0, r14);
        r14 = r11.multiFormatReader;
        r14.setHints(r13);
        r13 = new com.google.zxing.BinaryBitmap;
        r14 = new com.google.zxing.common.HybridBinarizer;
        r14.<init>(r12);
        r13.<init>(r14);
        r12 = r11.multiFormatReader;	 Catch:{ ReaderException -> 0x0097 }
        r12 = r12.decodeWithState(r13);	 Catch:{ ReaderException -> 0x0097 }
        r13 = r12.toString();	 Catch:{ ReaderException -> 0x0097 }
        r12 = r12.getBarcodeFormat();	 Catch:{ ReaderException -> 0x0097 }
        r14 = android.text.TextUtils.isEmpty(r13);	 Catch:{ ReaderException -> 0x0097 }
        if (r14 != 0) goto L_0x0092;	 Catch:{ ReaderException -> 0x0097 }
    L_0x006b:
        r14 = new cn.bertsir.zbar.Qr.ScanResult;	 Catch:{ ReaderException -> 0x0097 }
        r14.<init>();	 Catch:{ ReaderException -> 0x0097 }
        r14.setResult(r13);	 Catch:{ ReaderException -> 0x0097 }
        r12 = cn.bertsir.zbar.format_control.BarCodeUtil.getScanTypeNameFromZXingBarCodeFormat(r12);	 Catch:{ ReaderException -> 0x0097 }
        r14.setScanType(r12);	 Catch:{ ReaderException -> 0x0097 }
        r12 = r11.mHandler;	 Catch:{ ReaderException -> 0x0097 }
        r12 = r12.obtainMessage();	 Catch:{ ReaderException -> 0x0097 }
        r12.obj = r14;	 Catch:{ ReaderException -> 0x0097 }
        r12.sendToTarget();	 Catch:{ ReaderException -> 0x0097 }
        r12 = java.lang.System.currentTimeMillis();	 Catch:{ ReaderException -> 0x0097 }
        r11.lastResultTime = r12;	 Catch:{ ReaderException -> 0x0097 }
        r12 = cn.bertsir.zbar.Qr.Symbol.looperScan;	 Catch:{ ReaderException -> 0x0097 }
        if (r12 == 0) goto L_0x0099;	 Catch:{ ReaderException -> 0x0097 }
    L_0x008f:
        r11.allowAnalysis = r10;	 Catch:{ ReaderException -> 0x0097 }
        goto L_0x0099;	 Catch:{ ReaderException -> 0x0097 }
    L_0x0092:
        r11.allowAnalysis = r10;	 Catch:{ ReaderException -> 0x0097 }
        goto L_0x0099;
    L_0x0095:
        r12 = move-exception;
        goto L_0x009f;
    L_0x0097:
        r11.allowAnalysis = r10;	 Catch:{ all -> 0x0095 }
    L_0x0099:
        r12 = r11.multiFormatReader;
        r12.reset();
        return;
    L_0x009f:
        r13 = r11.multiFormatReader;
        r13.reset();
        goto L_0x00a6;
    L_0x00a5:
        throw r12;
    L_0x00a6:
        goto L_0x00a5;
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.bertsir.zbar.CameraScanAnalysis.decode(byte[], int, int):void");
    }
}
