package com.tencent.smtt.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Log;
import android.widget.FrameLayout;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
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

    /* renamed from: f */
    static boolean f2306f = false;
    public static String gReaderPackName = "";
    public static String gReaderPackVersion = "";

    /* renamed from: a */
    Context f2307a = null;

    /* renamed from: b */
    ReaderWizard f2308b = null;

    /* renamed from: c */
    Object f2309c = null;

    /* renamed from: d */
    ReaderCallback f2310d = null;

    /* renamed from: e */
    ReaderCallback f2311e = null;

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
            this.f2310d = readerCallback;
            this.f2307a = context;
            this.f2311e = new ReaderCallback() {
                /* class com.tencent.smtt.sdk.TbsReaderView.C46271 */

                /* JADX WARNING: Removed duplicated region for block: B:36:0x0181 A[ADDED_TO_REGION] */
                /* JADX WARNING: Removed duplicated region for block: B:39:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
                @Override // com.tencent.smtt.sdk.TbsReaderView.ReaderCallback
                public void onCallBackAction(Integer num, Object obj, Object obj2) {
                    ReaderCallback readerCallback;
                    TbsReaderView tbsReaderView;
                    String str;
                    Bundle bundle;
                    TbsReaderView tbsReaderView2;
                    String str2;
                    int intValue = num.intValue();
                    String str3 = "";
                    Bundle bundle2 = null;
                    boolean z = true;
                    if (intValue != 5026) {
                        if (intValue != 5030) {
                            switch (intValue) {
                                case ReaderCallback.READER_PDF_LIST /*{ENCODED_INT: 5008}*/:
                                    if (MttLoader.isBrowserInstalledEx(TbsReaderView.this.f2307a)) {
                                        if (obj != null) {
                                            bundle2 = (Bundle) obj;
                                            str3 = bundle2.getString("docpath");
                                        }
                                        QbSdk.startQBForDoc(TbsReaderView.this.f2307a, str3, 4, 0, "pdf", bundle2);
                                        tbsReaderView = TbsReaderView.this;
                                        str = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_BROWSER;
                                        tbsReaderView.userStatistics(str);
                                        break;
                                    } else {
                                        num = Integer.valueOf((int) ReaderCallback.INSTALL_QB);
                                        String resString = TbsReaderView.getResString(TbsReaderView.this.f2307a, ReaderCallback.READER_PLUGIN_RES_PDF_GUIDE);
                                        bundle = new Bundle();
                                        bundle.putString("tip", resString);
                                        bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DOWNLOAD);
                                        bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_PDF_ID);
                                        tbsReaderView2 = TbsReaderView.this;
                                        str2 = TbsReaderView.READER_STATISTICS_COUNT_PDF_INTO_DIALOG;
                                        tbsReaderView2.userStatistics(str2);
                                        obj = bundle;
                                        break;
                                    }
                                case ReaderCallback.READER_PPT_PLAY_MODEL /*{ENCODED_INT: 5009}*/:
                                    if (MttLoader.isBrowserInstalledEx(TbsReaderView.this.f2307a)) {
                                        if (obj != null) {
                                            bundle2 = (Bundle) obj;
                                            str3 = bundle2.getString("docpath");
                                        }
                                        QbSdk.startQBForDoc(TbsReaderView.this.f2307a, str3, 4, 0, "", bundle2);
                                        tbsReaderView = TbsReaderView.this;
                                        str = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_BROWSER;
                                        tbsReaderView.userStatistics(str);
                                        break;
                                    } else {
                                        num = Integer.valueOf((int) ReaderCallback.INSTALL_QB);
                                        String resString2 = TbsReaderView.getResString(TbsReaderView.this.f2307a, ReaderCallback.READER_PLUGIN_RES_PPT_GUIDE);
                                        bundle = new Bundle();
                                        bundle.putString("tip", resString2);
                                        bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DOWNLOAD);
                                        bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_PPT_ID);
                                        tbsReaderView2 = TbsReaderView.this;
                                        str2 = TbsReaderView.READER_STATISTICS_COUNT_PPT_INTO_DIALOG;
                                        tbsReaderView2.userStatistics(str2);
                                        obj = bundle;
                                        break;
                                    }
                                case ReaderCallback.READER_TXT_READING_MODEL /*{ENCODED_INT: 5010}*/:
                                    if (MttLoader.isBrowserInstalledEx(TbsReaderView.this.f2307a)) {
                                        if (obj != null) {
                                            bundle2 = (Bundle) obj;
                                            str3 = bundle2.getString("docpath");
                                        }
                                        QbSdk.startQBForDoc(TbsReaderView.this.f2307a, str3, 4, 0, "txt", bundle2);
                                        break;
                                    } else {
                                        num = Integer.valueOf((int) ReaderCallback.INSTALL_QB);
                                        String resString3 = TbsReaderView.getResString(TbsReaderView.this.f2307a, ReaderCallback.READER_PLUGIN_RES_TXT_GUIDE);
                                        bundle = new Bundle();
                                        bundle.putString("tip", resString3);
                                        bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DOWNLOAD);
                                        bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_TXT_ID);
                                        tbsReaderView2 = TbsReaderView.this;
                                        str2 = TbsReaderView.READER_STATISTICS_COUNT_TXT_INTO_DIALOG;
                                        tbsReaderView2.userStatistics(str2);
                                        obj = bundle;
                                        break;
                                    }
                            }
                        } else if (obj != null) {
                            Bundle bundle3 = (Bundle) obj;
                            TbsReaderView.gReaderPackName = bundle3.getString("name");
                            TbsReaderView.gReaderPackVersion = bundle3.getString(DatabaseFieldConfigLoader.FIELD_NAME_VERSION);
                        }
                        readerCallback = TbsReaderView.this.f2310d;
                        if (readerCallback == null && !z) {
                            readerCallback.onCallBackAction(num, obj, obj2);
                            return;
                        }
                        return;
                    } else if (!MttLoader.isBrowserInstalledEx(TbsReaderView.this.f2307a)) {
                        num = Integer.valueOf((int) ReaderCallback.INSTALL_QB);
                        String resString4 = TbsReaderView.getResString(TbsReaderView.this.f2307a, ReaderCallback.READER_PLUGIN_RES_DOC_GUIDE);
                        bundle = new Bundle();
                        bundle.putString("tip", resString4);
                        bundle.putString("statistics", TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DOWNLOAD);
                        bundle.putInt("channel_id", TbsReaderView.READER_CHANNEL_DOC_ID);
                        tbsReaderView2 = TbsReaderView.this;
                        str2 = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_DIALOG;
                        tbsReaderView2.userStatistics(str2);
                        obj = bundle;
                    } else {
                        if (obj != null) {
                            bundle2 = (Bundle) obj;
                            str3 = bundle2.getString("docpath");
                        }
                        QbSdk.startQBForDoc(TbsReaderView.this.f2307a, str3, 4, 0, "doc", bundle2);
                        tbsReaderView = TbsReaderView.this;
                        str = TbsReaderView.READER_STATISTICS_COUNT_DOC_INTO_BROWSER;
                        tbsReaderView.userStatistics(str);
                        readerCallback = TbsReaderView.this.f2310d;
                        if (readerCallback == null) {
                            return;
                        }
                        return;
                    }
                    z = false;
                    readerCallback = TbsReaderView.this.f2310d;
                    if (readerCallback == null) {
                    }
                }
            };
            return;
        }
        throw new RuntimeException("error: unexpect context(none Activity)");
    }

    /* renamed from: a */
    static boolean m2416a(Context context) {
        if (!f2306f) {
            C4660f.m2539a(true).mo52303a(context.getApplicationContext(), true, false);
            f2306f = C4660f.m2539a(false).mo52305b();
        }
        return f2306f;
    }

    public static Drawable getResDrawable(Context context, int i) {
        if (m2416a(context)) {
            return ReaderWizard.getResDrawable(i);
        }
        return null;
    }

    public static String getResString(Context context, int i) {
        return m2416a(context) ? ReaderWizard.getResString(i) : "";
    }

    public static boolean isSupportExt(Context context, String str) {
        return m2416a(context) && ReaderWizard.isSupportCurrentPlatform(context) && ReaderWizard.isSupportExt(str);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo51874a() {
        try {
            if (this.f2308b == null) {
                this.f2308b = new ReaderWizard(this.f2311e);
            }
            if (this.f2309c == null) {
                this.f2309c = this.f2308b.getTbsReader();
            }
            if (this.f2309c != null) {
                return this.f2308b.initTbsReader(this.f2309c, this.f2307a);
            }
            return false;
        } catch (NullPointerException unused) {
            Log.e(TAG, "Unexpect null object!");
            return false;
        }
    }

    public void doCommand(Integer num, Object obj, Object obj2) {
        Object obj3;
        ReaderWizard readerWizard = this.f2308b;
        if (readerWizard != null && (obj3 = this.f2309c) != null) {
            readerWizard.doCommand(obj3, num, obj, obj2);
        }
    }

    public boolean downloadPlugin(String str) {
        Object obj = this.f2309c;
        if (obj != null) {
            return this.f2308b.checkPlugin(obj, this.f2307a, str, true);
        }
        Log.e(TAG, "downloadPlugin failed!");
        return false;
    }

    public void onSizeChanged(int i, int i2) {
        Object obj;
        ReaderWizard readerWizard = this.f2308b;
        if (readerWizard != null && (obj = this.f2309c) != null) {
            readerWizard.onSizeChanged(obj, i, i2);
        }
    }

    public void onStop() {
        ReaderWizard readerWizard = this.f2308b;
        if (readerWizard != null) {
            readerWizard.destroy(this.f2309c);
            this.f2309c = null;
        }
        this.f2307a = null;
        f2306f = false;
    }

    public void openFile(Bundle bundle) {
        if (this.f2309c == null || bundle == null) {
            Log.e(TAG, "init failed!");
            return;
        }
        bundle.putBoolean("browser6.0", MttLoader.isBrowserInstalledEx(this.f2307a) | (!MttLoader.isBrowserInstalled(this.f2307a)));
        bundle.putBoolean("browser6.1", MttLoader.isGreatBrowserVer(this.f2307a, 6101625, 610000) | (!MttLoader.isBrowserInstalled(this.f2307a)));
        if (!this.f2308b.openFile(this.f2309c, this.f2307a, bundle, this)) {
            Log.e(TAG, "OpenFile failed!");
        }
    }

    public boolean preOpen(String str, boolean z) {
        boolean z2 = false;
        if (!isSupportExt(this.f2307a, str)) {
            Log.e(TAG, "not supported by:" + str);
            return false;
        }
        boolean a = m2416a(this.f2307a);
        if (!a) {
            return a;
        }
        boolean a2 = mo51874a();
        if (!z || !a2) {
            return a2;
        }
        if (Apn.getApnType(this.f2307a) == 3) {
            z2 = true;
        }
        return this.f2308b.checkPlugin(this.f2309c, this.f2307a, str, z2);
    }

    public void userStatistics(String str) {
        ReaderWizard readerWizard = this.f2308b;
        if (readerWizard != null) {
            readerWizard.userStatistics(this.f2309c, str);
        }
    }
}
