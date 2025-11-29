package com.duoduo.util;

import android.annotation.SuppressLint;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: FileUtil.java */
@SuppressLint({"DefaultLocale"})
/* loaded from: classes.dex */
public class o {
    public static final int FILE_TYPE_APK = 5;
    public static final int FILE_TYPE_AUDIO = 2;
    public static final int FILE_TYPE_CHM = 15;
    public static final int FILE_TYPE_EBOOK = 13;
    public static final int FILE_TYPE_EXCEL = 10;
    public static final int FILE_TYPE_FOLDER = 1;
    public static final int FILE_TYPE_HTML = 8;
    public static final int FILE_TYPE_IMAGE = 3;
    public static final int FILE_TYPE_NORMAL = 0;
    public static final int FILE_TYPE_PDF = 12;
    public static final int FILE_TYPE_PPT = 11;
    public static final int FILE_TYPE_TORRENT = 14;
    public static final int FILE_TYPE_TXT = 6;
    public static final int FILE_TYPE_VIDEO = 4;
    public static final int FILE_TYPE_WORD = 9;
    public static final int FILE_TYPE_ZIP = 7;
    public static final int Operation_Merge = 1;
    public static final int Operation_Merge_And_Overwrite = 2;
    public static final int Operation_Ski_All = 0;

