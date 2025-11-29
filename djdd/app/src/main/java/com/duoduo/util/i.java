package com.duoduo.util;

import android.os.Environment;
import com.duoduo.dj.App;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.io.File;

/* compiled from: DirUtils.java */
/* loaded from: classes.dex */
public class i {
    public static final int DIR_AD = 12;
    public static final int DIR_APP_CACHE = 18;
    public static final int DIR_APP_DATA = 17;
    public static final int DIR_APP_VIDEO_COVER_CACHE = 20;
    public static final int DIR_APP_VIDEO_DATA_CACHE = 19;
    public static final int DIR_CACHE = 3;
    public static final int DIR_COVER = 11;
    public static final int DIR_COVER_IMAGE = 22;
    public static final int DIR_CRASH = 8;
    public static final int DIR_CUSTOM_SONG_COVER = 23;
    public static final int DIR_DOWNLOAD = 2;
    public static final int DIR_EXTERNAL_DOWNLOAD = 15;
    public static final int DIR_EXTERNAL_HOME = 14;
    public static final int DIR_EXTERNAL_ROOT = 13;
    public static final int DIR_HOME = 1;
    public static final int DIR_LYRIC = 4;
    public static final int DIR_PLAYCACHE = 7;
    public static final int DIR_PLAYLISTS = 5;
    public static final int DIR_PROJECT = 21;
    public static final int DIR_ROOT = 0;
    public static final int DIR_SKIN = 10;
    public static final int DIR_VIDEO = 16;
    public static final int SYSTEM_RINGTONE = 6;

    /* renamed from: a  reason: collision with root package name */
    private static String f4833a = "/DJDD/";

    /* renamed from: b  reason: collision with root package name */
    private static String f4834b = "/Audio/";

    /* renamed from: c  reason: collision with root package name */
    private static String f4835c = "/Android/data/com.shoujiduoduo.dj/";

    /* renamed from: d  reason: collision with root package name */
    private static String f4836d;

    /* renamed from: e  reason: collision with root package name */
    private static String f4837e = Environment.getExternalStorageDirectory().getAbsolutePath();

    /* renamed from: f  reason: collision with root package name */
    private static String f4838f = c.b();

    /* JADX WARN: Type inference failed for: r0v3, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.app.Application, com.duoduo.dj.App] */
    static {
        File externalFilesDir = App.d().getExternalFilesDir(null);
        if (externalFilesDir != null) {
            f4836d = externalFilesDir.getAbsolutePath();
        } else {
            f4836d = App.d().getFilesDir().getAbsolutePath();
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v35, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v37, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v41, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r0v47, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.app.Application, com.duoduo.dj.App] */
    public static String a(int i2) {
        String str;
        String intern = m3945("\uf111䗣럓ﾑ\uf139䗣럅ﾛ\uf17a").intern();
        switch (i2) {
            case 0:
                str = f4837e;
                break;
            case 1:
                str = f4837e + f4833a;
                break;
            case 2:
                str = f4837e + f4833a + intern;
                break;
            case 3:
                str = f4836d + m3945("\uf17a䗈럅ﾋ\uf134䖣").intern();
                break;
            case 4:
                str = f4837e + f4833a + m3945("\uf119䗵럖ﾖ\uf136䗿랋").intern();
                break;
            case 5:
                str = StubApp.getOrigApplicationContext(App.e().getApplicationContext()).getDatabasePath(m3945("\uf125䗠럅ﾆ\uf139䗥럗ﾋ").intern()).getPath();
                break;
            case 6:
                str = f4837e + f4834b + m3945("\uf107䗥럊ﾘ\uf121䗣럊ﾚ\uf17a").intern();
                break;
            case 7:
                str = f4836d + m3945("\uf17a䗜럈ﾞ\uf12c䗈럅ﾋ\uf134䖣").intern();
                break;
            case 8:
                str = f4837e + f4833a + m3945("\uf116䗾럅ﾌ\uf13d䖣").intern();
                break;
            case 9:
            case 17:
            default:
                str = "";
                break;
            case 10:
                str = f4836d + m3945("\uf17a䗟럏ﾖ\uf13b䖣").intern();
                break;
            case 11:
                str = f4836d + m3945("\uf17a䗏럋ﾉ\uf130䗾랋").intern();
                break;
            case 12:
                str = f4837e + f4833a + m3945("\uf114䗈랋").intern();
                break;
            case 13:
                str = f4838f;
                break;
            case 14:
                str = f4838f + f4835c;
                break;
            case 15:
                str = f4838f + f4835c + intern;
                break;
            case 16:
                str = f4837e + f4833a + m3945("\uf103䗥럀ﾚ\uf13a䖣").intern();
                break;
            case 18:
                File externalCacheDir = App.d().getExternalCacheDir();
                if (externalCacheDir == null) {
                    str = App.d().getCacheDir().getAbsolutePath();
                    break;
                } else {
                    str = externalCacheDir.getAbsolutePath();
                    break;
                }
            case 19:
                File externalCacheDir2 = App.d().getExternalCacheDir();
                String intern2 = m3945("\uf17a䖢럲ﾖ\uf131䗩럋\uffd0\uf111䗭럐ﾞ\uf17a").intern();
                if (externalCacheDir2 == null) {
                    str = App.d().getCacheDir().getAbsolutePath() + intern2;
                    break;
                } else {
                    str = externalCacheDir2.getAbsolutePath() + intern2;
                    break;
                }
            case 20:
                File externalCacheDir3 = App.d().getExternalCacheDir();
                String intern3 = m3945("\uf17a䖢럲ﾖ\uf131䗩럋\uffd0\uf116䗣럒ﾚ\uf127䖣").intern();
                if (externalCacheDir3 == null) {
                    str = App.d().getCacheDir().getAbsolutePath() + intern3;
                    break;
                } else {
                    str = externalCacheDir3.getAbsolutePath() + intern3;
                    break;
                }
            case 21:
                str = f4837e + f4833a + m3945("\uf105䗾럋ﾕ\uf130䗯럐\uffd0").intern();
                break;
            case 22:
                str = f4837e + f4833a + m3945("\uf116䗣럒ﾚ\uf127䗅량ﾘ\uf17a").intern();
                break;
            case 23:
                str = f4837e + f4833a + m3945("\uf116䗹럗ﾋ\uf13a䗡럧ﾐ\uf123䗩럖\uffd0").intern();
                break;
        }
        if (str != null) {
            File file = new File(str);
            if (!file.exists()) {
                o0.d(m3945("\uf118䗭럏ﾚ\uf111䗥럖").intern(), "" + i2 + m3945("\uf10a").intern() + file.mkdirs());
            }
        }
        return str;
    }

    /* renamed from: ًٌٌٍُُُُُِّْٕٖٜٖٟٕٜٟٜٜٕٔٝٚٚٗٛٔٛٓٝٚٙٝٝٗ٘ٚ  reason: not valid java name and contains not printable characters */
    private static String m3945(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 61781));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17804));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47012));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٌٌٍٍٍٍٍََََُُِِّّْٖٕٟٕٖٜٛٚٞٚٓٛٛٞٚٔ  reason: not valid java name and contains not printable characters */
    private static int m3946(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2140022815;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
