package com.niming.weipa.c;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.blankj.utilcode.util.LogUtils;
import com.blankj.utilcode.util.t;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.d;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k.j;
import com.bumptech.glide.load.resource.bitmap.l;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.n;
import com.bumptech.glide.load.resource.bitmap.s;
import com.bumptech.glide.n.e;
import com.bumptech.glide.request.g;
import com.niming.framework.basedb.h;
import com.niming.weipa.model.AuthLoginDeviceModel;
import java.io.File;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* compiled from: ImageLoaderUtils.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static int f8398a = 2131165608;

    /* renamed from: b  reason: collision with root package name */
    private static int f8399b = 2131165609;

    /* renamed from: c  reason: collision with root package name */
    private static int f8400c = 2131165608;

    /* renamed from: d  reason: collision with root package name */
    private static int f8401d = 2131165374;
    public static int e = 2131165565;

    private static int a(int i) {
        return i;
    }

    private static String a() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) h.a().a(com.niming.weipa.b.a.i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (sys = config.getSys()) == null) {
            return "http://www.qq.com";
        }
        LogUtils.b("getRequest_referer = " + sys.getRequest_referer());
        return TextUtils.isEmpty(sys.getRequest_referer()) ? "http://www.qq.com" : sys.getRequest_referer();
    }

    public static void b(Context context, @DrawableRes int i, ImageView imageView) {
        if (!a(context)) {
            d dVar = new d(new l());
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new s())).a(a(imageView.getContext(), f8398a, new s())).b((i<Bitmap>) dVar).b(true).a(j.f3828a).a(imageView);
        }
    }

    public static void c(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new m());
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new m())).a(a(imageView.getContext(), f8398a, new m())).a(j.f3828a).b(true).b((i<Bitmap>) dVar).a(imageView);
        }
    }

    public static void d(Context context, @DrawableRes int i, ImageView imageView) {
        if (!a(context)) {
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).b(a(imageView.getContext(), f8399b, new l())).a(a(imageView.getContext(), f8399b, new l())).b(true).a(j.f3828a).a(imageView);
        }
    }

    public static void e(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            b(context, str, imageView, t.a(6.0f));
        }
    }

    public static void f(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            int a2 = t.a(6.0f);
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new s(), new RoundedCornersTransformation(a2, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().j().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(a2, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(a2, 0))).a(j.f3828a).a(imageView);
        }
    }

    public static void g(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            int a2 = t.a(6.0f);
            d dVar = new d(new l(), new RoundedCornersTransformation(a2, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).a((c) new e(Long.valueOf(System.currentTimeMillis()))).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(a2, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(a2, 0))).b(true).a(j.f3828a).a(imageView);
        }
    }

    public static void h(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).b(a(imageView.getContext(), f8399b, new l())).a(a(imageView.getContext(), f8399b, new l())).b(true).a(j.f3828a).a(imageView);
        }
    }

    public static void i(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new s());
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new l())).a(a(imageView.getContext(), f8398a, new l())).b(true).a(j.f3828a).b((i<Bitmap>) dVar).a(imageView);
        }
    }

    private static com.bumptech.glide.load.k.g a(String str) {
        LogUtils.b("getGlideUrl = " + str);
        if (TextUtils.isEmpty(str)) {
            str = "aa";
        }
        return new com.bumptech.glide.load.k.g(str, new j.a().a("referer", a()).a());
    }

    public static void d(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new s());
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new s())).a(a(imageView.getContext(), f8398a, new s())).a(com.bumptech.glide.load.engine.j.f3828a).b((i<Bitmap>) dVar).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView, i... iVarArr) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(iVarArr);
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new l())).a(a(imageView.getContext(), f8398a, new l())).b((i<Bitmap>) dVar).b(true).a(com.bumptech.glide.load.engine.j.f3828a).h().a(imageView);
        }
    }

    public static void b(Context context, String str, ImageView imageView) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l());
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new l())).a(a(imageView.getContext(), f8398a, new l())).a(com.bumptech.glide.load.engine.j.f3828a).b((i<Bitmap>) dVar).a(imageView);
        }
    }

    public static void c(Context context, @DrawableRes int i, ImageView imageView) {
        if (!a(context)) {
            a(context, i, imageView, t.a(6.0f));
        }
    }

    public static void c(Context context, String str, ImageView imageView, int i) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l(), new RoundedCornersTransformation(i, 0, RoundedCornersTransformation.CornerType.LEFT));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void d(Context context, String str, ImageView imageView, int i) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l(), new RoundedCornersTransformation(i, 0, RoundedCornersTransformation.CornerType.TOP));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void b(Context context, String str, ImageView imageView, int i) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l(), new RoundedCornersTransformation(i, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView, boolean z) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            new d(new l());
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            com.niming.framework.image.c<Drawable> a2 = c2.a(obj).b(a(imageView.getContext(), f8398a, new l())).a(a(imageView.getContext(), f8398a, new l()));
            if (z) {
                a2.a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
            } else {
                a2.a(com.bumptech.glide.load.engine.j.f3829b).b(true).a((c) new e(String.valueOf(System.currentTimeMillis()))).a(imageView);
            }
        }
    }

    public static void a(Context context, Bitmap bitmap, ImageView imageView) {
        if (!a(context)) {
            d dVar = new d(new l());
            com.niming.framework.image.a.c(context).a(bitmap).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new l())).a(a(imageView.getContext(), f8398a, new l())).b(true).a(com.bumptech.glide.load.engine.j.f3828a).b((i<Bitmap>) dVar).a(imageView);
        }
    }

    public static void a(Context context, int i, ImageView imageView) {
        if (!a(context)) {
            d dVar = new d(new l(), new n());
            if (i > 0 && i < 101) {
                i = com.niming.weipa.utils.c.f9289c.a().a().get(i).intValue();
            }
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).a(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).f().b(false).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView) {
        com.bumptech.glide.h<Drawable> hVar;
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            Log.d("loadCircleImg", "url = " + str2);
            Integer num = 0;
            if (!TextUtils.isEmpty(str2) && !str2.startsWith("http")) {
                try {
                    num = com.niming.weipa.utils.c.f9289c.a().a().get(Integer.valueOf(str2).intValue() - 1);
                } catch (Exception unused) {
                    num = 0;
                }
            }
            d dVar = new d(new l(), new n());
            if (num.intValue() == 0) {
                com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
                boolean startsWith = str2.startsWith("http");
                Object obj = str2;
                if (startsWith) {
                    obj = a(str2);
                }
                hVar = c2.a(obj);
            } else {
                hVar = com.niming.framework.image.a.c(context).a(num);
            }
            hVar.a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).a(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).f().b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, int i, ImageView imageView, String str) {
        if (!a(context)) {
            d dVar = new d(new l(), new n());
            f8401d = com.niming.weipa.utils.c.f9289c.a().a(str);
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).a(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).f().b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView, String str2) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str3 = str;
            if (isEmpty) {
                str3 = "";
            }
            d dVar = new d(new l(), new n());
            f8401d = com.niming.weipa.utils.c.f9289c.a().a(str2);
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str3.startsWith("http");
            Object obj = str3;
            if (startsWith) {
                obj = a(str3);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).a(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).f().b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, File file, ImageView imageView) {
        if (!a(context)) {
            com.niming.framework.image.a.c(context).a(file).a((com.bumptech.glide.request.a<?>) new g().b((i<Bitmap>) new d(new l(), new n()))).b(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).a(a(imageView.getContext(), f8401d, new jp.wasabeef.glide.transformations.e())).f().b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, int i, int i2, ImageView imageView, int i3) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l(), new RoundedCornersTransformation(i3, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context.getApplicationContext());
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), i, new RoundedCornersTransformation(i3, 0))).a(a(imageView.getContext(), i2, new RoundedCornersTransformation(i3, 0))).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, int i, ImageView imageView, int i2) {
        if (!a(context)) {
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) new d(new l(), new RoundedCornersTransformation(i2, 0)))).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i2, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i2, 0))).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView, i iVar, int i) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(iVar, new RoundedCornersTransformation(i, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, int i, ImageView imageView, i iVar, int i2) {
        if (!a(context)) {
            com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) new d(iVar, new RoundedCornersTransformation(i2, 0)))).b(a(imageView.getContext(), f8398a, new RoundedCornersTransformation(i2, 0))).a(a(imageView.getContext(), f8400c, new RoundedCornersTransformation(i2, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    public static void a(Context context, String str, ImageView imageView, int i) {
        if (!a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            d dVar = new d(new l(), new RoundedCornersTransformation(i, 0));
            com.niming.framework.image.d c2 = com.niming.framework.image.a.c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = a(str2);
            }
            c2.a(obj).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) dVar)).b(a(imageView.getContext(), e, new RoundedCornersTransformation(i, 0))).a(a(imageView.getContext(), e, new RoundedCornersTransformation(i, 0))).b(true).a(com.bumptech.glide.load.engine.j.f3828a).a(imageView);
        }
    }

    private static com.bumptech.glide.h<Drawable> a(Context context, @DrawableRes int i, i<Bitmap> iVar) {
        if (a(context)) {
            return null;
        }
        return com.niming.framework.image.a.c(context).a(Integer.valueOf(i)).a(com.bumptech.glide.load.engine.j.f3831d).a((com.bumptech.glide.request.a<?>) new g().d().b((i<Bitmap>) new d(new l(), iVar)));
    }

    public static boolean a(Context context) {
        if (context == null) {
            return true;
        }
        if (!(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return activity.isFinishing() || activity.isDestroyed();
    }
}
