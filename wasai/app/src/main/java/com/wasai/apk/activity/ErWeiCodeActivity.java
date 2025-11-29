package com.wasai.apk.activity;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Point;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.BindView;
import butterknife.OnClick;
import com.tencent.p409mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.p409mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.p409mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.bean.ErWeiBean;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p429d.ImageLoadHelper;
import com.wasai.apk.p429d.ShareUrlHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.DevicesUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.wasai.apk.p436j.ZXingUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.apache.mina.proxy.handlers.http.ntlm.NTLMConstants;

/* loaded from: classes2.dex */
public class ErWeiCodeActivity extends BaseActivity {
    @BindView
    ImageView mCodeIv;
    @BindView
    FrameLayout mContentFl;
    @BindView
    ImageView mContentIv;
    private String mShareUrl;
    private Tencent mTencent;
    private IWXAPI mWxApi;
    MediaScannerConnection scanner;

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_er_wei_code_layout);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        setTitle(R.string.my_code);
        setRightText(R.string.share_now);
        this.mTencent = Tencent.createInstance("1110707237", getApplicationContext());
        this.mWxApi = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.mWxApi.registerApp("wxa54709efb00a052d");
        initShare();
    }

    private void initShare() {
        String i = SharedPreferenceHelper.m4323i(getApplicationContext());
        String j = SharedPreferenceHelper.m4321j(getApplicationContext());
        if (!TextUtils.isEmpty(i) && !TextUtils.isEmpty(j)) {
            this.mShareUrl = i;
            createCode(this.mShareUrl);
            ImageLoadHelper.m4396a(this, j, this.mContentIv);
        }
        getShareUrl();
    }

    private void getShareUrl() {
        ShareUrlHelper.m4360a(new OnCommonListener<ErWeiBean>() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.1
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public void mo3663a(ErWeiBean erWeiBean) {
                if (!ErWeiCodeActivity.this.isFinishing() && erWeiBean != null) {
                    ErWeiCodeActivity.this.mShareUrl = erWeiBean.shareUrl;
                    ErWeiCodeActivity erWeiCodeActivity = ErWeiCodeActivity.this;
                    erWeiCodeActivity.createCode(erWeiCodeActivity.mShareUrl);
                    SharedPreferenceHelper.m4326g(ErWeiCodeActivity.this.getApplicationContext(), ErWeiCodeActivity.this.mShareUrl);
                    if (!TextUtils.isEmpty(erWeiBean.backgroundPath)) {
                        SharedPreferenceHelper.m4324h(ErWeiCodeActivity.this.getApplicationContext(), erWeiBean.backgroundPath);
                        ImageLoadHelper.m4396a(ErWeiCodeActivity.this, erWeiBean.backgroundPath, ErWeiCodeActivity.this.mContentIv);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createCode(String str) {
        try {
            Bitmap a = ZXingUtils.m3798a(str, DevicesUtil.m3873a(getApplicationContext(), 160.0f), DevicesUtil.m3873a(getApplicationContext(), 160.0f));
            if (a != null) {
                this.mCodeIv.setImageBitmap(a);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @OnClick
    public void onClick(View view) {
        if (view.getId() == R.id.right_text) {
            showShareDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String viewSaveToImage(View view) {
        view.setDrawingCacheEnabled(true);
        view.setDrawingCacheQuality(NTLMConstants.FLAG_UNIDENTIFIED_4);
        view.setDrawingCacheBackgroundColor(-1);
        String saveImageToGallery = saveImageToGallery(this, loadBitmapFromView(view));
        view.destroyDrawingCache();
        return saveImageToGallery;
    }

    private Bitmap loadBitmapFromView(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return createBitmap;
    }

    private String saveImageToGallery(Context context, Bitmap bitmap) {
        File file = new File(C6043h.f23064b);
        if (!file.exists() && !file.mkdir()) {
            return null;
        }
        File file2 = new File(Constant.f21968g);
        if (file2.exists()) {
            C6043h.m3865a(file2.getPath());
        } else if (!file2.mkdir()) {
            return null;
        }
        File file3 = new File(file2, "erCode.jpg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file3);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file3)));
            return file3.getAbsolutePath();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private void showShareDialog() {
        Dialog dialog = new Dialog(this, R.style.DialogStyle_Dark_Background);
        View inflate = LayoutInflater.from(this).inflate(R.layout.dialog_er_code_share_layout, (ViewGroup) null);
        setDialogView(inflate, dialog);
        dialog.setContentView(inflate);
        Point point = new Point();
        getWindowManager().getDefaultDisplay().getSize(point);
        Window window = dialog.getWindow();
        if (window != null) {
            window.getAttributes().width = point.x;
            window.setGravity(80);
            window.setWindowAnimations(R.style.BottomPopupAnimation);
        }
        dialog.setCanceledOnTouchOutside(true);
        if (!isFinishing()) {
            dialog.show();
        }
    }

    private void setDialogView(View view, final Dialog dialog) {
        ((TextView) view.findViewById(R.id.we_friend_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErWeiCodeActivity.this.shareUrlToWeChat(false);
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.we_circle_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErWeiCodeActivity.this.shareUrlToWeChat(true);
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.qq_friend_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErWeiCodeActivity.this.shareUrlToQQ();
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.qq_zone_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErWeiCodeActivity.this.shareUrlToQZone();
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.save_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ErWeiCodeActivity erWeiCodeActivity = ErWeiCodeActivity.this;
                String viewSaveToImage = erWeiCodeActivity.viewSaveToImage(erWeiCodeActivity.mContentFl);
                C6043h.m3861b(Constant.f21973l);
                File file = new File(Constant.f21973l + "share_picture.jpg");
                if (C6043h.m3864a(viewSaveToImage, file.getAbsolutePath())) {
                    ErWeiCodeActivity.this.addPictureToAlbum(file);
                    if (!TextUtils.isEmpty(viewSaveToImage)) {
                        ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.save_success);
                    }
                }
                dialog.dismiss();
            }
        });
        ((TextView) view.findViewById(R.id.copy_tv)).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (!TextUtils.isEmpty(ErWeiCodeActivity.this.mShareUrl)) {
                    ClipboardManager clipboardManager = (ClipboardManager) ErWeiCodeActivity.this.getSystemService("clipboard");
                    ClipData newPlainText = ClipData.newPlainText("Label", ErWeiCodeActivity.this.mShareUrl);
                    if (clipboardManager != null) {
                        clipboardManager.setPrimaryClip(newPlainText);
                        ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.copy_success);
                    }
                } else {
                    ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.share_url_empty);
                }
                dialog.dismiss();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addPictureToAlbum(final File file) {
        MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(this, new MediaScannerConnection.MediaScannerConnectionClient() { // from class: com.wasai.apk.activity.ErWeiCodeActivity.8
            @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
            public void onMediaScannerConnected() {
                ErWeiCodeActivity.this.scanner.scanFile(file.getAbsolutePath(), "image/jpeg");
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String str, Uri uri) {
                if (ErWeiCodeActivity.this.scanner != null) {
                    ErWeiCodeActivity.this.scanner.disconnect();
                }
                ErWeiCodeActivity.this.scanner = null;
            }
        });
        this.scanner = mediaScannerConnection;
        mediaScannerConnection.connect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToQQ() {
        if (this.mTencent == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
            return;
        }
        String string = getResources().getString(R.string.chat_title);
        String string2 = getResources().getString(R.string.chat_des);
        String str = SharedPreferenceHelper.m4355a(this.mContext).headUrl;
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", string);
        bundle.putString("summary", string2);
        bundle.putString("targetUrl", this.mShareUrl);
        bundle.putString("imageUrl", str);
        this.mTencent.shareToQQ(this, bundle, new C4989a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToQZone() {
        if (this.mTencent == null) {
            return;
        }
        if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
            return;
        }
        String string = getResources().getString(R.string.chat_title);
        String string2 = getResources().getString(R.string.chat_des);
        String str = SharedPreferenceHelper.m4355a(this.mContext).headUrl;
        Bundle bundle = new Bundle();
        bundle.putInt("req_type", 1);
        bundle.putString("title", string);
        bundle.putString("summary", string2);
        bundle.putString("targetUrl", this.mShareUrl);
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        bundle.putStringArrayList("imageUrl", arrayList);
        this.mTencent.shareToQzone(this, bundle, new C4989a());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.ErWeiCodeActivity$a */
    /* loaded from: classes2.dex */
    public class C4989a implements IUiListener {
        C4989a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.share_success);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.share_fail);
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            ToastUtil.m3822a(ErWeiCodeActivity.this.getApplicationContext(), (int) R.string.share_cancel);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Tencent.onActivityResultData(i, i2, intent, new C4989a());
        if (i != 10100) {
            return;
        }
        if (i2 == 10103 || i2 == 10104 || i2 == 11103) {
            Tencent.handleResultData(intent, new C4989a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void shareUrlToWeChat(boolean z) {
        IWXAPI iwxapi = this.mWxApi;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_install_we_chat);
        } else if (TextUtils.isEmpty(this.mShareUrl)) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.share_url_empty);
        } else {
            String string = getResources().getString(R.string.chat_title);
            String string2 = getResources().getString(R.string.chat_des);
            WXWebpageObject wXWebpageObject = new WXWebpageObject();
            wXWebpageObject.webpageUrl = this.mShareUrl;
            WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
            wXMediaMessage.title = string;
            wXMediaMessage.description = string2;
            wXMediaMessage.setThumbImage(C6041c.m3886b(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)));
            SendMessageToWX.Req req = new SendMessageToWX.Req();
            req.scene = z ? 1 : 0;
            req.message = wXMediaMessage;
            req.transaction = String.valueOf(System.currentTimeMillis());
            this.mWxApi.sendReq(req);
            if (this.mWxApi.sendReq(req)) {
                AppManager.m4489h().m4494c(false);
            }
        }
    }
}
