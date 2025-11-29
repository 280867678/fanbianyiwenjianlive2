package com.niming.weipa.p294b;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import com.blankj.utilcode.util.ConvertUtils;
import com.blankj.utilcode.util.LogUtils;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.AbstractC2119c;
import com.bumptech.glide.load.MultiTransformation;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.load.p144b.LazyHeaders;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CenterInside;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.p141d.ObjectKey;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestOptions;
import com.niming.framework.basedb.ConfigUtil;
import com.niming.framework.image.GlideApp;
import com.niming.framework.image.GlideRequest;
import com.niming.framework.image.GlideRequests;
import com.niming.weipa.model.AuthLoginDeviceModel;
import com.niming.weipa.p292a.AbstractC5211a;
import com.niming.weipa.utils.AvatarUtils;
import java.io.File;
import jp.wasabeef.glide.transformations.CropCircleTransformation;
import jp.wasabeef.glide.transformations.RoundedCornersTransformation;

/* renamed from: com.niming.weipa.b.a */
/* loaded from: classes2.dex */
public class ImageLoaderUtils {

    /* renamed from: a */
    public static int f29116a = 2131165563;

    /* renamed from: b */
    private static int f29117b = 2131165606;

    /* renamed from: c */
    private static int f29118c = 2131165607;

    /* renamed from: d */
    private static int f29119d = 2131165606;

    /* renamed from: e */
    private static int f29120e = 2131165373;

    /* renamed from: a */
    private static int m11525a(int i) {
        return i;
    }

    /* renamed from: a */
    private static String m11526a() {
        AuthLoginDeviceModel.ConfigBean config;
        AuthLoginDeviceModel.ConfigBean.SysBean sys;
        AuthLoginDeviceModel authLoginDeviceModel = (AuthLoginDeviceModel) ConfigUtil.m12047a().m12045a(AbstractC5211a.f29091i, (Class<Object>) AuthLoginDeviceModel.class);
        if (authLoginDeviceModel == null || (config = authLoginDeviceModel.getConfig()) == null || (sys = config.getSys()) == null) {
            return "http://www.qq.com";
        }
        LogUtils.m31413b("getRequest_referer = " + sys.getRequest_referer());
        return TextUtils.isEmpty(sys.getRequest_referer()) ? "http://www.qq.com" : sys.getRequest_referer();
    }

    /* renamed from: a */
    private static GlideUrl m11509a(String str) {
        LogUtils.m31413b("getGlideUrl = " + str);
        if (TextUtils.isEmpty(str)) {
            str = "aa";
        }
        return new GlideUrl(str, new LazyHeaders.C2092a().m28338a("referer", m11526a()).m28341a());
    }

