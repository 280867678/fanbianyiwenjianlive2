package com.seven.movie.share.mvp.model.api.service;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.common.use.util.FileUtils;
import com.common.use.util.ImageUtils;
import com.common.use.util.StringUtils;
import com.jess.arms.http.imageloader.glide.GlideApp;
import com.jess.arms.http.imageloader.glide.GlideRequest;
import com.seven.movie.commonres.cache.CacheManager;
import com.seven.movie.commonres.image.HImageConfig;
import com.seven.movie.commonres.utils.QRCode;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.share.mvp.model.entity.CanvasLocal;
import com.seven.movie.share.mvp.model.entity.QQrcode;

/* loaded from: classes3.dex */
public class QrcodeCtl {
    private static final String FILE_KEY_IMG_URL = "file_key_img_url";
    private static final String FILE_KEY_INVITATION_CODE = "file_key_invitation_code";
    private static final String FILE_NAME_QRCODE = "qrcode_self.png";
    private int canvasHeight;
    private int canvasWidth;
    private Bitmap mBitmap;
    private BizCallback<String> mBizCallback;
    private Canvas mCanvas;
    private Context mContext;
    private QQrcode mQQrcode;
    private String qrcodeFilePath;
    private String shareShortUrl;

    public QrcodeCtl(Context context, BizCallback<String> bizCallback) {
        this.mContext = context;
        this.mBizCallback = bizCallback;
        init();
    }

    private void init() {
        String imgTempPath = CacheManager.getInstance().getImgTempPath();
        FileUtils.createOrExistsDir(imgTempPath);
        this.qrcodeFilePath = imgTempPath + FILE_NAME_QRCODE;
    }

    public void createShareImg(QQrcode qQrcode, String str) {
        this.mQQrcode = qQrcode;
        this.shareShortUrl = str;
        loadShareImg();
    }

    public void fetchCacheQrcode() {
        if (this.mBizCallback != null) {
            if (FileUtils.isFileExists(this.qrcodeFilePath)) {
                this.mBizCallback.onSuccess(this.qrcodeFilePath);
            } else {
                this.mBizCallback.onError(10);
            }
        }
    }

    private boolean checkCacheQrcode(String str) {
        BizCallback<String> bizCallback;
        String commonCache = SessionManager.getDefault().getCommonCache(FILE_KEY_IMG_URL);
        String commonCache2 = SessionManager.getDefault().getCommonCache(FILE_KEY_INVITATION_CODE);
        String invitationCode = getInvitationCode();
        if (!StringUtils.equalsIgnoreCase(str, commonCache) || !FileUtils.isFileExists(this.qrcodeFilePath) || !StringUtils.equalsIgnoreCase(commonCache2, invitationCode) || (bizCallback = this.mBizCallback) == null) {
            return false;
        }
        bizCallback.onSuccess(this.qrcodeFilePath);
        return true;
    }

