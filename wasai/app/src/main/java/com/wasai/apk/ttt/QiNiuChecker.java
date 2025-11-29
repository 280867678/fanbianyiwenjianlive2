package com.wasai.apk.ttt;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseBean;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p427b.Constant;
import com.wasai.apk.p431f.OnCommonListener;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p432g.FileUploader;
import com.wasai.apk.p436j.C6041c;
import com.wasai.apk.p436j.C6043h;
import com.wasai.apk.p436j.ParamUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class QiNiuChecker {

    /* renamed from: b */
    private static QiNiuChecker f23244b;

    /* renamed from: c */
    private boolean f23246c;

    /* renamed from: h */
    private int f23251h;

    /* renamed from: i */
    private int f23252i;

    /* renamed from: j */
    private int f23253j;

    /* renamed from: k */
    private boolean f23254k;

    /* renamed from: a */
    private String f23245a = "QiNiuChecker";

    /* renamed from: d */
    private boolean f23247d = false;

    /* renamed from: g */
    private SparseArray<Object> f23250g = new SparseArray<>();

    /* renamed from: e */
    private HandlerThread f23248e = new HandlerThread("http");

    /* renamed from: f */
    private Handler f23249f = new Handler(this.f23248e.getLooper());

    private QiNiuChecker() {
        this.f23248e.start();
    }

    /* renamed from: a */
    public static QiNiuChecker m3683a() {
        if (f23244b == null) {
            synchronized (QiNiuChecker.class) {
                if (f23244b == null) {
                    f23244b = new QiNiuChecker();
                }
            }
        }
        return f23244b;
    }

    /* renamed from: a */
    private void m3676a(Runnable runnable) {
        this.f23249f.post(runnable);
    }

    /* renamed from: a */
    public final void m3674a(byte[] bArr, int i, int i2) {
        if (this.f23254k && bArr != null) {
            m3668c(bArr, i, i2);
        }
        this.f23254k = false;
    }

    /* renamed from: a */
    public final void m3682a(int i, boolean z, int i2, int i3) {
        this.f23253j = i3;
        this.f23252i = z ? i2 : AppManager.m4489h().m4491f().t_id;
        if (z) {
            i2 = AppManager.m4489h().m4491f().t_id;
        }
        this.f23251h = i2;
        if (this.f23246c && this.f23250g.size() > 0) {
            if (this.f23250g.size() == 1) {
                int keyAt = this.f23250g.keyAt(0);
                if (keyAt > 0 && i % keyAt == 0) {
                    this.f23254k = true;
                    Log.d(this.f23245a, "start shot");
                }
            } else if (this.f23250g.indexOfKey(i) >= 0) {
                this.f23254k = true;
                Log.d(this.f23245a, "start shot");
            }
        }
    }

    /* renamed from: c */
    private void m3668c(final byte[] bArr, final int i, final int i2) {
        m3676a(new Runnable() { // from class: com.wasai.apk.ttt.QiNiuChecker.1
            @Override // java.lang.Runnable
            public void run() {
                if (AppManager.m4489h().m4491f().t_id != 0 && QiNiuChecker.this.f23253j != 0 && QiNiuChecker.this.f23252i != 0 && QiNiuChecker.this.f23251h != 0) {
                    try {
                        QiNiuChecker.this.m3672b(QiNiuChecker.m3670b(bArr, i, i2));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    /* renamed from: b */
    public static Bitmap m3670b(byte[] bArr, int i, int i2) {
        YuvImage yuvImage = new YuvImage(bArr, 17, i, i2, null);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        yuvImage.compressToJpeg(new Rect(0, 0, i, i2), 80, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Bitmap decodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
        Matrix matrix = new Matrix();
        matrix.setRotate(270.0f);
        return Bitmap.createBitmap(decodeByteArray, 0, 0, i, i2, matrix, false);
    }

    /* renamed from: a */
    private String m3681a(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 80, byteArrayOutputStream);
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m3672b(final Bitmap bitmap) {
        String a = m3681a(bitmap);
        if (!TextUtils.isEmpty(a)) {
            HashMap hashMap = new HashMap();
            hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
            hashMap.put("imgData", a);
            OkHttpUtils.m387e().m380a(ChatApi.f21891cG).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.ttt.QiNiuChecker.2
                /* renamed from: a */
                public void onResponse(BaseResponse<String> baseResponse, int i) {
                    File file;
                    Log.d(QiNiuChecker.this.f23245a, "upload----");
                    if (QiNiuChecker.this.f23247d) {
                        C6043h.m3861b(Constant.f21970i);
                        Bitmap bitmap2 = bitmap;
                        file = C6041c.m3885b(bitmap2, Constant.f21970i + System.currentTimeMillis() + ".jpg");
                    } else {
                        file = null;
                    }
                    if (baseResponse != null && baseResponse.m_istatus == 1 && "1".equals(baseResponse.m_object)) {
                        if (file == null) {
                            C6043h.m3861b(Constant.f21970i);
                            Bitmap bitmap3 = bitmap;
                            file = C6041c.m3885b(bitmap3, Constant.f21970i + System.currentTimeMillis() + ".jpg");
                        }
                        if (file != null && file.exists()) {
                            FileUploader.m4037a(file.getPath(), new OnCommonListener<String>() { // from class: com.wasai.apk.ttt.QiNiuChecker.2.1
                                /* renamed from: a  reason: avoid collision after fix types in other method */
                                public void mo3663a(String str) {
                                    if (!TextUtils.isEmpty(str)) {
                                        QiNiuChecker.this.m3675a(str);
                                    }
                                    if (!QiNiuChecker.this.f23247d) {
                                        C6043h.m3865a(Constant.f21970i);
                                    }
                                }
                            });
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m3675a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("videoUserId", Integer.valueOf(this.f23251h));
        hashMap.put("videoAnchorUserId", Integer.valueOf(this.f23252i));
        hashMap.put("roomId", Integer.valueOf(this.f23253j));
        hashMap.put("videoImgUrl", str);
        OkHttpUtils.m387e().m380a(ChatApi.f21892cH).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<String>>() { // from class: com.wasai.apk.ttt.QiNiuChecker.3
            /* renamed from: a */
            public void onResponse(BaseResponse<String> baseResponse, int i) {
            }
        });
    }

    /* renamed from: b */
    public final void m3673b() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21893cI).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<Bean>>() { // from class: com.wasai.apk.ttt.QiNiuChecker.4
            /* renamed from: a */
            public void onResponse(BaseResponse<Bean> baseResponse, int i) {
                if (baseResponse != null) {
                    boolean z = true;
                    if (baseResponse.m_istatus == 1 && baseResponse.m_object != null) {
                        QiNiuChecker qiNiuChecker = QiNiuChecker.this;
                        if (AppManager.m4489h().m4491f().t_role != 1 ? baseResponse.m_object.t_screenshot_user_switch != 1 : baseResponse.m_object.t_screenshot_anchor_switch != 1) {
                            z = false;
                        }
                        qiNiuChecker.f23246c = z;
                        QiNiuChecker.this.f23250g.clear();
                        if (baseResponse.m_object.t_screenshot_time_list != null && baseResponse.m_object.t_screenshot_time_list.size() > 0) {
                            for (String str : baseResponse.m_object.t_screenshot_time_list) {
                                try {
                                    QiNiuChecker.this.f23250g.put(Integer.parseInt(str), null);
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public static class Bean extends BaseBean {
        public int t_screenshot_anchor_switch;
        public List<String> t_screenshot_time_list;
        public int t_screenshot_user_switch;

        private Bean() {
        }
    }
}
