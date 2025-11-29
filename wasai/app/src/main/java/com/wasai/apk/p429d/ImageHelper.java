package com.wasai.apk.p429d;

import android.app.Activity;
import android.content.Context;
import android.support.p025v4.app.ActivityCompat;
import android.support.p025v4.content.ContextCompat;
import android.text.TextUtils;
import com.wasai.apk.R;
import com.wasai.apk.p431f.OnLuCompressListener;
import com.wasai.apk.p436j.C6043h;
import com.zhihu.matisse.Matisse;
import com.zhihu.matisse.MimeType;
import com.zhihu.matisse.internal.entity.CaptureStrategy;
import java.io.File;
import p465f.p466a.p467a.CompressionPredicate;
import p465f.p466a.p467a.Luban;
import p465f.p466a.p467a.OnCompressListener;

/* renamed from: com.wasai.apk.d.i */
/* loaded from: classes2.dex */
public class ImageHelper {
    /* renamed from: a */
    public static void m4404a(Activity activity, int i) {
        if (ContextCompat.m24400b(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.m24857a(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        } else {
            Matisse.from(activity).choose(MimeType.ofAll(), true).countable(true).maxSelectable(1).gridExpectedSize(activity.getResources().getDimensionPixelSize(R.dimen.grid_expected_size)).restrictOrientation(-1).thumbnailScale(0.65f).imageEngine(new GlideEngine()).showSingleMediaType(true).forResult(i);
        }
    }

    /* renamed from: b */
    public static void m4402b(Activity activity, int i) {
        if (ContextCompat.m24400b(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.m24857a(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        } else {
            Matisse.from(activity).choose(MimeType.ofImage()).countable(true).capture(true).captureStrategy(new CaptureStrategy(true, "com.wasai.apk.fileProvider")).maxSelectable(1).gridExpectedSize(activity.getResources().getDimensionPixelSize(R.dimen.grid_expected_size)).restrictOrientation(-1).thumbnailScale(0.65f).imageEngine(new GlideEngine()).showSingleMediaType(true).forResult(i);
        }
    }

    /* renamed from: c */
    public static void m4400c(Activity activity, int i) {
        if (ContextCompat.m24400b(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.m24857a(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 1);
        } else {
            Matisse.from(activity).choose(MimeType.ofVideo()).countable(true).maxSelectable(1).gridExpectedSize(activity.getResources().getDimensionPixelSize(R.dimen.grid_expected_size)).restrictOrientation(-1).thumbnailScale(0.65f).imageEngine(new GlideEngine()).showSingleMediaType(true).forResult(i);
        }
    }

    /* renamed from: a */
    public static void m4403a(Context context, String str, String str2, final OnLuCompressListener cVar) {
        File file = new File(C6043h.f23064b);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdir();
        } else {
            C6043h.m3865a(str2);
        }
        Luban.m147a(context).m132a(str).m136a(50).m129b(str2).m135a(new CompressionPredicate() { // from class: com.wasai.apk.d.i.2
            @Override // p465f.p466a.p467a.CompressionPredicate
            /* renamed from: a */
            public boolean mo151a(String str3) {
                return !TextUtils.isEmpty(str3) && !str3.toLowerCase().endsWith(".gif");
            }
        }).m133a(new OnCompressListener() { // from class: com.wasai.apk.d.i.1
            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a */
            public void mo122a() {
                OnLuCompressListener.this.mo3909a();
            }

            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a_ */
            public void mo120a_(File file3) {
                OnLuCompressListener.this.mo3908a(file3);
            }

            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a */
            public void mo121a(Throwable th) {
                OnLuCompressListener.this.mo3907a(th);
            }
        }).m137a();
    }

    /* renamed from: b */
    public static void m4401b(Context context, String str, String str2, final OnLuCompressListener cVar) {
        File file = new File(C6043h.f23064b);
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdir();
        }
        Luban.m147a(context).m132a(str).m136a(50).m129b(str2).m135a(new CompressionPredicate() { // from class: com.wasai.apk.d.i.4
            @Override // p465f.p466a.p467a.CompressionPredicate
            /* renamed from: a */
            public boolean mo151a(String str3) {
                return !TextUtils.isEmpty(str3) && !str3.toLowerCase().endsWith(".gif");
            }
        }).m133a(new OnCompressListener() { // from class: com.wasai.apk.d.i.3
            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a */
            public void mo122a() {
                OnLuCompressListener.this.mo3909a();
            }

            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a_ */
            public void mo120a_(File file3) {
                OnLuCompressListener.this.mo3908a(file3);
            }

            @Override // p465f.p466a.p467a.OnCompressListener
            /* renamed from: a */
            public void mo121a(Throwable th) {
                OnLuCompressListener.this.mo3907a(th);
            }
        }).m137a();
    }
}