    private void loadShareImg() {
        final String backgroundImg = this.mQQrcode.getBackgroundImg();
        GlideApp.with(this.mContext).asBitmap().load(new HImageConfig(this.mContext).getImgUrl(backgroundImg)).into((GlideRequest<Bitmap>) new CustomTarget<Bitmap>() { // from class: com.seven.movie.share.mvp.model.api.service.QrcodeCtl.1
            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(@NonNull Object obj, @Nullable Transition transition) {
                onResourceReady((Bitmap) obj, (Transition<? super Bitmap>) transition);
            }

            public void onResourceReady(@NonNull Bitmap bitmap, @Nullable Transition<? super Bitmap> transition) {
                SessionManager.getDefault().putCommonCache(QrcodeCtl.FILE_KEY_IMG_URL, backgroundImg);
                QrcodeCtl.this.drawQrcodeImg(bitmap);
            }

            @Override // com.bumptech.glide.request.target.Target
            public void onLoadCleared(@Nullable Drawable drawable) {
                QrcodeCtl.this.fetchCacheQrcode();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void drawQrcodeImg(Bitmap bitmap) {
        this.canvasWidth = bitmap.getWidth();
        this.canvasHeight = bitmap.getHeight();
        Paint paint = new Paint(1);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        Rect rect = new Rect(0, 0, this.canvasWidth, this.canvasHeight);
        Rect rect2 = new Rect(0, 0, this.canvasWidth, this.canvasHeight);
        this.mBitmap = Bitmap.createBitmap(this.canvasWidth, this.canvasHeight, bitmap.getConfig());
        this.mCanvas = new Canvas(this.mBitmap);
        this.mCanvas.drawBitmap(bitmap, rect, rect2, paint);
        drawInvitationCode();
        drawQrcode();
        drawAwardText();
        drawSiteText();
        saveQrcodeImg();
    }

    private void drawInvitationCode() {
        new CanvasLocal(this.mQQrcode.getInvitationCoordinate(), this.canvasWidth, this.canvasHeight).drawTxt(this.mCanvas, getInvitationCode(), this.mQQrcode.getInvitationFontColor(), this.mQQrcode.getInvitationFontSize());
    }

    private void drawQrcode() {
        CanvasLocal canvasLocal = new CanvasLocal(this.mQQrcode.getQrCoordinate());
        Bitmap createQRWhiteBgCode = QRCode.createQRWhiteBgCode(this.shareShortUrl, this.mQQrcode.getQrWidthHigh());
        int i = canvasLocal.f2745x;
        if (i == -1) {
            int width = createQRWhiteBgCode.getWidth();
            createQRWhiteBgCode.getHeight();
            i = (this.canvasWidth / 2) - (width / 2);
        }
        this.mCanvas.drawBitmap(createQRWhiteBgCode, i, canvasLocal.f2746y, (Paint) null);
    }

    private void drawAwardText() {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        StringBuffer stringBuffer = new StringBuffer();
        CanvasLocal canvasLocal = new CanvasLocal(this.mQQrcode.getAwardTextCoordinate(), this.canvasWidth, this.canvasHeight);
        if (SessionManager.getDefault().isMoneyVipPermissions()) {
            if (sessionBrand.getNonVipDays() != 0) {
                stringBuffer.append("注册填写我的邀请码将送");
                stringBuffer.append(sessionBrand.getNonVipDays());
                stringBuffer.append("天VIP");
                canvasLocal.drawMultiLineTxt(this.mCanvas, stringBuffer.toString(), this.mQQrcode.getAwardTextFontColor(), this.mQQrcode.getAwardTextFontSize(), 1);
            }
            if (sessionBrand.getVipDays() != 0) {
                stringBuffer.delete(0, stringBuffer.length());
                stringBuffer.append("(");
                stringBuffer.append(sessionUser.getShareExprireTime());
                stringBuffer.append("前注册再送");
                stringBuffer.append(sessionBrand.getVipDays());
                stringBuffer.append("天VIP)");
                canvasLocal.drawMultiLineTxt(this.mCanvas, stringBuffer.toString(), this.mQQrcode.getAwardTextFontColor(), this.mQQrcode.getAwardTextFontSize(), 2);
            }
        } else if (SessionManager.getDefault().isPromotion()) {
            if (sessionBrand.getTotalDays() != 0) {
                stringBuffer.append("注册填写我的邀请码将送");
                stringBuffer.append(sessionBrand.getTotalDays());
                stringBuffer.append("天VIP");
                canvasLocal.drawMultiLineTxt(this.mCanvas, stringBuffer.toString(), this.mQQrcode.getAwardTextFontColor(), this.mQQrcode.getAwardTextFontSize(), 1);
            }
        } else if (sessionBrand.getNonVipDays() != 0) {
            stringBuffer.append("注册填写我的邀请码将送");
            stringBuffer.append(sessionBrand.getNonVipDays());
            stringBuffer.append("天VIP");
            canvasLocal.drawMultiLineTxt(this.mCanvas, stringBuffer.toString(), this.mQQrcode.getAwardTextFontColor(), this.mQQrcode.getAwardTextFontSize(), 1);
        }
    }

    private void drawSiteText() {
        new CanvasLocal(this.mQQrcode.getSiteCoordinate(), this.canvasWidth, this.canvasHeight).drawTxt(this.mCanvas, "官网 " + SessionManager.getDefault().getSessionBrand().getH5Url(), this.mQQrcode.getSiteFontColor(), this.mQQrcode.getSiteFontSize());
    }

    private void saveQrcodeImg() {
        if (FileUtils.isFileExists(this.qrcodeFilePath)) {
            FileUtils.delete(this.qrcodeFilePath);
        }
        ImageUtils.save(this.mBitmap, this.qrcodeFilePath, Bitmap.CompressFormat.PNG);
        SessionManager.getDefault().putCommonCache(FILE_KEY_INVITATION_CODE, getInvitationCode());
        BizCallback<String> bizCallback = this.mBizCallback;
        if (bizCallback != null) {
            bizCallback.onSuccess(this.qrcodeFilePath);
        }
    }

    private String getInvitationCode() {
        String invitationCode = SessionManager.getDefault().getInvitationCode();
        return "邀请码 " + invitationCode;
    }
}
