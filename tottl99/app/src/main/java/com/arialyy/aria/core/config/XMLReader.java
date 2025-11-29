package com.arialyy.aria.core.config;

import android.text.TextUtils;
import com.arialyy.aria.util.ALog;
import com.arialyy.aria.util.CommonUtil;
import com.shuyu.gsyvideoplayer.video.base.GSYVideoView;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;
import p485tv.danmaku.ijk.media.player.IjkMediaMeta;

/* loaded from: classes.dex */
public class XMLReader extends DefaultHandler {
    private int mType;
    private final String TAG = CommonUtil.getClassName(this);
    private DownloadConfig mDownloadConfig = Configuration.getInstance().downloadCfg;
    private UploadConfig mUploadConfig = Configuration.getInstance().uploadCfg;
    private AppConfig mAppConfig = Configuration.getInstance().appCfg;
    private DGroupConfig mDGroupConfig = Configuration.getInstance().dGroupCfg;

    private boolean checkBoolean(String str) {
        return !TextUtils.isEmpty(str) && (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false"));
    }

    private boolean checkInt(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return Integer.parseInt(str) >= 0;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean checkLong(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Long.parseLong(str);
            return true;
        } catch (NumberFormatException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void setField(Class cls, Object obj, String str, Object obj2) {
        try {
            CommonUtil.getField(cls, str).set(obj, obj2);
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        }
    }

    private void setField(String str, Object obj, int i) {
        Class cls;
        Object obj2;
        if (i == 1) {
            cls = DownloadConfig.class;
            obj2 = this.mDownloadConfig;
        } else if (i == 2) {
            cls = UploadConfig.class;
            obj2 = this.mUploadConfig;
        } else if (i == 3) {
            cls = AppConfig.class;
            obj2 = this.mAppConfig;
        } else if (i != 4) {
            return;
        } else {
            cls = DGroupConfig.class;
            obj2 = this.mDGroupConfig;
        }
        setField(cls, obj2, str, obj);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i, int i2) {
        super.characters(cArr, i, i2);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endDocument() {
        super.endDocument();
        this.mDownloadConfig.save();
        this.mUploadConfig.save();
        this.mAppConfig.save();
        this.mDGroupConfig.save();
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) {
        super.endElement(str, str2, str3);
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startDocument() {
        super.startDocument();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) {
        char c;
        char c2;
        int i;
        int i2;
        int i3;
        Object valueOf;
        String str4;
        int i4;
        Object valueOf2;
        int i5;
        String str5;
        char c3;
        Object valueOf3;
        String str6;
        super.startElement(str, str2, str3, attributes);
        str3.hashCode();
        int i6 = 2;
        boolean z = true;
        switch (str3.hashCode()) {
            case -1362975621:
                if (str3.equals("dGroup")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case -838595071:
                if (str3.equals("upload")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case 96801:
                if (str3.equals("app")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1427818632:
                if (str3.equals("download")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        switch (c) {
            case 0:
                this.mType = 4;
                break;
            case 1:
                this.mType = 2;
                break;
            case 2:
                this.mType = 3;
                break;
            case 3:
                this.mType = 1;
                break;
        }
        int i7 = this.mType;
        if (i7 != 1 && i7 != 2 && i7 != 4) {
            if (i7 != 3) {
                return;
            }
            String value = attributes.getValue("value");
            switch (str3.hashCode()) {
                case -1465029389:
                    if (str3.equals("useAriaCrashHandler")) {
                        c3 = 0;
                        break;
                    }
                    c3 = 65535;
                    break;
                case -556102918:
                    if (str3.equals("useBroadcast")) {
                        c3 = 1;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1265223019:
                    if (str3.equals("netCheck")) {
                        c3 = 2;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1698008830:
                    if (str3.equals("notNetRetry")) {
                        c3 = 3;
                        break;
                    }
                    c3 = 65535;
                    break;
                case 1995731616:
                    if (str3.equals("logLevel")) {
                        c3 = 4;
                        break;
                    }
                    c3 = 65535;
                    break;
                default:
                    c3 = 65535;
                    break;
            }
            switch (c3) {
                case 0:
                    if (checkBoolean(value)) {
                        z = Boolean.valueOf(value).booleanValue();
                    }
                    valueOf3 = Boolean.valueOf(z);
                    str6 = "useAriaCrashHandler";
                    break;
                case 1:
                    valueOf3 = Boolean.valueOf(checkBoolean(value) ? Boolean.valueOf(value).booleanValue() : false);
                    str6 = "useBroadcast";
                    break;
                case 2:
                    valueOf3 = Boolean.valueOf(checkBoolean(value) ? Boolean.valueOf(value).booleanValue() : false);
                    str6 = "netCheck";
                    break;
                case 3:
                    valueOf3 = Boolean.valueOf(checkBoolean(value) ? Boolean.valueOf(value).booleanValue() : false);
                    str6 = "notNetRetry";
                    break;
                case 4:
                    int parseInt = checkInt(value) ? Integer.parseInt(value) : 2;
                    if (parseInt < 2 || parseInt > 8) {
                        String str7 = this.TAG;
                        ALog.m15171w(str7, "level【" + parseInt + "】错误");
                    } else {
                        i6 = parseInt;
                    }
                    valueOf3 = Integer.valueOf(i6);
                    str6 = "logLevel";
                    break;
                default:
                    return;
            }
            setField(str6, valueOf3, 3);
            return;
        }
        String value2 = attributes.getValue("value");
        int i8 = 5;
        switch (str3.hashCode()) {
            case -1562250980:
                if (str3.equals("threadNum")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -1522580748:
                if (str3.equals("buffSize")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1225712674:
                if (str3.equals("reTryNum")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case -1164496847:
                if (str3.equals("queueMod")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case -363319875:
                if (str3.equals("maxTaskNum")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case -359728905:
                if (str3.equals("connectTimeOut")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -310088890:
                if (str3.equals("useBlock")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -210383525:
                if (str3.equals("iOTimeOut")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 3166:
                if (str3.equals("ca")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 75456114:
                if (str3.equals("subFailAsStop")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case 88800830:
                if (str3.equals("subReTryNum")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case 163772445:
                if (str3.equals("subMaxTaskNum")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 268851336:
                if (str3.equals("useHeadRequest")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case 396896579:
                if (str3.equals("maxSpeed")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case 492890989:
                if (str3.equals("reTryInterval")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case 699761933:
                if (str3.equals("subReTryInterval")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 755731028:
                if (str3.equals("convertSpeed")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 1440589998:
                if (str3.equals("updateInterval")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        int i9 = GSYVideoView.CHANGE_DELAY_TIME;
        switch (c2) {
            case 0:
                if (checkInt(value2)) {
                    i2 = Integer.parseInt(value2);
                    i = 1;
                } else {
                    i = 1;
                    i2 = 3;
                }
                if (i2 < i) {
                    ALog.m15171w(this.TAG, "下载线程数不能小于 1");
                    i2 = 1;
                }
                setField("threadNum", Integer.valueOf(i2), i);
                return;
            case 1:
                int parseInt2 = checkInt(value2) ? Integer.parseInt(value2) : 8192;
                if (parseInt2 < 2048) {
                    parseInt2 = IjkMediaMeta.FF_PROFILE_H264_INTRA;
                }
                setField("buffSize", Integer.valueOf(parseInt2), this.mType);
                return;
            case 2:
                setField("reTryNum", Integer.valueOf(checkInt(value2) ? Integer.parseInt(value2) : 0), this.mType);
                return;
            case 3:
                if (TextUtils.isEmpty(value2) || (!value2.equalsIgnoreCase("now") && !value2.equalsIgnoreCase("wait"))) {
                    value2 = "now";
                }
                setField("queueMod", value2, this.mType);
                return;
            case 4:
                int parseInt3 = checkInt(value2) ? Integer.parseInt(value2) : 2;
                if (parseInt3 < 1) {
                    ALog.m15171w(this.TAG, "任务队列数不能小于 1");
                    i3 = 2;
                } else {
                    i3 = parseInt3;
                }
                setField("maxTaskNum", Integer.valueOf(i3), this.mType);
                return;
            case 5:
                setField("connectTimeOut", Integer.valueOf(checkInt(value2) ? Integer.parseInt(value2) : 5000), this.mType);
                return;
            case 6:
                setField("useBlock", Boolean.valueOf(checkBoolean(value2) ? Boolean.valueOf(value2).booleanValue() : false), 1);
                return;
            case 7:
                int i10 = 10000;
                int parseInt4 = checkInt(value2) ? Integer.parseInt(value2) : 10000;
                if (parseInt4 >= 10000) {
                    i10 = parseInt4;
                }
                setField("iOTimeOut", Integer.valueOf(i10), this.mType);
                return;
            case '\b':
                String value3 = attributes.getValue("name");
                String value4 = attributes.getValue("path");
                setField("caName", value3, this.mType);
                setField("caPath", value4, this.mType);
                return;
            case '\t':
                setField("subFailAsStop", Boolean.valueOf(checkBoolean(value2) ? Boolean.valueOf(value2).booleanValue() : false), 4);
                return;
            case '\n':
                if (checkInt(value2)) {
                    i8 = Integer.parseInt(value2);
                }
                setField("subReTryNum", Integer.valueOf(i8), 4);
                return;
            case 11:
                setField("subMaxTaskNum", Integer.valueOf(checkInt(value2) ? Integer.parseInt(value2) : 3), 4);
                return;
            case '\f':
                valueOf = Boolean.valueOf(checkBoolean(value2) ? Boolean.valueOf(value2).booleanValue() : false);
                str4 = "useHeadRequest";
                i4 = 1;
                setField(str4, valueOf, i4);
                return;
            case '\r':
                valueOf2 = Integer.valueOf(checkInt(value2) ? Integer.parseInt(value2) : 0);
                i5 = this.mType;
                str5 = "maxSpeed";
                setField(str5, valueOf2, i5);
                return;
            case 14:
                int parseInt5 = checkInt(value2) ? Integer.parseInt(value2) : GSYVideoView.CHANGE_DELAY_TIME;
                if (parseInt5 >= 2000) {
                    i9 = parseInt5;
                }
                valueOf2 = Integer.valueOf(i9);
                i5 = this.mType;
                str5 = "reTryInterval";
                setField(str5, valueOf2, i5);
                return;
            case 15:
                if (checkInt(value2)) {
                    i9 = Integer.parseInt(value2);
                }
                valueOf = Integer.valueOf(i9);
                str4 = "subReTryInterval";
                i4 = 4;
                setField(str4, valueOf, i4);
                return;
            case 16:
                valueOf2 = Boolean.valueOf(!checkBoolean(value2) || Boolean.parseBoolean(value2));
                i5 = this.mType;
                str5 = "isConvertSpeed";
                setField(str5, valueOf2, i5);
                return;
            case 17:
                valueOf2 = Long.valueOf(checkLong(value2) ? Long.parseLong(value2) : 1000L);
                i5 = this.mType;
                str5 = "updateInterval";
                setField(str5, valueOf2, i5);
                return;
            default:
                return;
        }
    }
}