    /* renamed from: a  reason: collision with root package name */
    private static String f4882a = ".folder.";
    public static final String[] soundSuffixArray = {m3985("\uf5c4\ue04c䢎").intern(), m3985("\uf5de\ue05d䣋").intern(), m3985("\uf5c6\ue05b䣚").intern(), m3985("\uf5c4\ue055䣙ﾖ").intern()};
    public static final String[] imageSuffixArray = {m3985("\uf5c3\ue04c䣚").intern(), m3985("\uf5c3\ue04c䣘ﾘ").intern(), m3985("\uf5d9\ue052䣚").intern(), m3985("\uf5cb\ue051䣍").intern(), m3985("\uf5ce\ue055䣛").intern()};
    public static final String[] videoSuffixArray = {m3985("\uf5c4\ue04c䢉").intern(), m3985("\uf5c8\ue04a䣔").intern(), m3985("\uf5db\ue051䣋ﾝ").intern(), m3985("\uf5cf\ue050䣋").intern(), m3985("\uf5c4\ue057䣋").intern(), m3985("\uf5de\ue051䣋").intern()};
    public static final String[] apkSuffixArray = {m3985("\uf5c8\ue04c䣖").intern()};
    public static final String[] txtSuffixArray = {m3985("\uf5dd\ue044䣉").intern(), m3985("\uf5d1\ue051䣑").intern(), m3985("\uf5c3\ue05d䣋ﾞ").intern(), m3985("\uf5ca").intern(), m3985("\uf5ca\ue04c䣍").intern(), m3985("\uf5d9\ue045").intern(), m3985("\uf5c5\ue053䣚").intern(), m3985("\uf5ca\ue04f").intern(), m3985("\uf5c3\ue04f䣒ﾑ").intern()};
    public static final String[] zipSuffixArray = {m3985("\uf5d3\ue055䣍").intern(), m3985("\uf5db\ue05d䣏").intern(), m3985("\uf5ce\ue046").intern(), m3985("\uf59e\ue046").intern(), m3985("\uf5c3\ue05d䣏").intern(), m3985("\uf5c0\ue051䣚").intern(), m3985("\uf5dd\ue05d䣏").intern()};
    public static final String[] wordSuffixArray = {m3985("\uf5cd\ue053䣞").intern(), m3985("\uf5cd\ue053䣞ﾇ").intern()};
    public static final String[] pptSuffixArray = {m3985("\uf5d9\ue04c䣉").intern(), m3985("\uf5d9\ue04c䣉ﾇ").intern()};
    public static final String[] excelSuffixArray = {m3985("\uf5d1\ue04f䣑").intern(), m3985("\uf5d1\ue04f䣑ﾇ").intern()};
    public static final String[] htmlSuffixArray = {m3985("\uf5c1\ue048䣐ﾓ").intern(), m3985("\uf5c1\ue048䣐").intern(), m3985("\uf5c3\ue04f䣍").intern(), m3985("\uf5c8\ue04f䣍").intern(), m3985("\uf5d9\ue054䣍").intern()};
    public static final String[] pdfSuffixArray = {m3985("\uf5d9\ue058䣛").intern()};
    public static final String[] torrentSuffixArray = {m3985("\uf5dd\ue053䣏ﾍ\uf5cc\ue052䣉").intern()};
    public static final String[] chmSuffixArray = {m3985("\uf5ca\ue054䣐").intern()};
    public static final String[] ebookSuffixArray = {m3985("\uf5cc\ue04c䣈ﾝ").intern(), m3985("\uf5ca\ue05d䣗").intern(), m3985("\uf5cc\ue05e䣖ￍ").intern(), m3985("\uf5cc\ue05e䣖ￌ").intern(), m3985("\uf5dc\ue051䣙").intern()};

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class a extends AsyncTask<String, Long, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f4883a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f4884b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f4885c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f4886d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileUtil.java */
        /* renamed from: com.duoduo.util.o$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0110a extends j {
            C0110a() {
            }

            /* renamed from: ٌٌٌٌٌٍَُُّّْْٖٕٜٕٟٕٟٕٟٟٜ٘ٛٚٓ٘ٔٛ٘ٛٝٔٞ٘ٝٝٚ  reason: not valid java name and contains not printable characters */
            private static String m3989(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 39113));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 39008));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64644));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٍَُِِِِِِّْٖٝٚٗٞٙٚٔٚٞٔٝٗٝٔٙٙٓٗ٘ٗٝ٘ٛٓٔ  reason: not valid java name and contains not printable characters */
            private static int m3990(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1072631821;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.duoduo.util.o.j
            public void a(int i2) {
                this.f4918c += i2;
                a.this.publishProgress(Long.valueOf(this.f4918c), Long.valueOf(this.f4919d));
            }
        }

        a(i iVar, File file, File file2, Context context) {
            this.f4883a = iVar;
            this.f4884b = file;
            this.f4885c = file2;
            this.f4886d = context;
        }

        /* renamed from: ًٌٌٍََِِِْْْٜٖٜٖٜٟٜٟٔٓٚٚٝٛٔٓٞٝٙٔٗٝٝٞٗٞٓٝ  reason: not valid java name and contains not printable characters */
        private static String m3987(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24022));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 48641));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39804));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍِِِّّْٟٖٟٜٞٞٗٙٚٚ٘ٚٝٛٔٔٞٞٓٗٚٙٝٛٓٔٙ٘  reason: not valid java name and contains not printable characters */
        private static int m3988(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-3526316);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            C0110a aVar;
            if (this.f4883a != null) {
                aVar = new C0110a();
                aVar.f4919d = o.a(this.f4884b, false);
            } else {
                aVar = null;
            }
            return Boolean.valueOf(o.c(this.f4884b, this.f4885c, 2, this.f4886d, aVar));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onProgressUpdate(Long... lArr) {
            this.f4883a.a(lArr[0].longValue(), lArr[1].longValue());
            super.onProgressUpdate(lArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4883a == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4883a.a();
            } else {
                this.f4883a.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class b extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File[] f4888a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f4889b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i f4890c;

        b(File[] fileArr, Context context, i iVar) {
            this.f4888a = fileArr;
            this.f4889b = context;
            this.f4890c = iVar;
        }

        /* renamed from: ًًًًٌٌَُْٜٟٕٜٖٟٓٓٞٞٞٚٚٙٚٔٔ٘ٚٓ٘ٝٚٗٛٓٛٓ٘ٙٝ  reason: not valid java name and contains not printable characters */
        private static String m3991(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 16173));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 24253));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24520));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍٍُِِِّّّْْْٟٜٟٜٕٟٟٟٜٙٛٙٛٔٞٝٔٙٔٓٗ٘ٞٝٛٞ  reason: not valid java name and contains not printable characters */
        private static int m3992(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-649681154);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(o.a(this.f4888a, this.f4889b));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4890c == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4890c.a();
            } else {
                this.f4890c.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class c extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f4891a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f4892b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f4893c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i f4894d;

        c(File file, File file2, Context context, i iVar) {
            this.f4891a = file;
            this.f4892b = file2;
            this.f4893c = context;
            this.f4894d = iVar;
        }

        /* renamed from: ًٌٌََُُُِِِّٖٟٟٕٕٕٜٕٜٕٜٔٝٝٔٛ٘ٗٙٓٙٞٞٔٛٓٙٓ  reason: not valid java name and contains not printable characters */
        private static int m3993(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1695807829);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍَََُِِّْْٟٟٖٟٟٛٗٙ٘ٞٗٗٗٞ٘ٞٙ٘ٙٓٓٔ٘ٝٗٙ  reason: not valid java name and contains not printable characters */
        private static String m3994(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 41160));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33857));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 39018));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(o.b(this.f4891a, this.f4892b, 2, this.f4893c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4894d == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4894d.a();
            } else {
                this.f4894d.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class d extends AsyncTask<String, Long, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f4895a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f4896b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f4897c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f4898d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileUtil.java */
        /* loaded from: classes.dex */
        public class a extends j {
            a() {
            }

            /* renamed from: ًًًٌٌٌٌٍٍَُِِِّْْٜٕٖٟٖٟٕٙٚٔٓٚٓٔٙ٘ٛٔٓٝٚٚٛ  reason: not valid java name and contains not printable characters */
            private static String m3997(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 14616));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48384));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 64147));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍََُُُِِّّْْْْٜٟٟٜٖٕٛٞٛ٘ٚٗٔٝٙٞٙٓ٘ٓ٘ٚٞ  reason: not valid java name and contains not printable characters */
            private static int m3998(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 470637229;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.duoduo.util.o.j
            public void a(int i2) {
                this.f4918c += i2;
                d.this.publishProgress(Long.valueOf(this.f4918c), Long.valueOf(this.f4919d));
            }
        }

        d(i iVar, File file, File file2, Context context) {
            this.f4895a = iVar;
            this.f4896b = file;
            this.f4897c = file2;
            this.f4898d = context;
        }

        /* renamed from: ًًًًٌٍََُُِِّّْْْْٖٟٖٜٕٟٖٕٔٔٗٝٓٔٛٗٔٓٔٚٓٛ  reason: not valid java name and contains not printable characters */
        private static int m3995(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1665447789);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٍٍٍََََُّّّّّْٜٖٟٟٖٕٖٔٗٗٔٔٗٗٝٛٚٝٛٗٗ  reason: not valid java name and contains not printable characters */
        private static String m3996(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52833));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 60108));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52237));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            a aVar;
            if (this.f4895a != null) {
                aVar = new a();
                aVar.f4919d = o.a(this.f4896b, false);
            } else {
                aVar = null;
            }
            return Boolean.valueOf(o.b(this.f4896b, this.f4897c, 2, this.f4898d, aVar));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onProgressUpdate(Long... lArr) {
            this.f4895a.a(lArr[0].longValue(), lArr[1].longValue());
            super.onProgressUpdate(lArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4895a == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4895a.a();
            } else {
                this.f4895a.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class e extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f4900a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Context f4901b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ i f4902c;

        e(File file, Context context, i iVar) {
            this.f4900a = file;
            this.f4901b = context;
            this.f4902c = iVar;
        }

        /* renamed from: ًًٌٌٍٍُُُِِِّّْْٜٜٕٟٜٖٖٕٖٕٜٙٙٗٞ٘ٓٚٓٛٝٛٝٝ  reason: not valid java name and contains not printable characters */
        private static int m3999(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-782381075);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍٍٍٍَََُُِِِّّّْْْْٟٖٟٕٟٕٟٓٝ٘٘ٝ٘ٙ  reason: not valid java name and contains not printable characters */
        private static String m4000(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 56040));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 47243));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8176));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(o.b(this.f4900a, this.f4901b));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4902c == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4902c.a();
            } else {
                this.f4902c.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class f extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File f4903a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f4904b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f4905c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i f4906d;

        f(File file, File file2, Context context, i iVar) {
            this.f4903a = file;
            this.f4904b = file2;
            this.f4905c = context;
            this.f4906d = iVar;
        }

        /* renamed from: ًًًًًٌٌٌٍٍَََُُُُّّّْٕٟٟٕٔٛٙ٘ٛٔٔ٘ٞٚٔٞٚٚٗ  reason: not valid java name and contains not printable characters */
        private static String m4001(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60731));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 53394));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 49600));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٌٍََُُُُِِِّّٕٖٜٟٕٜٓٛٓٓٝ٘ٓٛٗ٘ٚٞٔٚٗ  reason: not valid java name and contains not printable characters */
        private static int m4002(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1482088178;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(o.a(this.f4903a, this.f4904b, 2, this.f4905c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4906d == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4906d.a();
            } else {
                this.f4906d.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class g extends AsyncTask<String, Long, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ i f4907a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File[] f4908b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ File f4909c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ Context f4910d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: FileUtil.java */
        /* loaded from: classes.dex */
        public class a extends j {
            a() {
            }

            /* renamed from: ٌٌٍَََُُُُُُِِِِْْٟٜٖٜٖٕٟ٘ٝٞٙٝٛٓٛٚٛٛ٘ٝٝٓ  reason: not valid java name and contains not printable characters */
            private static String m4005(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 22352));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 8250));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 63652));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٍََََُُِّْٟٖٜٟٖٕٕٓٚ٘٘ٔٗٔٙ٘ٝٛٛٞٓ٘ٔٚٙٝٙ  reason: not valid java name and contains not printable characters */
            private static int m4006(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-171531845);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // com.duoduo.util.o.j
            public void a(int i2) {
                this.f4918c += i2;
                g.this.publishProgress(Long.valueOf(this.f4918c), Long.valueOf(this.f4919d));
            }
        }

        g(i iVar, File[] fileArr, File file, Context context) {
            this.f4907a = iVar;
            this.f4908b = fileArr;
            this.f4909c = file;
            this.f4910d = context;
        }

        /* renamed from: ًًٌٌٌٍََُُُُِِّْْٟٜٜٟٖٟٔٞٗٗ٘ٚٙٙٓ٘ٓٝٛٝٔٗٛ  reason: not valid java name and contains not printable characters */
        private static String m4003(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 38878));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57246));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37737));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٍٍُُِِّّْْٖٟٖٕٕٟٜٝ٘ٙٚٛٙٝٗٓٓٚٝٛٞٗٚ٘ٛٝ  reason: not valid java name and contains not printable characters */
        private static int m4004(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-120786574);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            a aVar;
            if (this.f4907a != null) {
                aVar = new a();
                aVar.f4919d = o.a(this.f4908b, false);
            } else {
                aVar = null;
            }
            return Boolean.valueOf(o.a(this.f4908b, this.f4909c, 2, this.f4910d, aVar));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onProgressUpdate(Long... lArr) {
            this.f4907a.a(lArr[0].longValue(), lArr[1].longValue());
            super.onProgressUpdate(lArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4907a == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4907a.a();
            } else {
                this.f4907a.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    class h extends AsyncTask<String, Integer, Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ File[] f4912a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ File f4913b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ Context f4914c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ i f4915d;

        h(File[] fileArr, File file, Context context, i iVar) {
            this.f4912a = fileArr;
            this.f4913b = file;
            this.f4914c = context;
            this.f4915d = iVar;
        }

        /* renamed from: ٌٌٍَََََُُِِْْْٕ٘ٝٝٛٓٚ٘ٚٙٞٞ٘ٝٛٞ٘ٝٛٗٙٓٓٛٙ  reason: not valid java name and contains not printable characters */
        private static int m4007(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1924450957);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍَََُُِِّٜٟٖٖٕٕٕٛٓٔٙٝٝٓٛٝٗ٘ٗٝٙ٘ٓٔٔٙٔ  reason: not valid java name and contains not printable characters */
        private static String m4008(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3184));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33062));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56333));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Boolean doInBackground(String... strArr) {
            return Boolean.valueOf(o.a(this.f4912a, this.f4913b, 2, this.f4914c));
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Boolean bool) {
            super.onPostExecute(bool);
            if (this.f4915d == null) {
                return;
            }
            if (bool.booleanValue()) {
                this.f4915d.a();
            } else {
                this.f4915d.onError("");
            }
        }
    }

    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public interface i {
        /* renamed from: ًًًٌٍٍَََُُُِِّّٖٟٟٝٚٚٚٚٓٓٞٝٗ٘ٛٔٙٞٞٗٝٛٓٔ  reason: not valid java name and contains not printable characters */
        private static String m4009(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 857));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11618));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43575));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌََََِِِّّْٖٜٕٜٗٛ٘ٗٛٛٙٗٝٝٝٛٙ٘ٓٝٝٛٔٞٚٝٔ  reason: not valid java name and contains not printable characters */
        private static int m4010(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1720117586);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void a(long j2, long j3);

        void onError(String str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FileUtil.java */
    /* loaded from: classes.dex */
    public static class j {

        /* renamed from: a  reason: collision with root package name */
        public boolean f4916a = false;

        /* renamed from: b  reason: collision with root package name */
        public boolean f4917b = false;

        /* renamed from: c  reason: collision with root package name */
        public long f4918c = 0;

        /* renamed from: d  reason: collision with root package name */
        public long f4919d = 0;

        j() {
        }

        /* renamed from: ًٌٌَََُُُِِِِّّْٜٖٜٖٜٖٕٚٞ٘ٚٔٗٙٙٛٝٔٓٙٔٗٝٛ  reason: not valid java name and contains not printable characters */
        private static int m4011(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-616521910);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍُُُِِْْٕٖٖٟٕٜٕٕٕٓٛٔٙٙ٘٘ٙٚٓٙٔٗٝٓٞٚٗ  reason: not valid java name and contains not printable characters */
        private static String m4012(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 44656));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 28558));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53194));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(int i2) {
        }
    }

    public static String a() {
        return "";
    }

    public static String b(String str) {
        return str.replace(m3985("\uf589").intern(), m3985("\uf5f5\ue01c").intern()).replace(m3985("\uf58e").intern(), m3985("\uf5f5\ue01b").intern());
    }

    public static boolean c(File file, File file2) {
        return b(file2, file);
    }

    public static File d(File file, Context context) {
        String path = context.getExternalCacheDir().getPath();
        File file2 = new File(path, n.b(file.getAbsolutePath(), m3985("\uf5e4\ue078䢈").intern()).substring(0, 12) + m3985("\uf5f6").intern() + file.getName());
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        m0.a(m3985("\uf5ca\ue04c䢝ￒ\uf5cf\ue01c").intern() + b(file.getAbsolutePath()) + m3985("\uf589").intern() + b(file2.getAbsolutePath()), true);
        StringBuilder sb = new StringBuilder();
        sb.append(m3985("\uf5ca\ue054䣐ﾐ\uf5cd\ue01c䢊\uffc8\uf59e\ue01c").intern());
        sb.append(b(file2.getAbsolutePath()));
        m0.a(sb.toString(), true);
        return file2;
    }

    public static long e(File file) {
        return a(file, true);
    }

    public static String f(File file) {
        String str = "";
        if (file.isDirectory()) {
            return str;
        }
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(m3985("\uf587").intern());
        if (lastIndexOf >= 0) {
            str = name.substring(lastIndexOf + 1);
        }
        return str.toLowerCase();
    }

    public static int g(File file) {
        if (file.isDirectory()) {
            return 1;
        }
        String f2 = f(file);
        if (a(apkSuffixArray, f2)) {
            return 5;
        }
        if (a(imageSuffixArray, f2)) {
            return 3;
        }
        if (a(soundSuffixArray, f2)) {
            return 2;
        }
        if (a(videoSuffixArray, f2)) {
            return 4;
        }
        if (a(txtSuffixArray, f2)) {
            return 6;
        }
        if (a(zipSuffixArray, f2)) {
            return 7;
        }
        if (a(wordSuffixArray, f2)) {
            return 9;
        }
        if (a(pptSuffixArray, f2)) {
            return 11;
        }
        if (a(excelSuffixArray, f2)) {
            return 10;
        }
        if (a(pdfSuffixArray, f2)) {
            return 12;
        }
        if (a(ebookSuffixArray, f2)) {
            return 13;
        }
        if (a(torrentSuffixArray, f2)) {
            return 14;
        }
        if (a(chmSuffixArray, f2)) {
            return 15;
        }
        return a(htmlSuffixArray, f2) ? 8 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0086, code lost:
        if (r1 == null) goto L_0x0089;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.graphics.Bitmap h(java.io.File r9) {
        /*
            r0 = 0
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: all -> 0x007e, Exception -> 0x0081
            r1.<init>(r9)     // Catch: all -> 0x007e, Exception -> 0x0081
            int r9 = r1.available()     // Catch: Exception -> 0x007c, all -> 0x008a
            r2 = 204800(0x32000, float:2.86986E-40)
            if (r2 <= r9) goto L_0x0013
            int r2 = r1.available()     // Catch: Exception -> 0x007c, all -> 0x008a
        L_0x0013:
            byte[] r9 = new byte[r2]     // Catch: Exception -> 0x007c, all -> 0x008a
            r3 = 0
            r1.read(r9, r3, r2)     // Catch: Exception -> 0x007c, all -> 0x008a
            java.lang.String r2 = "\uf5e0\ue078䢎"
            java.lang.String r2 = m3985(r2)     // Catch: Exception -> 0x007c, all -> 0x008a
            java.lang.String r2 = r2.intern()     // Catch: Exception -> 0x007c, all -> 0x008a
            byte[] r2 = r2.getBytes()     // Catch: Exception -> 0x007c, all -> 0x008a
            r4 = 512(0x200, float:7.175E-43)
            r5 = 1
            int r2 = a(r2, r9, r5, r4)     // Catch: Exception -> 0x007c, all -> 0x008a
            r6 = -1
            if (r2 != r6) goto L_0x0035
            r1.close()     // Catch: Exception -> 0x0034
        L_0x0034:
            return r0
        L_0x0035:
            java.lang.String r2 = "\uf5e8\ue06c䣴ﾼ"
            java.lang.String r2 = m3985(r2)     // Catch: Exception -> 0x007c, all -> 0x008a
            java.lang.String r2 = r2.intern()     // Catch: Exception -> 0x007c, all -> 0x008a
            byte[] r2 = r2.getBytes()     // Catch: Exception -> 0x007c, all -> 0x008a
            int r2 = a(r2, r9, r5, r4)     // Catch: Exception -> 0x007c, all -> 0x008a
            if (r2 == r6) goto L_0x0078
            r2 = 2
            byte[] r4 = new byte[r2]     // Catch: Exception -> 0x007c, all -> 0x008a
            r4[r3] = r6     // Catch: Exception -> 0x007c, all -> 0x008a
            r7 = -5
            r4[r5] = r7     // Catch: Exception -> 0x007c, all -> 0x008a
            int r4 = a(r4, r9)     // Catch: Exception -> 0x007c, all -> 0x008a
            byte[] r7 = new byte[r2]     // Catch: Exception -> 0x007c, all -> 0x008a
            r7[r3] = r6     // Catch: Exception -> 0x007c, all -> 0x008a
            r8 = -40
            r7[r5] = r8     // Catch: Exception -> 0x007c, all -> 0x008a
            int r7 = a(r7, r9)     // Catch: Exception -> 0x007c, all -> 0x008a
            byte[] r8 = new byte[r2]     // Catch: Exception -> 0x007c, all -> 0x008a
            r8[r3] = r6     // Catch: Exception -> 0x007c, all -> 0x008a
            r6 = -39
            r8[r5] = r6     // Catch: Exception -> 0x007c, all -> 0x008a
            int r4 = b(r8, r9, r5, r4)     // Catch: Exception -> 0x007c, all -> 0x008a
            int r4 = r4 + r2
            byte[] r9 = a(r7, r4, r9)     // Catch: Exception -> 0x007c, all -> 0x008a
            int r2 = r9.length     // Catch: Exception -> 0x007c, all -> 0x008a
            android.graphics.Bitmap r9 = android.graphics.BitmapFactory.decodeByteArray(r9, r3, r2)     // Catch: Exception -> 0x007c, all -> 0x008a
            r0 = r9
        L_0x0078:
            r1.close()     // Catch: Exception -> 0x0089
            goto L_0x0089
        L_0x007c:
            r9 = move-exception
            goto L_0x0083
        L_0x007e:
            r9 = move-exception
            r1 = r0
            goto L_0x008b
        L_0x0081:
            r9 = move-exception
            r1 = r0
        L_0x0083:
            r9.printStackTrace()     // Catch: all -> 0x008a
            if (r1 == 0) goto L_0x0089
            goto L_0x0078
        L_0x0089:
            return r0
        L_0x008a:
            r9 = move-exception
        L_0x008b:
            if (r1 == 0) goto L_0x0090
            r1.close()     // Catch: Exception -> 0x0090
        L_0x0090:
            goto L_0x0092
        L_0x0091:
            throw r9
        L_0x0092:
            goto L_0x0091
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.o.h(java.io.File):android.graphics.Bitmap");
    }

    public static String i(File file) {
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(m3985("\uf587").intern());
        return (lastIndexOf < 0 || lastIndexOf >= name.length() + (-1)) ? name : name.substring(0, lastIndexOf);
    }

    public static int j(File file) {
        if (file == null) {
            throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        } else if (!file.exists()) {
            throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue058䣒ﾚ\uf5da\ue01c䣓ﾐ\uf5dd\ue01c䣘ﾇ\uf5c0\ue04f䣉").intern());
        } else if (!file.isFile()) {
            return b(file, false, true);
        } else {
            throw new ClassCastException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue055䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5c8\ue01c䣙ﾖ\uf5db\ue059䣞ﾋ\uf5c6\ue04e䣄").intern());
        }
    }

    public static boolean k(File file) {
        return c(file, Environment.getExternalStorageDirectory()) || c(file, new File(m3985("\uf586\ue04f䣉ﾐ\uf5db\ue05d䣚ﾚ\uf586\ue059䣐ﾊ\uf5c5\ue05d䣉ﾚ\uf5cd\ue013䣑ﾚ\uf5ce\ue05d䣞ﾆ").intern())) || c(file, new File(m3985("\uf586\ue04f䣉ﾐ\uf5db\ue05d䣚ﾚ\uf586\ue059䣅ﾋ\uf5f6\ue04f䣙").intern()));
    }

    public static boolean l(File file) throws IOException {
        if (file.getParent() != null) {
            file = new File(file.getParentFile().getCanonicalFile(), file.getName());
        }
        return !file.getCanonicalFile().equals(file.getAbsoluteFile());
    }

    public static void m(File file) {
    }

    /* renamed from: ًٍٍَُِّّّٕٖٕٜٖٜٕٖٕٔٓ٘ٓٙٔٔٞٓٚٗٓٛٔٔٚٙٛٙٛٙٙ  reason: not valid java name and contains not printable characters */
    private static String m3985(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62889));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 57404));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 18621));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌَََُِِّّْٜٜٕٜٕٟٜٖٟٖٚٗٛ٘ٚٛٙٙٓٓٙٓٔٓٓٗ٘ٛ  reason: not valid java name and contains not printable characters */
    private static int m3986(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-772142809);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(File[] fileArr, String str, Context context) {
        String str2;
        int i2;
        String str3;
        File file;
        Object obj;
        if (str != null) {
            String trim = str.trim();
            if (!trim.equals("") && fileArr != null && fileArr.length > 0) {
                String[] strArr = new String[fileArr.length];
                int i3 = 1;
                if (fileArr.length == 1) {
                    File file2 = fileArr[0];
                    if (file2.getParent() != null) {
                        File file3 = new File(file2.getParent(), trim);
                        file2.renameTo(file3);
                        strArr[0] = file3.getAbsolutePath();
                    }
                } else {
                    HashMap hashMap = new HashMap();
                    int i4 = 0;
                    while (i4 < fileArr.length) {
                        File file4 = fileArr[i4];
                        if (file4.isDirectory()) {
                            str2 = f4882a;
                        } else {
                            str2 = f(file4);
                        }
                        if (hashMap.containsKey(str2)) {
                            i2 = ((Integer) hashMap.get(str2)).intValue();
                        } else {
                            i2 = a(fileArr, str2) ? 0 : -1;
                        }
                        while (true) {
                            i2 += i3;
                            if (i2 == 0) {
                                str3 = trim;
                            } else {
                                str3 = trim + m3985("\uf589\ue014").intern() + i2 + m3985("\uf580").intern();
                            }
                            String parent = file4.getParent();
                            StringBuilder sb = new StringBuilder();
                            sb.append(str3);
                            if (f4882a.equals(str2)) {
                                obj = "";
                            } else if (str2.length() > 0) {
                                obj = m3985("\uf587").intern() + str2;
                            } else {
                                obj = 0;
                            }
                            sb.append(obj);
                            file = new File(parent, sb.toString());
                            if (!file.exists()) {
                                break;
                            }
                            i3 = 1;
                        }
                        hashMap.put(str2, Integer.valueOf(i2));
                        file4.renameTo(file);
                        strArr[i4] = file.getAbsolutePath();
                        i4++;
                        i3 = 1;
                    }
                }
                if (context != null) {
                    MediaScannerConnection.scanFile(context, strArr, null, null);
                }
            }
        }
    }

    public static boolean b(File file, File file2) {
        String intern = m3985("\uf586").intern();
        try {
            String canonicalPath = file.getCanonicalPath();
            String canonicalPath2 = file2.getCanonicalPath();
            if (canonicalPath.equals(intern)) {
                return canonicalPath2.length() > 1;
            }
            if (canonicalPath.lastIndexOf(intern) != canonicalPath.length() - 1) {
                canonicalPath = canonicalPath + intern;
            }
            return canonicalPath2.length() > canonicalPath.length() && canonicalPath2.indexOf(canonicalPath) == 0;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean c(File file, File file2, int i2, Context context, j jVar) {
        boolean z;
        if (!a(file, file2, i2)) {
            z = false;
        } else if (file.equals(file2)) {
            if (jVar != null) {
                jVar.f4916a = true;
                jVar.f4917b = true;
            }
            return true;
        } else if (file.isFile()) {
            z = a(file, file2, i2, jVar);
        } else {
            z = b(file, file2, i2, jVar);
        }
        if (context != null) {
            MediaScannerConnection.scanFile(context, new String[]{file2.getAbsolutePath()}, null, null);
        }
        if (jVar != null) {
            jVar.f4916a = true;
            jVar.f4917b = z;
        }
        return z;
    }

    public static Runnable b(File file, File file2, Context context, i iVar) {
        new a(iVar, file, file2, context).execute("");
        return null;
    }

    public static boolean b(File file, File file2, int i2, Context context, j jVar) {
        if (file == null || file2 == null) {
            throw new NullPointerException(file == null ? m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059").intern() : m3985("\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        } else if (file.exists()) {
            return a(new File[]{file}, file2, i2, context, jVar);
        } else {
            throw new NullPointerException(m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059䢝ﾛ\uf5c6\ue059䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5cc\ue044䣔ﾌ\uf5dd").intern());
        }
    }

    public static Runnable d(File file, File file2, Context context, i iVar) {
        new c(file, file2, context, iVar).execute("");
        return null;
    }

    public static Runnable c(File file, File file2, Context context, i iVar) {
        new f(file, file2, context, iVar).execute("");
        return null;
    }

    @SuppressLint({"NewApi"})
    public static Bitmap d(File file) {
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            byte[] embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
            if (embeddedPicture != null) {
                return BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Bitmap c(File file, Context context) {
        int g2 = g(file);
        if (g2 != 2) {
            if (g2 == 3) {
                return a(file, 96, 96);
            }
            if (g2 == 4) {
                return b(file, 96, 96);
            }
            if (g2 == 5) {
                return a(context, file.getAbsolutePath());
            }
        } else if (f(file).equals(m3985("\uf5c4\ue04c䢎").intern())) {
            if (Build.VERSION.SDK_INT >= 10) {
                return d(file);
            }
            return h(file);
        }
        return null;
    }

    public static boolean b(File file, File file2, int i2, Context context) {
        boolean z;
        if (!a(file, file2, i2)) {
            z = false;
        } else if (file.equals(file2)) {
            return true;
        } else {
            if (file.isFile()) {
                z = b(file, file2, i2);
            } else {
                z = c(file, file2, i2);
            }
        }
        if (context != null) {
            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath(), file2.getAbsolutePath()}, null, null);
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0021, code lost:
        if (r8.isFile() != false) goto L_0x0023;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean c(java.io.File r7, java.io.File r8, int r9) {
        /*
            boolean r0 = r8.exists()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0024
            if (r9 == 0) goto L_0x0023
            if (r9 == r1) goto L_0x001d
            r0 = 2
            if (r9 == r0) goto L_0x0010
            return r2
        L_0x0010:
            boolean r0 = r8.isFile()
            if (r0 == 0) goto L_0x0024
            boolean r0 = a(r8)
            if (r0 != 0) goto L_0x0024
            return r2
        L_0x001d:
            boolean r0 = r8.isFile()
            if (r0 == 0) goto L_0x0024
        L_0x0023:
            return r2
        L_0x0024:
            boolean r0 = r8.exists()
            if (r0 == 0) goto L_0x005b
            java.io.File[] r7 = r7.listFiles()
            if (r7 == 0) goto L_0x005a
            r0 = 0
        L_0x0031:
            int r3 = r7.length
            if (r0 >= r3) goto L_0x005a
            r3 = r7[r0]
            java.io.File r4 = new java.io.File
            java.lang.String r5 = r8.getAbsolutePath()
            java.lang.String r6 = r3.getName()
            r4.<init>(r5, r6)
            boolean r5 = r3.isDirectory()
            if (r5 == 0) goto L_0x0050
            boolean r3 = c(r3, r4, r9)
            if (r3 != 0) goto L_0x0057
            return r2
        L_0x0050:
            boolean r3 = b(r3, r4, r9)
            if (r3 != 0) goto L_0x0057
            return r2
        L_0x0057:
            int r0 = r0 + 1
            goto L_0x0031
        L_0x005a:
            return r1
        L_0x005b:
            boolean r7 = r7.renameTo(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.o.c(java.io.File, java.io.File, int):boolean");
    }

    public static Runnable b(File[] fileArr, File file, Context context, i iVar) {
        new h(fileArr, file, context, iVar).execute("");
        return null;
    }

    public static boolean b(File file, Context context) {
        if (file != null) {
            boolean z = false;
            String[] strArr = {file.getAbsolutePath()};
            if (file.isFile()) {
                z = file.delete();
            }
            if (file.isDirectory()) {
                z = b(file);
            }
            if (context != null) {
                MediaScannerConnection.scanFile(context, strArr, null, null);
            }
            return z;
        }
        throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue055䣎\uffdf\uf5c7\ue049䣑ﾓ").intern());
    }

    private static boolean a(File[] fileArr, String str) {
        int i2 = 0;
        for (File file : fileArr) {
            if (!str.equals(f4882a) ? f(file).equals(str) : file.isDirectory()) {
                i2++;
            }
            if (i2 > 1) {
                return true;
            }
        }
        return false;
    }

    public static Bitmap b(File file, int i2, int i3) {
        if (i2 > 96 || i3 > 96) {
            return ThumbnailUtils.extractThumbnail(ThumbnailUtils.createVideoThumbnail(file.getAbsolutePath(), 1), i2, i3, 2);
        }
        if (i2 == 96 && i3 == 96) {
            return ThumbnailUtils.createVideoThumbnail(file.getAbsolutePath(), 3);
        }
        return ThumbnailUtils.extractThumbnail(ThumbnailUtils.createVideoThumbnail(file.getAbsolutePath(), 3), i2, i3, 2);
    }

    public static File[] a(String str) {
        String intern = m3985("\uf586").intern();
        if (str.lastIndexOf(intern) != str.length() - 1) {
            str = str + intern;
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArr = null;
        try {
            BufferedReader a2 = m0.a(m3985("\uf5e0\ue07a䣮ￂ\uf58e\ue036䢚ￄ\uf5ea\ue069䣯ﾻ\uf5e0\ue06e䢀\uffd8").intern() + b(str) + m3985("\uf58e\ue007䣛ﾐ\uf5db\ue01c䣔\uffdf\uf5c0\ue052䢝ﾟ\uf5c5\ue04f䢝ￛ\uf5ea\ue069䣯ﾻ\uf5e0\ue06e䣝ￄ\uf589\ue058䣒\uffdf\uf5cc\ue05f䣕ﾐ\uf589\ue01e䢙ﾼ\uf5fc\ue06e䣹ﾶ\uf5fb\ue018䣔\uffdd\uf592\ue01c䣙ﾐ\uf5c7\ue059").intern(), true);
            while (true) {
                String readLine = a2.readLine();
                if (readLine == null) {
                    break;
                }
                arrayList.add(new File(readLine));
            }
            fileArr = new File[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                fileArr[i2] = (File) arrayList.get(i2);
            }
        } catch (Exception e2) {
            Log.e(m3985("\uf5cf\ue055䣑ﾚ").intern(), e2.getMessage());
        }
        return fileArr;
    }

    private static boolean c(File file) {
        if (file != null) {
            return file.exists() ? file.isDirectory() : file.mkdirs();
        }
        throw new NullPointerException(m3985("\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
    }

    private static int b(byte[] bArr, byte[] bArr2, int i2, int i3) {
        if (i3 > bArr2.length) {
            try {
                throw new Exception(m3985("겎꺲⢆뇕郙").intern());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i4 = i3 - length; i4 >= 0; i4--) {
            for (int i5 = 0; i5 < length; i5++) {
                bArr3[i5] = bArr2[i4 + i5];
            }
            for (int i6 = 0; i6 < length && bArr3[i6] == bArr[i6]; i6++) {
                if (i6 == length - 1) {
                    return i4;
                }
            }
        }
        return -1;
    }

    private static int b(File file, boolean z, boolean z2) {
        File[] listFiles = file.listFiles();
        int i2 = 0;
        if (listFiles != null) {
            int i3 = 0;
            while (i2 < listFiles.length) {
                File file2 = listFiles[i2];
                if (z || !file2.isHidden()) {
                    i3 = file2.isDirectory() ? i3 + b(file2, z, z2) : i3 + 1;
                }
                i2++;
            }
            i2 = i3;
        }
        return z2 ? i2 + 1 : i2;
    }

    public static String a(String str, boolean z) {
        String intern = m3985("\uf5f5\ue018").intern();
        String replaceAll = str.replaceAll(intern, intern).replaceAll(m3985("\uf589").intern(), m3985("\uf5f5\ue01c").intern());
        String intern2 = m3985("\uf5f5\ue016").intern();
        String replaceAll2 = replaceAll.replaceAll(intern2, intern2);
        String intern3 = m3985("\uf5f5\ue003").intern();
        String replaceAll3 = replaceAll2.replaceAll(intern3, intern3);
        String intern4 = m3985("\uf5f5\ue060").intern();
        return replaceAll3.replaceAll(intern4, intern4).replaceAll(m3985("\uf597").intern(), m3985("\uf5f5\ue002").intern()).replaceAll(m3985("\uf58e").intern(), m3985("\uf5f5\ue01b").intern());
    }

    public static String a(long j2) {
        if (j2 >= 1073741824) {
            return String.format(m3985("\uf58c\ue012䢌ﾙ\uf589\ue07b䣿").intern(), Float.valueOf(((float) j2) / ((float) 1073741824)));
        }
        if (j2 >= d.l.b.a.a.DEFAULT_MAX_FILE_LENGTH) {
            float f2 = ((float) j2) / ((float) d.l.b.a.a.DEFAULT_MAX_FILE_LENGTH);
            return String.format(f2 > 100.0f ? m3985("\uf58c\ue012䢍ﾙ\uf589\ue071䣿").intern() : m3985("\uf58c\ue012䢌ﾙ\uf589\ue071䣿").intern(), Float.valueOf(f2));
        } else if (j2 < 1024) {
            return String.format(m3985("\uf58c\ue058䢝ﾽ").intern(), Long.valueOf(j2));
        } else {
            float f3 = ((float) j2) / ((float) 1024);
            return String.format(f3 > 100.0f ? m3985("\uf58c\ue012䢍ﾙ\uf589\ue077䣿").intern() : m3985("\uf58c\ue012䢌ﾙ\uf589\ue077䣿").intern(), Float.valueOf(f3));
        }
    }

    private static long b(File file, boolean z) {
        File[] listFiles;
        long j2;
        long j3 = 0;
        for (File file2 : file.listFiles()) {
            if (file2.isDirectory()) {
                j2 = b(file2, z);
            } else {
                j2 = file2.length();
            }
            j3 += j2;
        }
        return z ? j3 + file.length() : j3;
    }

    public static int a(File file, boolean z, boolean z2) {
        if (file == null) {
            throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        } else if (!file.exists()) {
            throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue058䣒ﾚ\uf5da\ue01c䣓ﾐ\uf5dd\ue01c䣘ﾇ\uf5c0\ue04f䣉").intern());
        } else if (!file.isFile()) {
            return b(file, z, z2);
        } else {
            throw new ClassCastException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue055䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5c8\ue01c䣙ﾖ\uf5db\ue059䣞ﾋ\uf5c6\ue04e䣄").intern());
        }
    }

    private static boolean b(File file) {
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                return file.delete();
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    if (!b(file2)) {
                        return false;
                    }
                } else if (!file2.delete()) {
                    return false;
                }
            }
            return file.delete();
        }
        throw new ClassCastException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue055䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5c8\ue01c䣙ﾖ\uf5db\ue059䣞ﾋ\uf5c6\ue04e䣄").intern());
    }

    public static int a(File[] fileArr, boolean z, boolean z2) {
        int i2 = 0;
        for (File file : fileArr) {
            if (file.isFile()) {
                i2++;
            } else if (file.isDirectory()) {
                i2 += a(file, z, z2);
            }
        }
        return i2;
    }

    public static long a(File file, boolean z) {
        if (file == null || !file.exists()) {
            return 0L;
        }
        return a(new File[]{file}, z);
    }

    public static long a(File[] fileArr) {
        return a(fileArr, true);
    }

    public static long a(File[] fileArr, boolean z) {
        long j2;
        if (fileArr != null) {
            long j3 = 0;
            for (File file : fileArr) {
                if (file != null && file.exists()) {
                    if (file.isDirectory()) {
                        j2 = b(file, z);
                    } else {
                        j2 = file.length();
                    }
                    j3 += j2;
                }
            }
            return j3;
        }
        throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf5da\ue01c䣞ﾞ\uf5c7\ue052䣒ﾋ\uf589\ue05e䣘\uffdf\uf5c7\ue049䣑ﾓ").intern());
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0021, code lost:
        if (r8.isFile() != false) goto L_0x0023;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean b(java.io.File r7, java.io.File r8, int r9, com.duoduo.util.o.j r10) {
        /*
            boolean r0 = r8.exists()
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0024
            if (r9 == 0) goto L_0x0023
            if (r9 == r1) goto L_0x001d
            r0 = 2
            if (r9 == r0) goto L_0x0010
            goto L_0x0024
        L_0x0010:
            boolean r0 = r8.isFile()
            if (r0 == 0) goto L_0x0024
            boolean r0 = a(r8)
            if (r0 != 0) goto L_0x0024
            return r2
        L_0x001d:
            boolean r0 = r8.isFile()
            if (r0 == 0) goto L_0x0024
        L_0x0023:
            return r2
        L_0x0024:
            boolean r0 = r8.exists()
            if (r0 != 0) goto L_0x0030
            boolean r0 = r8.mkdirs()
            if (r0 == 0) goto L_0x0060
        L_0x0030:
            java.io.File[] r7 = r7.listFiles()
            if (r7 == 0) goto L_0x0060
            r0 = 0
        L_0x0037:
            int r3 = r7.length
            if (r0 >= r3) goto L_0x0060
            r3 = r7[r0]
            java.io.File r4 = new java.io.File
            java.lang.String r5 = r8.getAbsolutePath()
            java.lang.String r6 = r3.getName()
            r4.<init>(r5, r6)
            boolean r5 = r3.isDirectory()
            if (r5 == 0) goto L_0x0056
            boolean r3 = b(r3, r4, r9, r10)
            if (r3 != 0) goto L_0x005d
            return r2
        L_0x0056:
            boolean r3 = a(r3, r4, r9, r10)
            if (r3 != 0) goto L_0x005d
            return r2
        L_0x005d:
            int r0 = r0 + 1
            goto L_0x0037
        L_0x0060:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.o.b(java.io.File, java.io.File, int, com.duoduo.util.o$j):boolean");
    }

    public static Runnable a(File file, File file2, Context context, i iVar) {
        new d(iVar, file, file2, context).execute("");
        return null;
    }

    public static boolean a(File[] fileArr, File file, int i2, Context context, j jVar) {
        if (fileArr == null || file == null) {
            throw new NullPointerException(fileArr == null ? m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059").intern() : m3985("\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        }
        boolean z = false;
        for (File file2 : fileArr) {
            if (file2 == null || !file2.exists()) {
                throw new NullPointerException(m3985("\uf5c6\ue052䣘\uffdf\uf5c6\ue04e䢝ﾒ\uf5c6\ue04e䣘\uffdf\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5cc\ue044䣔ﾌ\uf5dd").intern());
            }
        }
        if (c(file)) {
            String[] strArr = new String[fileArr.length];
            int i3 = 0;
            while (true) {
                if (i3 >= fileArr.length) {
                    z = true;
                    break;
                }
                File file3 = fileArr[i3];
                File file4 = new File(file.getAbsolutePath(), file3.getName());
                strArr[i3] = file4.getAbsolutePath();
                if (!c(file3, file4, i2, context, jVar)) {
                    break;
                }
                i3++;
            }
            if (context != null) {
                MediaScannerConnection.scanFile(context, strArr, null, null);
            }
        }
        return z;
    }

    private static boolean b(File file, File file2, int i2) {
        if (!file2.exists() || (i2 == 2 && a(file2))) {
            return file.renameTo(file2);
        }
        return false;
    }

    public static Runnable a(File[] fileArr, File file, Context context, i iVar) {
        new g(iVar, fileArr, file, context).execute("");
        return null;
    }

    public static boolean a(File file, File file2, int i2, Context context) {
        if (file == null || file2 == null) {
            throw new NullPointerException(file == null ? m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059").intern() : m3985("\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        } else if (file.exists()) {
            return a(new File[]{file}, file2, i2, context);
        } else {
            throw new NullPointerException(m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059䢝ﾛ\uf5c6\ue059䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5cc\ue044䣔ﾌ\uf5dd").intern());
        }
    }

    public static boolean a(File[] fileArr, File file, int i2, Context context) {
        if (fileArr == null || file == null) {
            throw new NullPointerException(fileArr == null ? m3985("\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059").intern() : m3985("\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑").intern());
        }
        for (File file2 : fileArr) {
            if (file2 == null || !file2.exists()) {
                throw new NullPointerException(m3985("\uf5c6\ue052䣘\uffdf\uf5c6\ue04e䢝ﾒ\uf5c6\ue04e䣘\uffdf\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5cc\ue044䣔ﾌ\uf5dd").intern());
            }
        }
        boolean c2 = c(file);
        String intern = m3985("\uf5cf\ue055䣑ﾚ").intern();
        if (c2) {
            String[] strArr = new String[fileArr.length * 2];
            boolean z = true;
            for (int i3 = 0; i3 < fileArr.length; i3++) {
                File file3 = fileArr[i3];
                File file4 = new File(file.getAbsolutePath(), file3.getName());
                int i4 = i3 * 2;
                strArr[i4] = file3.getAbsolutePath();
                strArr[i4 + 1] = file4.getAbsolutePath();
                if (!b(file3, file4, i2, (Context) null)) {
                    Log.i(intern, m3985("\uf5cf\ue05d䣔ﾓ").intern());
                    z = false;
                }
            }
            if (context != null) {
                MediaScannerConnection.scanFile(context, strArr, null, null);
            }
            return z;
        }
        Log.i(intern, m3985("\uf5e6\ue053䣍ﾌ").intern());
        return false;
    }

    public static boolean a(File[] fileArr, Context context) {
        String[] strArr = new String[fileArr.length];
        boolean z = false;
        if (fileArr.length > 0) {
            for (int i2 = 0; i2 < fileArr.length; i2++) {
                File file = fileArr[i2];
                strArr[i2] = file.getAbsolutePath();
                if (!a(file)) {
                    break;
                }
            }
        }
        z = true;
        if (context != null) {
            MediaScannerConnection.scanFile(context, strArr, null, null);
        }
        return z;
    }

    public static Runnable a(File[] fileArr, Context context, i iVar) {
        new b(fileArr, context, iVar).execute("");
        return null;
    }

    private static boolean a(File file) {
        if (file == null) {
            throw new NullPointerException(m3985("\uf5cf\ue055䣑ﾚ\uf589\ue055䣎\uffdf\uf5c7\ue049䣑ﾓ").intern());
        } else if (file.isFile()) {
            return file.delete();
        } else {
            if (file.isDirectory()) {
                return b(file);
            }
            return false;
        }
    }

    public static Runnable a(File file, Context context, i iVar) {
        new e(file, context, iVar).execute("");
        return null;
    }

    public static Bitmap a(File file, int i2, int i3, Context context) {
        Bitmap bitmap;
        int g2 = g(file);
        if (g2 != 2) {
            if (g2 == 3) {
                return a(file, i2, i3);
            }
            if (g2 == 4) {
                return b(file, i2, i3);
            }
            if (g2 == 5) {
                return a(context, file.getAbsolutePath(), i2, i3);
            }
        } else if (f(file).equals(m3985("\uf5c4\ue04c䢎").intern())) {
            if (Build.VERSION.SDK_INT >= 10) {
                bitmap = d(file);
            } else {
                bitmap = h(file);
            }
            return ThumbnailUtils.extractThumbnail(bitmap, i2, i3);
        }
        return null;
    }

    public static Bitmap a(File file, int i2, int i3) {
        String absolutePath = file.getAbsolutePath();
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i4 = 1;
        options.inJustDecodeBounds = true;
        Bitmap decodeFile = BitmapFactory.decodeFile(absolutePath, options);
        options.inJustDecodeBounds = false;
        int i5 = options.outHeight;
        int i6 = options.outWidth;
        if (i5 <= 0 || i6 <= 0) {
            return decodeFile;
        }
        int i7 = i6 / i2;
        int i8 = i5 / i3;
        if (i7 < i8) {
            i8 = i7;
        }
        if (i8 > 0) {
            i4 = i8;
        }
        options.inSampleSize = i4;
        return ThumbnailUtils.extractThumbnail(BitmapFactory.decodeFile(absolutePath, options), i2, i3, 2);
    }

    public static int a(byte[] bArr, byte[] bArr2) {
        return a(bArr, bArr2, 1, bArr2.length);
    }

    private static int a(byte[] bArr, byte[] bArr2, int i2, int i3) {
        if (i3 > bArr2.length) {
            try {
                throw new Exception(m3985("겎꺲⢆뇕郙").intern());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i4 = 0; i4 < (i3 - length) + 1; i4++) {
            for (int i5 = 0; i5 < length; i5++) {
                bArr3[i5] = bArr2[i4 + i5];
            }
            for (int i6 = 0; i6 < length && bArr3[i6] == bArr[i6]; i6++) {
                if (i6 == length - 1) {
                    return i4;
                }
            }
        }
        return -1;
    }

    private static byte[] a(int i2, int i3, byte[] bArr) {
        if (i3 <= i2 || i2 < 0 || i3 > bArr.length) {
            return null;
        }
        int i4 = i3 - i2;
        byte[] bArr2 = new byte[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            bArr2[i5] = bArr[i2 + i5];
        }
        return bArr2;
    }

    public static Bitmap a(Context context, String str, int i2, int i3) {
        Bitmap a2 = a(context, str);
        return a2 != null ? ThumbnailUtils.extractThumbnail(a2, i2, i3, 2) : a2;
    }

    public static Bitmap a(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(str, 1);
        if (packageArchiveInfo != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return ((BitmapDrawable) applicationInfo.loadIcon(packageManager)).getBitmap();
            } catch (OutOfMemoryError unused) {
            }
        }
        return null;
    }

    public boolean a(File file, Context context) {
        int g2 = g(file);
        Intent intent = new Intent(m3985("\uf5c8\ue052䣙ﾍ\uf5c6\ue055䣙\uffd1\uf5c0\ue052䣉ﾚ\uf5c7\ue048䢓ﾞ\uf5ca\ue048䣔ﾐ\uf5c7\ue012䣫ﾶ\uf5ec\ue06b").intern());
        intent.addFlags(268435456);
        intent.addCategory(m3985("\uf5c8\ue052䣙ﾍ\uf5c6\ue055䣙\uffd1\uf5c0\ue052䣉ﾚ\uf5c7\ue048䢓ﾜ\uf5c8\ue048䣘ﾘ\uf5c6\ue04e䣄\uffd1\uf5ed\ue079䣻ﾾ\uf5fc\ue070䣩").intern());
        Uri fromFile = Uri.fromFile(file);
        String intern = m3985("\uf5ca\ue053䣓ﾙ\uf5c0\ue05b䣞ﾗ\uf5c8\ue052䣚ﾚ").intern();
        String intern2 = m3985("\uf5c6\ue052䣘ﾌ\uf5c1\ue053䣉").intern();
        switch (g2) {
            case 2:
                intent.putExtra(intern2, 0);
                intent.putExtra(intern, 0);
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue049䣙ﾖ\uf5c6\ue013䢗").intern());
                break;
            case 3:
                intent.setDataAndType(fromFile, m3985("\uf5c0\ue051䣜ﾘ\uf5cc\ue013䢗").intern());
                break;
            case 4:
                intent.putExtra(intern2, 0);
                intent.putExtra(intern, 0);
                intent.setDataAndType(fromFile, m3985("\uf5df\ue055䣙ﾚ\uf5c6\ue013䢗").intern());
                break;
            case 5:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5df\ue052䣙\uffd1\uf5c8\ue052䣙ﾍ\uf5c6\ue055䣙\uffd1\uf5d9\ue05d䣞ﾔ\uf5c8\ue05b䣘ￒ\uf5c8\ue04e䣞ﾗ\uf5c0\ue04a䣘").intern());
                break;
            case 6:
                intent.setDataAndType(fromFile, m3985("\uf5dd\ue059䣅ﾋ\uf586\ue04c䣑ﾞ\uf5c0\ue052").intern());
                break;
            case 7:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5d3\ue055䣍").intern());
                break;
            case 8:
                intent.setDataAndType(fromFile, m3985("\uf5dd\ue059䣅ﾋ\uf586\ue054䣉ﾒ\uf5c5").intern());
                break;
            case 9:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5c4\ue04f䣊ﾐ\uf5db\ue058").intern());
                break;
            case 10:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5df\ue052䣙\uffd1\uf5c4\ue04f䢐ﾚ\uf5d1\ue05f䣘ﾓ").intern());
                break;
            case 11:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5df\ue052䣙\uffd1\uf5c4\ue04f䢐ﾏ\uf5c6\ue04b䣘ﾍ\uf5d9\ue053䣔ﾑ\uf5dd").intern());
                break;
            case 12:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5d9\ue058䣛").intern());
                break;
            case 14:
                intent.setDataAndType(fromFile, m3985("\uf5dd\ue053䣏ﾍ\uf5cc\ue052䣉\uffd0\uf583").intern());
                break;
            case 15:
                intent.setDataAndType(fromFile, m3985("\uf5c8\ue04c䣍ﾓ\uf5c0\ue05f䣜ﾋ\uf5c0\ue053䣓\uffd0\uf5c4\ue04f䣕ﾚ\uf5c5\ue04c").intern());
                break;
        }
        try {
            context.startActivity(intent);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unknown variable types count: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(java.io.File r5, java.io.File r6, int r7, com.duoduo.util.o.j r8) {
        /*
            boolean r0 = r6.exists()
            r1 = 0
            if (r0 == 0) goto L_0x0011
            r0 = 2
            if (r7 != r0) goto L_0x0010
            boolean r7 = a(r6)
            if (r7 != 0) goto L_0x0011
        L_0x0010:
            return r1
        L_0x0011:
            r7 = 0
            r0 = 1
            java.io.BufferedInputStream r2 = new java.io.BufferedInputStream     // Catch: all -> 0x0058, IOException -> 0x005b, FileNotFoundException -> 0x0067
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: all -> 0x0058, IOException -> 0x005b, FileNotFoundException -> 0x0067
            r3.<init>(r5)     // Catch: all -> 0x0058, IOException -> 0x005b, FileNotFoundException -> 0x0067
            r2.<init>(r3)     // Catch: all -> 0x0058, IOException -> 0x005b, FileNotFoundException -> 0x0067
            java.io.BufferedOutputStream r5 = new java.io.BufferedOutputStream     // Catch: all -> 0x004e, IOException -> 0x0050, FileNotFoundException -> 0x0054
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: all -> 0x004e, IOException -> 0x0050, FileNotFoundException -> 0x0054
            r3.<init>(r6)     // Catch: all -> 0x004e, IOException -> 0x0050, FileNotFoundException -> 0x0054
            r5.<init>(r3)     // Catch: all -> 0x004e, IOException -> 0x0050, FileNotFoundException -> 0x0054
            r6 = 5120(0x1400, float:7.175E-42)
            byte[] r6 = new byte[r6]     // Catch: all -> 0x0048, IOException -> 0x004a, FileNotFoundException -> 0x004c
            if (r8 == 0) goto L_0x002f
            r7 = 1
            goto L_0x0030
        L_0x002f:
            r7 = 0
        L_0x0030:
            int r3 = r2.read(r6)     // Catch: all -> 0x0048, IOException -> 0x004a, FileNotFoundException -> 0x004c
            r4 = -1
            if (r3 == r4) goto L_0x0040
            r5.write(r6, r1, r3)     // Catch: all -> 0x0048, IOException -> 0x004a, FileNotFoundException -> 0x004c
            if (r7 == 0) goto L_0x0030
            r8.a(r3)     // Catch: all -> 0x0048, IOException -> 0x004a, FileNotFoundException -> 0x004c
            goto L_0x0030
        L_0x0040:
            r2.close()     // Catch: IOException -> 0x0073
            r5.close()     // Catch: IOException -> 0x0073
            r1 = 1
            goto L_0x0077
        L_0x0048:
            r6 = move-exception
            goto L_0x007a
        L_0x004a:
            r6 = move-exception
            goto L_0x0052
        L_0x004c:
            r6 = move-exception
            goto L_0x0056
        L_0x004e:
            r6 = move-exception
            goto L_0x007b
        L_0x0050:
            r6 = move-exception
            r5 = r7
        L_0x0052:
            r7 = r2
            goto L_0x005d
        L_0x0054:
            r6 = move-exception
            r5 = r7
        L_0x0056:
            r7 = r2
            goto L_0x0069
        L_0x0058:
            r6 = move-exception
            r2 = r7
            goto L_0x007b
        L_0x005b:
            r6 = move-exception
            r5 = r7
        L_0x005d:
            r6.printStackTrace()     // Catch: all -> 0x0078
            r7.close()     // Catch: IOException -> 0x0073
            r5.close()     // Catch: IOException -> 0x0073
            goto L_0x0077
        L_0x0067:
            r6 = move-exception
            r5 = r7
        L_0x0069:
            r6.printStackTrace()     // Catch: all -> 0x0078
            r7.close()     // Catch: IOException -> 0x0073
            r5.close()     // Catch: IOException -> 0x0073
            goto L_0x0077
        L_0x0073:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0077:
            return r1
        L_0x0078:
            r6 = move-exception
            r2 = r7
        L_0x007a:
            r7 = r5
        L_0x007b:
            r2.close()     // Catch: IOException -> 0x0082
            r7.close()     // Catch: IOException -> 0x0082
            goto L_0x0086
        L_0x0082:
            r5 = move-exception
            r5.printStackTrace()
        L_0x0086:
            goto L_0x0088
        L_0x0087:
            throw r6
        L_0x0088:
            goto L_0x0087
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.o.a(java.io.File, java.io.File, int, com.duoduo.util.o$j):boolean");
    }

    private static boolean a(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        Throwable th;
        FileOutputStream fileOutputStream2;
        FileOutputStream fileOutputStream3;
        FileChannel channel;
        boolean z = false;
        FileChannel fileChannel = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
                try {
                    fileOutputStream3 = new FileOutputStream(file2);
                    try {
                        channel = fileInputStream.getChannel();
                    } catch (Exception unused) {
                        fileOutputStream2 = fileOutputStream3;
                        fileChannel = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = fileOutputStream3;
                        fileChannel = null;
                    }
                } catch (Exception unused2) {
                    fileChannel = null;
                    fileOutputStream2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileChannel = null;
                    fileOutputStream = null;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (Exception unused3) {
            fileChannel = null;
            fileOutputStream2 = null;
            fileInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileChannel = null;
            fileOutputStream = null;
            fileInputStream = null;
        }
        try {
            fileChannel = fileOutputStream3.getChannel();
            channel.transferTo(0L, channel.size(), fileChannel);
            channel.close();
            fileInputStream.close();
            fileChannel.close();
            fileOutputStream3.close();
            z = true;
        } catch (Exception unused4) {
            fileOutputStream2 = fileOutputStream3;
            fileChannel = channel;
            fileChannel.close();
            fileInputStream.close();
            fileChannel.close();
            fileOutputStream2.close();
            return z;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = fileOutputStream3;
            fileChannel = channel;
            try {
                fileChannel.close();
                fileInputStream.close();
                fileChannel.close();
                fileOutputStream.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
            throw th;
        }
        return z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0038, code lost:
        if (r3.isFile() == false) goto L_0x003b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(java.io.File r2, java.io.File r3, int r4) {
        /*
            if (r2 == 0) goto L_0x0054
            if (r3 != 0) goto L_0x0005
            goto L_0x0054
        L_0x0005:
            boolean r0 = r2.exists()
            if (r0 == 0) goto L_0x0044
            boolean r0 = r3.exists()
            if (r0 == 0) goto L_0x003b
            r0 = 0
            if (r4 == 0) goto L_0x003a
            r1 = 1
            if (r4 == r1) goto L_0x002e
            r1 = 2
            if (r4 == r1) goto L_0x001b
            goto L_0x003b
        L_0x001b:
            boolean r2 = r2.isFile()
            if (r2 != 0) goto L_0x0027
            boolean r2 = r3.isFile()
            if (r2 == 0) goto L_0x003b
        L_0x0027:
            boolean r2 = a(r3)
            if (r2 != 0) goto L_0x003b
            return r0
        L_0x002e:
            boolean r2 = r2.isFile()
            if (r2 != 0) goto L_0x003a
            boolean r2 = r3.isFile()
            if (r2 == 0) goto L_0x003b
        L_0x003a:
            return r0
        L_0x003b:
            java.io.File r2 = r3.getParentFile()
            boolean r2 = c(r2)
            return r2
        L_0x0044:
            java.lang.NullPointerException r2 = new java.lang.NullPointerException
            java.lang.String r3 = "\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059䢝ﾛ\uf5c6\ue059䣎\uffdf\uf5c7\ue053䣉\uffdf\uf5cc\ue044䣔ﾌ\uf5dd"
            java.lang.String r3 = m3985(r3)
            java.lang.String r3 = r3.intern()
            r2.<init>(r3)
            throw r2
        L_0x0054:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException
            if (r2 != 0) goto L_0x0063
            java.lang.String r2 = "\uf5da\ue053䣈ﾍ\uf5ca\ue059䣻ﾖ\uf5c5\ue059"
            java.lang.String r2 = m3985(r2)
            java.lang.String r2 = r2.intern()
            goto L_0x006d
        L_0x0063:
            java.lang.String r2 = "\uf5cd\ue059䣎ﾋ\uf5ef\ue055䣑ﾚ\uf589\ue05f䣜ﾑ\uf5c7\ue053䣉\uffdf\uf5cb\ue059䢝ﾑ\uf5dc\ue050䣑"
            java.lang.String r2 = m3985(r2)
            java.lang.String r2 = r2.intern()
        L_0x006d:
            r3.<init>(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.o.a(java.io.File, java.io.File, int):boolean");
    }

    private static boolean a(String[] strArr, String str) {
        if (!(strArr == null || str == null)) {
            for (String str2 : strArr) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
