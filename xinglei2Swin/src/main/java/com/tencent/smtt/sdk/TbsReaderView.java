package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.Apn;

public class TbsReaderView extends FrameLayout {
    public static final String IS_BAR_ANIMATING = "is_bar_animating";
    public static final String IS_BAR_SHOWING = "is_bar_show";
    public static final String IS_INTO_DOWNLOADING = "into_downloading";
    public static final String KEY_FILE_PATH = "filePath";
    public static final String KEY_TEMP_PATH = "tempPath";
    public static final int READER_CHANNEL_DOC_ID = 10965;
    public static final int READER_CHANNEL_PDF_ID = 10834;
    public static final int READER_CHANNEL_PPT_ID = 10833;
    public static final int READER_CHANNEL_TXT_ID = 10835;
    public static final String READER_STATISTICS_COUNT_CANCEL_LOADED_BTN = "AHNG802";
    public static final String READER_STATISTICS_COUNT_CLICK_LOADED_BTN = "AHNG801";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_BROWSER = "AHNG829";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_DIALOG = "AHNG827";
    public static final String READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD = "AHNG828";
    public static final String READER_STATISTICS_COUNT_DOC_SEARCH_BTN = "AHNG826";
    public static final String READER_STATISTICS_COUNT_PDF_FOLDER_BTN = "AHNG810";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_BROWSER = "AHNG813";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_DIALOG = "AHNG811";
    public static final String READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD = "AHNG812";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_BROWSER = "AHNG809";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_DIALOG = "AHNG807";
    public static final String READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD = "AHNG808";
    public static final String READER_STATISTICS_COUNT_PPT_PLAY_BTN = "AHNG806";
    public static final String READER_STATISTICS_COUNT_RETRY_BTN = "AHNG803";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_BROWSER = "AHNG817";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_DIALOG = "AHNG815";
    public static final String READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD = "AHNG816";
    public static final String READER_STATISTICS_COUNT_TXT_NOVEL_BTN = "AHNG814";
    public static final String TAG = "TbsReaderView";
    static boolean f = false;
    public static String gReaderPackName = "";
    public static String gReaderPackVersion = "";
    Context a = null;
    ReaderWizard b = null;
    Object c = null;
    ReaderCallback d = null;
    ReaderCallback e = null;

    public interface ReaderCallback {
        public static final int COPY_SELECT_TEXT = 5003;
        public static final int GET_BAR_ANIMATING = 5000;
        public static final int GET_BAR_ISSHOWING = 5024;
        public static final int HIDDEN_BAR = 5001;
        public static final int INSTALL_QB = 5011;
        public static final int NOTIFY_CANDISPLAY = 12;
        public static final int NOTIFY_ERRORCODE = 19;
        public static final int READER_OPEN_QQ_FILE_LIST = 5031;
        public static final int READER_PDF_LIST = 5008;
        public static final int READER_PLUGIN_ACTIVITY_PAUSE = 5032;
        public static final int READER_PLUGIN_CANLOAD = 5013;
        public static final int READER_PLUGIN_COMMAND_FIXSCREEN = 5015;
        public static final int READER_PLUGIN_COMMAND_PDF_LIST = 5036;
        public static final int READER_PLUGIN_COMMAND_PPT_PLAYER = 5035;
        public static final int READER_PLUGIN_COMMAND_ROTATESCREEN = 5018;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND = 5038;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_CLEAR = 5041;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_NEXT = 5039;
        public static final int READER_PLUGIN_COMMAND_TEXT_FIND_PREV = 5040;
        public static final int READER_PLUGIN_DOWNLOADING = 5014;
        public static final int READER_PLUGIN_RES_DOC_GUIDE = 5029;
        public static final int READER_PLUGIN_RES_FIXSCREEN_NORMAL = 5016;
        public static final int READER_PLUGIN_RES_FIXSCREEN_PRESS = 5017;
        public static final int READER_PLUGIN_RES_PDF_GUIDE = 5023;
        public static final int READER_PLUGIN_RES_PPT_GUIDE = 5021;
        public static final int READER_PLUGIN_RES_ROTATESCREEN_NORMAL = 5019;
        public static final int READER_PLUGIN_RES_ROTATESCREEN_PRESS = 5020;
        public static final int READER_PLUGIN_RES_TXT_GUIDE = 5022;
        public static final int READER_PLUGIN_SO_ERR = 5025;
        public static final int READER_PLUGIN_SO_INTO_START = 5027;
        public static final int READER_PLUGIN_SO_PROGRESS = 5028;
        public static final int READER_PLUGIN_SO_VERSION = 5030;
        public static final int READER_PLUGIN_STATUS = 5012;
        public static final int READER_PLUGIN_TEXT_FIND_RESULT = 5042;
        public static final int READER_PPT_PLAY_MODEL = 5009;
        public static final int READER_SEARCH_IN_DOCUMENT = 5026;
        public static final int READER_TOAST = 5005;
        public static final int READER_TXT_READING_MODEL = 5010;
        public static final int SEARCH_SELECT_TEXT = 5004;
        public static final int SHOW_BAR = 5002;
        public static final int SHOW_DIALOG = 5006;

