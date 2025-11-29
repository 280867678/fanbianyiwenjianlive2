package cn.tillusory.sdk;

import android.content.Context;
import java.io.File;

/* renamed from: cn.tillusory.sdk.a */
/* loaded from: classes.dex */
public class C1544a {

    /* renamed from: a */
    public static boolean f7351a = true;

    /* renamed from: b */
    public static String f7352b = "";

    /* renamed from: a */
    public static String m17485a(Context context) {
        return m17475k(context) + File.separator + "beauty";
    }

    /* renamed from: b */
    public static String m17484b(Context context) {
        return m17475k(context) + File.separator + "filter";
    }

    /* renamed from: c */
    public static String m17483c(Context context) {
        return m17475k(context) + File.separator + "gesture";
    }

    /* renamed from: d */
    public static String m17482d(Context context) {
        return m17475k(context) + File.separator + "gift";
    }

    /* renamed from: e */
    public static String m17481e(Context context) {
        return m17475k(context) + File.separator + "greenscreen";
    }

    /* renamed from: f */
    public static String m17480f(Context context) {
        return m17475k(context) + File.separator + "interaction";
    }

    /* renamed from: g */
    public static String m17479g(Context context) {
        return m17475k(context) + File.separator + "makeup";
    }

    /* renamed from: h */
    public static String m17478h(Context context) {
        return m17475k(context) + File.separator + "mask";
    }

    /* renamed from: i */
    public static String m17477i(Context context) {
        return m17475k(context) + File.separator + "model";
    }

    /* renamed from: j */
    public static String m17476j(Context context) {
        return m17475k(context) + File.separator + "portrait";
    }

    /* renamed from: k */
    public static String m17475k(Context context) {
        File filesDir = context.getApplicationContext().getFilesDir();
        if (filesDir == null) {
            return null;
        }
        return filesDir.getAbsolutePath() + File.separator + "tillusory";
    }

    /* renamed from: l */
    public static String m17474l(Context context) {
        return m17475k(context) + File.separator + "sticker";
    }

    /* renamed from: m */
    public static String m17473m(Context context) {
        return m17475k(context) + File.separator + "ultra_beauty";
    }

    /* renamed from: n */
    public static String m17472n(Context context) {
        return m17475k(context) + File.separator + "watermark";
    }
}