    /* renamed from: a */
    public static void m11510a(Context context, String str, ImageView imageView, Transformation... iVarArr) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(iVarArr);
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterCrop())).m11878c((Transformation<Bitmap>) dVar).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).mo11826s().m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11523a(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m11524a(context)) {
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).mo11905b(m11519a(imageView.getContext(), f29118c, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29118c, new CenterCrop())).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11515a(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).mo11905b(m11519a(imageView.getContext(), f29118c, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29118c, new CenterCrop())).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: b */
    public static void m11508b(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m11524a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new FitCenter())).mo11938a(m11519a(imageView.getContext(), f29117b, new FitCenter())).m11878c((Transformation<Bitmap>) dVar).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: b */
    public static void m11507b(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new FitCenter());
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m11878c((Transformation<Bitmap>) dVar).m28499a(imageView);
        }
    }

    /* renamed from: c */
    public static void m11504c(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11933a(DiskCacheStrategy.f13698a).m11878c((Transformation<Bitmap>) dVar).m28499a(imageView);
        }
    }

    /* renamed from: d */
    public static void m11501d(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new FitCenter());
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new FitCenter())).mo11938a(m11519a(imageView.getContext(), f29117b, new FitCenter())).mo11933a(DiskCacheStrategy.f13698a).m11878c((Transformation<Bitmap>) dVar).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11511a(Context context, String str, ImageView imageView, boolean z) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            new MultiTransformation(new CenterCrop());
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            GlideRequest<Drawable> c2 = c.mo11806b(obj).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterCrop()));
            if (z) {
                c2.mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
            } else {
                c2.mo11933a(DiskCacheStrategy.f13699b).mo11858d(true).mo11935a((AbstractC2119c) new ObjectKey(String.valueOf(System.currentTimeMillis()))).m28499a(imageView);
            }
        }
    }

    /* renamed from: e */
    public static void m11499e(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterInside());
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterInside())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterInside())).mo11933a(DiskCacheStrategy.f13698a).mo11858d(true).m11878c((Transformation<Bitmap>) dVar).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11518a(Context context, Bitmap bitmap, ImageView imageView) {
        if (!m11524a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop());
            GlideApp.m12024c(context).mo11813b(bitmap).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11938a(m11519a(imageView.getContext(), f29117b, new CenterCrop())).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m11878c((Transformation<Bitmap>) dVar).m28499a(imageView);
        }
    }

    /* renamed from: c */
    public static void m11505c(Context context, int i, ImageView imageView) {
        if (!m11524a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            if (i > 0 && i < 101) {
                i = AvatarUtils.f32633a.m6596a().m6599a().get(i).intValue();
            }
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11938a(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11828q().mo11858d(false).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: f */
    public static void m11498f(Context context, String str, ImageView imageView) {
        GlideRequest<Drawable> cVar;
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            Log.d("loadCircleImg", "url = " + str2);
            Integer num = 0;
            if (!TextUtils.isEmpty(str2) && !str2.startsWith("http")) {
                try {
                    num = AvatarUtils.f32633a.m6596a().m6599a().get(Integer.valueOf(str2).intValue() - 1);
                } catch (Exception unused) {
                    num = 0;
                }
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            if (num.intValue() == 0) {
                GlideRequests c = GlideApp.m12024c(context);
                boolean startsWith = str2.startsWith("http");
                Object obj = str2;
                if (startsWith) {
                    obj = m11509a(str2);
                }
                cVar = c.mo11806b(obj);
            } else {
                cVar = GlideApp.m12024c(context).mo11807b(num);
            }
            cVar.m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11938a(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11828q().mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11520a(Context context, int i, ImageView imageView, String str) {
        if (!m11524a(context)) {
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            f29120e = AvatarUtils.f32633a.m6596a().m6598a(str);
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11938a(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11828q().mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11512a(Context context, String str, ImageView imageView, String str2) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str3 = str;
            if (isEmpty) {
                str3 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new CircleCrop());
            f29120e = AvatarUtils.f32633a.m6596a().m6598a(str2);
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str3.startsWith("http");
            Object obj = str3;
            if (startsWith) {
                obj = m11509a(str3);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11938a(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11828q().mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11517a(Context context, File file, ImageView imageView) {
        if (!m11524a(context)) {
            GlideApp.m12024c(context).mo11808b(file).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11932a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new CircleCrop()))).mo11905b(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11938a(m11519a(imageView.getContext(), f29120e, new CropCircleTransformation())).mo11828q().mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: g */
    public static void m11497g(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            m11514a(context, str, imageView, ConvertUtils.m29091a(6.0f));
        }
    }

    /* renamed from: d */
    public static void m11502d(Context context, @DrawableRes int i, ImageView imageView) {
        if (!m11524a(context)) {
            m11522a(context, i, imageView, ConvertUtils.m29091a(6.0f));
        }
    }

    /* renamed from: a */
    public static void m11516a(Context context, String str, int i, int i2, ImageView imageView, int i3) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i3, 0));
            GlideRequests c = GlideApp.m12024c(context.getApplicationContext());
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), i, new RoundedCornersTransformation(i3, 0))).mo11938a(m11519a(imageView.getContext(), i2, new RoundedCornersTransformation(i3, 0))).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11522a(Context context, int i, ImageView imageView, int i2) {
        if (!m11524a(context)) {
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i2, 0)))).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i2, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i2, 0))).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11514a(Context context, String str, ImageView imageView, int i) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: h */
    public static void m11496h(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            int a = ConvertUtils.m29091a(6.0f);
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(a, 0));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11935a((AbstractC2119c) new ObjectKey(Long.valueOf(System.currentTimeMillis()))).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(a, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(a, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: i */
    public static void m11495i(Context context, String str, ImageView imageView) {
        if (!m11524a(context)) {
            int a = ConvertUtils.m29091a(6.0f);
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new FitCenter(), new RoundedCornersTransformation(a, 0));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11832m().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(a, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(a, 0))).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: b */
    public static void m11506b(Context context, String str, ImageView imageView, int i) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0, RoundedCornersTransformation.CornerType.LEFT));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: c */
    public static void m11503c(Context context, String str, ImageView imageView, int i) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0, RoundedCornersTransformation.CornerType.TOP));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11513a(Context context, String str, ImageView imageView, Transformation iVar, int i) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(iVar, new RoundedCornersTransformation(i, 0));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    public static void m11521a(Context context, int i, ImageView imageView, Transformation iVar, int i2) {
        if (!m11524a(context)) {
            GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) new MultiTransformation(iVar, new RoundedCornersTransformation(i2, 0)))).mo11905b(m11519a(imageView.getContext(), f29117b, new RoundedCornersTransformation(i2, 0))).mo11938a(m11519a(imageView.getContext(), f29119d, new RoundedCornersTransformation(i2, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: d */
    public static void m11500d(Context context, String str, ImageView imageView, int i) {
        if (!m11524a(context)) {
            boolean isEmpty = TextUtils.isEmpty(str);
            String str2 = str;
            if (isEmpty) {
                str2 = "";
            }
            MultiTransformation dVar = new MultiTransformation(new CenterCrop(), new RoundedCornersTransformation(i, 0));
            GlideRequests c = GlideApp.m12024c(context);
            boolean startsWith = str2.startsWith("http");
            Object obj = str2;
            if (startsWith) {
                obj = m11509a(str2);
            }
            c.mo11806b(obj).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) dVar)).mo11905b(m11519a(imageView.getContext(), f29116a, new RoundedCornersTransformation(i, 0))).mo11938a(m11519a(imageView.getContext(), f29116a, new RoundedCornersTransformation(i, 0))).mo11858d(true).mo11933a(DiskCacheStrategy.f13698a).m28499a(imageView);
        }
    }

    /* renamed from: a */
    private static RequestBuilder<Drawable> m11519a(Context context, @DrawableRes int i, Transformation<Bitmap> iVar) {
        if (m11524a(context)) {
            return null;
        }
        return GlideApp.m12024c(context).mo11807b(Integer.valueOf(i)).mo11933a(DiskCacheStrategy.f13701d).m11877c((BaseRequestOptions<?>) new RequestOptions().mo11836k().mo11932a((Transformation<Bitmap>) new MultiTransformation(new CenterCrop(), iVar)));
    }

    /* renamed from: a */
    public static boolean m11524a(Context context) {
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