        void onCallBackAction(Integer num, Object obj, Object obj2);
    }

    public TbsReaderView(Context context, ReaderCallback readerCallback) throws RuntimeException {
        super(context.getApplicationContext());
        if (context instanceof Activity) {
            this.d = readerCallback;
            this.a = context;
            this.e = new ReaderCallback(this) {
                final /* synthetic */ TbsReaderView a;

                {
                    this.a = r1;
                }

                public void onCallBackAction(Integer num, Object obj, Object obj2) {
                    ReaderCallback readerCallback;
                    int intValue = num.intValue();
                    String str = "docpath";
                    String str2 = "channel_id";
                    String str3 = "statistics";
                    String str4 = "tip";
                    String str5 = "";
                    Bundle bundle = null;
                    Object obj3 = 1;
                    String resString;
                    Bundle bundle2;
                    TbsReaderView tbsReaderView;
                    String str6;
                    TbsReaderView tbsReaderView2;
                    if (intValue != ReaderCallback.READER_SEARCH_IN_DOCUMENT) {
                        if (intValue != ReaderCallback.READER_PLUGIN_SO_VERSION) {
                            switch (intValue) {
                                case ReaderCallback.READER_PDF_LIST /*5008*/:
                                    if (!MttLoader.isBrowserInstalledEx(this.a.a)) {
                                        num = Integer.valueOf(ReaderCallback.INSTALL_QB);
                                        resString = TbsReaderView.getResString(this.a.a, ReaderCallback.READER_PLUGIN_RES_PDF_GUIDE);
                                        bundle2 = new Bundle();
                                        bundle2.putString(str4, resString);
                                        bundle2.putString(str3, TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD);
                                        bundle2.putInt(str2, TbsReaderView.READER_CHANNEL_PDF_ID);
                                        tbsReaderView = this.a;
                                        str6 = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DIALOG;
                                        break;
                                    }
                                    if (obj != null) {
                                        bundle = (Bundle) obj;
                                        str5 = bundle.getString(str);
                                    }
                                    QbSdk.startQBForDoc(this.a.a, str5, 4, 0, "pdf", bundle);
                                    tbsReaderView2 = this.a;
                                    str6 = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_BROWSER;
                                    break;
                                case ReaderCallback.READER_PPT_PLAY_MODEL /*5009*/:
                                    if (!MttLoader.isBrowserInstalledEx(this.a.a)) {
                                        num = Integer.valueOf(ReaderCallback.INSTALL_QB);
                                        resString = TbsReaderView.getResString(this.a.a, ReaderCallback.READER_PLUGIN_RES_PPT_GUIDE);
                                        bundle2 = new Bundle();
                                        bundle2.putString(str4, resString);
                                        bundle2.putString(str3, TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD);
                                        bundle2.putInt(str2, TbsReaderView.READER_CHANNEL_PPT_ID);
                                        tbsReaderView = this.a;
                                        str6 = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DIALOG;
                                        break;
                                    }
                                    if (obj != null) {
                                        bundle = (Bundle) obj;
                                        str5 = bundle.getString(str);
                                    }
                                    QbSdk.startQBForDoc(this.a.a, str5, 4, 0, "", bundle);
                                    tbsReaderView2 = this.a;
                                    str6 = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_BROWSER;
                                    break;
                                case ReaderCallback.READER_TXT_READING_MODEL /*5010*/:
                                    if (!MttLoader.isBrowserInstalledEx(this.a.a)) {
                                        num = Integer.valueOf(ReaderCallback.INSTALL_QB);
                                        resString = TbsReaderView.getResString(this.a.a, ReaderCallback.READER_PLUGIN_RES_TXT_GUIDE);
                                        bundle2 = new Bundle();
                                        bundle2.putString(str4, resString);
                                        bundle2.putString(str3, TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD);
                                        bundle2.putInt(str2, TbsReaderView.READER_CHANNEL_TXT_ID);
                                        tbsReaderView = this.a;
                                        str6 = TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DIALOG;
                                        break;
                                    }
                                    if (obj != null) {
                                        bundle = (Bundle) obj;
                                        str5 = bundle.getString(str);
                                    }
                                    QbSdk.startQBForDoc(this.a.a, str5, 4, 0, "txt", bundle);
                                    break;
                            }
                        } else if (obj != null) {
                            bundle2 = (Bundle) obj;
                            TbsReaderView.gReaderPackName = bundle2.getString("name");
                            TbsReaderView.gReaderPackVersion = bundle2.getString("version");
                        }
                        readerCallback = this.a.d;
                        if (readerCallback != null && r9 == null) {
                            readerCallback.onCallBackAction(num, obj, obj2);
                            return;
                        }
                    } else if (MttLoader.isBrowserInstalledEx(this.a.a)) {
                        if (obj != null) {
                            bundle = (Bundle) obj;
                            str5 = bundle.getString(str);
                        }
                        QbSdk.startQBForDoc(this.a.a, str5, 4, 0, "doc", bundle);
                        tbsReaderView2 = this.a;
                        str6 = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_BROWSER;
                        tbsReaderView2.userStatistics(str6);
                        readerCallback = this.a.d;
                        if (readerCallback != null) {
                        }
                    } else {
                        num = Integer.valueOf(ReaderCallback.INSTALL_QB);
                        resString = TbsReaderView.getResString(this.a.a, ReaderCallback.READER_PLUGIN_RES_DOC_GUIDE);
                        bundle2 = new Bundle();
                        bundle2.putString(str4, resString);
                        bundle2.putString(str3, TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD);
                        bundle2.putInt(str2, TbsReaderView.READER_CHANNEL_DOC_ID);
                        tbsReaderView = this.a;
                        str6 = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DIALOG;
                        tbsReaderView.userStatistics(str6);
                        Bundle bundle3 = bundle2;
                    }
                    obj3 = null;
                    readerCallback = this.a.d;
                    if (readerCallback != null) {
                    }
                }
            };
            return;
        }
        throw new RuntimeException("error: unexpect context(none Activity)");
    }

