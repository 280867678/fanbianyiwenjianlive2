package com.wasai.apk.activity;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.p036v7.widget.GridLayoutManager;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.p237e.p238a.SimpleTarget;
import com.bumptech.glide.p237e.p239b.AbstractC2705d;
import com.tencent.p409mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.p409mm.opensdk.modelmsg.WXImageObject;
import com.tencent.p409mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.p409mm.opensdk.modelmsg.WXWebpageObject;
import com.tencent.p409mm.opensdk.openapi.IWXAPI;
import com.tencent.p409mm.opensdk.openapi.WXAPIFactory;
import com.tencent.tauth.IUiListener;
import com.tencent.tauth.Tencent;
import com.tencent.tauth.UiError;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseBean;
import com.wasai.apk.bean.ShareLayoutBean;
import com.wasai.apk.p426a.ShareRecyclerAdapter;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.DialogUtil;
import com.wasai.apk.p436j.ToastUtil;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class ShareActivity extends Activity {

    /* renamed from: a */
    private Tencent f21282a;

    /* renamed from: b */
    private IWXAPI f21283b;

    /* renamed from: c */
    private ShareParams f21284c;

    /* renamed from: d */
    private Dialog f21285d;

    /* renamed from: a */
    public static void m4640a(Context context, ShareParams shareParams) {
        Intent intent = new Intent(context, ShareActivity.class);
        intent.putExtra("shareParams", shareParams);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_share);
        this.f21285d = DialogUtil.m3871a(this);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.getDecorView().setPadding(0, 0, 0, 0);
        window.setAttributes(attributes);
        window.setGravity(80);
        this.f21284c = (ShareParams) getIntent().getSerializableExtra("shareParams");
        if (this.f21284c == null) {
            finish();
            return;
        }
        this.f21282a = Tencent.createInstance("1110707237", getApplicationContext());
        this.f21283b = WXAPIFactory.createWXAPI(this, "wxa54709efb00a052d", true);
        this.f21283b.registerApp("wxa54709efb00a052d");
        findViewById(R.id.cancel_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ShareActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ShareActivity.this.finish();
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.content_rv);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 4));
        ShareRecyclerAdapter auVar = new ShareRecyclerAdapter(this);
        recyclerView.setAdapter(auVar);
        auVar.m4956a(new ShareRecyclerAdapter.AbstractC4669b() { // from class: com.wasai.apk.activity.ShareActivity.2
            @Override // com.wasai.apk.p426a.ShareRecyclerAdapter.AbstractC4669b
            /* renamed from: a */
            public void mo4625a(final int i) {
                ShareActivity.this.m4634a(new OnCommonListener<String>() { // from class: com.wasai.apk.activity.ShareActivity.2.1
                    /* renamed from: a  reason: avoid collision after fix types in other method */
                    public void mo3663a(String str) {
                        if (TextUtils.isEmpty(str)) {
                            ShareActivity.this.m4631b();
                            ToastUtil.m3823a((int) R.string.share_picture_error);
                            return;
                        }
                        int i2 = i;
                        boolean z = true;
                        if (i2 == 0 || i2 == 1) {
                            if (i != 1) {
                                z = false;
                            }
                            ShareActivity.this.m4632a(z, str);
                        } else if (i2 == 2) {
                            ShareActivity.this.m4628b(str);
                        } else if (i2 == 3) {
                            ShareActivity.this.m4626c(str);
                        }
                    }
                });
            }
        });
        if (TextUtils.isEmpty(this.f21284c.contentUrl)) {
            findViewById(R.id.copy_tv).setVisibility(8);
        } else {
            findViewById(R.id.copy_tv).setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.ShareActivity.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ShareActivity shareActivity = ShareActivity.this;
                    if (shareActivity.m4633a(shareActivity.f21284c.contentUrl)) {
                        ToastUtil.m3823a((int) R.string.copy_success);
                    }
                }
            });
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ShareLayoutBean("微信", R.drawable.share_wechat));
        arrayList.add(new ShareLayoutBean("朋友圈", R.drawable.share_wechatfriend));
        auVar.m4954a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public boolean m4633a(String str) {
        try {
            ((ClipboardManager) getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Label", str));
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4634a(final OnCommonListener<String> aVar) {
        final boolean z = true;
        if (1 != this.f21284c.type) {
            z = false;
        }
        final String str = this.f21284c.imageUrl;
        if (TextUtils.isEmpty(str)) {
            File file = new File(Constant.f21971j + "local.png");
            if (!file.exists()) {
                Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher);
                file = C6041c.m3889a(decodeResource, Constant.f21971j + "local.png");
            }
            if (file != null && file.exists()) {
                str = file.getPath();
            }
            if (aVar != null) {
                aVar.mo3663a(str);
                return;
            }
            return;
        }
        File file2 = new File(str);
        if (file2.exists()) {
            if (z) {
                file2 = C6041c.m3888a(file2);
            }
            if (file2 != null && file2.exists()) {
                str = file2.getPath();
            }
            if (aVar != null) {
                aVar.mo3663a(str);
                return;
            }
            return;
        }
        m4641a();
        Glide.m11480a((Activity) this).m11127f().m11154a(str).m11166a((RequestBuilder<Bitmap>) new SimpleTarget<Bitmap>() { // from class: com.wasai.apk.activity.ShareActivity.4
            @Override // com.bumptech.glide.p237e.p238a.Target
            /* renamed from: a */
            public /* bridge */ /* synthetic */ void mo3930a(Object obj, AbstractC2705d dVar) {
                m4623a((Bitmap) obj, (AbstractC2705d<? super Bitmap>) dVar);
            }

            /* renamed from: a */
            public void m4623a(Bitmap bitmap, AbstractC2705d<? super Bitmap> dVar) {
                String str2;
                File file3;
                if (str.toLowerCase().endsWith("png")) {
                    str2 = Constant.f21971j + "share.png";
                } else {
                    str2 = Constant.f21971j + "share.jpg";
                }
                if (z) {
                    file3 = C6041c.m3892a(bitmap);
                } else {
                    file3 = C6041c.m3889a(bitmap, str2);
                }
                boolean z2 = file3 != null && file3.exists();
                if (z2) {
                    str2 = file3.getPath();
                }
                OnCommonListener aVar2 = aVar;
                if (aVar2 != null) {
                    if (z2) {
                        aVar2.mo3663a(str2);
                    } else {
                        aVar2.mo3663a(null);
                    }
                }
                ShareActivity.this.m4631b();
            }

            @Override // com.bumptech.glide.p237e.p238a.BaseTarget, com.bumptech.glide.p237e.p238a.Target
            /* renamed from: c */
            public void mo3929c(Drawable drawable) {
                OnCommonListener aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo3663a(null);
                }
                ShareActivity.this.m4631b();
            }
        });
    }

    /* renamed from: a */
    public static Bitmap m4639a(Bitmap bitmap) {
        Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, new Paint());
        return createBitmap;
    }

    /* renamed from: a */
    public void m4641a() {
        try {
            if (!isFinishing() && this.f21285d != null && !this.f21285d.isShowing()) {
                runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ShareActivity.5
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ShareActivity.this.f21285d.show();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public void m4631b() {
        try {
            if (!isFinishing() && this.f21285d != null && this.f21285d.isShowing()) {
                runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.ShareActivity.6
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            ShareActivity.this.f21285d.dismiss();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m4628b(String str) {
        Bundle bundle = new Bundle();
        int[] iArr = {5, 1};
        bundle.putInt("req_type", iArr[this.f21284c.type]);
        if (iArr[this.f21284c.type] == 5) {
            bundle.putString("imageLocalUrl", str);
            this.f21282a.shareToQQ(this, bundle, new C5344a());
            return;
        }
        if (!TextUtils.isEmpty(this.f21284c.title)) {
            bundle.putString("title", this.f21284c.title);
        }
        if (!TextUtils.isEmpty(this.f21284c.summary)) {
            bundle.putString("summary", this.f21284c.summary);
        }
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("imageUrl", str);
        }
        if (!TextUtils.isEmpty(this.f21284c.contentUrl)) {
            bundle.putString("targetUrl", this.f21284c.contentUrl);
        }
        this.f21282a.shareToQQ(this, bundle, new C5344a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m4626c(String str) {
        Bundle bundle = new Bundle();
        int[] iArr = {5, 1};
        bundle.putInt("req_type", iArr[this.f21284c.type]);
        if (iArr[this.f21284c.type] == 5) {
            bundle.putInt("req_type", 5);
            bundle.putString("imageLocalUrl", str);
            bundle.putInt("cflag", 1);
            this.f21282a.shareToQQ(this, bundle, new C5344a());
            return;
        }
        if (!TextUtils.isEmpty(this.f21284c.title)) {
            bundle.putString("title", this.f21284c.title);
        }
        if (!TextUtils.isEmpty(this.f21284c.summary)) {
            bundle.putString("summary", this.f21284c.summary);
        }
        if (!TextUtils.isEmpty(str)) {
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(str);
            bundle.putStringArrayList("imageUrl", arrayList);
        }
        if (!TextUtils.isEmpty(this.f21284c.contentUrl)) {
            bundle.putString("targetUrl", this.f21284c.contentUrl);
        }
        this.f21282a.shareToQzone(this, bundle, new C5344a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m4632a(boolean z, String str) {
        m4631b();
        IWXAPI iwxapi = this.f21283b;
        if (iwxapi == null || !iwxapi.isWXAppInstalled()) {
            ToastUtil.m3822a(getApplicationContext(), (int) R.string.not_install_we_chat);
            return;
        }
        WXWebpageObject wXWebpageObject = new WXWebpageObject();
        wXWebpageObject.webpageUrl = this.f21284c.contentUrl;
        WXMediaMessage wXMediaMessage = new WXMediaMessage(wXWebpageObject);
        if (!TextUtils.isEmpty(this.f21284c.title)) {
            wXMediaMessage.title = this.f21284c.title;
        }
        if (!TextUtils.isEmpty(this.f21284c.summary)) {
            wXMediaMessage.description = this.f21284c.summary;
        }
        if (this.f21284c.type == 0) {
            WXImageObject wXImageObject = new WXImageObject();
            wXImageObject.setImagePath(str);
            wXMediaMessage.mediaObject = wXImageObject;
        } else {
            wXMediaMessage.setThumbImage(m4639a(C6041c.m3884b(new File(str))));
        }
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.scene = z ? 1 : 0;
        req.message = wXMediaMessage;
        req.transaction = String.valueOf(System.currentTimeMillis());
        this.f21283b.sendReq(req);
        if (this.f21283b.sendReq(req)) {
            AppManager.m4489h().m4494c(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.ShareActivity$a */
    /* loaded from: classes2.dex */
    public class C5344a implements IUiListener {
        C5344a() {
        }

        @Override // com.tencent.tauth.IUiListener
        public void onComplete(Object obj) {
            ShareActivity.this.finish();
        }

        @Override // com.tencent.tauth.IUiListener
        public void onError(UiError uiError) {
            ShareActivity.this.finish();
        }

        @Override // com.tencent.tauth.IUiListener
        public void onCancel() {
            ShareActivity.this.finish();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Tencent.onActivityResultData(i, i2, intent, new C5344a());
        if (i != 10100) {
            return;
        }
        if (i2 == 10103 || i2 == 10104 || i2 == 11103) {
            Tencent.handleResultData(intent, new C5344a());
            finish();
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        finish();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        m4631b();
    }

    /* loaded from: classes2.dex */
    public static class ShareParams extends BaseBean {
        public static final int TypePicture = 0;
        public static final int TypePictureText = 1;
        private String contentUrl;
        private String imageUrl;
        private String summary;
        private String title;
        private int type;

        public ShareParams typeImage() {
            this.type = 0;
            return this;
        }

        public ShareParams typeTextImage() {
            this.type = 1;
            return this;
        }

        public ShareParams setTitle(String str) {
            this.title = str;
            return this;
        }

        public ShareParams setSummary(String str) {
            this.summary = str;
            return this;
        }

        public ShareParams setContentUrl(String str) {
            this.contentUrl = str;
            return this;
        }

        public ShareParams setImageUrl(String str) {
            this.imageUrl = str;
            return this;
        }
    }
}