    static boolean a(Context context) {
        if (!f) {
            f.a(true).a(context.getApplicationContext(), true, false);
            f = f.a(false).b();
        }
        return f;
    }

    public static Drawable getResDrawable(Context context, int i) {
        return a(context) ? ReaderWizard.getResDrawable(i) : null;
    }

    public static String getResString(Context context, int i) {
        return a(context) ? ReaderWizard.getResString(i) : "";
    }

    public static boolean isSupportExt(Context context, String str) {
        return a(context) && ReaderWizard.isSupportCurrentPlatform(context) && ReaderWizard.isSupportExt(str);
    }

    boolean a() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = 0;
        r1 = r4.b;	 Catch:{ NullPointerException -> 0x0029 }
        if (r1 != 0) goto L_0x000e;	 Catch:{ NullPointerException -> 0x0029 }
    L_0x0005:
        r1 = new com.tencent.smtt.sdk.ReaderWizard;	 Catch:{ NullPointerException -> 0x0029 }
        r2 = r4.e;	 Catch:{ NullPointerException -> 0x0029 }
        r1.<init>(r2);	 Catch:{ NullPointerException -> 0x0029 }
        r4.b = r1;	 Catch:{ NullPointerException -> 0x0029 }
    L_0x000e:
        r1 = r4.c;	 Catch:{ NullPointerException -> 0x0029 }
        if (r1 != 0) goto L_0x001a;	 Catch:{ NullPointerException -> 0x0029 }
    L_0x0012:
        r1 = r4.b;	 Catch:{ NullPointerException -> 0x0029 }
        r1 = r1.getTbsReader();	 Catch:{ NullPointerException -> 0x0029 }
        r4.c = r1;	 Catch:{ NullPointerException -> 0x0029 }
    L_0x001a:
        r1 = r4.c;	 Catch:{ NullPointerException -> 0x0029 }
        if (r1 == 0) goto L_0x0030;	 Catch:{ NullPointerException -> 0x0029 }
    L_0x001e:
        r1 = r4.b;	 Catch:{ NullPointerException -> 0x0029 }
        r2 = r4.c;	 Catch:{ NullPointerException -> 0x0029 }
        r3 = r4.a;	 Catch:{ NullPointerException -> 0x0029 }
        r0 = r1.initTbsReader(r2, r3);	 Catch:{ NullPointerException -> 0x0029 }
        goto L_0x0030;
    L_0x0029:
        r1 = "TbsReaderView";
        r2 = "Unexpect null object!";
        android.util.Log.e(r1, r2);
    L_0x0030:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.TbsReaderView.a():boolean");
    }

    public void doCommand(Integer num, Object obj, Object obj2) {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            Object obj3 = this.c;
            if (obj3 != null) {
                readerWizard.doCommand(obj3, num, obj, obj2);
            }
        }
    }

    public boolean downloadPlugin(String str) {
        Object obj = this.c;
        if (obj != null) {
            return this.b.checkPlugin(obj, this.a, str, true);
        }
        Log.e(TAG, "downloadPlugin failed!");
        return false;
    }

    public void onSizeChanged(int i, int i2) {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            Object obj = this.c;
            if (obj != null) {
                readerWizard.onSizeChanged(obj, i, i2);
            }
        }
    }

    public void onStop() {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            readerWizard.destroy(this.c);
            this.c = null;
        }
        this.a = null;
        f = false;
    }

    public void openFile(Bundle bundle) {
        Object obj = this.c;
        String str = TAG;
        if (obj != null) {
            if (bundle != null) {
                bundle.putBoolean("browser6.0", MttLoader.isBrowserInstalledEx(this.a) | (MttLoader.isBrowserInstalled(this.a) ^ 1));
                bundle.putBoolean("browser6.1", MttLoader.isGreatBrowserVer(this.a, 6101625, 610000) | (MttLoader.isBrowserInstalled(this.a) ^ 1));
                if (!this.b.openFile(this.c, this.a, bundle, this)) {
                    Log.e(str, "OpenFile failed!");
                }
                return;
            }
        }
        Log.e(str, "init failed!");
    }

    public boolean preOpen(String str, boolean z) {
        boolean z2 = false;
        if (isSupportExt(this.a, str)) {
            boolean a = a(this.a);
            if (a) {
                a = a();
                if (z && a) {
                    if (Apn.getApnType(this.a) == 3) {
                        z2 = true;
                    }
                    a = this.b.checkPlugin(this.c, this.a, str, z2);
                }
            }
            return a;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("not supported by:");
        stringBuilder.append(str);
        Log.e(TAG, stringBuilder.toString());
        return false;
    }

    public void userStatistics(String str) {
        ReaderWizard readerWizard = this.b;
        if (readerWizard != null) {
            readerWizard.userStatistics(this.c, str);
        }
    }
}
